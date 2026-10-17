package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprsuc implements spruj {
   private boolean spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprfld spr_u2031_;

   @Override
   public boolean spr_u252E_(byte[] arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprsuc)(this)).spr_u203C_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprwfp.spr_u2156__u201C_((java.lang.String)(("\u000eF\u0014\t\tG\t]\tH\f@\u0013L\u0004\t\u0006F\u0012\t\u0016L\u0012@\u0006P\tG\u0007"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprfld recoveredValue5 = ((com.spire.presentation.packages.sprsuc)(this)).spr_u2031_;
      com.spire.presentation.packages.sprwmd recoveredValue6 = (com.spire.presentation.packages.sprwmd)((java.lang.Object)(recoveredValue5));
      com.spire.presentation.packages.sprwmd recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprqid recoveredValue8 = ((com.spire.presentation.packages.sprwmd)(recoveredValue6)).spr_u25D1_();
      java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprqid)(recoveredValue8)).spr_u2444__u00AC_();
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      int recoveredValue11 = ((java.math.BigInteger)(recoveredValue9)).bitLength();
      int recoveredValue12 = recoveredValue11;
      java.math.BigInteger recoveredValue14 = new java.math.BigInteger((int)(1), (byte[])(arg0));
      java.math.BigInteger recoveredValue15 = recoveredValue14;
      int recoveredValue16 = ((java.math.BigInteger)(recoveredValue14)).bitLength();
      if (!(recoveredValue16 <= recoveredValue12)) {
         com.spire.presentation.packages.sprjkd recoveredValue20 = new com.spire.presentation.packages.sprjkd((java.lang.String)((com.spire.presentation.packages.sprqjba.spr_u2156__u201C_((java.lang.String)(("L=U&QsQ<JsI2W4@sC<Ws`\u0010k\u0001\u00058@*\u000b"))))));
         throw recoveredValue20;
      }
      java.math.BigInteger recoveredValue21 = com.spire.presentation.packages.sprpb.spr_u2020_;
      int recoveredValue22 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue21));
      if (recoveredValue22 < 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue23 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue10));
         if (!(recoveredValue23 < 0)) {
            return ((0 & 1) != 0);
         }
         java.math.BigInteger recoveredValue24 = com.spire.presentation.packages.sprpb.spr_u2026_;
         int recoveredValue25 = ((java.math.BigInteger)(arg2)).compareTo((java.math.BigInteger)(recoveredValue24));
         if (recoveredValue25 < 0) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue26 = ((java.math.BigInteger)(arg2)).compareTo((java.math.BigInteger)(recoveredValue10));
            if (!(recoveredValue26 < 0)) {
               return ((0 & 1) != 0);
            }
            com.spire.presentation.packages.sprqid recoveredValue27 = ((com.spire.presentation.packages.sprwmd)(recoveredValue7)).spr_u25D1_();
            com.spire.presentation.packages.sprrlb recoveredValue28 = ((com.spire.presentation.packages.sprqid)(recoveredValue27)).spr_u2584__u2020_();
            com.spire.presentation.packages.sprrlb recoveredValue29 = recoveredValue28;
            com.spire.presentation.packages.sprrlb recoveredValue30 = ((com.spire.presentation.packages.sprwmd)(recoveredValue7)).spr_u322C__u20DD_();
            com.spire.presentation.packages.sprrlb recoveredValue31 = recoveredValue30;
            com.spire.presentation.packages.sprrlb recoveredValue32 = com.spire.presentation.packages.sprunb.spr_u2021__u2030_((com.spire.presentation.packages.sprrlb)(recoveredValue29), (java.math.BigInteger)(arg2), (com.spire.presentation.packages.sprrlb)(recoveredValue31), (java.math.BigInteger)(arg1));
            com.spire.presentation.packages.sprrlb recoveredValue33 = ((com.spire.presentation.packages.sprrlb)(recoveredValue32)).spr_u253D__u203C_();
            com.spire.presentation.packages.sprrlb recoveredValue34 = recoveredValue33;
            boolean recoveredValue35 = ((com.spire.presentation.packages.sprrlb)(recoveredValue33)).spr_uFE3C__u203C_();
            if (!((recoveredValue35 ? 1 : 0) == 0)) {
               return ((0 & 1) != 0);
            }
            com.spire.presentation.packages.sprwtb recoveredValue36 = ((com.spire.presentation.packages.sprrlb)(recoveredValue34)).spr_u25A8__u203B_();
            java.math.BigInteger recoveredValue37 = ((com.spire.presentation.packages.sprwtb)(recoveredValue36)).spr_u2158__u203C_();
            java.math.BigInteger recoveredValue38 = recoveredValue37;
            java.math.BigInteger recoveredValue39 = ((java.math.BigInteger)(arg1)).subtract((java.math.BigInteger)(recoveredValue38));
            java.math.BigInteger recoveredValue40 = ((java.math.BigInteger)(recoveredValue39)).mod((java.math.BigInteger)(recoveredValue10));
            boolean recoveredValue41 = ((java.math.BigInteger)(recoveredValue40)).equals((java.lang.Object)(recoveredValue15));
            return recoveredValue41;
         }
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (this.spr_u203C_ = (boolean)i) {
         if (sprt instanceof spraed) {
            spraed spraedx;
            spraed spraedx__local51_20 = spraedx = (spraed)sprt;
            this.spr_u201D_ = spraedx__local51_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2031_ = (spreed)spraedx__local51_20.spr_u25D1_/* $VF was: spr◑ */();
         } else {
            this.spr_u201D_ = new SecureRandom();
            this.spr_u2031_ = (spreed)sprt;
         }
      } else {
         this.spr_u2031_ = (sprwmd)sprt;
      }
   }

   @Override
   public BigInteger[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      if (!this.spr_u203C_) {
         throw new IllegalStateException(sprwfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eF\u0014\t\tG\t]\tH\f@\u0013L\u0004\t\u0006F\u0012\t\u0013@\u0007G\tG\u0007"));
      }

      BigInteger biginteger;
      int i = (biginteger = ((spreed)this.spr_u2031_).spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */()).bitLength();
      BigInteger biginteger1 = new BigInteger(1, abyte);
      int j = biginteger1.bitLength();
      spreed spreed = (spreed)this.spr_u2031_;
      if (j > i) {
         throw new sprjkd(sprqjba.spr_u2156__u201C_/* $VF was: spr⅖“ */("L=U&QsQ<JsI2W4@sC<Ws`\u0010k\u0001\u00058@*\u000b"));
      }

      BigInteger biginteger2 = null;
      Object object = null;

      sprwnd sprwnd;
      sprmdd sprmdd;
      do {
         sprmdd = new sprmdd();
         sprmdd.spr_u250D_/* $VF was: spr┍ */(new sprdld(spreed.spr_u25D1_/* $VF was: spr◑ */(), this.spr_u201D_));
      } while (
         (biginteger2 = ((sprwmd)(sprwnd = sprmdd.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */())
               .spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()
               .spr_u25A8__u203B_/* $VF was: spr▨※ */()
               .spr_u2158__u203C_/* $VF was: spr⅘‼ */()
               .add(biginteger1)
               .mod(biginteger))
            .equals(sprpb.spr_u2026_)
      );

      BigInteger biginteger3 = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      object = ((spreed)sprwnd.spr_u252B_/* $VF was: spr┫ */()).spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().subtract(biginteger2.multiply(biginteger3)).mod(biginteger);
      BigInteger[] abiginteger1 = new BigInteger[2];
      boolean flag = true;
      BigInteger[] abiginteger = abiginteger1;
      abiginteger[0] = biginteger2;
      abiginteger[1] = (BigInteger)object;
      return abiginteger;
   }
}
