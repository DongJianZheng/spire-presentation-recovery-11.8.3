package com.spire.presentation.packages;

public class sprbal extends sprruk {
   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014g-X?U~\u0004");
   }

   @Override
   public int spr_u00AE__uFE3C_/* $VF was: spr®︼ */() {
      return 24;
   }

   @Override
   public void spr_u06E9__uFE3C_/* $VF was: spr۩︼ */(byte[] abyte, byte[] abyte1) {
      if (abyte == null) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
               .append(sprtcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("43{2g93#4$a'd8f#4%qz}9}#4 }#|wz\"x;4<q."))
               .toString()
         );
      }

      if (abyte.length != 32) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
               .append(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014>Q=A%F)GlUl\u0006y\u0002lV%@l_)M"))
               .toString()
         );
      }

      super.spr_u06E9__uFE3C_/* $VF was: spr۩︼ */(abyte, abyte1);
      sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte1, 8, this.spr_u203C_, 8, 2);
      int[] aint1 = new int[this.spr_u203C_.length];
      boolean flag = true;
      int[] aint = aint1;
      spr_u2109__uFE3C_/* $VF was: spr℉︼ */(20, this.spr_u203C_, aint);
      this.spr_u203C_[1] = aint[0] - this.spr_u203C_[0];
      this.spr_u203C_[2] = aint[5] - this.spr_u203C_[5];
      this.spr_u203C_[3] = aint[10] - this.spr_u203C_[10];
      this.spr_u203C_[4] = aint[15] - this.spr_u203C_[15];
      this.spr_u203C_[11] = aint[6] - this.spr_u203C_[6];
      this.spr_u203C_[12] = aint[7] - this.spr_u203C_[7];
      this.spr_u203C_[13] = aint[8] - this.spr_u203C_[8];
      this.spr_u203C_[14] = aint[9] - this.spr_u203C_[9];
      sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte1, 16, this.spr_u203C_, 6, 2);
   }
}
