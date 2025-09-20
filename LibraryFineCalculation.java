import java.util.Scanner;
public class LibraryFineCalculation {
    public static void main (String [ ] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Enter Book ID:");
        String bookID = input.nextLine();
        System.out.println("Enter  Due Day:");
        int dueDay = input.nextInt();
        System.out.println("Enter Due Month:");
        int dueMonth = input.nextInt();
        System.out.println("Enter Return Day:");
        int returnDay = input.nextInt();
        System.out.println("Enter Return Month:") ;
        int returnMonth = input.nextInt();
        
        int dueDate = (dueMonth * 30) + dueDay;
        int returnDate = (returnMonth * 30) + returnDay;
        int daysOverdue = returnDate - dueDate;
        
        int fineRate;
        int fineAmount;
        if(daysOverdue <=7) {
            fineRate = 20;
            fineAmount = daysOverdue * fineRate;
        } else if (daysOverdue <=14){
            fineRate = 50;
            fineAmount = daysOverdue * fineRate;
        } else {
            fineRate = 100;
            fineAmount = daysOverdue * fineRate;
        }
        System.out.println("\n ---- Library fine Details ----");
        System.out.println("Book ID:" + " " + bookID);
        System.out.println("Due Date:" + " " + dueDay + " / " + dueMonth);
        System.out.println("Return Date:" + " " + returnDay + " / " + returnMonth);
        System.out.println("Days Overdue:" + " " + daysOverdue);
        System.out.println("Fine Rate:Ksh" + " " + fineRate);
        System.out.println("Fine Amount:" + " " + fineAmount);
        input.close();
    }
}
