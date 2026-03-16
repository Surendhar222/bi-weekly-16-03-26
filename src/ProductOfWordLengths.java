import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProductOfWordLengths {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(Arrays.asList("a","ab","abc","d","cd","bcd","abcd"));
        int max = 0;

        for(int i = 0 ; i < words.size() ; i++){
            for (int j = i + 1 ; j < words.size(); j++) {
                if (check(words.get(i) , words.get(j))){
                    max = Math.max(max , words.get(i).length() * words.get(j).length());
                }
            }
        }
        System.out.println(max);
    }

    private static boolean check(String s1 , String s2){
        char[] ch = new char[26];

        for(int i = 0 ; i < s1.length() ; i++){
            ch[s1.charAt(i) - 'a']++;
        }

        for(int i = 0 ; i < s2.length() ; i++){
            if(ch[s2.charAt(i) - 'a'] > 0){
                return false;
            }
        }
        return true;
    }
}
