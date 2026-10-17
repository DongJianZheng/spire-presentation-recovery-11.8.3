package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;

public class sprctf extends sprnsf implements sprdl, sprhl {
   private ByteArrayOutputStream spr_u203C_ = new ByteArrayOutputStream();
   private sprjdf spr_u201D_;
   private sprgf spr_u2031_;

   @Override
   public byte[] spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.write(abyte, i, j);
      byte[] abyte1 = new byte[0];
      boolean flag = true;
      return abyte1;
   }

   @Override
   public int spr_u246B__u2046_/* $VF was: spr⑫⁆ */(Key key) throws InvalidKeyException {
      if (key instanceof PublicKey) {
         sprkze sprkze = (sprkze)spryjf.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         return this.spr_u201D_.spr_u2553__u222D_/* $VF was: spr╓∭ */(sprkze);
      } else if (key instanceof PrivateKey) {
         sprkze sprkzex = (sprkze)spryjf.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         return this.spr_u201D_.spr_u2553__u222D_/* $VF was: spr╓∭ */(sprkzex);
      } else {
         throw new InvalidKeyException();
      }
   }

   @Override
   public byte[] spr_u2543__u2013_(byte[] arg0, int arg1, int arg2) throws javax.crypto.BadPaddingException {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprctf)(this)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
      int recoveredValue1 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
      if (!(recoveredValue1 != 1)) {
         com.spire.presentation.packages.sprjdf recoveredValue2 = ((com.spire.presentation.packages.sprctf)(this)).spr_u201D_;
         byte[] recoveredValue3 = this.spr_u2109__u2046_();
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprjdf)(recoveredValue2)).spr_u250B_((byte[])(recoveredValue3));
         return (byte[])(recoveredValue4);
      }
      int recoveredValue5 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
      if (!(recoveredValue5 != 2)) {
         try {
            java.io.ByteArrayOutputStream recoveredValue6 = ((com.spire.presentation.packages.sprctf)(this)).spr_u203C_;
            byte[] recoveredValue7 = ((java.io.ByteArrayOutputStream)(recoveredValue6)).toByteArray();
            byte[] recoveredValue8 = recoveredValue7;
            java.io.ByteArrayOutputStream recoveredValue9 = ((com.spire.presentation.packages.sprctf)(this)).spr_u203C_;
            ((java.io.ByteArrayOutputStream)(recoveredValue9)).reset();
            com.spire.presentation.packages.sprjdf recoveredValue10 = ((com.spire.presentation.packages.sprctf)(this)).spr_u201D_;
            byte[] recoveredValue11 = ((com.spire.presentation.packages.sprjdf)(recoveredValue10)).spr_u2509_((byte[])(recoveredValue8));
            byte[] recoveredValue12 = this.spr_u3027__u2020_((byte[])(recoveredValue11));
            return (byte[])(recoveredValue12);
         } catch (com.spire.presentation.packages.sprull recoveredValue13) {
            javax.crypto.BadPaddingException recoveredValue16 = new javax.crypto.BadPaddingException((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue13)).getMessage())));
            throw recoveredValue16;
         }
      }
      java.lang.IllegalStateException recoveredValue20 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprdgk.spr_u2156__u201C_((java.lang.String)(("A~_~[gZ0Y\u007fPu\u0014yZ0P\u007fryZqX"))))));
      throw recoveredValue20;
   }

   @Override
   public void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_u203C_.reset();
      spryye spryye = spryjf.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
      sprbgk sprbgk = new sprbgk(spryye, securerandom);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbgk);
   }

   @Override
   public void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_u203C_.reset();
      spryye spryye = spryjf.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
   }

   @Override
   public int spr_u2583__u2046_/* $VF was: spr▃⁆ */(int i) {
      return 0;
   }

   public sprctf(sprgf sprgf, sprjdf sprjdf) {
      this.spr_u2031_ = sprgf;
      this.spr_u201D_ = sprjdf;
      this.spr_u203C_ = new ByteArrayOutputStream();
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("109?\u00156\u001f67<\u001e2\u000e25>\u001d:?:\f;\u0019!");
   }

   @Override
   public int spr_u215F__u2046_/* $VF was: spr⅟⁆ */(int i) {
      return 0;
   }

   public sprctf() {
      this.spr_u203C_ = new ByteArrayOutputStream();
   }

   private byte[] spr_u2109__u2046_() {
      java.io.ByteArrayOutputStream recoveredValue0 = this.spr_u203C_;
      ((java.io.ByteArrayOutputStream)(recoveredValue0)).write((int)(1));
      java.io.ByteArrayOutputStream recoveredValue2 = this.spr_u203C_;
      byte[] recoveredValue3 = ((java.io.ByteArrayOutputStream)(recoveredValue2)).toByteArray();
      byte[] recoveredValue4 = recoveredValue3;
      java.io.ByteArrayOutputStream recoveredValue5 = this.spr_u203C_;
      ((java.io.ByteArrayOutputStream)(recoveredValue5)).reset();
      return recoveredValue4;
   }

   private byte[] spr_u3027__u2020_(byte[] arg0) throws javax.crypto.BadPaddingException {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 - 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(recoveredValue1);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 < 0) {
            byte recoveredValue6 = arg0[recoveredValue3];
            if (!(recoveredValue6 == 1)) {
               javax.crypto.BadPaddingException recoveredValue10 = new javax.crypto.BadPaddingException((java.lang.String)((com.spire.presentation.packages.sprlcd.spr_u2156__u201C_((java.lang.String)(("\u0015=\n2\u0010:\u0018s\u001f:\f;\u0019!\b6\u0004'"))))));
               throw recoveredValue10;
            }
            byte[] recoveredValue11 = new byte[recoveredValue3];
            byte[] recoveredValue12 = recoveredValue11;
            java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue12), (int)(0), (int)(recoveredValue3));
            return (byte[])(recoveredValue12);
         } else {
            byte recoveredValue13 = arg0[recoveredValue3];
            if (recoveredValue13 != 0) {
               byte recoveredValue14 = arg0[recoveredValue3];
               if (!(recoveredValue14 == 1)) {
                  javax.crypto.BadPaddingException recoveredValue18 = new javax.crypto.BadPaddingException((java.lang.String)((com.spire.presentation.packages.sprlcd.spr_u2156__u201C_((java.lang.String)(("\u0015=\n2\u0010:\u0018s\u001f:\f;\u0019!\b6\u0004'"))))));
                  throw recoveredValue18;
               }
               byte[] recoveredValue19 = new byte[recoveredValue3];
               byte[] recoveredValue20 = recoveredValue19;
               java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue20), (int)(0), (int)(recoveredValue3));
               return (byte[])(recoveredValue20);
            } else {
               int recoveredValue21 = recoveredValue3 + (-1);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(recoveredValue21);
               recoveredValue3 = recoveredValue22;
               recoveredValue4 = recoveredValue23;
               continue looprecoveredValue5;
            }
         }
      }
   }
}
