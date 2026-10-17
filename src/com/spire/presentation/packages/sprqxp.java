package com.spire.presentation.packages;

import java.io.IOException;

public class sprqxp extends sprynp {
   public final sprxvp spr_u2020_;
   public final sprhrp spr_u2026_;
   public final int spr_u203C_;
   public final int spr_u201D_;
   public final boolean spr_u2031_;

   public sprqxp(sprxvp sprxvp, String s, Object[] aobject, int i, sprhrp sprhrp, int j, boolean k) {
      super(s, aobject);
      this.spr_u2020_ = sprxvp;
      this.spr_u203C_ = i;
      this.spr_u2026_ = sprhrp;
      this.spr_u201D_ = j;
      this.spr_u2031_ = (boolean)k;
   }

   @Override
   public void spr_u2513__u2534_/* $VF was: spr┓┴ */() {
      try {
         boolean flag;
         if (flag = sprxvp.spr_u257B__u2535_/* $VF was: spr╻┵ */(this.spr_u2020_).spr_u251F__u00AE_/* $VF was: spr┟® */(this.spr_u203C_, this.spr_u2026_, this.spr_u201D_, this.spr_u2031_)) {
            this.spr_u2020_.spr_u201D_.spr_u2581__u00A9_/* $VF was: spr▁© */(this.spr_u203C_, sprmrp.spr_uFEFF__u2014_);
         }

         if (flag || this.spr_u2031_) {
            synchronized (this.spr_u2020_) {
               sprxvp.spr_u203B__u2534_/* $VF was: spr※┴ */(this.spr_u2020_).remove(this.spr_u203C_);
               return;
            }
         }
      } catch (IOException ioexception) {
      }
   }
}
