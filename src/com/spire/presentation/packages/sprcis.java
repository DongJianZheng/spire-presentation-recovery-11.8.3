package com.spire.presentation.packages;

public abstract class sprcis extends sprcls {
   private spraes spr_u2020_ = new spraes();
   private sprscs spr_u2026_;
   private boolean spr_u203C_;
   private sprjhs spr_u201D_;
   private sprkis spr_u2031_;

   public spraes spr_u2511__u2557_/* $VF was: spr┑╗ */() {
      return this.spr_u2020_;
   }

   public void spr_u2521__u2547_/* $VF was: spr┡╇ */(sprjhs sprjhs) {
      this.spr_u201D_ = sprjhs;
   }

   public boolean spr_uFE3C__u253A_/* $VF was: spr︼┺ */() {
      return this.spr_u203C_;
   }

   public void spr_u2339__u2547_/* $VF was: spr⌹╇ */(sprcis sprcis) {
      int j = 0;
      sprcis.spr_u2511__u2557_/* $VF was: spr┑╗ */().spr_u222D_/* $VF was: spr∭ */();

      for (int a = 0; j < this.spr_u2511__u2557_/* $VF was: spr┑╗ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         sprcis.spr_u2511__u2557_/* $VF was: spr┑╗ */()
            .spr_u252D__u2547_/* $VF was: spr┭╇ */(this.spr_u2511__u2557_/* $VF was: spr┑╗ */().spr_u2534_/* $VF was: spr┴ */(a++).spr_u233E__u2544_/* $VF was: spr⌾╄ */());
      }

      sprcis.spr_u2595__u2547_/* $VF was: spr▕╇ */(this.spr_uFE3C__u253A_/* $VF was: spr︼┺ */());
      sprcis.spr_u2521__u2547_/* $VF was: spr┡╇ */(this.spr_u322D__u20DF__u2539_/* $VF was: spr㈭⃟┹ */());
      sprcis.spr_u2542__u2547_/* $VF was: spr╂╇ */(this.spr_u2026__u2557_/* $VF was: spr…╗ */() != null ? this.spr_u2026__u2557_/* $VF was: spr…╗ */().spr_u233E__u2544_/* $VF was: spr⌾╄ */() : null);
   }

   public sprcis(sprkis sprkis) {
      this.spr_u2031_ = sprkis;
      this.spr_u203C_ = true;
      this.spr_u201D_ = sprjhs.spr_u2020_;
   }

   public sprjhs spr_u322D__u20DF__u2539_/* $VF was: spr㈭⃟┹ */() {
      return this.spr_u201D_;
   }

   public void spr_u2542__u2547_/* $VF was: spr╂╇ */(sprscs sprscs) {
      this.spr_u2026_ = sprscs;
   }

   public void spr_u2595__u2547_/* $VF was: spr▕╇ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public sprkis spr_u00AC__u2557_/* $VF was: spr¬╗ */() {
      return this.spr_u2031_;
   }

   public sprscs spr_u2026__u2557_/* $VF was: spr…╗ */() {
      return this.spr_u2026_;
   }
}
