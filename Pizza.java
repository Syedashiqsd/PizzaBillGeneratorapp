public class Pizza{
    private int price ;
    private boolean veg;

    private int extra_chesse_price = 100;
    private int extra_toppings_price = 100;
    private int backpack = 20;

    private int basePizza ;

    private boolean ischesseadded = false;
    private boolean istoppingsadded = false;
    private boolean istakewayneed = false; 


    public Pizza(boolean veg){ 
        this.veg = veg;

        if(this.veg){
            this.price = 300;

        }else{
            this.price = 400;
        }
     
        basePizza = this.price;
        


    }
     

    public void addExtraChesse(){
        ischesseadded = true;
        //System.out.println("extra chesse added");
        this.price += extra_chesse_price;

    }

    public void addExtraToppings(){
        istoppingsadded = true;
        //System.out.println("extra toppings added");
        this.price += extra_toppings_price;

    }

    public void Takeaway(){
        istakewayneed  = true;
        //System.out.println("your pizaa is out of delivery");
        this.price += backpack;

    }

    public void getbill(){
        String bill = "";

        System.out.println("pizaa :" + this.basePizza);

         if(ischesseadded){
            bill += "Extra chesse added" + extra_chesse_price+"\n";

         }
         if(istoppingsadded){
            bill += "Extra topping added" + extra_toppings_price+"\n";

         }

         if(istakewayneed){
            bill += "Extra Takeaway added" + backpack+"\n";

         }

         bill += "Bill "+ this.price + "\n";
         System.out.println(bill);

         

    }

}