package com.spire.presentation.packages;

public class sprgmm extends sprqqe {
   private final sprszm spr_u201D_;
   private sprszm spr_u2031_;

   private sprgmm(sprszm source) {
      int index = 0;
      if (source.spr_u2339_/* $VF was: spr⌹ */() > 1) {
         this.spr_u2031_ = sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */((sprnvm)source.spr_u2026__u222B_/* $VF was: spr…∫ */(index++), true);
      }
      this.spr_u201D_ = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(source.spr_u2026__u222B_/* $VF was: spr…∫ */(index));
   }

   public static sprgmm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprgmm) {
         return (sprgmm)object;
      } else {
         return object != null ? new sprgmm(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprsom[] spr_u2502__uFE34_/* $VF was: spr│︴ */() {
      sprsom[] asprsom1 = new sprsom[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprsom[] asprsom = asprsom1;

      int i;
      for (int j = i = 0; j != asprsom.length; j = i) {
         int k = i;
         sprsom sprsom = com.spire.presentation.packages.sprsom.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprsom[k] = sprsom;
      }

      return asprsom;
   }

   public sprxpm[] spr_u215C__u222B_/* $VF was: spr⅜∫ */() {
      if (this.spr_u2031_ == null) {
         return null;
      }

      sprxpm[] asprxpm1 = new sprxpm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprxpm[] asprxpm = asprxpm1;

      int i;
      for (int j = i = 0; j != asprxpm.length; j = i) {
         int k = i;
         sprxpm sprxpm = com.spire.presentation.packages.sprxpm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprxpm[k] = sprxpm;
      }

      return asprxpm;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 1, this.spr_u2031_));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public sprgmm(sprxpm[] asprxpm, sprsom[] asprsom) {
      if (asprsom == null) {
         throw new IllegalArgumentException(sprhwia.spr_u2156__u201C_/* $VF was: spr⅖“ */("$|f}sam}f)#mb`maw.ak#`vbo"));
      }

      if (asprxpm != null && asprxpm.length != 0) {
         this.spr_u2031_ = new sprcen(asprxpm);
      }

      this.spr_u201D_ = new sprcen(asprsom);
   }
}
