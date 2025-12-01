package lab2;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class MathUtils {

    private MathUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Возвращает наибольшее из трех целых чисел.
     *
     * @param a Первое число.
     * @param b Второе число.
     * @param c Третье число.
     * @return Наибольшее из a, b и c.
     */
    public static int max(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    /**
     * Возвращает наименьшее из трех целых чисел.
     *
     * @param a Первое число.
     * @param b Второе число.
     * @param c Третье число.
     * @return Наименьшее из a, b и c.
     */
    public static int min(int a, int b, int c) {
        return Math.min(a, Math.min(b, c));
    }

    /**
     * Решает линейное уравнение вида ax + b = 0.
     *
     * @param a Коэффициент при x.
     * @param b Свободный член.
     * @return Optional, содержащий решение, если a не равно 0, иначе пустой Optional.
     */
    public static Optional<Double> solveLinear(double a, double b) {
        if (a == 0) {
            return Optional.empty(); // Решения нет или бесконечно много решений
        }
        return Optional.of(-b / a);
    }

    /**
     * Возвращает строковое представление знака числа.
     *
     * @param number Число, для которого нужно определить знак.
     * @return "Положительное", если number > 0; "Нулевое", если number == 0; "Отрицательное", если number < 0.
     */
    public static String getSign(int number) {
        if (number > 0) {
            return "Положительное";
        } else if (number == 0) {
            return "Нулевое";
        } else {
            return "Отрицательное";
        }
    }

    /**
     * Решает квадратное уравнение ax² + bx + c = 0.
     *
     * @param a Коэффициент при x².
     * @param b Коэффициент при x.
     * @param c Свободный член.
     * @return Список решений квадратного уравнения. Если решений нет, возвращается пустой список.
     * @throws IllegalArgumentException Если a равно 0 (уравнение не квадратное).
     */
    public static List<Double> solveQuadratic(double a, double b, double c) {
        if (a == 0) {
            throw new IllegalArgumentException("Коэффициент 'a' не может быть равен 0. Уравнение не является квадратным.");
        }
        List<Double> solutions = new ArrayList<>();
        double discriminant = b * b - 4 * a * c;
        if (discriminant > 0) {
            double x1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double x2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            solutions.add(x1);
            solutions.add(x2);
        } else if (discriminant == 0) {
            double x = -b / (2 * a);
            solutions.add(x);
        }
        return solutions;
    }

    /**
     * Вычисляет сумму всех чётных чисел от 2 до n (включительно).
     *
     * @param n Верхняя граница диапазона.
     * @return Сумма четных чисел от 2 до n.
     * @throws IllegalArgumentException Если n меньше 2.
     */
    public static int sumEvenNumbers(int n) {
        if (n < 2) {
            throw new IllegalArgumentException("Аргумент 'n' должен быть не меньше 2.");
        }
        int sum = 0;
        for (int i = 2; i <= n; i += 2) {
            sum += i;
        }
        return sum;
    }

    /**
     * Вычисляет факториал заданного числа.
     *
     * @param n Число, для которого необходимо вычислить факториал.
     * @return Факториал числа n.
     * @throws IllegalArgumentException Если n отрицательно.
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал не определен для отрицательных чисел.");
        }
        if (n == 0) {
            return 1;
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /**
     * Определяет, является ли число простым.
     *
     * @param number Число для проверки.
     * @return true, если число простое, иначе false.
     * @throws IllegalArgumentException Если число меньше или равно 1.
     */
    public static boolean isPrime(int number) {
        if (number <= 1) {
            throw new IllegalArgumentException("Число должно быть больше 1, чтобы быть простым.");
        }
        if (number <= 3) {
            return true;
        }
        if (number % 2 == 0 || number % 3 == 0) {
            return false;
        }
        for (int i = 5; i * i <= number; i = i + 6) {
            if (number % i == 0 || number % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Вычисляет среднее арифметическое всех элементов матрицы.
     *
     * @param matrix Матрица чисел.
     * @return Среднее арифметическое элементов матрицы, или 0, если матрица пуста.
     * @throws IllegalArgumentException Если матрица имеет нулевую длину или содержит null.
     */
    public static double arithmeticMean(double[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("Матрица не может быть null или пустой.");
        }

        int totalElements = 0;
        double sum = 0;

        for (double[] row : matrix) {
            if (row == null) {
                throw new IllegalArgumentException("Строка в матрице не может быть null.");
            }
            for (double element : row) {
                sum += element;
                totalElements++;
            }
        }

        if (totalElements == 0) {
            return 0; // Обработка случая, когда матрица пуста
        }

        return sum / totalElements;
    }

    /**
     * Вычисляет среднее геометрическое всех элементов матрицы.
     *
     * @param matrix Матрица чисел.
     * @return Среднее геометрическое элементов матрицы, или 0, если матрица пуста или содержит 0.
     * @throws IllegalArgumentException Если матрица имеет нулевую длину или содержит null.
     */
    public static double geometricMean(double[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("Матрица не может быть null или пустой.");
        }

        int totalElements = 0;
        double product = 1;

        for (double[] row : matrix) {
            if (row == null) {
                throw new IllegalArgumentException("Строка в матрице не может быть null.");
            }
            for (double element : row) {
                if (element == 0) {
                    return 0; // Если есть 0, то среднее геометрическое равно 0
                }
                product *= element;
                totalElements++;
            }
        }

        if (totalElements == 0) {
            return 0; // Обработка случая, когда матрица пуста
        }

        return Math.pow(product, 1.0 / totalElements);
    }

    /**
     * Вычисляет сумму элементов матрицы, расположенных в столбцах с чётными индексами (0, 2, 4, ...).
     *
     * @param matrix Матрица чисел.
     * @return Сумма элементов в четных столбцах.
     * @throws IllegalArgumentException Если матрица имеет нулевую длину или содержит null.
     */
    public static double sumEvenColumns(double[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("Матрица не может быть null или пустой.");
        }

        double sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i] == null) {
                throw new IllegalArgumentException("Строка в матрице не может быть null.");
            }
            for (int j = 0; j < matrix[i].length; j += 2) {
                sum += matrix[i][j];
            }
        }
        return sum;
    }

    /**
     * Вычисляет произведение всех элементов матрицы, расположенных в строках с нечётными индексами (1, 3, 5, ...).
     *
     * @param matrix Матрица чисел.
     * @return Произведение элементов в нечетных строках.
     * @throws IllegalArgumentException Если матрица имеет нулевую длину или содержит null.
     */
    public static double productOddRows(double[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("Матрица не может быть null или пустой.");
        }

        double product = 1;
        boolean hasElements = false; //флаг для проверки есть ли элементы в нечетных строках

        for (int i = 1; i < matrix.length; i += 2) {
            if (matrix[i] == null) {
                throw new IllegalArgumentException("Строка в матрице не может быть null.");
            }
            for (double element : matrix[i]) {
                product *= element;
                hasElements = true;
            }
        }
        // Если в нечетных строках нет элементов, возвращаем 0, чтобы указать, что произведение не определено
        return hasElements ? product : 0;
    }

}
