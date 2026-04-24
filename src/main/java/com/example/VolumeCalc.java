/*
* File: VolumeCalc.java
* Author: Nagy Áron
* Copyright: 2026, Nagy Áron
* Group: Szoft I-N
* Date: 2026-04-24
* Github: https://github.com/lopnifox/
* Licenc: MIT
*/

package com.example;

public class VolumeCalc {

    public static double calculateVolume(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("A tengelyeknek pozitívnak kell lenniük.");
        }
        return (4.0 / 3.0) * Math.PI * a * b * c;
    }
}
