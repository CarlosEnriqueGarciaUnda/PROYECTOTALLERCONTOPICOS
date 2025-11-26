package model;

public class Municipios {

    private int identidad;
    private int idMunicipio;
    private String nomMunicipio;

    public Municipios() {}

    public Municipios(int identidad, int idMunicipio, String nomMunicipio) {
        this.identidad = identidad;
        this.idMunicipio = idMunicipio;
        this.nomMunicipio = nomMunicipio;
    }

    public int getIdentidad() {
        return identidad;
    }

    public void setIdentidad(int identidad) {
        this.identidad = identidad;
    }

    public int getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(int idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public String getNomMunicipio() {
        return nomMunicipio;
    }

    public void setNomMunicipio(String nomMunicipio) {
        this.nomMunicipio = nomMunicipio;
    }
}
