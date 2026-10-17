package com.spire.presentation.packages;

public class sprurm extends sprqqe {
   private spridn spr_u201D_;
   private sprlem spr_u2031_;

   public sprlem spr_u2509__u21C6_/* $VF was: spr┉⇆ */() {
      return this.spr_u2031_;
   }

   public sprco[] spr_u2500__u21C7_/* $VF was: spr─⇇ */() {
      return this.spr_u201D_.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public sprurm(sprlem sprlem, spridn spridn) {
      this.spr_u2031_ = sprlem;
      this.spr_u201D_ = spridn;
   }

   public sprurm(sprszm sprszm) {
      this.spr_u2031_ = (sprlem)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      this.spr_u201D_ = (spridn)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }

   public static sprurm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprurm) {
         return (sprurm)object;
      } else if (object instanceof sprszm) {
         return new sprurm((sprszm)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u000f\b\u000f\f\u0016\rA\f\u0003\t\u0004\u0000\u0015C\b\rA\u0005\u0000\u0000\u0015\f\u0013\u001a[C")
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public spridn spr_u251B__u21C6_/* $VF was: spr┛⇆ */() {
      return this.spr_u201D_;
   }
}
