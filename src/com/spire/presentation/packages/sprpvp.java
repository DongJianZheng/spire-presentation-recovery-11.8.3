package com.spire.presentation.packages;

public class sprpvp extends sprynp {
   public final int spr_u203C_;
   public final sprxvp spr_u201D_;
   public final sprmrp spr_u2031_;

   @Override
   public void spr_u2513__u2534_/* $VF was: spr┓┴ */() {
      sprxvp.spr_u257B__u2535_/* $VF was: spr╻┵ */(this.spr_u201D_).spr_uFE3B__u00AE_/* $VF was: spr︻® */(this.spr_u203C_, this.spr_u2031_);
      synchronized (this.spr_u201D_) {
         sprxvp.spr_u203B__u2534_/* $VF was: spr※┴ */(this.spr_u201D_).remove(this.spr_u203C_);
      }
   }

   public sprpvp(sprxvp sprxvp, String s, Object[] aobject, int i, sprmrp sprmrp) {
      super(s, aobject);
      this.spr_u201D_ = sprxvp;
      this.spr_u203C_ = i;
      this.spr_u2031_ = sprmrp;
   }
}
