package ru.practicum.opera;

public class Theatre {
    public static void main(String[] args) {

        Actor karina = new Actor("Карина", "Горева", Gender.FEMALE, 168.2);
        Actor nikita = new Actor("Никита", "Кирпичёв", Gender.MALE, 188.0);
        Actor zaxar = new Actor("Захар", "Соколов", Gender.MALE, 176.4);

        Director pavel = new Director("Павел", "Походин", Gender.MALE, 99);
        Director leon = new Director("Леон", "Смирнов", Gender.MALE, 101);

        String musicAuthor = "Петр Музыков";
        String choreographer = "Григорий Шляпков";

        Show show = new Show("В море", 120);
        Opera opera = new Opera("Кармен", 120, musicAuthor, "Цыганка Кармен, страстная и " +
                "свободолюбивая, вступает в конфликт с сержантом доном Хозе — между ними вспыхивает любовь, но " +
                "Кармен не способна на верность, а в финале Хозе убивает её из ревности.", 15);
        Ballet ballet = new Ballet("Щелкунчик", 150, musicAuthor, "На новогоднем празднике " +
                "в доме Штальбаумов крёстный Дроссельмейер дарит девочке Мари забавную куклу — Щелкунчика, " +
                "а в волшебную ночь под ёлкой он оживает, сражается с Мышиным королём и превращается " +
                "в прекрасного Принца.", choreographer);

        show.addActor(karina);
        show.addActor(nikita);

        opera.addActor(zaxar);
        opera.addActor(karina);

        ballet.addActor(zaxar);
        ballet.addActor(karina);
        ballet.addActor(nikita);

        System.out.println("\nСпектакль: \"В море\"");
        show.printListOfActors();
        System.out.println("\nСпектакль: \"Кармен\"");
        opera.printListOfActors();
        System.out.println("\nСпектакль: \"Щелкунчик\"");
        ballet.printListOfActors();

        System.out.println("\nРежиссёры театра:");
        System.out.println(pavel);
        System.out.println(leon);

        System.out.println("\nЗамена актера в опере: Кирпичёв Никита вместо Соколова Захара.");
        System.out.println("Спектакль: \"Кармен\"");
        opera.replaceActor(nikita, "Соколов");
        opera.printListOfActors();

        System.out.println("\nЗамена несуществующего актера в спектакле.");
        show.replaceActor(nikita, "Соколов");

        System.out.println("\nЛибретто оперы \"Кармен\"");
        opera.printLibrettoText();
        System.out.println("\nЛибретто балета \"Щелкунчик\"");
        ballet.printLibrettoText();
    }
}