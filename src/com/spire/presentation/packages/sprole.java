package com.spire.presentation.packages;

public class sprole extends sprkra {
   private sprbne spr_u201D_;
   private sprooe spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   public sprooe spr_u257E__u222B_/* $VF was: spr╾∫ */() {
      return this.spr_u2031_;
   }

   public sprtoe[] spr_u258F__u222B_/* $VF was: spr▏∫ */() {
      if (this.spr_u201D_ == null) {
         return null;
      }

      sprtoe[] asprtoe1 = new sprtoe[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprtoe[] asprtoe = asprtoe1;

      int i;
      for (int j = i = 0; j != asprtoe.length; j = i) {
         int k = i;
         sprtoe sprtoe = com.spire.presentation.packages.sprtoe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprtoe[k] = sprtoe;
      }

      return asprtoe;
   }

   public static sprole spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprole) {
         return (sprole)object;
      } else {
         return object != null ? new sprole(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   private sprole(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = arg0.spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprooe recoveredValue1 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = arg0.spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprbne recoveredValue3 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
   }
}
