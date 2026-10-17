package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprmqja;
import java.awt.Color;

public class GradientStopData {
   private float spr_u201D_;
   private sprmqja spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1 << 1;
      int k1 = 5 << 4 ^ 3 << 2 ^ 1;
      int l1 = 4 << 3;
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

   public Color getColor() {
      return sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(this.spr_u2031_);
   }

   public sprmqja spr_u2121__u2539_/* $VF was: spr℡┹ */() {
      return this.spr_u2031_;
   }

   public float getPosition() {
      return this.spr_u201D_;
   }

   public GradientStopData(float f, sprmqja sprmqja) {
      this.spr_u201D_ = f;
      this.spr_u2031_ = sprmqja;
   }
}
