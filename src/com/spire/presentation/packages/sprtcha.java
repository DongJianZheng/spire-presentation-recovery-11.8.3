package com.spire.presentation.packages;

public class sprtcha extends sprnaha {
   private sprwvn spr_u2031_;

   public sprtcha(sprnaha sprnaha) {
      super(sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */());
      sprnaha sprnahax = sprnaha;
      this.spr_u2031_ = new sprwvn();

      while (sprnahax.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         sprnahax = sprnaha;
         this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      }

      if (this.spr_u2031_.size() != 0) {
         sprzzga sprzzgax = (sprzzga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
         int j = 1;
         this.spr_u2031_.sort(sproaha.spr_u2031_);

         for (int i = 1; j < this.spr_u2031_.size(); j = ++i) {
            sprzzga sprzzgax__local22_21 = (sprzzga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
            if (sprzzgax__local22_21.spr_u2523__u06E9__uFEFF__u2014_/* $VF was: spr┣۩﻿— */(sprzzgax__local22_21)) {
               this.spr_u2031_.removeAt(i--);
            } else {
               sprzzgax__local22_21 = sprzzgax__local22_21;
            }
         }
      }
   }

   @Override
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprtcha(this);
   }

   @Override
   public sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      return this.spr_u257A__u2518_/* $VF was: spr╺┘ */() == 0 ? null : (sprzzga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u257A__u2518_/* $VF was: spr╺┘ */() - 1);
   }

   public sprtcha(sprtcha sprtcha) {
      super(sprtcha);
      this.spr_u2031_ = sprtcha.spr_u2031_;
      this.spr_u252A__u2508_/* $VF was: spr┪┈ */(sprtcha.spr_u257A__u2518_/* $VF was: spr╺┘ */());
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      return this.spr_u257A__u2518_/* $VF was: spr╺┘ */() < this.spr_u2031_.size();
   }
}
