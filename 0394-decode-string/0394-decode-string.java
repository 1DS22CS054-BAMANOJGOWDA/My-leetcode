import java.util.*;

class Solution {

    public String decodeString(String s) {

        Deque<Integer> countStack = new ArrayDeque<>();

        Deque<StringBuilder> stringStack = new ArrayDeque<>();

        StringBuilder currentString = new StringBuilder();

        int number = 0;

        for (int i = 0; i < s.length(); i++) {

            char current = s.charAt(i);

            if (Character.isDigit(current)) {

                number = number * 10 + (current - '0');
            }

            else if (current == '[') {

                countStack.push(number);

                stringStack.push(currentString);

                number = 0;

                currentString = new StringBuilder();
            }

            else if (current == ']') {

                int repeatCount = countStack.pop();

                StringBuilder previousString = stringStack.pop();

                for (int j = 0; j < repeatCount; j++) {

                    previousString.append(currentString);
                }

                currentString = previousString;
            }

            else {

                currentString.append(current);
            }
        }

        return currentString.toString();
    }
}