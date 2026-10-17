package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprsop implements sprcy {
   private sprmy spr_u2031_;

   @Override
   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public static sprsop spr_u322F__u20E0__u2529_/* $VF was: spr㈯⃠┩ */() {
      return new sprsop();
   }

   @Override
   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(Object object) {
      return this.spr_u2031_.spr_u2444__u00A9_/* $VF was: spr⑄© */(sprovp.spr_u2589__u2529_/* $VF was: spr▉┩ */(object));
   }

   public sprsop() {
      this.spr_u2031_ = new spralq();
   }

   @Override
   public boolean spr_u2122__u00AC_/* $VF was: spr™¬ */(Object object) {
      Object object1 = sprovp.spr_u2589__u2529_/* $VF was: spr▉┩ */(object);
      if (this.spr_u2031_.spr_u2444__u00A9_/* $VF was: spr⑄© */(object1)) {
         return false;
      }

      this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(object1, object);
      return true;
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();
   }

   public sprsop(int i) {
      this.spr_u2031_ = new spralq(i);
   }

   @Override
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public boolean spr_u253F__u00A9_/* $VF was: spr┿© */(Object object) {
      object = sprovp.spr_u2589__u2529_/* $VF was: spr▉┩ */(object);
      if (!this.spr_u2031_.spr_u2444__u00A9_/* $VF was: spr⑄© */(object)) {
         return false;
      }

      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(object);
      return true;
   }
}
