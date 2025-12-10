public class Tumbuhan extends MakhlukHidup {
    public Tumbuhan(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    public void bernapas() {
        System.out.println(nama + " bernapas melalui stomata (respirasi seluler).");
    }

    @Override
    public void tumbuh() {
        System.out.println(nama + " tumbuh dengan fotosintesis dan bertambah tinggi.");
    }
}