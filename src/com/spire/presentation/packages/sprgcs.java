package com.spire.presentation.packages;

public final class sprgcs {
   private sprwvn spr_u2031_;

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u2042__u2547_/* $VF was: spr⁂╇ */(sprgcs sprgcs) {
      int a;
      for (int j = a = 0; j < sprgcs.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         this.spr_u2031_.add(sprgcs.spr_u2534_/* $VF was: spr┴ */(a++));
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u258A__u2546_/* $VF was: spr▊╆ */(int i, sprjvr sprjvr) {
      this.spr_u2031_.set(i, sprjvr);
   }

   public void spr_u2046__u2546_/* $VF was: spr⁆╆ */(sprqtq<sprjvr> sprqtq) {
      this.spr_u2031_.sort(sprqtq);
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.removeAt(i);
   }

   public sprjvr spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprjvr)this.spr_u2031_.get(i);
   }

   public void spr_u2102__u2545_/* $VF was: sprℂ╅ */(sprjvr sprjvr) {
      this.spr_u2031_.add(sprjvr);
   }

   public sprgcs() {
      this.spr_u2031_ = new sprwvn();
   }

   public sprgcs(int i) {
      this.spr_u2031_ = new sprwvn(i);
   }

   public void spr_u251A__u2546_/* $VF was: spr┚╆ */(int i, sprjvr sprjvr) {
      this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprjvr);
   }

   public void spr_u2508__u2546_/* $VF was: spr┈╆ */(sprjvr[] asprjvr) {
      int a;
      for (int j = a = 0; j < asprjvr.length; j = a) {
         this.spr_u2031_.add(asprjvr[a++]);
      }
   }

   public void spr_u2158__u2546_/* $VF was: spr⅘╆ */(sprjvr sprjvr) {
      this.spr_u2031_.remove(sprjvr);
   }
}
