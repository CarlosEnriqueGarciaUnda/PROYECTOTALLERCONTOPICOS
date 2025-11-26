package model;

public class Entidades {

    private int identidad;
    private String nomEntidad;
    private int pobTot;
    private int pobFem;
    private int pobMas;

    public Entidades() {
    }

    public Entidades(int identidad, String nomEntidad, int pobTot, int pobFem, int pobMas) {
        this.identidad = identidad;
        this.nomEntidad = nomEntidad;
        this.pobTot = pobTot;
        this.pobFem = pobFem;
        this.pobMas = pobMas;
    }

    public int getIdentidad() {
        return identidad;
    }

    public void setIdentidad(int identidad) {
        this.identidad = identidad;
    }

    public String getNomEntidad() {
        return nomEntidad;
    }

    public void setNomEntidad(String nomEntidad) {
        this.nomEntidad = nomEntidad;
    }

    public int getPobTot() {
        return pobTot;
    }

    public void setPobTot(int pobTot) {
        this.pobTot = pobTot;
    }

    public int getPobFem() {
        return pobFem;
    }

    public void setPobFem(int pobFem) {
        this.pobFem = pobFem;
    }

    public int getPobMas() {
        return pobMas;
    }

    public void setPobMas(int pobMas) {
        this.pobMas = pobMas;
    }
}
