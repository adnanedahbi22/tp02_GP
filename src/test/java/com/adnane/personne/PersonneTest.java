package com.adnane.personne;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class PersonneTest {
    @Test
    void quand_orientation_tourner_vers_1_return_Est () {
        Personne p = new Personne();
        Orientation actuelorientation =  p.tourner(1);
        //assertThat(actualorientation).isEqualTo(Orientation.NORD);
        assertEquals(Orientation.EST, actuelorientation,"The orientation after turning should be EST.");
    }
    @Test
    void quand_orientation_tourner_vers_2_return_Sud () {
        Personne p = new Personne() ;
        Orientation actuelorientation =  p.tourner(2);
        assertEquals(Orientation.WEST, actuelorientation, "The orientation after turning should be NORD.");
    }
    @Test
    void quand_orientation_tourner_vers_3_return_Ouest () {
        Personne p = new Personne() ;
        Orientation actuelorientation =  p.tourner(3);
        assertEquals(Orientation.OUEST, actuelorientation, "The orientation after turning should be OUEST.");
    }
    @Test
    void quand_orientation_tourner_vers_4_return_Nord () {
        Personne p = new Personne() ;
        Orientation actuelorientation = p.tourner(4);
        assertEquals(Orientation.NORD, actuelorientation, "The orientation after turning should be OUEST.");
    }
}
