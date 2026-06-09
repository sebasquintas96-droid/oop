/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
// Sebastain Quintaz, Jirley Suarez

package com.mycompany.cars_project.java;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class Cars_projectJava {

    public static void mainMenu(){ 
        System.out.println("::: MAIN MENU :::\n"
                + "[1]. Users \n"
                + "[2]. Cities \n"
                + "[3]. Brands \n"
                + "[4]. Vehicles \n"
                + "[5]. Exit \n"
                + ".::: Press an option: ");
    } 
    public static void usersMainMenu(){
        System.out.println("::: Users :::\n"
                + "[1]. Create/register users \n"
                + "[2]. List users \n"
                + "[3]. Search user \n"
                + "[4]. Update user \n"
                + "[5]. Delete user \n"
                + "[6]. Exit \n"
                + ".::: Press an option: ");
    }
    public static void citiesMainMenu(){    
        System.out.println("::: Cities :::\n"
                + "[1]. Create/register city \n"
                + "[2]. List cities \n"
                + "[3]. Search city \n"
                + "[4]. Update city \n"
                + "[5]. Delete city \n"
                + "[6]. Exit \n"
                + ".::: Press an option: ");
    }
    public static void BrandsMainMenu(){
        System.out.println("::: Brands :::\n"
                + "[1]. Create/register brand \n"
                + "[2]. List brands \n"
                + "[3]. Search brand \n"
                + "[4]. Update brand \n"
                + "[5]. Delete brand \n"
                + "[6]. Exit \n"
                + ".::: Press an option: ");
    }
    public static void VehiclesMainMenu(){
        System.out.println("::: Vehicles :::\n"
                + "[1]. Create/register Vehicles \n"
                + "[2]. List Vehicles \n"
                + "[3]. Search Vehicles \n"
                + "[4]. Update Vehicles \n"
                + "[5]. Delete Vehicles \n"
                + "[6]. Exit \n"
                + ".::: Press an option: ");
    }

    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        ArrayList<Vehicles> vehicles = new ArrayList<>();

        int opt;
        boolean menu_status = true;
        boolean vehicles_main_menu = true;

        while (menu_status) {
            mainMenu();
            opt = data.nextInt();
            data.nextLine();

            switch (opt) {
                case 1:
                    System.out.println("Users module - coming soon");
                    break;

                case 2:
                    System.out.println("Cities module - coming soon");
                    break;

                case 3:
                    System.out.println("Brands module - coming soon");
                    break;

                case 4:
                    vehicles_main_menu = true;
                    while (vehicles_main_menu) {
                        VehiclesMainMenu();
                        opt = data.nextInt();
                        data.nextLine();

                        String vin = "", plate_number = "", model = "", color = "", status = "";
                        int id = 0, year = 0, mileage = 0, brand_id = 0, city_id = 0;

                        switch (opt) {

                            case 1:
                                System.out.println("=== Create new Vehicle ===");

                                System.out.print("Register VIN: ");
                                vin = data.nextLine();
                                System.out.print("Register plate number: ");
                                plate_number = data.nextLine();

                                // Validar VIN y placa duplicados
                                boolean vinExiste = false;
                                boolean placaExiste = false;
                                for (Vehicles v : vehicles) {
                                    if (v.getVin().equalsIgnoreCase(vin)) vinExiste = true;
                                    if (v.getPlate_number().equalsIgnoreCase(plate_number)) placaExiste = true;
                                }
                                if (vinExiste) {
                                    System.out.println("Error: ese VIN ya esta registrado!");
                                    break;
                                }
                                if (placaExiste) {
                                    System.out.println("Error: esa placa ya esta registrada!");
                                    break;
                                }

                                System.out.print("Register model: ");
                                model = data.nextLine();
                                System.out.print("Register color: ");
                                color = data.nextLine();
                                System.out.print("Register status: ");
                                status = data.nextLine();

                                System.out.print("Register ID: ");
                                id = data.nextInt(); data.nextLine();
                                System.out.print("Register year: ");
                                year = data.nextInt(); data.nextLine();
                                System.out.print("Register mileage: ");
                                mileage = data.nextInt(); data.nextLine();
                                System.out.print("Register brand ID: ");
                                brand_id = data.nextInt(); data.nextLine();

                                // Ciudad predeterminada con opciones
                                System.out.println("Seleccione la ciudad:");
                                System.out.println("[1]. Bogota");
                                System.out.println("[2]. Medellin");
                                System.out.println("[3]. Cali");
                                System.out.println("[4]. Barranquilla");
                                System.out.println("[5]. Cartagena");
                                int cityOpt = data.nextInt(); data.nextLine();
                                switch (cityOpt) {
                                    case 1: city_id = 1; System.out.println("Ciudad: Bogota"); break;
                                    case 2: city_id = 2; System.out.println("Ciudad: Medellin"); break;
                                    case 3: city_id = 3; System.out.println("Ciudad: Cali"); break;
                                    case 4: city_id = 4; System.out.println("Ciudad: Barranquilla"); break;
                                    case 5: city_id = 5; System.out.println("Ciudad: Cartagena"); break;
                                    default: city_id = 1; System.out.println("Opcion invalida, se asigna Bogota.");
                                }

                                Vehicles vehicle = new Vehicles(
                                    id, vin, plate_number, model,
                                    year, color, mileage, brand_id,
                                    city_id, status
                                );
                                vehicles.add(vehicle);
                                System.out.println("Vehiculo registrado exitosamente!");
                                break;

                            case 2:
                                System.out.println("=== List Vehicles ===");
                                System.out.println("Total vehicles: " + vehicles.size());
                                if (vehicles.size() == 0) {
                                    System.out.println("No vehicles!!!");
                                } else {
                                    for (Vehicles v : vehicles) {
                                        System.out.println("-------------------------");
                                        System.out.println("ID:           " + v.getId());
                                        System.out.println("VIN:          " + v.getVin());
                                        System.out.println("Plate number: " + v.getPlate_number());
                                        System.out.println("Model:        " + v.getModel());
                                        System.out.println("Year:         " + v.getYear());
                                        System.out.println("Color:        " + v.getColor());
                                        System.out.println("Mileage:      " + v.getMileage());
                                        System.out.println("Brand ID:     " + v.getBrand_id());
                                        System.out.println("City ID:      " + v.getCity_id());
                                        System.out.println("Status:       " + v.getStatus());
                                        System.out.println("Created at:   " + v.getCreated_at());
                                        System.out.println("Updated at:   " + v.getUpdated_at());
                                    }
                                }
                                break;

                            case 3:
                                System.out.println("=== Search Vehicle ===");
                                System.out.print("Enter VIN to search: ");
                                vin = data.nextLine();
                                boolean found = false;
                                for (Vehicles v : vehicles) {
                                    if (v.getVin().equalsIgnoreCase(vin)) {
                                        System.out.println("-------------------------");
                                        System.out.println("ID:           " + v.getId());
                                        System.out.println("VIN:          " + v.getVin());
                                        System.out.println("Plate number: " + v.getPlate_number());
                                        System.out.println("Model:        " + v.getModel());
                                        System.out.println("Year:         " + v.getYear());
                                        System.out.println("Color:        " + v.getColor());
                                        System.out.println("Mileage:      " + v.getMileage());
                                        System.out.println("Brand ID:     " + v.getBrand_id());
                                        System.out.println("City ID:      " + v.getCity_id());
                                        System.out.println("Status:       " + v.getStatus());
                                        System.out.println("Created at:   " + v.getCreated_at());
                                        System.out.println("Updated at:   " + v.getUpdated_at());
                                        found = true;
                                        break;
                                    }
                                }
                                if (!found) System.out.println("Vehicle not found!");
                                break;

                            case 4:
                                System.out.println("=== Update Vehicle ===");
                                System.out.print("Enter VIN of vehicle to update: ");
                                vin = data.nextLine();
                                boolean updated = false;
                                for (Vehicles v : vehicles) {
                                    if (v.getVin().equalsIgnoreCase(vin)) {
                                        System.out.print("New plate number (" + v.getPlate_number() + "): ");
                                        v.setPlate_number(data.nextLine());
                                        System.out.print("New model (" + v.getModel() + "): ");
                                        v.setModel(data.nextLine());
                                        System.out.print("New color (" + v.getColor() + "): ");
                                        v.setColor(data.nextLine());
                                        System.out.print("New status (" + v.getStatus() + "): ");
                                        v.setStatus(data.nextLine());
                                        System.out.print("New year (" + v.getYear() + "): ");
                                        v.setYear(data.nextInt()); data.nextLine();
                                        System.out.print("New mileage (" + v.getMileage() + "): ");
                                        v.setMileage(data.nextInt()); data.nextLine();
                                        System.out.print("New brand ID (" + v.getBrand_id() + "): ");
                                        v.setBrand_id(data.nextInt()); data.nextLine();

                                        System.out.println("Seleccione la nueva ciudad:");
                                        System.out.println("[1]. Bogota");
                                        System.out.println("[2]. Medellin");
                                        System.out.println("[3]. Cali");
                                        System.out.println("[4]. Barranquilla");
                                        System.out.println("[5]. Cartagena");
                                        int newCity = data.nextInt(); data.nextLine();
                                        switch (newCity) {
                                            case 1: v.setCity_id(1); break;
                                            case 2: v.setCity_id(2); break;
                                            case 3: v.setCity_id(3); break;
                                            case 4: v.setCity_id(4); break;
                                            case 5: v.setCity_id(5); break;
                                            default: System.out.println("Opcion invalida, ciudad no cambiada.");
                                        }

                                        v.setUpdated_at(LocalDateTime.now());
                                        System.out.println("Vehicle updated successfully!");
                                        updated = true;
                                        break;
                                    }
                                }
                                if (!updated) System.out.println("Vehicle not found!");
                                break;

                            case 5:
                                System.out.println("=== Delete Vehicle ===");
                                System.out.print("Enter VIN of vehicle to delete: ");
                                vin = data.nextLine();
                                Vehicles toDelete = null;
                                for (Vehicles v : vehicles) {
                                    if (v.getVin().equalsIgnoreCase(vin)) {
                                        toDelete = v;
                                        break;
                                    }
                                }
                                if (toDelete != null) {
                                    vehicles.remove(toDelete);
                                    System.out.println("Vehicle deleted successfully!");
                                } else {
                                    System.out.println("Vehicle not found!");
                                }
                                break;

                            case 6:
                                vehicles_main_menu = false;
                                System.out.println("Returning to main menu...");
                                break;

                            default:
                                System.out.println("Invalid option. Try again.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Bye, bye!");
                    menu_status = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}