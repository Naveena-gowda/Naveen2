package Programms_on_Array;

public class Selection_Sort {

    static void selectionSort(int []a){

        for (int i=0;i<a.length-1;i++){
            int min=i;
            int temp;
            for(int j=i+1;j<a.length;j++){
                if (a[min]>a[j]){
                    min=j;
                }
            }
            temp=a[i];
            a[i]=a[min];
            a[min]=temp;
        }
    }
    public static void main(String[] args) {
        int[] a={2,8, 4, 9,1 };
        selectionSort(a);
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }

    }
}
