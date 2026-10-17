package com.spire.presentation.packages;


import com.spire.presentation.packages.sprflh;
import com.spire.presentation.packages.sprjrh;
import com.spire.presentation.packages.sprkqe;
import com.spire.presentation.packages.sprlzz;
import com.spire.presentation.packages.sprmhba;
import com.spire.presentation.packages.spryye;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public final class sprnuk extends spryye {
   private final sprflh spr_u201D_;
   public static final int spr_u2031_ = 32;

   public sprnuk(InputStream inputstream) throws IOException {
      super(false);
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (32 != sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, abyte)) {
         throw new EOFException(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("AoB\u0000aNgOqNpEvE`\u0000mN$MmD`La\u0000kF$e`\u00121\u00155\u0019$PqBhIg\u0000oE}"));
      }

      this.spr_u201D_ = spr_u253E__u2440_/* $VF was: spr┾⑀ */(abyte, 0);
   }

   public void spr_u2587__u2444_/* $VF was: spr▇⑄ */(byte[] abyte, int i) {
      sprjrh.spr_u233E__u233C_/* $VF was: spr⌾⌼ */(this.spr_u201D_, abyte, i);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte, 0);
      return abyte;
   }

   public boolean spr_u2516__u2446_/* $VF was: spr┖⑆ */(int i, byte[] abyte, byte[] abyte1, int j, int k, byte[] abyte2, int l) {
      switch (i) {
         case 0:

            if (null != abyte) {
               throw new IllegalArgumentException(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("gT|"));
            } else {
               return sprjrh.spr_u2556__u233B_/* $VF was: spr╖⌻ */(abyte2, l, this.spr_u201D_, abyte1, j, k);
            }
         case 1:
            if (null == abyte) {
               throw new NullPointerException(sprmhba.spr_u2156__u201C_/* $VF was: spr⅖“ */("bf1}b%&d+k*qeg %+p)i"));
            } else {
               if (abyte.length > 255) {
                  throw new IllegalArgumentException(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("gT|"));
               }

               return sprjrh.spr_u2447__u233B_/* $VF was: spr⑇⌻ */(abyte2, l, this.spr_u201D_, abyte, abyte1, j, k);
            }
         case 2:
            if (null == abyte) {
               throw new NullPointerException(sprmhba.spr_u2156__u201C_/* $VF was: spr⅖“ */("bf1}b%&d+k*qeg %+p)i"));
            } else if (abyte.length > 255) {
               throw new IllegalArgumentException(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("gT|"));
            } else {
               if (64 != k) {
                  throw new IllegalArgumentException(sprmhba.spr_u2156__u201C_/* $VF was: spr⅖“ */("(v\"I k"));
               }

               return sprjrh.spr_u233C__u233B_/* $VF was: spr⌼⌻ */(abyte2, l, this.spr_u201D_, abyte, abyte1, j);
            }
         default:
            throw new IllegalArgumentException("algorithm");
      }
   }

   public sprnuk(sprflh sprflh) {
      super(false);
      if (sprflh == null) {
         throw new NullPointerException(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007tUfLmCTOmNp\u0007$CeNjOp\u0000fE$NqLh"));
      }

      this.spr_u201D_ = sprflh;
   }

   public sprnuk(byte[] abyte) {
      this(spr_u250A__u2446_/* $VF was: spr┊⑆ */(abyte), 0);
   }

   public sprnuk(byte[] abyte, int i) {
      super(false);
      this.spr_u201D_ = spr_u253E__u2440_/* $VF was: spr┾⑀ */(abyte, i);
   }

   private static /* synthetic */ sprflh spr_u253E__u2440_(byte[] arg0, int arg1) {
        sprflh sprflh2 = sprjrh.spr_u2109__u2339_((byte[])arg0, (int)arg1);
        if (sprflh2 == null) {
            throw new IllegalArgumentException(sprmhba.spr_u2156__u201C_((String)",k3d)l!%5p'i,fen |"));
        }
        return sprflh2;
    }


       private static /* synthetic */ byte[] spr_u250A__u2446_(byte[] arg0) {
        if (arg0.length != 32) {
            throw new IllegalArgumentException(sprmhba.spr_u2156__u201C_("\"'p#\"eh0v1%-d3`ei k\"q-%v7"));
        }
        return arg0;
    }
}
