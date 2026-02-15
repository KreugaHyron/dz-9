package org.example;
import org.example.dispatcher.Dispatcher;
import org.example.log.TripLog;
import org.example.model.Driver;
import org.example.model.Request;
import org.example.model.Trip;
import org.example.model.Vehicle;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
public class Main {
    public static void main(String[] args) throws IOException {
        Properties props = new Properties();
        try (InputStream is = Main.class.getResourceAsStream("/config.properties")) {
            if (is != null) props.load(is);
        }
        System.out.println("props.local.hello = " + props.getProperty("props.local.hello"));
        System.out.println("props.mvn.hello = " + props.getProperty("props.mvn.hello"));
        List<Driver> drivers = new ArrayList<>();
        drivers.add(Driver.builder().id("D1").name("Ivan").available(true).build());
        drivers.add(Driver.builder().id("D2").name("Petro").available(true).build());
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(Vehicle.builder().id("V1").plate("AA-1111").seatCount(4).inService(true).build());
        vehicles.add(Vehicle.builder().id("V2").plate("BB-2222").seatCount(2).inService(true).build());
        TripLog tripLog = new TripLog("logs/trips.log");
        Dispatcher dispatcher = new Dispatcher(drivers, vehicles, tripLog);
        Request r1 = Request.builder()
                .id("R1")
                .origin("Kyiv")
                .destination("Lviv")
                .seatsRequired(2)
                .requestedAt(LocalDateTime.now())
                .build();
        Optional<Trip> assigned = dispatcher.assign(r1);
        System.out.println("Assignment result for R1: " + (assigned.isPresent() ? "assigned" : "not assigned"));
        Request r2 = Request.builder()
                .id("R2")
                .origin("Odesa")
                .destination("Kharkiv")
                .seatsRequired(10)
                .requestedAt(LocalDateTime.now())
                .build();
        Optional<Trip> assigned2 = dispatcher.assign(r2);
        System.out.println("Assignment result for R2: " + (assigned2.isPresent() ? "assigned" : "not assigned"));
    }
}
