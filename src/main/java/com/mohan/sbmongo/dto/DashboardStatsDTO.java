package com.mohan.sbmongo.dto;

import java.util.Map;

import lombok.Data;

@Data
public class DashboardStatsDTO {
	// Book Statistics
	private long totalBooks;
	private long availableBooks;
	private long borrowedBooks;
	private long reservedBooks;
	private long lowStockBooks; // Less than 5 copies

	// Member Statistics
	private long totalMembers;
	private long activeMembers;
	private long expiredMemberships;
	private long membersWithOverdueBooks;
	private long membersWithUnpaidFines;

	// Loan Statistics
	private long totalLoans;
	private long activeLoans;
	private long overdueLoans;
	private long loansToday;
	private long returnsToday;

	// Fine Statistics
	private double totalFinesIssued;
	private double totalFinesCollected;
	private double totalFinesWaived;
	private double unpaidFinesTotal;

	// Popular Genres
	private Map<String, Long> genreDistribution;

	// Recent Activity
	private long newMembersThisWeek;
	private long newBooksThisMonth;
	private long loansThisWeek;

	// Performance Metrics
	private double averageLoanDuration; // in days
	private double averageFineAmount;
	private double collectionRate; // (collected fines / issued fines) * 100

	@Data
	public static class ChartData {
		private String label;
		private Long value;
		private String color;

		public ChartData(String label, Long value) {
			this.label = label;
			this.value = value;
		}
	}

	@Data
	public static class TimeSeriesData {
		private String date;
		private Long loans;
		private Long returns;
		private Double fines;

		public TimeSeriesData(String date, Long loans, Long returns, Double fines) {
			this.date = date;
			this.loans = loans;
			this.returns = returns;
			this.fines = fines;
		}
	}
}
