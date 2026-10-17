package com.spire.presentation.packages;

public class spreaha extends sprxxga {
   private sprtca spr_u203C_;
   private int spr_u201D_;
   private sproq spr_u2031_;

   public spreaha(sproq sproq, int i) {
      super();
      int k = 0;
      this.spr_u2031_ = sproq;

      for (int j = 0; k < i; k = j) {
         j++;
         this.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
      }
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new spreaha(this.spr_u2031_, this.spr_u201D_);
   }

   @Override
   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = this.spr_u2031_.iterator();
      }

      if (!this.spr_u203C_.hasNext()) {
         return false;
      }

      this.spr_u201D_++;
      return true;
   }

   @Override
   public int spr_u257A__u2518_/* $VF was: spr╺┘ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      return this.spr_u201D_ == 0 ? null : (sprzzga)this.spr_u203C_.next();
   }
}
