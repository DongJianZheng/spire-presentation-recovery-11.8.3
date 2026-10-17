package com.spire.presentation.packages;

import java.io.IOException;

public final class sprtbq extends IOException {
   private static final long spr_u2031_ = 1L;

   public sprtbq(String s, Throwable throwable) {
      super(s);
      this.initCause(throwable);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 2 ^ 5;
      int l1 = 4 << 3 ^ 4;
      int i2 = 4 << 4 ^ 2 ^ 5;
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

   public sprtbq(String s) {
      super(s);
   }

   public sprtbq(Throwable throwable) {
      this.initCause(throwable);
   }
}
