package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;

public final class spruek extends spryye {
   public static final int spr_u203C_ = 32;
   public static final int spr_u201D_ = 32;
   private final byte[] spr_u2031_;

   public void spr_u2587__u2444_/* $VF was: spr▇⑄ */(byte[] abyte, int i) {
      System.arraycopy(this.spr_u2031_, 0, abyte, i, 32);
   }

   public void spr_u2247__u2446_/* $VF was: spr≇⑆ */(sprwgk sprwgk, byte[] abyte, int i) {
      byte[] abyte2 = new byte[32];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprwgk.spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte1, 0);
      if (!sprhsh.spr_u2446__u233C_/* $VF was: spr⑆⌼ */(this.spr_u2031_, 0, abyte1, 0, abyte, i)) {
         throw new IllegalStateException(sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Sy>~:r+*l9n.f.e?+-j\"g.o"));
      }
   }

   public spruek(byte[] abyte) {
      this(spr_u250A__u2446_/* $VF was: spr┊⑆ */(abyte), 0);
   }

   public spruek(InputStream inputstream) throws IOException {
      super(true);
      byte[] abyte = new byte[32];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      if (32 != sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, this.spr_u2031_)) {
         throw new EOFException(sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0004Mkn%h$~%\u007f.y.okb%+&b/o'nkd-+\u00139~>z2k{9b=j?nk`.r"));
      }
   }

   public sprwgk spr_u00A9__u2446_/* $VF was: spr©⑆ */() {
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprhsh.spr_uFE3B__u233A_/* $VF was: spr︻⌺ */(this.spr_u2031_, 0, abyte, 0);
      return new sprwgk(abyte, 0);
   }

   public spruek(byte[] abyte, int i) {
      super(true);
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u2031_, 0, 32);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public spruek(SecureRandom securerandom) {
      super(true);
      byte[] abyte = new byte[32];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      sprhsh.spr_u252B__u233A_/* $VF was: spr┫⌺ */(securerandom, this.spr_u2031_);
   }


       private static /* synthetic */ byte[] spr_u250A__u2446_(byte[] arg0) {
        if (arg0.length != 32) {
            throw new IllegalArgumentException(sprfwe.spr_u2156__u201C_(")I{M)\u000bc^}_.Co]k\u000bbN`LzC.\u0018<"));
        }
        return arg0;
    }
}
