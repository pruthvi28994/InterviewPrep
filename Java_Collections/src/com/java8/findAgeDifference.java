package com.java8;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class findAgeDifference {

	public static void main(String[] args) {
		Integer date = 19980410;
		System.out.println(LocalDate.now());
		var tempDate = LocalDate.parse(
				date.toString(), DateTimeFormatter.BASIC_ISO_DATE);
		System.out.println(tempDate+" =>"+ChronoUnit.YEARS.between(tempDate,LocalDate.now()));
		
		Period period = Period.between(tempDate, LocalDate.now());
		System.out.println("Difference: " + period.getYears() + " years " 
                + period.getMonths() + " months "
                + period.getDays() + " days ");
	}

}
