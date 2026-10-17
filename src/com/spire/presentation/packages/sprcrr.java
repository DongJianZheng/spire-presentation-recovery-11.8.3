package com.spire.presentation.packages;

public class sprcrr extends spralq {
   private sprnir spr_u2031_;

   public void spr_u2526__u2540_/* $VF was: spr┦╀ */(char i, sprnir sprnir) {
      super.put(Character.valueOf((char)i), sprnir);
   }

   public sprnir spr_u2525__u2522_/* $VF was: spr┥┢ */(char i) {
      return (sprnir)super.get(Character.valueOf((char)i));
   }

   public void spr_u250A__u2540_/* $VF was: spr┊╀ */(sprnir sprnir) {
      super.put(sprnir.spr_u2030__u00A9_/* $VF was: spr‰© */(), sprnir);
   }

   public void spr_u253D__u2541_/* $VF was: spr┽╁ */(sprnir sprnir) {
      this.spr_u2031_ = sprnir;
   }

   public sprnir spr_u25D0__u251C_/* $VF was: spr◐├ */() {
      return this.spr_u2031_;
   }

   public sprnir spr_u2019__u2541_/* $VF was: spr’╁ */(char i) {
      sprnir a;
      if ((a = this.spr_u2525__u2522_/* $VF was: spr┥┢ */((char)i)) == null) {
         a = this.spr_u2031_;
      }

      if (a == null) {
         throw new IllegalStateException(
            sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "a\u001cL\u0013M\t\u0002\u001bK\u0013F]C]E\u0011[\rJ]D\u0012P]V\u0015K\u000e\u0002\u001eJ\u001cP\u001cA\tG\u000f\u0002\u001eM\u0019GS"
            )
         );
      } else {
         return a;
      }
   }
}
