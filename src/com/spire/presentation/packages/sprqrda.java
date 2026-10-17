package com.spire.presentation.packages;

import java.util.HashMap;

public final class sprqrda {
   public String[] spr_u224B_;
   public String spr_uFE34_;
   public String[] spr_u2042_;
   public String[] spr_u2030_;
   public String[] spr_uFE3C_;
   public String[] spr_u2023_;
   public String spr_u2013_;
   public int spr_uFEFF__u2014_;
   public String spr_u00AC_;
   public String spr_uFE3B_;
   public String[] spr_u203B_;
   public String spr_u00A7_;
   public String spr_u2046_;
   public String spr_u2122_;
   public String spr_u2021_;
   public String spr_u2022_;
   public String spr_u00AE_;
   public String spr_u00A9_;
   public String spr_u2019_;
   public String spr_u00B6_;
   public HashMap<Character, String[]> spr_u201C_;
   public int spr_u2018_;
   public String[] spr_u2020_;
   public String spr_u2026_;
   public String[] spr_u203C_;
   public String[] spr_u201D_;
   public String[] spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2 ^ 5;
      int k1 = 5 << 4 ^ (2 ^ 5) << 1;
      int l1 = 2 << 3 ^ 3;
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
