package com.spire.presentation.packages;

public class sprwmga {
   private sprwvn spr_u203C_ = new sprwvn();
   private sprdtga spr_u201D_;
   private boolean spr_u2031_ = false;

   public void spr_u2551__u203B__uFEFF__u2014_/* $VF was: spr║※﻿— */(sprelga sprelga) {
      if (!Double.isNaN(sprelga.spr_u257A__u251F_/* $VF was: spr╺┟ */())) {
         this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprknga(sprelga, sprelga.spr_u257A__u251F_/* $VF was: spr╺┟ */()));
      } else {
         this.spr_u00A7__u203C__uFEFF__u2014_/* $VF was: spr§‼﻿— */(sprelga, sprelga.spr_u2512__u203C__uFEFF__u2014_/* $VF was: spr┒‼﻿— */());
      }
   }

   public sprelga spr_u25D0__u203C__uFEFF__u2014_/* $VF was: spr◐‼﻿— */(sprzzga sprzzga, sprhnga sprhnga) {
      if (!this.spr_u2031_) {
         this.spr_u203C_.spr_u2500__u222B_/* $VF was: spr─∫ */();
         this.spr_u203C_.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         this.spr_u2031_ = true;
      }

      int i;
      for (int j = i = 0; j < this.spr_u203C_.size(); j = ++i) {
         sprknga sprknga;
         if ((sprknga = (sprknga)this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u258A__u203B__uFEFF__u2014_/* $VF was: spr▊※﻿— */(sprzzga, sprhnga)) {
            return sprknga.spr_u2031_;
         }
      }

      return null;
   }

   public void spr_u00A7__u203C__uFEFF__u2014_/* $VF was: spr§‼﻿— */(sprelga sprelga, sprbtga sprbtga) {
      if (sprbtga instanceof sprdyga) {
         this.spr_u00A7__u203C__uFEFF__u2014_/* $VF was: spr§‼﻿— */(sprelga, ((sprdyga)sprbtga).spr_u2031_);
         this.spr_u00A7__u203C__uFEFF__u2014_/* $VF was: spr§‼﻿— */(sprelga, ((sprdyga)sprbtga).spr_u201D_);
      } else {
         this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprknga(sprelga, sprbtga));
      }
   }

   public sprwmga(sprdtga sprdtga) {
      if (sprdtga == null) {
         throw new spreica();
      }

      this.spr_u201D_ = sprdtga;
   }

   public sprdtga spr_u253A__uFE34_/* $VF was: spr┺︴ */() {
      return this.spr_u201D_;
   }
}
