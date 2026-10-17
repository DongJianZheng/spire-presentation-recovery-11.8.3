package com.spire.presentation.packages;

public class sprxih extends sprqqe {
   private final sprbvg spr_u2020_;
   private final sprvrg spr_u2026_;
   private final sprvkh spr_u203C_;
   private final sprbxm spr_u201D_;
   private final sprhmh spr_u2031_;

   public sprvrg spr_u250B__u21A0_/* $VF was: spr┋↠ */() {
      return this.spr_u2026_;
   }

   public sprbvg spr_u2121__u232E_/* $VF was: spr℡⌮ */() {
      return this.spr_u2020_;
   }

   public sprxih(sprhmh sprhmh, sprvrg sprvrg, sprbxm sprbxm, sprbvg sprbvg, sprvkh sprvkh) {
      this.spr_u2031_ = sprhmh;
      this.spr_u2026_ = sprvrg;
      this.spr_u201D_ = sprbxm;
      this.spr_u2020_ = sprbvg;
      this.spr_u203C_ = sprvkh;
   }

   public static sprxih spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprxih) {
         return (sprxih)object;
      } else {
         return object != null ? new sprxih(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public static sprlmh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprlmh();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[5];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = this.spr_u2026_;
      asprco[2] = this.spr_u201D_;
      asprco[3] = this.spr_u2020_;
      asprco[4] = this.spr_u203C_;
      return new sprcen(asprco);
   }

   public sprxih(sprszm sprszm) {
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() != 5) {
         throw new IllegalArgumentException(sprukaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("v0c-p<v,3;v9f-}+vh`!i-3'uh&"));
      }

      this.spr_u2031_ = sprhmh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u2026_ = sprvrg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      this.spr_u201D_ = sprbxm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(2));
      this.spr_u2020_ = sprbvg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(3));
      this.spr_u203C_ = sprvkh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(4));
   }

   public sprbxm spr_u2522__u2339_/* $VF was: spr┢⌹ */() {
      return this.spr_u201D_;
   }

   public sprvkh spr_u222C__u2339_/* $VF was: spr∬⌹ */() {
      return this.spr_u203C_;
   }

   public sprhmh spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }
}
