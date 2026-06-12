package herenciapersona;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainPersona {
    public static void main(String[] args) {
        List<Persona> listado = new ArrayList<Persona>();
        Scanner sc = new Scanner(System.in);
        String nombre, cedula, universidad, carrera, especialidad, tesis;
        int hora, opc;
        double valorHora;

        do{
            menu();
            System.out.println("Ingrese una opción: ");
            opc = Integer.parseInt(sc.nextLine());
            switch (opc) {
                case 1:{
                    System.out.println("Ingrese el cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese el universidad: ");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese el carrera: ");
                    carrera = sc.nextLine();
                    listado.add(new AlumnoPregrado(cedula, nombre, universidad, carrera));
                }break;

                case 2:{
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese la universidad: ");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese el carrera: ");
                    carrera = sc.nextLine();
                    System.out.println("Ingrese la tesis: ");
                    tesis = sc.nextLine();

                    listado.add(new AlumnoMagister(cedula, universidad, carrera, tesis));
                }break;

                case 3: {
                    System.out.println("Cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Especialidad: ");
                    especialidad = sc.nextLine();
                    System.out.println("Horas: ");
                    hora = Integer.parseInt(sc.nextLine());
                    System.out.println("Valor por hora: ");
                    valorHora = Double.parseDouble(sc.nextLine());
                    listado.add(new ProfesorHora(cedula, nombre, especialidad, hora, valorHora));
                }break;

                case 4:{
                    for(Persona p: listado){
                        System.out.println(p.toString());
                    }
                }break;

                case 5: {
                    double nomina = 0;
                    for (Persona p : listado) {
                        if (p instanceof ProfesorHora) {
                            ProfesorHora ph = (ProfesorHora) p;
                            nomina += ph.calcularSalario();
                        }
                    }
                    System.out.println("Nómina total: $" + nomina);
                } break;

                case 6: {
                    for (int i = 0; i < listado.size(); i++) {
                        if (listado.get(i) instanceof AlumnoPregrado) {
                            System.out.println(listado.get(i).toString());
                        }
                    }
                } break;

                case 7: {
                    for (int i = 0; i < listado.size(); i++) {
                        if (listado.get(i) instanceof AlumnoMagister) {
                            System.out.println(listado.get(i).toString());
                        }
                    }
                } break;

                case 8: {
                    for (Persona p : listado) {
                        if (p instanceof ProfesorHora) {
                            ProfesorHora ph = (ProfesorHora) p;
                            System.out.println(ph.toString() + " | Salario: $" + ph.calcularSalario());
                        }
                    }
                } break;

                case 9: {
                    System.out.println();
                }break;
            }
        }while (opc != 9);
    }

    public static void menu(){
        System.out.println("1. Ingresar alumno pregrado");
        System.out.println("2. Ingresar alumno maestría");
        System.out.println("3. Ingresar profesor por horas");
        System.out.println("4. Mostrar todo");
        System.out.println("5. Mostrar alumno pregrado");
        System.out.println("6. Mostrar alumno maestría");
        System.out.println("7. Mostrar profesor por horas");
        System.out.println("8. Calcular nómina");
        System.out.println("9. Salir");
    }
}