package com.spire.presentation.packages;

public final class sprpls extends sprcis {
   private sprijs spr_u201D_;
   private sprscs spr_u2031_;

   public sprpls(sprscs sprscs, sprijs sprijs) {
      super(sprkis.spr_u2031_);
      this.spr_u2154__u2547_/* $VF was: spr⅔╇ */(sprscs);
      this.spr_u21A1__u2557_/* $VF was: spr↡╗ */(sprijs);
   }

   public void spr_u2154__u2547_/* $VF was: spr⅔╇ */(sprscs sprscs) {
      if (null == sprscs) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_ = sprscs;
   }

   public sprscs spr_u258C__u2547_/* $VF was: spr▌╇ */() {
      return this.spr_u2031_;
   }

   public sprpls() {
      super(sprkis.spr_u2031_);
      this.spr_u2154__u2547_/* $VF was: spr⅔╇ */(new sprscs(50.0, 50.0, 50.0, 50.0));
      this.spr_u21A1__u2557_/* $VF was: spr↡╗ */(sprijs.spr_u2026_);
   }

   public sprijs spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      return this.spr_u201D_;
   }

   public void spr_u21A1__u2557_/* $VF was: spr↡╗ */(sprijs sprijs) {
      this.spr_u201D_ = sprijs;
   }

   @Override
   public sprcls spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprpls sprpls = new sprpls(this.spr_u258C__u2547_/* $VF was: spr▌╇ */().spr_u233E__u2544_/* $VF was: spr⌾╄ */(), this.spr_u233C__u224B_/* $VF was: spr⌼≋ */());
      this.spr_u2339__u2547_/* $VF was: spr⌹╇ */(sprpls);
      return sprpls;
   }
}
