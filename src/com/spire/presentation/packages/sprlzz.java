package com.spire.presentation.packages;

@sprtea
public class sprlzz {
   @sprtea
   public static final int spr_u203B_ = 128;
   @sprtea
   public static final int spr_u00A7_ = -16777216;
   @sprtea
   public static final int spr_u2046_ = 16711935;
   @sprtea
   public static final int spr_u2122_ = 16777215;
   @sprtea
   public static final int spr_u2021_ = 65535;
   @sprtea
   public static final int spr_u2022_ = 8388736;
   @sprtea
   public static final int spr_u00AE_ = 32768;
   @sprtea
   public static final int spr_u00A9_ = 16776960;
   @sprtea
   public static final int spr_u2019_ = 16711680;
   @sprtea
   public static final int spr_u00B6_ = 0;
   @sprtea
   public static final int spr_u201C_ = 255;
   @sprtea
   public static final int spr_u2018_ = 65280;
   @sprtea
   public static final int spr_u2020_ = 12632256;
   @sprtea
   public static final int spr_u2026_ = 8388608;
   @sprtea
   public static final int spr_u203C_ = 8421376;
   @sprtea
   public static final int spr_u201D_ = 8421504;
   @sprtea
   public static final int spr_u2031_ = 32896;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 1 << 1;
      int k1 = 4 << 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 4;

      while (i1 >= 0) {
         j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }
}
