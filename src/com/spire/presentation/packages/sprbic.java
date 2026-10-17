package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprbic extends SignatureSpi implements sprm, sprs {
   private sprlc spr_u201D_ = new sprzld();
   private spruj spr_u2031_ = new sprkzc();

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprhgb sprhgb;
      sprbic sprbic;
      if (privatekey instanceof sprjb) {
         sprhgb = sprjkc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
         sprbic = this;
      } else {
         sprhgb = sprphc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
         sprbic = this;
      }

      sprbic.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      if (this.appRandom != null) {
         boolean flag = true;
         this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, new spraed(sprhgb, this.appRandom));
      } else {
         this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, sprhgb);
      }
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("caafhjUjr_g}gbc{c}&zh|s\u007fv`t{ck"));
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
         throw new SignatureException(sprbjk.spr_u2156__u201C_/* $VF was: spr⅖“ */("V.A3A|W9P3W5];\u0013/Z;]=G)A9\u0013>J(V/\u001d"));
      }

      return this.spr_u2031_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprhgb sprhgb;
      sprbic sprbic;
      if (publickey instanceof sprvb) {
         sprhgb = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprbic = this;
      } else if (publickey instanceof sprvc) {
         sprhgb = sprphc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprbic = this;
      } else {
         try {
            if (!((publickey = sprbrb.spr_u322E__u20DE__u2046_/* $VF was: spr㈮⃞⁆ */(sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()))) instanceof sprvb)) {
               throw new InvalidKeyException(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("enh(r/tje`aao|c/mj\u007f/rvvj&fh/B\\G/dnujb/ufaac}"));
            }

            sprhgb = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         } catch (Exception exception) {
            throw new InvalidKeyException(
               sprbjk.spr_u2156__u201C_/* $VF was: spr⅖“ */("?R2\u0014(\u0013.V?\\;]5@9\u00137V%\u0013(J,V|Z2\u0013\u0018`\u001d\u0013>R/V8\u0013/Z;]9A")
            );
         }

         sprbic = this;
      }

      sprbic.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(false, sprhgb);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("caafhjUjr_g}gbc{c}&zh|s\u007fv`t{ck"));
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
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

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprbjk.spr_u2156__u201C_/* $VF was: spr⅖“ */("9];Z2V\u000fV(c=A=^9G9A|F2@)C,\\.G9W"));
   }
}
