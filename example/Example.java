package example;
/*
Это простая программа на Java
Присвоить исходному файлу имя "Example.java"
*/
class Example {
    // Эта программа начинается с вызова метода main ()
public static void main(String args []) {
    System.out.println("Простая программа на Java.");
    }
}

class Average {
    public static void main(String args[]) {
        double nums[] = {10.1, 11.2, 12.3, 13.4, 14.5};
        double result = 0;
        int i;
        for(i=0; i<5; i++)
            result = result + nums[i];
        System.out.println("Среднее значение равно " + result / 5);
    }
}

