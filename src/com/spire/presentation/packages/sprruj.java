package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprruj extends SignatureSpi implements sprdl, sprhl {
   private sprgf spr_u201D_;
   private sprjp spr_u2031_ = new sprtfk();

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      spryye spryye = null;
      sprruj sprruj;
      if (privatekey instanceof sprqbk) {
         spryye = sprqpj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
         sprruj = this;
         this.spr_u201D_ = new sprcil(this.spr_u2509__u2022_/* $VF was: spr┉• */(sprxzl.spr_u2516__u21C7_/* $VF was: spr┖⇇ */()));
      } else {
         if (privatekey instanceof sprzg) {
            spryye = sprqpj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
            this.spr_u201D_ = new sprcil(this.spr_u2509__u2022_/* $VF was: spr┉• */(sprxzl.spr_u2516__u21C7_/* $VF was: spr┖⇇ */()));
         }

         sprruj = this;
      }

      if (sprruj.appRandom != null) {
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(spryye, this.appRandom));
      } else {
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, spryye);
      }
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte6 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte6;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      BigInteger[] abiginteger;
      try {
         byte[] abyte2;
         byte[] abyte5 = new byte[(abyte2 = ((sproug)sproug.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).length / 2];
         boolean flag = true;
         byte[] abyte3 = abyte5;
         abyte5 = new byte[abyte2.length / 2];
         flag = true;
         byte[] abyte4 = abyte5;
         System.arraycopy(abyte2, 0, abyte4, 0, abyte2.length / 2);
         System.arraycopy(abyte2, abyte2.length / 2, abyte3, 0, abyte2.length / 2);
         BigInteger[] abiginteger1 = new BigInteger[2];
         flag = true;
         abiginteger = abiginteger1;
         boolean flag2 = false;
         abiginteger[0] = new BigInteger(1, abyte3);
         abiginteger[1] = new BigInteger(1, abyte4);
      } catch (Exception exception) {
         throw new SignatureException(sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006X\u0011E\u0011\n\u0007O\u0000E\u0007C\rMCY\nM\rK\u0017_\u0011OCH\u001a^\u0006YM"));
      }

      return this.spr_u2031_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("W7U0\\<a<F\tS+S4W-W+\u0012,\\*G)B6@-W="));
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(
         sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\rM\nD\u0006y\u0006^3K\u0011K\u000eO\u0017O\u0011\n\u0016D\u0010_\u0013Z\fX\u0017O\u0007")
      );
   }

   public byte[] spr_u2509__u2022_/* $VF was: spr┉• */(byte[] abyte) {
      byte[] abyte2 = new byte[128];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         abyte1[i * 2] = (byte)(abyte[i] >> 4 & 15);
         int k = i * 2 + 1;
         b0 = (byte)(abyte[i] & 15);
         i++;
         abyte1[k] = b0;
      }

      return abyte1;
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      spryye spryye;
      sprruj sprruj;
      if (publickey instanceof sprctj) {
         spryye = ((sprctj)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */();
         this.spr_u201D_ = new sprcil(this.spr_u2509__u2022_/* $VF was: spr┉• */(((sprctj)publickey).spr_u2528__u2030_/* $VF was: spr┨‰ */()));
         sprruj = this;
      } else {
         spryye = sprqpj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprruj = this;
         this.spr_u201D_ = new sprcil(this.spr_u2509__u2022_/* $VF was: spr┉• */(sprxzl.spr_u2516__u21C7_/* $VF was: spr┖⇇ */()));
      }

      sprruj.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("W7U0\\<a<F\tS+S4W-W+\u0012,\\*G)B6@-W="));
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte = abyte5;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         BigInteger[] abiginteger = this.spr_u2031_.spr_u2476_/* $VF was: spr⑶ */(abyte);
         byte[] abyte1 = abiginteger[0].toByteArray();
         byte[] abyte2 = abiginteger[1].toByteArray();
         byte[] abyte4 = new byte[abyte1.length > abyte2.length ? abyte1.length * 2 : abyte2.length * 2];
         boolean flag = true;
         byte[] abyte3 = abyte4;
         System.arraycopy(abyte2, 0, abyte3, abyte3.length / 2 - abyte2.length, abyte2.length);
         System.arraycopy(abyte1, 0, abyte3, abyte3.length - abyte1.length, abyte1.length);
         return new sprfvg(abyte3).spr_u2018_/* $VF was: spr‘ */();
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }
}
