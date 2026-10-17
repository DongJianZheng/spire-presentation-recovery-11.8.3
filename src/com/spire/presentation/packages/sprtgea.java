package com.spire.presentation.packages;

public enum sprtgea {
   spr_u2026_(0),
   spr_u2019_(1),
   spr_u201C_(2),
   spr_u2018_(3),
   spr_u00AE_(4),
   spr_u2020_(-1),
   spr_u203C_(-2),
   spr_u2031_(-3),
   spr_u201D_(-50),
   spr_u2022_(-100);

   public final int spr_u00B6_;

   static {
      sprtgea[] asprtgea = new sprtgea[10];
      boolean flag = true;
      asprtgea[0] = spr_u2026_;
      asprtgea[1] = spr_u2019_;
      asprtgea[2] = spr_u201C_;
      asprtgea[3] = spr_u2018_;
      asprtgea[4] = spr_u00AE_;
      asprtgea[5] = spr_u2020_;
      asprtgea[6] = spr_u203C_;
      asprtgea[7] = spr_u2031_;
      asprtgea[8] = spr_u201D_;
      asprtgea[9] = spr_u2022_;
   }

   public static sprtgea spr_u2444__u00A9__uFEFF__u2014_/* $VF was: spr⑄©﻿— */(int i) {
      sprtgea[] asprtgea;
      int j = (asprtgea = values()).length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         sprtgea sprtgea;
         if ((sprtgea = asprtgea[k]).spr_u00B6_ == i) {
            return sprtgea;
         }
      }

      return null;
   }

   private sprtgea(int arg2) {
      this.spr_u00B6_ = arg2;
   }
}
