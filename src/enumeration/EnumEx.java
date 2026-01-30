package enumeration;

import java.util.EnumSet;

public class EnumEx {
    public enum Day{
        Monday,Tuesday,Wednesday,Thursday,Friday,saturday,Sunday;
    }

    public static void main(String[] args) {
        EnumSet<Day> weekend = EnumSet.of(Day.saturday,Day.Sunday);

        for(Day w : weekend){
            System.out.println("weekend is " + w);
        }
    }

}
