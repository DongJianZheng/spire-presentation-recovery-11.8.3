package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprlkc extends SignatureSpi implements sprm, sprs {
   private spruj spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprlc spr_u2031_ = new sprzld();

   public sprlkc() {
      this.spr_u203C_ = new sprecd();
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte5;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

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
         throw new SignatureException(sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("s#d>dqr4u>r8x66\"\u007f6x0b$d463o%s\"8"));
      }

      return this.spr_u203C_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte = abyte5;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         byte[] abyte4 = new byte[64];
         boolean flag = true;
         byte[] abyte1 = abyte4;
         BigInteger[] abiginteger = this.spr_u203C_.spr_u2476_/* $VF was: spr⑶ */(abyte);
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
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("4@6G?K\u0002K%~0\\0C4Z4\\q[?]$^!A#Z4J"));
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("4x6\u007f?s\u0002s%F0d0{4b4dqc?e$f!y#b4r"));
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u201D_ = securerandom;
      this.engineInitSign(privatekey);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprhgb sprhgb;
      sprlkc sprlkc;
      if (privatekey instanceof sprjb) {
         sprhgb = sprjkc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
         sprlkc = this;
      } else {
         sprhgb = sprphc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
         sprlkc = this;
      }

      sprlkc.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      if (this.spr_u201D_ != null) {
         boolean flag = true;
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, new spraed(sprhgb, this.spr_u201D_));
      } else {
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, sprhgb);
      }
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("4@6G?K\u0002K%~0\\0C4Z4\\q[?]$^!A#Z4J"));
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprhgb sprhgb;
      sprlkc sprlkc;
      if (publickey instanceof sprvb) {
         sprhgb = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprlkc = this;
      } else if (publickey instanceof sprvc) {
         sprhgb = sprphc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprlkc = this;
      } else {
         try {
            if (!((publickey = sprbrb.spr_u322E__u20DE__u2046_/* $VF was: spr㈮⃞⁆ */(sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()))) instanceof sprvb)) {
               throw new InvalidKeyException(sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("2w?1%6#s2y6x8e46:s(6%o!sq\u007f?6\u0015E\u001063w\"s56\"\u007f6x4d"));
            }

            sprhgb = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         } catch (Exception exception) {
            throw new InvalidKeyException(
               sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("2O?\t%\u000e#K2A6@8]4\u000e:K(\u000e%W!KqG?\u000e\u0015}\u0010\u000e3O\"K5\u000e\"G6@4\\")
            );
         }

         sprlkc = this;
      }

      sprlkc.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(false, sprhgb);
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }
}
