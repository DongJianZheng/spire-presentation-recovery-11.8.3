package com.spire.presentation.packages;

import java.security.PrivateKey;

public class sprqsg implements sprti {
   public final sprktg spr_u201D_;
   public final sprmah spr_u2031_;

   @Override
   public byte[] spr_u2546__u2013_/* $VF was: spr╆– */(int i, byte[][] abyte) throws sprtqg {
      if (i == 18) {
         return sprktg.spr_u2536__u2326_/* $VF was: spr┶⌦ */(this.spr_u201D_, sprktg.spr_u251F__u2326_/* $VF was: spr┟⌦ */(this.spr_u201D_), this.spr_u2031_, abyte);
      }

      PrivateKey privatekey = sprktg.spr_u251F__u2326_/* $VF was: spr┟⌦ */(this.spr_u201D_).spr_u258F__u2326_/* $VF was: spr▏⌦ */(this.spr_u2031_);
      int j = sprktg.spr_u2523__u2326_/* $VF was: spr┣⌦ */(this.spr_u201D_, privatekey);
      return sprktg.spr_u2521__u2326_/* $VF was: spr┡⌦ */(this.spr_u201D_, i, privatekey, j, abyte);
   }

   @Override
   public sprbg spr_u2593__u2013_/* $VF was: spr▓– */(sproam sproam, spraxg spraxg) throws sprtqg {
      return sprktg.spr_u250C__u2326_/* $VF was: spr┌⌦ */(this.spr_u201D_).spr_u2018__u232B_/* $VF was: spr‘⌫ */(sproam, spraxg);
   }

   @Override
   public sprbg spr_u2579__u2013_/* $VF was: spr╹– */(sprojm sprojm, spraxg spraxg) throws sprtqg {
      return sprktg.spr_u250C__u2326_/* $VF was: spr┌⌦ */(this.spr_u201D_).spr_u2031__u232B_/* $VF was: spr‱⌫ */(sprojm, spraxg);
   }

   public sprqsg(sprktg sprktg, sprmah sprmah) {
      this.spr_u201D_ = sprktg;
      this.spr_u2031_ = sprmah;
   }

   @Override
   public sprbg spr_u233C__u00AC_/* $VF was: spr⌼¬ */(boolean i, int j, byte[] abyte) throws sprtqg {
      return sprktg.spr_u2522__u2326_/* $VF was: spr┢⌦ */(this.spr_u201D_).spr_u233C__u00AC_/* $VF was: spr⌼¬ */((boolean)i, j, abyte);
   }
}
