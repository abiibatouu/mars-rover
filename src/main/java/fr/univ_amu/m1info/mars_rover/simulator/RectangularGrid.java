package fr.univ_amu.m1info.mars_rover.simulator;

import fr.univ_amu.m1info.mars_rover.input.Direction;

/** Grille rectangulaire: sortir => null (destruction). */
final class RectangularGrid implements Grid {
    private final int width;
    private final int height;

    RectangularGrid(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override public int width() { return width; }
    @Override public int height() { return height; }

    @Override
    public Cell next(Cell c, Direction d) {
        int nx = c.x(), ny = c.y();
        switch (d) {
            case NORTH -> ny++;
            case SOUTH -> ny--;
            case EAST  -> nx++;
            case WEST  -> nx--;
        }
        if (nx < 0 || ny < 0 || nx >= width || ny >= height) return null;
        return new Cell(nx, ny);
    }
}