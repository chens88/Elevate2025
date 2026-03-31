package Hotel_Project;


import java.time.LocalDate;
import java.util.Calendar;

public class Clock {
    private long currTime;
    private Calendar date;

    public Clock(){
        this.currTime = System.currentTimeMillis();
        date = new Calendar.Builder()
                .setCalendarType("gregory")
                .build();
        date.setTimeInMillis(currTime);
    }

    public Clock(LocalDate date){
        this.currTime = System.currentTimeMillis();
        this.date = new Calendar.Builder()
                .setCalendarType("gregory")
                .setDate(date.getYear(), date.getMonthValue() - 1, date.getDayOfMonth())
                .build();
    }

    //Tick advances the clock by an hour
    public void tick(int flag){
        if(flag == 0){
            currTime -= 3_600_000;
        }
        else{
            currTime += 3_600_000;
        }
        date.setTimeInMillis(currTime);
    }

    public void advanceDay(){
        currTime += 86_400_000;
        date.setTimeInMillis(currTime);
    }

    //Month in calendar is by default 0 based
    public int getMonth(){
        return date.get(Calendar.MONTH) + 1;
    }

    public int getDate(){
        return date.get(Calendar.DAY_OF_MONTH);
    }

    public int getYear(){
        return date.get(Calendar.YEAR);
    }

    public int getHour(){
        return date.get(Calendar.HOUR_OF_DAY);
    }

    public int getMinute(){
        return date.get(Calendar.MINUTE);
    }
    //isBefore and isAfter factor in calendar day and the hour of the day
    public boolean isBefore(Calendar calendar){
        return date.before(calendar);
    }

    public boolean isAfter(Calendar calendar){
        return date.after(calendar);
    }

    public String formatTime(){
        String minute, hour;
        if(date.get(Calendar.MINUTE) < 10){
            minute = "0" + date.get(Calendar.MINUTE);
        }
        else{
            minute = "" + date.get(Calendar.MINUTE);
        }

        if(date.get(Calendar.HOUR_OF_DAY) < 10){
            hour = "0" + (date.get(Calendar.HOUR_OF_DAY));
        }
        else{
            hour = "" + date.get(Calendar.HOUR_OF_DAY);
        }

        return hour + ":" + minute;
    }

    public String formatDate(){
        return getMonth() + "/" + getDate() + "/" + getYear();
    }

    //0 -> winter, 1 -> spring, 2-> summer, 3-> fall
    public String getSeason(){
        int leap = 0;
        if(isLeapYear()){
            leap = 1;
        }

        // March 21 is 80th day of the year
        if(date.get(Calendar.DAY_OF_YEAR) < 80 + leap){
            return "Winter";
        }
        else if(date.get(Calendar.DAY_OF_YEAR) < 172 + leap){
            return "Spring";
        }
        else if(date.get(Calendar.DAY_OF_YEAR) < 264 + leap){
            return "Fall";
        }
        else{
            return "Winter";
        }
    }

    public boolean isLeapYear(){
        //A year is a leap year if it is divisible by 4 and not by 100
        //If it is divisible by 100, it can still be a leap year if it is also divisible by 400
        if(getYear() % 4 == 0){
            if(getYear() % 100 != 0) return true;
            else{
                if(getYear() % 400 == 0) return true;
            }
        }
        return false;
    }
}