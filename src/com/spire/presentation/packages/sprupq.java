package com.spire.presentation.packages;

public class sprupq {
   public long spr_u201C_;
   public int spr_u2018_;
   public int spr_u2020_;
   public sprqjq spr_u2026_;
   public sprvea spr_u203C_;
   public sprupq spr_u201D_;
   public sprxrq spr_u2031_ = new sprxrq();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 5 << 4 ^ 3 << 2 ^ 1;
      int i1 = 1 << 3 ^ 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 5;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }
}
