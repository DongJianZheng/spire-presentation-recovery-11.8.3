package com.spire.presentation.packages;

public final class sprpgda {
   private static double spr_u2031_ = 3.6147112E29F;

   public static float spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      double d0;
      if ((d0 = sprdhga.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta)) - Float.MAX_VALUE > spr_u2031_ && !sprssja.spr_u2159__u233C__uFEFF__u2014_/* $VF was: spr⅙⌼﻿— */(d0)) {
         throw new sprskia();
      } else {
         return (float)d0;
      }
   }

   public static boolean spr_u2594__u215B_/* $VF was: spr▔⅛ */(String s, float[] afloat) {
      return spr_u215C__u215B_/* $VF was: spr⅜⅛ */(s, 511, null, afloat);
   }

   public static boolean spr_u215C__u215B_/* $VF was: spr⅜⅛ */(String s, int i, sprcta sprcta, float[] afloat) {
      double d0 = 0.0;
      Object object = null;
      double[] adouble1 = new double[1];
      boolean flag1 = true;
      adouble1[0] = d0;
      double[] adouble = adouble1;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !sprdhga.spr_u2120__u2042__uFEFF__u2014_/* $VF was: spr℠⁂﻿— */(s, i, sprcta, true, adouble, aruntimeexception);
      d0 = adouble[0];
      object = aruntimeexception[0];
      if (flag) {
         afloat[0] = 0.0F;
         return false;
      } else if (d0 - Float.MAX_VALUE > spr_u2031_ && !sprssja.spr_u2159__u233C__uFEFF__u2014_/* $VF was: spr⅙⌼﻿— */(d0)) {
         afloat[0] = 0.0F;
         return false;
      } else {
         afloat[0] = (float)d0;
         return true;
      }
   }

   public static float spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      double d0;
      if ((d0 = sprdhga.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, null)) - Float.MAX_VALUE > spr_u2031_ && !sprssja.spr_u2159__u233C__uFEFF__u2014_/* $VF was: spr⅙⌼﻿— */(d0)) {
         throw new sprskia();
      } else {
         return (float)d0;
      }
   }

   public static float spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      double d0;
      if ((d0 = sprdhga.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 231, null)) - Float.MAX_VALUE > spr_u2031_ && !sprssja.spr_u2159__u233C__uFEFF__u2014_/* $VF was: spr⅙⌼﻿— */(d0)) {
         throw new sprskia();
      } else {
         return (float)d0;
      }
   }

   public static float spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      double d0;
      if ((d0 = sprdhga.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 231, sprcta)) - Float.MAX_VALUE > spr_u2031_ && !sprssja.spr_u2159__u233C__uFEFF__u2014_/* $VF was: spr⅙⌼﻿— */(d0)) {
         throw new sprskia();
      } else {
         return (float)d0;
      }
   }
}
