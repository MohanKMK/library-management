package com.mohan.sbmongo.repo;


import com.mohan.sbmongo.model.LibrarySettings;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LibrarySettingsRepository extends MongoRepository<LibrarySettings, String> {
    
    // Find by library name
    Optional<LibrarySettings> findByLibraryName(String libraryName);
    
    // Check if maintenance mode is enabled
    default boolean isMaintenanceMode() {
        return findAll().stream()
            .findFirst()
            .map(LibrarySettings::getIsMaintenanceMode)
            .orElse(false);
    }
    
    // Get current settings (assuming single settings document)
    default LibrarySettings getCurrentSettings() {
        return findAll().stream()
            .findFirst()
            .orElseGet(() -> {
                // Create default settings if none exist
                LibrarySettings defaultSettings = new LibrarySettings();
                defaultSettings.setLibraryName("Default Library");
                defaultSettings.setUpdatedAt(java.time.LocalDateTime.now());
                return save(defaultSettings);
            });
    }
    
    // Update settings
    default LibrarySettings updateSettings(LibrarySettings newSettings) {
        // Delete existing settings (assuming single document)
        deleteAll();
        
        // Set timestamp
        newSettings.setUpdatedAt(java.time.LocalDateTime.now());
        
        // Save new settings
        return save(newSettings);
    }
    
    // Get loan days for member type
    default int getLoanDaysForMemberType(String memberType) {
        return getCurrentSettings().getLoanDaysForMemberType(memberType);
    }
    
    // Get overdue fine per day
    default double getOverdueFinePerDay() {
        return getCurrentSettings().getOverdueFinePerDay();
    }
    
    // Check if sending due reminders is enabled
    default boolean shouldSendDueReminders() {
        return getCurrentSettings().getSendDueReminders();
    }
}