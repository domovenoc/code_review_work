public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int dif(int a, int b) {
        return a - b;
    }

    public int div(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }

    public int times(int a, int b) {
        return a * b;
    }

    public int solver() {
        // Вычисляем выражение: (12 + 8) * 3 - 20 / 4 = 55
        int sumPart = add(12, 8);
        int mulPart = times(sumPart, 3);
        int divPart = div(20, 4);
        return dif(mulPart, divPart);

    public int add(int a, int b){
        return a + b;
    }
    public int dif(int a, int b){
        return a - b;
    }
    public int div(int a, int b){
        return (a / b);
    }
    public int times(int a, int b){
        return (a * b);
    }
    public int solver(){
        return (a + b * b / a * a);
    }
}