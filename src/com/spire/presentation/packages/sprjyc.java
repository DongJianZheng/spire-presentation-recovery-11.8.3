package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprjyc {
   public short spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 5;
      int l1 = 1 << 3 ^ 1;
      int i2 = (2 ^ 5) << 3;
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

   public static sprjyc spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      short short1;
      if (!sprduc.spr_u2536__uFE34_/* $VF was: spr┶︴ */(short1 = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream))) {
         throw new spryad((short)47);
      } else {
         return new sprjyc(short1);
      }
   }

   public sprjyc(short i) {
      if (!sprduc.spr_u2536__uFE34_/* $VF was: spr┶︴ */((short)i)) {
         throw new IllegalArgumentException(sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a6R?X|\u001d2N{S4I{\\{K:Q2Y{u>\\)I9X:I\u0016R?X{K:Q.X"));
      }

      this.spr_u2031_ = (short)i;
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprzsc.spr_u2159__u2023_/* $VF was: spr⅙‣ */(this.spr_u2031_, outputstream);
   }

   public short spr_u253A__uFE34_/* $VF was: spr┺︴ */() {
      return this.spr_u2031_;
   }
}
