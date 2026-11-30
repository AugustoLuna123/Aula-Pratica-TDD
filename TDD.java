public class TDD {
   public static void main(String[] args) {
      TDD t = new TDD();
      t.testMultiplication();
      t.testEquality();
      t.testFrancMultiplication();
      t.testCurrency();      System.out.println("Todos os testes passaram!");
   }

   public void testMultiplication() {
      Money five = Money.dollar(5);
      assertEquals(Money.dollar(10), five.times(2));
      assertEquals(Money.dollar(15), five.times(3));
   }

  public void testEquality() {
   assertTrue(Money.dollar(5).equals(Money.dollar(5))); 
   assertFalse(Money.dollar(5).equals(Money.dollar(6)));
   assertFalse(Money.franc(5).equals(Money.dollar(5)));
}

   public void testFrancMultiplication() {
      Money five = Money.franc(5);
      assertEquals(Money.franc(10), five.times(2));
      assertEquals(Money.franc(15), five.times(3));
   }

   public void testCurrency() {
      assertEquals("USD", Money.dollar(1).currency());
      assertEquals("CHF", Money.franc(1).currency());
   }
   static void assertEquals(Object esperado, Object atual) {
      if (!esperado.equals(atual)) throw new AssertionError("assertEquals falhou");
   }

   static void assertTrue(boolean condicao) {
      if (!condicao) throw new AssertionError("assertTrue falhou");
   }

   static void assertFalse(boolean condicao) {
      if (condicao) throw new AssertionError("assertFalse falhou");
   }
}

class Money  {
   protected int amount;
   protected String currency;

   Money(int amount, String currency) {
      this.amount = amount;
      this.currency = currency;
   }

   static Money dollar(int amount)  {
      return new Money(amount, "USD");
   }

   static Money franc(int amount) {
      return new Money(amount, "CHF");
   }

   public boolean equals(Object object)  {
      Money money = (Money) object;
      return amount == money.amount && currency().equals(money.currency());
   }

   Money times(int multiplier) {
      return new Money(amount * multiplier, currency);
   }

   String currency() {
      return currency;
   }
}

