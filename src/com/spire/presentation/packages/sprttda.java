package com.spire.presentation.packages;

public class sprttda extends sprdrda {
   private int spr_u201D_ = 7;

   public sprttda(int i, int j, byte[] abyte) {
      super(i, j, abyte);
   }

   @Override
   public void spr_u244A__u2121_/* $VF was: spr⑊℡ */() {
      this.spr_u201D_ = 7;
      if (this.spr_u2026_ % 8 == 0) {
         this.spr_u203C_ = this.spr_u203C_ + this.spr_u2031_;
      } else {
         this.spr_u203C_ = this.spr_u203C_ + this.spr_u2031_ + 1;
      }
   }

   @Override
   public void spr_u2154__u2122_/* $VF was: spr⅔™ */(byte i) {
      ((sprdrda)this).spr_u201D_[this.spr_u203C_] = (byte)(((sprdrda)this).spr_u201D_[this.spr_u203C_] | i << this.spr_u201D_);
      this.spr_u201D_--;
      if (this.spr_u201D_ == -1) {
         this.spr_u201D_ = 7;
         this.spr_u203C_++;
      }
   }

   @Override
   public byte spr_u3020__u2122_/* $VF was: spr〠™ */() {
      byte b0 = (byte)(((sprdrda)this).spr_u201D_[this.spr_u203C_] >> this.spr_u201D_ & 1);
      this.spr_u201D_--;
      if (this.spr_u201D_ == -1) {
         this.spr_u201D_ = 7;
         this.spr_u203C_++;
      }

      return b0;
   }
}
