package com.spire.presentation.packages;

@sprisa
public class sprzgia extends ArithmeticException {
   private static final String spr_u2031_ = "Overflow or underflow in the arithmetic operation.";

   public sprzgia(String s, Throwable throwable) {
      super(s);
      super.initCause(throwable);
   }

   public sprzgia() {
      super("Overflow or underflow in the arithmetic operation.");
   }

   public sprzgia(String s) {
      super(s);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 << 2 ^ 1;
      int k1 = 4 << 4 ^ 3 << 2 ^ 3;
      int l1 = 4 << 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public Throwable spr_u2156__u252E_/* $VF was: spr⅖┮ */() {
      return this.getCause();
   }
}
