package com.spire.presentation.packages;

public class sprgvfa {
   private static int spr_u2031_;

   public static byte[] spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(long i) {
      if (i <= 0L) {
         throw new sprawja(spridb.spr_u2156__u201C_/* $VF was: spr⅖“ */("|^jBmdqRpS"), sproxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("smFpUaSq\u0016eYf_a_cS5X`[wSg\u0016zP5TlBpE;"));
      }

      long j = i;
      byte[] abyte = null;
      byte b0 = 2;

      label46:
      while (true) {
         for (byte[] abyte1 = abyte; abyte1 == null; abyte1 = abyte) {
            try {
               if (spr_u2031_ > 0 && j > spr_u2031_) {
                  throw new sprxlia();
               }

               abyte1 = new byte[(int)j];
               boolean flag = true;
               abyte = abyte1;
            } catch (sprxlia sprxlia) {
               long k = j / b0;
               if (j > 1L && k == 0L) {
                  k = 1L;
               }

               j = k;
               b0 <<= 1;
               if (j == 0L) {
                  throw sprxlia;
               }
               continue label46;
            }
         }

         return abyte;
      }
   }

   public static void spr_u2031__u2122__uFEFF__u2014_/* $VF was: spr‱™﻿— */(int i) {
      spr_u2031_ = i;
   }

   public static int spr_u2326__u2122__uFEFF__u2014_/* $VF was: spr⌦™﻿— */() {
      return spr_u2031_;
   }

   public static int[] spr_u257D__u201D__uFEFF__u2014_/* $VF was: spr╽”﻿— */(long i) {
      long j = i;
      int[] aint = null;
      byte b0 = 2;

      label42:
      while (true) {
         for (int[] aint1 = aint; aint1 == null; aint1 = aint) {
            try {
               if (spr_u2031_ > 0 && j > spr_u2031_) {
                  throw new sprxlia();
               }

               aint1 = new int[(int)j];
               boolean flag = true;
               aint = aint1;
            } catch (sprxlia sprxlia) {
               long k = j / b0;
               if (j > 1L && k == 0L) {
                  k = 1L;
               }

               j = k;
               b0 <<= 1;
               if (j == 0L) {
                  throw sprxlia;
               }
               continue label42;
            }
         }

         return aint;
      }
   }

   public static byte[] spr_u2158__u201C__uFEFF__u2014_/* $VF was: spr⅘“﻿— */(byte[] abyte, int i, int j, byte[] abyte1, sprcrfa sprcrfa, boolean k) {
      int l = sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */();
      int i1 = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      int j1 = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
      int k1 = sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */();
      int l1 = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int i2 = sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (i1 == 0 && l == i && j1 == 0 && k1 == j) {
         if (k) {
            int j3 = i * j;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, j3);
            return abyte1;
         } else {
            return abyte;
         }
      } else {
         boolean flag = i1 == 0 && l == i;
         if (flag) {
            int k3 = j1 * i;
            int l3 = l1 * i2;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), k3, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, l3);
            return abyte1;
         }

         int j2 = l1;
         int k2 = j1 * i + i1;

         int l2;
         for (int i4 = l2 = 0; i4 < i2; i4 = l2) {
            int i3 = k2 + l2 * i;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i3, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), l2++ * j2, j2);
         }

         return abyte1;
      }
   }
}
