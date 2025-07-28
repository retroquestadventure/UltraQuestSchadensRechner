package com.example.UltraQuest_Schadens_Rechner;

/* loaded from: classes.dex */
public enum Faehigkeiten {
    STRUMANGRIFF(1),
    RUNDUMSCHLAG(1);

    int rundumschlag;
    int sturmangriff;

    Faehigkeiten(int i) {
        this.rundumschlag = i;
        this.sturmangriff = i;
    }
}