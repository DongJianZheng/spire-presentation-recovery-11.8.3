package com.spire.presentation.packages;

public class sprhjh extends sprqqe {
   private final sprvwg spr_u2020_;
   private final sprdfh spr_u2026_;
   private final sprlgh spr_u203C_;
   private final sprgmh spr_u201D_;
   private final sprbvg spr_u2031_;

   public sprhjh(sprszm sprszm) {
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() != 5) {
         throw new IllegalArgumentException(sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u001b(\u0006;\u0017=\u0007x\u0010=\u0012-\u00066\u0000=C+\n\"\u0006x\f>Cm"));
      }

      this.spr_u2031_ = sprbvg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u203C_ = sprlgh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      this.spr_u201D_ = sprgmh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(2));
      this.spr_u2026_ = sprdfh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(3));
      this.spr_u2020_ = sprenh.spr_u2586__u2339_/* $VF was: spr▆⌹ */(sprvwg.class, sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(4));
   }

   public sprlgh spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u203C_;
   }

   public sprbvg spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[5];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = this.spr_u203C_;
      asprco[2] = this.spr_u201D_;
      asprco[3] = this.spr_u2026_;
      asprco[4] = sprenh.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2020_);
      return sprpch.spr_u253F__u2339_/* $VF was: spr┿⌹ */(asprco);
   }

   public static sprhjh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprhjh) {
         return (sprhjh)object;
      } else {
         return object != null ? new sprhjh(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprdfh spr_u222D__u232E_/* $VF was: spr∭⌮ */() {
      return this.spr_u2026_;
   }

   public static sprumh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprumh();
   }

   public sprgmh spr_u2022_/* $VF was: spr• */() {
      return this.spr_u201D_;
   }

   public sprhjh(sprbvg sprbvg, sprlgh sprlgh, sprgmh sprgmh, sprdfh sprdfh, sprvwg sprvwg) {
      this.spr_u2031_ = sprbvg;
      this.spr_u203C_ = sprlgh;
      this.spr_u201D_ = sprgmh;
      this.spr_u2026_ = sprdfh;
      this.spr_u2020_ = sprvwg;
   }

   public sprvwg spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2020_;
   }
}
