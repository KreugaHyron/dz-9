package org.example;
import org.example.dispatcher.Dispatcher;
import org.example.log.TripLog;
import org.example.model.Driver;
import org.example.model.Request;
import org.example.model.Vehicle;
import org.example.model.Trip;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
public class DispatcherTest {
    @Test
    public void assign_happyPath_assignsDriverAndVehicle() {
        List<Driver> drivers = new ArrayList<>();
        drivers.add(Driver.builder().id("D1").name("Ivan").available(true).build());

        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(Vehicle.builder().id("V1").plate("AA").seatCount(4).inService(true).build());

        TripLog tripLog = new TripLog(System.getProperty("java.io.tmpdir") + "/trips_test.log");
        Dispatcher dispatcher = new Dispatcher(drivers, vehicles, tripLog);

        Request r = Request.builder().id("R1").origin("A").destination("B").seatsRequired(2).requestedAt(LocalDateTime.now()).build();
        Optional<Trip> t = dispatcher.assign(r);

        assertTrue(t.isPresent());
        assertEquals("D1", t.get().getDriver().getId());
        assertEquals("V1", t.get().getVehicle().getId());
    }
    @Test
    public void assign_noVehicle_returnsEmpty() {
        List<Driver> drivers = new ArrayList<>();
        drivers.add(Driver.builder().id("D1").name("Ivan").available(true).build());
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(Vehicle.builder().id("V1").plate("AA").seatCount(1).inService(true).build());
        TripLog tripLog = new TripLog(System.getProperty("java.io.tmpdir") + "/trips_test.log");
        Dispatcher dispatcher = new Dispatcher(drivers, vehicles, tripLog);
        Request r = Request.builder().id("R1").origin("A").destination("B").seatsRequired(2).requestedAt(LocalDateTime.now()).build();
        Optional<Trip> t = dispatcher.assign(r);
        assertFalse(t.isPresent());
    }
    @Test
    public void assign_noDriver_returnsEmpty() {
        List<Driver> drivers = new ArrayList<>();
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(Vehicle.builder().id("V1").plate("AA").seatCount(4).inService(true).build());
        TripLog tripLog = new TripLog(System.getProperty("java.io.tmpdir") + "/trips_test.log");
        Dispatcher dispatcher = new Dispatcher(drivers, vehicles, tripLog);
        Request r = Request.builder().id("R1").origin("A").destination("B").seatsRequired(2).requestedAt(LocalDateTime.now()).build();
        Optional<Trip> t = dispatcher.assign(r);
        assertFalse(t.isPresent());
    }
}

