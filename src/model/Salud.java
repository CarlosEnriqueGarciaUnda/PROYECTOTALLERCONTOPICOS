package model;

public class Salud {

    private int entidad;
    private int mun;
    private int loc;
    private String psinder;
    private String pderSS;
    private String pderIMSS;
    private String pderISTE;
    private String pderISTEE;
    private String pafilPDOM;
    private String pderSEGP;
    private String pderIMSSB;
    private String pafilIPRIV;
    private String pafilOTRAI;

    public Salud() {
    }

    public Salud(int entidad, int mun, int loc, String psinder, String pderSS, 
                 String pderIMSS, String pderISTE, String pderISTEE, 
                 String pafilPDOM, String pderSEGP, String pderIMSSB, 
                 String pafilIPRIV, String pafilOTRAI) {

        this.entidad = entidad;
        this.mun = mun;
        this.loc = loc;
        this.psinder = psinder;
        this.pderSS = pderSS;
        this.pderIMSS = pderIMSS;
        this.pderISTE = pderISTE;
        this.pderISTEE = pderISTEE;
        this.pafilPDOM = pafilPDOM;
        this.pderSEGP = pderSEGP;
        this.pderIMSSB = pderIMSSB;
        this.pafilIPRIV = pafilIPRIV;
        this.pafilOTRAI = pafilOTRAI;
    }

    // GETTERS Y SETTERS

    public int getEntidad() { return entidad; }
    public void setEntidad(int entidad) { this.entidad = entidad; }

    public int getMun() { return mun; }
    public void setMun(int mun) { this.mun = mun; }

    public int getLoc() { return loc; }
    public void setLoc(int loc) { this.loc = loc; }

    public String getPsinder() { return psinder; }
    public void setPsinder(String psinder) { this.psinder = psinder; }

    public String getPderSS() { return pderSS; }
    public void setPderSS(String pderSS) { this.pderSS = pderSS; }

    public String getPderIMSS() { return pderIMSS; }
    public void setPderIMSS(String pderIMSS) { this.pderIMSS = pderIMSS; }

    public String getPderISTE() { return pderISTE; }
    public void setPderISTE(String pderISTE) { this.pderISTE = pderISTE; }

    public String getPderISTEE() { return pderISTEE; }
    public void setPderISTEE(String pderISTEE) { this.pderISTEE = pderISTEE; }

    public String getAfilPDOM() { return pafilPDOM; }
    public void setAfilPDOM(String pafilPDOM) { this.pafilPDOM = pafilPDOM; }

    public String getPderSEGP() { return pderSEGP; }
    public void setPderSEGP(String pderSEGP) { this.pderSEGP = pderSEGP; }

    public String getPderIMSSB() { return pderIMSSB; }
    public void setPderIMSSB(String pderIMSSB) { this.pderIMSSB = pderIMSSB; }

    public String getAfilIPRIV() { return pafilIPRIV; }
    public void setAfilIPRIV(String pafilIPRIV) { this.pafilIPRIV = pafilIPRIV; }

    public String getAfilOTRAI() { return pafilOTRAI; }
    public void setAfilOTRAI(String pafilOTRAI) { this.pafilOTRAI = pafilOTRAI; }
}
