/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jocsorpresa;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author aca4354
 */
public class Libreria {
    
    public static int pedirNumero()
    {
        String norma = "Apuesta por un numero del 1 al 36 , o elige 37(impar) o 38(par)";
        Scanner sc = new Scanner (System.in);
        System.out.println(norma);
        int numero = sc.nextInt();
        
        if (numero < 1 && numero > 38)
        {
            System.out.println(norma);
            return 0;
        }
        else
        {
            System.out.println("Has introducido el numero: " + numero);
            return numero;
        }
    }
    
    
    public static double CaidaBola()
    {
        Random ran = new Random();
        double caida = ran.nextDouble(1, 37);
        System.out.println("Como valor de caida ha salido el: " + caida);
        
        return caida;
    }
    
    
    public static boolean puedesJugar(char respuesta, int dinero)
    {
        boolean seguirJugando = false;
        System.out.println("Puedes seguir jugando?");
        Scanner sc = new Scanner(System.in);
        respuesta = sc.next().charAt(0);
        System.out.println("Cuanto dinero te queda?");
        dinero = sc.nextInt();
        
        if(respuesta == 'S' && dinero > 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    
    public static int ganancias(int dinero_apostado, int num_apostado)
    {
        
    }
    
    
    public static boolean eresGandor(int bola, int num_apostado)
    {
        Random ran = new Random();
        bola = ran.nextInt(1, 37);
        System.out.println("Como valor de caida ha salido el: " + caida);
    }

}
