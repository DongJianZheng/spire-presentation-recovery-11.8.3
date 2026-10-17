package com.spire.presentation.packages;

@sprtea
public abstract class sprvoo {
   @sprtea
   public abstract String spr_u25CD__u2515_/* $VF was: spr◍┕ */();

   @sprtea
   public abstract String spr_u21C6__u2519_/* $VF was: spr⇆┙ */();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 4;
      int k1 = 5 << 4 ^ 5 << 1;
      int l1 = 5 << 4 ^ 2 ^ 5;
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

   @sprtea
   public abstract String spr_u2031__u2516_/* $VF was: spr‱┖ */();

   @sprtea
   public abstract byte[] spr_u21A1__u2519_/* $VF was: spr↡┙ */(sprvqo sprvqo);
}
