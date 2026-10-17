package com.spire.presentation.packages;

import java.io.IOException;
import java.util.List;

public class sprntp extends sprynp {
   public final boolean spr_u2026_;
   public final sprxvp spr_u203C_;
   public final int spr_u201D_;
   public final java.util.List spr_u2031_;

   public sprntp(sprxvp sprxvp, String s, Object[] aobject, int i, List list, boolean j) {
      super(s, aobject);
      this.spr_u203C_ = sprxvp;
      this.spr_u201D_ = i;
      this.spr_u2031_ = list;
      this.spr_u2026_ = (boolean)j;
   }

   @Override
   public void spr_u2513__u2534_/* $VF was: spr┓┴ */() {
      boolean flag = sprxvp.spr_u257B__u2535_/* $VF was: spr╻┵ */(this.spr_u203C_).spr_u3181__u00A9_/* $VF was: sprㆁ© */(this.spr_u201D_, this.spr_u2031_, this.spr_u2026_);

      try {
         if (flag) {
            this.spr_u203C_.spr_u201D_.spr_u2581__u00A9_/* $VF was: spr▁© */(this.spr_u201D_, sprmrp.spr_uFEFF__u2014_);
         }

         if (flag || this.spr_u2026_) {
            synchronized (this.spr_u203C_) {
               sprxvp.spr_u203B__u2534_/* $VF was: spr※┴ */(this.spr_u203C_).remove(this.spr_u201D_);
               return;
            }
         }
      } catch (IOException ioexception) {
      }
   }
}
