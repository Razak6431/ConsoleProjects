import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

   try{
       System.out.println(" ----- 🚗 Welcome to Rehman daket garage 🚗----");
       System.out.println("Enter customer name: ");
       String name=sc.nextLine();

       System.out.println("Enter car Number: ");
       String carNumber=sc.nextLine();

       System.out.println("Enter car type:(HatchBack/sudan/SUV ");
       String carType=sc.nextLine();

       Customer customer=new Customer(name,carNumber,carType);

       //Available Service
       Service []services={
               new Service(1,"car Wash",300),
               new Service(2,"oil change",400),
               new Service(3,"Brake check",150),
               new Service(4,"Coolant change",500),
               new Service(5,"Full Service",10000)
       };
       boolean [] selected=new boolean[services.length];

       while(true){
           System.out.println("\n 🚗 Available Services: ");
           for(Service s:services){
               System.out.println(s.getId()+". "+s.getName()+" -₹"+s.getPrice());

           }

           System.out.println("0. Generate Bill");
           System.out.println("Select Services ID: ");
           int choice=sc.nextInt();
           if(choice==0){
               break;
           }
           if(choice<1 || choice>services.length){
               throw new Exception("----Invalid service selection---");
           }


           selected[choice-1]=true;
           System.out.println("Service Added: "+services[choice-1].getName());

           int total=BillCalculator.calculate(services,selected);

           //final billing
           System.out.println("\n-----------Final Bill----------");
           System.out.println("Customer: "+customer.getName());
           System.out.println("Car number: "+customer.getCarNumber());
           System.out.println("Car type: "+customer.getCarType());
           System.out.println("\n Services availed");

           for(int i=0;i<selected.length;i++){
               if(selected[i]){
                   System.out.println("- "+services[i].getName()+": ₹"+services[i].getPrice());

               }
           }

           System.out.println("Total Amount: ₹"+total);
           System.out.println("Thank You! Visit Again...");
           System.out.println("----------------------------------");

       }

   }catch(Exception e){
       System.out.printf("Error : "+e.getMessage());
   }
    }
}
