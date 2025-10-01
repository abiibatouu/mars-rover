package fr.univ_amu.m1info.mars_rover;

import fr.univ_amu.m1info.mars_rover.simulator.MarsRoverService;

import java.nio.file.Path;

/**
 * Entrée CLI minimale: Main <input.yml> <output.yml>
 */
public final class Main {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.err.println("Usage: Main <input.yml> <output.yml>");
            return;
        }
        Path in = Path.of(args[0]);
        Path out = Path.of(args[1]);
        MarsRoverService.simulateFiles(in, out);
    }
}