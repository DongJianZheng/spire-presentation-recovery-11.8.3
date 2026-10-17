package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprghk implements sprjp {
   public sprmuk spr_u201D_;
   public SecureRandom spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (i) {
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgkx;
            sprbgk sprbgkx__local15_20 = sprbgkx = (sprbgk)sprbj;
            this.spr_u2031_ = sprbgkx__local15_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u201D_ = (sprzuk)sprbgkx__local15_20.spr_u25D1_/* $VF was: spr◑ */();
         } else {
            this.spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            this.spr_u201D_ = (sprzuk)sprbj;
         }
      } else {
         this.spr_u201D_ = (sprnzk)sprbj;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprsmk.spr_u215A__u2444_/* $VF was: spr⅚⑄ */("ECGOST3410", this.spr_u201D_, (boolean)i));
   }

   @Override
   public BigInteger spr_u252D__u2013_/* $VF was: spr┭– */() {
      return this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
   }

   public sprfe spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprzph();
   }

   @Override
   public BigInteger[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      byte[] abyte1 = sproze.spr_u222D__u201D_/* $VF was: spr∭” */(abyte);
      BigInteger biginteger = new BigInteger(1, abyte1);
      sprqxk sprqxk;
      BigInteger biginteger1 = (sprqxk = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      BigInteger biginteger2 = ((sprzuk)this.spr_u201D_).spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprfe sprfe = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();

      BigInteger biginteger3;
      BigInteger biginteger4;
      BigInteger biginteger5;
      do {
         while ((biginteger5 = sprhdf.spr_u203B__u222D_/* $VF was: spr※∭ */(biginteger1.bitLength(), this.spr_u2031_)).equals(sprck.spr_u2020_)) {
         }
      } while (
         (biginteger3 = sprfe.spr_u2545__u2013_/* $VF was: spr╅– */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger5)
                  .spr_u253D__u203C_/* $VF was: spr┽‼ */()
                  .spr_u25A8__u203B_/* $VF was: spr▨※ */()
                  .spr_u2158__u203C_/* $VF was: spr⅘‼ */()
                  .mod(biginteger1))
               .equals(sprck.spr_u2020_)
            || (biginteger4 = biginteger5.multiply(biginteger).add(biginteger2.multiply(biginteger3)).mod(biginteger1)).equals(sprck.spr_u2020_)
      );

      BigInteger[] abiginteger = new BigInteger[2];
      boolean flag = true;
      abiginteger[0] = biginteger3;
      abiginteger[1] = biginteger4;
      return abiginteger;
   }

   @Override
   public boolean spr_u252E_(byte[] arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u222D__u201D_((byte[])(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue3 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue1));
      java.math.BigInteger recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmuk recoveredValue5 = ((com.spire.presentation.packages.sprghk)(this)).spr_u201D_;
      com.spire.presentation.packages.sprqxk recoveredValue6 = ((com.spire.presentation.packages.sprmuk)(recoveredValue5)).spr_u25D1_();
      java.math.BigInteger recoveredValue7 = ((com.spire.presentation.packages.sprqxk)(recoveredValue6)).spr_u2444__u00AC_();
      java.math.BigInteger recoveredValue8 = recoveredValue7;
      java.math.BigInteger recoveredValue9 = com.spire.presentation.packages.sprck.spr_u2031_;
      int recoveredValue10 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue9));
      if (recoveredValue10 < 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue11 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue8));
         if (recoveredValue11 < 0) {
            java.math.BigInteger recoveredValue12 = com.spire.presentation.packages.sprck.spr_u2031_;
            int recoveredValue13 = ((java.math.BigInteger)(arg2)).compareTo((java.math.BigInteger)(recoveredValue12));
            if (recoveredValue13 < 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue14 = ((java.math.BigInteger)(arg2)).compareTo((java.math.BigInteger)(recoveredValue8));
               if (recoveredValue14 < 0) {
                  java.math.BigInteger recoveredValue15 = com.spire.presentation.packages.sprhdf.spr_u2026__u222C_((java.math.BigInteger)(recoveredValue8), (java.math.BigInteger)(recoveredValue4));
                  java.math.BigInteger recoveredValue16 = recoveredValue15;
                  java.math.BigInteger recoveredValue17 = ((java.math.BigInteger)(arg2)).multiply((java.math.BigInteger)(recoveredValue16));
                  java.math.BigInteger recoveredValue18 = ((java.math.BigInteger)(recoveredValue17)).mod((java.math.BigInteger)(recoveredValue8));
                  java.math.BigInteger recoveredValue19 = recoveredValue18;
                  java.math.BigInteger recoveredValue20 = ((java.math.BigInteger)(recoveredValue8)).subtract((java.math.BigInteger)(arg1));
                  java.math.BigInteger recoveredValue21 = ((java.math.BigInteger)(recoveredValue20)).multiply((java.math.BigInteger)(recoveredValue16));
                  java.math.BigInteger recoveredValue22 = ((java.math.BigInteger)(recoveredValue21)).mod((java.math.BigInteger)(recoveredValue8));
                  java.math.BigInteger recoveredValue23 = recoveredValue22;
                  com.spire.presentation.packages.sprmuk recoveredValue24 = ((com.spire.presentation.packages.sprghk)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprqxk recoveredValue25 = ((com.spire.presentation.packages.sprmuk)(recoveredValue24)).spr_u25D1_();
                  com.spire.presentation.packages.spreuh recoveredValue26 = ((com.spire.presentation.packages.sprqxk)(recoveredValue25)).spr_u2584__u2020_();
                  com.spire.presentation.packages.spreuh recoveredValue27 = recoveredValue26;
                  com.spire.presentation.packages.sprmuk recoveredValue28 = ((com.spire.presentation.packages.sprghk)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprnzk recoveredValue29 = (com.spire.presentation.packages.sprnzk)(recoveredValue28);
                  com.spire.presentation.packages.spreuh recoveredValue30 = ((com.spire.presentation.packages.sprnzk)(recoveredValue29)).spr_u322C__u20DD_();
                  com.spire.presentation.packages.spreuh recoveredValue31 = recoveredValue30;
                  com.spire.presentation.packages.spreuh recoveredValue32 = com.spire.presentation.packages.sprmvh.spr_u2159__u233B_((com.spire.presentation.packages.spreuh)(recoveredValue27), (java.math.BigInteger)(recoveredValue19), (com.spire.presentation.packages.spreuh)(recoveredValue31), (java.math.BigInteger)(recoveredValue23));
                  com.spire.presentation.packages.spreuh recoveredValue33 = ((com.spire.presentation.packages.spreuh)(recoveredValue32)).spr_u253D__u203C_();
                  com.spire.presentation.packages.spreuh recoveredValue34 = recoveredValue33;
                  boolean recoveredValue35 = ((com.spire.presentation.packages.spreuh)(recoveredValue33)).spr_uFE3C__u203C_();
                  if ((recoveredValue35 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprlsh recoveredValue36 = ((com.spire.presentation.packages.spreuh)(recoveredValue34)).spr_u25A8__u203B_();
                     java.math.BigInteger recoveredValue37 = ((com.spire.presentation.packages.sprlsh)(recoveredValue36)).spr_u2158__u203C_();
                     java.math.BigInteger recoveredValue38 = ((java.math.BigInteger)(recoveredValue37)).mod((java.math.BigInteger)(recoveredValue8));
                     boolean recoveredValue39 = ((java.math.BigInteger)(recoveredValue38)).equals((java.lang.Object)(arg1));
                     return recoveredValue39;
                  } else {
                     return ((0 & 1) != 0);
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }
}
