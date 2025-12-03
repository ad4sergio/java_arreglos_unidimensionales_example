
package java_arreglos;
import java.util.Scanner;
/**
 * @author zadaz
 */
public class Java_arreglos {
       //Datos para registrar son los arreglos a declarar
       /*
       Dato y tipo 
       codigomatricula string 
       nombres string
       ape_paterno string
       ape_materno string
       edad   int
       sexo   char
       programa string
       telefono string
       condicionbeca String
       */
    static String code_matricula[];
    static String nombre[];
    static String ape_paterno[];
    static String ape_materno[];
    static int edad [];
    static String sexo []; //F o M
    static String programa[];// APSTI, CONTA, MECAT,FARMA,ENFER
    static String telefono[]; 
    static String condicion_beca[];//SI NO
    static Scanner scanner = new Scanner(System.in);
    static int cantidad_usuarios=0;
    //numero por sexo contador
    static int nMasculino=0, nFemenino=0;
    public static void main(String[] args)    
  {   System.out.println("=== SISTEMA DE MATRÍCULAS ===");
        // Ejecutar módulos en orden
        CantidadUsers();
        InicializarArreglos();
        Registrar_alumno();
        MostrarMenu();
 
    }
    //La cantidad de usuarios a registrar
    public static void CantidadUsers() {
    System.out.print("Ingrese cantidad de usuarios:");
    cantidad_usuarios = scanner.nextInt();
    scanner.nextLine();
    }
    //Según la cantidad 
    public static void InicializarArreglos() {
        // arreglos con el tamaño ingresado
        code_matricula = new String[cantidad_usuarios];
        nombre = new String[cantidad_usuarios];
        ape_paterno = new String[cantidad_usuarios];
        ape_materno = new String[cantidad_usuarios];
        edad = new int[cantidad_usuarios];
        sexo = new String[cantidad_usuarios];
        programa = new String[cantidad_usuarios];
        telefono = new String[cantidad_usuarios];
        condicion_beca = new String[cantidad_usuarios];
    }
    //registrar alumnos
    public static void Registrar_alumno(){
    for (int i = 0; i < cantidad_usuarios; i++) 
       { System.out.println("--- REGISTRAR USUARIO --- ");
            // Código de Matrícula String
            code_matricula[i] = "2025"+ (i+1); 
            System.out.print("Código de Matrícula: "+code_matricula[i]+"\n");
            // Nombres (String)
            System.out.print("Ingrese Nombre: ");
            nombre[i] = scanner.nextLine().toUpperCase();
            // Apellido Paterno (String)
            System.out.print("Ingrese Apellido Paterno: ");
            ape_paterno[i] = scanner.nextLine().toUpperCase();
            // Apellido Materno (String)
            System.out.print("Ingrese Apellido Materno: ");
            ape_materno[i] = scanner.nextLine().toUpperCase();
            // Edad (int)
            System.out.print("Ingrese Edad (número): ");
            edad[i] = scanner.nextInt(); 
            scanner.nextLine(); //este nextLine es para dar espacio
            // Sexo (string)
            System.out.print("Ingrese Sexo (M/F): ");
            sexo[i] = scanner.nextLine().toUpperCase();
            // Programa (String)
            System.out.print("Ingrese Programa(APSTI-CONTA-FARMA): ");
            programa[i] = scanner.nextLine().toUpperCase();
            // Teléfono (String)
            System.out.print("Ingrese Teléfono: ");
            telefono[i] = scanner.nextLine();
            // Condición Beca (String)
            System.out.print("¿Tiene Beca? (SI/NO): ");
            condicion_beca[i] = scanner.nextLine().toUpperCase();
            System.out.println("---MATRICULA: "+code_matricula[i]+" registrada.----");
            System.out.println("                                     ");
            System.out.println("======================================");    
        } 
        System.out.println("\n===========REGISTRO COMPLETADO======== ");
        int count =edad.length;
        System.out.println("Registros agregados: " + count);
       System.out.println("============================================= ");
    }
    public static void MostrarMenu() {
       int opcion;
        do {
            System.out.println("======================================");
            System.out.println("\n=== MENÚ MATRÍCULAS ===");
            System.out.println("1. Listar estudiantes por sexo");
            System.out.println("2. Distribución procentual");
            System.out.println("3. Porcentajes por sexo");
            System.out.println("4. Buscar por código");
            System.out.println("5. Cerrar");
            System.out.print("Seleccione opción: ");
           opcion = scanner.nextInt();
           scanner.nextLine(); // Limpiar línea 
            switch(opcion) {
                case 1:
                    ListarSexo();
                    break;
                case 2:
                    DistriPorcentual();
                    break; 
                case 3:
                    PorcentajeSexo();
                    break;
                case 4:
                    BuscarMatricula();
                    break;
                case 5:
                    System.out.println("Cerrando app.......");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opción no válida");
               }
        } while(opcion!=5);
    }
    
    public static void ListarSexo() {    
    //Separar la funcion en dos: listar mujeres y listar hombres
     ListarMujeres();
     ListarHombres();
     System.out.print("\nPresione ENTER para volver al menú...");
     scanner.nextLine(); // Espera teclado
    }
    
    public static void ListarMujeres(){
        System.out.println("---Lista de Mujeres---- ");
   int count =sexo.length;
        if (count!=0) {
        for (int i = 0; i < edad.length  ; i++) {
            if (sexo[i].equals("F")){
              //agrego al contador
              nFemenino++;
             //muestro las listas
            System.out.println("Code "+ code_matricula[i]+"\n"
            // Nombre,Apellido P., Apellido M.
            +"Nombre: " +nombre[i]+" "+ ape_paterno[i]+" "+
                    ape_materno[i]
            // Edad (int)
            +", edad: " + edad[i]+
            // Sexo (String)
            ", sexo: " + sexo[i]+
            // Programa (String)
            ", programa: "+programa[i]+
            // Teléfono (String)
            ", telefono: "+telefono[i]+
            // Condición Beca (String)
            ", beca: "+condicion_beca[i]);
              }//end if 
           } //end for 
         }else {System.out.println("No hay datos registrados");}
       }
    public static void ListarHombres(){
        //Igual que mujeres solo se cambia la condición y el título
     System.out.println("---Lista de Hombres---- ");
     int count =sexo.length;
        if (count!=0) {
        for (int i = 0; i < edad.length  ; i++) {
            if (sexo[i].equals("M")){
              //agrego al contador
              nMasculino++;
             //muestro las listas
            System.out.println("Code "+ code_matricula[i]+"\n"
            // Nombre,Apellido P., Apellido M.
            +"Nombre:" +nombre[i]+ ape_paterno[i]+ape_materno[i]
            // Edad (int)
            +", edad: " + edad[i]+
            // Sexo (String)
            ", sexo: " + sexo[i]+
            // Programa (String)
            ", programa: "+programa[i]+
            // Teléfono (String)
            ", telefono: "+telefono[i]+
            // Condición Beca (String)
            ", beca: "+condicion_beca[i]);
              }//end if 
            } //end for
           }  
         else {System.out.println("No hay datos");}
       }
    
    public static void DistriPorcentual(){
    //contar edades y agrupar por rango 
    //adolescentes 0 a 16
    //jovenes 17 y 24
    //adultos de 25 a +....
    if (cantidad_usuarios == 0) {
    System.out.println("No hay estudiantes registrados.");
    return; //no sucede nada
    }
    int adolescentes = 0, jovenes = 0, adultos = 0; 
    for (int i = 0; i < cantidad_usuarios; i++) {
        if (edad[i]>0 && edad[i] <= 16) {
            adolescentes++;
        } else if (edad[i] >= 17 && edad[i] <= 24) {
            jovenes++;
        } else {
            adultos++;
        }
    }
    
    //procentaje adolescentes y convertir a 2 decimales
   double pado= ((adolescentes*100.0)/cantidad_usuarios);
   double pjov= ((jovenes*100.0)/cantidad_usuarios);
   double padu= ((adultos*100.0)/cantidad_usuarios);
    
    // Crear arreglos para cada grupo
    String[] nombresAdolescentes = new String[adolescentes];
    int[] edadesAdolescentes = new int[adolescentes];
    
    String[] nombresJovenes = new String[jovenes];
    int[] edadesJovenes = new int[jovenes];
    
    String[] nombresAdultos = new String[adultos];
    int[] edadesAdultos = new int[adultos];  
    
    //Llenar arreglos de rangos etarios
    //Creamos 3 indexs para cada arreglo etario 
    //para ir contando los datos agregados
    int indexAdo=0, indexJov=0,indexAdu=0;
       for (int i = 0; i < cantidad_usuarios; i++) {
        //Datos para cargar
        String fullName= nombre[i]+" "+ape_paterno[i]+"("+edad[i]+")"; 
         if (edad[i] >= 0 && edad[i] <= 16) {
            nombresAdolescentes[indexAdo] = fullName;
            indexAdo++;
        } else if (edad[i] >= 17 && edad[i] <= 24) {
            nombresJovenes[indexJov] = fullName;
            indexJov++;
        } else if (edad[i] >= 25) {
            nombresAdultos[indexAdu] = fullName;
            indexAdu++;
        }
        }//end for
    
    //Salida de datos
    //Porcentaje y la lista de datos 
    //(en este caso: nombre, apellido y edad)
    System.out.println("\n=== DISTRIBUCIÓN POR EDADES ===");
    System.out.printf("---Adolescentes: %.2f",pado);
    System.out.print("% \n");
    for (int i = 0; i < nombresAdolescentes.length; i++) {
            System.out.println((i+1)+" "+nombresAdolescentes[i]);
        } //end for adolescentes
    System.out.printf("---Jóvenes: %.2f",pjov);
    System.out.print("% \n");
    for (int i = 0; i < nombresJovenes.length; i++) {
            System.out.println((i+1)+" "+nombresJovenes[i]);
        }//end for jovenes
    System.out.printf("---Adultos: %.2f",padu);
    System.out.print("% \n");
     for (int i = 0; i < nombresAdultos.length; i++) {
            System.out.println((i+1)+" "+nombresAdultos[i]);  
            }//end for adultos
    System.out.print("\nPresione ENTER para regresar...");
    scanner.nextLine();
    }//end distri
    
 public static void PorcentajeSexo(){
   // Contar estudiantes por sexo
   //validamos que no sea 0
    if (cantidad_usuarios == 0) {
        System.out.println("No hay estudiantes registrados.");
        return;
    }
    //cantidades por sexo
    int masculinos = 0, femeninos = 0; 
    // Contar estudiantes por sexo
    for (int i = 0; i < cantidad_usuarios; i++) {
        if (sexo[i].equals("M")) {
            masculinos++;
        } else if (sexo[i].equals("F")) {
            femeninos++;
        }
    }//end for
    
    // Calcular porcentajes
    double pMasculino = ((masculinos * 100.0)/cantidad_usuarios);
    double pFemenino = ((femeninos * 100.0)/cantidad_usuarios);
    
    // Salida de datos (similar al procentaje edades)
    System.out.println("\n=== PORCENTAJES POR SEXO ===");
    System.out.printf("Masculinos: %.2f", pMasculino);
    System.out.print("% \n");
    System.out.printf("Femeninos: %.2f", pFemenino);
    System.out.print("% \n");
    
    System.out.print("\nPresione ENTER para regresar...");
    scanner.nextLine();  
 }//end porcentaje sexos
 
 public static void BuscarMatricula(){
    System.out.println("\n=== BUSCAR POR CÓDIGO DE MATRÍCULA ===");
    System.out.print("Ingrese código a buscar (ej: 2025-1): ");
    String matricula = scanner.nextLine();
    
     for (int i = 0; i < cantidad_usuarios; i++) {
         if (code_matricula[i].equals(matricula)) {
             System.out.println("RESULTADO.........");
            System.out.println("Codigo matricula: "+ 
                    code_matricula[i]);
            // Nombre,Apellido P., Apellido M.
            System.out.println("Nombre completo: " +nombre[i]+ 
                              ape_paterno[i]+ape_materno[i]);
            // Edad (int)
            System.out.println("Edad: " + edad[i]);
            // Sexo (String)
            System.out.println("Sexo: " + sexo[i]);
            // Programa (String)
            System.out.println("Programa: "+ programa[i]);
            // Teléfono (String)
            System.out.println("telefono: "+telefono[i]);
            // Condición Beca (String)
            System.out.println("beca: "+condicion_beca[i]);
          
             System.out.print("\nPresione ENTER para regresar...");
    scanner.nextLine();     
         }
         else{System.out.println("No se encontro resultado");
         System.out.print("\nPresione ENTER para regresar...");
    scanner.nextLine();  
         }
     }
    
 }//end buscar
}


