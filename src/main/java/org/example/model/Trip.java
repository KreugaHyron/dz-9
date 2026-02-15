package org.example.model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Trip {
    private String tripId;
    private Request request;
    private Driver driver;
    private Vehicle vehicle;
    private LocalDateTime start;
    private LocalDateTime end;
}

