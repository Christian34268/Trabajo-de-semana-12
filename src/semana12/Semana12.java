/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana12;

/**
 *
 * @author joelc
 */
public class Semana12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Inicio 
        String[] Ciudades={"Guayaquil", "Quito", "Cuenca", "Duran", "Naranjito"};
        String[] Dias={"Lunes"," Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
        String[] Semanas={"Semana 1", "Semana 2", "Semana 3"};
        
        int[][][] Temperaturas={
           // Guayaquil
            {{35, 38, 26,},//lunes
            {27, 29, 41},//martes
            {34, 22, 28},//miercoles
            {29, 31, 35},//jueves 
            {40, 25, 27},//viernes
            {31, 33,38},//sabado 
            {43, 25, 21},//domingo
                    
            },
            //Quito 
            {{20, 29 ,23},
            {20, 17, 18},
            {23, 25, 19},
            {18, 19, 19},
            {21, 22, 20},
            {19, 25, 21},
            {20, 21, 21},
            },
            //Cuenca
            {{18, 18, 19},
            {21, 22,19},
            {19, 22, 20},
            {21, 25, 24},
            {18, 19, 23},
            {19, 23, 21},
            {21, 23, 24},
            },
            //Duran
            {{29, 33, 41},
            {32, 34, 41},
            {41, 43, 41},
            {39, 39, 39},
            {39, 38, 30},
            {40, 33, 42},
            {32,38, 41},
            },
            //Naranjito
            {{34, 28, 28},
            {34, 41, 34},
            {45, 42, 33},
            {45, 45, 38},
            {34, 37, 39},
            {35, 35, 35},
            {34, 41, 34},
            },
       
        };
        for (int c = 0 ;c < Ciudades.length; c++){
    System.out.println("Ciudades:" +  Ciudades[c]);
        for(int s = 0 ; s < Semanas.length; s++ ){
        int suma = 0;
        for(int d = 0; d < Dias.length; d++){
        suma = suma + Temperaturas [c][d][s]; }
        double Promedio =(double) suma / Dias.length;
        System.out.printf("  %s: %.2f°C%n", Semanas[s], Promedio);
            }
    }
    }
    
}
