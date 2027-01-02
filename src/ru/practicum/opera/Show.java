package ru.practicum.opera;

import java.util.ArrayList;

class Show {
    private String title;
    private int duration;
    private ArrayList<Actor> listOfActors = new ArrayList<>();

    public Show(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }

    public void printListOfActors() {
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }
    public void addActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println("Такой актер уже есть!");
        } else {
            listOfActors.add(actor);
        }
    }

    public void replaceActor (Actor newActor, String surname) {
        for (int i = 0; i < listOfActors.size(); i++) {
            if (listOfActors.get(i).getSurname().equals(surname)) {
                listOfActors.set(i, newActor);
                return;
            }
        }
        System.out.println("Актёра с фамилией " + surname + " в этом спектакле нет!");
    }
}