package org.example;
import org.example.log.TripLog;
import org.example.model.Driver;
import org.example.model.Request;
import org.example.model.Trip;
import org.example.model.Vehicle;
import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;
public class TripLogTest {
    @Test
    public void log_writesFile() throws Exception {
        Path temp = Files.createTempFile("trips_test", ".log");
        TripLog tripLog = new TripLog(temp.toString());
        Driver d = Driver.builder().id("D1").name("Ivan").available(false).build();
        Vehicle v = Vehicle.builder().id("V1").plate("AA").seatCount(4).inService(false).build();
        Request r = Request.builder().id("R1").origin("A").destination("B").seatsRequired(1).requestedAt(LocalDateTime.now()).build();
        Trip t = Trip.builder().tripId("T1").driver(d).vehicle(v).request(r).start(LocalDateTime.now()).build();
        tripLog.log(t);
        String content = new String(Files.readAllBytes(temp));
        assertTrue(content.contains("T1"));
    }
}

