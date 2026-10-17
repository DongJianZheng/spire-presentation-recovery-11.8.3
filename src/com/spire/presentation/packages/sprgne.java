package com.spire.presentation.packages;

public class sprgne extends sprkra {
   private sprrpe spr_u203C_;
   private sprkse spr_u201D_;
   private sprxue spr_u2031_;

   public sprgne(byte[] abyte) {
      this(abyte, null, null);
   }

   public sprkse spr_u251B__u222B_/* $VF was: spr┛∫ */() {
      return this.spr_u201D_;
   }

   public static sprgne spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public static sprgne spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprgne) {
         return (sprgne)object;
      } else {
         return object != null ? new sprgne(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   /** @deprecated */
   public sprgne(sprbne sprbne) {
      this.spr_u2031_ = sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      switch (sprbne.spr_u2339_/* $VF was: spr⌹ */()) {
         case 1:
            return;
         case 2:
            if (sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1) instanceof sprrpe) {
               this.spr_u203C_ = sprrpe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
               return;
            }

            this.spr_u201D_ = sprkse.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(2));
            return;
         case 3:
            this.spr_u203C_ = sprrpe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
            this.spr_u201D_ = sprkse.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(2));
            return;
         default:
            throw new IllegalArgumentException(sprvkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("{dDk^cV*`oQcBcWdFAWs{nWdFcTcWx"));
      }
   }

   public sprrpe spr_u2557__u2031_/* $VF was: spr╗‱ */() {
      return this.spr_u203C_;
   }

   public sprgne(byte[] abyte, sprrpe sprrpe, sprkse sprkse) {
      this.spr_u2031_ = new sprlqe(abyte);
      this.spr_u203C_ = sprrpe;
      this.spr_u201D_ = sprkse;
   }

   public sprxue spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      return new sprpse(sprlre);
   }

   public sprgne(sprxue sprxue, sprrpe sprrpe, sprkse sprkse) {
      this.spr_u2031_ = sprxue;
      this.spr_u203C_ = sprrpe;
      this.spr_u201D_ = sprkse;
   }
}
