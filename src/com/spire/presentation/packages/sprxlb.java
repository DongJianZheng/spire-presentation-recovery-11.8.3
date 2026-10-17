package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.MacSpi;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;

public class sprxlb extends MacSpi implements sprgb {
   private int spr_u203B_;
   private int spr_u00A7_;
   private spruc spr_u2046_;
   private int spr_u2122_ = 2;

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u2046_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void engineReset() {
      this.spr_u2046_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void engineInit(java.security.Key arg0, java.security.spec.AlgorithmParameterSpec arg1) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
      if (!(arg0 != null)) {
         java.security.InvalidKeyException recoveredValue3 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("`yr<bo+r~pg"))))));
         throw recoveredValue3;
      }
      boolean recoveredValue4 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprmpb);
      if ((recoveredValue4 ? 1 : 0) == 0) {
         boolean recoveredValue5 = ((java.lang.Object)(arg1) instanceof javax.crypto.spec.IvParameterSpec);
         if ((recoveredValue5 ? 1 : 0) == 0) {
            boolean recoveredValue6 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.spriqb);
            if ((recoveredValue6 ? 1 : 0) == 0) {
               if (arg1 != null) {
                  java.security.InvalidAlgorithmParameterException recoveredValue10 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("~r`rdke<{}y}fy\u007fyy<\u007fe{y%"))))));
                  throw recoveredValue10;
               } else {
                  com.spire.presentation.packages.sprnld recoveredValue13 = new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg0)).getEncoded())));
                  com.spire.presentation.packages.sprnld recoveredValue14 = recoveredValue13;
                  com.spire.presentation.packages.spruc recoveredValue15 = ((com.spire.presentation.packages.sprxlb)(this)).spr_u2046_;
                  ((com.spire.presentation.packages.spruc)(recoveredValue15)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue14));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprkwc recoveredValue20 = new com.spire.presentation.packages.sprkwc((java.util.Hashtable)((com.spire.presentation.packages.sprxlb.spr_u3004__u2031_((java.util.Map)((((com.spire.presentation.packages.spriqb)(((com.spire.presentation.packages.spriqb)((java.lang.Object)(arg1))))).spr_u25D1_()))))));
               byte[] recoveredValue21 = ((java.security.Key)(arg0)).getEncoded();
               com.spire.presentation.packages.sprkwc recoveredValue22 = ((com.spire.presentation.packages.sprkwc)(recoveredValue20)).spr_u2501__u2022_((byte[])(recoveredValue21));
               com.spire.presentation.packages.sprgrc recoveredValue23 = ((com.spire.presentation.packages.sprkwc)(recoveredValue22)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprgrc recoveredValue24 = recoveredValue23;
               com.spire.presentation.packages.spruc recoveredValue25 = ((com.spire.presentation.packages.sprxlb)(this)).spr_u2046_;
               ((com.spire.presentation.packages.spruc)(recoveredValue25)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue24));
               return;
            }
         } else {
            com.spire.presentation.packages.sprnjd recoveredValue32 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)((new com.spire.presentation.packages.sprnld((byte[])((((java.security.Key)(arg0)).getEncoded()))))), (byte[])((((javax.crypto.spec.IvParameterSpec)(((javax.crypto.spec.IvParameterSpec)((java.lang.Object)(arg1))))).getIV())));
            com.spire.presentation.packages.sprnjd recoveredValue33 = recoveredValue32;
            com.spire.presentation.packages.spruc recoveredValue34 = ((com.spire.presentation.packages.sprxlb)(this)).spr_u2046_;
            ((com.spire.presentation.packages.spruc)(recoveredValue34)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue33));
            return;
         }
      } else {
         com.spire.presentation.packages.sprmpb recoveredValue35 = (com.spire.presentation.packages.sprmpb)((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprmpb recoveredValue36 = recoveredValue35;
         com.spire.presentation.packages.sprt recoveredValue37 = ((com.spire.presentation.packages.sprmpb)(recoveredValue35)).spr_u2544__u2022_();
         if (recoveredValue37 == null) {
            boolean recoveredValue38 = ((java.lang.Object)(arg1) instanceof javax.crypto.spec.PBEParameterSpec);
            if ((recoveredValue38 ? 1 : 0) == 0) {
               java.security.InvalidAlgorithmParameterException recoveredValue42 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprisda.spr_u2156__u201C_((java.lang.String)(("\u001e;\u000bY<\u001c?\f'\u000b+\nn)\f<n\t/\u000b/\u0014+\r+\u000b=Y:\u0016n\u001b+Y=\u001c:W"))))));
               throw recoveredValue42;
            } else {
               com.spire.presentation.packages.sprt recoveredValue43 = com.spire.presentation.packages.sprvqb.spr_u201D__u2022_((com.spire.presentation.packages.sprmpb)(recoveredValue36), (java.security.spec.AlgorithmParameterSpec)(arg1));
               com.spire.presentation.packages.sprt recoveredValue44 = recoveredValue43;
               com.spire.presentation.packages.spruc recoveredValue45 = ((com.spire.presentation.packages.sprxlb)(this)).spr_u2046_;
               ((com.spire.presentation.packages.spruc)(recoveredValue45)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue44));
               return;
            }
         } else {
            com.spire.presentation.packages.sprt recoveredValue46 = ((com.spire.presentation.packages.sprmpb)(recoveredValue36)).spr_u2544__u2022_();
            com.spire.presentation.packages.sprt recoveredValue47 = recoveredValue46;
            com.spire.presentation.packages.spruc recoveredValue48 = ((com.spire.presentation.packages.sprxlb)(this)).spr_u2046_;
            ((com.spire.presentation.packages.spruc)(recoveredValue48)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue47));
            return;
         }
      }
   }

   @Override
   public void engineUpdate(byte i) {
      this.spr_u2046_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public int engineGetMacLength() {
      return this.spr_u2046_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
   }

   public sprxlb(spruc spruc, int i, int j, int k) {
      this.spr_u203B_ = 1;
      this.spr_u00A7_ = 160;
      this.spr_u2046_ = spruc;
      this.spr_u2122_ = i;
      this.spr_u203B_ = j;
      this.spr_u00A7_ = k;
   }

   @Override
   public byte[] engineDoFinal() {
      byte[] abyte1 = new byte[this.engineGetMacLength()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2046_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return abyte;
   }

   public sprxlb(spruc spruc) {
      this.spr_u203B_ = 1;
      this.spr_u00A7_ = 160;
      this.spr_u2046_ = spruc;
   }

   private static java.util.Hashtable spr_u3004__u2031_(java.util.Map arg0) {
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      java.util.Hashtable recoveredValue2 = recoveredValue1;
      java.util.Set recoveredValue3 = ((java.util.Map)(arg0)).keySet();
      java.util.Iterator recoveredValue4 = ((java.util.Set)(recoveredValue3)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return (java.util.Hashtable)(recoveredValue2);
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
            java.lang.Object recoveredValue10 = recoveredValue9;
            java.lang.Object recoveredValue11 = ((java.util.Map)(arg0)).get((java.lang.Object)(recoveredValue10));
            java.lang.Object recoveredValue12 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue10), (java.lang.Object)(recoveredValue11));
            java.util.Iterator recoveredValue13 = (java.util.Iterator)(recoveredValue5);
            recoveredValue6 = recoveredValue13;
            continue looprecoveredValue7;
         }
      }
   }
}
