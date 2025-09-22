package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String verde="\u001B[32m";
        String purpura="\u001B[35";
        String azul="\u001B[34";

        System.out.println(purpura+"Licorera domde juancho");

        System.out.println("1. Coctel Bloody mary-->38000🍸");
        System.out.println("2. Coctel Mimosa-->25000🍸");
        System.out.println("3. Coctel Mojito-->35000🍸");
        System.out.println("4. Coctel de Biche-->24000🍸");
        System.out.println("5. Coctel de Flores-->28000🍸");
        System.out.println("6. Coctel Cucaracho-->30000🍸");
        System.out.println("7. Coctel Paisa-->38000🍸");
        System.out.println("1. Coctel Refajo Colombiano-->20000🍸");

        System.out.println("Vienvenido.... queremos conocerte");
        String nombreCliente;
        String nombreAcompañante;
        String telefonoCliente;
        Scanner leerTeclado= new Scanner(System.in);

        System.out.println("Cual es su nombre:👧👦🏼");
        nombreCliente=leerTeclado.nextLine();
        System.out.println("Como se llama tu acompañante😉");
        nombreAcompañante=leerTeclado.nextLine();
        System.out.println("Cual es tu telefono📱");
        telefonoCliente=leerTeclado.nextLine();

        System.out.println("Tus datos recogidos:");
        System.out.println("Su nomre es:"+nombreCliente);
        System.out.println("Su acompañante es:"+nombreAcompañante);
        System.out.println("Su telefono es:"+telefonoCliente);

        System.out.println("Registrando tu orden");
        Integer opcionDelMenu=100;
        Integer cantidadPedidaCliente;
        Integer cantidadAcompañante;
        while (opcionDelMenu !=9){
            System.out.println("Que coctel quieres?");
            opcionDelMenu=leerTeclado.nextInt();

            if (opcionDelMenu==1){
                System.out.println("Elegiste Bloody Mary🍸");
                System.out.println("Cuantos cocteles lleva el pedido?");
                cantidadPedidaCliente=leerTeclado.nextInt();
                System.out.println("El cliente pidio "+cantidadPedidaCliente);
            } else if (opcionDelMenu==2) {
                System.out.println("Elegiste Mimosa🍸");
                System.out.println("Cuantos cocteles lleva el pedido?");
                cantidadAcompañante=leerTeclado.nextInt();
                System.out.println("El cliente pidio "+cantidadAcompañante);
            }else {

            }
        }

    }
}