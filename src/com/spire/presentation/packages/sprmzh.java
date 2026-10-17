package com.spire.presentation.packages;

public class sprmzh extends sprqqe {
   public sprddm spr_u203C_;
   public sprlqm spr_u201D_ = null;
   public sprgbf spr_u2031_;

   public sprmzh() {
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
   }

   public sprlqm spr_u2153__u2031_/* $VF was: spr⅓‱ */() {
      return this.spr_u201D_;
   }

   public sprddm spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u203C_;
   }

   public sprmzh(sprlqm sprlqm, sprddm sprddm, sprgbf sprgbf) {
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
      this.spr_u201D_ = sprlqm;
      this.spr_u203C_ = sprddm;
      this.spr_u2031_ = sprgbf;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   public sprgbf spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2031_;
   }

   /** @deprecated */
   public sprmzh(sprszm sprszm) {
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
      this.spr_u201D_ = sprlqm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u203C_ = sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      this.spr_u2031_ = (sprdye)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(2);
   }

   public static sprmzh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprmzh) {
         return (sprmzh)object;
      } else {
         return object != null ? new sprmzh(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
