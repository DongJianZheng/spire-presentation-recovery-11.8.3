package com.spire.presentation.packages;

public class sprajz extends sprzmz {
   public static String spr_u203C_ = "urn:oasis:names:tc:opendocument:xmlns:presentation:1.0";
   private sprulz[] spr_u201D_;
   public static String spr_u2031_ = "presentation-page-layout";

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "");
   }

   public sprulz[] spr_u25A4__u2592_/* $VF was: spr▤▒ */() {
      return this.spr_u201D_;
   }

   public sprajz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      sprzmz[] a;
      sprulz[] asprulz = new sprulz[(a = this.spr_u2122__u253C_/* $VF was: spr™┼ */("placeholder", spr_u203C_)).length];
      boolean flag = true;
      this.spr_u201D_ = asprulz;
      int i = 0;
      sprzmz[] ax = a;
      int j = a.length;

      int axx;
      for (int l = axx = 0; l < j; l = axx) {
         sprzmz sprzmz = ax[axx];
         this.spr_u201D_[i] = (sprulz)sprzmz;
         axx++;
         i++;
      }
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s);
   }
}
