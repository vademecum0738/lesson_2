import java.util.ArrayList;
import java.util.List;

public class Carmain {public static void main(String[] args) {

    List<Car> cars = new ArrayList<>();
    cars.add(new Car("Toyota","Camry","Білий",2021, 28000));
    cars.add(new Car("BMW","X5","Чорний",2022,65000));
    cars.add(new Car("Honda","Civic",   "Білий",   2020, 22000));
    cars.add(new Car("Volkswagen","Passat",  "Сірий",   2019, 19000));
    cars.add(new Car("Mercedes","C-Class", "Білий",   2023, 48000));

    System.out.println("all cars");
    for (Car car : cars) {
        System.out.println(car);
    }

    System.out.println("white cars");
    for (Car car : cars) {
        if (car.getColor().equals("Білий")) {
            System.out.println(car);
        }
    }

}
}