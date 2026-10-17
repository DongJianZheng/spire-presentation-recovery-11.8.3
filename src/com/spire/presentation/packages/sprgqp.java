package com.spire.presentation.packages;

import java.io.IOException;
import java.util.List;

public class sprgqp extends sprynp {
   public final java.util.List spr_u203C_;
   public final int spr_u201D_;
   public final sprxvp spr_u2031_;

   @Override
   public void spr_u2513__u2534_/* $VF was: spr┓┴ */() {
      boolean flag = sprxvp.spr_u257B__u2535_/* $VF was: spr╻┵ */(this.spr_u2031_).spr_u258C__u00AE_/* $VF was: spr▌® */(this.spr_u201D_, this.spr_u203C_);

      try {
         if (flag) {
            this.spr_u2031_.spr_u201D_.spr_u2581__u00A9_/* $VF was: spr▁© */(this.spr_u201D_, sprmrp.spr_uFEFF__u2014_);
            synchronized (this.spr_u2031_) {
               sprxvp.spr_u203B__u2534_/* $VF was: spr※┴ */(this.spr_u2031_).remove(this.spr_u201D_);
               return;
            }
         }
      } catch (IOException ioexception) {
      }
   }

   public sprgqp(sprxvp sprxvp, String s, Object[] aobject, int i, List list) {
      super(s, aobject);
      this.spr_u2031_ = sprxvp;
      this.spr_u201D_ = i;
      this.spr_u203C_ = list;
   }
}
