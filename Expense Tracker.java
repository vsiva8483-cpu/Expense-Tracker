import java.util.Scanner;
public class ExpenseTracker {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Number of Days = ");
        int n= sc.nextInt();
        int arr[]=new int[n];
       for(int i=0; i<n; i++){
           System.out.println("Enter Expense for day =" +(i+1));
           arr[i]=sc.nextInt();
       }
       int total=0;
       int max=arr[0];
       int min=arr[0];
       int highdays=0;
       for(int i=0; i<n; i++){
           total+=arr[i];
           if(arr[i]>max){
               max=arr[i];
           } if (arr[i]<min) {
               min = arr[i];
           }
           if(arr[i]>1000){
               highdays++;
           }
       }
       double avg =(double)total/n;
        System.out.println("\n======================================");
        System.out.println("        💰 EXPENSE TRACKER REPORT     ");
        System.out.println("======================================");

        System.out.println("📊 Total Expense        : ₹" + total);
        System.out.println("📈 Average Expense      : ₹" + avg);
        System.out.println("🔝 Highest Expense      : ₹" + max);
        System.out.println("🔻 Lowest Expense       : ₹" + min);
        System.out.println("⚠️ High Spending Days   : " + highdays);

        System.out.println("--------------------------------------");

        if(total > 5000) {
            System.out.println("🚨 Status : Overspending ⚠️");
        } else {
            System.out.println("✅ Status 12: Within Budget");
        }

        System.out.println("======================================");
        System.out.println("   📌 Analysis Complete Successfully   ");
        System.out.println("======================================\n");
    }
}
