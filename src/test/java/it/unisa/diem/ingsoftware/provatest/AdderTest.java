/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoftware.provatest;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class AdderTest {
    
    @Test
    public void testAdd1() {
        Adder a = new Adder();
        assertEquals(7, a.add(4, 3));
    }
    
    @Test
    public void testAdd2() {
        Adder a = new Adder();
        assertEquals(-6, a.add(-5, -1));
    }

    @Test
    public void testAdd3() {
      Adder a = new Adder();
      assertEquals(5, a.add(-5, 10));
    }
}


