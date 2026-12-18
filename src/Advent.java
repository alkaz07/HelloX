import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

public class Advent {
    static void main() {
        LocalDate ld = LocalDate.now();
        System.out.println("ld = " + ld);
        LocalDate newYear = LocalDate.of(ld.getYear()+1, 1,1);
        Period period = Period.between(ld, newYear);
        System.out.println("до Нового Года осталось... " + period.getMonths()+ " месяцев и "+period.getDays()+" дней");
    }
}
