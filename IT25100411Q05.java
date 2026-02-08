public class IT25100411Q05{
    public static int add(int a, int b) { [cite: 119]
        return a + b;
    }

    public static int multiply(int a, int b) { [cite: 121]
        return a * b;
    }

    public static int square(int n) { [cite: 123]
        return n * n; [cite: 125]
    }

    public static void main(String[] args) { [cite: 126]
        // Expression 1: (3*4 + 5*7)^2
        int exp1 = square(add(multiply(3, 4), multiply(5, 7))); [cite: 127, 128]
        System.out.println("Result of (3*4 + 5*7)^2 = " + exp1); [cite: 129]

        // Expression 2: (4+7)^2 + (8+3)^2
        int exp2 = add(square(add(4, 7)), square(add(8, 3))); [cite: 130, 131]
        System.out.println("Result of (4+7)^2 + (8+3)^2 = " + exp2); [cite: 132]
    }
}