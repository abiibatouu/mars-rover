package fr.univ_amu.m1info.mars_rover.input;

import java.util.List;

/** Racine du fichier d'entrée YAML. */
public record MarsRoverInput(GridConfiguration grid, List<RoverConfiguration> rovers) {}