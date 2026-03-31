package Hotel_Project;

import java.time.LocalDate;

public class DateFlag implements Comparable<DateFlag> {
    private LocalDate date;
    private int flag;

    public DateFlag(LocalDate date, int flag){
        this.date = date;
        this.flag = flag;
    }
    @Override
    public int compareTo(DateFlag otherDateFlag){
        return date.compareTo(otherDateFlag.date);
    }

    public int getFlag(){
        return flag;
    }
}
