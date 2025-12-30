import  java.util.Scanner;
public class Main {
    static int ingresoTamanioAgenda;
    static int tamanioAgenda;
    static String nombre;
    static String apellido;
    static String telefono;
    static Scanner sc = new Scanner(System.in);
    static Agenda agenda = new Agenda();


    public static void main(String[] args) {
        int opcionMenu;
        // Establecer tamaño máximo de la agenda
        System.out.println("=== Bienvenido a Agenda ===");
        do {
            System.out.println("¿Desea ingresar tamaño máximo de la agenda?"); //Entrega la opción de elegir el tamaño
            System.out.println("1. Sí"); //Dirige a la opción de establecer tamaño
            System.out.println("2. No"); //Utiliza el tamaño por defecto
            ingresoTamanioAgenda = sc.nextInt();
            switch (ingresoTamanioAgenda) {
                case 1 -> {         //Inicia opción de establecer tamaño
                    do {

                        System.out.println("Ingrese tamaño para la agenda (mínimo 5, máximo 100): ");
                        tamanioAgenda = sc.nextInt();
                        if (tamanioAgenda < 5 || tamanioAgenda > 100) { //Se valida si el tamaño ingresado NO cumple con el rango permitido
                            System.out.println("Error: ingrese opción válida!"); //Si el valor no es válido se muestra un mensaje de Error
                        }
                    }while (tamanioAgenda < 5 || tamanioAgenda > 100); //Este ciclo se repetirá mientras e usuario siga eligiendo tamaños fuera de rango
                }
                case 2 -> {
                    tamanioAgenda = 10; //Se asigna tamaño predefinido a la Agenda
                    System.out.println("La agenda tendrá un tamaño predefinido de 10."); //Se indica que la agenda se creará con un tamaño fijo
                }
                default -> {
                    System.out.println("Error: opción inválida!");
                }
            }
        }while (ingresoTamanioAgenda != 1 && ingresoTamanioAgenda != 2);

        //Menú principal con opciones de AGENDA
        do {
            System.out.println("==== Agenda ====");
            System.out.println("1. Crear contacto.");
            System.out.println("2. Eliminar contacto.");
            System.out.println("3. Buscar contacto.");
            System.out.println("4. Modificar teléfono del contacto.");
            System.out.println("5. Listar contactos.");
            System.out.println("0. Salir.");
            opcionMenu = sc.nextInt();
            switch (opcionMenu) {
                case 1 -> {
                    if (agenda.getContactos().size() < tamanioAgenda ){
                        System.out.println("Ingrese los siguientes datos del contacto:");
                        System.out.print("Nombre: ");
                        nombre = sc.next();
                        System.out.print("Apellido: ");
                        apellido = sc.next();
                        System.out.print("Teléfono: ");
                        telefono = sc.next();
                        Contacto c = new Contacto(nombre, apellido, telefono);
                        if (agenda.buscaContacto(nombre, apellido) != null){ //Verifica si el contacto ya exite
                            System.out.println("Este contacto ya existe!");
                        } else {
                            agenda.agregarContacto(c);
                            System.out.println("Contacto agregado exitosamente!");
                        };
                    } else {
                        System.out.println("La agenda está llena u.u!");
                    }
                }
                case 2 -> {
                    agenda.listarContactos();
                    System.out.println("Ingrese datos de contacto a eliminar: ");
                    System.out.print("Nombre: ");
                    nombre = sc.next();
                    System.out.print("Apellido: ");
                    apellido = sc.next();
                    if (agenda.buscaContacto(nombre, apellido) != null){
                        agenda.eliminarContacto(agenda.buscaContacto(nombre, apellido));
                    } else {
                        System.out.println("No se encontraron coincidencias");
                    }
                }
                case 3 -> {
                    System.out.println("Ingrese datos del contacto a buscar: ");
                    System.out.print("Nombre: ");
                    nombre = sc.next();
                    System.out.print("Apellido: ");
                    apellido = sc.next();
                    if (agenda.buscaContacto(nombre, apellido) != null){
                        System.out.println("Contacto encontrado exitosamente!");
                        System.out.println( agenda.buscaContacto(nombre, apellido).getNombre()+" "+agenda.buscaContacto(nombre, apellido).getApellido()+ " "+agenda.buscaContacto(nombre, apellido).getTelefono());
                    } else {
                        System.out.println("No se encontraron coincidencias");
                    }
                }
                case 4 -> {
                    System.out.println("Ingrese datos del contacto a Modificar: ");
                    System.out.print("Nombre: ");
                    nombre = sc.next();
                    System.out.print("Apellido: ");
                    apellido = sc.next();
                    if (agenda.buscaContacto(nombre, apellido) != null){
                        System.out.println("Ingrese nuevo numero de telefono: ");
                        telefono = sc.next();
                        agenda.modificarTelefono(agenda.buscaContacto(nombre, apellido), telefono);
                        System.out.println("Telefono Modificado exitosamente!");
                    } else {
                        System.out.println("No se encontraron coincidencias");
                    }
                }
                case 5 -> {
                    agenda.listarContactos();
                }
                case 0 ->{
                    System.out.println("Gracias por usar Agenda de contactos! <3");
                }
                default ->{
                    System.out.println("Error: opción inválida!");
                }
            }
        }while (opcionMenu != 0);
    }
}

