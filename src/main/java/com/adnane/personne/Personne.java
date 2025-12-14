package com.adnane.personne;

public class Personne {
    public Orientation tourner(int nbr) {
        switch (nbr % 4) {
            case 0:
                return Orientation.NORD;
            case 1:
                return Orientation.EST;
            case 2:
                return Orientation.WEST;
            case 3:
                return Orientation.OUEST;
        }
        return null;
    }
}