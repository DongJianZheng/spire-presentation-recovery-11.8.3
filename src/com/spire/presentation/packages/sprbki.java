package com.spire.presentation.packages;

import java.security.interfaces.ECPublicKey;

public class sprbki {
   public static ECPublicKey spr_u258D__u233E_/* $VF was: spr▍⌾ */(ECPublicKey ecpublickey) {
      return new sprxzh(ecpublickey);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 4 << 4 ^ 3 << 1;
      int j1 = 5 << 4 ^ 1 << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }
}
