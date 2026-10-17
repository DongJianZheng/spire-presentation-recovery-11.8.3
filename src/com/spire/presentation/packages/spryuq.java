package com.spire.presentation.packages;

import java.util.Iterator;

public class spryuq extends sprisq {
   public void spr_u2588__u252D_/* $VF was: spr█┭ */(sprpga sprpga) {
      this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprpga);
   }

   public boolean spr_u25A7__u252C_/* $VF was: spr▧┬ */(Class oclass) {
      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         if (((sprpga)iterator.next()).getClass() == oclass) {
            return true;
         }
      }

      return false;
   }

   public sprpga spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprpga)this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }
}
