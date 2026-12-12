package _01_TestMatchingBrackets;

import java.util.ArrayList;
import java.util.Stack;

public class TestMatchingBrackets {
	/*
	 * Use a Stack to complete the method for checking if every opening bracket has
	 * a matching closing bracket
	 */
	public static boolean doBracketsMatch(String b) {
		Stack<String> brackets = new Stack<String>();
		for (int i = 0; i < b.length(); i++) {
			char charr = b.charAt(i);
			if (charr == '{') {
				brackets.push("{");
			} else if (charr == '}') {
				if (brackets.isEmpty()) {
					brackets.push("}");
				} else {
					brackets.pop();
				}
			}

			if (brackets.isEmpty()) {
				return true;
			}
		}
		return false;
	}
}