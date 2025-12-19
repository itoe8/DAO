package model;

/**
 * Classe que representa un proveïdor.
 * Conté informació com codi, CIF, raó social, adreça, municipi, persona de contacte i telèfon.
 * Inclou getters i setters per a tots els atributs.
 * 
 * @author David Díaz Hernández
 * @version 1.0
 * @created 27-oct.-2025 16:01:16
 */
public class Proveidor {

    // -----------------
    // Atributs
    // -----------------
    public String cif;
    public String codiProveidor;
    public String liniaAdreça;
    public Municipi municipi;
    public String personaContacte;
    public String raoSocial;
    public int telefon;

    // -----------------
    // Constructors
    // -----------------
    public Proveidor() {
    }

    public Proveidor(String codiProveidor) {
        this.codiProveidor = codiProveidor;
    }
    
    

    public void finalize() throws Throwable {
    }

    // -----------------
    // Getters
    // -----------------
    public String getcif() {
        return cif;
    }

    public String getcodiProveidor() {
        return codiProveidor;
    }

    public String getliniaAdreça() {
        return liniaAdreça;
    }

    public Municipi getmunicipi() {
        return municipi;
    }

    public String getpersonaContacte() {
        return personaContacte;
    }

    public String getraoSocial() {
        return raoSocial;
    }

    public int gettelefon() {
        return telefon;
    }

    // -----------------
    // Setters
    // -----------------
    public void setcif(String newVal) {
        cif = newVal;
    }

    public void setcodiProveidor(String newVal) {
        codiProveidor = newVal;
    }

    public void setliniaAdreça(String newVal) {
        liniaAdreça = newVal;
    }

    public void setmunicipi(Municipi newVal) {
        municipi = newVal;
    }

    public void setpersonaContacte(String newVal) {
        personaContacte = newVal;
    }

    public void setraoSocial(String newVal) {
        raoSocial = newVal;
    }

    public void settelefon(int newVal) {
        telefon = newVal;
    }
}