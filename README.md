# esym

A Clojure library for neutron star symmetry energy and Equation of State (EOS) calculations using Relativistic Mean Field (RMF) theory with genetic algorithm optimization.

## Overview

`esym` is a computational physics library designed to solve the Relativistic Mean Field equations for neutron-rich nuclear matter, with applications to neutron star physics. The library uses genetic algorithms to optimize RMF model parameters by fitting to experimental data, enabling accurate predictions of neutron star properties such as symmetry energy and the neutron skin thickness.

### Key Features

- **RMF Parameter Optimization**: Genetic algorithm-based optimization of coupling constants (gs, gw, gr, lw) in the Relativistic Mean Field model
- **Neutron Skin Calculations**: Computes neutron skin thickness for heavy nuclei (e.g., 208Pb)
- **Coupled Channels Solver**: Implements Numerov integration for solving coupled-channel equations
- **Parallel Processing**: High-performance parallel evaluation of fitness functions using Clojure's core.async
- **Chi-Square Fitting**: Statistical optimization against experimental data

## Installation

### Prerequisites

- Clojure 1.11.1 or later
- Leiningen 2.x
- Java 8 or later (JVM with at least 4GB heap recommended)

### Setup

Clone the repository and install dependencies:

```bash
git clone https://github.com/your-username/esym.git
cd esym
lein deps
```

## Usage

### Basic Usage

Run the main optimization routine:

```bash
lein run
```

This will:
1. Initialize a genetic algorithm with a population of 200 individuals
2. Evolve for 100 generations with a mutation rate of 0.15
3. Optimize RMF coupling parameters to fit experimental data
4. Calculate and display the predicted neutron skin thickness for 208Pb

### Programmatic Usage

```clojure
(require '[esym.core :as esym]
         '[esym.ga :as ga]
         '[esym.physics :as physics])

;; Run genetic algorithm optimization
(let [best-fit (ga/evolve 200 100 0.15)]
  (println "Optimal Couplings:" (select-keys best-fit [:gs :gw :gr :lw]))
  (println "Fitness:" (:fitness best-fit))
  
  ;; Calculate neutron skin with optimized parameters
  (let [skin (physics/calculate-neutron-skin (:gs best-fit) (:gr best-fit))]
    (println "208Pb Neutron Skin:" skin "fm")))
```

### Parallel Evaluation

For computationally intensive runs, use the parallel fitness evaluation:

```clojure
(require '[esym.ga.parallel :as ga-parallel])

;; Evaluate population in parallel using all available CPU cores
(let [population (generate-population 200)
      n-cores (.availableProcessors (Runtime/getRuntime))
      evaluated (ga-parallel/parallel-fitness-eval population n-cores)]
  ;; Process evaluated population
  )
```

## Project Structure

```
esym/
├── src/
│   └── esym/
│       ├── core.clj          # Main entry point and orchestration
│       ├── ga/                # Genetic algorithm implementation
│       │   └── parallel.clj   # Parallel fitness evaluation
│       └── physics.clj        # RMF physics calculations (to be implemented)
├── test/
│   └── esym/
│       └── core_test.clj      # Unit tests
├── doc/
│   └── intro.md              # Introduction and theory
└── project.clj               # Leiningen project configuration
```

## Theory

### Relativistic Mean Field Theory

The RMF model describes nuclear matter through effective meson fields:
- **σ meson** (scalar): Attractive interaction, coupling `gs`
- **ω meson** (vector): Repulsive interaction, coupling `gw`
- **ρ meson** (isovector): Symmetry energy, coupling `gr`
- **Non-linear terms**: Self-couplings (e.g., `lw`)

### Symmetry Energy

The symmetry energy characterizes the energy cost of isospin asymmetry in nuclear matter, crucial for understanding:
- Neutron star structure and composition
- Nuclear matter properties at high densities
- Neutron skin thickness in heavy nuclei

### Genetic Algorithm Optimization

The library uses a genetic algorithm to find optimal RMF parameters by:
1. Generating a population of parameter sets
2. Evaluating fitness (chi-square against experimental data)
3. Selecting, crossing over, and mutating individuals
4. Iterating until convergence

## Configuration

### JVM Options

The project is configured with optimized JVM settings for performance:

```clojure
:jvm-opts ["-Xmx4g" "-server"]
```

Adjust heap size (`-Xmx`) based on your system's available memory and problem size.

### Genetic Algorithm Parameters

Modify the evolution parameters in `core.clj`:

```clojure
(ga/evolve population-size generations mutation-rate)
```

- `population-size`: Number of individuals (typically 100-500)
- `generations`: Number of evolution cycles (typically 50-200)
- `mutation-rate`: Probability of mutation (typically 0.1-0.3)

## Dependencies

- **Clojure 1.11.1**: Core language
- **fastmath 2.3.0**: High-performance mathematical operations
- **hiphip 0.2.1**: Efficient array operations
- **oz 2.0.0-alpha5**: Data visualization and plotting
- **math.numeric-tower 0.0.5**: Extended numeric operations

## Development

### Running Tests

```bash
lein test
```

### Building

Create an uberjar:

```bash
lein uberjar
```

Run the standalone jar:

```bash
java -jar target/esym-0.1.0-SNAPSHOT-standalone.jar
```

## Performance Considerations

- The genetic algorithm benefits significantly from parallel execution
- Large population sizes and many generations require substantial computation time
- Consider adjusting JVM heap size for large-scale optimizations
- The Numerov integration is computationally intensive; parallel evaluation is recommended

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

Copyright © 2026

This program and the accompanying materials are made available under the
terms of the Eclipse Public License 2.0 which is available at
http://www.eclipse.org/legal/epl-2.0.

This Source Code may also be made available under the following Secondary
Licenses when the conditions for such availability set forth in the Eclipse
Public License, v. 2.0 are satisfied: GNU General Public License as published by
the Free Software Foundation, either version 2 of the License, or (at your
option) any later version, with the GNU Classpath Exception which is available
at https://www.gnu.org/software/classpath/license.html.

## References

- Relativistic Mean Field theory for nuclear matter
- Neutron star equation of state calculations
- Genetic algorithms for parameter optimization
- Coupled-channels scattering theory

## Contact

For questions or issues, please open an issue on GitHub or contact the maintainers.
