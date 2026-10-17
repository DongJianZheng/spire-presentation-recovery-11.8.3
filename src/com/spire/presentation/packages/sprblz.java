package com.spire.presentation.packages;

public class sprblz extends sprzmz {
   public static String spr_u201C_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
   private sprokz spr_u2018_;
   private sprqpz spr_u2020_;
   public sprzjz spr_u2026_;
   public sprdlz spr_u203C_ = new sprdlz();
   private sprokz spr_u201D_;
   public static String spr_u2031_ = "custom-shape";

   public sprblz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
      this.spr_u2026_ = new sprzjz(this);
   }

   public void spr_u222F__u25A0_/* $VF was: spr∯■ */(sprokz sprokz) {
      this.spr_u2018_ = sprokz;
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("text-style-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprokz.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u2026_ = new sprzjz(this);
      this.spr_u203C_ = new sprdlz(this);
      sprzmz a;
      if ((a = this.spr_u2120__u253A_/* $VF was: spr℠┺ */("enhanced-geometry", this.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         this.spr_u2020_ = (sprqpz)a;
      }
   }

   public void spr_u25D1__u2592_/* $VF was: spr◑▒ */(sprzjz sprzjz) {
      this.spr_u2026_ = sprzjz;
   }

   public sprokz spr_u2103__u2595_/* $VF was: spr℃▕ */() {
      return this.spr_u2018_;
   }

   public void spr_u252E__u2593_/* $VF was: spr┮▓ */(sprdlz sprdlz) {
      this.spr_u203C_ = sprdlz;
   }

   public sprzjz spr_u222D__u2593_/* $VF was: spr∭▓ */() {
      return this.spr_u2026_;
   }

   public sprokz spr_u2155__u2516_/* $VF was: spr⅕┖ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      this.spr_u2026_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      this.spr_u203C_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }

   public String spr_u2545__u2592_/* $VF was: spr╅▒ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("style-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
   }

   public String spr_u2327__u25A0_/* $VF was: spr⌧■ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("text-style-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
   }

   public sprdlz spr_u2514__u2544_/* $VF was: spr└╄ */() {
      return this.spr_u203C_;
   }

   public void spr_u2154__u2591_/* $VF was: spr⅔░ */(sprokz sprokz) {
      this.spr_u201D_ = sprokz;
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("style-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprokz.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public sprqpz spr_u257C__u2026_/* $VF was: spr╼… */() {
      return this.spr_u2020_;
   }
}
