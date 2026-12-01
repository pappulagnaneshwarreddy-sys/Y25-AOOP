interface FareStrategy {
    double calculateFare(int hours);
}

class NormalFare implements FareStrategy {
    public double calculateFare(int hours) {
        return hours * 50;
    }
}

class WeekendFare implements FareStrategy {
    public double calculateFare(int hours) {
        return hours * 70;
    }
}

class FestivalFare implements FareStrategy {
    public double calculateFare(int hours) {
        return hours * 100;
    }
}

class ParkingCalculator {
    private FareStrategy strategy;

    ParkingCalculator(FareStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(FareStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(int hours) {
        return strategy.calculateFare(hours);
    }
}

public class StrategyPatternDemo {
    public static void main(String[] args) {
        ParkingCalculator calculator = new ParkingCalculator(new NormalFare());
        System.out.println("Normal Fare: " + calculator.calculate(2));

        calculator.setStrategy(new WeekendFare());
        System.out.println("Weekend Fare: " + calculator.calculate(2));

        calculator.setStrategy(new FestivalFare());
        System.out.println("Festival Fare: " + calculator.calculate(2));
    }
}
