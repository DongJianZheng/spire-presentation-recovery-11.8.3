package com.spire.presentation.packages;

public enum sprznx {
   spr_u2026_(sprdgb.spr_u2156__u201C_/* $VF was: spr⅖“ */("lmNmP`Y`"), 0),
   spr_u2018_(sprdgb.spr_u2156__u201C_/* $VF was: spr⅖“ */("oiMyYbHe]`"), 1),
   spr_u201D_(sprdgb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~iTmJeS~"), 3),
   spr_u2020_(sprdgb.spr_u2156__u201C_/* $VF was: spr⅖“ */("AYhUm"), 4);

   private String spr_u201C_;
   private int spr_u203C_;

   private sprznx(String value, int code) {
      this.spr_u201C_ = value;
      this.spr_u203C_ = code;
   }

   public static sprznx spr_u253B__u2585_/* $VF was: spr┻▅ */(int i) {
      sprznx[] asprznx = values();

      int a;
      for (int k = a = 0; k < asprznx.length; k = ++a) {
         if (i == asprznx[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprznx[a];
         }
      }

      throw new sprdmia(sprdgb.spr_u2156__u201C_/* $VF was: spr⅖“ */("rc\u001cd]zY,HdU\u007f\u001c\u007fH~Ub[MPe[bQiRx"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   static {
      sprznx[] asprznx = new sprznx[4];
      boolean flag = true;
      asprznx[0] = spr_u2026_;
      asprznx[1] = spr_u2018_;
      asprznx[2] = spr_u201D_;
      asprznx[3] = spr_u2020_;
   }
}
