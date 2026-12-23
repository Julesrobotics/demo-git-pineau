package org.sebsy.compta.infra;

public class Env {

    public static String required(String name) {

        String value = System.getenv(name);//recuperer la variable d'environement

        if (value == null || value.isBlank()) {// verifier si la variable est nul ou vide
            throw new IllegalStateException(
                    "Variable d'environnement manquante : " + name//pour declencher une erreur
            );
        }

        return value;
    }
}