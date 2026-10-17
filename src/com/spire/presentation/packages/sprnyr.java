package com.spire.presentation.packages;

public final class sprnyr {
   private sprwvn spr_u2031_;

   public void spr_u2046__u2546_/* $VF was: spr⁆╆ */(sprqtq<spracs> sprqtq) {
      this.spr_u2031_.sort(sprqtq);
   }

   public sprnyr(int i) {
      this.spr_u2031_ = new sprwvn(i);
   }

   public int spr_u2500__u2546_/* $VF was: spr─╆ */(spracs spracs) {
      return this.spr_u2031_.indexOf(spracs);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public sprnyr(sprnyr sprnyr) {
      this.spr_u2031_ = new sprwvn(sprnyr.spr_u2593__u00AC_/* $VF was: spr▓¬ */());
      this.spr_u250B__u2546_/* $VF was: spr┋╆ */(sprnyr);
   }

   public void spr_u2521__u2546_/* $VF was: spr┡╆ */(spracs[] aspracs) {
      this.spr_u2031_.spr_u2512__u2510_/* $VF was: spr┒┐ */(aspracs);
   }

   public void spr_u250B__u2546_/* $VF was: spr┋╆ */(sprnyr sprnyr) {
      int a;
      for (int j = a = 0; j < sprnyr.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         this.spr_u2031_.add(sprnyr.spr_u2534_/* $VF was: spr┴ */(a++));
      }
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   public void spr_u254B__u2546_/* $VF was: spr╋╆ */(spracs spracs) {
      this.spr_u2031_.add(spracs);
   }

   public void spr_u2476__u2546_/* $VF was: spr⑶╆ */(int i, spracs spracs) {
      this.spr_u2031_.set(i, spracs);
   }

   public void spr_u2504__u2546_/* $VF was: spr┄╆ */(spracs spracs) {
      this.spr_u2031_.remove(spracs);
   }

   public void spr_u2505__u2546_/* $VF was: spr┅╆ */(int i, spracs spracs) {
      this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, spracs);
   }

   public sprnyr() {
      this.spr_u2031_ = new sprwvn();
   }

   public spracs spr_u2534_/* $VF was: spr┴ */(int i) {
      return (spracs)this.spr_u2031_.get(i);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.removeAt(i);
   }
}
