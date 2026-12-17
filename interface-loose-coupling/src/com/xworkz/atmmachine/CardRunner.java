package com.xworkz.atmmachine;

public class CardRunner {

    public static void main(String[] args) {

        Card card = new CanaraBank();
        card.insert();

        Card card1 = new SbiBank();
        card1.insert();

        Card card2 = new UnionBank();
        card2.insert();

        Card card3 = new AxisBank();
        card3.insert();

        Card card4 = new IciciBank();
        card4.insert();
    }
}
