package String;

public class PrefixString {
    public static boolean isStringPrefix(String s,String[] words) {
        int n = words.length; // length of words array
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<n;i++){
            sb.append(words[i]);
            if(sb.toString().equals(s)) return true;
            if(sb.length()>s.length())return false;
        }
        return false;
    }
    public static void main(String[] args) {
        String s = "iloveleetcode";
        String[] words = new String[]{"i", "love", "leetcode", "apples"};
        System.out.println(isStringPrefix(s,words));
    }
}
