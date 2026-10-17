package com.spire.presentation.packages;

public class sprije extends sprkra {
   private boolean spr_u203C_ = false;
   private spra spr_u201D_;
   private sprtzd spr_u2031_;

   public static sprije spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public static sprije spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprije) {
         return (sprije)object;
      } else if (object instanceof sprtzd) {
         return new sprije((sprtzd)object);
      } else {
         return object instanceof String ? new sprije((String)object) : new sprije(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      }
   }

   public sprije(sprtzd sprtzd) {
      this.spr_u2031_ = sprtzd;
   }

   public sprije(sprtzd sprtzd, spra spra) {
      this.spr_u203C_ = true;
      this.spr_u2031_ = sprtzd;
      this.spr_u201D_ = spra;
   }

   /** @deprecated */
   public sprtzd spr_u2517__u21C6_/* $VF was: spr┗⇆ */() {
      return this.spr_u2031_;
   }

   public spra spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_;
   }

   public sprtzd spr_u250F_/* $VF was: spr┏ */() {
      return new sprtzd(this.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u203C_) {
         if (this.spr_u201D_ != null) {
            sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
         } else {
            sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprume.spr_u201D_);
         }
      }

      return new sprpse(sprlre);
   }

   /** @deprecated */
   public sprije(sprbne sprbne) {
      if (sprbne.spr_u2339_/* $VF was: spr⌹ */() >= 1 && sprbne.spr_u2339_/* $VF was: spr⌹ */() <= 2) {
         this.spr_u2031_ = sprtzd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
         if (sprbne.spr_u2339_/* $VF was: spr⌹ */() == 2) {
            this.spr_u203C_ = true;
            this.spr_u201D_ = sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
         } else {
            this.spr_u201D_ = null;
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprhkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0013lR{\u0017y\u0007m\u001ck\u0017(\u0001a\bmH("))
               .append(sprbne.spr_u2339_/* $VF was: spr⌹ */())
               .toString()
         );
      }
   }

   /** @deprecated */
   public sprije(String s) {
      this.spr_u2031_ = new sprtzd(s);
   }
}
