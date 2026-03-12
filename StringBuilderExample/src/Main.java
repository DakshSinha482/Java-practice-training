public class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Albaross");
        System.out.println("Initial: " + sb);

        sb.append(" is a bird, which is considered a good omen!");
        System.out.println("After append: " + sb);

        sb.insert(13, " white");
        System.out.println("After insert: " + sb);

        sb.replace(7, 8, "to ");
        System.out.println("After replace: " + sb);

        sb.delete(8, 10);
        System.out.println("After delete: " + sb);

        sb.reverse();
        System.out.println("After reverse: " + sb);

        System.out.println("Capacity: " + sb.capacity());
        System.out.println("Length: " + sb.length());

        char c = sb.charAt(5);
        System.out.println("Character at index 5: " + c);

        sb.setCharAt(5, 'X');
        System.out.println("After setCharAt: " + sb);

        String sub = sb.substring(5, 11);
        System.out.println("Substring (5–10): " + sub);

        sb.reverse(); // Revert for search
        System.out.println("Index of 'Geeks': " + sb.indexOf("Geeks"));

        sb.deleteCharAt(5);
        System.out.println("After deleteCharAt: " + sb);

        String result = sb.toString();
        System.out.println("Final String: " + result);
    }
}