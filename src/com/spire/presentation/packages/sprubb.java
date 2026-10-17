package com.spire.presentation.packages;

public abstract class sprubb extends sprbgb {
   private sprhgb spr_u2031_;

   public sprubb(sprije sprije, sprhgb sprhgb) {
      super(sprije);
      this.spr_u2031_ = sprhgb;
   }

   public abstract sprh spr_u2444__u203B_/* $VF was: spr⑄※ */(sprtzd sprtzd);

   @Override
   public spreya spr_u251C_/* $VF was: spr├ */(sprije sprije, byte[] abyte) throws sprmfb {
      sprh sprh;
      (sprh = this.spr_u2444__u203B_/* $VF was: spr⑄※ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */())).spr_u2510_/* $VF was: spr┐ */(false, this.spr_u2031_);

      try {
         byte[] abyte1 = sprh.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
         return sprije.spr_u250F_/* $VF was: spr┏ */().equals(sprm.spr_u246B_) ? new spreya(sprije, abyte1) : new spreya(sprije, abyte1);
      } catch (sprpjd sprpjd) {
         throw new sprmfb(
            new StringBuilder()
               .insert(0, sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e1\n=\u0007:K+\u0004\u007f\u0019:\b0\u001d:\u0019\u007f\u0018:\b-\u000e+K4\u000e&Q\u007f"))
               .append(sprpjd.getMessage())
               .toString(),
            sprpjd
         );
      }
   }
}
