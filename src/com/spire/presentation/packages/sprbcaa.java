package com.spire.presentation.packages;

public abstract class sprbcaa extends sprhbaa implements sprfaa, Cloneable {
   private sprbwz spr_u2031_;

   public Object spr_u00AC__u25D0_/* $VF was: spr¬◐ */() {
      sprbcaa a = (sprbcaa)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      a.spr_u2031_ = null;
      a.spr_u25A0__u25A1_/* $VF was: spr■□ */(null);
      return a;
   }

   @Override
   public sprbwz spr_u2506__u2122_/* $VF was: spr┆™ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprfaa.class).spr_u2506__u2122_/* $VF was: spr┆™ */();
   }

   @Override
   public void spr_u2121__u2122_/* $VF was: spr℡™ */(sprpka sprpka) {
      if (sprpka == null) {
         throw new NullPointerException(sprqgy.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0016/\u0017+\u0001"));
      }
   }

   @Override
   public boolean spr_u2524__u2122_/* $VF was: spr┤™ */(sprqja sprqja) {
      if (sprqja == null) {
         throw new NullPointerException(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$r7s3e"));
      } else {
         return false;
      }
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public sprbcaa(sprbmaa sprbmaa, sprdzz sprdzz) {
      super(sprbmaa, sprdzz);
   }

   @Override
   public void spr_u251B__u2122_/* $VF was: spr┛™ */(String s, int i) {
   }

   @Override
   public void spr_u2546__u2122_/* $VF was: spr╆™ */(sprzja sprzja) {
      if (sprzja == null) {
         throw new NullPointerException(sprqgy.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0001'\u0007+\u0001"));
      }
   }

   @Override
   public void spr_u2505__u00A7_/* $VF was: spr┅§ */(sprjda sprjda) {
      if (sprjda == null) {
         throw new NullPointerException(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("!e?c3e"));
      }
   }

   public void spr_u215D__u25A1_/* $VF was: spr⅝□ */() {
   }

   @sprtea
   public Object spr_u201C__u25D1_/* $VF was: spr“◑ */() {
      return this.spr_u00AC__u25D0_/* $VF was: spr¬◐ */();
   }

   public sprbwz spr_u25A2__u25A1_/* $VF was: spr▢□ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprbwz();
      }

      if (this.spr_u2031_.spr_u233A__u25D1_/* $VF was: spr⌺◑ */()) {
         this.spr_u2031_.spr_u25A2__u25D1_/* $VF was: spr▢◑ */(false);
         this.spr_u215D__u25A1_/* $VF was: spr⅝□ */();
      }

      return this.spr_u2031_;
   }
}
