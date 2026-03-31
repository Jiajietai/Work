package Thestacksolution;

import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Scanner;

public class stacksolution {
    Deque<Character> parenthesesStack = new ArrayDeque<>();
    boolean ifBalanced = true;
    boolean ifPair = true;
    char ch;

    public void analyse(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter the parentheses string: ");
        String parenthesesString = scanner.nextLine();
        scanner.close();

        for (char ch : parenthesesString.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                parenthesesStack.push(ch);
            }else if (ch == ')' || ch == ']' || ch == '}') {
                if (parenthesesStack.isEmpty()) {
                    ifBalanced = false;
                    break;
                }
                char top = parenthesesStack.pop();
                if ((top == '(' && ch == ')') || (top == '[' && ch == ']') || (top == '{' && ch == '}')) {
                    ifPair = true;
                }else {
                    ifBalanced = false;
                    ifPair = false;
                    break; 
                }
            }
        }

        if(!parenthesesStack.isEmpty()){
            ifBalanced = false;
            ifPair = false;
        }
        if(ifBalanced && ifPair){
            System.out.println("The parentheses are balanced and paired.");
        } else {
            System.out.println("The parentheses are not balanced and paired.");
        }
    }
}
