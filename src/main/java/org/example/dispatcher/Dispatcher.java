package org.example.dispatcher;
import org.example.log.TripLog;
import org.example.model.Driver;
import org.example.model.Request;
import org.example.model.Trip;
import org.example.model.Vehicle;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
public class Dispatcher {
    private final List<Driver> drivers;
    private final List<Vehicle> vehicles;
    private final TripLog tripLog;
    public Dispatcher(List<Driver> drivers, List<Vehicle> vehicles, TripLog tripLog) {
        this.drivers = drivers;
        this.vehicles = vehicles;
        this.tripLog = tripLog;
    }
    public synchronized Optional<Trip> assign(Request request) {
        Driver driver = drivers.stream().filter(Driver::isAvailable).findFirst().orElse(null);
        if (driver == null) return Optional.empty();
        Vehicle vehicle = vehicles.stream().filter(v -> v.isInService() && v.getSeatCount() >= request.getSeatsRequired()).findFirst().orElse(null);
        if (vehicle == null) return Optional.empty();
        driver.setAvailable(false);
        vehicle.setInService(false);
        Trip trip = Trip.builder()
                .tripId(UUID.randomUUID().toString())
                .request(request)
                .driver(driver)
                .vehicle(vehicle)
                .start(LocalDateTime.now())
                .build();
        tripLog.log(trip);
        return Optional.of(trip);
    }
}

