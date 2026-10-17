package com.spire.presentation.packages;

import java.util.Iterator;

public class sprkhr implements sproq<sprmqr> {
   private sprvrx<sprmqr> spr_u2031_ = new sprvrx<>();

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public sprmqr spr_u257C__u253D_/* $VF was: spr╼┽ */(sprhor sprhor, sprrjr sprrjr) {
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprmqr a;
         if ((a = (sprmqr)iterator.next()).spr_u2504__u21C7_/* $VF was: spr┄⇇ */() == sprhor && a.spr_u2583_/* $VF was: spr▃ */() == sprrjr) {
            return a;
         }
      }

      sprmqr sprmqr = new sprmqr(sprhor, sprrjr, sprhor.spr_u251E__u253E_/* $VF was: spr┞┾ */(sprrjr), sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr));
      this.spr_u2031_.add(sprmqr);
      return sprmqr;
   }
}
