/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoenfoque;

import java.util.Queue;
import java.util.Random;
import java.util.concurrent.Semaphore;

/**
 *
 * @author Pelayo
 */
public class Cliente extends Thread{
    private String nombre;
    private Semaphore coche;
    private Queue<Integer> cochesDisponibles;
    private int cocheAlquilado;
    
    public Cliente(String nombre, Semaphore coche, Queue<Integer> cochesDisponibles){
        this.nombre = nombre;
        this.coche = coche;
        this.cochesDisponibles = cochesDisponibles;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getNombre(){
        return this.nombre;
    }
    
    @Override
    public void run(){
        try {
            coche.acquire();
            
            synchronized (cochesDisponibles){
                cocheAlquilado = cochesDisponibles.poll();
            }
            System.out.println(getNombre() + " ha alquilado el coche" + cocheAlquilado);
            
            Thread.sleep(new Random().nextInt(5,10)*1000);
            System.out.println(getNombre() + " ha devuelto el coche" + cocheAlquilado);
            cochesDisponibles.add(cocheAlquilado);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally{
            
            coche.release();
            

            
        }

            
        
    }
    
}


