package String.Level3;

public class isValidPallindrom {
    public boolean isPalindrome(String s) {
        String lowerCaseString = s.toLowerCase();
        String updatedString = lowerCaseString.replaceAll("[^a-zA-Z0-9]", "");
        System.out.println("Updated string before reverse : " + updatedString);
        String reverseString = new StringBuilder(updatedString).reverse().toString();
        System.out.println("Reversed string : " + reverseString);
        if(updatedString.equals(reverseString)){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        String str = "A man, a plan, a canal: Panama";
        isValidPallindrom obj = new isValidPallindrom();
        boolean result = obj.isPalindrome(str);
        System.out.println("The given string is pallindrom : " + result);
    }
}
