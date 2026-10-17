package com.spire.presentation.packages;

public abstract class sprswr {
   private sprsrs spr_u203C_ = new sprsrs();
   private sprlqs spr_u201D_;
   private spriur spr_u2031_;

   public sprswr spr_u25A5__u2544_/* $VF was: spr▥╄ */() {
      return this.spr_u253F__u2517_/* $VF was: spr┿┗ */().spr_u2527__u00AE_/* $VF was: spr┧® */(this);
   }

   public void spr_u06E9__u2545_/* $VF was: spr۩╅ */() {
      this.spr_u253F__u2517_/* $VF was: spr┿┗ */().spr_u252A__u00AE_/* $VF was: spr┪® */(this);
   }

   public abstract void spr_u251C__u2545_/* $VF was: spr├╅ */(sprqns sprqns, sprsrs sprsrs) throws Exception;

   public sprswr spr_u215A__u2506_/* $VF was: spr⅚┆ */() {
      return this.spr_u253F__u2517_/* $VF was: spr┿┗ */().spr_u3004__u00AE_/* $VF was: spr〄® */(this);
   }

   public void spr_u2021__u2545_/* $VF was: spr‡╅ */() {
      this.spr_u253F__u2517_/* $VF was: spr┿┗ */().spr_u2158__u00A9_/* $VF was: spr⅘© */(this);
   }

   public void spr_u251F__u2545_/* $VF was: spr┟╅ */(sprsrs sprsrs) {
      if (this.spr_u203C_ != sprsrs) {
         if (null == sprsrs) {
            throw new NullPointerException("value");
         }

         this.spr_u203C_ = (sprsrs)sprsrs.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }
   }

   public sprswr(sprlqs sprlqs, spriur spriur) {
      this.spr_u201D_ = sprlqs;
      this.spr_u2031_ = spriur;
      if (null != this.spr_u2031_) {
         this.spr_u2031_.spr_u222B__u2545_/* $VF was: spr∫╅ */(this);
      } else {
         this.spr_u201D_.spr_u25D0__u2547_/* $VF was: spr◐╇ */(this);
      }
   }

   public sprlqs spr_u251D__u00AE_/* $VF was: spr┝® */() {
      return this.spr_u201D_;
   }

   public sprsrs spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u203C_;
   }

   public spriur spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u2031_;
   }

   private sprhfa spr_u253F__u2517_() {
      return (sprhfa)(null != this.spr_u2031_ ? this.spr_u2031_.spr_u21C7__u2018_() : this.spr_u201D_.spr_u2031_);
   }
}
