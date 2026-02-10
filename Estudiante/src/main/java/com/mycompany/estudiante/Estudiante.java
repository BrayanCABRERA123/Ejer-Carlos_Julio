/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.estudiante;
import java.util.Scanner;
/**
 *
 * @author jhuan
 */
public class Estudiante {
     private String nombre;
    private String curso;
    private boolean matriculado;
    private int n1;
    private int n2;
    private int n3;
    Scanner entrada = new Scanner(System.in);
    
    public void AgregarEstudiante(){
        System.out.println("Escriba el nombre:");
        nombre = entrada.nextLine();
        System.out.println("Escriba el curso:");
        curso = entrada.nextLine();
        System.out.println("Seleccione si esta matriculado ");
        System.out.println("1=si -- 0=no");
        System.out.println("Escoje solo una de esas opciones");
        int op = entrada.nextInt();
        if (op == 1) {
            matriculado = true;
        }else{
            matriculado = false;
            System.out.println("Debe estar matriculado para agregarle notas");
        }
        if (matriculado == true) {
            System.out.println("Digite la nota 1:");
            n1 = entrada.nextInt();
            System.out.println("Digite la nota 2:");
            n2 = entrada.nextInt();
            System.out.println("Digite la nota 4:");
            n3 = entrada.nextInt();
            calificar();
        }
    }
    public double promedio(){
        double prom = (n1+n2+n3)/3;
        return prom;
    }
    public void calificar(){
        int pasa = 60;
        
        if (promedio()>pasa) {
            System.out.println("El estudiante "+nombre+" del curso "+curso+" aprobó");
        }else{
            System.out.println("El estudiante "+nombre+" del curso "+curso+" desaprobo");
        }
        System.out.println("Su promedio es: "+promedio());
    }

    public static void main(String[] args) {
        Estudiante es = new Estudiante();
        es.promedio();
        es.calificar();
        
    }
}
