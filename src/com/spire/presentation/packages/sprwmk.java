package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sprhsh;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpoy;
import com.spire.presentation.packages.sprys;
import java.math.BigInteger;

public class sprwmk implements sprys {
   public static final sprwmk spr_u2031_ = new sprwmk();

   @Override
   public byte[] spr_u2158__u2013_/* $VF was: spr⅘– */(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      int i;
      byte[] abyte1 = new byte[(i = sprhdf.spr_u25A2__u222C_/* $VF was: spr▢∬ */(biginteger)) * 2];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u232C__u2446_/* $VF was: spr⌬⑆ */(biginteger, biginteger1, abyte, 0, i);
      this.spr_u232C__u2446_/* $VF was: spr⌬⑆ */(biginteger, biginteger2, abyte, i, i);
      return abyte1;
   }

   public BigInteger spr_u2517__u2444_/* $VF was: spr┗⑄ */(BigInteger biginteger, byte[] abyte, int i, int j) {
      byte[] abyte1 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, i + j);
      return this.spr_u2535__u2446_/* $VF was: spr┵⑆ */(biginteger, new BigInteger(1, abyte1));
   }

   public BigInteger spr_u2535__u2446_/* $VF was: spr┵⑆ */(BigInteger biginteger, BigInteger biginteger1) {
      if (biginteger1.signum() >= 0 && biginteger1.compareTo(biginteger) < 0) {
         return biginteger1;
      } else {
         throw new IllegalArgumentException(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00172-&$s.&5s.5a! =&6"));
      }
   }

   @Override
   public BigInteger[] spr_u2517__u2013_/* $VF was: spr┗– */(BigInteger biginteger, byte[] abyte) {
      int i = sprhdf.spr_u25A2__u222C_/* $VF was: spr▢∬ */(biginteger);
      if (abyte.length != i * 2) {
         throw new IllegalArgumentException(sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u007fq~vx|v2ysb2x|r}c`tqe2}w\u007fuez"));
      }

      BigInteger[] abiginteger = new BigInteger[2];
      boolean flag = true;
      abiginteger[0] = this.spr_u2517__u2444_/* $VF was: spr┗⑄ */(biginteger, abyte, 0, i);
      abiginteger[1] = this.spr_u2517__u2444_/* $VF was: spr┗⑄ */(biginteger, abyte, i, i);
      return abiginteger;
   }

   private /* synthetic */ void spr_u232C__u2446_(BigInteger arg0, BigInteger arg1, byte[] arg2, int arg3, int arg4) {
        byte[] byArray = this.spr_u2535__u2446_(arg0, arg1).toByteArray();
        int n = Math.max(0, byArray.length - arg4);
        int n2 = byArray.length - n;
        int n3 = arg4 - n2;
        int n4 = arg3;
        sproze.spr_u2557__u222C_((byte[])arg2, (int)n4, (int)(n4 + n3), (byte)0);
        System.arraycopy(byArray, n, arg2, arg3 + n3, n2);
    }
}
