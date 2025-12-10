public class MainProgram {

    public static void main(String[] args) {
        
        System.out.println("=== PROGRAM SIMULASI MAKHLUK HIDUP ===");
        System.out.println("======================================");

        MakhlukHidup orang = new Manusia("Budi", 25);
        
        MakhlukHidup kucing = new Hewan("Momo", 3, "Karnivora");
        
        MakhlukHidup bunga = new Tumbuhan("Anggrek", 1);

        System.out.println("\n[Tes Objek 1: Manusia]");
        orang.infoUmum();  
        orang.bernapas();   
        orang.tumbuh();    

        System.out.println("\n[Tes Objek 2: Hewan]");
        kucing.infoUmum();
        kucing.bernapas();
        kucing.tumbuh();

        System.out.println("\n[Tes Objek 3: Tumbuhan]");
        bunga.infoUmum();
        bunga.bernapas();
        bunga.tumbuh();
        
        System.out.println("\n======================================");
    }
}