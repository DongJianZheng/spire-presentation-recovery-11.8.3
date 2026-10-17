package com.spire.presentation.packages;

public final class sprvjs extends sprcis {
   private boolean spr_u201D_;
   private double spr_u2031_;

   public sprvjs(double d0, boolean i) {
      super(sprkis.spr_u2026_);
      this.spr_u2031_ = d0;
      this.spr_u201D_ = (boolean)i;
   }

   @Override
   public sprcls spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprvjs sprvjs = new sprvjs(this.spr_u2447__u00B6_/* $VF was: spr⑇¶ */(), this.spr_u2581__u2547_/* $VF was: spr▁╇ */());
      this.spr_u2339__u2547_/* $VF was: spr⌹╇ */(sprvjs);
      return sprvjs;
   }

   public double spr_u2447__u00B6_/* $VF was: spr⑇¶ */() {
      return this.spr_u2031_;
   }

   public void spr_u246B__u2547_/* $VF was: spr⑫╇ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public boolean spr_u2581__u2547_/* $VF was: spr▁╇ */() {
      return this.spr_u201D_;
   }

   public void spr_u2476__u2520_/* $VF was: spr⑶┠ */(double d0) {
      if (!sprvws.spr_u21A0__u2557_/* $VF was: spr↠╗ */(d0)) {
         throw new IllegalArgumentException(sprfto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001e#e<a%a#$?e<ak$'e=q4"));
      }

      this.spr_u2031_ = d0;
   }

   public sprvjs() {
      super(sprkis.spr_u2026_);
      this.spr_u2031_ = 0.0;
      this.spr_u201D_ = false;
   }
}
