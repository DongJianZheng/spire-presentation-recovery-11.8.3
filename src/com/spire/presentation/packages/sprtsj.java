package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprtsj extends SignatureSpi implements sprdl, sprhl {
   private sprgf spr_u201D_ = new sprcil();
   private sprjp spr_u2031_ = new sprghk();

   public static spryye spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      return publickey instanceof sprxlj ? ((sprxlj)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */() : sprqpj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprloja.spr_u2156__u201C_/* $VF was: spr⅖“ */("[8Y?P3m3J\u0006_$_;[\"[$\u001e#P%K&N9L\"[2"));
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      spryye spryye;
      sprtsj sprtsj;
      if (privatekey instanceof sprzg) {
         spryye = sprqpj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
         sprtsj = this;
      } else {
         spryye = sprepj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
         sprtsj = this;
      }

      sprtsj.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      if (this.appRandom != null) {
         boolean flag = true;
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(spryye, this.appRandom));
      } else {
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, spryye);
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(
         sprvqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u00196\u001e?\u0012\u0002\u0012%'0\u00050\u001a4\u00034\u0005q\u0002?\u0004$\u0007!\u0018#\u00034\u0013")
      );
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      spryye spryye;
      sprtsj sprtsj;
      if (publickey instanceof sprxz) {
         spryye = spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprtsj = this;
      } else if (publickey instanceof sprbq) {
         spryye = sprepj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprtsj = this;
      } else {
         try {
            spryye = sprqpj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprsci.spr_u2440__u222F_/* $VF was: spr⑀∯ */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded())));
         } catch (Exception exception) {
            throw new InvalidKeyException(sprloja.spr_u2156__u201C_/* $VF was: spr⅖“ */("]7PqJvL3]9Y8W%[vU3GvJ/N3\u001e?Pvz\u0005\u007fv\\7M3ZvM?Y8[$"));
         }

         sprtsj = this;
      }

      sprtsj.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte = abyte5;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         byte[] abyte4 = new byte[64];
         boolean flag = true;
         byte[] abyte1 = abyte4;
         BigInteger[] abiginteger = this.spr_u2031_.spr_u2476_/* $VF was: spr⑶ */(abyte);
         byte[] abyte2 = abiginteger[0].toByteArray();
         byte[] abyte3;
         if ((abyte3 = abiginteger[1].toByteArray())[0] != 0) {
            System.arraycopy(abyte3, 0, abyte1, 32 - abyte3.length, abyte3.length);
            abyte4 = abyte2;
         } else {
            System.arraycopy(abyte3, 1, abyte1, 32 - (abyte3.length - 1), abyte3.length - 1);
            abyte4 = abyte2;
         }

         if (abyte4[0] != 0) {
            System.arraycopy(abyte2, 0, abyte1, 64 - abyte2.length, abyte2.length);
            return abyte1;
         } else {
            System.arraycopy(abyte2, 1, abyte1, 64 - (abyte2.length - 1), abyte2.length - 1);
            return abyte1;
         }
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte5;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      BigInteger[] abiginteger;
      try {
         byte[] abyte4 = new byte[32];
         boolean flag = true;
         byte[] abyte2 = abyte4;
         abyte4 = new byte[32];
         flag = true;
         byte[] abyte3 = abyte4;
         System.arraycopy(abyte, 0, abyte3, 0, 32);
         System.arraycopy(abyte, 32, abyte2, 0, 32);
         BigInteger[] abiginteger1 = new BigInteger[2];
         flag = true;
         abiginteger = abiginteger1;
         boolean flag2 = false;
         abiginteger[0] = new BigInteger(1, abyte2);
         abiginteger[1] = new BigInteger(1, abyte3);
      } catch (Exception exception) {
         throw new SignatureException(
            sprvqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012#\u0005>\u0005q\u00134\u0014>\u00138\u00196W\"\u001e6\u00190\u0003$\u00054W3\u000e%\u0012\"Y")
         );
      }

      return this.spr_u2031_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprloja.spr_u2156__u201C_/* $VF was: spr⅖“ */("[8Y?P3m3J\u0006_$_;[\"[$\u001e#P%K&N9L\"[2"));
   }
}
