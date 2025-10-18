package day13_17072025;

public class RemoveDuplicate {
    public static String removeDuplicate(String input)
    {
        String result = " ";

        for (int i = 0; i < input.length(); i++)
        {
            char current = input.charAt(i);

            // Check if character is already in result
            if (result.indexOf(current) == -1)
            {
                result += current;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String input = "Harsha";
        String output = removeDuplicate(input);

        System.out.println("Original: " + input);
        System.out.println("Without duplicates: " + output);
    }
}
