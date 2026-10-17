package com.spire.presentation.packages;

public abstract class sprcye {
   public int spr_u2031_;

   @Override
   public abstract boolean equals(Object object);

   public abstract boolean spr_u21AE_/* $VF was: spr↮ */();

   public abstract byte[] spr_u2018_/* $VF was: spr‘ */();

   @Override
   public abstract int hashCode();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ (3 ^ 5) << 1;
      int l1 = 2 << 3 ^ 2;
      int i2 = (2 ^ 5) << 4 ^ 5;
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

   @Override
   public abstract String toString();

   public abstract sprcye spr_u3180__u222D_/* $VF was: sprㆀ∭ */(sprwff sprwff);

   public abstract sprcye spr_u2030__u222E_/* $VF was: spr‰∮ */(sprcye sprcye);

   public final int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2031_;
   }
}
