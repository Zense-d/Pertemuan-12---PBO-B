public class Hewan extends MakhlukHidup {
    private String jenis;

    public Hewan(String nama, int umur, String jenis) {
        super(nama, umur);
        this.jenis = jenis;
    }

    @Override
    public void bernapas() {
        System.out.println(nama + " bernapas menggunakan paru-paru/insang (tergantung spesies).");
    }

    @Override
    public void tumbuh() {
        System.out.println(nama + " tumbuh secara fisik dan insting berburu.");
    }
}