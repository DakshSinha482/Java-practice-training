public class Main {
    public static void main(String[] args)
    {
        Main main = new Main();
        int[] array = new int[]{1,2,3,-7,9,2,-5,-9,0};
        System.out.println("Before Sort: ");
        for(int i : array)
            System.out.println(i);
        main.sortArray(array);
        System.out.println("After Sort: ");
        for(int i : array)
            System.out.println(i);




    }
    int[] sortArray(int[] a)
    {

        int left = -1;
        for(int i : a)
        {
            if(i > 0)
                left++;
            else
                break;
        }

        int right = left+1;
        left = 0;
        while(right < a.length)
        {
            if(a[right] < 0)
            {
                int temp = a[left];
                a[left] = a[right];
                a[right] = temp;
                left++;
            }
            right++;

        }
        return a;
    }

}