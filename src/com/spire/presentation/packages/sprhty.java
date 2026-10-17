package com.spire.presentation.packages;

import com.spire.presentation.drawing.Backdrop;

@sprtea
public class sprhty {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int k1 = 4 << 3 ^ 4;
      int l1 = 1 << 3 ^ 5;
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
   public static void spr_u222E__u258E_/* $VF was: spr∮▎ */(Backdrop backdrop, spruny spruny, sprvpy sprvpy, sprjoy sprjoy) {
      float[] a = backdrop.getAnchorPoint();
      float[] ax = backdrop.getNormalVector();
      float[] afloat2 = backdrop.getUpVector();
      if (ax[0] != 0.0F || ax[1] != 0.0F || ax[2] != 0.0F || afloat2[0] != 0.0F || afloat2[1] != 0.0F || afloat2[2] != 0.0F) {
         ;
      }
   }
}
