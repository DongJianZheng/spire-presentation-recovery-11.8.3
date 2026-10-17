package com.spire.presentation.packages;

public class spryvd extends Exception {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public spryvd(String s) {
      super(s);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 4 ^ 3 << 2 ^ 1;
      int j1 = 5 << 3 ^ 3;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      k1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 1;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   public spryvd(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
