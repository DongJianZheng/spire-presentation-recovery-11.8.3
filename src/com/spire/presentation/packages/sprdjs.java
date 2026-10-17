package com.spire.presentation.packages;

public final class sprdjs {
   private sprwvn spr_u2031_;

   public void spr_u257C__u2546_/* $VF was: spr╼╆ */(sprqhs sprqhs) {
      this.spr_u2031_.remove(sprqhs);
   }

   public void spr_uFE3B__u2546_/* $VF was: spr︻╆ */(sprqhs sprqhs) {
      this.spr_u2031_.add(sprqhs);
   }

   public void spr_u222D__u2546_/* $VF was: spr∭╆ */(int i, sprqhs sprqhs) {
      this.spr_u2031_.set(i, sprqhs);
   }

   public void spr_u2046__u2546_/* $VF was: spr⁆╆ */(sprqtq<sprqhs> sprqtq) {
      this.spr_u2031_.sort(sprqtq);
   }

   public sprqhs spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprqhs)this.spr_u2031_.get(i);
   }

   public void spr_u2153__u2545_/* $VF was: spr⅓╅ */(sprqhs[] asprqhs) {
      int a;
      for (int j = a = 0; j < asprqhs.length; j = a) {
         this.spr_u2031_.add(asprqhs[a++]);
      }
   }

   public sprdjs(int i) {
      this.spr_u2031_ = new sprwvn(i);
   }

   public sprdjs() {
      this.spr_u2031_ = new sprwvn();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u257D__u2546_/* $VF was: spr╽╆ */(int i, sprqhs sprqhs) {
      this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprqhs);
   }

   public void spr_u322B__u20E1__u2546_/* $VF was: spr㈫⃡╆ */(sprdjs sprdjs) {
      int a;
      for (int j = a = 0; j < sprdjs.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         this.spr_u2031_.add(sprdjs.spr_u2534_/* $VF was: spr┴ */(a++));
      }
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.removeAt(i);
   }
}
