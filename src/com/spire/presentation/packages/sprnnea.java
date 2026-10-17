package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcrfa;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprxoea;
public class sprnnea extends sprxoea {
   private final int spr_u2021_;
   private sprcrfa spr_u2022_ = new sprcrfa();
   private int spr_u00AE_;
   private final int spr_u00A9_;
   private int spr_u2019_;
   private final int spr_u00B6_;
   private int[] spr_u201C_;
   private final int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u2031_;

   public boolean spr_u2026__u2122__uFEFF__u2014_/* $VF was: spr…™﻿— */() {
      return this.spr_u2020_ < this.spr_u201C_.length;
   }

   public boolean spr_u2042__u00A7__uFEFF__u2014_/* $VF was: spr⁂§﻿— */() {
      return this.spr_u2026_ == 0;
   }

   public void spr_u258A__u2122__uFEFF__u2014_/* $VF was: spr▊™﻿— */(int[] aint, sprcrfa sprcrfa) {
      this.spr_u201C_ = aint;
      sprcrfa.spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u2022_);
      this.spr_u2020_ = 0;
      this.spr_u3020__u00AE__uFEFF__u2014_/* $VF was: spr〠®﻿— */();
      if (this.spr_u2031_ == sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */() && this.spr_u2026_ > sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */()) {
         int i = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
         int j = 0;
         int k = 0;
         int l = this.spr_u201C_.length - this.spr_u2020_;
         int i1 = 0;

         int j1;
         for (int i3 = j1 = 0; i3 < ((sprxoea)this).spr_u2020_.length; i3 = ++j1) {
            int k1 = super.spr_u2020_[j1];
            int l1 = k + k1;
            if (k1 > 0 && l1 > i) {
               int i2 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(l1 - i, l);
               int j2 = super.spr_u2026_[j];

               int k2;
               for (int l2 = k2 = 0; l2 < i2; l2 = k2) {
                  int[] aint1 = this.spr_u201C_;
                  int j3 = this.spr_u2020_++;
                  k2++;
                  aint1[j3] = j2;
               }

               if ((l -= i2) <= 0) {
                  return;
               }

               i = l1;
            }

            if (++j == 2) {
               j = 0;
            }

            k = l1;
            if ((i1 += k1) == this.spr_u2026_) {
               return;
            }
         }
      }
   }

   public void spr_u2328__u2122__uFEFF__u2014_/* $VF was: spr⌨™﻿— */(int i, int j) {
      super.spr_u2020_[this.spr_u203C_] = super.spr_u2020_[this.spr_u203C_] + (this.spr_u00A9_ - this.spr_u2026_);
      this.spr_u00AE_ = j;
      this.spr_u2019_ = i;
      this.spr_u3020__u00AE__uFEFF__u2014_/* $VF was: spr〠®﻿— */();
   }

   public sprnnea(sprcrfa sprcrfa, int i, int j, boolean k) {
      super(i, (boolean)k);
      this.spr_u00A9_ = i;
      this.spr_u00B6_ = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
      this.spr_u2018_ = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      this.spr_u2021_ = sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */();
      this.spr_u2031_ = j;
      this.spr_u00AE_ = super.spr_u2026_[0];
   }

   public int spr_u252F__u2122__uFEFF__u2014_/* $VF was: spr┯™﻿— */() {
      return this.spr_u2031_;
   }

   public boolean spr_u21A0__u2507_/* $VF was: spr↠┇ */() {
      return this.spr_u2026_ >= this.spr_u00A9_;
   }

   public void spr_u2506__u2122__uFEFF__u2014_/* $VF was: spr┆™﻿— */() {
      this.spr_u2031_++;
      this.spr_u2026_ = 0;
      this.spr_u201D_ = 0;
      int[] aint = new int[((sprxoea)this).spr_u2020_.length];
      boolean flag = true;
      super.spr_u2020_ = aint;
      this.spr_u203C_ = 0;
   }

   public void spr_u2446__u2122__uFEFF__u2014_/* $VF was: spr⑆™﻿— */(int i) {
      super.spr_u2020_[this.spr_u203C_] = super.spr_u2020_[this.spr_u203C_] + sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(i, this.spr_u00A9_ - this.spr_u2026_);
      if (i > 0) {
         if (this.spr_u2031_ >= this.spr_u00B6_) {
            int k;
            int j = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(k = i + this.spr_u2026_, this.spr_u2021_) - sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(this.spr_u2026_, this.spr_u2018_);
            if ((j = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u201C_.length - this.spr_u2020_, j)) > 0) {
               sprnnea sprnnea = this;
               int l = super.spr_u2026_[this.spr_u201D_];

               for (int i1 = this.spr_u2020_ + j; sprnnea.spr_u2020_ < i1; this.spr_u2020_++) {
                  sprnnea = this;
                  this.spr_u201C_[this.spr_u2020_] = l;
               }
            }
         }

         this.spr_u2026_ += i;
      }
   }

   private /* synthetic */ void spr_u3020__u00AE__uFEFF__u2014_() {
        sprnnea sprnnea2 = this;
        if (sprnnea2.spr_u2031_ < sprnnea2.spr_u2019_) {
            int n;
            sprnnea sprnnea3 = this;
            int n2 = sprnnea3.spr_u2022_.spr_u250E__u250A_();
            sprnnea sprnnea4 = this;
            int n3 = sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)((sprnnea3.spr_u2019_ - n2) * (sprnnea4.spr_u2021_ - sprnnea4.spr_u2018_) - this.spr_u2020_), (int)(this.spr_u201C_.length - this.spr_u2020_));
            int n4 = n = 0;
            while (n4 < n3) {
                this.spr_u201C_[this.spr_u2020_++] = this.spr_u00AE_;
                n4 = ++n;
            }
            sprnnea sprnnea5 = this;
            sprnnea sprnnea6 = this;
            sprnnea5.spr_u2031_ = sprnnea5.spr_u2020_ / (sprnnea6.spr_u2021_ - this.spr_u2018_) + n2;
            sprnnea sprnnea7 = this;
            sprnnea5.spr_u2026_ = sprnnea6.spr_u2020_ % (sprnnea7.spr_u2021_ - sprnnea7.spr_u2018_) + this.spr_u2022_.spr_u2580__u2509_();
            if (sprnnea5.spr_u2026_ == 0) {
                sprnnea sprnnea8 = this;
                if (sprnnea8.spr_u2019_ == sprnnea8.spr_u2031_) {
                    sprnnea sprnnea9 = this;
                    --sprnnea9.spr_u2031_;
                    sprnnea9.spr_u2026_ = sprnnea9.spr_u00A9_;
                    sprnnea9.spr_u00AE_ = ((sprxoea)sprnnea9).spr_u2026_[0];
                }
            }
        }
    }
}
