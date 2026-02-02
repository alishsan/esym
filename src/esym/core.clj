(ns esym.core
  (:require [esym.ga :as ga]
            [esym.physics :as physics])
  (:gen-class))

(defn -main
  [& args]
  (println "--- Starting RMF Parameter Optimization (esym) ---")
  (let [best-fit (ga/evolve 200 100 0.15)] ;; 200 population, 100 gens
    (println "\nOptimization Complete.")
    (println "Optimal Couplings:" (select-keys best-fit [:gs :gw :gr :lw]))
    (println "Final Chi-Square Fitness:" (:fitness best-fit))
    
    ;; Final check: Solve for the neutron skin with the best parameters
    (let [skin (physics/calculate-neutron-skin (:gs best-fit) (:gr best-fit))]
      (println "Predicted 208Pb Neutron Skin:" skin "fm"))))
