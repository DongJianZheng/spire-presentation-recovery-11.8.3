package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public abstract class sprnwd implements sprqn {
   public sprzxd spr_u2026_;
   private int spr_u203C_ = 1;
   private char[] spr_u2031_;

   public sprnwd(char[] achar) {
      this.spr_u2026_ = new sprzxd(new sprypd());
      this.spr_u2031_ = achar;
   }

   @Override
   public char[] spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u2528__uFEFF__u2014_/* $VF was: spr┨﻿— */(byte[] abyte, sprije sprije, int i) throws sprlqd {
      sprkee sprkee = com.spire.presentation.packages.sprkee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */());
      sprryca sprryca = new sprryca();
      sprryca.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, sprkee.spr_u2501__u2031_/* $VF was: spr━‱ */(), sprkee.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue());
      return ((sprnld)sprryca.spr_u2122__u2031_/* $VF was: spr™‱ */(i)).spr_u2447_/* $VF was: spr⑇ */();
   }

   @Override
   public int spr_u2031__uFEFF__u2014_/* $VF was: spr‱﻿— */() {
      return this.spr_u203C_;
   }

   public sprnwd spr_u2533__u21A1_/* $VF was: spr┳↡ */(int i) {
      this.spr_u203C_ = i;
      return this;
   }

   public sprnwd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprzxd(new sprqrd(provider));
      return this;
   }

      public java.security.Key spr_u2541__u21A1_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, byte[] arg2, byte[] arg3) throws com.spire.presentation.packages.sprlqd {
      com.spire.presentation.packages.sprzxd recoveredValue0 = ((com.spire.presentation.packages.sprnwd)(this)).spr_u2026_;
      com.spire.presentation.packages.sprtzd recoveredValue1 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
      javax.crypto.Cipher recoveredValue2 = ((com.spire.presentation.packages.sprzxd)(recoveredValue0)).spr_u257B__u21A0_((com.spire.presentation.packages.sprtzd)(recoveredValue1));
      javax.crypto.Cipher recoveredValue3 = recoveredValue2;
      try {
         javax.crypto.spec.IvParameterSpec recoveredValue8 = new javax.crypto.spec.IvParameterSpec((byte[])((((com.spire.presentation.packages.sprxue)((com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)((((com.spire.presentation.packages.sprije)(arg0)).spr_u25D1_())))))).spr_u222D__u21C6_())));
         javax.crypto.spec.IvParameterSpec recoveredValue9 = recoveredValue8;
         javax.crypto.spec.SecretKeySpec recoveredValue12 = new javax.crypto.spec.SecretKeySpec((byte[])(arg2), (java.lang.String)((((javax.crypto.Cipher)(recoveredValue3)).getAlgorithm())));
         ((javax.crypto.Cipher)(recoveredValue3)).init((int)(4), (java.security.Key)(recoveredValue12), (java.security.spec.AlgorithmParameterSpec)(recoveredValue9));
         com.spire.presentation.packages.sprtzd recoveredValue13 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_();
         java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprtzd)(recoveredValue13)).spr_u2539__u2018_();
         java.security.Key recoveredValue15 = ((javax.crypto.Cipher)(recoveredValue3)).unwrap((byte[])(arg3), (java.lang.String)(recoveredValue14), (int)(3));
         return (java.security.Key)(recoveredValue15);
      } catch (java.security.GeneralSecurityException recoveredValue16) {
         com.spire.presentation.packages.sprlqd recoveredValue26 = new com.spire.presentation.packages.sprlqd((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sproen.spr_u2156__u201C_((java.lang.String)(("Ss^|_f\u0010bB}SwCa\u0010q_|Dw^f\u0010w^qBk@fY}^2[wI(\u0010"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue16)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue16));
         throw recoveredValue26;
      }
   }


   public sprnwd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprzxd(new sprbqd(s));
      return this;
   }
}
