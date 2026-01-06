package models;

public class Person implements Comparable<Person> {
    private String nombre;
    private int edad;
    
    

    public Person(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public int compareTo(Person otra) {
      //  this.edad > otra.getEdad();
        int resulCompa = Integer.compare(this.edad, otra.getEdad());
        if(resulCompa != 0){
            return resulCompa;
        }
        //comparar otro parametroo
        return this.nombre.compareTo(otra.getNombre());
    }

    @Override
    public String toString() {
        return "Person [nombre=" + nombre + ", edad=" + edad + "]";
    }

    
    
}
