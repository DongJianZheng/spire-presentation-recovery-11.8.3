package com.spire.presentation.packages;

public class sprviha extends sprbtga {
   private boolean spr_u2026_;
   private sprdlha spr_u203C_;
   private sprpkha spr_u201D_;
   private sprviha spr_u2031_;

   public sprviha spr_u2553__u21A1__uFEFF__u2014_/* $VF was: spr╓↡﻿— */() {
      sprviha sprvihax;
      sprviha sprvihax__local11_15 = sprvihax = this;

      while (sprvihax__local11_15.spr_u2031_ != null) {
         sprvihax__local11_15 = sprvihax__local11_15 = sprvihax__local11_15.spr_u2031_;
      }

      return sprvihax__local11_15;
   }

   public sprviha(sprpkha sprpkha) {
      this.spr_u201D_ = sprpkha;
   }

   public void spr_u25A1__u21A1__uFEFF__u2014_/* $VF was: spr□↡﻿— */(sprbtga sprbtga, boolean i) {
      sprviha sprviha;
      (sprviha = this.spr_u2553__u21A1__uFEFF__u2014_/* $VF was: spr╓↡﻿— */()).spr_u2031_ = (sprviha)sprbtga;
      sprviha.spr_u2026_ = (boolean)i;
   }

   public sprviha(sprdlha sprdlha) {
      super();
      sprdlha sprdlhax = sprdlha;
      this.spr_u203C_ = sprdlha;

      while (!(sprdlhax.spr_u2031_ instanceof sprpkha)) {
         sprdlhax = sprdlha = (sprdlha)sprdlha.spr_u2031_;
      }

      this.spr_u201D_ = (sprpkha)sprdlha.spr_u2031_;
   }

   @Override
   public boolean spr_u00B6__u21A0__uFEFF__u2014_/* $VF was: spr¶↠﻿— */(sprzzga sprzzga, sprwrga sprwrga) {
      if (!this.spr_u201D_.spr_u2518__u21A1__uFEFF__u2014_/* $VF was: spr┘↡﻿— */(sprwrga, sprzzga)) {
         return false;
      }

      if (!(this.spr_u201D_ instanceof sprbhha)
         || ((sprbhha)this.spr_u201D_).spr_u2031_ != 9
         || sprzzga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 0 && sprzzga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 2) {
         if (this.spr_u203C_ == null && this.spr_u2031_ == null) {
            return true;
         }

         sprviha sprviha;
         label59: {
            if (this.spr_u2031_ != null) {
               sprzzga sprzzgax = ((sprvqga)sprwrga).spr_u258B__u203C__uFEFF__u2014_/* $VF was: spr▋‼﻿— */(this, sprzzga);
               if (this.spr_u2026_) {
                  while (sprzzgax.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */()) {
                     if (this.spr_u2031_.spr_u00B6__u21A0__uFEFF__u2014_/* $VF was: spr¶↠﻿— */(sprzzgax, sprwrga)) {
                        sprviha = this;
                        break label59;
                     }
                  }

                  return false;
               }

               sprzzgax.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
               if (!this.spr_u2031_.spr_u00B6__u21A0__uFEFF__u2014_/* $VF was: spr¶↠﻿— */(sprzzgax, sprwrga)) {
                  return false;
               }
            }

            sprviha = this;
         }

         if (sprviha.spr_u203C_ == null) {
            return true;
         }

         if (!this.spr_u203C_.spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */() && !(this.spr_u203C_.spr_u2031_ instanceof sprdlha)) {
            return this.spr_u203C_.spr_u201D_.spr_u250E__u203C__uFEFF__u2014_/* $VF was: spr┎‼﻿— */(new sprpvga(sprzzga, sprwrga));
         }

         sprzzga sprzzgax;
         (sprzzgax = ((sprvqga)sprwrga).spr_u258B__u203C__uFEFF__u2014_/* $VF was: spr▋‼﻿— */(this, sprzzga)).spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
         sprnaha sprnaha = this.spr_u203C_.spr_u2589__u203B__uFEFF__u2014_/* $VF was: spr▉※﻿— */(new sprpvga(sprzzgax, sprwrga));

         while (sprnaha.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
            if (sprzzga.spr_u2523__u06E9__uFEFF__u2014_/* $VF was: spr┣۩﻿— */(sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */())) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public int spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() {
      return this.spr_u201D_.spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */();
   }

   @Override
   public String toString() {
      String s = "";
      if (this.spr_u2031_ != null) {
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = this.spr_u2031_.toString();
         astring[1] = this.spr_u2026_ ? spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u0000") : "/";
         s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
      }

      return this.spr_u203C_ != null
         ? sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, this.spr_u203C_.toString())
         : sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, this.spr_u201D_.toString());
   }

   @Override
   public double spr_uFE3C__u21A0__uFEFF__u2014_/* $VF was: spr︼↠﻿— */() {
      if (this.spr_u2031_ == null && this.spr_u203C_ == null) {
         sprgjha sprgjha = this.spr_u201D_ instanceof sprgjha ? (sprgjha)this.spr_u201D_ : null;
         if (sprgjha == null) {
            return -0.5;
         } else {
            return !"*".equals(sprgjha.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
                  && sprgjha.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().length() != 0
               ? 0.0
               : -0.25;
         }
      } else {
         return 0.5;
      }
   }
}
