public class Sheep {
    String name;
    int age;
    String colour;
    double weight;

    public Sheep(String name, int age, String colour, double weight) {
        this.name = name;
        this.age = age;
        this.colour = colour;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Sheep{name='" + name + "', age=" + age +
                ", colour='" + colour + "', weight=" + weight + "}";
    }
}
