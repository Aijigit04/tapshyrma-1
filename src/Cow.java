public class Cow {
    String name;
    int age;
    String colour;
    double weight;

    public Cow(String name, int age, String colour, double weight) {
        this.name = name;
        this.age = age;
        this.colour = colour;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Cow{name='" + name + "', age=" + age +
                ", colour='" + colour + "', weight=" + weight + "}";
    }
}
