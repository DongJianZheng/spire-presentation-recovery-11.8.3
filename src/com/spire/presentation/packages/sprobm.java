package com.spire.presentation.packages;

public class sprobm extends sprqqe {
   private sprco spr_u201D_;
   private sprlem spr_u2031_;

   /** @deprecated */
   public sprobm(sprszm sprszm) {
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() != 2) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\\g\u001dpXrHfS`X#NjGf\u0007#"))
               .append(sprszm.spr_u2339_/* $VF was: spr⌹ */())
               .toString()
         );
      }

      this.spr_u2031_ = sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u201D_ = sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }

   public sprobm(String s) {
      this.spr_u2031_ = sprgfm.spr_u201D_;
      this.spr_u201D_ = new sprnrm(s);
   }

   public sprlem spr_u233A__u21AE_/* $VF was: spr⌺↮ */() {
      return this.spr_u2031_;
   }

   public sprco spr_u21C7__u21AE_/* $VF was: spr⇇↮ */() {
      return this.spr_u201D_;
   }

   public static sprobm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprobm) {
         return (sprobm)object;
      } else {
         return object != null ? new sprobm(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public sprobm(sprlem sprlem, sprco sprco) {
      this.spr_u2031_ = sprlem;
      this.spr_u201D_ = sprco;
   }
}
