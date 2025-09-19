package com.example.demo.java8;

import java.util.function.Predicate; 
class PredicateInterfaceExample6 { 
    public static Predicate<String> hasLengthOf10 = new Predicate<String>() { 
        @Override
        public boolean test(String t) 
        { 
            return t.length() > 10; 
        } 
    }; 
  
    public static void predicate_negate() 
    { 
  
        String lengthGTThan10 = "Thunderstruck is a 2012 children's "
                                + "film starring Kevin Durant"; 
        Predicate<String> negate = hasLengthOf10.negate();
        boolean outcome = negate.test(lengthGTThan10); 
        System.out.println(outcome); 
    } 
    public static void main(String[] args) 
    { 
        predicate_negate(); 
    } 
} 