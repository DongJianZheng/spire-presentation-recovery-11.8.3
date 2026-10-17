package com.spire.presentation.packages;

public final class sprrds extends sprvhs {
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   public void spr_u2513__u2557_/* $VF was: spr┓╗ */(double d0) {
      this.spr_u201D_ = d0;
   }

   public double spr_u00A9__u250B_/* $VF was: spr©┋ */() {
      return this.spr_u203C_;
   }

   public double spr_u257D__u2547_/* $VF was: spr╽╇ */() {
      return this.spr_u2026_;
   }

   public sprrds(double d0, double d1, double d2, double d3) {
      this.spr_u2594__u250A_/* $VF was: spr▔┊ */(d2);
      this.spr_u244A__u2547_/* $VF was: spr⑊╇ */(d1);
      this.spr_u2513__u2557_/* $VF was: spr┓╗ */(d0);
      this.spr_u224B__u2557_/* $VF was: spr≋╗ */(d3);
   }

   public void spr_u224B__u2557_/* $VF was: spr≋╗ */(double d0) {
      this.spr_u2026_ = d0;
   }

   public void spr_u2594__u250A_/* $VF was: spr▔┊ */(double d0) {
      this.spr_u203C_ = d0;
   }

   public double spr_u2550__u2547_/* $VF was: spr═╇ */() {
      return this.spr_u201D_;
   }

   public double spr_u322B__u20E1__u2547_/* $VF was: spr㈫⃡╇ */() {
      return this.spr_u2031_;
   }

   public void spr_u244A__u2547_/* $VF was: spr⑊╇ */(double d0) {
      this.spr_u2031_ = d0;
   }

   @Override
   public sprfcs spr_u252B__u2557_/* $VF was: spr┫╗ */(sprgos sprgos, sprfcs sprfcs) {
      if (this.spr_u201D_ == 0.0 && this.spr_u2031_ == 0.0) {
         return new sprfcs(sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprfcs.spr_u3181_());
      }

      sprsuja sprsuja = sprgos.spr_u2593__u2546_/* $VF was: spr▓╆ */(
         sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprfcs.spr_u3181_(), this.spr_u201D_, this.spr_u2031_, this.spr_u203C_ / 60000.0, this.spr_u2026_ / 60000.0
      );
      return new sprfcs(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_());
   }

   @Override
   public sprvhs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprrds(this.spr_u201D_, this.spr_u2031_, this.spr_u203C_, this.spr_u2026_);
   }
}
