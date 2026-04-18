package org.example;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import org.example.service.UserService;
import org.example.user.User;

public class Main {
    public static void main(String[] args) {

        long currId = 0;
        UserService userService = new UserService();
        System.out.println("Prueba de Object Cache.");
        System.out.println("Se guardará el último usuario registrado dentro del caché.");
        System.out.println("Al pedir un usuario guardado en la DB, este tomará el lugar dentro del caché.");
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Opciones:");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Buscar usuario registrado");
            int option = sc.nextInt();
            sc.nextLine();

            if (option == 1) {
                System.out.println("Ingrese el nombre de usuario");
                String name = sc.nextLine();
                System.out.println("Ingrese el rol del usuario");
                String role = sc.nextLine();
                List<String> preferences = new ArrayList<>();
                System.out.println("Indique las preferencias del usuario, una por una.");
                System.out.println("Cuando haya terminado, digite 'done'.");

                while (true) {
                    String preference = sc.nextLine();
                    if (preference.equals("done")) break;
                    preferences.add(preference);
                    System.out.println("Preferencia guardada.");
                }
                currId += 1;
                User user = new User(currId, name, role, preferences);
                userService.addUser(user);
                userService.cacheUser(user);

            } else if (option == 2) {
                System.out.println("Ingrese el ID del usuario.");
                long id = sc.nextLong();
                long start = System.currentTimeMillis();
                userService.getUser(id);
                long end = System.currentTimeMillis();
                System.out.println("Tiempo total: " + (end - start));

            } else {
                System.out.println("Opcion no permitida");
            }
        }
    }
}
