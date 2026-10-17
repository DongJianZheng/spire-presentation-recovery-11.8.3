package com.spire.presentation.packages;

import java.io.OutputStream;
import javax.crypto.CipherOutputStream;

public class sproab implements sproa {
   public final spruya spr_u201D_;
   public final sprije spr_u2031_;

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2031_;
   }

   public sproab(spruya spruya, sprije sprije) {
      this.spr_u201D_ = spruya;
      this.spr_u2031_ = sprije;
   }

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new sprgib(this.spr_u2031_, spruya.spr_u3020__u2042_/* $VF was: spr〠⁂ */(this.spr_u201D_));
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new CipherOutputStream(outputstream, spruya.spr_u252E__u203B_/* $VF was: spr┮※ */(this.spr_u201D_));
   }
}
