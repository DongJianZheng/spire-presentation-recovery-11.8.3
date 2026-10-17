package com.spire.presentation.packages;

import java.util.Iterator;

public class sprcoaa implements sproq {
   public spragp spr_u201D_ = new spragp();
   public long spr_u2031_;

   public void spr_uFEFF__u2014__u2586_/* $VF was: spr﻿—▆ */(int i) {
      int a;
      if ((a = this.spr_u201D_.spr_u2591__u251F_/* $VF was: spr░┟ */(i)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(a);
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.size();
   }

   public void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
      this.spr_u2031_++;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u201D_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public sprqvaa spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprqvaa)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      ((sprqvaa)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i)).spr_u2031_ = null;
      this.spr_u201D_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201D_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprqvaa)a.next()).spr_u2031_ = null;
      }

      this.spr_u201D_.clear();
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public int spr_u232B__u3181_/* $VF was: spr⌫ㆁ */(sprqvaa sprqvaa) throws sprdwaa {
      if (sprqvaa.spr_u2031_ != null) {
         throw new sprdwaa(sprqega.spr_u2156__u201C_/* $VF was: spr⅖“ */("Whz.`)ump)ueflumm)azqm4}uk"));
      }

      sprcoaa sprcoaa;
      label17: {
         sprqvaa.spr_u2031_ = (sprwpaa)this;
         if (this.spr_u201D_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprqvaa.spr_u25A6_/* $VF was: spr▦ */())) {
            if (((sprqvaa)this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprqvaa.spr_u25A6_/* $VF was: spr▦ */())).spr_u2525__u2592_/* $VF was: spr┥▒ */() == sprssaa.spr_u2020_) {
               sprcoaa = this;
               this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprqvaa.spr_u25A6_/* $VF was: spr▦ */(), sprqvaa);
               break label17;
            }
         } else {
            this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprqvaa.spr_u25A6_/* $VF was: spr▦ */(), sprqvaa);
         }

         sprcoaa = this;
      }

      sprcoaa.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      return this.spr_u201D_.spr_u2591__u251F_/* $VF was: spr░┟ */(sprqvaa.spr_u25A6_/* $VF was: spr▦ */());
   }
}
