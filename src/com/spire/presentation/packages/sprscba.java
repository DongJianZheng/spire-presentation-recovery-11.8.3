package com.spire.presentation.packages;

public final class sprscba {
   public static float spr_u201D_ = 0.5F;
   public static float spr_u2031_ = 0.3F;

   public static sprmqja spr_u251B__u322B__u20E1_/* $VF was: spr┛㈫⃡ */(sprmqja sprmqja, float f) {
      if (f == 0.0F) {
         return sprmqja;
      }

      float a = sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
      float ax = sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
      float f3 = sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
      sprmqja sprmqjax;
      if (f < 0.0F) {
         a *= ++f;
         ax *= f;
         f3 *= f;
         sprmqjax = sprmqja;
      } else {
         a = (255.0F - a) * f + a;
         ax = (255.0F - ax) * f + ax;
         f3 = (255.0F - f3) * f + f3;
         sprmqjax = sprmqja;
      }

      return sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(sprmqjax.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */(), (int)a & 0xFF, (int)ax & 0xFF, (int)f3 & 0xFF);
   }
}
