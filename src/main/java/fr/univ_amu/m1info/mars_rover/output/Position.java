package fr.univ_amu.m1info.mars_rover.output;

import fr.univ_amu.m1info.mars_rover.input.Direction;

/** Position de sortie (coordonnées + orientation). */
public record Position(Coordinates coordinates, Direction orientation) {}