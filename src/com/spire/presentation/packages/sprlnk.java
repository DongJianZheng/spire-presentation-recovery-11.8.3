package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public final class sprlnk extends spryye {
   private final byte[] spr_u201D_;
   public static final int spr_u2031_ = 56;

   public sprlnk(byte[] abyte, int i) {
      super(false);
      byte[] abyte1 = new byte[56];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u201D_, 0, 56);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public void spr_u2587__u2444_/* $VF was: spr▇⑄ */(byte[] abyte, int i) {
      System.arraycopy(this.spr_u201D_, 0, abyte, i, 56);
   }

   public sprlnk(InputStream inputstream) throws IOException {
      super(false);
      byte[] abyte = new byte[56];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      if (56 != sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, this.spr_u201D_)) {
         throw new EOFException(
            spryrb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "g+dDG\nA\u000bW\nV\u0001P\u0001FDK\n\u0002\tK\u0000F\bGDM\u0002\u0002<\u0016P\u001aDR\u0011@\bK\u0007\u0002\u000fG\u001d"
            )
         );
      }
   }

   public sprlnk(byte[] abyte) {
      this(spr_u250A__u2446_/* $VF was: spr┊⑆ */(abyte), 0);
   }


       private static /* synthetic */ byte[] spr_u250A__u2446_(byte[] arg0) {
        if (arg0.length != 56) {
            throw new IllegalArgumentException(sprmoo.spr_u2156__u201C_("\u0004\u0017V\u0013\u0004UN\u0000P\u0001\u0003\u001dB\u0003FUO\u0010M\u0012W\u001d\u0003@\u0015"));
        }
        return arg0;
    }
}
