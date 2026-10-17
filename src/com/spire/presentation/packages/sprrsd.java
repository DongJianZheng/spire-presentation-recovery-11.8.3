package com.spire.presentation.packages;

public class sprrsd extends RuntimeException {
   public Exception spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprrsd(String s, Exception exception) {
      super(s);
      this.spr_u2031_ = exception;
   }

   public Exception spr_u251F__u201D_/* $VF was: spr┟” */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ (3 ^ 5) << 1;
      int l1 = 5 << 4 ^ 3 << 1;
      int i2 = (3 ^ 5) << 4 ^ 5 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprrsd(String s) {
      super(s);
   }
}
