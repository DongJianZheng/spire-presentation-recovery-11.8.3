package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class spratk implements sprxk {
   private SecureRandom spr_u2020_;
   private sprjs spr_u2026_;
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(0L);
   private final int spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(1L);

   public static byte[] spr_u2540__u2447_/* $VF was: spr╀⑇ */(sprjs sprjs, BigInteger biginteger, BigInteger biginteger1, int i) {
      byte[] abyte = sprhdf.spr_u2517__u201D_/* $VF was: spr┗” */((biginteger.bitLength() + 7) / 8, biginteger1);
      sprjs.spr_u2590__u2013_/* $VF was: spr▐– */(new sprook(abyte, null));
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprjs.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte1, 0, abyte1.length);
      return abyte1;
   }

   @Override
   public sprki spr_u2247__u00AC_/* $VF was: spr≇¬ */(spryye spryye) {
      sprkik sprkik;
      if ((sprkik = (sprkik)spryye).spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "@\u0007R\u001eY\u0011\u0010\u0019U\u000b\u0010\u0000U\u0003E\u001bB\u0017TRV\u001dBRU\u001cS\u0000I\u0002D\u001b_\u001c"
            )
         );
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("x0k(O\u000e"), sprrkl.spr_u2446__u246B_/* $VF was: spr⑆⑫ */(sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()), sprkik, spriil.spr_u201D_)
      );
      BigInteger biginteger = sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      BigInteger biginteger1 = sprkik.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
      BigInteger biginteger2;
      BigInteger biginteger3 = (biginteger2 = sprhdf.spr_u2109__u201D_/* $VF was: spr℉” */(spr_u203C_, biginteger.subtract(spr_u2031_), this.spr_u2020_)).modPow(biginteger1, biginteger);
      byte[] abyte = sprhdf.spr_u2517__u201D_/* $VF was: spr┗” */((biginteger.bitLength() + 7) / 8, biginteger3);
      return new sprbtk(spr_u2540__u2447_/* $VF was: spr╀⑇ */(this.spr_u2026_, biginteger, biginteger2, this.spr_u201D_), abyte);
   }

   public spratk(int i, sprjs sprjs, SecureRandom securerandom) {
      this.spr_u201D_ = i;
      this.spr_u2026_ = sprjs;
      this.spr_u2020_ = securerandom;
   }
}
