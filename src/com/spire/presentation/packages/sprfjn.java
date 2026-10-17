package com.spire.presentation.packages;

@sprtea
public class sprfjn {
   public static final String spr_u2019_ = "http://schemas.microsoft.com/xps/2005/06/signature-definitions";
   public static final String spr_u00B6_ = "http://schemas.microsoft.com/xps/2005/06/fixedrepresentation";
   public static final String spr_u201C_ = "http://schemas.microsoft.com/xps/2005/06/restricted-font";
   public static final String spr_u2018_ = "http://schemas.microsoft.com/xps/2005/06/printticket";
   public static final String spr_u2020_ = "http://schemas.microsoft.com/xps/2005/06/documentstructure";
   public static final String spr_u2026_ = "http://schemas.openxmlformats.org/package/2006/relationships/metadata/core-properties";
   public static final String spr_u203C_ = "http://schemas.microsoft.com/xps/2005/06/discard-control";
   public static final String spr_u201D_ = "http://schemas.microsoft.com/xps/2005/06/required-resource";
   public static final String spr_u2031_ = "http://schemas.microsoft.com/xps/2005/06/storyfragments";

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3 << 1;
      int l1 = (2 ^ 5) << 3 ^ 1;
      int i2 = (2 ^ 5) << 4 ^ 1;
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
