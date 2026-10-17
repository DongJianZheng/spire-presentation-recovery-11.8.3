package com.spire.presentation.packages;

public enum sprhzr {
   spr_u201D_(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f5!6"), 0),
   spr_u2018_(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013 ."), 1),
   spr_u2026_(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\"5/."), 2),
   spr_u2031_(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d.<3 ="), 3);

   private int spr_u2020_;
   private String spr_u203C_;

   private sprhzr(String value, int code) {
      this.spr_u203C_ = value;
      this.spr_u2020_ = code;
   }

   public static sprhzr spr_u233B__u2543_/* $VF was: spr⌻╃ */(int i) {
      sprhzr[] asprhzr = values();

      int a;
      for (int k = a = 0; k < asprhzr.length; k = ++a) {
         if (i == asprhzr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprhzr[a];
         }
      }

      throw new sprdmia(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00005n2/,+z:2')n):('4)\u001b\"3)4#? ."));
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   static {
      sprhzr[] asprhzr = new sprhzr[4];
      boolean flag = true;
      asprhzr[0] = spr_u201D_;
      asprhzr[1] = spr_u2018_;
      asprhzr[2] = spr_u2026_;
      asprhzr[3] = spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }
}
