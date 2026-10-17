package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprtkh {
   public static sprco spr_u215E__u232E_/* $VF was: spr⅞⌮ */(byte[] abyte, sprvlh sprvlh) throws IOException {
      return spr_u2578__u2339_/* $VF was: spr╸⌹ */(new ByteArrayInputStream(abyte), sprvlh);
   }

   public static sprco spr_u2578__u2339_/* $VF was: spr╸⌹ */(InputStream inputstream, sprvlh sprvlh) throws IOException {
      return new sprnfh(inputstream).spr_u2120__u232E_/* $VF was: spr℠⌮ */(sprvlh);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = (2 ^ 5) << 3 ^ 3;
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
}
