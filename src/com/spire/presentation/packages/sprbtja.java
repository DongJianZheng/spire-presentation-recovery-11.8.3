package com.spire.presentation.packages;

import java.util.HashMap;

public enum sprbtja {
   spr_u201D_(1),
   spr_u2031_(3),
   spr_u2026_(2),
   spr_u2020_(0);

   private int spr_u201C_;
   private static HashMap<Integer, sprbtja> spr_u2018_;

   public static sprbtja spr_u25A1__u233C__uFEFF__u2014_/* $VF was: spr□⌼﻿— */(int i) {
      return spr_u233C__u233E__uFEFF__u2014_/* $VF was: spr⌼⌾﻿— */().get(i);
   }

   static {
      sprbtja[] asprbtja = new sprbtja[4];
      boolean flag = true;
      asprbtja[0] = spr_u201D_;
      asprbtja[1] = spr_u2031_;
      asprbtja[2] = spr_u2026_;
      asprbtja[3] = spr_u2020_;
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   private sprbtja(int arg2) {
      this.spr_u201C_ = arg2;
      spr_u233C__u233E__uFEFF__u2014_().put(arg2, this);
   }


    private static synchronized  HashMap<Integer, sprbtja> spr_u233C__u233E__uFEFF__u2014_() {
        if (spr_u2018_ == null) {
            spr_u2018_ = new HashMap();
        }
        return spr_u2018_;
    }
}
