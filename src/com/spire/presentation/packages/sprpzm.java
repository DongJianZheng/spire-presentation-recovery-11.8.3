package com.spire.presentation.packages;

public class sprpzm {
   private String spr_u201D_;
   private int spr_u2031_;

   public sprpzm(String s) {
      this.spr_u201D_ = s;
      this.spr_u2031_ = 0;
   }

   public String spr_u3028__u21AE_/* $VF was: spr〨↮ */() {
      if (this.spr_u2031_ == -1) {
         return null;
      } else {
         int i;
         if ((i = this.spr_u201D_.indexOf(46, this.spr_u2031_)) == -1) {
            String s1 = this.spr_u201D_.substring(this.spr_u2031_);
            this.spr_u2031_ = -1;
            return s1;
         } else {
            String s = this.spr_u201D_.substring(this.spr_u2031_, i);
            this.spr_u2031_ = i + 1;
            return s;
         }
      }
   }

   public boolean spr_u2031__u21AE_/* $VF was: spr‱↮ */() {
      return this.spr_u2031_ != -1;
   }
}
