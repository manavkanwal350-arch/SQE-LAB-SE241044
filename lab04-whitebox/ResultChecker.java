
public class ResultChecker {

    public static String getResult(int marks, int attendance) {
        String result;                  // Node 1

        if (attendance < 75) {          // Node 1 (Decision)
            result = "Not eligible";    // Node 2
        } else if (marks >= 80) {       // Node 3 (Decision)
            result = "Distinction";     // Node 4
        } else if (marks >= 50) {       // Node 5 (Decision)
            result = "Pass";            // Node 6
        } else {
            result = "Fail";            // Node 7
        }

        return result;                  // Node 8
    }

    public static void main(String[] args) {
        int marks = Integer.parseInt(args[0]);
        int attendance = Integer.parseInt(args[1]);

        System.out.println(getResult(marks, attendance));
    }
}
