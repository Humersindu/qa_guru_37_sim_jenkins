package utils;

import com.github.javafaker.Faker;

import java.util.Locale;
import java.util.Random;

import static utils.Constant.*;

public class DataGenerator {

    Faker faker = new Faker(new Locale("en-US"));
    Random random = new Random();

    private int getRandom(int max) {
        return faker.number().numberBetween(0, max);
    }

    public String setFirstName () {
        return faker.name().firstName();
    }

    public String setLastName () {
        return faker.name().lastName();
    }

    public String setUserEmail () {
        return faker.internet().emailAddress();
    }

    public String setAddress () {
        return faker.address().fullAddress();
    }

    public String setNumber () {

        long min = 1_000_000_000L;
        long max = 9_999_999_999L;
        long phoneNumber = (faker.number().numberBetween(min, max));

        return String.valueOf(phoneNumber);
    }

    public String setGender () {
        return genders.get(faker.number().numberBetween(0,genders.size()-1));
    }

    public String dayNumber () {
        return  String.valueOf(faker.number().numberBetween(0,27));
    }

    public String month () {
        return MONTHS.get(faker.number().numberBetween(0,11));
    }

    public String year (int minYear, int maxYear) {
        return String.valueOf(faker.number().numberBetween(minYear, maxYear));
    }

    public int stateNumber () {
        return faker.number().numberBetween(0,DISTRICT_NUMBERS.size()-1);
    }

    public int cityNumber () {
        return faker.number().numberBetween(0,CITY_NUMBERS.size()-1);
    }

}
