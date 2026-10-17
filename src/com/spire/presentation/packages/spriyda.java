package com.spire.presentation.packages;

public class spriyda extends sprdrda {
   private boolean spr_u2031_ = true;

   public spriyda(int i, int j, byte[] abyte) {
      super(i, j, abyte);
   }

   @Override
   public void spr_u2154__u2122_/* $VF was: spr⅔™ */(byte i) {
      spriyda spriyda;
      if (this.spr_u2031_) {
         spriyda = this;
         this.spr_u201D_[this.spr_u203C_] = (byte)((i & 15) << 4);
      } else {
         spriyda = this;
         this.spr_u201D_[this.spr_u203C_] = (byte)(this.spr_u201D_[this.spr_u203C_] | i & 15);
         this.spr_u203C_++;
      }

      spriyda.spr_u2031_ = !this.spr_u2031_;
   }

   @Override
   public byte spr_u3020__u2122_/* $VF was: spr〠™ */() {
      byte b0 = this.spr_u201D_[this.spr_u203C_];
      byte b1;
      spriyda spriyda;
      if (this.spr_u2031_) {
         b1 = (byte)(b0 >> 4 & 15);
         spriyda = this;
      } else {
         b1 = (byte)(b0 & 15);
         spriyda = this;
         this.spr_u203C_++;
      }

      spriyda.spr_u2031_ = !this.spr_u2031_;
      return b1;
   }

   @Override
   public void spr_u244A__u2121_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spriyda)(this)).spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         int recoveredValue1 = 0;
         if (recoveredValue1 == 0) {
            int recoveredValue2 = ((com.spire.presentation.packages.sprdrda)(this)).spr_u203C_;
            int recoveredValue3 = ((com.spire.presentation.packages.sprdrda)(this)).spr_u2031_;
            int recoveredValue4 = (recoveredValue2 + recoveredValue3);
            ((com.spire.presentation.packages.sprdrda)(this)).spr_u203C_ = recoveredValue4;
            ((com.spire.presentation.packages.spriyda)(this)).spr_u2031_ = ((1 & 1) != 0);
            return;
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprdrda)(this)).spr_u203C_;
            int recoveredValue6 = ((com.spire.presentation.packages.sprdrda)(this)).spr_u2031_;
            int recoveredValue7 = (recoveredValue6 + 1);
            int recoveredValue8 = (recoveredValue5 + recoveredValue7);
            ((com.spire.presentation.packages.sprdrda)(this)).spr_u203C_ = recoveredValue8;
            ((com.spire.presentation.packages.spriyda)(this)).spr_u2031_ = ((1 & 1) != 0);
            return;
         }
      } else {
         int recoveredValue9 = 1;
         if (recoveredValue9 == 0) {
            int recoveredValue10 = ((com.spire.presentation.packages.sprdrda)(this)).spr_u203C_;
            int recoveredValue11 = ((com.spire.presentation.packages.sprdrda)(this)).spr_u2031_;
            int recoveredValue12 = (recoveredValue10 + recoveredValue11);
            ((com.spire.presentation.packages.sprdrda)(this)).spr_u203C_ = recoveredValue12;
            ((com.spire.presentation.packages.spriyda)(this)).spr_u2031_ = ((1 & 1) != 0);
            return;
         } else {
            int recoveredValue13 = ((com.spire.presentation.packages.sprdrda)(this)).spr_u203C_;
            int recoveredValue14 = ((com.spire.presentation.packages.sprdrda)(this)).spr_u2031_;
            int recoveredValue15 = (recoveredValue14 + 1);
            int recoveredValue16 = (recoveredValue13 + recoveredValue15);
            ((com.spire.presentation.packages.sprdrda)(this)).spr_u203C_ = recoveredValue16;
            ((com.spire.presentation.packages.spriyda)(this)).spr_u2031_ = ((1 & 1) != 0);
            return;
         }
      }
   }
}
