package model;

public class Discapacidad {

    private int entidad;
    private int mun;
    private int loc;

    private String pconDisc;
    private String pcdiscMot;
    private String pcdiscVis;
    private String pcdiscLeng;
    private String pcdiscAud;
    private String pcdiscMot2;
    private String pcdiscMen;

    private String pconLimi;
    private String pclimCsb;
    private String pclimVis;
    private String pclimHaco;
    private String pclimOaud;
    private String pclimMot2;
    private String pclimReCo;
    private String pclimPmen;

    private String psindLim;

    public Discapacidad() {}

    public Discapacidad(int entidad, int mun, int loc, String pconDisc, String pcdiscMot, String pcdiscVis,
            String pcdiscLeng, String pcdiscAud, String pcdiscMot2, String pcdiscMen, String pconLimi,
            String pclimCsb, String pclimVis, String pclimHaco, String pclimOaud, String pclimMot2,
            String pclimReCo, String pclimPmen, String psindLim) {

        this.entidad = entidad;
        this.mun = mun;
        this.loc = loc;

        this.pconDisc = pconDisc;
        this.pcdiscMot = pcdiscMot;
        this.pcdiscVis = pcdiscVis;
        this.pcdiscLeng = pcdiscLeng;
        this.pcdiscAud = pcdiscAud;
        this.pcdiscMot2 = pcdiscMot2;
        this.pcdiscMen = pcdiscMen;

        this.pconLimi = pconLimi;
        this.pclimCsb = pclimCsb;
        this.pclimVis = pclimVis;
        this.pclimHaco = pclimHaco;
        this.pclimOaud = pclimOaud;
        this.pclimMot2 = pclimMot2;
        this.pclimReCo = pclimReCo;
        this.pclimPmen = pclimPmen;

        this.psindLim = psindLim;
    }

    // Getters / Setters
    public int getEntidad() { return entidad; }
    public void setEntidad(int entidad) { this.entidad = entidad; }

    public int getMun() { return mun; }
    public void setMun(int mun) { this.mun = mun; }

    public int getLoc() { return loc; }
    public void setLoc(int loc) { this.loc = loc; }

    public String getPconDisc() { return pconDisc; }
    public void setPconDisc(String pconDisc) { this.pconDisc = pconDisc; }

    public String getPcdiscMot() { return pcdiscMot; }
    public void setPcdiscMot(String pcdiscMot) { this.pcdiscMot = pcdiscMot; }

    public String getPcdiscVis() { return pcdiscVis; }
    public void setPcdiscVis(String pcdiscVis) { this.pcdiscVis = pcdiscVis; }

    public String getPcdiscLeng() { return pcdiscLeng; }
    public void setPcdiscLeng(String pcdiscLeng) { this.pcdiscLeng = pcdiscLeng; }

    public String getPcdiscAud() { return pcdiscAud; }
    public void setPcdiscAud(String pcdiscAud) { this.pcdiscAud = pcdiscAud; }

    public String getPcdiscMot2() { return pcdiscMot2; }
    public void setPcdiscMot2(String pcdiscMot2) { this.pcdiscMot2 = pcdiscMot2; }

    public String getPcdiscMen() { return pcdiscMen; }
    public void setPcdiscMen(String pcdiscMen) { this.pcdiscMen = pcdiscMen; }

    public String getPconLimi() { return pconLimi; }
    public void setPconLimi(String pconLimi) { this.pconLimi = pconLimi; }

    public String getPclimCsb() { return pclimCsb; }
    public void setPclimCsb(String pclimCsb) { this.pclimCsb = pclimCsb; }

    public String getPclimVis() { return pclimVis; }
    public void setPclimVis(String pclimVis) { this.pclimVis = pclimVis; }

    public String getPclimHaco() { return pclimHaco; }
    public void setPclimHaco(String pclimHaco) { this.pclimHaco = pclimHaco; }

    public String getPclimOaud() { return pclimOaud; }
    public void setPclimOaud(String pclimOaud) { this.pclimOaud = pclimOaud; }

    public String getPclimMot2() { return pclimMot2; }
    public void setPclimMot2(String pclimMot2) { this.pclimMot2 = pclimMot2; }

    public String getPclimReCo() { return pclimReCo; }
    public void setPclimReCo(String pclimReCo) { this.pclimReCo = pclimReCo; }

    public String getPclimPmen() { return pclimPmen; }
    public void setPclimPmen(String pclimPmen) { this.pclimPmen = pclimPmen; }

    public String getPsindLim() { return psindLim; }
    public void setPsindLim(String psindLim) { this.psindLim = psindLim; }

}
