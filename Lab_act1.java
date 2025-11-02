package automata;

import java.util.Scanner;

public class Lab_act1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input: ");
        String str = input.nextLine();

        boolean accepted = false;

        String state = "q0";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch != '0' && ch != '1') {
                System.out.println("Invalid input! Only 0 and 1 are allowed.");
                input.close();
                return;
            }

            // Transition rules
            if (state.equals("q0")) {
                if (ch == '0')
                    state = "q1";
                else
                    state = "q0";
            } else if (state.equals("q1")) {
                if (ch == '0')
                    state = "q1";
                else
                    state = "q2";
            } else if (state.equals("q2")) {
                if (ch == '0')
                    state = "q1";
                else
                    state = "q0";
            }
        }

        if (state.equals("q2")) {
            accepted = true;
        }

        if (accepted)
            System.out.println("Output: Accepted");
        else
            System.out.println("Output: Rejected");

        input.close();
    }
}
