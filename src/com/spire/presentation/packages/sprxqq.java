package com.spire.presentation.packages;

public class sprxqq {
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public String spr_u203C_ = "";
   public int spr_u201D_;
   private String spr_u2031_ = "";

   @Override
   public int hashCode() {
      return this.spr_u2447_/* $VF was: spr⑇ */().hashCode();
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprxqq ? this.spr_u2447_/* $VF was: spr⑇ */().equals(((sprxqq)object).spr_u2447_/* $VF was: spr⑇ */()) : false;
   }

   public static String spr_u2022__u252D_(sprxqq x0) {
      return x0.spr_u2447_();
   }

   private String spr_u2447_() {
      if (this.spr_u2031_ == null || this.spr_u2031_.equals("")) {
         this.spr_u2031_ = this.spr_u201D_ + "_" + this.spr_u2018_ + "_" + this.spr_u2020_ + "_" + this.spr_u2026_;
      }

      return this.spr_u2031_;
   }

   private sprxqq() {
   }

   public sprxqq(sprklq ignored) {
      this();
   }
}
