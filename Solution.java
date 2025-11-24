public class Solution {
    public boolean isMatch(String s, String p) {
        try {
            String prev = "";
            int currentP = 0;
            String total = "";
            int numAsterisk = 0;
            boolean skip = false;
            for (int i = 0; i < p.length(); i++) {
                if (Character.toString(p.charAt(i)).equals("*")) {
                    numAsterisk++;
                }
            }
            int lastAsteriskPos = -1;
            String lastAsteriskChar = "";
            int totalExtra = s.length() - p.length() + numAsterisk * 2;
            for (int i = 0; i < s.length(); i++) {
                String cur = Character.toString(s.charAt(i));
                String curP = Character.toString(p.charAt(currentP));
                if (Character.isAlphabetic(p.charAt(currentP))) {
                    try {
                        if (!Character.toString(p.charAt(currentP + 1)).equals("*")) {
                            total = total + curP;
                        }
                        else {
                            skip = true;
                        }
                    }
                    catch (Exception e) {
                        total = total + curP;
                    }
                    prev = curP;
                    currentP++;
                }
                else if (curP.equals(".")) {
                    try {
                        if (!Character.toString(p.charAt(currentP + 1)).equals("*")) {
                            total = total + curP;
                        }
                        else {
                            skip = true;
                        }
                    }
                    catch (Exception e) {
                        total = total + curP;
                    }
                    prev = ".";
                    currentP++;
                }
                else {
                    lastAsteriskPos = i - 1;
                    lastAsteriskChar = prev;
                    currentP++;
                }
                while (!equalsWithDots(total, s.substring(0, i + 1)) && !skip){
                    if(lastAsteriskPos < 0 || totalExtra <= 0){
                        return false;
                    }
                    else {
                        total = total.substring(0, (Math.min(lastAsteriskPos, total.length()))) + lastAsteriskChar + total.substring(Math.min(lastAsteriskPos, total.length()));
                        totalExtra--;
                    }
                }
                skip = false;
            }
            return true;
        } catch (Exception e) {
            //throw new RuntimeException(e);
            return false;
        }
    }
    public boolean equalsWithDots(String one, String two){
        if(one.length() == two.length()){
            for (int i = 0; i < one.length(); i++) {
                if (!((Character)one.charAt(i)).equals(two.charAt(i)) && !((Character) one.charAt(i)).equals('.')){
                    return false;
                }
            }
        }
        else {
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.isMatch("aab", "c*a*b"));
    }


}
//aa*ab*
//aaaabbb