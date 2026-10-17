package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;

public final class sprsfk extends spryye {
   public static final int spr_u203C_ = 56;
   public static final int spr_u201D_ = 56;
   private final byte[] spr_u2031_;

   public sprsfk(byte[] abyte, int i) {
      super(true);
      byte[] abyte1 = new byte[56];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u2031_, 0, 56);
   }

   public sprsfk(SecureRandom securerandom) {
      super(true);
      byte[] abyte = new byte[56];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      spruyh.spr_u252B__u233A_/* $VF was: spr┫⌺ */(securerandom, this.spr_u2031_);
   }

   public void spr_u3020__u2444_/* $VF was: spr〠⑄ */(sprlnk sprlnk, byte[] abyte, int i) {
      byte[] abyte2 = new byte[56];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprlnk.spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte1, 0);
      if (!spruyh.spr_u2446__u233C_/* $VF was: spr⑆⌼ */(this.spr_u2031_, 0, abyte1, 0, abyte, i)) {
         throw new IllegalStateException(sprplaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ffcjw30 27:79&w46;;73"));
      }
   }

   public sprsfk(InputStream inputstream) throws IOException {
      super(true);
      byte[] abyte = new byte[56];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      if (56 != sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, this.spr_u2031_)) {
         throw new EOFException(
            sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002}\u0001\u0012\"\\$]2\\3W5W#\u0012.\\g_.V#^\"\u0012(Tgjs\u0006\u007f\u00127@.D&F\"\u0012,W>")
         );
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public sprlnk spr_u00A9__u2446_/* $VF was: spr©⑆ */() {
      byte[] abyte1 = new byte[56];
      boolean flag = true;
      byte[] abyte = abyte1;
      spruyh.spr_uFE3B__u233A_/* $VF was: spr︻⌺ */(this.spr_u2031_, 0, abyte, 0);
      return new sprlnk(abyte, 0);
   }

   public sprsfk(byte[] abyte) {
      this(spr_u250A__u2446_/* $VF was: spr┊⑆ */(abyte), 0);
   }

   public void spr_u2587__u2444_/* $VF was: spr▇⑄ */(byte[] abyte, int i) {
      System.arraycopy(this.spr_u2031_, 0, abyte, i, 56);
   }


       private static /* synthetic */ byte[] spr_u250A__u2446_(byte[] arg0) {
        if (arg0.length != 56) {
            throw new IllegalArgumentException(sprpgp.spr_u2156__u201C_("`P2T`\u0012*G4FgZ&D\"\u0012+W)U3Zg\u0007q"));
        }
        return arg0;
    }
}
