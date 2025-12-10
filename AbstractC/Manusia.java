public class Manusia extends MakhlukHidup {
    public Manusia(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    public void bernapas() {
        System.out.println(nama + " bernapas menggunakan paru-paru.");
    }

    @Override
    public void tumbuh() {
        System.out.println(nama + " tumbuh berkembang dari bayi hingga dewasa.");
    }
}