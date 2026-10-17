package com.spire.presentation.packages;

public abstract class sprhiba implements sprfia {
   private sprhhp spr_u2018_;
   private sprmqja spr_u2020_;
   public sprgeja spr_u2026_ = new sprgeja(0.0F, 0.0F, 0.0F, 0.0F);
   public sprjjba spr_u203C_;
   public sprphja spr_u201D_;
   private String spr_u2031_ = "";

   public sprhiba(String s, sprhhp sprhhp, sprmqja sprmqja, sprjjba sprjjba) {
      this.spr_u2031_ = s;
      this.spr_u2018_ = sprhhp;
      this.spr_u2020_ = sprmqja;
      this.spr_u203C_ = sprjjba;
      if (sprjjba == sprjjba.spr_u203C_ && (s == null || "".equals(s))) {
         this.spr_u25A6__u00A7_/* $VF was: spr▦§ */(sprjjba.spr_u201D_);
      }
   }

   @Override
   public void spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja sprmqja) {
      this.spr_u2020_ = sprmqja;
   }

   @Override
   public void spr_u215E__u00A7_/* $VF was: spr⅞§ */(sprhhp sprhhp) {
      this.spr_u2018_ = sprhhp;
   }

   @Override
   public sprjjba spr_u2535__u00A7_/* $VF was: spr┵§ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprmqja spr_u2592__u00A7_/* $VF was: spr▒§ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u25A6__u00A7_/* $VF was: spr▦§ */(sprjjba sprjjba) {
      this.spr_u203C_ = sprjjba;
   }

   @Override
   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprhhp spr_u250B__u00AC_/* $VF was: spr┋¬ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      this.spr_u2031_ = s;
   }
}
