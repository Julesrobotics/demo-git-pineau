package org.sebsy.compta;

import org.sebsy.compta.infra.Db;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) throws SQLException {

        try (Connection connexion = Db.dataSource().getConnection();
             Statement statement = connexion.createStatement();
             ResultSet resultat = statement.executeQuery(
                     "SELECT COUNT(*) FROM fournisseur")) {

            System.out.println(connexion.getClass().getName());

            System.out.println(
                    connexion.getMetaData().getDatabaseProductVersion()
            );

            if (resultat.next()) {
                System.out.println(
                        "Nombre de fournisseurs : " + resultat.getInt(1)
                );
            }
        }
    }
}