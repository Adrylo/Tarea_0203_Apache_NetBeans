/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author Usuario
 */
public class JavaApplication1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int i = 1;
		//Se necesitan 3 lineas de texto para la figura, por eso usamos el for.
		//Dentro del for un switch para escribir las lineas con los espacios me parecio adecuado.
		//Entiendo que habrá otras formas de hacerlo, pero esta me parecio sencilla
		//Y usa los ejemplos de los apuntes 
		for(i=1;i<4;i++){
			switch(i){
				case 1: System.out.println("  *  ");
					break;
				case 2: System.out.println(" * * ");
					break;
				case 3: System.out.println("* * *");
					break;
				}
		}

    }
    
}
