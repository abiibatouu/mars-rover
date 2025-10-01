package fr.univ_amu.m1info.mars_rover.output;

import java.util.List;

/** Sortie globale: pourcentage exploré et états finaux. */
public record MarsRoverOutput(double percentageExplored, List<MarsRoverState> finalRoverStates) {}