
public class CardPayment implements PaymentMethod {
   private String cardNumber;
   public CardPayment(String cardNumber){
      if (cardNumber == null || cardNumber.isEmpty()) {
        throw new IllegalArgumentException("cardNumber is invalid");
   }
   this.cardNumber=cardNumber;
}
   @Override
   public void pay(double amount){
   System.out.println("Paid "+amount+" by card ending "+ cardNumber.substring(cardNumber.length()-4));
}
}
