package com.spire.presentation.packages;

import java.io.OutputStream;
import javax.crypto.Mac;

public class sprdya implements sprha {
   public final sprtzd spr_u2020_;
   public final javax.crypto.Mac spr_u2026_;
   public final char[] spr_u203C_;
   public final sprfbe spr_u201D_;
   public final sprrza spr_u2031_;

   public sprdya(sprrza sprrza, sprtzd sprtzd, sprfbe sprfbe, Mac mac, char[] achar) {
      this.spr_u2031_ = sprrza;
      this.spr_u2020_ = sprtzd;
      this.spr_u201D_ = sprfbe;
      this.spr_u2026_ = mac;
      this.spr_u203C_ = achar;
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return new sprije(this.spr_u2020_, this.spr_u201D_);
   }

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new spreya(this.spr_u250C_/* $VF was: spr┌ */(), sprbyca.spr_u2042__u2030_/* $VF was: spr⁂‰ */(this.spr_u203C_));
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2026_.doFinal();
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprdbd(this.spr_u2026_);
   }
}
