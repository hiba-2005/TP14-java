/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bean;

/**
 * Entité Utilisateur
 */
public class Utilisateur implements Identifiable {

    private static int counter = 0;
    private final int id = ++counter;

    private String login;
    private String password;
    private Profile profile;

    // Constructeur vide
    public Utilisateur() {
    }

    // Constructeur avec paramètres
    public Utilisateur(String login, String password, Profile profile) {
        this.login = login;
        this.password = password;
        this.profile = profile;
    }

    // Implémentation de Identifiable
    @Override
    public int getId() {
        return id;
    }

    // Getters & Setters
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    // Affichage console
    @Override
    public String toString() {
        String profileCode = (profile == null) ? "null" : profile.getCode();
        return "Utilisateur{id=" + id +
               ", login='" + login + '\'' +
