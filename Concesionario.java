/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trabajoenfoque;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

/**
 *
 * @author Pelayo
 */
public class Concesionario {

    public static void main(String[] args) {
        
        Semaphore coche = new Semaphore(4);
        
        Queue<Integer> cochesDisponible = new LinkedList<>();
        
        for(int i =1; i<=4; i++){
            cochesDisponible.add(i);
        }
        
        for (int i = 1; i<= 9; i++){
            new Cliente("Cliente " + i, coche, cochesDisponible).start();
    }
    }



}

