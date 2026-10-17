package com.spire.presentation.packages;

public class sprhtm extends sprqqe {
   private final sprktm spr_u201D_;
   private final sprigm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u201D_;
      asprco[1] = this.spr_u2031_;
      return new sprcen(asprco);
   }

   public sprktm spr_u258D__u2500_/* $VF was: spr▍─ */() {
      return this.spr_u201D_;
   }

   public static sprhtm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprhtm) {
         return (sprhtm)object;
      } else {
         return object != null ? new sprhtm(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprigm spr_u2588__u21C6_/* $VF was: spr█⇆ */() {
      return this.spr_u2031_;
   }

   public sprhtm(sprktm sprktm, sprigm sprigm) {
      this.spr_u201D_ = sprktm;
      this.spr_u2031_ = sprigm;
   }

   public sprhtm(sprszm sprszm) {
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() != 2) {
         throw new IllegalArgumentException(
            sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u00027\u001f$\u000e\"\u001eg\t\"\u000b2\u001f)\u0019\"Z4\u0013=\u001fg\u0015!Zu")
         );
      }

      this.spr_u201D_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u2031_ = sprigm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
   }
}
