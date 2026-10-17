package com.spire.presentation.packages;

public class sprrkz extends sprzmz {
   public static String spr_u2020_ = "urn:oasis:names:tc:opendocument:xmlns:drawing:1.0";
   private sprqqz spr_u2026_;
   private sprokz spr_u203C_;
   public static String spr_u201D_ = "master-page";
   public boolean spr_u2031_ = false;

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "");
   }

   public sprokz spr_u2155__u2516_/* $VF was: spr⅕┖ */() {
      return this.spr_u203C_;
   }

   public String spr_u2578__u2592_/* $VF was: spr╸▒ */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("page-layout-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "");
   }

   public sprjpz[] spr_u2588__u2593_/* $VF was: spr█▓ */() {
      sprzmz[] a;
      sprjpz[] asprjpz1 = new sprjpz[(a = this.spr_u2122__u253C_/* $VF was: spr™┼ */("frame", spr_u2020_)).length];
      boolean flag = true;
      sprjpz[] asprjpz = asprjpz1;

      int ax;
      for (int j = ax = 0; j < a.length; j = ax) {
         int k = ax;
         sprjpz sprjpz = (sprjpz)a[ax];
         ax++;
         asprjpz[k] = sprjpz;
      }

      return asprjpz;
   }

   public sprrkz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public void spr_u25CD__u2592_/* $VF was: spr◍▒ */(sprqqz sprqqz) {
      this.spr_u2026_ = sprqqz;
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("page-layout-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprqqz.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s);
   }

   public String spr_u2022__u2506_/* $VF was: spr•┆ */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("display-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "");
   }

   public void spr_u2154__u2591_/* $VF was: spr⅔░ */(sprokz sprokz) {
      this.spr_u203C_ = sprokz;
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("style-name", spr_u2020_, sprokz.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public String spr_u25A9__u2594_/* $VF was: spr▩▔ */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("next-style-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "");
   }

   public void spr_u2544__u2592_/* $VF was: spr╄▒ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("display-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s);
   }

   public sprqqz spr_u2527__u2593_/* $VF was: spr┧▓ */() {
      return this.spr_u2026_;
   }

   public String spr_u2545__u2592_/* $VF was: spr╅▒ */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("style-name", spr_u2020_, "");
   }

   public void spr_u222B__u2594_/* $VF was: spr∫▔ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("next-style-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s);
   }
}
