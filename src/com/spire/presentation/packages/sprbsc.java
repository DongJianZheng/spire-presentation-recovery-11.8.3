package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprbsc implements sprpb, spruj {
   private final sprvf spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprfld spr_u2031_;

   @Override
   public boolean spr_u252E_(byte[] arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      com.spire.presentation.packages.sprfld recoveredValue0 = ((com.spire.presentation.packages.sprbsc)(this)).spr_u2031_;
      com.spire.presentation.packages.sprqid recoveredValue1 = ((com.spire.presentation.packages.sprfld)(recoveredValue0)).spr_u25D1_();
      com.spire.presentation.packages.sprqid recoveredValue2 = recoveredValue1;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprqid)(recoveredValue1)).spr_u2444__u00AC_();
      java.math.BigInteger recoveredValue4 = recoveredValue3;
      java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprbsc)(this)).spr_u2541__uFE3B_((java.math.BigInteger)(recoveredValue3), (byte[])(arg0));
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      java.math.BigInteger recoveredValue7 = com.spire.presentation.packages.sprpb.spr_u2020_;
      int recoveredValue8 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue7));
      if (recoveredValue8 < 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue9 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue4));
         if (recoveredValue9 < 0) {
            java.math.BigInteger recoveredValue10 = com.spire.presentation.packages.sprpb.spr_u2020_;
            int recoveredValue11 = ((java.math.BigInteger)(arg2)).compareTo((java.math.BigInteger)(recoveredValue10));
            if (recoveredValue11 < 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue12 = ((java.math.BigInteger)(arg2)).compareTo((java.math.BigInteger)(recoveredValue4));
               if (recoveredValue12 < 0) {
                  java.math.BigInteger recoveredValue13 = ((java.math.BigInteger)(arg2)).modInverse((java.math.BigInteger)(recoveredValue4));
                  java.math.BigInteger recoveredValue14 = recoveredValue13;
                  java.math.BigInteger recoveredValue15 = ((java.math.BigInteger)(recoveredValue6)).multiply((java.math.BigInteger)(recoveredValue14));
                  java.math.BigInteger recoveredValue16 = ((java.math.BigInteger)(recoveredValue15)).mod((java.math.BigInteger)(recoveredValue4));
                  java.math.BigInteger recoveredValue17 = recoveredValue16;
                  java.math.BigInteger recoveredValue18 = ((java.math.BigInteger)(arg1)).multiply((java.math.BigInteger)(recoveredValue14));
                  java.math.BigInteger recoveredValue19 = ((java.math.BigInteger)(recoveredValue18)).mod((java.math.BigInteger)(recoveredValue4));
                  java.math.BigInteger recoveredValue20 = recoveredValue19;
                  com.spire.presentation.packages.sprrlb recoveredValue21 = ((com.spire.presentation.packages.sprqid)(recoveredValue2)).spr_u2584__u2020_();
                  com.spire.presentation.packages.sprrlb recoveredValue22 = recoveredValue21;
                  com.spire.presentation.packages.sprfld recoveredValue23 = ((com.spire.presentation.packages.sprbsc)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprwmd recoveredValue24 = (com.spire.presentation.packages.sprwmd)(recoveredValue23);
                  com.spire.presentation.packages.sprrlb recoveredValue25 = ((com.spire.presentation.packages.sprwmd)(recoveredValue24)).spr_u322C__u20DD_();
                  com.spire.presentation.packages.sprrlb recoveredValue26 = recoveredValue25;
                  com.spire.presentation.packages.sprrlb recoveredValue27 = com.spire.presentation.packages.sprunb.spr_u2021__u2030_((com.spire.presentation.packages.sprrlb)(recoveredValue22), (java.math.BigInteger)(recoveredValue17), (com.spire.presentation.packages.sprrlb)(recoveredValue26), (java.math.BigInteger)(recoveredValue20));
                  com.spire.presentation.packages.sprrlb recoveredValue28 = ((com.spire.presentation.packages.sprrlb)(recoveredValue27)).spr_u253D__u203C_();
                  com.spire.presentation.packages.sprrlb recoveredValue29 = recoveredValue28;
                  boolean recoveredValue30 = ((com.spire.presentation.packages.sprrlb)(recoveredValue28)).spr_uFE3C__u203C_();
                  if ((recoveredValue30 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprwtb recoveredValue31 = ((com.spire.presentation.packages.sprrlb)(recoveredValue29)).spr_u25A8__u203B_();
                     java.math.BigInteger recoveredValue32 = ((com.spire.presentation.packages.sprwtb)(recoveredValue31)).spr_u2158__u203C_();
                     java.math.BigInteger recoveredValue33 = ((java.math.BigInteger)(recoveredValue32)).mod((java.math.BigInteger)(recoveredValue4));
                     boolean recoveredValue34 = ((java.math.BigInteger)(recoveredValue33)).equals((java.lang.Object)(arg1));
                     return recoveredValue34;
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

   @Override
   public BigInteger[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      sprqid sprqid;
      BigInteger biginteger;
      BigInteger biginteger1 = this.spr_u2541__uFE3B_/* $VF was: spr╁︻ */(biginteger = (sprqid = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), abyte);
      BigInteger biginteger2 = ((spreed)this.spr_u2031_).spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprbsc sprbsc;
      if (this.spr_u203C_.spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */()) {
         sprbsc = this;
         this.spr_u203C_.spr_u2532__uFEFF__u2014_/* $VF was: spr┲﻿— */(biginteger, biginteger2, abyte);
      } else {
         sprbsc = this;
         this.spr_u203C_.spr_u2556__uFEFF__u2014_/* $VF was: spr╖﻿— */(biginteger, this.spr_u201D_);
      }

      spreb spreb = sprbsc.spr_u257D__uFE34_/* $VF was: spr╽︴ */();

      BigInteger biginteger3;
      BigInteger biginteger4;
      BigInteger biginteger5;
      do {
         biginteger5 = this.spr_u203C_.spr_u2556_/* $VF was: spr╖ */();
      } while (
         (biginteger3 = spreb.spr_u253C_/* $VF was: spr┼ */(sprqid.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger5)
                  .spr_u253D__u203C_/* $VF was: spr┽‼ */()
                  .spr_u25A8__u203B_/* $VF was: spr▨※ */()
                  .spr_u2158__u203C_/* $VF was: spr⅘‼ */()
                  .mod(biginteger))
               .equals(spr_u2026_)
            || (biginteger4 = biginteger5.modInverse(biginteger).multiply(biginteger1.add(biginteger2.multiply(biginteger3))).mod(biginteger)).equals(spr_u2026_)
      );

      BigInteger[] abiginteger = new BigInteger[2];
      boolean flag = true;
      abiginteger[0] = biginteger3;
      abiginteger[1] = biginteger4;
      return abiginteger;
   }

   public sprbsc(sprvf sprvf) {
      this.spr_u203C_ = sprvf;
   }

   public SecureRandom spr_u2539__uFE34_/* $VF was: spr┹︴ */(boolean i, SecureRandom securerandom) {
      if (!i) {
         return null;
      } else {
         return securerandom != null ? securerandom : new SecureRandom();
      }
   }

   public sprbsc() {
      this.spr_u203C_ = new spryzc();
   }

   public BigInteger spr_u2541__uFE3B_/* $VF was: spr╁︻ */(BigInteger biginteger, byte[] abyte) {
      int i = biginteger.bitLength();
      int j = abyte.length * 8;
      BigInteger biginteger1 = new BigInteger(1, abyte);
      if (i < j) {
         biginteger1 = biginteger1.shiftRight(j - i);
      }

      return biginteger1;
   }

   public spreb spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprelb();
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      SecureRandom securerandom = null;
      sprbsc sprbsc;
      if (i) {
         if (sprt instanceof spraed) {
            spraed spraed = (spraed)sprt;
            this.spr_u2031_ = (spreed)spraed.spr_u25D1_/* $VF was: spr◑ */();
            securerandom = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            sprbsc = this;
         } else {
            this.spr_u2031_ = (spreed)sprt;
            sprbsc = this;
         }
      } else {
         this.spr_u2031_ = (sprwmd)sprt;
         sprbsc = this;
      }

      boolean flag;
      SecureRandom securerandom1;
      if (i && !this.spr_u203C_.spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */()) {
         flag = true;
         securerandom1 = securerandom;
      } else {
         flag = false;
         securerandom1 = securerandom;
      }

      sprbsc.spr_u201D_ = this.spr_u2539__uFE34_/* $VF was: spr┹︴ */(flag, securerandom1);
   }
}
