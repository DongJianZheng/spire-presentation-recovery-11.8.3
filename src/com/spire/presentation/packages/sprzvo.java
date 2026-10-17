package com.spire.presentation.packages;

@sprtea
public class sprzvo {
   public static sprxuo[] spr_uFE3C__u251D_/* $VF was: spr︼┝ */(sprujo sprujo, int i) {
      sprxuo[] asprxuo1 = new sprxuo[i];
      boolean flag = true;
      sprxuo[] asprxuo = asprxuo1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         sprxuo sprxuo = spr_u252B__u251D_/* $VF was: spr┫┝ */(sprujo);
         j++;
         asprxuo[l] = sprxuo;
      }

      return asprxuo;
   }

   public static sprxuo spr_u252B__u251D_/* $VF was: spr┫┝ */(sprujo sprujo) {
      return new sprxuo(sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */(), sprujo.spr_u201C__u2514_/* $VF was: spr“└ */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 3 << 1;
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
}
