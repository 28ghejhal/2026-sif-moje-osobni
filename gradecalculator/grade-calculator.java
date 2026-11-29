import java.util.Scanner;

class grade {
    static Double Percentage(double points, double max){
        return Math.round((points/max) * 1000.0) / 10.0 ;
    }
    static int Grade(Double percent){
        if (percent >= 90)
            return 1;
        else if (percent >= 75)
            return 2;
        else if (percent >= 50)
            return 3;
        else if (percent >= 30)
            return 4;
        else
            return 5;
    }
    static boolean is_passed(int grade){
        if (grade <= 4)
            return true;
        else
            return false;
    }
    static void result_message(double percent, int grade, boolean is_passed){
        String passed = "";
        if (is_passed == true) {
            passed = "splnen";
        }
        else if (is_passed == false){
            passed = "nesplnen";
        }

        System.out.println("Vysledek: " + percent + "%, znamka " + grade + ", test " + passed);

    }
    public static void main(String[] args) {
        System.out.println("Kolik bodu jsi ziskal?");
        Scanner myObj = new Scanner(System.in);
        double points = myObj.nextDouble();
        System.out.println("Jaky je maximalni pocet bodu?");
        Scanner myObj2 = new Scanner(System.in);
        double max = myObj2.nextDouble();
        
        Double percent = Percentage(points, max);
        int grade = Grade(percent);
        boolean is_pased = is_passed(grade);
        result_message(percent, grade, is_pased);


    }

}