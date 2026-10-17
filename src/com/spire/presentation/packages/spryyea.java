package com.spire.presentation.packages;

public class spryyea extends sprztea implements sprpsa {
   private final spreen spr_u00AE_;
   private sprorfa spr_u00A9_;
   private int spr_u2019_;
   private byte[] spr_u00B6_;
   private final sprhvea spr_u201C_;
   private final long[] spr_u2018_;
   private final long[] spr_u2020_;
   private int spr_u2026_;
   private final int spr_u2031_;

   public int spr_u2109__u00AE__uFEFF__u2014_/* $VF was: spr℉®﻿— */() {
      return this.spr_u2557__u2122__uFEFF__u2014_/* $VF was: spr╗™﻿— */(this.spr_u201C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u2019_));
   }

   public spryyea(spreen spreen, sprxhea sprxhea, int i, int j, int k) {
      this.spr_u00AE_ = spreen;
      this.spr_u2031_ = sprxhea.spr_u2556__u00A9__uFEFF__u2014_/* $VF was: spr╖©﻿— */();
      this.spr_u201C_ = new sprhvea(i, j, k);
      this.spr_u2018_ = sprxhea.spr_u201C__u00AE__uFEFF__u2014_/* $VF was: spr“®﻿— */();
      this.spr_u2020_ = sprxhea.spr_u253D__u00A9__uFEFF__u2014_/* $VF was: spr┽©﻿— */();
   }

   public int spr_u201C__u00A7__uFEFF__u2014_/* $VF was: spr“§﻿— */() {
      return this.spr_u2019_;
   }

   @Override
   public sprhtfa spr_u2326__u2019_/* $VF was: spr⌦’ */() {
      sprhtfa sprhtfa;
      if ((sprhtfa = this.spr_u00A9_.spr_u21C6__u201C__uFEFF__u2014_/* $VF was: spr⇆“﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u2031_ == 0) {
         this.spr_u00B6_ = sprhtfa.spr_u2026_;
         this.spr_u2026_ = sprhtfa.spr_u203C_;
         if (this.spr_u2031_ == 2) {
            sprrtea.spr_u2120__u2122__uFEFF__u2014_/* $VF was: spr℠™﻿— */(sprhtfa.spr_u2026_, 0, sprhtfa.spr_u203C_);
            return sprhtfa;
         }
      } else {
         this.spr_u00B6_ = null;
         this.spr_u2026_ = 0;
      }

      return sprhtfa;
   }

   public sprdyea spr_u25CD__u2122__uFEFF__u2014_/* $VF was: spr◍™﻿— */(int i, boolean j) {
      int k = 0;
      int l = 0;
      String s = null;
      boolean flag = true;
      spryyea spryyea = this;

      while (true) {
         if (spryyea.spr_u203C_ >= i) {
            
            break;
         }

         if (this.spr_u201D_ >= this.spr_u2026_) {
            sprhtfa sprhtfax;
            sprhtfa sprhtfax__local63_21 = sprhtfax = this.spr_u00A9_.spr_u21C6__u201C__uFEFF__u2014_/* $VF was: spr⇆“﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
            l = sprhtfax__local63_21.spr_u2031_;
            if (sprhtfax__local63_21.spr_u2031_ != 0) {
               if (sprhtfax__local63_21.spr_u2031_ == 1 && this.spr_u203C_ != 0) {
                  this.spr_u203C_ = i;
                  k = (int)(super.spr_u2031_ & 4294967295L);
                  l = 0;
               }

               s = sprhtfax__local63_21.spr_u201D_;
               flag = false;
               break;
            }

            this.spr_u00B6_ = sprhtfax__local63_21.spr_u2026_;
            this.spr_u2026_ = sprhtfax__local63_21.spr_u203C_;
            this.spr_u201D_ = 0;
            if (this.spr_u2031_ == 1) {
               sprrtea.spr_u2120__u2122__uFEFF__u2014_/* $VF was: spr℠™﻿— */(this.spr_u00B6_, 0, this.spr_u2026_);
            }
         }

         super.spr_u2031_ = (super.spr_u2031_ & 4294967295L | (this.spr_u00B6_[this.spr_u201D_++] & 0xFF & 4294967295L) << (this.spr_u203C_ & 31) & 4294967295L) & 4294967295L;
         spryyea = this;
         this.spr_u203C_ += 8;
      }

      if (flag) {
         k = (int)(super.spr_u2031_ & 4294967295L);
         if (j) {
            k &= (1 << i) - 1;
         }
      }

      sprdyea sprdyea = new sprdyea();
      sprdyea.spr_u201D_ = s;
      sprdyea.spr_u2026_ = k;
      sprdyea.spr_u203C_ = l;
      return sprdyea;
   }

   public int spr_u2557__u2122__uFEFF__u2014_/* $VF was: spr╗™﻿— */(int i) {
      int j = 0;
      if (i > 0) {
         j = this.spr_u201C_.spr_u2521__u2122__uFEFF__u2014_/* $VF was: spr┡™﻿— */(i);
      }

      if (++j >= this.spr_u201C_.spr_u2554__u2122__uFEFF__u2014_/* $VF was: spr╔™﻿— */()) {
         j--;
      }

      return this.spr_u201C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j);
   }

   public int spr_u2579__u2122__uFEFF__u2014_/* $VF was: spr╹™﻿— */(int i) {
      spryyea spryyea;
      if (i > 0) {
         spryyea = this;
         this.spr_u2019_ = this.spr_u201C_.spr_u2521__u2122__uFEFF__u2014_/* $VF was: spr┡™﻿— */(i);
      } else {
         spryyea = this;
         this.spr_u2019_ = 0;
      }

      spryyea.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      return this.spr_u201C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u2019_);
   }

   private void spr_u250A__u2018_() {
      long[] recoveredValue0 = this.spr_u2018_;
      int recoveredValue1 = this.spr_u2019_;
      long recoveredValue2 = recoveredValue0[recoveredValue1];
      long recoveredValue3 = recoveredValue2;
      long[] recoveredValue4 = this.spr_u2020_;
      int recoveredValue5 = this.spr_u2019_;
      long recoveredValue6 = recoveredValue4[recoveredValue5];
      long recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprorfa recoveredValue12 = new com.spire.presentation.packages.sprorfa((com.spire.presentation.packages.spreen)((this.spr_u00AE_)), (long)(((recoveredValue3 & 4294967295L))), (long)(((recoveredValue7 & 4294967295L))));
      this.spr_u00A9_ = recoveredValue12;
      ((com.spire.presentation.packages.spryyea)(this)).spr_u250F__u2541_();
      this.spr_u00B6_ = null;
      this.spr_u2026_ = 0;
      return;
   }

   public void spr_u251F__u2122__uFEFF__u2014_() {
      super.spr_u251F__u2122__uFEFF__u2014_();
      return;
   }

   public int spr_u232C__u00A7__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = super.spr_u232C__u00A7__uFEFF__u2014_((int)(arg0));
      return (int)(recoveredValue0);
   }

   public void spr_u2109__u2122__uFEFF__u2014_(int arg0) {
      super.spr_u2109__u2122__uFEFF__u2014_((int)(arg0));
      return;
   }

}
