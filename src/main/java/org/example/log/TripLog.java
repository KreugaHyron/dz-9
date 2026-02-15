package org.example.log;
import org.example.model.Trip;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class TripLog {
    private final Path filePath;
    private final DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    public TripLog(String filePath) {
        this.filePath = new File(filePath).toPath();
        try {
            Files.createDirectories(this.filePath.getParent());
            if (!Files.exists(this.filePath)) Files.createFile(this.filePath);
        } catch (IOException e) {
            throw new RuntimeException("Unable to prepare log file", e);
        }
    }
    public synchronized void log(Trip trip) {
        String line = String.format("%s | tripId=%s | driver=%s | vehicle=%s | from=%s | to=%s\n",
                LocalDateTime.now().format(fmt),
                trip.getTripId(),
                trip.getDriver() != null ? trip.getDriver().getId() : "-",
                trip.getVehicle() != null ? trip.getVehicle().getId() : "-",
                trip.getRequest() != null ? trip.getRequest().getOrigin() : "-",
                trip.getRequest() != null ? trip.getRequest().getDestination() : "-");
        try (BufferedWriter w = new BufferedWriter(new FileWriter(filePath.toFile(), true))) {
            w.write(line);
        } catch (IOException e) {
            throw new RuntimeException("Unable to write to log file", e);
        }
    }
}

