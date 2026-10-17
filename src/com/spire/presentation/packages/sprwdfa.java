package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfja;
import com.spire.presentation.packages.sprgefa;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprqufa;
import com.spire.presentation.packages.sprsmfa;
import com.spire.presentation.packages.sprsnn;
public abstract class sprwdfa extends sprgefa {
   private boolean spr_u00AE_;
   private int[] spr_u00A9_;
   private final sprfja spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2020_ = -1;
   private int spr_u203C_;
   private static final int spr_u201D_ = 4095;
   private int spr_u2031_;

   public sprwdfa(sprfja sprfja, int i, int j) {
      super(i, j);
      if (sprfja == null) {
         throw new sprkyja(sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("LTHGKS~SABKR]N\\"));
      }

      this.spr_u2019_ = sprfja;
   }

   public sprfja spr_u2516__u2019__uFEFF__u2014_/* $VF was: spr┖’﻿— */() {
      return this.spr_u2019_;
   }

   public void spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(int i) {
      this.spr_u2444__u2019__uFEFF__u2014_/* $VF was: spr⑄’﻿— */(this.spr_u00A9_[this.spr_u2031_]);
   }

   public void spr_u2021__u2122__uFEFF__u2014_/* $VF was: spr‡™﻿— */() {
      this.spr_u215F__u2018__uFEFF__u2014_/* $VF was: spr⅟‘﻿— */(this.spr_uFE3C__u2019__uFEFF__u2014_/* $VF was: spr︼’﻿— */() + 1);
      this.spr_u00B6_ = 1 << this.spr_uFE3C__u2019__uFEFF__u2014_/* $VF was: spr︼’﻿— */();
      this.spr_u201C_ = this.spr_u00B6_ + 1;
      this.spr_u253C__u203B_/* $VF was: spr┼※ */();
      this.spr_u2524__u2018__uFEFF__u2014_/* $VF was: spr┤‘﻿— */();
      this.spr_u00AE_ = false;
   }

   public void spr_u2587__u2444_/* $VF was: spr▇⑄ */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja("values");
      }

      if (this.spr_u2020_ == -1) {
         throw new IllegalArgumentException(
            sprqufa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0013\u0016(/0\u0001/\u001e:\u001f,\u0003-)'\u000f:\u001c+\u00050\u0002e?+\r-\u0018\u001a\u0002<\u0003;\u00051\u000b\u007f\u0001:\u00187\u0003;L(\r,L1\u0003+L<\r3\u0000:\b\u007f\n6\u001e,\u0018q"
            )
         );
      }

      if (i > 0) {
         int j = 0;
         if (!this.spr_u00AE_) {
            this.spr_u2444__u2019__uFEFF__u2014_/* $VF was: spr⑄’﻿— */(this.spr_u2154__u2018__uFEFF__u2014_/* $VF was: spr⅔‘﻿— */());
            this.spr_u2031_ = (abyte[0] & 255) * this.spr_u201C_;
            j = 1;
            this.spr_u00AE_ = true;
         }

         for (int k1 = j; k1 < i; k1 = ++j) {
            int k = abyte[j] & 255;
            int l = this.spr_u2031_ + k + 1;
            int i1;
            if ((i1 = this.spr_u00A9_[l]) != 0) {
               this.spr_u2031_ = l + i1;
            } else {
               int j1 = this.spr_u203C_ - l;
               this.spr_u00A9_[l] = j1;
               this.spr_u00A9_[this.spr_u203C_] = this.spr_u252B__u2018__uFEFF__u2014_/* $VF was: spr┫‘﻿— */() + this.spr_u2020_++;
               this.spr_u203C_ = (this.spr_u00B6_ + this.spr_u2020_) * this.spr_u201C_;
               this.spr_u2444__u2019__uFEFF__u2014_/* $VF was: spr⑄’﻿— */(this.spr_u00A9_[this.spr_u2031_]);
               if (this.spr_u2020_ > this.spr_u2538__u2018__uFEFF__u2014_/* $VF was: spr┸‘﻿— */()) {
                  this.spr_u2501__u2019__uFEFF__u2014_/* $VF was: spr━’﻿— */();
               }

               if (this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */() == 12 && this.spr_u2020_ == this.spr_u2538__u2018__uFEFF__u2014_/* $VF was: spr┸‘﻿— */()) {
                  this.spr_u2444__u2019__uFEFF__u2014_/* $VF was: spr⑄’﻿— */(this.spr_u2154__u2018__uFEFF__u2014_/* $VF was: spr⅔‘﻿— */());
                  this.spr_u2026__u2019__uFEFF__u2014_/* $VF was: spr…’﻿— */();
                  this.spr_u253C__u203B_/* $VF was: spr┼※ */();
               }

               this.spr_u2031_ = k * this.spr_u201C_;
            }
         }
      }
   }

   public abstract void spr_u2444__u2019__uFEFF__u2014_/* $VF was: spr⑄’﻿— */(int i);

   private /* synthetic */ void spr_u253C__u203B_() {
        int n;
        if (this.spr_u00A9_ == null) {
            this.spr_u00A9_ = new int[4095 * this.spr_u201C_];
        } else {
            sprsmfa.spr_u2532__u201D__uFEFF__u2014_((int[])this.spr_u00A9_, (int)0, (int)this.spr_u00A9_.length);
        }
        int n2 = n = 0;
        while (n2 < this.spr_u00B6_) {
            sprwdfa sprwdfa2 = this;
            sprwdfa2.spr_u00A9_[sprwdfa2.spr_u201C_ * n] = n++;
            n2 = n;
        }
        this.spr_u2020_ = 0;
        this.spr_u203C_ = this.spr_u00B6_ * this.spr_u201C_;
    }

   public int spr_u2154__u2018__uFEFF__u2014_() {
      int recoveredValue0 = super.spr_u2154__u2018__uFEFF__u2014_();
      return (int)(recoveredValue0);
   }

   public int spr_u252B__u2018__uFEFF__u2014_() {
      int recoveredValue0 = super.spr_u252B__u2018__uFEFF__u2014_();
      return (int)(recoveredValue0);
   }

   public int spr_uFE3C__u2019__uFEFF__u2014_() {
      int recoveredValue0 = super.spr_uFE3C__u2019__uFEFF__u2014_();
      return (int)(recoveredValue0);
   }

   public int spr_u2157__u2018__uFEFF__u2014_() {
      int recoveredValue0 = super.spr_u2157__u2018__uFEFF__u2014_();
      return (int)(recoveredValue0);
   }

   public int spr_u2527__u2018__uFEFF__u2014_() {
      int recoveredValue0 = super.spr_u2527__u2018__uFEFF__u2014_();
      return (int)(recoveredValue0);
   }

}
