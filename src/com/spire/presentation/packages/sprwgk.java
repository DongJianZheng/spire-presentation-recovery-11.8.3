package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public final class sprwgk extends spryye {
   public static final int spr_u201D_ = 32;
   private final byte[] spr_u2031_;

   public sprwgk(InputStream inputstream) throws IOException {
      super(false);
      byte[] abyte = new byte[32];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      if (32 != sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, this.spr_u2031_)) {
         throw new EOFException(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("aTb;AuGtQuP~V~@;Mu\u0004vM\u007f@wA;K}\u0004C\u0016.\u0011*\u001d;TnFwMx\u0004pAb"));
      }
   }

   public sprwgk(byte[] abyte, int i) {
      super(false);
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u2031_, 0, 32);
   }

   public sprwgk(byte[] abyte) {
      this(spr_u250A__u2446_/* $VF was: spr┊⑆ */(abyte), 0);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public void spr_u2587__u2444_/* $VF was: spr▇⑄ */(byte[] abyte, int i) {
      System.arraycopy(this.spr_u2031_, 0, abyte, i, 32);
   }


       private static /* synthetic */ byte[] spr_u250A__u2446_(byte[] arg0) {
        if (arg0.length != 32) {
            throw new IllegalArgumentException(sprqve.spr_u2156__u201C_("\u00055W1\u0005wO\"Q#\u0002?C!GwN2L0V?\u0002d\u0010"));
        }
        return arg0;
    }
}
