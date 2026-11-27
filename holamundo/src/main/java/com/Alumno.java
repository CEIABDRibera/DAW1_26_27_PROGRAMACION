package com;

public class Alumno {
    private String nombre;
    private String Apellido1;
    private String Apellido2;
    private String curso;
    private String grupo;
    private String asignatura1;
    private String asignatura2;
    private double nota1;
    private double nota2;
    private int edad;


    public Alumno(String nombre, String apellido1, String apellido2, 
                    String curso, String grupo, String asignatura1, 
                    String asignatura2, double nota1, double nota2) {
        this.nombre = nombre;
        this.curso = curso;
        this.Apellido1 = apellido1;
        this.Apellido2 = apellido2;
        this.grupo = grupo;
        this.asignatura1 = asignatura1;
        this.asignatura2 = asignatura2;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
    public Alumno(String nombre, String apellido1, String apellido2, 
                    String curso, String grupo, String asignatura1, 
                    String asignatura2) {
        this.nombre = nombre;
        this.curso = curso;
        this.Apellido1 = apellido1;
        this.Apellido2 = apellido2;
        this.grupo = grupo;
        this.asignatura1 = asignatura1;
        this.asignatura2 = asignatura2;
        this.nota1 = 0.0;
        this.nota2 = 0.0;
    }

 public Alumno(String nombre, String apellido1, String apellido2, 
                    String curso, String asignatura1, 
                    String asignatura2) {
        this.nombre = nombre;
        this.curso = curso;
        this.Apellido1 = apellido1;
        this.Apellido2 = apellido2;
        this.grupo = "A";
        this.asignatura1 = asignatura1;
        this.asignatura2 = asignatura2;
        this.nota1 = 0.0;
        this.nota2 = 0.0;
    }

public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }
public void imprimirNotaMedia() {
        double media = calcularMedia();
        System.out.println("La nota media de " + nombre +" " + Apellido1 +" " + Apellido2 + " es: " + media);
    }
public void imprimirDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido1: " + Apellido1);
        System.out.println("Apellido2: " + Apellido2);
        System.out.println("Curso: " + curso);
        System.out.println("Grupo: " + grupo);
    }
// Getters y Setters
public void setNombre(String nombre) {
        this.nombre = nombre;
    }
public void setApellido1(String apellido1) {
        this.Apellido1 = apellido1;
    }
public void setApellido2(String apellido2) {
        this.Apellido2 = apellido2;
    }
public String getNombre() {
        return nombre;
    }
public String getApellido1() {
        return Apellido1;
    }
public String getApellido2() {
        return Apellido2;
    }
public int getEdad() {
        return edad;
    }
}
