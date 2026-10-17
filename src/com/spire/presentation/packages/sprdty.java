package com.spire.presentation.packages;

import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorScheme;
import com.spire.presentation.drawing.ColorType;

@sprtea
public class sprdty {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 3;
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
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

   @sprtea
   public static void spr_u252B__u258E_/* $VF was: spr┫▎ */(ColorScheme colorscheme, sprpyq sprpyq, sprwmx sprwmx, boolean i) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(sprwmx instanceof sprsxx || sprwmx instanceof sprxgy || sprwmx instanceof sproey);
      int j = 1;
      int k = 6;
      sprydy a = new sprydy();
      sprwmx.spr_u215B__u2584_/* $VF was: spr⅛▄ */(a);
      if (colorscheme != null) {
         a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)(i ? k : j));
         if (sprpyq == null || !sprpyq.spr_u06E9__u253B_/* $VF was: spr۩┻ */()) {
            sprpyq = new sprpyq();
         }

         int ax;
         for (int i1 = ax = 0; i1 < 8; i1 = ++ax) {
            ColorFormat axx;
            if ((axx = colorscheme.getByColorSchemeIndex(sprpyq.spr_u2590__u253B_/* $VF was: spr▐┻ */(spronca.spr_u2156__u2154_/* $VF was: spr⅖⅔ */(ax)))) != null
               && axx.getColorType() != ColorType.NONE) {
               a.spr_u2550__u2589_/* $VF was: spr═▉ */(ax, axx.getColor().getRGB());
            }
         }
      }
   }
}
