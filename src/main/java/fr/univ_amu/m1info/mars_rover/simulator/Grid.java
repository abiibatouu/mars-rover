package fr.univ_amu.m1info.mars_rover.simulator;

import fr.univ_amu.m1info.mars_rover.input.Direction;

/** API de grille pour calculer le prochain déplacement. */
interface Grid {
    int width();
    int height();

    /** Calcule la prochaine coordonnée en avançant d'une case dans dir.
     *  Retourne null si le mouvement sort de la grille (cas rectangulaire). */
    Cell next(Cell current, Direction dir);

    /** Petite structure interne pour les coordonnées. */
    record Cell(int x, int y) {}
}