package com.mohan.sbmongo.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@Document(collection = "library_settings")
public class LibrarySettings {
	@Id
	private String id;

	@Field("library_name")
	private String libraryName = "Central Library";

	@Field("library_address")
	private String libraryAddress;

	@Field("library_phone")
	private String libraryPhone;

	@Field("library_email")
	private String libraryEmail;

	@Field("library_website")
	private String libraryWebsite;

	@Field("opening_hours")
	private Map<String, String> openingHours;

	// Loan settings
	@Field("default_loan_days")
	private Integer defaultLoanDays = 14;

	@Field("student_loan_days")
	private Integer studentLoanDays = 21;

	@Field("faculty_loan_days")
	private Integer facultyLoanDays = 30;

	@Field("max_renewals")
	private Integer maxRenewals = 2;

	@Field("renewal_days")
	private Integer renewalDays = 7;

	@Field("max_books_per_member")
	private Integer maxBooksPerMember = 5;

	@Field("reservation_expiry_days")
	private Integer reservationExpiryDays = 3;

	@Field("max_reservations_per_member")
	private Integer maxReservationsPerMember = 3;

	// Fine settings
	@Field("overdue_fine_per_day")
	private Double overdueFinePerDay = 0.50;

	@Field("max_overdue_fine")
	private Double maxOverdueFine = 50.00;

	@Field("damage_fine_minor")
	private Double damageFineMinor = 10.00;

	@Field("damage_fine_major_percentage")
	private Double damageFineMajorPercentage = 50.0;

	@Field("lost_book_multiplier")
	private Double lostBookMultiplier = 2.0;

	@Field("grace_period_days")
	private Integer gracePeriodDays = 3;

	// Membership settings
	@Field("standard_membership_fee")
	private Double standardMembershipFee = 50.00;

	@Field("premium_membership_fee")
	private Double premiumMembershipFee = 100.00;

	@Field("student_membership_fee")
	private Double studentMembershipFee = 25.00;

	@Field("faculty_membership_fee")
	private Double facultyMembershipFee = 0.00;

	@Field("membership_duration_months")
	private Integer membershipDurationMonths = 12;

	@Field("renewal_reminder_days")
	private Integer renewalReminderDays = 30;

	// Notification settings
	@Field("send_due_reminders")
	private Boolean sendDueReminders = true;

	@Field("days_before_due_for_reminder")
	private Integer daysBeforeDueForReminder = 2;

	@Field("send_overdue_alerts")
	private Boolean sendOverdueAlerts = true;

	@Field("overdue_alert_frequency_days")
	private Integer overdueAlertFrequencyDays = 7;

	@Field("email_from_address")
	private String emailFromAddress = "noreply@library.com";

	@Field("email_from_name")
	private String emailFromName = "Library Management System";

	@Field("is_maintenance_mode")
	private Boolean isMaintenanceMode = false;

	@Field("maintenance_message")
	private String maintenanceMessage;

	@Field("updated_by")
	private String updatedBy;

	@Field("updated_at")
	private LocalDateTime updatedAt;

	// Helper methods
	public int getLoanDaysForMemberType(String memberType) {
		if (memberType == null)
			return defaultLoanDays;

		switch (memberType.toUpperCase()) {
		case "STUDENT":
			return studentLoanDays;
		case "FACULTY":
			return facultyLoanDays;
		default:
			return defaultLoanDays;
		}
	}

	public double getMembershipFeeForType(String memberType) {
		if (memberType == null)
			return standardMembershipFee;

		switch (memberType.toUpperCase()) {
		case "STUDENT":
			return studentMembershipFee;
		case "FACULTY":
			return facultyMembershipFee;
		case "PREMIUM":
			return premiumMembershipFee;
		default:
			return standardMembershipFee;
		}
	}

	public boolean isOpen(String day) {
		if (openingHours == null)
			return false;
		String hours = openingHours.get(day);
		return hours != null && !hours.equalsIgnoreCase("closed");
	}
}
