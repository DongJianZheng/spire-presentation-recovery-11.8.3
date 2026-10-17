package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprcrk implements sproh {
   private final sprkik spr_u203C_;
   private sprjs spr_u201D_;
   private final int spr_u2031_;

   @Override
   public byte[] spr_u00AC__u00AC_/* $VF was: spr¬¬ */(byte[] abyte) {
      BigInteger biginteger = this.spr_u203C_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      BigInteger biginteger1 = this.spr_u203C_.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
      BigInteger biginteger2 = new BigInteger(1, abyte).modPow(biginteger1, biginteger);
      return spratk.spr_u2540__u2447_/* $VF was: spr╀⑇ */(this.spr_u201D_, biginteger, biginteger2, this.spr_u2031_);
   }

   public sprcrk(sprkik sprkik, int i, sprjs sprjs) {
      if (!sprkik.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u00159\u00111\u00135G;\u0002)G\"\u0002!\u00129\u00155\u0003p\u0001?\u0015p\u0002>\u0004\"\u001e \u00139\b>")
         );
      }

      this.spr_u203C_ = sprkik;
      this.spr_u2031_ = i;
      this.spr_u201D_ = sprjs;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u007f\u0004g A"),
            sprrkl.spr_u2446__u246B_/* $VF was: spr⑆⑫ */(this.spr_u203C_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()),
            sprkik,
            spriil.spr_u2019_
         )
      );
   }

   @Override
   public int spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */() {
      return (this.spr_u203C_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength() + 7) / 8;
   }
}
