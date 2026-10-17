package com.spire.presentation.packages;


import com.spire.presentation.packages.spraxda;
import com.spire.presentation.packages.sprmhda;
import com.spire.presentation.packages.sprplda;
import com.spire.presentation.packages.sprprda;
import com.spire.presentation.packages.sprpyda;
import com.spire.presentation.packages.sprraia;
import java.util.Iterator;

public class sprpbea {
   private sprpyda spr_u2020_;
   private sprpyda spr_u2026_;
   private spraxda spr_u203C_;
   private int spr_u201D_;
   private sprpyda spr_u2031_ = new sprpyda();

   public sprpbea(sprpyda sprpyda) {
      this();
      this.spr_u2020_ = new sprpyda();
      this.spr_u2020_.spr_u252C__u215E_/* $VF was: spr┬⅞ */(sprpyda);
   }

   public sprpyda spr_u21A1__u21C6_/* $VF was: spr↡⇆ */() {
      return this.spr_u2020_;
   }

   public sprpbea() {
   }

   public void spr_u2503__u215D_/* $VF was: spr┃⅝ */(spraxda spraxda) {
      this.spr_u2031_.spr_u2594__u215C_/* $VF was: spr▔⅜ */(spraxda);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = 0;
      this.spr_u2026_ = null;
      this.spr_u2031_.clear();
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.clear();
      }
   }

   public void spr_u222E__u215D_/* $VF was: spr∮⅝ */(sprpyda sprpyda) {
      this.spr_u2031_.spr_u252C__u215E_/* $VF was: spr┬⅞ */(sprpyda);
   }

   public int spr_u2591__u201D_/* $VF was: spr░” */() {
      return this.spr_u201D_;
   }

   public boolean spr_u00B6__u215E_/* $VF was: spr¶⅞ */(spraxda spraxda) {
      int l;
      this.spr_u201D_ = 0;
      sprpbea sprpbea;
      if (this.spr_u2020_ == null) {
         spraxda spraxdax = spraxda;
         this.spr_u2020_ = new sprpyda();
         spraxda spraxdaxx = spraxda;
         spraxda spraxdaxxx = spraxda;

         while (spraxdax != null && !spraxdaxx.spr_u215B__u215E_/* $VF was: spr⅛⅞ */()) {
            spraxdaxxx = spraxdaxx;
            this.spr_u2020_.spr_u2594__u215C_/* $VF was: spr▔⅜ */(spraxdaxx);
            spraxdaxx = this.spr_uFE34__u215D_/* $VF was: spr︴⅝ */(spraxdaxx);
            spraxdax = spraxdaxx;
         }

         sprpbea = this;
         this.spr_u203C_ = this.spr_u00B6__u215D_/* $VF was: spr¶⅝ */(spraxdaxxx);
      } else {
         int i;
         if ((i = this.spr_u2020_.size()) <= 0) {
            this.spr_u203C_ = this.spr_u00B6__u215D_/* $VF was: spr¶⅝ */(spraxda);
         } else if (this.spr_u258C__u215C_/* $VF was: spr▌⅜ */(spraxda, this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0))) {
            int j;
            int k = j = 1;

            while (true) {
               if (k >= i) {
                  l = j;
                  break;
               }

               if (!this.spr_u258C__u215C_/* $VF was: spr▌⅜ */(this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j - 1), this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j))) {
                  l = j;
                  break;
               }

               k = ++j;
            }

            if (l == i) {
               this.spr_u203C_ = this.spr_u00B6__u215D_/* $VF was: spr¶⅝ */(this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i - 1));
            }
         }

         sprpbea = this;
      }

      if (sprpbea.spr_u2020_ != null && this.spr_u201D_ == 0) {
         for (Object __recoveredObject102 : this.spr_u2020_) { spraxda spraxdax = (spraxda)__recoveredObject102;
            if (!this.spr_u2539__u215D_/* $VF was: spr┹⅝ */(spraxdax)) {
               return false;
            }
         }

         if (!this.spr_u2539__u215D_/* $VF was: spr┹⅝ */(spraxda)) {
            if (this.spr_u201D_ == 2) {
               this.spr_u201D_ = 1;
            }

            return false;
         }

         if (this.spr_u203C_ != null && !this.spr_u2539__u215D_/* $VF was: spr┹⅝ */(this.spr_u203C_)) {
            return false;
         }
      }

      return this.spr_u201D_ == 0;
   }

   public sprpyda spr_u252B__u2440_/* $VF was: spr┫⑀ */() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new sprpyda();
         this.spr_u2026_.spr_u252C__u215E_/* $VF was: spr┬⅞ */(sprprda.spr_u25A5__u215D_/* $VF was: spr▥⅝ */());
         return this.spr_u2026_;
      } else {
         return this.spr_u2026_;
      }
   }

   public void spr_u2514__u215D_/* $VF was: spr└⅝ */(sprpyda sprpyda) {
      this.spr_u2026_ = sprpyda;
   }

   public spraxda spr_u2021__u215E_/* $VF was: spr‡⅞ */(String s) {
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         spraxda spraxda;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((spraxda = (spraxda)iterator.next()).spr_u2594__u215E_/* $VF was: spr▔⅞ */(), s)) {
            return spraxda;
         }
      }

      return null;
   }

   public spraxda spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return this.spr_u203C_;
   }

   private spraxda spr_u00B6__u215D_(spraxda arg0) {
      if (arg0 == null) {
         this.spr_u201D_ = 65536;
         return null;
      } else if (this.spr_u25A9__u215D_(arg0)) {
         return arg0;
      } else {
         for (Object __recoveredObject162 : this.spr_u252B__u2440_()) { spraxda var3 = (spraxda)__recoveredObject162;
            if (this.spr_u258C__u215C_(arg0, var3)) {
               return var3;
            }
         }

         if (arg0.spr_u215B__u215E_()) {
            this.spr_u201D_ = 32;
            return arg0;
         } else {
            this.spr_u201D_ = 65536;
            return null;
         }
      }
   }

   private boolean spr_u2539__u215D_(spraxda arg0) {
      if (!arg0.spr_u2243__u215D_()) {
         this.spr_u201D_ = 2;
         return false;
      } else {
         return true;
      }
   }

   private boolean spr_u258C__u215C_(spraxda arg0, spraxda arg1) {
      if (!sprraia.spr_u222B__u222B__uFEFF__u2014_(arg0.spr_u2594__u215E_(), arg1.spr_u252D__u215E_())) {
         return false;
      } else {
         if (arg1.spr_u201D_() > 2 && !this.spr_u25A9__u215D_(arg1)) {
            sprplda var3;
            if ((var3 = arg1.spr_u25A1__u201D_().spr_u2243__u253B_("2.5.29.19")) != null) {
               if (!(new sprmhda(var3)).spr_u25A6__u215C_()) {
                  this.spr_u201D_ = 1024;
               }
            } else {
               this.spr_u201D_ = 1024;
            }
         }

         if (!arg0.spr_u251A__u215D_(arg1.spr_u244A__u215F_())) {
            this.spr_u201D_ = 8;
            return false;
         } else {
            return true;
         }
      }
   }

   private /* synthetic */ boolean spr_u25A9__u215D_(spraxda arg0) {
        return this.spr_u252B__u2440_().spr_u25A9__u215E_(arg0);
    }

   private com.spire.presentation.packages.spraxda spr_uFE34__u215D_(com.spire.presentation.packages.spraxda arg0) {
      com.spire.presentation.packages.sprpyda recoveredValue0 = ((com.spire.presentation.packages.sprpbea)(this)).spr_u2031_;
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.spraxda)(null);
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.spraxda recoveredValue6 = (com.spire.presentation.packages.spraxda)(recoveredValue5);
            com.spire.presentation.packages.spraxda recoveredValue7 = recoveredValue6;
            boolean recoveredValue8 = this.spr_u258C__u215C_((com.spire.presentation.packages.spraxda)(arg0), (com.spire.presentation.packages.spraxda)(recoveredValue7));
            if ((recoveredValue8 ? 1 : 0) == 0) {
               continue looprecoveredValue3;
            } else {
               return (com.spire.presentation.packages.spraxda)(recoveredValue7);
            }
         }
      }
   }
}
