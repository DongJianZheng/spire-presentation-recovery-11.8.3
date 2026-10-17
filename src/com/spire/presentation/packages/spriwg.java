package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.security.PrivateKey;

public class spriwg implements sprti {
   public final sprktg spr_u203C_;
   public final java.security.PrivateKey spr_u201D_;

   public final int spr_u2031_;

   public spriwg(sprktg sprktg, PrivateKey privatekey) {
      this.spr_u203C_ = sprktg;
      this.spr_u201D_ = privatekey;
      this.spr_u2031_ = sprktg.spr_u2523__u2326_/* $VF was: spr┣⌦ */(this.spr_u203C_, this.spr_u201D_);
   }

   @Override
   public sprbg spr_u2593__u2013_/* $VF was: spr▓– */(sproam sproam, spraxg spraxg) throws sprtqg {
      return sprktg.spr_u250C__u2326_/* $VF was: spr┌⌦ */(this.spr_u203C_).spr_u2018__u232B_/* $VF was: spr‘⌫ */(sproam, spraxg);
   }

   @Override
   public sprbg spr_u2579__u2013_/* $VF was: spr╹– */(sprojm sprojm, spraxg spraxg) throws sprtqg {
      return sprktg.spr_u250C__u2326_/* $VF was: spr┌⌦ */(this.spr_u203C_).spr_u2031__u232B_/* $VF was: spr‱⌫ */(sprojm, spraxg);
   }

   @Override
   public sprbg spr_u233C__u00AC_/* $VF was: spr⌼¬ */(boolean i, int j, byte[] abyte) throws sprtqg {
      return sprktg.spr_u2522__u2326_/* $VF was: spr┢⌦ */(this.spr_u203C_).spr_u233C__u00AC_/* $VF was: spr⌼¬ */((boolean)i, j, abyte);
   }

   @Override
   public byte[] spr_u2546__u2013_/* $VF was: spr╆– */(int i, byte[][] abyte) throws sprtqg {
      if (i == 18) {
         throw new sprtqg(
            DocumentEditException.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "n%o.\u000b\u0014N\u0017^\u000fY\u0003XF^\u0015NFD\u0000\u000b6l6{\u0014B\u0010J\u0012N-N\u001f\u000b\u0000D\u0014\u000b\u0002N\u0005Y\u001f[\u0012B\tE"
            )
         );
      } else {
         return sprktg.spr_u2521__u2326_/* $VF was: spr┡⌦ */(this.spr_u203C_, i, this.spr_u201D_, this.spr_u2031_, abyte);
      }
   }
}
