package com.spire.presentation.packages;

public abstract class sprxxga implements sprkq, sproq {
   private int spr_u2031_ = -1;

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      if (this.spr_u2031_ == -1) {
         sprxxga sprxxgax;
         sprxxga sprxxgax__local9_18 = sprxxgax = this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

         while (sprxxgax__local9_18.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
            sprxxgax__local9_18 = sprxxgax__local9_18;
         }

         this.spr_u2031_ = sprxxgax__local9_18.spr_u257A__u2518_/* $VF was: spr╺┘ */();
      }

      return this.spr_u2031_;
   }

   public abstract boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */();

   public abstract int spr_u257A__u2518_/* $VF was: spr╺┘ */();

   public abstract sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

   @Override
   public sprtca iterator() {
      sprgtga sprgtga = new sprgtga(null);
      sprgtga.spr_u203C_ = this;
      return sprgtga;
   }

   public abstract sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */();
}
