package com.spire.presentation.packages;

public class sprfdh extends sprqqe {
   private final sprwhh spr_u201D_;
   private final sprvrg spr_u2031_;

   public sprfdh(sprszm sprszm) {
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() != 2) {
         throw new IllegalArgumentException(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q.D3W\"Q2\u0014%Q'A3Z5QvG?N3\u00149Rv\u0006"));
      }

      this.spr_u2031_ = sprvrg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u201D_ = sprwhh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = this.spr_u201D_;
      return new sprcen(asprco);
   }

   public sprfdh(sprvrg sprvrg, sprwhh sprwhh) {
      this.spr_u2031_ = sprvrg;
      this.spr_u201D_ = sprwhh;
   }

   public static sprjkh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprjkh();
   }

   public static sprfdh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprfdh) {
         return (sprfdh)object;
      } else {
         return object != null ? new sprfdh(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprvrg spr_u257C__u222C_/* $VF was: spr╼∬ */() {
      return this.spr_u2031_;
   }

   public sprwhh spr_u246B__u21C6_/* $VF was: spr⑫⇆ */() {
      return this.spr_u201D_;
   }
}
