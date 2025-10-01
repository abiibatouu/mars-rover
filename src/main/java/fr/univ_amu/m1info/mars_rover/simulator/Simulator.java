package fr.univ_amu.m1info.mars_rover.simulator;

import fr.univ_amu.m1info.mars_rover.input.*; // Command, Direction, GridKind, MarsRoverInput, RoverConfiguration
import fr.univ_amu.m1info.mars_rover.output.MarsRoverOutput;
import fr.univ_amu.m1info.mars_rover.output.MarsRoverState;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Moteur de simulation: exécute les commandes et calcule le pourcentage exploré. */
public final class Simulator {
    private Simulator() {}

    public static MarsRoverOutput run(MarsRoverInput input) {
        Grid grid = switch (input.grid().kind()) {
            case RECTANGULAR -> new RectangularGrid(input.grid().width(), input.grid().height());
            case TOROIDAL    -> new ToroidalGrid(input.grid().width(), input.grid().height());
            case SPHERICAL   -> throw new UnsupportedOperationException("SPHERICAL not implemented");
        };

        Set<String> explored = new HashSet<>();
        List<MarsRoverState> states = input.rovers().stream()
                .map(rc -> simulateOne(grid, rc, explored))
                .toList();

        int totalCells = grid.width() * grid.height();
        double percentage = totalCells == 0 ? 0.0 : (explored.size() * 100.0) / totalCells;

        return new MarsRoverOutput(percentage, states);
    }

    private static MarsRoverState simulateOne(Grid grid, RoverConfiguration cfg, Set<String> explored) {
        Grid.Cell cell = new Grid.Cell(cfg.position().coordinates().x(), cfg.position().coordinates().y());
        Direction dir = cfg.position().orientation();

        explored.add(key(cell));
        boolean destroyed = false;

        for (Command cmd : cfg.commands()) {
            switch (cmd) {
                case LEFT  -> dir = turnLeft(dir);
                case RIGHT -> dir = turnRight(dir);
                case MOVE  -> {
                    Grid.Cell next = grid.next(cell, dir);
                    if (next == null) {
                        destroyed = true;
                        return toState(cell, dir, destroyed);
                    } else {
                        cell = next;
                        explored.add(key(cell));
                    }
                }
            }
        }
        return toState(cell, dir, destroyed);
    }

    private static MarsRoverState toState(Grid.Cell cell, Direction dir, boolean destroyed) {
        var outPos = new fr.univ_amu.m1info.mars_rover.output.Position(
                new fr.univ_amu.m1info.mars_rover.output.Coordinates(cell.x(), cell.y()),
                dir
        );
        return new MarsRoverState(destroyed, outPos);
    }

    private static String key(Grid.Cell c) { return c.x() + ":" + c.y(); }

    private static Direction turnLeft(Direction d) {
        return switch (d) {
            case NORTH -> Direction.WEST;
            case WEST  -> Direction.SOUTH;
            case SOUTH -> Direction.EAST;
            case EAST  -> Direction.NORTH;
        };
    }

    private static Direction turnRight(Direction d) {
        return switch (d) {
            case NORTH -> Direction.EAST;
            case EAST  -> Direction.SOUTH;
            case SOUTH -> Direction.WEST;
            case WEST  -> Direction.NORTH;
        };
    }
}