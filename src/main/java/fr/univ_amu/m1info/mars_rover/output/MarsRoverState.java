package fr.univ_amu.m1info.mars_rover.output;

/** État final d’un rover. */
public record MarsRoverState(boolean isDestroyed, Position position) {}