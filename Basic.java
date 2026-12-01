import java.util.*;


public class Basic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1.Calculating the bil amount after applying Discount
        String[] products = { "Laptop", "Mobile", "Digital pen" };
        for (String n : products) {
            System.out.print(n + ",");
        }
        System.out.println();
        System.out.println("Enter the product id:");
        int product = sc.nextInt();
        System.out.println("Enter the quantity :");
        int quantity = sc.nextInt();

        switch (product) {
            case 0:
                System.out.println("Total billing of the product : " +((10000 * (10.0 % 100))*quantity) );
                System.out.println("Discount : "+((10000 * (10.0 / 100))*quantity));
                break;
            case 1:
                System.out.println("Total Billing of the prodct : " + (18000 * (40.0 % 100)));
                System.out.println("Discount : "+(18000 * (40.0 / 100)));
                break;
            case 2:
                System.out.println("Total Billing of the prodct : " + (6000 * (40 % 100)));
                System.out.println("Discount : "+(6000 * (40.0 / 100)));
                break;
            case 3:
                System.out.println("Total Billing of the prodct : " + (5000 * (40 % 100)));
                System.out.println("Discount : "+(5000 * (40.0 / 100)));
                break;
            default:
                System.out.println("No product availabe in this id....!");
        }

        //2.
        System.out.print("Enter No.of Days : ");
        int days = sc.nextInt();
        System.out.println("No.of years : "+(days/365));
        int remaingweeks = days%365;
        System.out.println("No.of Weeks : " +(remaingweeks/7));
        int remaingdays = remaingweeks%7;
        System.out.println("Remaining Days : "+(remaingdays));

        //3.
        System.out.print("Enter the length of the square : ");
        double square = sc.nextDouble();
        System.out.println("Perimeter of the square : "+(4*square));

        //4.
        System.out.println("Enter the side length of the Cube :");
        int cube = sc.nextInt();
        System.out.println("Volume of the cube :"+(cube*cube*cube));

        //5. 
        System.out.println("Enter the your CTC :");
        double CTC = sc.nextDouble();
        double month  = (CTC/12);
        System.out.println("Your monthly Salary : "+month);
        double gs = ((10.0/100)*month);
        System.out.println("Your Gross Salary : "+gs);
        double HRA = ((20.0/100)*month);
        System.out.println("Your HRA : "+HRA);
        double DA = ((70.0/100)*month);
        System.out.println("Your DA : "+DA);
       
        //6.Percentage of subjects
        int [] marks = new int[5];
        double Total = 0;
        for(int i =0 ; i< marks.length;i++){
            System.out.println("Subject "+(i+1)+" : " );
            marks[i] = sc.nextInt();
            Total += marks[i];
        }
        double Average = Total/marks.length;
        System.out.println("Average of the marks : "+Average);

        //7.
        System.out.println("Enter time in minutes : ");
        int min = sc.nextInt();
        int hours = min/60;
        int minutes = min%60;
        System.out.println("No.of Hours :"+hours);
        System.out.println("Remaining minutes : "+minutes);

        //8.
        String[] products2 = { "Laptop", "Mobile", "Digital pen" };
        for (String n : products2) {
            System.out.print(n + ",");
        }
        System.out.println();
        System.out.println("Enter the product id:");
        int prod = sc.nextInt();
        System.out.println("Enter the quantity :");
        int quan = sc.nextInt();

        switch (product) {
            case 0:
                System.out.println("Total billing of the product : " +((10000 * (10.0 % 100))*quan) );
                System.out.println("Discount : "+((10000 * (10.0 / 100))*quan));
                break;
            case 1:
                System.out.println("Total Billing of the prodct : " + (18000 * (40.0 % 100))*quan);
                System.out.println("Discount : "+(18000 * (40.0 / 100))*quan);
                break;
            case 2:
                System.out.println("Total Billing of the prodct : " + (6000 * (40 % 100))*quan);
                System.out.println("Discount : "+(6000 * (40.0 / 100))*quan);
                break;
            case 3:
                System.out.println("Total Billing of the prodct : " + (5000 * (40 % 100))*quan);
                System.out.println("Discount : "+(5000 * (40.0 / 100))*quan);
                break;
            default:
                System.out.println("No product availabe in this id....!");
        }

        //9.
        System.out.println("Enter Number :");
        int num1 = sc.nextInt();
        System.out.println("Enter Number :");
        int num2 = sc.nextInt();
        int remainder = num1%num2;
        System.out.println("Remanider By dividing one by another :"+remainder);
        
        
        //10.
        String[] products1 = { "Laptop", "Mobile", "Digital pen" };
        for (String n : products1) {
            System.out.print(n + ",");
        }
        System.out.println();
        System.out.println("Enter the product id:");
        int product1 = sc.nextInt();
        System.out.println("Enter the quantity :");
        int quantity1 = sc.nextInt();
        double gst,total;
        switch (product) {
            case 0:
                gst = (((10.0/100)*10000)*quantity1);
                total = 10000+gst;
                System.out.println("ToTal Including GST :"+total);
                break;
            case 1:
                gst = (((16.0/100)*7000)*quantity1);
                total = 10000+gst;
                System.out.println("ToTal Including GST :"+total);
                break;
            case 2:
                gst = (((20.0/100)*900)*quantity1);
                total = 10000+gst;
                System.out.println("ToTal Including GST :"+total);
                break;
            case 3:
                gst = (((18.0/100)*1000)*quantity1);
                total = 10000+gst;
                System.out.println("ToTal Including GST :"+total);
                break;
            default:
                System.out.println("No product availabe in this id....!");
        }
        
    }    
}