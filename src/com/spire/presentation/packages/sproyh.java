package com.spire.presentation.packages;

import java.math.BigInteger;

public class sproyh {
   public static final String spr_u2031_ = "bc_fixed_point";

   public static int spr_u250D__u233C_/* $VF was: spr┍⌼ */(sprgxh sprgxh) {
      BigInteger biginteger;
      return (biginteger = sprgxh.spr_u252D__u2013_/* $VF was: spr┭– */()) == null ? sprgxh.spr_u2588_/* $VF was: spr█ */() + 1 : biginteger.bitLength();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3;
      int k1 = (2 ^ 5) << 4 ^ 5 << 1;
      int l1 = 2 << 3 ^ 3 ^ 5;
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

   public static sprxnh spr_u2528__u233C_/* $VF was: spr┨⌼ */(sprzi sprzi) {
      return sprzi instanceof sprxnh ? (sprxnh)sprzi : null;
   }

   public static sprxnh spr_u250A__u233C_/* $VF was: spr┊⌼ */(spreuh spreuh) {
      sprgxh sprgxh;
      return (sprxnh)(sprgxh = spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */()).spr_u250B__u233C_/* $VF was: spr┋⌼ */(spreuh, "bc_fixed_point", new sprhwh(sprgxh, spreuh));
   }
}
