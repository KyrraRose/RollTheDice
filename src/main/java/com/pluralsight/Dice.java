package com.pluralsight;

public class Dice {
   private int roll;

    //rollNum,diceNum, saving this here for later

    public Dice(){
        //this.rollNum = 0;
        //this.diceNum = 0;
        this.roll = 0;
    }
   /** saving this block for future dice types (d10,d20 etc.)
    * public int rollD6(int diceNum){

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
