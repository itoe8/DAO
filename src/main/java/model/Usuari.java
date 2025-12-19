package model;

public class Usuari {
    private String usuari;
    private String password;
    private String nomComplet;

    public Usuari() { }

    public Usuari(String usuari, String password, String nomCompleto) {
        this.usuari = usuari;
        this.password = password;
        this.nomComplet = nomCompleto;
    }

    public String getUsuari() {
        return usuari;
    }

    public void setUsuari(String usuari) {
        this.usuari = usuari;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    @Override
    public String toString() {
        return "Usuari{" +
                "usuari='" + usuari + '\'' +
                ", nomComplet='" + nomComplet + '\'' +
                '}';
    }
}
