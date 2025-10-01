package fr.univ_amu.m1info.mars_rover.input;

import java.util.List;

/** Configuration d'un rover (position + suite de commandes). */
public record RoverConfiguration(Position position, List<Command> commands) {}