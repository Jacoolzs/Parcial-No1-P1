/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Matematica.Calculadora;
import java.util.Scanner;

/**
 *
 * @author orlan
 */
public class CalculadoraMatematica {
    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

    //Declaro los metodos tipo privados y dobles.
    
    private double numero1;
    private double numero2;
    
    
    // Este es el constructor por defecto/sin argumentos.
    
    public CalculadoraMatematica() { 
    this(0.0, 0.0);
    }
    
    public CalculadoraMatematica(double numero1, double numero2)
    {
        setNumero1(numero1);
        setNumero2(numero2); // Metodo constructor por defecto. | Utilizo el metodo set que cree para mas robustez |
    }
    
    public double getNumero1()
    {
        return numero1; //El metodo get devuelve el valor que tenga el atributo de la clase ya que es privado.
    }
    public void setNumero1(double numero1)
    {
        this.numero1 = numero1; //El metodo set nos sirve para asignar valores ya que los atributos son privados.
    }
    
    public double getNumero2()
    {
        return numero2; //Lo mismo para el numero 2...
    }
    
    public void setNumero2(double numero2)
    {
        
        this.numero2 = numero2; //Lo mismo para el numero 2...
    }
    
    //En los siguientes metodos inicializo el numero1 y numero2 con el metodo get para hacer los posteriores calculos.
    
    public void sumarNumeros()
    {
        double numero1 = getNumero1(); 
        double numero2 = getNumero2();
        
        System.out.println("La suma de los numeros "+numero1+" y "+numero2+" es "+(numero1+numero2));
    }
    
    public void restarNumeros()
    {
        double numero1 = getNumero1();
        double numero2 = getNumero2();
        
        System.out.println("La resta de los numeros "+numero1+" y "+numero2+" es "+(numero1-numero2));
    }
    
    public void multiplicarNumeros()
    {
        double numero1 = getNumero1();
        double numero2 = getNumero2();
        
        System.out.println("El producto de los numeros "+numero1+" y "+numero2+" es "+(numero1*numero2));
    }
    
    public void dividirNumeros()
    {
        double numero1 = getNumero1();
        double numero2 = getNumero2();
        
        System.out.println("El cociente de los numeros "+numero1+" y "+numero2+" es "+(numero1/numero2));
    }
    //Inicio mi metodo main donde hare el programa.
    public static void main(String[] args) {
        int opcion; //Declaro la variable tipo entero "opcion" para el switch de menu de opciones.
        double numero; //Declaro la variable numero en la que estare agregando los numeros a la clase.
        class Input{
            public static final Scanner scanner = new Scanner(System.in); //Hago esta clase tipo Input para usar el scanner.
        }
        CalculadoraMatematica numeros = new CalculadoraMatematica(0,0); //Creo mi objeto "numeros" tipo CalculadoraMatematica
        
        System.out.println("Bienvenido al programa.");
        System.out.println("Introduzca un valor para el numero 1!");
        System.out.print(">");
        numero = Input.scanner.nextDouble();
        Input.scanner.nextLine();
        numeros.setNumero1(numero);
        System.out.println("Introduzca un valor para el numero 2!");
        System.out.print(">");
        numero = Input.scanner.nextDouble();
        numeros.setNumero2(numero);
        System.out.println("Numeros agregados exitosamente!");
        
        do{ //Utilizo un Do-While para que se corra al menos una vez el menu.
            System.out.println("Menu");
            System.out.println("");
            System.out.println("0- Salir");
            System.out.println("1- Ingresar numeros");
            System.out.println("2- Sumar");
            System.out.println("3- Restar");
            System.out.println("4- Multiplicar");
            System.out.println("5- Dividir");
            System.out.print("Elija una opcion > ");
            opcion = Input.scanner.nextInt(); //Almaceno en la variable opcion lo que introduce el usuario.
            
            switch(opcion) //Utilizo un switch y dependiendo del valor almacenado se accede a un caso
            {
                case 1:
                    System.out.println("Introduzca un valor para el numero 1!");
                    System.out.print(">");
                    numero = Input.scanner.nextDouble();
                    Input.scanner.nextLine();
                    numeros.setNumero1(numero);
                    System.out.println("Introduzca un valor para el numero 2!");
                    System.out.print(">");
                    numero = Input.scanner.nextDouble();
                    numeros.setNumero2(numero);
                    System.out.println("Numeros agregados exitosamente!");
                    break; //En el caso 1 se pide un numero y se almacena en los atributos mediante el metodo set de cada numero.

                case 2:
                    numeros.sumarNumeros(); //Llamo el metodo sumarNumeros de la clase.
                    break;

                case 3:
                    numeros.restarNumeros(); //Llamo el metodo restarNumeros de la clase.
                    break;

                case 4:
                    numeros.multiplicarNumeros(); //Llamo el metodo multiplicarNumeros de la clase.
                    break;

                case 5:
                    double numero2 = numeros.getNumero2();
                    if(numero2 !=0)
                    {
                        numeros.dividirNumeros(); //En este caso agrego una validacion y solo llamo el metodo dividir si el 2do numero es diferente a cero.
                    }
                    else
                    {
                        System.out.println("El divisor no puede ser 0! Intente otro numero."); //Si es cero arrojo un error.
                    }
                    break;
                case 0:
                    System.out.println("Si esta seguro que desea salir vuelva a introducir un 0!");
                    System.out.print(">");
                    opcion = Input.scanner.nextInt();
                    if(opcion==0)
                    {
                        opcion= -1; //Le pregunto al usuario si esta seguro de salir, si lo esta asigno -1 a la variable opcion y al evaluarse en el while se acaba el programa.
                    }
                    break;
                default:
                    System.out.println("Introduzca una opcion valida!");
                    break; //En caso de que no sea ningun numero del 0-5 se arroja este error
            } 
          }   while(opcion!=-1);
    }
}