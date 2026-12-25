package String.Level3;

public class mergeTwoStringAlternately {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder mergedString = new StringBuilder();
        
        int i = 0; 
        int j = 0;

        while(i < word1.length() || j < word2.length()){
            if(i < word1.length()){
                mergedString.append(word1.charAt(i));
                i++;
            }
            if(j < word2.length()){
                mergedString.append(word2.charAt(j));
                j++;
            }

        }
        return mergedString.toString();
    }
    public static void main(String[] args) {
        String str1 = "abcd";
        String str2 = "pqrs";
        mergeTwoStringAlternately obj = new mergeTwoStringAlternately();
        String mergedString = obj.mergeAlternately(str1, str2);
        System.out.println(mergedString);
    }
}
