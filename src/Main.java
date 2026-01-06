public class Main {
    public static void main(String[] args) {

        Farm farm1 = new Farm(
                "Бишкек",
                new Cow[]{
                        new Cow("Cow1", 4, "Кара", 300),
                        new Cow("Cow2", 5, "Ак", 320),
                        new Cow("Cow3", 3, "Кызыл", 280),
                        new Cow("Cow4", 6, "Кара", 350),
                        new Cow("Cow5", 2, "Ак", 260)
                },
                new Horse[]{
                        new Horse("Horse1", 5, "Кара", 400),
                        new Horse("Horse2", 4, "Коңур", 380)
                },
                new Sheep[]{
                        new Sheep("Sheep1", 2, "Ак", 40),
                        new Sheep("Sheep2", 3, "Кара", 45),
                        new Sheep("Sheep3", 1, "Ак", 35)
                },
                "Айжигит"
        );

        Farm farm2 = new Farm(
                "Ош",
                new Cow[]{ new Cow("CowA", 4, "Кара", 310) },
                new Horse[]{ new Horse("HorseA", 6, "Коңур", 420) },
                new Sheep[]{ new Sheep("SheepA", 2, "Ак", 42) },
                "Бакыт"
        );

        System.out.println(farm1);
        System.out.println("------------");
        System.out.println(farm2);
    }
}
