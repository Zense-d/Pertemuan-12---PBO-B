public abstract class MakhlukHidup {
    protected String nama;
    protected int umur;

    public MakhlukHidup(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public void infoUmum() {
            System.out.println("Nama: " + nama + ", Umur: " + umur + " tahun");
        }
    
    public abstract void bernapas();
        
    public abstract void tumbuh();
}