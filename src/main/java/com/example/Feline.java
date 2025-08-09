package com.example;

import java.util.List;

public class Feline extends Animal implements Predator {

    @Override
    public List<String> eatMeat() throws Exception {
        return getFood("Хищник");
    }

    @Override
    public String getFamily() {
        return "Кошачьи";
    }

    public int getKittens() throws Exception {
        return getKittens(1);
    }

    public int getKittens(int kittensCount) throws Exception {
        if (kittensCount >= 0) {
            return kittensCount;
        } else { throw new Exception("Неверно указано количество котят");
        }
    }

}
