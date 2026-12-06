import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;


class gradereport{
    static Double average(List<Integer> grades){
        //vrátí průměr známek ze seznamu zaokrouhlený na 2 desetinná místa. Pro prázdný seznam vrátí None.
        if( grades == null || grades.isEmpty()){
            return null;
        }
        double sum = 0;
        for (int grade : grades){
            sum = sum + grade;
        }
        double avg = sum / grades.size();
        return Math.round(avg * 100.0 ) / 100.0;
    }
    static Map<Integer, Integer> grade_counter(List<Integer> grades){
        // vrátí slovník známka → počet výskytů. Obsahuje jen známky, které v seznamu jsou.
        Map<Integer, Integer> counts = new HashMap<>();
        if(grades == null){
            return counts;
        }
        for (int grade : grades){
            counts.put(grade, counts.getOrDefault(grade, 0) + 1);
        }
        return counts;
    }
    static Map<String, Double> student_average(Map<String, List<Integer>> students){
        //vrátí nový slovník jméno → průměr.
        Map<String, Double> result = new HashMap<>();
        if (students == null){
            return null;
        }
        for (var entry : students.entrySet()){
            String name = entry.getKey();
            List<Integer> grades = entry.getValue();
            result.put(name, average(grades) );
        }
        return result;
    }
    static String best_student(Map<String, List<Integer>> students){
        //vrátí jméno studenta s nejnižším průměrem. Pokud mají dva studenti stejný průměr, vrátí toho, který je ve slovníku dřív. Pro prázdný slovník vrátí None
        if(students == null){
            return null;
        }
        String bestname = null;
        Double lowavg = null;
        for (var entry : students.entrySet()) {
            String name = entry.getKey();
            Double avg = average(entry.getValue());
        
            if(avg == null){
                continue;
            }
            if (lowavg == null || avg < lowavg) {
                lowavg = avg;
                bestname = name;
            }
        }
        return bestname;
    }
    static List<String> failing_students(Map<String, List<Integer>> students){
        //vrátí seznam jmen studentů, kteří mají aspoň jednu pětku, v pořadí podle slovníku.
        List<String> failing = new ArrayList<>();
        if(students == null){
            return null;
        }
        for (var entry : students.entrySet()) {
            List<Integer> grades = entry.getValue();
            if (grades != null && grades.contains(5)) {
                failing.add(entry.getKey());
        }
        }
        return failing;
    }
    public static void main(String[] args){
        var students = Map.of(
            "Jana", List.of(1, 2, 1, 1),
            "Petr", List.of(3, 5, 2, 4),
            "Eva", List.of(2, 2, 3, 1),
            "Tomas", List.of(5, 4, 5, 3)
        );
        System.out.println("Průměry studentů:");
        var averages = student_average(students);
        for (var entry : averages.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println("\nNejlepší student: " + best_student(students));
        List<String> failing = failing_students(students);
        System.out.println("Studenti s pětkou: " + String.join(", ", failing));
        List<Integer> allGrades = new ArrayList<>();
        for (List<Integer> grades : students.values()) {
            allGrades.addAll(grades);
        }
        Map<Integer, Integer> counts = grade_counter(allGrades);
        System.out.println("\nČetnost známek (1 až 5):");
        for (int grade = 1; grade <= 5; grade++) {
            System.out.println("Známka " + grade + ": " + counts.getOrDefault(grade, 0) + "x");
        }
    }
}