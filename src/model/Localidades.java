package model;

public class Localidades {

    private int identidad;
    private int idMunicipio;
    private int idLocalidad;
    private String nomLoc;
    private String longitud;
    private String latitud;
    private String altitud;
    private int pobTot;
    private int pobFem;
    private int pobMas;

    public Localidades() {
    }

    public Localidades(int identidad, int idMunicipio, int idLocalidad, String nomLoc,
                       String longitud, String latitud, String altitud,
                       int pobTot, int pobFem, int pobMas) {
        this.identidad = identidad;
        this.idMunicipio = idMunicipio;
        this.idLocalidad = idLocalidad;
        this.nomLoc = nomLoc;
        this.longitud = longitud;
        this.latitud = latitud;
        this.altitud = altitud;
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

    public int getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(int idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public int getIdLocalidad() {
        return idLocalidad;
    }

    public void setIdLocalidad(int idLocalidad) {
        this.idLocalidad = idLocalidad;
    }

    public String getNomLoc() {
        return nomLoc;
    }

    public void setNomLoc(String nomLoc) {
        this.nomLoc = nomLoc;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getAltitud() {
        return altitud;
    }

    public void setAltitud(String altitud) {
        this.altitud = altitud;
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
