package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprkmk implements sprys {
   public static final sprkmk spr_u2031_ = new sprkmk();

   public BigInteger spr_u2535__u2446_/* $VF was: spr┵⑆ */(BigInteger biginteger, BigInteger biginteger1) {
      if (biginteger1.signum() >= 0 && (null == biginteger || biginteger1.compareTo(biginteger) < 0)) {
         return biginteger1;
      } else {
         throw new IllegalArgumentException(sprvfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tS3G:\u00120G+\u00120T\u007f@>\\8W"));
      }
   }

   @Override
   public byte[] spr_u2158__u2013_/* $VF was: spr⅘– */(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) throws IOException {
      sprrvm sprrvm = new sprrvm();
      this.spr_u25D1__u2444_/* $VF was: spr◑⑄ */(biginteger, sprrvm, biginteger1);
      this.spr_u25D1__u2444_/* $VF was: spr◑⑄ */(biginteger, sprrvm, biginteger2);
      return new sprcen(sprrvm).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
   }

   public BigInteger spr_u2585__u2446_/* $VF was: spr▅⑆ */(BigInteger biginteger, sprszm sprszm, int i) {
      return this.spr_u2535__u2446_/* $VF was: spr┵⑆ */(biginteger, ((sprktm)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i)).spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u25D1__u2444_/* $VF was: spr◑⑄ */(BigInteger biginteger, sprrvm sprrvm, BigInteger biginteger1) {
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2535__u2446_/* $VF was: spr┵⑆ */(biginteger, biginteger1)));
   }

   @Override
   public BigInteger[] spr_u2517__u2013_/* $VF was: spr┗– */(BigInteger biginteger, byte[] abyte) throws IOException {
      sprszm sprszm;
      if ((sprszm = (sprszm)sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u2339_/* $VF was: spr⌹ */() == 2) {
         BigInteger biginteger1 = this.spr_u2585__u2446_/* $VF was: spr▅⑆ */(biginteger, sprszm, 0);
         BigInteger biginteger2 = this.spr_u2585__u2446_/* $VF was: spr▅⑆ */(biginteger, sprszm, 1);
         if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2158__u2013_/* $VF was: spr⅘– */(biginteger, biginteger1, biginteger2), abyte)) {
            BigInteger[] abiginteger = new BigInteger[2];
            boolean flag = true;
            abiginteger[0] = biginteger1;
            abiginteger[1] = biginteger2;
            return abiginteger;
         }
      }

      throw new IllegalArgumentException(sprmpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001d.\u001a-\u000e/\u0019&\\1\u0015%\u0012#\b7\u000e'"));
   }
}
