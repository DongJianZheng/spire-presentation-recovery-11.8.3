package com.spire.presentation.packages;

public final class sprzms extends sprlfs {
   private sprcls spr_u201D_;
   private sprdts spr_u2031_;

   public sprcls spr_u251C__u2547_/* $VF was: spr├╇ */() {
      return this.spr_u201D_;
   }

   public sprdts spr_u252F__u2547_/* $VF was: spr┯╇ */() {
      return this.spr_u2031_;
   }

   public void spr_u2243__u2557_/* $VF was: spr≃╗ */(sprdts sprdts) {
      this.spr_u2031_ = sprdts;
   }

   public sprzms(sprcls sprcls, sprdts sprdts) {
      if (null == sprcls) {
         throw new NullPointerException("overlay");
      }

      this.spr_u201D_ = sprcls.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      this.spr_u2031_ = sprdts;
   }

   @Override
   public sprlfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprzms(this.spr_u201D_, this.spr_u2031_);
   }
}
