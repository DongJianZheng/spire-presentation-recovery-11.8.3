package com.spire.presentation.packages;

public class sprfyj implements sprpu {
   public final sprqdk spr_u2031_;

   @Override
   public byte[] spr_u2594__u2013_/* $VF was: spr▔– */(spryye spryye) {
      byte[] abyte2 = new byte[(((sprztk)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte2;
      byte[] abyte1;
      if ((abyte1 = sprhdf.spr_u2508__u201D_/* $VF was: spr┈” */(((sprryk)spryye).spr_u3181_())).length > abyte.length) {
         throw new IllegalArgumentException(
            sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ")=\u0014<\u001f*\t\u007f\tx\n-\u00184\u0013;Z3\u001f!Z4\u00156\u001d=\bx\u000e0\u001b6Z=\u0002(\u001f;\u000e=\u001ev"
            )
         );
      }

      System.arraycopy(abyte1, 0, abyte, abyte.length - abyte1.length, abyte1.length);
      return abyte;
   }

   public sprfyj(sprqdk sprqdk) {
      this.spr_u2031_ = sprqdk;
   }
}
