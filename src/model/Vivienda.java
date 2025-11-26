package model;

public class Vivienda {

    private int entidad;
    private int mun;
    private int loc;
    private int vivtot;
    private int tvivhab;
    private String tvivpar;
    private String vivpar_hab;
    private String vivparh_cv;
    private String tvivparhab;
    private String vivpar_des;
    private String vivpar_ut;
    private String ocupvivpar;

    public Vivienda() {}

    public Vivienda(int entidad, int mun, int loc,
                    int vivtot, int tvivhab, String tvivpar,
                    String vivpar_hab, String vivparh_cv, String tvivparhab,
                    String vivpar_des, String vivpar_ut, String ocupvivpar) {

        this.entidad = entidad;
        this.mun = mun;
        this.loc = loc;
        this.vivtot = vivtot;
        this.tvivhab = tvivhab;
        this.tvivpar = tvivpar;
        this.vivpar_hab = vivpar_hab;
        this.vivparh_cv = vivparh_cv;
        this.tvivparhab = tvivparhab;
        this.vivpar_des = vivpar_des;
        this.vivpar_ut = vivpar_ut;
        this.ocupvivpar = ocupvivpar;
    }

    // ===== GETTERS & SETTERS =====

    public int getEntidad() { return entidad; }
    public void setEntidad(int entidad) { this.entidad = entidad; }

    public int getMun() { return mun; }
    public void setMun(int mun) { this.mun = mun; }

    public int getLoc() { return loc; }
    public void setLoc(int loc) { this.loc = loc; }

    public int getVivot() { return vivtot; }
    public void setVivtot(int vivtot) { this.vivtot = vivtot; }

    public int getTvihab() { return tvivhab; }
    public void setTvihab(int tvivhab) { this.tvivhab = tvivhab; }

    public String getTvivpar() { return tvivpar; }
    public void setTvivpar(String tvivpar) { this.tvivpar = tvivpar; }

    public String getVivpar_hab() { return vivpar_hab; }
    public void setVivpar_hab(String vivpar_hab) { this.vivpar_hab = vivpar_hab; }

    public String getVivparh_cv() { return vivparh_cv; }
    public void setVivparh_cv(String vivparh_cv) { this.vivparh_cv = vivparh_cv; }

    public String getTvivparhab() { return tvivparhab; }
    public void setTvivparhab(String tvivparhab) { this.tvivparhab = tvivparhab; }

    public String getVivpar_des() { return vivpar_des; }
    public void setVivpar_des(String vivpar_des) { this.vivpar_des = vivpar_des; }

    public String getVivpar_ut() { return vivpar_ut; }
    public void setVivpar_ut(String vivpar_ut) { this.vivpar_ut = vivpar_ut; }

    public String getOcupvivpar() { return ocupvivpar; }
    public void setOcupvivpar(String ocupvivpar) { this.ocupvivpar = ocupvivpar; }
}