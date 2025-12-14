package com.adnane.FizzBuzz;

public class FizzBuzz {
    public String FizzBuzzde (int nbr){
        if (nbr % 3 == 0 && nbr % 5 == 0) {
            return "FizzBuzz";
        }

        if (nbr % 3 == 0) {
            return "Fizz";
        }

        if (nbr % 5 == 0) {
            return "Buzz";
        }
        return ""+nbr ;
    }
}
