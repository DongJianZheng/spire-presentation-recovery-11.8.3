package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprcsj extends SignatureSpi implements sprdl, sprhl {
   private sprgf spr_u203C_ = new sprcil();
   private SecureRandom spr_u201D_;
   private sprjp spr_u2031_ = new spryek();

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */(",D.C'O\u001aO=z(X(G,^,Xi_'Y<Z9E;^,N"));
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte = abyte5;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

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
      byte[] abyte5 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte5;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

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
         throw new SignatureException(sprsap.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y[NFN\tXL_FX@RN\u001cZUNRHH\\NL\u001cKE]YZ\u0012"));
      }

      return this.spr_u2031_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u201D_ = securerandom;
      this.engineInitSign(privatekey);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */(",D.C'O\u001aO=z(X(G,^,Xi_'Y<Z9E;^,N"));
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      spryye spryye;
      sprcsj sprcsj;
      if (privatekey instanceof sprzg) {
         spryye = sprqpj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
         sprcsj = this;
      } else {
         spryye = sprepj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
         sprcsj = this;
      }

      sprcsj.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      if (this.spr_u201D_ != null) {
         boolean flag = true;
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(spryye, this.spr_u201D_));
      } else {
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, spryye);
      }
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprsap.spr_u2156__u201C_/* $VF was: spr⅖“ */("LRNUGYzY]lHNHQLHLN\tIGO\\LYS[HLX"));
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      spryye spryye;
      sprcsj sprcsj;
      if (publickey instanceof sprxz) {
         spryye = sprqpj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprcsj = this;
      } else if (publickey instanceof sprbq) {
         spryye = sprepj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprcsj = this;
      } else {
         try {
            if (!((publickey = sprsci.spr_u2440__u222F_/* $VF was: spr⑀∯ */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()))) instanceof sprxz)) {
               throw new InvalidKeyException(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("*K'\r=\n;O*E.D Y,\n\"O0\n=S9OiC'\n\ry\b\n+K:O-\n:C.D,X"));
            }

            spryye = sprqpj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         } catch (Exception exception) {
            throw new InvalidKeyException(sprsap.spr_u2156__u201C_/* $VF was: spr⅖“ */("J]G\u001b]\u001c[YJSNR@OL\u001cBYP\u001c]EYY\tUG\u001cmoh\u001cK]ZYM\u001cZUNRLN"));
         }

         sprcsj = this;
      }

      sprcsj.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }
}
