import java.util.List;
import java.util.Random;

public class Rabbit extends Animal {
    private static final int MAX_AGE = 10; // Umur maksimal kelinci
    private Random rand = new Random();

    public Rabbit() {
        super();
    }

    @Override
    public void act(List<Animal> currentPopulation, List<Animal> newAnimals) {
        incrementAge();
        
        if(age > MAX_AGE) {
            setDead();
            System.out.println("Seekor Kelinci mati karena tua.");
        } else {

            if(rand.nextInt(100) < 30) { 
                int jumlahAnak = rand.nextInt(3) + 1;
                for(int i=0; i<jumlahAnak; i++) {
                    newAnimals.add(new Rabbit());
                }
                System.out.println("Kelinci melahirkan " + jumlahAnak + " anak.");
            }
        }
    }
}