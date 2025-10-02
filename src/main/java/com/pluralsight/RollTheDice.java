package com.pluralsight;

import java.sql.SQLOutput;

public class RollTheDice {
    public static void main(String[] args) {
        Dice dice = new Dice();
        int twoCount= 0;
        int fourCount=0;
        int sixCount=0;
        int sevenCount=0;


        System.out.println("Roll the dice!");
        for (int i = 0;i<=100;i++){
           int roll1 = dice.rollD6();
           int roll2 = dice.rollD6();
           int sumDice = roll1 + roll2;
           switch(sumDice){
               case 2:
                   twoCount++;
                   break;
               case 4:
                   fourCount++;
                   break;
               case 6:
                   sixCount++;
                   break;
               case 7:
                   sevenCount++;
           }

            System.out.printf("Roll %d: [%d] - [%d] Sum: %d\n",i,roll1,roll2,sumDice);

        }
        System.out.printf("Two Count: %d\nFour Count: %d\nSix Count: %d\nSeven Count: %d",twoCount,fourCount,sixCount,sevenCount);
    }
}
