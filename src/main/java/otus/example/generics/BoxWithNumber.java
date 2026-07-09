package otus.example.generics;

import lombok.Data;

import java.util.List;

@Data
public class BoxWithNumber<N extends Number> {
    private N[] numbers;

    public BoxWithNumber(N... numbers) {
        this.numbers = numbers;
    }

    public double average() {
        double avg = 0.0;
        for (int i = 0; i < numbers.length; i++) {
            avg +=  numbers[i].doubleValue();
        }

        avg /= numbers.length;
        return avg;
    }

    public boolean compareAverage(BoxWithNumber<?> another){
//        return this.average() == another.average(); //не хорошо
        return Math.abs(this.average() - another.average())< 0.001;
    }

    public double listAvg(List<? extends Number> numericData) {
        double avg = 0.0;
        for (N o : numbers) {
            avg += o.doubleValue();
        }
        return avg;
    }
}
