
(defproject esym "0.1.0-SNAPSHOT"
  :description "Relativistic Mean Field (RMF) Solver for Neutron Symmetry Energy"
  :url "https://github.com/your-username/esym"
  :license {:name "MIT License"}
  :dependencies [[org.clojure/clojure "1.11.1"]
 3                 [generateme/fastmath "2.3.0"]                                                               
 4                 [org.clojure/math.numeric-tower "0.0.5"]    
;                 [org.apache.commons/commons-math3 "3.6.1"] ; Powerful ODE solvers
                 [hiphip "0.2.1"] ;; For high-performance array operations                    
 [fast-math "2.3.0"]                       ; Faster primitives for GA
                 [metasoarous/oz "2.0.0-alpha5"]]          ; For plotting results
 :jvm-opts ["-Xmx4g" "-server"]  ;; Give the GA plenty of heap space
  :main ^:skip-aot esym.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}})

