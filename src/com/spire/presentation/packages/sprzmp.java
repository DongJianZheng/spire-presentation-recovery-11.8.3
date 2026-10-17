package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprzmp implements Iterator, Iterable {
   private static final int spr_u2026_ = Integer.MIN_VALUE;
   private sprcop spr_u203C_;
   private int spr_u201D_ = Integer.MIN_VALUE;
   private StringBuilder spr_u2031_;

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public Object next() {
      return this.spr_u2031_.toString();
   }

   @Override
   public Iterator iterator() {
      return this;
   }

   public sprzmp(String s) {
      this.spr_u203C_ = new sprcop(s);
      this.spr_u2031_ = new StringBuilder();
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean hasNext() {
      boolean flag = false;
      if (this.spr_u2031_.length() == 0 && (flag = this.spr_u203C_.hasNext())) {
         this.spr_u201D_ = this.spr_u203C_.spr_u233B__u2523_/* $VF was: spr⌻┣ */();
      }

      if (this.spr_u201D_ != Integer.MIN_VALUE) {
         flag = true;
         this.spr_u2031_.setLength(0);
         sprxsp.spr_u2582__u252A_/* $VF was: spr▂┪ */(this.spr_u2031_, this.spr_u201D_);
         this.spr_u201D_ = Integer.MIN_VALUE;
      }

      sprzmp sprzmp = this;

      while (sprzmp.spr_u203C_.hasNext()) {
         int i;
         if (!this.spr_u2540__u252A_/* $VF was: spr╀┪ */(i = this.spr_u203C_.spr_u233B__u2523_/* $VF was: spr⌻┣ */())) {
            this.spr_u201D_ = i;
            return flag;
         }

         sprzmp = this;
         sprxsp.spr_u2582__u252A_/* $VF was: spr▂┪ */(this.spr_u2031_, i);
      }

      return flag;
   }

   private boolean spr_u2540__u252A_(int arg0) {
      char recoveredValue0 = (char)(arg0);
      int recoveredValue1 = com.spire.presentation.packages.sprmnp.spr_u2545__u252A_((char)(recoveredValue0));
      if (recoveredValue1 != 17) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }
}
