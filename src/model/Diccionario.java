package model;

public class Diccionario {

    private String mnem;
    private String indicador;
    private String descripcion;
    private String rangos;
    private int longitud;

    public Diccionario() {
    }

    public Diccionario(String mnem, String indicador, String descripcion, String rangos, int longitud) {
        this.mnem = mnem;
        this.indicador = indicador;
        this.descripcion = descripcion;
        this.rangos = rangos;
        this.longitud = longitud;
    }

    public String getMnem() {
        return mnem;
    }

    public void setMnem(String mnem) {
        this.mnem = mnem;
    }

    public String getIndicador() {
        return indicador;
    }

    public void setIndicador(String indicador) {
        this.indicador = indicador;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getRangos() {
        return rangos;
    }

    public void setRangos(String rangos) {
        this.rangos = rangos;
    }

    public int getLongitud() {
        return longitud;
    }

    public void setLongitud(int longitud) {
        this.longitud = longitud;
    }
}
