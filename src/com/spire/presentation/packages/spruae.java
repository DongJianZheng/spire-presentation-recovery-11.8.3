package com.spire.presentation.packages;

public class spruae extends sprkra {
   private sprtzd spr_u201D_;
   private spra spr_u2031_;

   public spruae(String s) {
      this.spr_u201D_ = sprede.spr_u2031_;
      this.spr_u2031_ = new sprcae(s);
   }

   public spruae(sprtzd sprtzd, spra spra) {
      this.spr_u201D_ = sprtzd;
      this.spr_u2031_ = spra;
   }

   /** @deprecated */
   public spruae(sprbne sprbne) {
      if (sprbne.spr_u2339_/* $VF was: spr⌹ */() != 2) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\}z<myoi{r}y>owf{&>")).append(sprbne.spr_u2339_/* $VF was: spr⌹ */()).toString()
         );
      }

      this.spr_u201D_ = sprtzd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u2031_ = sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public sprtzd spr_u233A__u21AE_/* $VF was: spr⌺↮ */() {
      return this.spr_u201D_;
   }

   public spra spr_u21C7__u21AE_/* $VF was: spr⇇↮ */() {
      return this.spr_u2031_;
   }

   public static spruae spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof spruae) {
         return (spruae)object;
      } else {
         return object != null ? new spruae(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
