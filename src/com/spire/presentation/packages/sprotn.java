package com.spire.presentation.packages;

@sprtea
public class sprotn {
   private static byte spr_u00A9_ = 2;
   private static byte spr_u2019_ = 1;
   private static byte spr_u00B6_ = 2;
   private static byte spr_u201C_ = 0;
   private static byte spr_u2018_ = 3;
   private static byte spr_u2020_ = 3;
   private static byte spr_u2026_ = 1;
   private static byte spr_u203C_ = 0;
   private static sprlfja[] spr_u201D_;
   private static int spr_u2031_ = sprnmp.spr_u2557__u252B_/* $VF was: spr╗┫ */(2.0);

   @sprtea
   public static byte spr_u2587__u250D_/* $VF was: spr▇┍ */(sprtbp sprtbp) {
      switch (sprtbp.spr_u2547__u00A9_/* $VF was: spr╇© */()) {
         case 0:
         case 3:

            byte b3 = spr_u203C_;
            return spr_u203C_;
         case 1:
            byte b2 = spr_u00A9_;
            return spr_u00A9_;
         case 2:
            byte b1 = spr_u2019_;
            return spr_u2019_;
         default:
            byte b0 = spr_u2018_;
            return spr_u2018_;
      }
   }

   @sprtea
   public static int spr_u2518__u250D_/* $VF was: spr┘┍ */(int i, int j, boolean k) {
      int l;
      for (int i1 = l = 0; i1 < spr_u201D_.length; i1 = ++l) {
         if (l != 19) {
            sprlfja sprlfja = spr_u201D_[l];
            if (sprzlp.spr_u2328__u2520_/* $VF was: spr⌨┠ */(
               new sprphja(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), new sprphja(i, j), (boolean)k, spr_u2031_
            )) {
               return l;
            }
         }
      }

      return 19;
   }

   @sprtea
   public static int[] spr_u233C__u2511_/* $VF was: spr⌼┑ */(sprtbp sprtbp) {
      int i;
      int j = (i = sprtbp.spr_u2500__u250F_/* $VF was: spr─┏ */().length) % 2 == 1 ? i + 1 : i;
      int[] aint1 = new int[j];
      int j1 = 1;
      int[] aint = aint1;

      int k;
      for (int l = k = 0; l < i; l = k) {
         float[] afloat = sprtbp.spr_u2500__u250F_/* $VF was: spr─┏ */();
         int i1 = k;
         j1 = spr_u2536__u2511_/* $VF was: spr┶┑ */(afloat[k]);
         k++;
         aint[i1] = j1;
      }

      if (i != j) {
         aint[i] = 0;
      }

      return aint;
   }

   @sprtea
   public static int spr_u2536__u2511_/* $VF was: spr┶┑ */(float f) {
      if (f > 65535.0F) {
         return 65535;
      } else {
         return !(f < 0.0F) && !Float.isNaN(f) ? sprpkja.spr_u2020__u2446__uFEFF__u2014_/* $VF was: spr†⑆﻿— */(f) : 0;
      }
   }

   @sprtea
   public static short spr_u2532__u2511_/* $VF was: spr┲┑ */(float f) {
      if (f > 32767.0F) {
         return 32767;
      } else {
         return !(f < -32768.0F) && !Float.isNaN(f) ? sprpkja.spr_u2515__u2444__uFEFF__u2014_/* $VF was: spr┕⑄﻿— */(f) : -32768;
      }
   }

   static {
      sprlfja[] asprlfja = new sprlfja[20];
      boolean flag = true;
      spr_u201D_ = asprlfja;
      spr_u201D_[0] = sprnmp.spr_u252F__u252B_/* $VF was: spr┯┫ */(8.5, 11.0);
      spr_u201D_[1] = sprnmp.spr_u252F__u252B_/* $VF was: spr┯┫ */(8.5, 14.0);
      spr_u201D_[2] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(210.0, 297.0);
      spr_u201D_[3] = sprnmp.spr_u252F__u252B_/* $VF was: spr┯┫ */(7.25, 10.5);
      spr_u201D_[4] = sprnmp.spr_u252F__u252B_/* $VF was: spr┯┫ */(17.0, 11.0);
      spr_u201D_[5] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(297.0, 420.0);
      spr_u201D_[6] = sprnmp.spr_u252F__u252B_/* $VF was: spr┯┫ */(4.1, 9.5);
      spr_u201D_[7] = sprnmp.spr_u252F__u252B_/* $VF was: spr┯┫ */(3.875, 7.5);
      spr_u201D_[8] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(162.0, 229.0);
      spr_u201D_[9] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(110.0, 220.0);
      spr_u201D_[10] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(257.0, 364.0);
      spr_u201D_[11] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(182.0, 257.0);
      spr_u201D_[12] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(176.0, 250.0);
      spr_u201D_[13] = sprlfja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      spr_u201D_[14] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(100.0, 148.0);
      spr_u201D_[15] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(200.0, 148.0);
      spr_u201D_[16] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(148.0, 210.0);
      spr_u201D_[17] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(105.0, 148.0);
      spr_u201D_[18] = sprnmp.spr_u2440__u252B_/* $VF was: spr⑀┫ */(128.0, 182.0);
      spr_u201D_[19] = sprlfja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
   }

   @sprtea
   public static byte spr_uFE3B__u2511_/* $VF was: spr︻┑ */(sprtbp sprtbp) {
      switch (sprtbp.spr_u257F__u2527_/* $VF was: spr╿┧ */()) {
         case 0:
         case 16:
         case 19:
         case 20:
         case 240:
         case 255:

            byte b4 = spr_u201C_;
            return spr_u201C_;
         case 1:
         case 17:
            byte b3 = spr_u00B6_;
            return spr_u00B6_;
         case 2:
         case 18:
            byte b2 = spr_u2026_;
            return spr_u2026_;
         case 3:
            byte b1 = spr_u2020_;
            return spr_u2020_;
         default:
            byte b0 = spr_u00B6_;
            return spr_u00B6_;
      }
   }

   @sprtea
   public static short[] spr_u253F__u2511_/* $VF was: spr┿┑ */(sprsuja sprsuja) {
      short[] ashort = new short[2];
      boolean flag = true;
      ashort[0] = spr_u2532__u2511_/* $VF was: spr┲┑ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      ashort[1] = spr_u2532__u2511_/* $VF was: spr┲┑ */(sprsuja.spr_u3181_());
      return ashort;
   }
}
