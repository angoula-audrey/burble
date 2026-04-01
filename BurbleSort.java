import java.util.Scanner;

public class BurbleSort{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int l=ask( sc);
        int[] monTab=new int[l];
        fill(sc,monTab);
        System.out.println("the unsorted table is:");
        show(monTab);
        sort(monTab);
        System.out.println("the sorted table is:");
        show(monTab);
    }
    public static int ask(Scanner sc){
        System.out.println("enter the length of the table");
        return sc.nextInt();
        
    }

    public static void fill(Scanner sc,int[] tab){
        for( int i=0;i<tab.length;i++){
            System.out.println("Enter the "+(i+1)+" element of the table");
            tab[i]=sc.nextInt();
        }

    }
    public static void show(int[] tab){
         for( int i=0;i<tab.length;i++){
        System.out.println(tab[i]);
        }
        System.out.println();
    }

    public static void sort (int[] tab){
        for(int i=0;i<tab.length-1;i++){
            for(int j=i+1;j<tab.length;j++){
                if(tab[i]>tab[j]){
                    int x=tab[i];
                    tab[i]=tab[j];
                    tab[j]=x;

                }
            }
        }
    }
}