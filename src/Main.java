import Enums.DeliveryStatus;
import Enums.PackageType;
import Models.Courier;
import Models.Delivery;
import Models.Package;
import service.CourierService;
import service.DeliveryService;
import service.PackageService;
import service.serviceImpl.CourierServiceImpl;
import service.serviceImpl.DeliveryServiceImpl;
import service.serviceImpl.PackageServiceImpl;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        DeliveryService deliveryService = new DeliveryServiceImpl();
        CourierService courierService = new CourierServiceImpl();
        PackageService packageService = new PackageServiceImpl();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("""
                    ====MENU====
                    1. Add courier
                    2. Get available courier
                    3. Get available couriers
                    4. Get all couriers
                    5. Get couriers by rating
                    6. Update courier status
                    7. Set courier rating
                    8. Create package
                    9. Sort packages by type
                    10. Sort packages by weight
                    11. Add delivery
                    12. Delete delivery
                    13. Get deliveries by status
                    14. Get delivery by courier
                    15. Update delivery status
                    """);
            System.out.println("Your choice:");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1-> {
                    System.out.println("Enter courier id:");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Enter courier full name:");
                    String name = scanner.nextLine();
                    System.out.println("Enter courier rating:");
                    int rating = scanner.nextInt();
                    System.out.println("Is courier available:");
                    boolean available = scanner.nextBoolean();

                    Courier courier = new Courier(id,name,rating,available);
                    System.out.println(courierService.addCourier(courier));
                }
                case 2->{
                    System.out.println("Available? (true,false):");
                    boolean available = scanner.nextBoolean();
                    System.out.println(courierService.getAvailableCourier(available));
                }
                case 3->{
                    System.out.println("Available couriers:");
                    System.out.println(courierService.getAvailableCouriers());
                }
                case 4->{
                    System.out.println("All couriers:");
                    System.out.println(courierService.getAllCouriers());
                }
                case 5->{
                    System.out.println("Rating:");
                    double rating = scanner.nextDouble();
                    System.out.println(courierService.getCourierByRating(rating));
                }
                case 6->{
                    System.out.println("Enter courier id:");
                    long id = scanner.nextLong();
                    System.out.println("Is available? (true,false):");
                    boolean available = scanner.nextBoolean();
                    System.out.println(courierService.updateCourierStatus(id,available));
                }
                case 7->{
                    System.out.println("Enter courier id:");
                    long id = scanner.nextLong();
                    System.out.println("Enter new rating:");
                    double newRating = scanner.nextDouble();
                    System.out.println("Rating updated:");
                    System.out.println(courierService.setCourierRating(id,newRating));
                }
                case 8->{
                    System.out.println("Enter package id:");
                    long id = scanner.nextLong();
                    System.out.println("Enter weight:");
                    double weight = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter package type: "+ Arrays.toString(PackageType.values()));
                    PackageType type = PackageType.valueOf((scanner.nextLine().toUpperCase()));
                    Package p = new Package(id,weight,type);
                    System.out.println(packageService.createPackage(p));
                }
                case 9->{
                    System.out.println("Sorted packages by type:");
                    System.out.println(packageService.sortPackageByType());
                }
                case 10->{
                    System.out.println("Sorted packages by weight:");
                    System.out.println(packageService.sortPackageByWeight());
                }
                case 11->{
                    System.out.println("Enter delivery id:");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Enter address:");
                    String address = scanner.nextLine();
                    System.out.println("Enter price(true,false):");
                    boolean price = scanner.nextBoolean();
                    scanner.nextBoolean();
                    System.out.println("Delivery status: "+ Arrays.toString(DeliveryStatus.values()));
                    DeliveryStatus status = DeliveryStatus.valueOf(scanner.nextLine().toUpperCase());
                    System.out.println("Enter courier id:");
                    long courierId = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Enter package id:");
                    long pacId = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Enter courier name: ");
                    String name = scanner.nextLine();
                    Courier courier = new Courier(id,name,5,true);
                    System.out.println("Enter package id:");
                    long packId = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Enter package weight:");
                    double weight = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter package type: " + Arrays.toString(PackageType.values()));
                    PackageType type = PackageType.valueOf(scanner.nextLine().toUpperCase());
                    Package packag = new Package(pacId,weight,type);
                    Delivery delivery = new Delivery(id,address, LocalDate.now(),price,status,courier,packag);
                    System.out.println(deliveryService.addDelivery(delivery));
                }
                case 12->{
                    System.out.println("Enter delivery id:");
                    long id = scanner.nextLong();
                    System.out.println(deliveryService.deleteDelivery(id));
                }
                case 13->{
                    System.out.println("Enter status: "+ Arrays.toString(DeliveryStatus.values()));
                    DeliveryStatus deliveryStatus = DeliveryStatus.valueOf(scanner.nextLine().toUpperCase());
                    System.out.println(deliveryService.getDeliveriesByStatus(deliveryStatus));
                }
                case 14->{
                    System.out.println("Enter courier id:");
                    long id= scanner.nextLong();
                    System.out.println(deliveryService.getDeliveryByCourier(id));
                }
                case 15->{
                    System.out.println("Enter delivery id:");
                    long id = scanner.nextLong();
                    System.out.println("Enter new status: " + Arrays.toString(DeliveryStatus.values()));
                    scanner.nextLine();
                    DeliveryStatus deliveryStatus = DeliveryStatus.valueOf(scanner.nextLine().toUpperCase());
                    System.out.println(deliveryService.upDateDeliveryStatus(id,deliveryStatus));
                }
            }
        }
    }
}