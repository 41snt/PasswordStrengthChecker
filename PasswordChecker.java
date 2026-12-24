import java.util.Scanner;

class PasswordChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] uppercase = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        char[] lowercase = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        char[] numbers = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        char[] symbols = {'!', '@', '#', '$', '%', '&', '*', '?', '-'};

        boolean passwordLength = false;
        boolean hasUppercase = false;
        boolean hasLowercase = false; 
        boolean hasNumber = false; 
        boolean hasSymbol = false;

        System.out.println("[Password Checker]\n");
        System.out.print("Input Password: ");
        String password = sc.nextLine();
        
        // Password needs to be atleast 14 characters long
        if (password.length() >= 14) {
            passwordLength = true;
        }

        // Checks if it has the required characters to call the password strong
        // I used 26 at the j loop because it is the array size of the array that has the biggest array size.
        for (int i = 0; i < password.length(); i++) {
            for (int j = 0; j < 26; j++) {

                // Checks before reading so that it doesnt display error since some of the character types doesn't even reach the array size of 26.
                if (j < uppercase.length && password.charAt(i) == uppercase[j]) {
                    hasUppercase = true;
                }

                if (j < lowercase.length && password.charAt(i) == lowercase[j]) {
                    hasLowercase = true;
                }

                if (j < numbers.length && password.charAt(i) == numbers[j]) {
                    hasNumber = true;
                }

                if (j < symbols.length && password.charAt(i) == symbols[j]) {
                    hasSymbol = true;
                }
            }
        }

        // Add up the points for each requirement met.
        int score = 0;

        if (passwordLength) {
            score += 4;
        }
        
        if (hasSymbol) {
            score += 3;
        }

        if (hasUppercase) {
            score += 2;
        }

        if (hasNumber) {
            score += 2;
        }

        if (hasLowercase) {
            score += 1;
        }
        
        // Password evaluations based on the score
        if (score <= 2) {
            System.out.println("Password Strength: Very Weak");
        } else if (score <= 4) {
            System.out.println("Password Strength: Weak");
        } else if (score <= 6) {
            System.out.println("Password Strength: Good");
        } else if (score <= 8) {
            System.out.println("Password Strength: Great");
        } else if (score <= 10) {
            System.out.println("Password Strength: Strong");
        } else {
            System.out.println("Password Strength: Very Strong");
        }
    }
}
