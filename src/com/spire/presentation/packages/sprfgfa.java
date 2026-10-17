package com.spire.presentation.packages;


import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfja;
import com.spire.presentation.packages.sprwdfa;
public class sprfgfa extends sprwdfa {
   private int spr_u2019_;
   private int spr_u00B6_ = 1;
   private int spr_u201C_;
   private final int spr_u2020_;
   private final byte[] spr_u2026_;
   private static final int spr_u203C_ = 255;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2505__u2018__uFEFF__u2014_/* $VF was: spr┅‘﻿— */(int i) {
      this.spr_u2026_[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 9);
      this.spr_u2516__u2019__uFEFF__u2014_/* $VF was: spr┖’﻿— */().spr_u251B__u2019_/* $VF was: spr┛’ */(this.spr_u2026_, i + 1);
   }

   @Override
   public void spr_u215A__u2018__uFEFF__u2014_/* $VF was: spr⅚‘﻿— */() {
      this.spr_u2019_ = (1 << this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */()) - 1;
      super.spr_u215A__u2018__uFEFF__u2014_/* $VF was: spr⅚‘﻿— */();
   }

   public sprfgfa(sprfja sprfja, int i, int j, int k) {
      super(sprfja, i, k);
      this.spr_u00B6_ = j;
      byte[] abyte = new byte[255 + this.spr_u00B6_];
      boolean flag = true;
      this.spr_u2026_ = abyte;
      this.spr_u201D_ = this.spr_u00B6_;
      this.spr_u2020_ = this.spr_u2026_.length;
      this.spr_u2019_ = (1 << this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */()) - 1;
   }

   public sprfgfa(sprfja sprfja, int i) {
      this(sprfja, i, 1, 0);
   }

   public void spr_u2339__u2018__uFEFF__u2014_/* $VF was: spr⌹‘﻿— */() {
      sprfja sprfja = this.spr_u2516__u2019__uFEFF__u2014_/* $VF was: spr┖’﻿— */();
      byte[] abyte = new byte[1];
      boolean flag = true;
      sprfja.spr_u251B__u2019_/* $VF was: spr┛’ */(abyte, 1);
   }

   @Override
   public void spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(int i) {
      super.spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(i);
      this.spr_u2444__u2019__uFEFF__u2014_/* $VF was: spr⑄’﻿— */(this.spr_u2157__u2018__uFEFF__u2014_/* $VF was: spr⅗‘﻿— */());
      sprfgfa sprfgfa;
      if (this.spr_u201D_ != this.spr_u00B6_) {
         if (this.spr_u201C_ != 0) {
            if (this.spr_u201D_ < this.spr_u2020_) {
               this.spr_u2026_[this.spr_u201D_++] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2031_ & 0xFF, 9);
               sprfgfa = this;
               this.spr_u2505__u2018__uFEFF__u2014_/* $VF was: spr┅‘﻿— */(this.spr_u201D_ - this.spr_u00B6_);
            } else {
               sprfgfa = this;
               this.spr_u2505__u2018__uFEFF__u2014_/* $VF was: spr┅‘﻿— */(this.spr_u201D_ - this.spr_u00B6_);
               this.spr_u00AE__u2019__uFEFF__u2014_/* $VF was: spr®’﻿— */();
            }
         } else {
            sprfgfa = this;
            this.spr_u2505__u2018__uFEFF__u2014_/* $VF was: spr┅‘﻿— */(this.spr_u201D_ - this.spr_u00B6_);
         }
      } else {
         if (this.spr_u201C_ != 0) {
            this.spr_u00AE__u2019__uFEFF__u2014_/* $VF was: spr®’﻿— */();
         }

         sprfgfa = this;
      }

      sprfgfa.spr_u2339__u2018__uFEFF__u2014_/* $VF was: spr⌹‘﻿— */();
      this.spr_u2516__u2019__uFEFF__u2014_/* $VF was: spr┖’﻿— */().spr_u2518__u2018_/* $VF was: spr┘‘ */(i);
   }

   @Override
   public void spr_u2444__u2019__uFEFF__u2014_/* $VF was: spr⑄’﻿— */(int i) {
      i &= this.spr_u2019_;
      this.spr_u2031_ = this.spr_u2031_ | i << this.spr_u201C_;
      sprfgfa sprfgfa = this;
      this.spr_u201C_ = this.spr_u201C_ + this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */();

      while (sprfgfa.spr_u201C_ >= 8) {
         if (this.spr_u201D_ < this.spr_u2020_) {
            this.spr_u2026_[this.spr_u201D_++] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2031_ & 0xFF, 9);
            sprfgfa = this;
            this.spr_u2031_ >>= 8;
            this.spr_u201C_ -= 8;
         } else {
            sprfgfa = this;
            this.spr_u2505__u2018__uFEFF__u2014_/* $VF was: spr┅‘﻿— */(this.spr_u201D_ - this.spr_u00B6_);
            this.spr_u201D_ = this.spr_u00B6_;
         }
      }
   }

   public byte[] spr_u222F__u2018__uFEFF__u2014_/* $VF was: spr∯‘﻿— */() {
      return this.spr_u2026_;
   }

   private /* synthetic */ void spr_u00AE__u2019__uFEFF__u2014_() {
        sprfgfa sprfgfa2;
        byte[] byArray;
        if (this.spr_u00B6_ > 0) {
            byArray = new byte[2];
            byArray[0] = 1;
            sprfgfa sprfgfa3 = this;
            sprfgfa2 = sprfgfa3;
            byArray[1] = spresca.spr_u2507__u2158_((Object)(sprfgfa3.spr_u2031_ & 0xFF), (int)9);
        } else {
            byte[] byArray2 = new byte[1];
            byArray = byArray2;
            sprfgfa sprfgfa4 = this;
            sprfgfa2 = sprfgfa4;
            byArray2[0] = spresca.spr_u2507__u2158_((Object)(sprfgfa4.spr_u2031_ & 0xFF), (int)9);
        }
        sprfgfa2.spr_u2516__u2019__uFEFF__u2014_().spr_u251B__u2019_(byArray, byArray.length);
    }
}
