import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class SimulasiHutan {
    private List<Animal> animals;
    private int step;

    // Constructor: Menyiapkan populasi awal
    public SimulasiHutan() {
        animals = new ArrayList<>();
        step = 0;
        
        // Menambahkan beberapa hewan awal
        for(int i=0; i<5; i++) animals.add(new Fox());   // 5 Rubah
        for(int i=0; i<10; i++) animals.add(new Rabbit()); // 10 Kelinci
    }

    // Method Main untuk menjalankan di BlueJ
    public static void main(String[] args) {
        SimulasiHutan hutan = new SimulasiHutan();
        hutan.jalankanSimulasi(10); // Jalankan 10 langkah waktu
    }

    public void jalankanSimulasi(int jumlahLangkah) {
        System.out.println("=== MULAI SIMULASI HUTAN ===");
        System.out.println("Populasi Awal: " + animals.size() + " hewan.");
        
        for(int i = 1; i <= jumlahLangkah; i++) {
            simulateOneStep();
            
           if(animals.isEmpty()) {
                System.out.println("\n⚠️ Semua hewan telah mati. Simulasi berhenti.");
                break;
            }
            
            try { Thread.sleep(500); } catch(Exception e) {} 
        }
        
        System.out.println("\n=== SIMULASI SELESAI ===");
    }

    public void simulateOneStep() {
        step++;
        System.out.println("\n--- LANGKAH KE-" + step + " ---");
        
        List<Animal> newAnimals = new ArrayList<>();
        
        Iterator<Animal> it = animals.iterator();
        while(it.hasNext()) {
            Animal animal = it.next();
            
            animal.act(animals, newAnimals);
            
            if(!animal.isAlive()) {
                it.remove();
            }
        }

        animals.addAll(newAnimals);

        hitungPopulasi();
    }

    private void hitungPopulasi() {
        int kelinci = 0;
        int rubah = 0;
        for(Animal a : animals) {
            if(a instanceof Rabbit) kelinci++;
            else if(a instanceof Fox) rubah++;
        }
        System.out.println("📊 Status: " + kelinci + " Kelinci | " + rubah + " Rubah");
    }
}