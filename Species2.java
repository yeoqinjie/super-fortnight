import java.util.*;

public class Species2 {
    private String species;
    private int population;
    private double growthRate;

    // accessors 
    public String getSpecies() {
        return species;
    }

    public int getPopulation() {
        return population;
    }

    public double getGrowthRate() {
        return growthRate;
    }

    // mutators
    public void setSpecies(String species) {
        this.species = species;
    }

    public void setPopulation(int population) {
        if (population < 0) {
            System.out.println("Population cannot be negative. Setting to 0.");
            this.population = 0;
        } else
            this.population = population;
    }

    public void setGrowthRate(double growthRate) {
        this.growthRate = growthRate;
    }

    public int predictPopulation(int years) {
        return (int) (population + population * growthRate * years / 100);
    }

    @Override
    public String toString() {
        return "Species: " + species + "\n" +
               "Population: " + population + "\n" +
               "Growth Rate: " + growthRate;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Species2 other)) return false;
        return species.equals(other.getSpecies()) &&
               population == other.getPopulation() &&
               growthRate == other.getGrowthRate();
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(species, population, growthRate);
    }
}   
