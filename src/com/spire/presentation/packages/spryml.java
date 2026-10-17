package com.spire.presentation.packages;

import java.math.BigInteger;

public class spryml implements spruy {
   private sprwsk spr_u203C_;
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(1L);
   private sprquk spr_u2031_;

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return (this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() + 7) / 8;
   }

   @Override
   public BigInteger spr_u2531__u2013_/* $VF was: spr┱– */(sprbj sprbj) {
      sprryk sprryk;
      if (!(sprryk = (sprryk)sprbj).spr_u25D1_/* $VF was: spr◑ */().equals(this.spr_u203C_)) {
         throw new IllegalArgumentException(
            sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5B\u0017M\u0018N\\c\u0014G\u001dF\u0010EQ[\u0004I\u001dB\u0012\u000b\u001aN\b\u000b\u0019J\u0002\u000b\u0006Y\u001eE\u0016\u000b\u0001J\u0003J\u001cN\u0005N\u0003X_"
            )
         );
      }

      BigInteger biginteger = this.spr_u203C_.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      BigInteger biginteger1;
      if ((biginteger1 = sprryk.spr_u3181_()) != null && biginteger1.compareTo(spr_u201D_) > 0 && biginteger1.compareTo(biginteger.subtract(spr_u201D_)) < 0) {
         BigInteger biginteger2;
         if ((biginteger2 = biginteger1.modPow(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), biginteger)).equals(spr_u201D_)) {
            throw new IllegalStateException(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"C\u0010Y\u0014OQ@\u0014RQH\u0010EV_QI\u0014\u000b@"));
         } else {
            return biginteger2;
         }
      } else {
         throw new IllegalArgumentException(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("VLtC{@?mwI~HsK2UgG~Lq\u0005y@k\u0005{V2RwDy"));
      }
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      spryye spryye;
      if (!((sprbj instanceof sprbgk ? (spryye = (spryye)((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */()) : (spryye = (spryye)sprbj)) instanceof sprquk)) {
         throw new IllegalArgumentException(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("VmWKuL|@2@jUwFfV2aZu`LdDf@Y@kusWsHwQwWa"));
      }

      this.spr_u2031_ = (sprquk)spryye;
      this.spr_u203C_ = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */();
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhgl.spr_u25CF__u246B_/* $VF was: spr●⑫ */(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5c3"), this.spr_u2031_));
   }
}
