package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprwml {
   private sprwsk spr_u2020_;
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(1L);
   private BigInteger spr_u203C_;
   private sprquk spr_u201D_;
   private SecureRandom spr_u2031_;

   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      spryye spryyex;
      spryye spryye;
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk = (sprbgk)sprbj;
         this.spr_u2031_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         spryye = spryyex = (spryye)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
      } else {
         this.spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         spryye = spryyex = (spryye)sprbj;
      }

      if (!(spryye instanceof sprquk)) {
         throw new IllegalArgumentException(
            spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n!\u000b\u0007)\u0000 \fn\f6\u0019+\n:\u001an-\u00069<\u00008\b:\f\u0005\f79/\u001b/\u0004+\u001d+\u001b=")
         );
      }

      this.spr_u201D_ = (sprquk)spryyex;
      this.spr_u2020_ = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */();
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhgl.spr_u25CF__u246B_/* $VF was: spr●⑫ */(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014!"), this.spr_u201D_));
   }

   public BigInteger spr_u2155__u244A_/* $VF was: spr⅕⑊ */(sprryk sprryk, BigInteger biginteger) {
      if (!sprryk.spr_u25D1_/* $VF was: spr◑ */().equals(this.spr_u2020_)) {
         throw new IllegalArgumentException(
            spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\n\u0000(\u000f'\fc!+\u0005\"\u0004/\u0007n\u0019;\u000b\"\u0000-I%\f7I&\b=I9\u001b!\u0007)I>\b<\b#\f:\f<\u001a`"
            )
         );
      }

      BigInteger biginteger1 = this.spr_u2020_.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      BigInteger biginteger2;
      if ((biginteger2 = sprryk.spr_u3181_()) != null && biginteger2.compareTo(spr_u2026_) > 0 && biginteger2.compareTo(biginteger1.subtract(spr_u2026_)) < 0) {
         BigInteger biginteger3;
         if ((biginteger3 = biginteger2.modPow(this.spr_u203C_, biginteger1)).equals(spr_u2026_)) {
            throw new IllegalStateException(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0001/\u001b+\rn\u0002+\u0010n\n/\u0007i\u001dn\u000b+I\u007f"));
         } else {
            return biginteger.modPow(this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), biginteger1).multiply(biginteger3).mod(biginteger1);
         }
      } else {
         throw new IllegalArgumentException(
            sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("-9\u000f6\u00005D\u0018\f<\u0005=\b>I \u001c2\u00059\np\u00025\u0010p\u0000#I'\f1\u0002")
         );
      }
   }

   public BigInteger spr_u2531__u21A1_/* $VF was: spr┱↡ */() {
      sprrrk sprrrk = new sprrrk();
      sprrrk.spr_u253A_/* $VF was: spr┺ */(new sprpqk(this.spr_u2031_, this.spr_u2020_));
      sprsil sprsil = sprrrk.spr_u2503_/* $VF was: spr┃ */();
      this.spr_u203C_ = ((sprquk)sprsil.spr_u252B_/* $VF was: spr┫ */()).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      return ((sprryk)sprsil.spr_u2155_/* $VF was: spr⅕ */()).spr_u3181_();
   }
}
