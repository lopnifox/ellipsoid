/*
* File: VolumeCalcTest.java
* Author: Nagy Áron
* Copyright: 2026, Nagy Áron
* Group: Szoft I-N
* Date: 2026-04-24
* Github: https://github.com/lopnifox/
* Licenc: MIT
*/

package com.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class VolumeCalcTest {

    // Normál érték
    @Test
    public void testNormal() {
        double expected = 113.097;
        double actual = VolumeCalc.calculateVolume(3, 3, 3);
        Assert.assertEquals(actual, expected, 0.001);
    }

    // Másik normál érték
    @Test
    public void testNormalDifferentValues() {
        double actual = VolumeCalc.calculateVolume(2, 4, 6);
        double expected = (4.0 / 3.0) * Math.PI * 2 * 4 * 6;
        Assert.assertEquals(actual, expected, 0.001);
    }

    // Szélső érték: kicsi számok
    @Test
    public void testSmallValues() {
        double actual = VolumeCalc.calculateVolume(0.1, 0.1, 0.1);
        Assert.assertTrue(actual > 0);
    }

    // Szélső érték: nagy számok
    @Test
    public void testLargeValues() {
        double actual = VolumeCalc.calculateVolume(1000, 2000, 3000);
        Assert.assertTrue(actual > 0);
    }

    // Hibás érték: negatív szám
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeValue() {
        VolumeCalc.calculateVolume(-1, 2, 3);
    }

    // Hibás érték: nulla
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testZeroValue() {
        VolumeCalc.calculateVolume(0, 2, 3);
    }
}
