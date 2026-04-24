/*
* File: Main.java
* Author: Nagy Áron
* Copyright: 2026, Nagy Áron
* Group: Szoft I-N
* Date: 2026-04-24
* Github: https://github.com/lopnifox/
* Licenc: MIT
*/

package com.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Adja meg az a tengelyt: ");
            double a = Double.parseDouble(scanner.nextLine());

            System.out.print("Adja meg a b tengelyt: ");
            double b = Double.parseDouble(scanner.nextLine());

            System.out.print("Adja meg a c tengelyt: ");
            double c = Double.parseDouble(scanner.nextLine());

            double volume = VolumeCalc.calculateVolume(a, b, c);
            System.out.println("Az ellipszoid térfogata: " + volume);

        } catch (NumberFormatException e) {
            System.out.println("Hibás bemenet: számot adjon meg!");
        } catch (IllegalArgumentException e) {
            System.out.println("Hiba: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
