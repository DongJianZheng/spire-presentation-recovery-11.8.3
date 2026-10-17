package com.spire.presentation.packages;

public enum sprluu {
   spr_u2018_(sprmdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bF\nM(A M*"), 0L),
   spr_u201D_(sprmdf.spr_u2156__u201C_/* $VF was: spr⅖“ */(":_:f!F+"), 1L),
   spr_u2031_(sprmdf.spr_u2156__u201C_/* $VF was: spr⅖“ */(":_:{?]/Z+"), 2L);

   private long spr_u2020_;
   private String spr_u203C_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public static sprluu spr_u201D__u2578_/* $VF was: spr”╸ */(long i) {
      sprluu[] asprluu = values();

      int a;
      for (int k = a = 0; k < asprluu.length; k = ++a) {
         if (i == asprluu[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprluu[a];
         }
      }

      throw new sprdmia(sprmdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("f!\b&I8Mn\\&A=\b=Q#J!D!O7|7X+"));
   }

   public long spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   static {
      sprluu[] asprluu = new sprluu[3];
      boolean flag = true;
      asprluu[0] = spr_u2018_;
      asprluu[1] = spr_u201D_;
      asprluu[2] = spr_u2031_;
   }

   private sprluu(String name, long value) {
      this.spr_u203C_ = name;
      this.spr_u2020_ = value;
   }
}
