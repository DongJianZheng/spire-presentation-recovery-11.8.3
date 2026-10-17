package com.spire.presentation.packages;

public class sprfoy extends sprtwr {
   public static final int spr_u2020_ = 3999;
   public sprqjy spr_u203C_;
   private int spr_u201D_;

   public sprfoy() {
      this.spr_u2026_ = 3999;
   }

   public sprfoy(Object object, int i, int j, int k, byte[] abyte, sprqjy sprqjy) {
      this.spr_u2026_ = i;
      this.spr_u203C_ = sprqjy;
      this.spr_u2019_ = object;
      this.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, j, k);
   }

   public void spr_u2013__u2588_/* $VF was: spr–█ */(int i) {
      this.spr_u201D_ = i;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 3999;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 4;
   }

   public int spr_u2019__u2588_/* $VF was: spr’█ */() {
      return this.spr_u201D_;
   }

   public sprfoy(sprqjy sprqjy) {
      this.spr_u2026_ = 3999;
      this.spr_u203C_ = sprqjy;
      this.spr_u2019_ = sprqjy.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2019_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u201D_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }
}
