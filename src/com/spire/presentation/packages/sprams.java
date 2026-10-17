package com.spire.presentation.packages;

public final class sprams {
   private double spr_u2026_;
   private double spr_u203C_;
   private sprrgs spr_u201D_;
   private double spr_u2031_;

   public double spr_u21AE__u2547_/* $VF was: spr↮╇ */(double d0) {
      return (d0 - this.spr_u2031_) / this.spr_u25A8__u203C_/* $VF was: spr▨‼ */();
   }

   public double spr_u3027__u2546_/* $VF was: spr〧╆ */(double d0) {
      return (d0 - this.spr_u203C_) / this.spr_u25A8__u203C_/* $VF was: spr▨‼ */();
   }

   public void spr_u257B__u2546_/* $VF was: spr╻╆ */(int i, int j, double[] adouble, double[] adouble1, int[] aint) {
      adouble[0] = this.spr_u2031_ + i * this.spr_u25A8__u203C_/* $VF was: spr▨‼ */();
      adouble1[0] = this.spr_u203C_ + j * this.spr_u25A8__u203C_/* $VF was: spr▨‼ */();
      aint[0] = this.spr_u201D_.spr_u2023__u2547_/* $VF was: spr‣╇ */()[i][j].spr_u201D_;
   }

   public double spr_u25A8__u203C_/* $VF was: spr▨‼ */() {
      return this.spr_u2026_;
   }

   public sprams(sprrgs sprrgs, sprtjs sprtjs, double d0) {
      this.spr_u201D_ = sprrgs;
      this.spr_u2031_ = sprtjs.spr_u2545__u2546_/* $VF was: spr╅╆ */();
      this.spr_u203C_ = sprtjs.spr_u2538__u2546_/* $VF was: spr┸╆ */();
      this.spr_u2026_ = d0;
   }

   public double spr_u252D__u2546_/* $VF was: spr┭╆ */(double d0) {
      return this.spr_u203C_ + d0 * this.spr_u25A8__u203C_/* $VF was: spr▨‼ */();
   }

   public double spr_u2247__u2547_/* $VF was: spr≇╇ */(double d0) {
      return this.spr_u2031_ + d0 * this.spr_u25A8__u203C_/* $VF was: spr▨‼ */();
   }
}
