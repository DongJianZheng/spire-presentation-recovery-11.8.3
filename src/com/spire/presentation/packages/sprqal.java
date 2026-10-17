package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprqal implements sprii, sprck {
   public sprqxk spr_u203C_;
   public SecureRandom spr_u201D_;
   public final String spr_u2031_;

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      BigInteger biginteger;
      int i;
      int j = (i = (biginteger = this.spr_u203C_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()).bitLength()) >>> 2;
      int k = i;

      while (true) {
         BigInteger biginteger1 = sprhdf.spr_u203B__u222D_/* $VF was: spr※∭ */(k, this.spr_u201D_);
         if (this.spr_u2013__u2447_/* $VF was: spr–⑇ */(biginteger1, biginteger)) {
            k = i;
         } else {
            if (sprdvh.spr_u2592__u203B_/* $VF was: spr▒※ */(biginteger1) >= j) {
               spreuh spreuh = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */().spr_u2545__u2013_/* $VF was: spr╅– */(this.spr_u203C_.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger1);
               return new sprsil(new sprnzk(spreuh, this.spr_u203C_), new sprzuk(biginteger1, this.spr_u203C_));
            }

            k = i;
         }
      }
   }

   public sprfe spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprzph();
   }

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      sprftk sprftkx;
      sprftk sprftkx__local40_14 = sprftkx = (sprftk)sprgye;
      this.spr_u201D_ = sprftkx__local40_14.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u203C_ = sprftkx__local40_14.spr_u2121__uFE3B_/* $VF was: spr℡︻ */();
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(this.spr_u2031_, sprrkl.spr_u2587__u244A_/* $VF was: spr▇⑊ */(this.spr_u203C_.spr_u00AC__u203C_/* $VF was: spr¬‼ */()), sprftkx__local40_14.spr_u2121__uFE3B_/* $VF was: spr℡︻ */(), spriil.spr_u2018_)
      );
   }

   public boolean spr_u2013__u2447_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprck.spr_u2031_;
      int recoveredValue1 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue0));
      if (recoveredValue1 < 0) {
         return ((1 & 1) != 0);
      } else {
         int recoveredValue2 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(arg1));
         if (recoveredValue2 < 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   public sprqal(String s) {
      this.spr_u2031_ = s;
   }

   public sprqal() {
      this(sprkep.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016N\u0018h*J6c"));
   }
}
