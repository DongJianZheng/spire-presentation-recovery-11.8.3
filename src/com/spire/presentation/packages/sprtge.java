package com.spire.presentation.packages;

public class sprtge extends sprkra {
   public static final sprtzd spr_u00AE_ = sprm.spr_u251A_;
   public static final sprtzd spr_u00A9_ = sprm.spr_u2019_;
   private spra spr_u2019_;
   public static final sprtzd spr_u00B6_ = sprdg.spr_u2019_;
   public static final sprtzd spr_u201C_ = sprm.spr_u246B_;
   public static final sprtzd spr_u2018_ = sprdg.spr_u2022_;
   public static final sprtzd spr_u2020_ = sprm.spr_u2519_;
   public static final sprtzd spr_u2026_ = sprm.spr_u2013_;
   private sprtzd spr_u203C_;
   public static final sprtzd spr_u201D_ = sprdg.spr_u224C_;
   public static final sprtzd spr_u2031_ = new sprtzd("1.3.14.3.2.7");

   public spra spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2019_;
   }

   public sprtge(sprbne sprbne) {
      this.spr_u203C_ = (sprtzd)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      if (sprbne.spr_u2339_/* $VF was: spr⌹ */() > 1) {
         this.spr_u2019_ = (sprvva)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (this.spr_u2019_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2019_);
      }

      return new sprpse(sprlre);
   }

   public sprtge(sprtzd sprtzd, spra spra) {
      this.spr_u203C_ = sprtzd;
      this.spr_u2019_ = spra;
   }

   public static sprtge spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprtge) {
         return (sprtge)object;
      } else if (object instanceof sprbne) {
         return new sprtge((sprbne)object);
      } else {
         throw new IllegalArgumentException(sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("THkGqOy\u0006NkTkXe|V|DtJtRd"));
      }
   }

   public sprtzd spr_u2553__u21C7_/* $VF was: spr╓⇇ */() {
      return this.spr_u203C_;
   }
}
