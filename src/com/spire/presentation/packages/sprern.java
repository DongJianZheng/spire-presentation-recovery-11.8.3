package com.spire.presentation.packages;

@sprtea
public class sprern {
   public static final String spr_u2020_ = "application/vnd.openxmlformats-package.digital-signature-xmlsignature+xml";
   public static final String spr_u2026_ = "application/vnd.openxmlformats-package.digital-signature-certificate";
   public static final String spr_u203C_ = "application/vnd.openxmlformats-package.core-properties+xml";
   public static final String spr_u201D_ = "application/vnd.openxmlformats-package.relationships+xml";
   public static final String spr_u2031_ = "application/vnd.openxmlformats-package.digital-signature-origin";

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 2 << 1;
      int l1 = 4 << 3;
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
