import java.util.List;

public abstract class Animal {
    protected int age;
    protected boolean alive;
    
    public Animal() {
        this.age = 0;
        this.alive = true;
    }

    public abstract void act(List<Animal> currentPopulation, List<Animal> newAnimals);

    public void setDead() {
        alive = false;
    }

    public boolean isAlive() {
        return alive;
    }

    public void incrementAge() {
        age++;
    }
    
    public int getAge() {
        return age;
    }
}