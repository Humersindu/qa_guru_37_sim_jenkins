package pages.component;

import static com.codeborne.selenide.Selenide.$;

public class CalendarComponent {

    public void setDate(String day, String month, String year) {
        $(".react-datepicker__month-select").selectOption(month);
        $(".react-datepicker__year-select").selectOption(year);
        $(".react-datepicker__day--0" + convertDay(day) + ":not(.react-datepicker__day--outside-month)").click();
    }

    private String convertDay(String day) {
        return String.format("%02d", Integer.parseInt(day));
    }
}
