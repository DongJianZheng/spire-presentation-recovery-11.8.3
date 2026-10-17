package com.spire.presentation.packages;

public final class sprhss extends sprlfs {
   private boolean spr_u201D_ = true;
   private double spr_u2031_;

   @Override
   public sprlfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprhss a = new sprhss();
      a.spr_u201D_ = this.spr_u201D_;
      a.spr_u2031_ = this.spr_u2031_;
      return a;
   }

   public double spr_u2242__u232E_/* $VF was: spr≂⌮ */() {
      return this.spr_u2031_;
   }

   public void spr_u2557__u2547_/* $VF was: spr╗╇ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public boolean spr_u25A9__u2547_/* $VF was: spr▩╇ */() {
      return this.spr_u201D_;
   }

   public void spr_u2579__u2547_/* $VF was: spr╹╇ */(double d0) {
      if (d0 < 0.0) {
         throw new IllegalArgumentException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010c2c-g4g2\".c-gz\"6c,w%"));
      }

      this.spr_u2031_ = d0;
   }
}
