package com.automationPractice.utility;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility {

	
	
	public int getRandomNum(int range)
	{
		Random rand= new Random();
		return rand.nextInt(range);
	}
	
	public String getSysdate()
	{
		LocalDate lo= LocalDate.now();
		DateTimeFormatter dt=DateTimeFormatter.ofPattern("dd-MM-yyyy");
		return dt.format(lo);
	}
	
	public String getSysDateTime()
	{
		LocalDateTime lo=LocalDateTime.now();
		DateTimeFormatter dt=DateTimeFormatter.ofPattern("dd-MM-yyyy_hh-mm-");
		return dt.format(lo);
	}
}
