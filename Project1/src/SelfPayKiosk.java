public class SelfPayKiosk{
	
   private final double SALES_TAX = 0.07;
   private int custServ;
   private double sales;
   private double amtDue;
   private boolean checkedOut;
   
   // Constructor
   public SelfPayKiosk(){
      custServ = 0;
      sales = 0;
      amtDue = 0;
      checkedOut = false;
   } 

   // Return total daily sales    
   public double getTotalSales() {
      /* Update the return statment */        
      return sales;
   }

   // Return current amount due     
   public double getAmountDue() {
      /* Update the return statment */        
      return amtDue;
   }

   // Return number of customers served     
   public int getNumCustomers() {
      /* Update the return statment */        
      return custServ;
   } 
    
   // Scan one item  
   public void scanItem(double price) {  
	   
	  if (price >= 0)
	  {
		 amtDue += price;
	  }
     
   }

   // Apply sales tax to current purchases
   public void checkOut() {
      amtDue += amtDue * SALES_TAX; 
      checkedOut = true;
   }

   // Cancel current purchases    
   public void cancelTransaction(){
	  if (checkedOut == false)
	  {
		  amtDue = 0;
	  }
       
   }

   // Reset register for the day    
   public void resetKiosk() {      
      sales = 0;
      custServ = 0;
      amtDue = 0;
      checkedOut = false;
   }  

   // Apply payment to amount due 
   public void makePayment(double payment) {
	   
	  if (payment >= 0 && checkedOut == true)
	  {
		  if (payment >= amtDue)
	      {
	    	  sales += amtDue;
	    	  custServ += 1;
	    	  amtDue = 0;
	    	  checkedOut = false;
	      }
	      else
	      {
	    	  sales += payment;
	    	  amtDue -= payment;
	    	  
	      }  
	  }
     
   }
   
   // Simulate multiple transactions
   public void simulateSales(int numSales, double initialPrice, double incrPrice) {
      for (int i = 0; i < numSales; i++)
      {
    	  scanItem(initialPrice);
    	  checkOut();
    	  makePayment(amtDue + 1);
    	  initialPrice += incrPrice;
      }
   }
}