package com.spire.presentation.packages;

@sprtea
public class sprwln extends sprvjn {
   private String spr_u203C_;
   private String spr_u201D_;
   private sprsuja spr_u2031_ = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();

   public String spr_u2022__u2506_/* $VF was: spr•┆ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public static String spr_u2531__u250B_/* $VF was: spr┱┋ */(String s) {
      return new sprruha(sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001b")).spr_u2550__u21C7__uFEFF__u2014_/* $VF was: spr═⇇﻿— */(s, "_");
   }

   @Override
   public void spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn sprsmn) {
      sprsmn.spr_u252B__u2507_/* $VF was: spr┫┇ */(this);
   }

   public sprwln(sprsuja sprsuja, String s) {
      this.spr_u2031_ = sprsuja;
      this.spr_u201D_ = s;
      this.spr_u203C_ = spr_u2531__u250B_/* $VF was: spr┱┋ */(s);
   }

   public void spr_u257D__u2509_/* $VF was: spr╽┉ */(sprsuja sprsuja) {
      this.spr_u2031_ = sprsuja;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public sprsuja spr_u2505__u2509_/* $VF was: spr┅┉ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2591__u250A_/* $VF was: spr░┊ */() {
      return this.spr_u203C_.startsWith("_");
   }
}
