public class Sob {
    private int idSoba;
    private String jmeno;
    private int energie;
    private boolean aktivni;
    private String postroj;

    public Sob(int idSoba, String jmeno, int energie, boolean aktivni, String postroj) {
        this.idSoba = idSoba;
        this.jmeno = jmeno;
        this.energie = energie;
        this.aktivni = aktivni;
        this.postroj = postroj;
    }

    public int getIdSoba() {
        return idSoba;
    }

    public void setIdSoba(int idSoba) {
        this.idSoba = idSoba;
    }

    public String getJmeno() {
        return jmeno;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public int getEnergie() {
        return energie;
    }

    public void setEnergie(int energie) {
        this.energie = energie;
    }

    public boolean isAktivni() {
        return aktivni;
    }

    public void setAktivni(boolean aktivni) {
        this.aktivni = aktivni;
    }

    public String getPostroj() {
        return postroj;
    }

    public void setPostroj(String postroj) {
        this.postroj = postroj;
    }

    @Override
    public String toString() {
        return "Sob{" +
                "idSoba=" + idSoba +
                ", jmeno='" + jmeno + '\'' +
                ", energie=" + energie +
                ", aktivni=" + aktivni +
                ", postroj='" + postroj + '\'' +
                '}';
    }
}
