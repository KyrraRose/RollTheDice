package com.pluralsight;

public class Dice {
   private int rollNum,diceNum,roll;

    public Dice(){
        this.rollNum = 0;
        this.diceNum = 0;
        this.roll = 0;
    }

   /** public int rollD6(int diceNum){

        //int randomNumber = (int)(Math.random() * maxValue) + minValue;
        while (this.rollNum<=this.diceNum){
            this.roll = (int)(Math.random() * 6) + 1;
            this.rollNum++;
        }

    }
    */
   public int rollD6(){

       this.roll = (int)(Math.random() * 6) + 1;
       return this.roll;


   }
}
