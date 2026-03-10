package com.example.demo.repository.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Random;

public class AttemptInfo {

    public static int[] number = new int[4];

    @JsonProperty("number")
    private int attempt;

    @JsonProperty("bulls")
    int bik = 0;

    @JsonProperty("cows")
    int cow = 0;

    public AttemptInfo(int num){
        attempt = num;
        int[] numlist = new int[] {num/1000, num/100%10, num/10%10, num%10};
        if(num>9999 || numlist[0]==numlist[1] || numlist[0]==numlist[2] || numlist[0]== numlist[3] ||
                numlist[1]==numlist[2] || numlist[1]==numlist[3] || numlist[2]==numlist[3]){
            bik=-1;
            cow=-1;
            return;
        }
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (numlist[i] == number[j]) {
                    if (i == j) {
                        bik++;
                    } else {
                        cow++;
                    }
                }
            }

        }
    }

    public void newNumber() {
        Random random = new Random();
        boolean flag;
        for (int i = 0; i < 4; i++) {
            flag = true;
            while (flag) {
                number[i] = random.nextInt(10);
                flag = false;
                for (int j = 0; j < i; j++) {
                    if (number[i]==number[j]) flag = true;
                }
            }
        }
    }

    public int getNum(){
        return number[0]*1000+number[1]*100+number[2]*10+number[3];
    }

    public int getBik() {
        return bik;
    }

    public int getCow() {
        return cow;
    }
}
