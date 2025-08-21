package tt;

public class Teste {

	public static void main(String[] args) {
		
		System.out.println(format("5F3Z-2e-9-w", 4));
		System.out.println(format("2-5g-3-J", 2));

	}
	
	private static String format(String s, int k) {
		
		StringBuilder sb = new StringBuilder();
		int counter = 0;
		int p = 0;
		
		for (char c : s.toCharArray()) {
			if (c == '-') {
				continue;
			}
			counter++;
		}
		
		// 0
		int r = counter % k;
		
		for (char c : s.toCharArray()) {
			if (c == '-') {
				continue;
			}
			if (p == k) {
				p = 0;
				sb.append("-");
			} else if (p == 1 && r != 0) {
				r = 0;
				p = 0;
				sb.append("-");
			}
			sb.append(c);
			p++;
		}
		
		return sb.toString();
	}

}


//License Key Formatting
//Given a string S that consists of only alphanumeric characters and dashes. 
//The string is separated into N + 1 groups by N dashes. 
//Also given an integer K. We want to reformat the string S, such that each group contains exactly K characters, 
//except for the first group, which could be shorter than K but still must contain at least one character. 
//Furthermore, a dash must be inserted between two groups, and you should convert all lowercase letters to uppercase.

//Input: S = “5F3Z-2e-9-w”, K = 4
//Output: “5F3Z-2E9W”
//Explanation: The string S has been split into two parts, each part has 4 characters.
//Note that two extra dashes are not needed and can be removed.
//Input: S = “2-5g-3-J”, K = 2
//Output: “2-5G-3J”
//Explanation: The string s has been split into three parts,
//each part has 2 characters except the first part
//as it could be shorter as mentioned above