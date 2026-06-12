public class shoppingapp {
    public String username;
    public String mobileno;
    private String Address;

public shoppingapp(){
    Address="3/322 North street ,Pallur,Trichy";
}

public void setDetails(String username,String mobileno,String Address){
    this.username=username;
    this.mobileno=mobileno;
    this.Address=Address;
}
public void products(){
    System.out.println("Available Products: ");
    System.out.println("Dresses"); 
    System.out.println("Accessories");
    System.out.println("Homeappliances");
    System.out.println("casuals");
}
public int order(){
    String Productname="Accessories";
    System.out.println("Ordered Item: "+ Productname);
    int rate=476;
    int gst=rate+7;
    return gst;
}
public int onlinepayment(int gst){
    int deliverycharges=40;
    int total=deliverycharges+gst;
    return total;
}
public int COD(int gst){
    int conveniencefees=30;
    int grandtotal=gst+conveniencefees;
    return grandtotal;
}
public void display(){
    products();
    int gst = order();
    System.out.println("Customer Details: ");
    System.out.println("Username: " + username);
    System.out.println("Mobile no : " + mobileno);
    System.out.println("Address : " + Address);
    System.out.println("GST amount: " + gst);
    System.out.println("Online Payment Total: " + onlinepayment(gst));
    System.out.println("COD Total : " + COD(gst));

}

}