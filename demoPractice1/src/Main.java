import java.util.*;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String[] reviews = new String[10];
        System.out.println("Enter customer reviews below: ");
        for(int i = 0; i < 10; i++)
        {
            System.out.println("Enter review of customer "+(i+1)+": ");
            reviews[i] = sc.nextLine();
        }
        System.out.println("The reviews are as follows: ");
        for(String review : reviews)
            System.out.println(review);
        Main main = new Main();
        System.out.println(main.countReview(reviews));
        System.out.println("Check the word : ");
        String word = sc.next();
        main.keywordChecker(reviews,word);
        main.sortReviews(reviews);
        main.reviewReversal(reviews);
        main.wordCounter(reviews);
        System.out.println(main.longestReviewTracker(reviews));
        main.reversedList(reviews);
        System.out.println("Enter the string number you want to check as palindrome");
        int k = sc.nextInt() - 1;
        System.out.println(main.palindromeChecker(reviews,k));
        System.out.println(main.frequencyChecker(reviews,word));
        


    }
    public int countReview(String[] reviews)
    {
        return reviews.length;
    }
    public String[] keywordChecker(String[] reviews,String word)
    {
        String[] resultArray = new String[10];
        int j = 0;
        for(String review : reviews)
            if(review.contains(word)) {
                resultArray[j] = review;
                j++;
            }
        return resultArray;
    }
    public String[] sortReviews(String[] reviews)
    {
        String[] sorted  = new String[10];
        for(int i = 0; i < 10; i++)
            sorted[i] = reviews[i];
        Arrays.sort(sorted);
        return sorted;
    }
    public String[] reversedList(String[] reviews)
    {
        String[] reversed  = new String[10];
        for(int i = 0; i < 10; i++)
            reversed[i] = reviews[i];
        int left = 0, right = 9;
        while(left < right)
        {
            String temp = reversed[left];
            reversed[left] = reversed[right];
            reversed[right] = temp;
            left++;
            right--;
        }
        return reversed;
    }
    public int[] wordCounter(String[] reviews)
    {
        int[] words = new int[10];
        for(int i = 0; i < 10; i++)
            words[i] = reviews[i].length();
        return words;

    }
    public String longestReviewTracker(String[] reviews)
    {
        int length = 0;
        StringBuilder longestReview = new StringBuilder();
        for(String review : reviews)
        {
            if(review.length() > length)
            {
                longestReview = new StringBuilder();
                longestReview.append(review);
                length = review.length();


            }
        }
        return length == 0 ? "" : longestReview.toString();
    }
    public String[] reviewReversal(String[] reviews)
    {
        String[] reversed = new String[10];
        int k = 0;
        for(String review : reviews )
        {
            StringBuilder temp = new StringBuilder(review).reverse();
            reversed[k] = temp.toString();
            k++;

        }
        return reversed;

    }
    public Boolean palindromeChecker(String[] reviews, int t)
    {
        String input = reviews[t].toLowerCase().trim();
        int n = input.length();
        for(int i = 0; i < n/2; i++)
        {
            if(input.charAt(i) != input.charAt(n-i-1))
                return false;



        }
        return true;
    }
    public int frequencyChecker(String[] reviews,String word)
    {
        int count = 0;
        String w = word.toLowerCase();
        for(String review : reviews)
        {
            String[] words = review.split(" ");
            for(String wordiness : words) 
            {
                String temp = new String(wordiness.toLowerCase());
                if (temp.equals(w))
                    count++;
            }
        }
        return count;
    }

}