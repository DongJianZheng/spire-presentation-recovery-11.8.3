package com.spire.presentation.packages;

public final class spruyda {
   public String spr_uFE34_;
   public int spr_u2042_;
   public int spr_u2030_;
   public int spr_uFE3C_;
   public String spr_u2023_;
   public String spr_u2013_;
   public String spr_uFEFF__u2014_;
   public String spr_u00AC_;
   public int[] spr_uFE3B_;
   public int[] spr_u203B_;
   public String spr_u00A7_;
   public String[] spr_u2046_;
   public int spr_u2122_;
   public String spr_u2021_;
   public String spr_u2022_;
   public String spr_u00AE_;
   public int spr_u00A9_;
   public String spr_u2019_;
   public int[] spr_u00B6_;
   public int spr_u201C_;
   public String spr_u2018_;
   public String spr_u2020_;
   public String spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public String spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
      int i2 = 5 << 3 ^ 2 ^ 5;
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
