package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprkzc implements spruj {
   public SecureRandom spr_u201D_;
   public sprfld spr_u2031_;

   @Override
   public BigInteger[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      byte[] abyte2 = new byte[abyte.length];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int i;
      for (int j = i = 0; j != abyte1.length; j = i) {
         int k = i;
         b0 = abyte[abyte1.length - 1 - i];
         i++;
         abyte1[k] = b0;
      }

      BigInteger biginteger5 = new BigInteger(1, abyte1);
      sprqid sprqid;
      BigInteger biginteger = (sprqid = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      BigInteger biginteger1 = ((spreed)this.spr_u2031_).spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      spreb spreb = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();

      BigInteger biginteger2;
      BigInteger biginteger3;
      BigInteger biginteger4;
      do {
         while ((biginteger4 = new BigInteger(biginteger.bitLength(), this.spr_u201D_)).equals(sprpb.spr_u2026_)) {
         }
      } while (
         (biginteger2 = spreb.spr_u253C_/* $VF was: spr┼ */(sprqid.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger4)
                  .spr_u253D__u203C_/* $VF was: spr┽‼ */()
                  .spr_u25A8__u203B_/* $VF was: spr▨※ */()
                  .spr_u2158__u203C_/* $VF was: spr⅘‼ */()
                  .mod(biginteger))
               .equals(sprpb.spr_u2026_)
            || (biginteger3 = biginteger4.multiply(biginteger5).add(biginteger1.multiply(biginteger2)).mod(biginteger)).equals(sprpb.spr_u2026_)
      );

      BigInteger[] abiginteger = new BigInteger[2];
      boolean flag = true;
      abiginteger[0] = biginteger2;
      abiginteger[1] = biginteger3;
      return abiginteger;
   }

   public spreb spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprelb();
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (i) {
         if (sprt instanceof spraed) {
            spraed spraedx;
            spraed spraedx__local62_20 = spraedx = (spraed)sprt;
            this.spr_u201D_ = spraedx__local62_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2031_ = (spreed)spraedx__local62_20.spr_u25D1_/* $VF was: spr◑ */();
         } else {
            this.spr_u201D_ = new SecureRandom();
            this.spr_u2031_ = (spreed)sprt;
         }
      } else {
         this.spr_u2031_ = (sprwmd)sprt;
      }
   }

   @Override
   public boolean spr_u252E_(byte[] arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      int recoveredValue0 = arg0.length;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 == recoveredValue7) {
            java.math.BigInteger recoveredValue9 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue2));
            java.math.BigInteger recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprfld recoveredValue11 = ((com.spire.presentation.packages.sprkzc)(this)).spr_u2031_;
            com.spire.presentation.packages.sprqid recoveredValue12 = ((com.spire.presentation.packages.sprfld)(recoveredValue11)).spr_u25D1_();
            java.math.BigInteger recoveredValue13 = ((com.spire.presentation.packages.sprqid)(recoveredValue12)).spr_u2444__u00AC_();
            java.math.BigInteger recoveredValue14 = recoveredValue13;
            java.math.BigInteger recoveredValue15 = com.spire.presentation.packages.sprpb.spr_u2020_;
            int recoveredValue16 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue15));
            if (recoveredValue16 < 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue17 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue14));
               if (recoveredValue17 < 0) {
                  java.math.BigInteger recoveredValue18 = com.spire.presentation.packages.sprpb.spr_u2020_;
                  int recoveredValue19 = ((java.math.BigInteger)(arg2)).compareTo((java.math.BigInteger)(recoveredValue18));
                  if (recoveredValue19 < 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue20 = ((java.math.BigInteger)(arg2)).compareTo((java.math.BigInteger)(recoveredValue14));
                     if (recoveredValue20 < 0) {
                        java.math.BigInteger recoveredValue21 = ((java.math.BigInteger)(recoveredValue10)).modInverse((java.math.BigInteger)(recoveredValue14));
                        java.math.BigInteger recoveredValue22 = recoveredValue21;
                        java.math.BigInteger recoveredValue23 = ((java.math.BigInteger)(arg2)).multiply((java.math.BigInteger)(recoveredValue22));
                        java.math.BigInteger recoveredValue24 = ((java.math.BigInteger)(recoveredValue23)).mod((java.math.BigInteger)(recoveredValue14));
                        java.math.BigInteger recoveredValue25 = recoveredValue24;
                        java.math.BigInteger recoveredValue26 = ((java.math.BigInteger)(recoveredValue14)).subtract((java.math.BigInteger)(arg1));
                        java.math.BigInteger recoveredValue27 = ((java.math.BigInteger)(recoveredValue26)).multiply((java.math.BigInteger)(recoveredValue22));
                        java.math.BigInteger recoveredValue28 = ((java.math.BigInteger)(recoveredValue27)).mod((java.math.BigInteger)(recoveredValue14));
                        java.math.BigInteger recoveredValue29 = recoveredValue28;
                        com.spire.presentation.packages.sprfld recoveredValue30 = ((com.spire.presentation.packages.sprkzc)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprqid recoveredValue31 = ((com.spire.presentation.packages.sprfld)(recoveredValue30)).spr_u25D1_();
                        com.spire.presentation.packages.sprrlb recoveredValue32 = ((com.spire.presentation.packages.sprqid)(recoveredValue31)).spr_u2584__u2020_();
                        com.spire.presentation.packages.sprrlb recoveredValue33 = recoveredValue32;
                        com.spire.presentation.packages.sprfld recoveredValue34 = ((com.spire.presentation.packages.sprkzc)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprwmd recoveredValue35 = (com.spire.presentation.packages.sprwmd)((java.lang.Object)(recoveredValue34));
                        com.spire.presentation.packages.sprrlb recoveredValue36 = ((com.spire.presentation.packages.sprwmd)(recoveredValue35)).spr_u322C__u20DD_();
                        com.spire.presentation.packages.sprrlb recoveredValue37 = recoveredValue36;
                        com.spire.presentation.packages.sprrlb recoveredValue38 = com.spire.presentation.packages.sprunb.spr_u2021__u2030_((com.spire.presentation.packages.sprrlb)(recoveredValue33), (java.math.BigInteger)(recoveredValue25), (com.spire.presentation.packages.sprrlb)(recoveredValue37), (java.math.BigInteger)(recoveredValue29));
                        com.spire.presentation.packages.sprrlb recoveredValue39 = ((com.spire.presentation.packages.sprrlb)(recoveredValue38)).spr_u253D__u203C_();
                        com.spire.presentation.packages.sprrlb recoveredValue40 = recoveredValue39;
                        boolean recoveredValue41 = ((com.spire.presentation.packages.sprrlb)(recoveredValue39)).spr_uFE3C__u203C_();
                        if ((recoveredValue41 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprwtb recoveredValue42 = ((com.spire.presentation.packages.sprrlb)(recoveredValue40)).spr_u25A8__u203B_();
                           java.math.BigInteger recoveredValue43 = ((com.spire.presentation.packages.sprwtb)(recoveredValue42)).spr_u2158__u203C_();
                           java.math.BigInteger recoveredValue44 = ((java.math.BigInteger)(recoveredValue43)).mod((java.math.BigInteger)(recoveredValue14));
                           boolean recoveredValue45 = ((java.math.BigInteger)(recoveredValue44)).equals((java.lang.Object)(arg1));
                           return recoveredValue45;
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
         } else {
            int recoveredValue46 = recoveredValue2.length;
            int recoveredValue47 = (recoveredValue46 - 1);
            int recoveredValue48 = (recoveredValue47 - recoveredValue4);
            byte recoveredValue49 = arg0[recoveredValue48];
            int recoveredValue50 = recoveredValue4 + (1);
            recoveredValue2[recoveredValue4] = recoveredValue49;
            int recoveredValue51 = (int)(recoveredValue50);
            int recoveredValue52 = (int)(recoveredValue50);
            recoveredValue4 = recoveredValue51;
            recoveredValue5 = recoveredValue52;
            continue looprecoveredValue6;
         }
      }
   }
}
