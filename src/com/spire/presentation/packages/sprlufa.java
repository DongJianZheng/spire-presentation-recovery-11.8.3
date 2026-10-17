package com.spire.presentation.packages;

import java.awt.Color;

public class sprlufa {
   private static int spr_u2031_;

   public static int spr_u232E__u201C__uFEFF__u2014_/* $VF was: spr⌮“﻿— */(int i, int j, int k, int l) {
      return (i & 0xFF) << 24 | (j & 0xFF) << 16 | (k & 0xFF) << 8 | (l & 0xFF) << 0;
   }

   public static Color spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(int i) {
      return spr_u2579__u2527_/* $VF was: spr╹┧ */(i >>> 24 & 0xFF, i >>> 16 & 0xFF, i >>> 8 & 0xFF, i & 0xFF);
   }

   public static int spr_u2326__u2122__uFEFF__u2014_/* $VF was: spr⌦™﻿— */() {
      return spr_u2031_;
   }

   public static void spr_u2031__u2122__uFEFF__u2014_/* $VF was: spr‱™﻿— */(int i) {
      spr_u2031_ = i;
   }

   public static int spr_u2580__u2019__uFEFF__u2014_/* $VF was: spr▀’﻿— */(int i, int j, int k) {
      return spr_u232E__u201C__uFEFF__u2014_/* $VF was: spr⌮“﻿— */(255, i, j, k);
   }

   public static byte spr_u2557__u251B_/* $VF was: spr╗┛ */(int i) {
      return (byte)(i >>> 0 & 0xFF);
   }

   public static byte spr_u222B__u251C_/* $VF was: spr∫├ */(int i) {
      return (byte)(i >>> 24 & 0xFF);
   }

   public static Color spr_u2581__u2528_/* $VF was: spr▁┨ */(int i, int j, int k) {
      return new Color(i, j, k, 255);
   }

   public static Color spr_u2579__u2527_/* $VF was: spr╹┧ */(int i, int j, int k, int l) {
      return new Color(j, k, l, i);
   }

   public static sprisfa spr_u2555__u2019__uFEFF__u2014_/* $VF was: spr╕’﻿— */(sprcrfa sprcrfa) {
      int k;
      int[] aint = null;
      int i = 2;
      int[] aint1 = aint;

      while (true) {
         while (true) {
            if (aint1 != null) {
               return new sprisfa(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), aint);
            }

            try {
               int j = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               if (spr_u2326__u2122__uFEFF__u2014_/* $VF was: spr⌦™﻿— */() > 0 && j > spr_u2326__u2122__uFEFF__u2014_/* $VF was: spr⌦™﻿— */()) {
                  throw new sprxlia();
               }

               aint = sprsmfa.spr_u2516__u201D__uFEFF__u2014_/* $VF was: spr┖”﻿— */(j);
               break;
            } catch (OutOfMemoryError outofmemoryerror) {
               label36: {
                  if (sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > 1) {
                     sprcrfa.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / i);
                     if (sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() <= 1) {
                        k = 1;
                        sprcrfa.spr_u2519__u00A7_/* $VF was: spr┙§ */(1);
                        boolean flag = true;
                        break label36;
                     }
                  } else {
                     if (sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() <= 1) {
                        throw outofmemoryerror;
                     }

                     sprcrfa.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / i);
                     if (sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < 1) {
                        k = i;
                        sprcrfa.spr_u2504__u00A7_/* $VF was: spr┄§ */(1);
                        break label36;
                     }
                  }

                  k = i;
               }

               i = k << 1;
               aint1 = aint;
            }
         }

         aint1 = aint;
      }
   }

   public static byte spr_u2157__u251B_/* $VF was: spr⅗┛ */(int i) {
      return (byte)(i >>> 8 & 0xFF);
   }

   public static Color spr_u253A__u201C__uFEFF__u2014_/* $VF was: spr┺“﻿— */(Color color) {
      return new Color(color.getRGB(), true);
   }

   public static int spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(Color color) {
      return color.getRGB();
   }

   public static byte spr_u2120__u251B_/* $VF was: spr℠┛ */(int i) {
      return (byte)(i >>> 16 & 0xFF);
   }
}
