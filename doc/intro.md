# Introduction to esym

## Overview

`esym` is a computational physics library for calculating neutron star symmetry energy and Equation of State (EOS) properties using Relativistic Mean Field (RMF) theory. The library combines sophisticated nuclear physics models with evolutionary optimization algorithms to determine optimal model parameters that reproduce experimental nuclear data.

## Motivation

Understanding the properties of neutron stars requires accurate knowledge of the nuclear Equation of State at high densities and large isospin asymmetries. The symmetry energy, which characterizes the energy cost of neutron-proton asymmetry, plays a crucial role in determining:

- Neutron star structure and mass-radius relationships
- The composition of neutron star crusts and cores
- Neutron skin thickness in heavy nuclei
- Nuclear matter properties under extreme conditions

Relativistic Mean Field theory provides a powerful framework for describing nuclear matter, but requires careful calibration of coupling constants to match experimental observations. This is where `esym` comes in.

## Relativistic Mean Field Theory

The RMF model describes nuclear interactions through effective meson fields that mediate the strong force:

### Key Mesons

1. **σ meson (scalar)**: Provides attractive interactions between nucleons
   - Coupling constant: `gs`
   - Dominates at low densities

2. **ω meson (vector)**: Provides repulsive interactions
   - Coupling constant: `gw`
   - Prevents nuclear matter collapse at high densities

3. **ρ meson (isovector)**: Controls isospin-dependent interactions
   - Coupling constant: `gr`
   - Directly related to symmetry energy

4. **Non-linear terms**: Self-couplings of meson fields
   - Parameter: `lw` (and others)
   - Improve agreement with nuclear matter properties

### The RMF Lagrangian

The effective Lagrangian includes terms for nucleons, mesons, and their interactions:

```
L = L_N + L_σ + L_ω + L_ρ + L_int + L_nl
```

Where:
- `L_N`: Free nucleon field
- `L_σ, L_ω, L_ρ`: Meson field Lagrangians
- `L_int`: Nucleon-meson interactions
- `L_nl`: Non-linear meson self-couplings

## Symmetry Energy

The symmetry energy `S(ρ)` is defined as the difference in energy per nucleon between pure neutron matter and symmetric nuclear matter at density `ρ`:

```
S(ρ) = E(ρ, δ=1) - E(ρ, δ=0)
```

where `δ = (ρ_n - ρ_p)/(ρ_n + ρ_p)` is the isospin asymmetry.

### Density Dependence

The symmetry energy can be expanded around saturation density `ρ_0`:

```
S(ρ) = S_0 + L(ρ - ρ_0)/(3ρ_0) + K_sym(ρ - ρ_0)²/(18ρ_0²) + ...
```

Key parameters:
- `S_0`: Symmetry energy at saturation (~30-35 MeV)
- `L`: Slope parameter (~40-70 MeV)
- `K_sym`: Curvature parameter

These parameters are crucial for neutron star physics and can be constrained through:
- Heavy-ion collision experiments
- Neutron skin measurements (e.g., 208Pb)
- Nuclear mass measurements
- Neutron star observations

## Genetic Algorithm Optimization

Finding optimal RMF parameters is a high-dimensional, non-linear optimization problem. `esym` uses genetic algorithms (GAs) to search the parameter space efficiently.

### GA Workflow

1. **Initialization**: Generate a random population of parameter sets
2. **Evaluation**: Compute fitness (chi-square) for each individual
3. **Selection**: Choose best-performing individuals
4. **Crossover**: Combine parameters from selected individuals
5. **Mutation**: Randomly modify parameters to explore new regions
6. **Iteration**: Repeat until convergence or maximum generations

### Fitness Function

The fitness is typically a chi-square measure:

```
χ² = Σ (O_i - E_i)² / σ_i²
```

where:
- `O_i`: Observed experimental values
- `E_i`: Model predictions
- `σ_i`: Experimental uncertainties

### Parallel Evaluation

Since each fitness evaluation involves solving coupled differential equations (Numerov integration), `esym` uses parallel processing to accelerate the optimization:

- Each individual's fitness is computed independently
- Multiple CPU cores evaluate different individuals simultaneously
- Clojure's `core.async` provides efficient parallel pipelines

## Neutron Skin Thickness

The neutron skin thickness `Δr_np` is the difference between neutron and proton root-mean-square radii:

```
Δr_np = <r²_n>^(1/2) - <r²_p>^(1/2)
```

For 208Pb, experimental values are around 0.15-0.20 fm. This observable is sensitive to the symmetry energy slope parameter `L` and provides a key constraint for RMF models.

## Computational Methods

### Numerov Integration

The library uses the Numerov method to solve the coupled-channel Schrödinger equations. This is a high-order finite difference method particularly well-suited for second-order differential equations.

### Coupled Channels

For scattering calculations, multiple reaction channels are coupled together, requiring simultaneous solution of a system of differential equations.

## Applications

`esym` can be used for:

1. **Parameter Optimization**: Finding RMF parameters that best fit nuclear data
2. **EOS Calculation**: Computing Equation of State for neutron star matter
3. **Symmetry Energy Extraction**: Determining density dependence of symmetry energy
4. **Neutron Star Modeling**: Providing input for neutron star structure calculations
5. **Nuclear Structure**: Predicting properties of neutron-rich nuclei

## Future Directions

Potential extensions include:

- Additional RMF parameterizations (non-linear, density-dependent)
- Inclusion of hyperons and delta resonances
- Extension to finite temperature
- Integration with neutron star structure codes
- Bayesian parameter estimation methods

## References

For more information on the underlying physics and methods:

- Relativistic Mean Field theory textbooks
- Nuclear matter EOS reviews
- Neutron star physics literature
- Genetic algorithm optimization techniques
