package app;

import app.annotations.Author;
import app.annotations.MethodInfo;

public class ArrayUtils {

    @MethodInfo(name = "sum", type = "int", description = "Sums array elements")
    @Author(firstName = "John", lastName = "Doe")
    public int sum(int[] numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }

    @MethodInfo(name = "findMax", type = "int", description = "Finds max number")
    @Author(firstName = "Jane", lastName = "Doe")
    public int findMax(int[] numbers) {
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) max = num;
        }
        return max;
    }
}
