package com.spire.presentation.packages;

public abstract class sprtsq {
   public abstract String spr_u2500__u252E_/* $VF was: spr─┮ */();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
      int l1 = (2 ^ 5) << 4 ^ 1 << 1;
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

   @Override
   public boolean equals(Object object) {
      sprtsq a;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprtsq.class)) != null
         ? sprraia.spr_u3004__u252B_/* $VF was: spr〄┫ */(this.spr_u2500__u252E_/* $VF was: spr─┮ */(), a.spr_u2500__u252E_/* $VF was: spr─┮ */()) == 0
         : super.equals(object);
   }

   @Override
   public int hashCode() {
      return this.spr_u2500__u252E_/* $VF was: spr─┮ */().hashCode();
   }
}
