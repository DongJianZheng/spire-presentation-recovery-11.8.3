package com.spire.presentation.packages;

@sprtea
public abstract class sprwzn {
   private static sprwzn spr_u2020_ = new sprfbo();
   private static sprwzn spr_u2026_ = new sprrwn();
   private static sprwzn spr_u203C_ = new sprkbo();
   private static sprwzn spr_u201D_ = new sprudo();
   private static sprwzn spr_u2031_ = new sprkvn();

   @sprtea
   public static sprwzn spr_u232E__u250C_/* $VF was: spr⌮┌ */(int i) {
      switch (i) {
         case 0:

            return spr_u25A7__u250B_/* $VF was: spr▧┋ */();
         case 1:
            return spr_u2529__u250C_/* $VF was: spr┩┌ */();
         case 2:
            return spr_u2518__u250C_/* $VF was: spr┘┌ */();
         case 3:
            return spr_u250D__u250C_/* $VF was: spr┍┌ */();
         default:
            throw new IllegalStateException(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003b=b9{8,4e\"a7|vo9`9~v\u007f&m5ix"));
      }
   }

   @sprtea
   public abstract String spr_u2551__u250C_/* $VF was: spr║┌ */();

   @sprtea
   public abstract String spr_u2538__u250C_/* $VF was: spr┸┌ */();

   @sprtea
   public static sprwzn spr_u257C__u250C_/* $VF was: spr╼┌ */(sprwbp sprwbp) {
      return sprwbp.spr_u2026__u2521_/* $VF was: spr…┡ */() ? spr_u2518__u250C_/* $VF was: spr┘┌ */() : spr_u25A7__u250B_/* $VF was: spr▧┋ */();
   }

   @sprtea
   public abstract String spr_u3180__u250B_/* $VF was: sprㆀ┋ */();

   @sprtea
   public static sprwzn spr_u25A7__u250B_/* $VF was: spr▧┋ */() {
      return spr_u2020_;
   }

   @sprtea
   public static sprwzn spr_u2518__u250C_/* $VF was: spr┘┌ */() {
      return spr_u2031_;
   }

   @sprtea
   public abstract int spr_u2540__u250B_/* $VF was: spr╀┋ */();

   @sprtea
   public abstract String spr_u2588__u2508_/* $VF was: spr█┈ */(sprwbp sprwbp);

   public static sprwzn spr_u250D__u250C_/* $VF was: spr┍┌ */() {
      return spr_u201D_;
   }

   @sprtea
   public static sprwzn spr_u203C__u250C_/* $VF was: spr‼┌ */() {
      return spr_u2026_;
   }

   @sprtea
   public static sprwzn spr_u2529__u250C_/* $VF was: spr┩┌ */() {
      return spr_u203C_;
   }

   @sprtea
   public static sprwzn spr_u25A4__u250B_/* $VF was: spr▤┋ */(sprwbp sprwbp, sprgdo sprgdo) {
      if (sprwbp.spr_u2026__u2521_/* $VF was: spr…┡ */()) {
         return spr_u2518__u250C_/* $VF was: spr┘┌ */();
      } else {
         return sprgdo != null && sprgdo.spr_u322D__u20DF__u2510_/* $VF was: spr㈭⃟┐ */() ? spr_u250D__u250C_/* $VF was: spr┍┌ */() : spr_u25A7__u250B_/* $VF was: spr▧┋ */();
      }
   }
}
