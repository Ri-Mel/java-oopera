package ru.practicum.opera;

class Opera extends MusicalShow {
    private int choirSize;

    public Opera(String title, int duration, String musicAuthor, String librettoText, int choirSize) {
        super(title, duration, musicAuthor, librettoText);
        this.choirSize = choirSize;
    }
}