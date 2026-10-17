package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class spruto extends sproyo {
   private int spr_u201D_;
   private sprzhp spr_u2031_;

   @Override
   public void spr_u2158__u2525_/* $VF was: spr⅘┥ */(sprvrx sprvrx) {
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2546__u2525_/* $VF was: spr╆┥ */().iterator();

      while (iterator1.hasNext()) {
         int i = (Integer)iterator.next();
         iterator1 = iterator;
         sprvrx.add((i & 65535) + (this.spr_u00A9__u251E_/* $VF was: spr©┞ */() & 65535));
      }
   }

   public sprzhp spr_u251C__u251E_/* $VF was: spr├┞ */() {
      return this.spr_u2031_;
   }

   public int spr_u00A9__u251E_/* $VF was: spr©┞ */() {
      return this.spr_u201D_;
   }

   public spruto(sprzhp sprzhp, int i) {
      this.spr_u2544__u2525_/* $VF was: spr╄┥ */(sprzhp);
      this.spr_u2339__u251E_/* $VF was: spr⌹┞ */(i);
   }

   @Override
   public boolean spr_u2521__u251E_/* $VF was: spr┡┞ */(sprlt sprlt, int i, int j) {
      int k = sprlt.spr_u2534_/* $VF was: spr┴ */(i);
      if (this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2520__u2525_/* $VF was: spr┠┥ */(k) > -1) {
         sprlt.spr_u222F__u00A9_/* $VF was: spr∯© */(i, (k & 65535) + (this.spr_u00A9__u251E_/* $VF was: spr©┞ */() & 65535));
         return true;
      } else {
         return false;
      }
   }

   private void spr_u2339__u251E_(int arg0) {
      this.spr_u201D_ = arg0;
      return;
   }

   private void spr_u2544__u2525_(com.spire.presentation.packages.sprzhp arg0) {
      this.spr_u2031_ = arg0;
      return;
   }
}
