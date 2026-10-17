package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;

public final class sprbyk extends spryye {
   private sprnuk spr_u2026_;
   public static final int spr_u203C_ = 32;
   private final byte[] spr_u201D_;
   public static final int spr_u2031_ = 64;

   public sprbyk(byte[] abyte) {
      this(spr_u250A__u2446_/* $VF was: spr┊⑆ */(abyte), 0);
   }

   public sprbyk(InputStream inputstream) throws IOException {
      super(true);
      byte[] abyte = new byte[32];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      if (32 != sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, this.spr_u201D_)) {
         throw new EOFException(sprkiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0000^o}!{ m!l*j*|oq!8\"q+|#}ow)8\n|}-z)v8?j&n.l*8$}6"));
      }
   }

   public void spr_u2587__u2444_/* $VF was: spr▇⑄ */(byte[] abyte, int i) {
      System.arraycopy(this.spr_u201D_, 0, abyte, i, 32);
   }

   public sprbyk(SecureRandom securerandom) {
      super(true);
      byte[] abyte = new byte[32];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      sprjrh.spr_u252B__u233A_/* $VF was: spr┫⌺ */(securerandom, this.spr_u201D_);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public void spr_u257C__u2446_/* $VF was: spr╼⑆ */(int i, byte[] abyte, byte[] abyte1, int j, int k, byte[] abyte2, int l) {
      sprnuk sprnuk = this.spr_u00A9__u2446_/* $VF was: spr©⑆ */();
      byte[] abyte4 = new byte[32];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      sprnuk.spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte3, 0);
      switch (i) {
         case 0:

            if (null != abyte) {
               throw new IllegalArgumentException(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" X;"));
            } else {
               sprjrh.spr_u3027__u233A_/* $VF was: spr〧⌺ */(this.spr_u201D_, 0, abyte3, 0, abyte1, j, k, abyte2, l);
               return;
            }
         case 1:
            if (null == abyte) {
               throw new NullPointerException(sprkiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?,l7?o{.v!w;8-}ov:t#"));
            } else {
               if (abyte.length > 255) {
                  throw new IllegalArgumentException(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" X;"));
               }

               sprjrh.spr_u25A5__u2339_/* $VF was: spr▥⌹ */(this.spr_u201D_, 0, abyte3, 0, abyte, abyte1, j, k, abyte2, l);
               return;
            }
         case 2:
            if (null == abyte) {
               throw new NullPointerException(sprkiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?,l7?o{.v!w;8-}ov:t#"));
            } else if (abyte.length > 255) {
               throw new IllegalArgumentException(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" X;"));
            } else {
               if (64 != k) {
                  throw new IllegalArgumentException(sprkiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("u<\u007f\u0003}!"));
               }

               sprjrh.spr_u222D__u233B_/* $VF was: spr∭⌻ */(this.spr_u201D_, 0, abyte3, 0, abyte, abyte1, j, abyte2, l);
               return;
            }
         default:
            throw new IllegalArgumentException("algorithm");
      }
   }

   public sprnuk spr_u00A9__u2446_/* $VF was: spr©⑆ */() {
      synchronized (this.spr_u201D_) {
         if (null == this.spr_u2026_) {
            this.spr_u2026_ = new sprnuk(sprjrh.spr_u2585__u233A_/* $VF was: spr▅⌺ */(this.spr_u201D_, 0));
         }

         return this.spr_u2026_;
      }
   }

   public sprbyk(byte[] abyte, int i) {
      super(true);
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u201D_, 0, 32);
   }

   /** @deprecated */
   public void spr_u2020__u2446_/* $VF was: spr†⑆ */(int i, sprnuk sprnuk, byte[] abyte, byte[] abyte1, int j, int k, byte[] abyte2, int l) {
      this.spr_u257C__u2446_/* $VF was: spr╼⑆ */(i, abyte, abyte1, j, k, abyte2, l);
   }


    private static  byte[] spr_u250A__u2446_(byte[] arg0) {
        if (arg0.length != 32) {
            throw new IllegalArgumentException(sprouaa.spr_u2156__u201C_("dN6Jd\f.Y0XcD\"Z&\f/I-K7Dc_u001F_q"));
        }
        return arg0;
    }
}
