public class SecondElement {
    public static void main(String[] args) {
        int maxIndex = 0;
        int maxElement=0;
        int[] a = {6,5,9,0,4};
        for (int i = 0; i < a.length-1; i++) {
            if (a[i]>=a[maxIndex])
            {
                maxIndex=i;

            }
            maxElement=a[maxIndex];


        }

        a[maxIndex]=0;

        int secondMax=a[0];
        for (int i = 0; i < a.length-1; i++)
        {
            if(a[i]>=secondMax)
            {
                secondMax=a[i];

            }

        }
        System.out.println("Max Element:"+maxElement);

        System.out.println("Second Element:"+secondMax);
    }
}
