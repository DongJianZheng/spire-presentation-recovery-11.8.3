package com.spire.presentation.packages;

@sprtea
public final class sprjmo {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 3 ^ 5;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
      int i2 = 1 << 3 ^ 2;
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \r\u0011\u001c:").equals(s)) {
         return 0;
      } else if (sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("@cqrD").equals(s)) {
         return 1;
      } else if (sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0000\u0001\u0013\u0006\u0015\u0004\u0017").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ghyh}q|&WktA`gvowhf@{j~&|g\u007fc<"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \r\u0011\u001c:");
         case 1:
            return sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("@cqrD");
         case 2:
            return sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0000\u0001\u0013\u0006\u0015\u0004\u0017");
         default:
            return sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("S|m|ieh2C\u007f`Utsb{c|rTo~j2psjgc<");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \r\u0011\u001c:");
         case 1:
            return sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("@cqrD");
         case 2:
            return sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0000\u0001\u0013\u0006\u0015\u0004\u0017");
         default:
            return sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("S|m|ieh2C\u007f`Utsb{c|rTo~j2psjgc<");
      }
   }
}
