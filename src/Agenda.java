import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Agenda {

    private ArrayList<Contacto> contactos; //Lista que almacena los contactos de la agenda
    public Agenda() {
        contactos = new ArrayList<>();

    }

    public void agregarContacto(Contacto contacto) {
        contactos.add(contacto);
        contactos.sort(Comparator.comparing(Contacto::getNombre));
    }
    public Contacto buscaContacto(String nombre, String apellido) { //Verifica si un contacto ya existe y si existe retorna el objeto contacto
        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre) && c.getApellido().equalsIgnoreCase(apellido)) {
                return c;
            }
        }
    return  null;
    }

    public void listarContactos() { //Ordena los contactos alfabeticamente por nombre y luego los imprime.


        for (int i = 0; i < contactos.size(); i++) {
            System.out.println((i + 1) + ". "+ contactos.get(i).getNombre()+ " "+ contactos.get(i).getApellido()+ " "+ contactos.get(i).getTelefono());
        }
    }

    public boolean eliminarContacto(Contacto contacto) {

        if (contactos.remove(contacto)) {
            System.out.println("Contacto eliminado exitosamente");
            return true;
        } else {
            System.out.println("Error, no se pudo eliminar el contacto");
            return false;
        }
    }

    public void modificarTelefono(Contacto contacto, String telefono) {
        contacto.setTelefono(telefono);
    }

    public ArrayList<Contacto> getContactos() { //Retorna la lista completa de contactos
        return contactos;
    }

    public void setContactos(ArrayList<Contacto> contactos) {
        this.contactos = contactos;
    }
}
