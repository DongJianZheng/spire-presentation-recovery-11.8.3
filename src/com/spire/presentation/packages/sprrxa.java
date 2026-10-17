package com.spire.presentation.packages;

import java.io.OutputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;

public class sprrxa implements sproa {
   public final javax.crypto.Cipher spr_u2026_;
   public final sprghb spr_u203C_;
   public final sprije spr_u201D_;
   public final char[] spr_u2031_;

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }

   public sprrxa(sprghb sprghb, sprije sprije, Cipher cipher, char[] achar) {
      this.spr_u203C_ = sprghb;
      this.spr_u201D_ = sprije;
      this.spr_u2026_ = cipher;
      this.spr_u2031_ = achar;
   }

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return sprghb.spr_u25CF__u2042_/* $VF was: spr●⁂ */(this.spr_u203C_, this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */())
         ? new spreya(this.spr_u201D_, sprxsb.spr_u2444__u2031_/* $VF was: spr⑄‱ */(this.spr_u2031_))
         : new spreya(this.spr_u201D_, sprxsb.spr_u2042__u2030_/* $VF was: spr⁂‰ */(this.spr_u2031_));
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new CipherOutputStream(outputstream, this.spr_u2026_);
   }
}
