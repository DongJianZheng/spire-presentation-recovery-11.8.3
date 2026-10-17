package com.spire.presentation.packages;

public class spregh extends sprqqe {
   private final sprktm spr_u201D_;
   private final sprjfh spr_u2031_;

   public static spregh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof spregh) {
         return (spregh)object;
      } else {
         return object != null ? new spregh(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public static sprrdh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprrdh();
   }

   public sprktm spr_u25A7__u232E_/* $VF was: spr▧⌮ */() {
      return this.spr_u201D_;
   }

   public spregh(sprjfh sprjfh, sprktm sprktm) {
      this.spr_u2031_ = sprjfh;
      this.spr_u201D_ = sprktm;
   }

   public sprjfh spr_u2327__u2339_/* $VF was: spr⌧⌹ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = sprenh.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_);
      return new sprcen(asprco);
   }

   public spregh(sprszm sprszm) {
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() != 2) {
         throw new IllegalArgumentException(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("R^GCTRRB\u0017URWBCYER\u0006DOMC\u0017IQ\u0006\u0005"));
      }

      this.spr_u2031_ = sprjfh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() == 2) {
         this.spr_u201D_ = sprenh.spr_u2586__u2339_/* $VF was: spr▆⌹ */(sprktm.class, sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      } else {
         this.spr_u201D_ = null;
      }
   }
}
