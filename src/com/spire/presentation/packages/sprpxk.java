package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdtd;
import com.spire.presentation.packages.sprkqe;
import com.spire.presentation.packages.sprmze;
import com.spire.presentation.packages.sprveh;
import com.spire.presentation.packages.spryye;
import com.spire.presentation.packages.sprzmh;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public final class sprpxk extends spryye {
   private final sprveh spr_u201D_;
   public static final int spr_u2031_ = 57;

   public sprpxk(InputStream inputstream) throws IOException {
      super(false);
      byte[] abyte1 = new byte[57];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (57 != sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, abyte)) {
         throw new EOFException(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("nGm(NfHg^f_mYmO(Bf\u000beBlOdN(Dn\u000bMO<\u001f0\u000bx^jGaH(@mR"));
      }

      this.spr_u201D_ = spr_u253E__u2440_/* $VF was: spr┾⑀ */(abyte, 0);
   }

   public boolean spr_u2516__u2446_/* $VF was: spr┖⑆ */(int i, byte[] abyte, byte[] abyte1, int j, int k, byte[] abyte2, int l) {
      switch (i) {
         case 0:

            if (null == abyte) {
               throw new NullPointerException(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("|'/<|d8%5*40{&>d517("));
            } else if (abyte.length > 255) {
               throw new IllegalArgumentException(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("H|S"));
            } else {
               return sprzmh.spr_u3028__u2339_/* $VF was: spr〨⌹ */(abyte2, l, this.spr_u201D_, abyte, abyte1, j, k);
            }
         case 1:
            if (null == abyte) {
               throw new NullPointerException(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("|'/<|d8%5*40{&>d517("));
            } else if (abyte.length > 255) {
               throw new IllegalArgumentException(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("H|S"));
            } else {
               if (64 != k) {
                  throw new IllegalArgumentException(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("67<\b>*"));
               }

               return sprzmh.spr_u2545__u233A_/* $VF was: spr╅⌺ */(abyte2, l, this.spr_u201D_, abyte, abyte1, j);
            }
         default:
            throw new IllegalArgumentException("algorithm");
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte[] abyte1 = new byte[57];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte, 0);
      return abyte;
   }

   public sprpxk(sprveh sprveh) {
      super(false);
      if (sprveh == null) {
         throw new NullPointerException(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/[}IdBk{gBf_/\u000bkJfEg_(Im\u000bf^dG"));
      }

      this.spr_u201D_ = sprveh;
   }

   public sprpxk(byte[] abyte) {
      this(spr_u250A__u2446_/* $VF was: spr┊⑆ */(abyte), 0);
   }

   public void spr_u2587__u2444_/* $VF was: spr▇⑄ */(byte[] abyte, int i) {
      sprzmh.spr_u2500__u233A_/* $VF was: spr─⌺ */(this.spr_u201D_, abyte, i);
   }

   public sprpxk(byte[] abyte, int i) {
      super(false);
      this.spr_u201D_ = spr_u253E__u2440_/* $VF was: spr┾⑀ */(abyte, i);
   }

   private static /* synthetic */ sprveh spr_u253E__u2440_(byte[] arg0, int arg1) {
        sprveh sprveh2 = sprzmh.spr_u2109__u2339_((byte[])arg0, (int)arg1);
        if (sprveh2 == null) {
            throw new IllegalArgumentException(sprmze.spr_u2156__u201C_((String)"2*-%7-?d+19(2'{/>="));
        }
        return sprveh2;
    }


       private static /* synthetic */ byte[] spr_u250A__u2446_(byte[] arg0) {
        if (arg0.length != 57) {
            throw new IllegalArgumentException(sprmze.spr_u2156__u201C_("c91=c{).7/d3%-!{(>*<03dns"));
        }
        return arg0;
    }
}
