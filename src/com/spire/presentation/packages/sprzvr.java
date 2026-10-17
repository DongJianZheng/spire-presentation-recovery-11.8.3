package com.spire.presentation.packages;

public final class sprzvr {
   private sprwvn spr_u2031_;

   public void spr_u2547__u2546_/* $VF was: spr╇╆ */(sprwur sprwur) {
      this.spr_u2031_.add(sprwur);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   public void spr_u201D__u2547_/* $VF was: spr”╇ */(sprwur sprwur) {
      this.spr_u2031_.remove(sprwur);
   }

   public sprzvr(int i) {
      this.spr_u2031_ = new sprwvn(i);
   }

   public int spr_u2019__u2546_/* $VF was: spr’╆ */(sprwur sprwur) {
      return this.spr_u2031_.spr_u233A__u250D_/* $VF was: spr⌺┍ */(sprwur);
   }

   public void spr_u252F__u2546_/* $VF was: spr┯╆ */(sprwur[] asprwur) {
      int a;
      for (int j = a = 0; j < asprwur.length; j = a) {
         this.spr_u2031_.add(asprwur[a++]);
      }
   }

   public void spr_u215C__u2545_/* $VF was: spr⅜╅ */(int i, sprwur sprwur) {
      this.spr_u2031_.set(i, sprwur);
   }

   public sprwur spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprwur)this.spr_u2031_.get(i);
   }

   public void spr_u00AC__u2546_/* $VF was: spr¬╆ */(sprwur sprwur) {
      int a;
      if ((a = this.spr_u2019__u2546_/* $VF was: spr’╆ */(sprwur)) < 0) {
         this.spr_u232C__u2546_/* $VF was: spr⌬╆ */(~a, sprwur);
      } else {
         this.spr_u232C__u2546_/* $VF was: spr⌬╆ */(a + 1, sprwur);
      }
   }

   public void spr_u2518__u2546_/* $VF was: spr┘╆ */(spruzr spruzr) {
      this.spr_u2031_.sort(spruzr);
   }

   public void spr_u251B__u2546_/* $VF was: spr┛╆ */(sprzvr sprzvr) {
      int a;
      for (int j = a = 0; j < sprzvr.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         this.spr_u2031_.add(sprzvr.spr_u2534_/* $VF was: spr┴ */(a++));
      }
   }

   public sprzvr() {
      this.spr_u2031_ = new sprwvn();
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public void spr_u232C__u2546_/* $VF was: spr⌬╆ */(int i, sprwur sprwur) {
      this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprwur);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.removeAt(i);
   }
}
