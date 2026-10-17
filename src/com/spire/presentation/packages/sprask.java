package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprask implements sprii {
   private sprhxk spr_u2031_;

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u2031_ = (sprhxk)sprgye;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            sprcno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012q\u0006jf\nd\u000e\u001e[,y0P"),
            sprrkl.spr_u2446__u246B_/* $VF was: spr⑆⑫ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */()),
            this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */(),
            spriil.spr_u2018_
         )
      );
   }

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      spriyk spriyk = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */();
      SecureRandom securerandom = this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      BigInteger biginteger1 = spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      BigInteger biginteger = spriyk.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      BigInteger biginteger2 = spriyk.spr_u2026__u00A9_/* $VF was: spr…© */();
      byte b0 = 64;

      BigInteger biginteger3;
      do {
         while ((biginteger3 = sprhdf.spr_u203B__u222D_/* $VF was: spr※∭ */(256, securerandom)).signum() < 1) {
         }
      } while (biginteger3.compareTo(biginteger1) >= 0 || sprdvh.spr_u2592__u203B_/* $VF was: spr▒※ */(biginteger3) < b0);

      BigInteger biginteger4 = biginteger2.modPow(biginteger3, biginteger);
      return new sprsil(new sprmtk(biginteger4, spriyk), new sprzrk(biginteger3, spriyk));
   }
}
