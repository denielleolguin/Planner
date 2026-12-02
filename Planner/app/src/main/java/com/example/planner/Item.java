package com.example.planner;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Item
{
    private String subject;
    private String assignment;
    private String proficiency;
    private int currentgrade;
    private String date;
    private double priority;
     
    public Item(String subject, String assignment, String proficiency, int currentgrade, String date)
    {
        this.subject = subject;
        this.assignment = assignment;
        this.proficiency = proficiency;
        this.currentgrade = currentgrade;
        this.date = date;
        this.priority = priorityCalc(this);
    }

    public double getPriority() {
        return this.priority;
    }

    public int getCurrentgrade(){
        return this.currentgrade;
    }

    public String getDate(){
        return this.date;
    }

    public String toString()
    {
        return subject + " " + assignment + ": " + proficiency + ", " + currentgrade + ", due " + date + " -- priority " + priority;
    }

    public static double priorityCalc(Item entry)
    {
    // Mathematical formula for urgency provided by ChatGPT, programming and implementation done by me
      
      // Urgency = 100 / (days + 1)
      LocalDate dueDate = LocalDate.parse(entry.date);
      LocalDate today = LocalDate.now();
      long days = ChronoUnit.DAYS.between(today, dueDate);
      
      double urgency = 0;
      int gradeWeight = 0;
      int assignmentType = 0;
      int proficiencyWeight = 0;
      double weightUnrounded = 0.0;
      
      if (days <= 0)
      {
         urgency = 100;
      }
      
      else
      {
         urgency = 100.0 / (days + 1);
      }
      
      gradeWeight = 100 - entry.currentgrade;
      
      if (entry.assignment.equals("homework")) {
         assignmentType = 50;  
      }
      else if (entry.assignment.equals("exam")) {
         assignmentType = 100;  
      }
      
    
      if (entry.proficiency.equals("beginner")) {
         proficiencyWeight = 100;  
      }
      else if (entry.proficiency.equals("intermediate")) {
         proficiencyWeight = 60;
      }
      else if (entry.proficiency.equals("advanced")) {
         proficiencyWeight = 20;  
      }
      else if (entry.proficiency.equals("master")) {
         proficiencyWeight = 5;  
      }
      weightUnrounded = 0.45 * urgency + 0.25 * proficiencyWeight + 0.20 * gradeWeight + 0.10 * assignmentType;
      return (double) Math.round(weightUnrounded * 100) / 100;
    }
}