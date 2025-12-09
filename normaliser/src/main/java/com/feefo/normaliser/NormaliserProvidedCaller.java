package com.feefo.normaliser;

public class NormaliserProvidedCaller {
    public static void main(String[] args){

        String jt = "Java Engineer";
        Normaliser n = new Normaliser();
        String normalisedTitle = n.normalise(jt);
        System.out.println(normalisedTitle);

        jt = "c# Engineer";
        normalisedTitle = n.normalise(jt);
        System.out.println(normalisedTitle);

        jt = "Chief Accountant";
        normalisedTitle = n.normalise(jt);
        System.out.println(normalisedTitle);

    }
}


