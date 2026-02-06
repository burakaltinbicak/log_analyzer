package com.babu.log_analyzer.service;

import com.babu.log_analyzer.model.LogEntry;
import com.babu.log_analyzer.repository.LogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LogService {

    @Autowired
    private LogRepository logRepository;

    public LogEntry processLog(String rawMessage, String level) {
        LogEntry entry = new LogEntry();
        entry.setTimestamp(LocalDateTime.now());
        entry.setLogLevel(level);
        entry.setMessage(rawMessage);
        
        if (rawMessage.contains("NullPointerException")) {
            entry.setPossibleSolution("Check if an object is null before using it. Look for missing @Autowired.");
        } else if (rawMessage.contains("404")) {
            entry.setPossibleSolution("Page not found. Check your Controller mappings.");
        } else if (rawMessage.contains("AccessDenied")) {
            entry.setPossibleSolution("Security issue! Check user permissions.");
        } else {
            entry.setPossibleSolution("No specific solution found.");
        }
        // Hata Kodları buraya + olarak eklenebilir yada apı ile tamamı eklenebilir.-

        return logRepository.save(entry);
    }

    public List<LogEntry> getAllLogs() {
        return logRepository.findAll();
    }
}