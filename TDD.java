public class TDD {
   public static void main(String[] args) {
      TDD t = new TDD();
      t.testMultiplication();
      t.testEquality();
      t.testFrancMultiplication();
      System.out.println("Todos os testes passaram!");
   }

   public void testMultiplication() {
      Money five = Money.dollar(5);
      assertEquals(Money.dollar(10), five.times(2));
      assertEquals(Money.dollar(15), five.times(3));
   }

   public void testEquality() {
      assertTrue(Money.dollar(5).equals(Money.dollar(5)));
      assertFalse(Money.dollar(5).equals(Money.dollar(6)));
      assertTrue(Money.franc(5).equals(Money.franc(5)));
      assertFalse(Money.franc(5).equals(Money.franc(6)));
      assertFalse(Money.franc(5).equals(Money.dollar(5)));
   }

   public void testFrancMultiplication() {
      Money five = Money.franc(5);
      assertEquals(Money.franc(10), five.times(2));
      assertEquals(Money.franc(15), five.times(3));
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

class Dollar extends Money {
   Dollar(int amount) {
      this.amount= amount;
   }
   Money times(int multiplier)  {
      return new Dollar(amount * multiplier);
   }
}

class Franc extends Money {
   Franc(int amount) {
      this.amount= amount;
   }
   Money times(int multiplier)  {
      return new Franc(amount * multiplier);
   }
}

abstract class Money  {
   protected int amount;

   abstract Money times(int multiplier);

   static Money dollar(int amount)  {
      return new Dollar(amount);
   }

   static Money franc(int amount) {
      return new Franc(amount);
   }

   public boolean equals(Object object)  {
      Money money = (Money) object;
      return amount == money.amount
         && getClass().equals(money.getClass());
   }
}
