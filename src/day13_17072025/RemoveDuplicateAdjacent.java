package day13_17072025;

public class RemoveDuplicateAdjacent {

    public static String removeDups(String str) 
    {
        int i = 0;
        while (i < str.length() - 1) 
        {
            if (str.charAt(i) == str.charAt(i + 1)) 
            {
                // Remove the duplicate pair
                String newStr = str.substring(0, i) + str.substring(i + 2);
                return removeDups(newStr);
            }
            i++;
        }
        return str; // Return when no adjacent duplicates are found
    }

    public static void main(String[] args) {
        String a = "Hello";
        String result = removeDups(a);
        System.out.println("Output: " + result);
    }
}