package com.game.tictactoc.repository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@RestController
@RequestMapping("/api/tictactoe")
public class Controller {
    @PostMapping("/select-day")
    public ResponseEntity<Map<String, String>> selectDay(@RequestBody Map<String, String> request) {
        String selectedDay = request.get("day");
        Map<String, String> response;

        try {
            DayOfWeek dayOfWeek = parseDayOfWeek(selectedDay);
            LocalDate today = LocalDate.now();
            LocalDate nextDate = today.with(java.time.temporal.TemporalAdjusters.nextOrSame(dayOfWeek));
            String formattedDate = nextDate.format(DateTimeFormatter.ofPattern("dd MMMM yyyy"));

            response = Map.of("date", formattedDate);
        } catch (IllegalArgumentException e) {
            response = Map.of("error", "Hari tidak valid. Gunakan: senin, selasa, rabu, kamis, jumat, sabtu, minggu");
        }

        return ResponseEntity.ok(response);
    }

    private DayOfWeek parseDayOfWeek(String day) {
        switch (day.toLowerCase()) {
            case "senin": return DayOfWeek.MONDAY;
            case "selasa": return DayOfWeek.TUESDAY;
            case "rabu": return DayOfWeek.WEDNESDAY;
            case "kamis": return DayOfWeek.THURSDAY;
            case "jumat": return DayOfWeek.FRIDAY;
            case "sabtu": return DayOfWeek.SATURDAY;
            case "minggu": return DayOfWeek.SUNDAY;
            default: throw new IllegalArgumentException("Hari tidak dikenal");
        }
    }

}
