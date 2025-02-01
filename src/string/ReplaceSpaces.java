package string;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/replace-spaces_1172172?utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_5
 * Video 22
 */
public class ReplaceSpaces {
	public static StringBuilder replaceSpaces(StringBuilder str) {

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch == ' ') {
				str.append("@40");
				str.replace(i, i, "");
			} else {
				str.replace(i, i, Character.toString(ch));
			}
		}
		return str;
	}
}
