package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

public class sprxab extends sprdfb implements sprm, sprs {
   private sprlc spr_u203C_;
   private sprkdb spr_u201D_;
   private ByteArrayOutputStream spr_u2031_ = new ByteArrayOutputStream();

   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException {
      Object object = null;

      try {
         return this.spr_u201D_.spr_u2509_/* $VF was: spr┉ */(abyte);
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
   }

   @Override
   public int spr_u215F__u2046_/* $VF was: spr⅟⁆ */(int i) {
      return 0;
   }

   @Override
   public int spr_u2583__u2046_/* $VF was: spr▃⁆ */(int i) {
      return 0;
   }

   public sprxab(sprlc sprlc, sprkdb sprkdb) {
      this.spr_u203C_ = sprlc;
      this.spr_u201D_ = sprkdb;
      this.spr_u2031_ = new ByteArrayOutputStream();
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eO\u0006@*I I\u0013C*B7O+I5M/o*\\+I1");
   }

   @Override
   public byte[] spr_u2543__u2013_(byte[] arg0, int arg1, int arg2) throws javax.crypto.BadPaddingException {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprxab)(this)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
      java.io.ByteArrayOutputStream recoveredValue1 = ((com.spire.presentation.packages.sprxab)(this)).spr_u2031_;
      byte[] recoveredValue2 = ((java.io.ByteArrayOutputStream)(recoveredValue1)).toByteArray();
      byte[] recoveredValue3 = recoveredValue2;
      java.io.ByteArrayOutputStream recoveredValue4 = ((com.spire.presentation.packages.sprxab)(this)).spr_u2031_;
      ((java.io.ByteArrayOutputStream)(recoveredValue4)).reset();
      int recoveredValue5 = ((com.spire.presentation.packages.spregb)(this)).spr_u203C_;
      if (!(recoveredValue5 != 1)) {
         try {
            com.spire.presentation.packages.sprkdb recoveredValue6 = ((com.spire.presentation.packages.sprxab)(this)).spr_u201D_;
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sprkdb)(recoveredValue6)).spr_u250B_((byte[])(recoveredValue3));
            return (byte[])(recoveredValue7);
         } catch (java.lang.Exception recoveredValue8) {
            ((java.lang.Exception)(recoveredValue8)).printStackTrace();
            return (byte[])(null);
         }
      }
      int recoveredValue9 = ((com.spire.presentation.packages.spregb)(this)).spr_u203C_;
      if (!(recoveredValue9 != 2)) {
         try {
            com.spire.presentation.packages.sprkdb recoveredValue10 = ((com.spire.presentation.packages.sprxab)(this)).spr_u201D_;
            byte[] recoveredValue11 = ((com.spire.presentation.packages.sprkdb)(recoveredValue10)).spr_u2509_((byte[])(recoveredValue3));
            return (byte[])(recoveredValue11);
         } catch (java.lang.Exception recoveredValue12) {
            ((java.lang.Exception)(recoveredValue12)).printStackTrace();
            return (byte[])(null);
         }
      }
      return (byte[])(null);
   }

   @Override
   public void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      sprhgb sprhgb = sprrbb.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
      spraed spraed = new spraed(sprhgb, securerandom);
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(true, spraed);
   }

   @Override
   public void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      sprhgb sprhgb = sprrbb.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(false, sprhgb);
   }

   @Override
   public int spr_u246B__u2046_/* $VF was: spr⑫⁆ */(Key key) throws InvalidKeyException {
      sprcza sprcza;
      sprxab sprxab;
      if (key instanceof PublicKey) {
         sprcza = (sprcza)sprrbb.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         sprxab = this;
      } else {
         sprcza = (sprcza)sprrbb.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         sprxab = this;
      }

      return sprxab.spr_u201D_.spr_u2556__u203B_/* $VF was: spr╖※ */(sprcza);
   }

   @Override
   public byte[] spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.write(abyte, i, j);
      byte[] abyte1 = new byte[0];
      boolean flag = true;
      return abyte1;
   }

   public byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException {
      Object object = null;

      try {
         return this.spr_u201D_.spr_u250B_/* $VF was: spr┋ */(abyte);
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
   }
}
