public class Mergesort
{
    static void sort(int a[], int low, int high)
    {
        if(low >= high)
            return;
        int mid = (low + high) / 2;
        sort(a, low, mid);
        sort(a, mid + 1, high);
        merge(a, low, mid, high);
    }

    static void merge(int a[], int low, int mid, int high)
    {
        int temp[] = new int[high - low + 1];
        int i = low, j = mid + 1, k = 0;

        while(i <= mid && j <= high)
        {
            if(a[i] <= a[j])
                temp[k++] = a[i++];
            else
                temp[k++] = a[j++];
        }
        while(i <= mid)
            temp[k++] = a[i++];
        while(j <= high)
            temp[k++] = a[j++];

        for(i = low, k = 0; i <= high; i++, k++)
            a[i] = temp[k];
    }

    public static void main(String args[])
    {
        int a[] = {10, 40, 20, 25, 30};
        sort(a, 0, a.length - 1);
        for(int x : a)
            System.out.println(x + " ");
    }
}
