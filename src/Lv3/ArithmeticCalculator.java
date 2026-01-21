package Lv3;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ArithmeticCalculator {

    private final List<Double> results = new ArrayList<>();

    public <T extends Number, U extends Number> double calculate(T num1, U num2, OperatorType operator) {
        double double1 = num1.doubleValue();
        double double2 = num2.doubleValue();
        double result = operator.apply(double1, double2);

        results.add(result);
        return result;
    }

    public List<Double> getResults() {
        return results;
    }

    public void removeResult() {
        results.remove(0);
    }

    // 특정 값보다 큰 결과 조회 (람다 & 스트림 활용)
    public List<Double> getResultsGreaterThan(double threshold) {
        return results.stream()
                .filter(v -> v > threshold)
                .collect(Collectors.toList());
    }


}