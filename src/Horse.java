public class Horse {
    String name;
    int age;
    String colour;
    double weight;

    public Horse(String name, int age, String colour, double weight) {
        this.name = name;
        this.age = age;
        this.colour = colour;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Horse{name='" + name + "', age=" + age +
                ", colour='" + colour + "', weight=" + weight + "}";
    }
}
