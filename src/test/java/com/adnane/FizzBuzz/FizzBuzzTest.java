package com.adnane.FizzBuzz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class FizzBuzzTest {
    @Test
    void quand_le_nombre_nest_pas_devisible_par_3_et_5_return_le_nombre_simple () {
        FizzBuzz f = new FizzBuzz() ;
        int nbr = Integer.parseInt(f.FizzBuzzde(1));
        assertEquals(1,nbr,"l'element suivant doit etre un nombre");
    }
    @Test
    void quand_le_nombre_est_devisible_par_3_return_Fizz () {
        FizzBuzz f = new FizzBuzz() ;
        String fizz = f.FizzBuzzde(3);
        assertEquals("Fizz",fizz,"l'element suivant doit etre  Fizz");
    }
    @Test
    void quand_le_nombre_est_devisible_par_5_return_Buzz () {
        FizzBuzz f = new FizzBuzz() ;
        String buzz = f.FizzBuzzde(5);
        assertEquals("Buzz",buzz,"l'element suivant doit etre  Buzz");
    }
    @Test
    void quand_le_nombre_est_devisible_par_3_et_5_return_FizzBuzz () {
        FizzBuzz f = new FizzBuzz() ;
        String fizzbuzz = f.FizzBuzzde(15);
        assertEquals("FizzBuzz",fizzbuzz,"l'element suivant doit etre  FizzBuzz");
    }

}
