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

public class sprpdb extends sprdfb implements sprm, sprs {
   private ByteArrayOutputStream spr_u203C_ = new ByteArrayOutputStream();
   private sprlc spr_u201D_;
   private sprveb spr_u2031_;

   @Override
   public int spr_u246B__u2046_/* $VF was: spr⑫⁆ */(Key key) throws InvalidKeyException {
      if (key instanceof PublicKey) {
         sprcza sprcza = (sprcza)sprrbb.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         return this.spr_u2031_.spr_u2556__u203B_/* $VF was: spr╖※ */(sprcza);
      } else if (key instanceof PrivateKey) {
         sprcza sprczax = (sprcza)sprrbb.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         return this.spr_u2031_.spr_u2556__u203B_/* $VF was: spr╖※ */(sprczax);
      } else {
         throw new InvalidKeyException();
      }
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("rhzgVn\\ntd]jMjvf^b|bOcZy");
   }

   @Override
   public byte[] spr_u2543__u2013_(byte[] arg0, int arg1, int arg2) throws javax.crypto.BadPaddingException {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprpdb)(this)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
      int recoveredValue1 = ((com.spire.presentation.packages.spregb)(this)).spr_u203C_;
      if (!(recoveredValue1 != 1)) {
         try {
            com.spire.presentation.packages.sprveb recoveredValue2 = ((com.spire.presentation.packages.sprpdb)(this)).spr_u2031_;
            byte[] recoveredValue3 = this.spr_u2109__u2046_();
            byte[] recoveredValue4 = ((com.spire.presentation.packages.sprveb)(recoveredValue2)).spr_u250B_((byte[])(recoveredValue3));
            return (byte[])(recoveredValue4);
         } catch (java.lang.Exception recoveredValue5) {
            ((java.lang.Exception)(recoveredValue5)).printStackTrace();
            return (byte[])(null);
         }
      }
      int recoveredValue6 = ((com.spire.presentation.packages.spregb)(this)).spr_u203C_;
      if (!(recoveredValue6 != 2)) {
         java.io.ByteArrayOutputStream recoveredValue7 = ((com.spire.presentation.packages.sprpdb)(this)).spr_u203C_;
         byte[] recoveredValue8 = ((java.io.ByteArrayOutputStream)(recoveredValue7)).toByteArray();
         byte[] recoveredValue9 = recoveredValue8;
         java.io.ByteArrayOutputStream recoveredValue10 = ((com.spire.presentation.packages.sprpdb)(this)).spr_u203C_;
         ((java.io.ByteArrayOutputStream)(recoveredValue10)).reset();
         try {
            com.spire.presentation.packages.sprveb recoveredValue11 = ((com.spire.presentation.packages.sprpdb)(this)).spr_u2031_;
            byte[] recoveredValue12 = ((com.spire.presentation.packages.sprveb)(recoveredValue11)).spr_u2509_((byte[])(recoveredValue9));
            byte[] recoveredValue13 = this.spr_u3027__u2020_((byte[])(recoveredValue12));
            return (byte[])(recoveredValue13);
         } catch (java.lang.Exception recoveredValue14) {
            ((java.lang.Exception)(recoveredValue14)).printStackTrace();
            return (byte[])(null);
         }
      }
      return (byte[])(null);
   }

   @Override
   public int spr_u2583__u2046_/* $VF was: spr▃⁆ */(int i) {
      return 0;
   }

   @Override
   public int spr_u215F__u2046_/* $VF was: spr⅟⁆ */(int i) {
      return 0;
   }

   @Override
   public byte[] spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.write(abyte, i, j);
      byte[] abyte1 = new byte[0];
      boolean flag = true;
      return abyte1;
   }

   public byte[] spr_u2517__u2046_/* $VF was: spr┗⁆ */() throws IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException {
      Object object = null;
      byte[] abyte = this.spr_u203C_.toByteArray();
      this.spr_u203C_.reset();

      try {
         return this.spr_u3027__u2020_/* $VF was: spr〧† */(this.spr_u2031_.spr_u2509_/* $VF was: spr┉ */(abyte));
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
   }

   @Override
   public void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_u203C_.reset();
      sprhgb sprhgb = sprrbb.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
      spraed spraed = new spraed(sprhgb, securerandom);
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, spraed);
   }

   public byte[] spr_u2019__u2046_/* $VF was: spr’⁆ */() throws IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException {
      Object object = null;

      try {
         return this.spr_u2031_.spr_u250B_/* $VF was: spr┋ */(this.spr_u2109__u2046_/* $VF was: spr℉⁆ */());
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
   }

   public sprpdb(sprlc sprlc, sprveb sprveb) {
      this.spr_u201D_ = sprlc;
      this.spr_u2031_ = sprveb;
      this.spr_u203C_ = new ByteArrayOutputStream();
   }

   @Override
   public void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_u203C_.reset();
      sprhgb sprhgb = sprrbb.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(false, sprhgb);
   }

   public sprpdb() {
      this.spr_u203C_ = new ByteArrayOutputStream();
   }

   private byte[] spr_u2109__u2046_() {
      this.spr_u203C_.write(1);
      byte[] var1 = this.spr_u203C_.toByteArray();
      this.spr_u203C_.reset();
      return var1;
   }

   private byte[] spr_u3027__u2020_(byte[] arg0) throws BadPaddingException {
      int var2;
      for(int var10000 = var2 = arg0.length - 1; var10000 >= 0 && arg0[var2] == 0; var10000 = var2) {
         --var2;
      }

      if (arg0[var2] != 1) {
         throw new BadPaddingException(sprzdaa.spr_u2156__u201C_("A\f^\u0003D\u000bLBK\u000bX\nM\u0010\\\u0007P\u0016"));
      } else {
         byte[] var4 = new byte[var2];
         boolean var10002 = true;
         byte[] var3 = var4;
         System.arraycopy(arg0, 0, var3, 0, var2);
         return var3;
      }
   }
}
