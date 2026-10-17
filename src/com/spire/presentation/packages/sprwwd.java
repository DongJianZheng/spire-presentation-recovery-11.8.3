package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprwwd implements sprmn {
   private int spr_u203C_;
   private boolean spr_u201D_;
   private sprwge spr_u2031_;

   public sprwwd() {
      this(true);
   }

   public sprwwd(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprwwd sprwwdx;
      sprwwd sprwwdx__local21_14 = sprwwdx = (sprwwd)sprrj;
      this.spr_u201D_ = sprwwdx__local21_14.spr_u201D_;
      this.spr_u2031_ = sprwwdx__local21_14.spr_u2031_;
      this.spr_u203C_ = sprwwdx__local21_14.spr_u203C_;
   }

   @Override
   public void spr_u322F__u20E0_/* $VF was: spr㈯⃠ */(sprcud sprcud, sprcyd sprcyd) throws sprrrd {
      if (this.spr_u203C_ < 0) {
         throw new sprrrd(sprboc.spr_u2156__u201C_/* $VF was: spr⅖“ */("~[OS_ySTONN[UTHI\u001cJ]NT\u001aP_R]HR\u001c_DYY_X_X"));
      }

      sprwwd sprwwd;
      label35: {
         sprcud.spr_u246B__u21A0_/* $VF was: spr⑫↠ */(sprtie.spr_u2013_);
         sprwge sprwge;
         if ((sprwge = com.spire.presentation.packages.sprwge.spr_u2521__u201C_/* $VF was: spr┡“ */(sprcyd.spr_u25A1__u201D_/* $VF was: spr□” */())) != null) {
            if (this.spr_u2031_ != null) {
               BigInteger biginteger;
               int i;
               if (sprwge.spr_u2578__u21C7_/* $VF was: spr╸⇇ */() && (biginteger = sprwge.spr_u2524__u21C6_/* $VF was: spr┤⇆ */()) != null && (i = biginteger.intValue()) < this.spr_u203C_) {
                  this.spr_u203C_ = i;
                  this.spr_u2031_ = sprwge;
               }
            } else {
               this.spr_u2031_ = sprwge;
               if (sprwge.spr_u2578__u21C7_/* $VF was: spr╸⇇ */()) {
                  sprwwd = this;
                  this.spr_u203C_ = sprwge.spr_u2524__u21C6_/* $VF was: spr┤⇆ */().intValue();
                  break label35;
               }
            }
         } else if (this.spr_u2031_ != null) {
            this.spr_u203C_--;
         }

         sprwwd = this;
      }

      if (sprwwd.spr_u201D_ && this.spr_u2031_ == null) {
         throw new sprrrd(sprsod.spr_u2156__u201C_/* $VF was: spr⅖“ */("@;q3a\u0019m4q.p;k4v)\"4m.\"*p?q?l.\"3lzr;v2"));
      }
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      sprwwd sprwwd = new sprwwd(this.spr_u201D_);
      sprwwd.spr_u2031_ = this.spr_u2031_;
      sprwwd.spr_u203C_ = this.spr_u203C_;
      return sprwwd;
   }
}
