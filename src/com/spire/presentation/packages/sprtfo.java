package com.spire.presentation.packages;


import com.spire.presentation.packages.sprebp;
import com.spire.presentation.packages.sprpjo;
import com.spire.presentation.packages.sprrbaa;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprxaea;
import com.spire.presentation.packages.sprxsp;
@sprtea
public class sprtfo extends sprpjo {
   private String spr_u201D_ = "";
   private int spr_u2031_;

   @Override
   public boolean spr_u2508__u2519_/* $VF was: spr┈┙ */(char i, char j, int k) {
      return this.spr_u2550__u2519_/* $VF was: spr═┙ */(sprxsp.spr_u00B6__u2523_/* $VF was: spr¶┣ */((char)i, (char)j));
   }

   @Override
   public boolean spr_uFE34__u2519_/* $VF was: spr︴┙ */(char i, int j) {
      return this.spr_u2550__u2519_/* $VF was: spr═┙ */(i);
   }

   @Override
   public boolean spr_u2102__u2515_/* $VF was: sprℂ┕ */() {
      this.spr_u2031_--;
      if (this.spr_u2031_ >= 0) {
         return true;
      }

      this.spr_u2031_ = 0;
      return false;
   }

   @Override
   public char spr_u00B6__u2516_/* $VF was: spr¶┖ */() {
      if (this.spr_u2031_ < this.spr_u201D_.length()) {
         char c0 = this.spr_u201D_.charAt(this.spr_u2031_);
         this.spr_u2031_++;
         return c0;
      } else {
         return '\u0000';
      }
   }

   @Override
   public int spr_u257A__u21C6_/* $VF was: spr╺⇆ */() {
      return this.spr_u201D_.length() - this.spr_u2031_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = "";
      this.spr_u2031_ = 0;
   }


   private boolean spr_u2550__u2519_(int arg0) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = "\u0012vL";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprrbaa.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue1)).append((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprebp.spr_u21A0__u2529_((int)(arg0));
      java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue4)).append((java.lang.String)(recoveredValue5));
      java.lang.String recoveredValue7 = "M";
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sprxaea.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
      java.lang.StringBuilder recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue8));
      java.lang.String recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
      ((com.spire.presentation.packages.sprtfo)(this)).spr_u201D_ = recoveredValue10;
      ((com.spire.presentation.packages.sprtfo)(this)).spr_u2031_ = 0;
      return ((1 & 1) != 0);
   }
}
