package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;

public final class sprhzk extends spryye {
   public static final int spr_u2026_ = 57;
   private sprpxk spr_u203C_;
   private final byte[] spr_u201D_;
   public static final int spr_u2031_ = 114;

   public sprhzk(InputStream inputstream) throws IOException {
      super(true);
      byte[] abyte = new byte[57];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      if (57 != sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, this.spr_u201D_)) {
         throw new EOFException(
            sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "&\u000b%d\u0006*\u0000+\u0016*\u0017!\u0011!\u0007d\n*C)\n \u0007(\u0006d\f\"C\u0001\u0007pW|C4\u0011-\u0015%\u0017!C/\u0006="
            )
         );
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public sprhzk(SecureRandom securerandom) {
      super(true);
      byte[] abyte = new byte[57];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      sprzmh.spr_u252B__u233A_/* $VF was: spr┫⌺ */(securerandom, this.spr_u201D_);
   }

   public void spr_u257C__u2446_/* $VF was: spr╼⑆ */(int i, byte[] abyte, byte[] abyte1, int j, int k, byte[] abyte2, int l) {
      sprpxk sprpxk = this.spr_u00A9__u2446_/* $VF was: spr©⑆ */();
      byte[] abyte4 = new byte[57];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      sprpxk.spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte3, 0);
      switch (i) {
         case 0:

            if (null == abyte) {
               throw new NullPointerException(sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */("D'\u0017<Dd\u0000%\r*\f0C&\u0006d\r1\u000f("));
            } else if (abyte.length > 255) {
               throw new IllegalArgumentException(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\\r"));
            } else {
               sprzmh.spr_u25A5__u2339_/* $VF was: spr▥⌹ */(this.spr_u201D_, 0, abyte3, 0, abyte, abyte1, j, k, abyte2, l);
               return;
            }
         case 1:
            if (null == abyte) {
               throw new NullPointerException(sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */("D'\u0017<Dd\u0000%\r*\f0C&\u0006d\r1\u000f("));
            } else if (abyte.length > 255) {
               throw new IllegalArgumentException(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\\r"));
            } else {
               if (64 != k) {
                  throw new IllegalArgumentException(sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e7\u0004\b\u0006*"));
               }

               sprzmh.spr_u222D__u233B_/* $VF was: spr∭⌻ */(this.spr_u201D_, 0, abyte3, 0, abyte, abyte1, j, abyte2, l);
               return;
            }
         default:
            throw new IllegalArgumentException("algorithm");
      }
   }

   /** @deprecated */
   public void spr_u252B__u2446_/* $VF was: spr┫⑆ */(int i, sprpxk sprpxk, byte[] abyte, byte[] abyte1, int j, int k, byte[] abyte2, int l) {
      this.spr_u257C__u2446_/* $VF was: spr╼⑆ */(i, abyte, abyte1, j, k, abyte2, l);
   }

   public void spr_u2587__u2444_/* $VF was: spr▇⑄ */(byte[] abyte, int i) {
      System.arraycopy(this.spr_u201D_, 0, abyte, i, 57);
   }

   public sprhzk(byte[] abyte) {
      this(spr_u250A__u2446_/* $VF was: spr┊⑆ */(abyte), 0);
   }

   public sprpxk spr_u00A9__u2446_/* $VF was: spr©⑆ */() {
      synchronized (this.spr_u201D_) {
         if (null == this.spr_u203C_) {
            this.spr_u203C_ = new sprpxk(sprzmh.spr_u2585__u233A_/* $VF was: spr▅⌺ */(this.spr_u201D_, 0));
         }

         return this.spr_u203C_;
      }
   }

   public sprhzk(byte[] abyte, int i) {
      super(true);
      byte[] abyte1 = new byte[57];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u201D_, 0, 57);
   }


       private static /* synthetic */ byte[] spr_u250A__u2446_(byte[] arg0) {
        if (arg0.length != 57) {
            throw new IllegalArgumentException(sprboj.spr_u2156__u201C_("-J\u007fN-\bg]y\\*@k^o\bfMdO~@*\u001d="));
        }
        return arg0;
    }
}
