package com.spire.presentation.packages;

public class spraes extends sprcls {
   private sprwvn spr_u2031_ = new sprwvn();

   public void spr_u253D__u2547_/* $VF was: spr┽╇ */(int i, sprkks sprkks) {
      this.spr_u2031_.set(i, sprkks);
   }

   public void spr_u252D__u2547_/* $VF was: spr┭╇ */(sprkks sprkks) {
      if (null == sprkks) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_.add(sprkks);
   }

   public int spr_u25A7__u2547_/* $VF was: spr▧╇ */(sprkks sprkks) {
      return this.spr_u2031_.indexOf(sprkks);
   }

   public void spr_u233B__u2557_/* $VF was: spr⌻╗ */(int i, sprkks sprkks) {
      if (null == sprkks) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_.add(i, sprkks);
   }

   public boolean spr_u252E__u2557_/* $VF was: spr┮╗ */(sprkks sprkks) {
      return this.spr_u2031_.contains(sprkks);
   }

   @Override
   public sprcls spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return null;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprkks spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprkks)this.spr_u2031_.get(i);
   }

   public void spr_u2155__u2547_/* $VF was: spr⅕╇ */(sprkks sprkks) {
      this.spr_u2031_.remove(sprkks);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }
}
