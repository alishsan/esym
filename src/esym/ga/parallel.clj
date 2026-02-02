(ns esym.ga.parallel
  (:require [clojure.core.async :as async :refer [chan  pipeline-blocking <!! to-chan!]]
            [dwba.inelastic :as inel]))

(defn evaluate-individual
  "Worker function: Takes an RMF parameter set and runs the expensive 
   coupled-channels Numerov integration."
  [individual]
  (let [{:keys [gs gw gr lw]} individual
        ;; 1. Convert RMF params to potentials (using your existing logic)
        ;; 2. Run the Coupled Channels solver from your namespace
        solution (inel/solve-coupled-channels-numerov 
                   (:channels individual) 
                   (:couplings individual) 
                   (:E-incident individual) 
                   (:mass-factor individual) 
                   0.01 20.0)]
    ;; 3. Return the individual with the computed fitness (e.g., Chi-square)
    (assoc individual :fitness (inel/calculate-chi2 solution))))

(defn parallel-fitness-eval
  "Uses core.async pipeline-blocking to process the population."
  [population n-cores]
  (let [in-chan (to-chan! population)
        out-chan (chan (count population))]
    ;; pipeline-blocking is ideal for heavy CPU tasks like Numerov
    (pipeline-blocking n-cores out-chan (map evaluate-individual) in-chan)
    ;; Collect results from the output channel
    (async/<!! (async/into [] out-chan))))
