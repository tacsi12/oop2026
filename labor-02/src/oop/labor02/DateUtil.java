package oop.labor02;

public class DateUtil {
    public static boolean leapYear(int y){
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    public static boolean isValidDate(int y, int m, int d){
        if( y <= 0) return false;
        if(m < 1 || m > 12) return  false;
        if((m == 1 || m == 3 || m == 5 || m== 7 || m == 8 || m == 10 || m == 12) &&( d > 31 || d < 1)) return false;
        if((m == 4 || m == 6 || m == 9 || m== 11) && (d > 30 || d < 1)) return false;
        if( leapYear(y)) {
            if( m == 2  && d > 29 ) {
                return false;
            }
        }else{
            if(m == 2 && d > 28) return false;
        }
        return true;
    }
}
