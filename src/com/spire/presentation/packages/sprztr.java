package com.spire.presentation.packages;

public abstract class sprztr extends sprzbs {
   private sprvrx<sprzbs> spr_u2031_ = new sprvrx<>();

   public sprzbs spr_u250D__u2545_/* $VF was: spr┍╅ */() {
      sprzbs sprzbs = null;
      if (this.spr_u2031_.size() > 0) {
         sprzbs = this.spr_u2031_.get(this.spr_u2031_.size() - 1);
         this.spr_u2031_.spr_u233B__u00A9_/* $VF was: spr⌻© */(this.spr_u2031_.size() - 1);
      }

      return sprzbs;
   }

   public void spr_u2525__u2544_/* $VF was: spr┥╄ */(sprzbs sprzbs) {
      this.spr_u2031_.add(sprzbs);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprzbs[] spr_u2327__u2545_/* $VF was: spr⌧╅ */() {
      return (sprzbs[])this.spr_u2031_.toArray();
   }
}
