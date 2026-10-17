package com.spire.presentation.packages;

import java.io.OutputStream;
import javax.crypto.Cipher;

public class sprejg implements sprmh {
   public final sprrpg spr_u2026_;
   public final javax.crypto.Cipher spr_u203C_;
   public final sprddm spr_u201D_;
   public final char[] spr_u2031_;

   public sprejg(sprrpg sprrpg, sprddm sprddm, Cipher cipher, char[] achar) {
      this.spr_u2026_ = sprrpg;
      this.spr_u201D_ = sprddm;
      this.spr_u203C_ = cipher;
      this.spr_u2031_ = achar;
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new sprgek(outputstream, this.spr_u203C_);
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return sprrpg.spr_u2590__u2327_/* $VF was: spr▐⌧ */(this.spr_u2026_, this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */())
         ? new sprnfg(this.spr_u201D_, sprrpg.spr_u2042__u2327_/* $VF was: spr⁂⌧ */(this.spr_u2031_))
         : new sprnfg(this.spr_u201D_, sprrpg.spr_u2031__u2326_/* $VF was: spr‱⌦ */(this.spr_u2031_));
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }
}
