package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class sprecb extends sprnza {
   private SecureRandom spr_u201D_;
   private sprhgb spr_u2031_;

   public sprecb spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   @Override
   public byte[] spr_u251B_/* $VF was: spr┛ */(spreya spreya) throws sprmfb {
      sprh sprh = this.spr_u2476__u2042_/* $VF was: spr⑶⁂ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */());
      sprhgb sprhgb = this.spr_u2031_;
      if (this.spr_u201D_ != null) {
         new spraed(sprhgb, this.spr_u201D_);
      }

      try {
         byte[] abyte;
         byte[] abyte1 = abyte = sprvza.spr_u2514__u203B_/* $VF was: spr└※ */(spreya);
         sprh.spr_u2510_/* $VF was: spr┐ */(true, this.spr_u2031_);
         return sprh.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte.length);
      } catch (sprpjd sprpjd) {
         throw new sprmfb(
            sprvqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u000b3\u0007>\u0000r\u0011=E7\u000b1\u0017+\u0015&E1\n<\u00117\u000b&\u0016r\u000e7\u001c"), sprpjd
         );
      }
   }

   public sprecb(sprije sprije, sprhgb sprhgb) {
      super(sprije);
      this.spr_u2031_ = sprhgb;
   }

   public abstract sprh spr_u2476__u2042_/* $VF was: spr⑶⁂ */(sprtzd sprtzd);
}
