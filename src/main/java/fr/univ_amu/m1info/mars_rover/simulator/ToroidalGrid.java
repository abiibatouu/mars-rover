package fr.univ_amu.m1info.mars_rover.simulator;

import fr.univ_amu.m1info.mars_rover.input.Direction;

/** Grille toroïdale: rebouclage sur les bords. */
final class ToroidalGrid implements Grid {
    private final int width;
    private final int height;

    ToroidalGrid(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override public int width() { return width; }
    @Override public int height() { return height; }

    @Override
    public Cell next(Cell c, Direction d) {
        int nx = c.x(), ny = c.y();
        switch (d) {
            case NORTH -> ny = (ny + 1) % height;
            case SOUTH -> ny = (ny - 1 + height) % height;
            case EAST  -> nx = (nx + 1) % width;
            case WEST  -> nx = (nx - 1 + width) % width;
        }
        return new Cell(nx, ny);
    }
}