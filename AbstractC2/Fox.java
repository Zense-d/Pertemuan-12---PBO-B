import java.util.List;
import java.util.Random;
import java.util.Iterator;

public class Fox extends Animal {
    private static final int MAX_AGE = 15;
    private static final int FOOD_VALUE = 3;
    private int foodLevel;
    private Random rand = new Random();

    public Fox() {
        super();
        this.foodLevel = 5; 
    }

    @Override
    public void act(List<Animal> currentPopulation, List<Animal> newAnimals) {
        incrementAge();
        foodLevel--;

        if(age > MAX_AGE || foodLevel <= 0) {
            setDead();
            System.out.println(age > MAX_AGE ? "Rubah mati tua." : "Rubah mati kelaparan.");
        } else {
            mencariMakan(currentPopulation);
            if(rand.nextInt(100) < 10) { 
                newAnimals.add(new Fox());
                System.out.println("Rubah melahirkan anak.");
            }
        }
    }

    private void mencariMakan(List<Animal> populasi) {
        Iterator<Animal> it = populasi.iterator();
        
        while(it.hasNext()) {
            Animal mangsa = it.next();
            
            if(mangsa instanceof Rabbit && mangsa.isAlive() && rand.nextInt(100) < 15) {
                
                mangsa.setDead();
                this.foodLevel += FOOD_VALUE;
                
                System.out.println("Rubah memakan Kelinci.");
                
                return;
            }
        
        }
    }
}