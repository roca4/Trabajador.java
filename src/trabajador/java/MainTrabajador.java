package trabajador.java;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class MainTrabajador {

    //declaración de variables GLOBALES
    static Scanner teclado = new Scanner(System.in);
    static ArrayList<Asalariado> asalariados = new ArrayList<>();
    static ArrayList<ConsultorExterno> consultores = new ArrayList<>();
    
    //MÉTODO MAIN
    public static void main(String[] args) {
       

    
        LocalDate fecha = LocalDate.of(2026, 2, 12);

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String texto = fecha.format(formato);

        System.out.println(texto); // 12/02/2026 
        
                
        //inicializar importte horas trabajas y horas extra
        boolean salir = false;
        while (!salir) {
            int opcion = mostrarMenu();
            switch (opcion) {
                case 1:
                    altaTrabajador();
                    break;
                case 2:
                    if (bajaTrabajador()) {
                        System.out.println("Baja correcta");
                    } else {
                        System.out.println("No se encuentra el trabajador");
                    }
                    break;
                case 3:
                    modificarImportes();
                    break;
                case 4:
                    listaTrabajadores();
                    break;
                case 5:
                    System.out.println("Total salarios:" + totalSalarios());
                    break;
                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("\n>>>>Opción no válida. Por favor, intenta de nuevo.\n");
            }
        }
        teclado.close();
    }

    private static int mostrarMenu() {
        System.out.println("\nGestión de Trabajadores\n====================\n");
        System.out.println("1) Alta de trabajador");
        System.out.println("2) Baja de trabajador");
        System.out.println("3) Modificar importes");
        System.out.println("4) Lista de trabajadores");
        System.out.println("5) Importe total salarios");
        System.out.println("0) Salir");
        System.out.print("---Seleccione una opción---\n");
        return Integer.parseInt(teclado.nextLine());
    }

    static private void altaTrabajador() {
        System.out.println("Introduzca id");
        int id = Integer.parseInt(teclado.nextLine());
        System.out.println("Introduzca nombre");
        String nombre = teclado.nextLine();
        System.out.println("Introduzca fecha nacimiento aaaa-mm-dd:");
        LocalDate fecNac = LocalDate.parse(teclado.nextLine());

        System.out.println("Tipo: 1)Asalariado, 2) Consultor");
        int tipo = Integer.parseInt(teclado.nextLine());
        if (tipo == 1) {  //asalariado
            System.out.println("Introduzca las horas salariobase");
            int salariobase = teclado.nextInt();
            teclado.nextLine();
            System.out.println("Introduzca las horas extra");
            int horasEx = teclado.nextInt();
            teclado.nextLine();
            Asalariado a1 = new Asalariado(salariobase,horasEx,id,nombre,fecNac);
            asalariados.add(a1);
        } else {         //consultor
            System.out.println("Introduzca las horas trabajadas");
            int horasT = teclado.nextInt();
            teclado.nextLine();
            
            ConsultorExterno a2 = new ConsultorExterno(horasT,id,nombre,fecNac);
            consultores.add(a2);
        }
    }
    static private boolean bajaTrabajador() {
        System.out.println("escribe el id del trabajdor que quieres dar de baja");
        int id = teclado.nextInt();
                 teclado.nextLine();
        System.out.println("Tipo: 1)Asalariado, 2) Consultor");         
        int tipo = Integer.parseInt(teclado.nextLine());      
        
        if (tipo ==1){
            for(Asalariado asal:asalariados){
                if(asal.getId() == id){
                    asalariados.remove(asal);
                    return true;
                }else{
                    return false;
                }
               
            }
        } else if(tipo ==2){
            for(ConsultorExterno consul:consultores){
                if(consul.getId() == id){
                    consultores.remove(consul);
                    return true;
                }else{
                    return false;
                }
               
            }
        }       
                
        return false;
    }
    
    static private void modificarImportes (){
        System.out.println("Introduzca importe horas extra (asalariados)");
        float impHorasExtra = Float.parseFloat(teclado.nextLine());
        System.out.println("Introduzca importe horas trabajada (consultores)");
        float impHorasTrabajada = Float.parseFloat(teclado.nextLine());
        
        
        
        
    }
    
    static private void listaTrabajadores (){
        
        
        System.out.println("---------ASALARIADOS----------------");
        for(Asalariado tra:asalariados){
            
            System.out.println(tra.toString());
        }
        
        System.out.println("---------CONSULTORES EXTERNOS-----------");
        for(ConsultorExterno tra:consultores){
            
            System.out.println(tra.toString());
        }
        
        
    }
       
    static private float totalSalarios (){
        float salFinal = 0.0f;
        for (Asalariado tra:asalariados) {
            salFinal += tra.calcularSalarioFinal(50);
        }
        for (ConsultorExterno tra:consultores) {
            salFinal += tra.calcularSalarioFinal(100);
        }
        
        
        
        return salFinal;//sin terminar creo
    }

    
}
