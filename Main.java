package lab2;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        //max
        int maxVal = MathUtils.max(3,5,7);
        System.out.println("Maximum: " + maxVal);

        //min
        int minVal = MathUtils.min(3, 5, 7);
        System.out.println("minimum: " + minVal);

        // solveLinear
        Optional<Double> linearSolution = MathUtils.solveLinear(2, -4);
        linearSolution.ifPresentOrElse(
                val -> System.out.println("Решение линейного уравнения: " + val),
                () -> System.out.println("Решения нет")
        );

        //getSign
        System.out.println("знак числа -10 : " + MathUtils.getSign(-10));

        // solveLinear
        List <Double> quadraticSolution = MathUtils.solveQuadratic(1, -3, 2);
        System.out.println("Корни квадратного уравнения :" + quadraticSolution);

        // sumEvenNumbers
        int sumEvens = MathUtils.sumEvenNumbers(10);
        System.out.println("Сумма четных чисел до 10 : " + sumEvens);

        // factorial
        long fact5 = MathUtils.factorial(5);
        System.out.println("Факториал 5 : " + fact5);

        // isPrime
        boolean prime = MathUtils.isPrime(17);
        System.out.println("17 простое?" + prime);

        //arithmeticMean
        double[][] matrix = {{1,2}, {3,4}};
        double mean = MathUtils.arithmeticMean(matrix);
        System.out.println("Среднее арифметическое " + mean);

        // geometricMean
        double geomMean = MathUtils.geometricMean(matrix);
        System.out.println("Среднее геометрическое " + geomMean);

        //sumEvenColumns
        double sumEvenCols = MathUtils.sumEvenColumns(matrix);
        System.out.println("Сумма элементов в четных столбцах " + sumEvenCols);

        // productOddRows
        double prodOddRows = MathUtils.productOddRows(matrix);
        System.out.println("Произведение элементов в нечетных строках " + prodOddRows);

    }
}
