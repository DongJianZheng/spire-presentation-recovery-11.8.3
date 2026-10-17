package com.spire.presentation.packages;

import javax.crypto.spec.IvParameterSpec;

public class sprnji extends IvParameterSpec {
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   public int spr_u3004__u233E_/* $VF was: spr〄⌾ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2523__u233E_/* $VF was: spr┣⌾ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public sprnji(byte[] abyte, int i) {
      this(abyte, i, null);
   }

   public byte[] spr_u2587__u2013_/* $VF was: spr▇– */() {
      return this.getIV();
   }

   public sprnji(byte[] abyte, int i, byte[] abyte1) {
      super(abyte);
      this.spr_u201D_ = i;
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
   }
}
