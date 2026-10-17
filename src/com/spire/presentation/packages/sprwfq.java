package com.spire.presentation.packages;

public class sprwfq {
   public static boolean spr_u2533__u2019_/* $VF was: spr┳’ */(Object object, Object object1) {
      return object == object1 || object != null && object.equals(object1);
   }

   public static int spr_u322F__u20E0__u2531_/* $VF was: spr㈯⃠┱ */(Object... aobject) {
      int i = 1;
      Object[] aobject1 = aobject;
      int j = aobject.length;

      int k;
      for (int l = k = 0; l < j; l = k) {
         Object object = aobject1[k];
         l = 31 * i + (object != null ? object.hashCode() : 0);
         k++;
         i = l;
      }

      return i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 2;
      int i2 = 5 << 4 ^ 2 ^ 5;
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
}
