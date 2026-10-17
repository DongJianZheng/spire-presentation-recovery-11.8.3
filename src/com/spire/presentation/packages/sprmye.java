package com.spire.presentation.packages;

public class sprmye {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3;
      int k1 = 5 << 4;
      int l1 = 4 << 4 ^ 3 << 2 ^ 3;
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

   public static int spr_u252B__u2018_/* $VF was: spr┫‘ */(Object object) {
      return null == object ? 0 : object.hashCode();
   }

   public static boolean spr_u2512__u222C_/* $VF was: spr┒∬ */(Object object, Object object1) {
      return object == object1 || null != object && null != object1 && object.equals(object1);
   }
}
