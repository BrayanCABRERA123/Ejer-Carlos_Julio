/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicioscarlosjulio;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
/**
 *
 * @author jhuan
 * Cálculo de salario semanal
Un trabajador recibe un pago fijo por hora.
El programa debe solicitar la cantidad de horas trabajadas en la semana y el pago por hora, y calcular el salario semanal total.
 */
public class EjerciciosCarlosJulio {
    
    public void horasTrabajadas(){
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa la cantidad de horas trabajadas en la semana");
        
        int horas = sc.nextInt();
        
        System.out.println("Ingresa el pago por hora");
       
        double pagoHora= sc.nextDouble();
        
        System.out.println("El salario semanal es: "+ (horas*pagoHora));
    }
    
    
    public void rectangulo(){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa la base del rectangulo");
        
        double base = sc.nextDouble();
        
        System.out.println("Ingresa la altura del rectangulo");
        
        double altura = sc.nextDouble();
        
        System.out.println("El área del rectangulo es: "+ (base * altura));
        System.out.println("El perimetro del rectangulo es: "+ 2*(base+altura));
    }
    
    public void conversion(){
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa una cantidad de dinero en dolar");
        
        double dolar = sc.nextDouble();
        
        double euro = dolar * 0.92;
        System.out.println("La conversion de: "+ dolar + " dolares, equivale a: "+ euro + " euros");
    }
    
    public void PromedioNotas(){
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese la nota1 del estudiante");
        
        double nota1 = sc.nextDouble();
        
        System.out.println("Ingrese la nota2 del estudiante");
        double nota2 = sc.nextDouble();
        
        System.out.println("Ingrese la nota3 del estudiante");
        double nota3 = sc.nextDouble();
        
        System.out.println("El promedio del estudiante es: " + (nota1 + nota2 + nota3)/3);
    }
    
    public void comparacion(){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa un numero");
        int num1 = sc.nextInt();
        
        System.out.println("Ingresa otro numero");
        int num2 = sc.nextInt();
        
        if (num1 > num2){
            System.out.println("El " + num1 + " es mayor");
        }else if(num2 > num1){
            System.out.println("El " + num2 + " es mayor");
        }else{
            System.out.println("Ambos numeros son iguales");
        }
    }
    
    public void aprobado(){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa nota del estudiante");
        
        int nota = sc.nextInt();
        
        if(nota >= 60){
            System.out.println("Aprobado");
        }else{
            System.out.println("Reprobó");
        }
    }
    
public void tresNumeros() {
    Scanner sc = new Scanner(System.in);

    System.out.println("Ingrese el primer numero");
    int numer1 = sc.nextInt();

    System.out.println("Ingrese el segundo numero");
    int numer2 = sc.nextInt();

    System.out.println("Ingrese el tercer numero");
    int numer3 = sc.nextInt();

    if (numer1 > numer2 && numer1 > numer3) {
        System.out.println("El numero 1 es mayor");
    } else if (numer2 > numer1 && numer2 > numer3) {
        System.out.println("El numero 2 es mayor");
    } else if (numer3 > numer1 && numer3 > numer2) {
        System.out.println("El numero 3 es mayor");
    } else if(numer1==numer2 && numer1>numer3){
            System.out.println("el primer y segundo numero son iguales y son los mayores");
        }else if (numer1==numer3 && numer1>numer2){
            System.out.println("el primer y tercer numero son iguales y son los mayores");
        } else if (numer2==numer3 && numer2>numer1){
            System.out.println("el segundo y tercer numero son iguales y son los mayores");
        }else{
            System.out.println("todos los numeros son iguales");
        }
    
    
    }

    
    public void descuentoCompra(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa el monto de la compra");
        
        double monto = sc.nextDouble();
        double descuento = monto * 0.1;
        if(monto > 100){
            System.out.println("El total a pagar es: " + (monto - descuento ));
        }else{
            System.out.println("El total a pagar es :"+ monto);
        }
    }
    
    public void tablaMultiplicar(){
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa un numero el cual quieres ver su tabla de multiplicar");
        
        int num = sc.nextInt();
        
        int i = 1;
       while (i <= 10) {
       int tabla = num * i;
       System.out.println(num + " X " + i + " = " + tabla);
        i++;
        }

    }
    
   public void sumaNumerosNaturales() {

    Scanner sc = new Scanner(System.in);

    System.out.print("Ingresa N: ");
    int N = sc.nextInt();

    int suma = 0;

    for (int i = 1; i <= N; i++) {
        suma += i;
    }

    System.out.println("La suma de los primeros " + N + " numeros naturales es: " + suma);
    }
   
   public void contadorPositivosNeg(){
       Scanner sc = new Scanner(System.in);

        int positivos = 0;
        int negativos = 0;
        int num;

        do {
            System.out.print("Ingresa un numero, 0 para salir: ");
            num = sc.nextInt();

            if (num > 0) {
                positivos++;
            } else if (num < 0) {
                negativos++;
            }

        } while (num != 0);

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
   }
   
   public void mayorMenor(){
        Scanner entrada = new Scanner(System.in);
        ArrayList<Integer> arreglo = new ArrayList<>();
        int numero = 0;
        System.out.println("Escribe los datos que tendra el arreglo, escribe -1 para finalizar el programa");
        do {
            numero = entrada.nextInt();
            if (numero != -1) {
                arreglo.add(numero);
            }
        } while (numero != -1);
        
        int max = arreglo.get(0);
        int min = arreglo.get(0);
        for (int i = 0; i < arreglo.size(); i++) {
            if(max < arreglo.get(i)) {
                max = arreglo.get(i);  }
            if(min > arreglo.get(i)) {
                min = arreglo.get(i);  }
            System.out.println(arreglo.get(i));
        }
        
        System.out.println("Maximo: "+max);
        System.out.println("Minimo: "+min);
    }
   
   
   public void promedioArreglo(){
        Scanner entrada = new Scanner(System.in);
        ArrayList<Integer> arreglo = new ArrayList<>();
        int numero = 0;
        System.out.println("Digite 10 numeros");
            
        for (int i = 0; i < 10; i++) {
            numero = entrada.nextInt();
            arreglo.add(numero);
        }
        int max = arreglo.get(0);
        int min = arreglo.get(0);
        double prom = 0;
        double sumando = 0;
        for (int i = 0; i < arreglo.size(); i++) {
            if(max < arreglo.get(i)) {
                max = arreglo.get(i);  }
            if(min > arreglo.get(i)) {
                min = arreglo.get(i);  }
            System.out.println(arreglo.get(i));
            sumando = sumando + arreglo.get(i);
        }
        prom = sumando/arreglo.size();
        System.out.println("Maximo: "+max);
        System.out.println("Minimo: "+min);
        System.out.println("El promedio es: "+prom);
        
    }
   
   public void busquedaValor(){
        Scanner entrada = new Scanner(System.in);
        int[] arreglo = new int[5];
        Random random = new Random();
        int num = 0;
        int jugador;
        boolean acierto = false;
        int numWin = 0;
        for (int i = 0; i < 5; i++) {
            arreglo[i] = random.nextInt(10);
        }
        System.out.println("Se ha randomizado el arreglo");
        
        System.out.println("Escribe un numero para saber si existe en el arreglo");
        
        do {
            jugador = entrada.nextInt();
            for (int i = 0; i < 5; i++) {
                if (arreglo[i] == jugador) {
                    acierto = true;
                    numWin = arreglo[i];
                }
            }
        } while (acierto == false);
        System.out.println("Se acerto el numero "+numWin+" felicidades");
        for (int i = 0; i < 5; i++) {
            System.out.println(arreglo[i]);
        }
    }
   
   
   
   public static void main(String[] args) {
        
        EjerciciosCarlosJulio ej = new EjerciciosCarlosJulio();

       
        //ej.horasTrabajadas();
        //ej.rectangulo();
        //ej.conversion();
        // ej.PromedioNotas();
        //ej.comparacion();
         //ej.aprobado();
        // ej.tresNumeros();
        // ej.descuentoCompra();
        // ej.tablaMultiplicar();
        //ej.sumaNumerosNaturales();
        //ej.contadorPositivosNeg();
        
        //ej.mayorMenor();
        //ej.promedioArreglo();
        //ej.busquedaValor();
        
        
        
    }
   
   
}

    

