/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;
import bean.Identifiable;


/**
 * Entité Profile (rôle utilisateur)
 */
public class Profile implements Identifiable {

    private static int counter = 0;
    private final int id = ++counter;

    private String code;
    private String description;

    // Constructeur vide
    public Profile() {
    }

    // Constructeur avec paramètres
    public Profile(String code, String description) {
        this.code = code;
        this.description = description;
    }

    // Implémentation de Identifiable
    @Override
    public int getId() {
        return id;
    }

    // Getters & Setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Affichage lisible
    @Override
    public String toString() {
        return "Profile{id=" + id +
               ", code='" + code + '\'' +
               ", description='" + description + '\'' +
               '}';
    }
}
