package com.spire.presentation.packages;

public final class sprhls implements sprkq {
   private sprfat spr_u201D_ = new sprfat(0.0F, 0.0F, 0.0F, 0.0F);
   private double spr_u2031_;

   public sprhls spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprhls a = new sprhls();
      a.spr_u2159__u00AE_/* $VF was: spr⅙® */(this.spr_u201D_);
      a.spr_u2579__u2547_/* $VF was: spr╹╇ */(this.spr_u2031_);
      return a;
   }

   public void spr_u2579__u2547_/* $VF was: spr╹╇ */(double d0) {
      if (d0 < 0.0) {
         throw new IllegalArgumentException(sprlyja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013O1O.K7K1\u000e-O.Ky\u000e5O/[&"));
      }

      this.spr_u2031_ = d0;
   }

   public void spr_u2159__u00AE_/* $VF was: spr⅙® */(sprfat sprfat) {
      if (this.spr_u201D_ != sprfat) {
         if (null == sprfat) {
            throw new NullPointerException("value");
         }

         this.spr_u201D_ = sprfat.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      }
   }

   public double spr_u2242__u232E_/* $VF was: spr≂⌮ */() {
      return this.spr_u2031_;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public sprfat spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u201D_;
   }
}
