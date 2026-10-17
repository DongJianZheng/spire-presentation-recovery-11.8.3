package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprgto extends sproyo {
   private sprzhp spr_u201D_;
   private int[] spr_u2031_;

   public sprzhp spr_u251C__u251E_/* $VF was: spr├┞ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2158__u2525_/* $VF was: spr⅘┥ */(sprvrx sprvrx) {
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2546__u2525_/* $VF was: spr╆┥ */().iterator();

      while (iterator1.hasNext()) {
         int i = (Integer)iterator.next();
         iterator1 = iterator;
         int j = this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2520__u2525_/* $VF was: spr┠┥ */(i);
         sprvrx.add(this.spr_u2538__u2525_/* $VF was: spr┸┥ */()[j] & 65535);
      }
   }

   public void spr_u2544__u2525_/* $VF was: spr╄┥ */(sprzhp sprzhp) {
      this.spr_u201D_ = sprzhp;
   }

   @Override
   public boolean spr_u2521__u251E_/* $VF was: spr┡┞ */(sprlt sprlt, int i, int j) {
      int k;
      if ((k = this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2520__u2525_/* $VF was: spr┠┥ */(sprlt.spr_u2534_/* $VF was: spr┴ */(i))) > -1) {
         sprlt.spr_u222F__u00A9_/* $VF was: spr∯© */(i, this.spr_u2538__u2525_/* $VF was: spr┸┥ */()[k]);
         return true;
      } else {
         return false;
      }
   }

   public sprgto(sprzhp sprzhp, int[] aint) {
      this.spr_u2544__u2525_/* $VF was: spr╄┥ */(sprzhp);
      this.spr_u25D0__u2525_/* $VF was: spr◐┥ */(aint);
   }

   public void spr_u25D0__u2525_/* $VF was: spr◐┥ */(int[] aint) {
      this.spr_u2031_ = aint;
   }

   public int[] spr_u2538__u2525_/* $VF was: spr┸┥ */() {
      return this.spr_u2031_;
   }
}
