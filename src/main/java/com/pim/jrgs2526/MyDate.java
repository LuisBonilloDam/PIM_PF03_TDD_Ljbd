package com.pim.jrgs2526;

public class MyDate {

    public static final String ERR_INVALID_YEAR = "Year value not valid";
    public static final String ERR_INVALID_MONTH = "Month value not valid";
    public static final String ERR_INVALID_DAY = "Day value not valid";
    public static final String ERR_INVALID_DATE = "Invalid date";

    //Variables
    private  int day;
    private  Months month;
    private  int year;

    //Creamos los constructores
    public MyDate()
    {
            this(1, Months.JANUARY, 1990);
    }

    public MyDate(int day, Months month, int year) {
        if (month == null)
        {
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        }
        if(day < 1 || day > daysInMonth(month, year))
        {
            throw new IllegalArgumentException(ERR_INVALID_DATE);
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }

    //Getter Y setters Faltantes
    public int  getDay()
    {
        return day;
    }
    public Months getMonth()
    {
        return month;
    }
    public int getYear()
    {
        return year;
    }


    public void setYear(int year)
    {
    }

    //Metodo para cambiar el mes

    public void setMonth(Months mm)
    {
        if(mm == null || day > daysInMonth(mm, year))
        {
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        }
        this.month = mm;
    }

    //Metodo para Cambiar el dia

    public void setDay(int day)
    {
        if(day < 1 || day > daysInMonth(month, year))
        {
            throw new IllegalArgumentException(ERR_INVALID_DAY);
        }
        this.day = day;
    }

    public enum Months {
        JANUARY(1),
        FEBRUARY(2),
        MARCH(3),
        APRIL(4),
        MAY(5),
        JUNE(6),
        JULY(7),
        AUGUST(8),
        SEPTEMBER(9),
        OCTOBER(10),
        NOVEMBER(11),
        DECEMBER(12);





        public final int monthNumber;



        private Months(int monthNumber) {
            this.monthNumber = monthNumber;
        }

        public static Months toMonth( int monthNumber ) {
            for (Months m : values())
                if (m.monthNumber == monthNumber)
                    return m;
            return null;
        }




        }
    //Metodo para saber si es bisiesto
    private static boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || y % 400 == 0;
    }

    //Metodo para saber los dias de el mes
    private static int daysInMonth(Months m, int y) {
        switch (m) {
            case FEBRUARY:
                return isLeapYear(y) ? 29 : 28;
            case APRIL: case JUNE: case SEPTEMBER: case NOVEMBER:
                return 30;
            default:
                return 31;
        }


    }
}

