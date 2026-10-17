package com.spire.presentation.packages;

import java.io.OutputStream;
import javax.crypto.Mac;

public class sprkxa implements sprha {
   public final javax.crypto.Mac spr_u2026_;
   public final char[] spr_u203C_;
   public final byte[] spr_u201D_;
   public final sprscb spr_u2031_;

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprdbd(this.spr_u2026_);
   }

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new spreya(this.spr_u250C_/* $VF was: spr┌ */(), sprbyca.spr_u2042__u2030_/* $VF was: spr⁂‰ */(this.spr_u203C_));
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return new sprije(sprscb.spr_u2535__u203B_/* $VF was: spr┵※ */(this.spr_u2031_), new sprfbe(this.spr_u201D_, sprscb.spr_u2538__u203B_/* $VF was: spr┸※ */(this.spr_u2031_)));
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2026_.doFinal();
   }

   public sprkxa(sprscb sprscb, byte[] abyte, Mac mac, char[] achar) {
      this.spr_u2031_ = sprscb;
      this.spr_u201D_ = abyte;
      this.spr_u2026_ = mac;
      this.spr_u203C_ = achar;
   }
}
