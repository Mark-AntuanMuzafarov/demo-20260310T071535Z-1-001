package com.example.demo.repository.model;

import jakarta.persistence.*;

@Entity
@Table(name = "attempts")
public class AttemptEntity {
    @Column(name = "your num")
    private int num;

    @Column(name = "bulls")
    private int bik;

    @Column(name = "cows")
    private int cow;

    public AttemptEntity(int n, int b, int c) {
        num = n;
        bik = b;
        cow = c;
    }

    public int getNum(){
        return num;
    }

    public int getBik() {
        return bik;
    }

    public int getCow() {
        return cow;
    }
}