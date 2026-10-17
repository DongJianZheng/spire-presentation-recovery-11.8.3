package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprqlj extends SignatureSpi implements sprdl, sprhl {
   private sprjp spr_u2026_;
   private int spr_u203C_ = 128;
   private int spr_u201D_ = 64;
   private sprgf spr_u2031_ = new spruhl();

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("g.e)l%Q%v\u0010c2c-g4g2\"5l3w0r/p4g$"));
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprnjp.spr_u2156__u201C_/* $VF was: spr⅖“ */("5A7F>J\u0003J$\u007f1]1B5[5]pZ>\\%_ @\"[5K"));
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("g.e)l%Q%v\u0010c2c-g4g2\"5l3w0r/p4g$"));
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte5;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      BigInteger[] abiginteger;
      try {
         abyte5 = new byte[this.spr_u201D_];
         flag1 = true;
         byte[] abyte2 = abyte5;
         byte[] abyte4 = new byte[this.spr_u201D_];
         boolean flag = true;
         byte[] abyte3 = abyte4;
         System.arraycopy(abyte, 0, abyte3, 0, this.spr_u201D_);
         System.arraycopy(abyte, this.spr_u201D_, abyte2, 0, this.spr_u201D_);
         BigInteger[] abiginteger1 = new BigInteger[2];
         flag = true;
         abiginteger = abiginteger1;
         boolean flag2 = false;
         abiginteger[0] = new BigInteger(1, abyte2);
         abiginteger[1] = new BigInteger(1, abyte3);
      } catch (Exception exception) {
         throw new SignatureException(sprnjp.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\"]?]pK5L?K9A7\u000f#F7A1[%]5\u000f2V$J#\u0001"));
      }

      return this.spr_u2026_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte5;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         abyte5 = new byte[this.spr_u203C_];
         flag = true;
         byte[] abyte1 = abyte5;
         BigInteger[] abiginteger = this.spr_u2026_.spr_u2476_/* $VF was: spr⑶ */(abyte);
         byte[] abyte2 = abiginteger[0].toByteArray();
         byte[] abyte3;
         byte[] abyte4;
         if ((abyte3 = abiginteger[1].toByteArray())[0] != 0) {
            System.arraycopy(abyte3, 0, abyte1, this.spr_u201D_ - abyte3.length, abyte3.length);
            abyte4 = abyte2;
         } else {
            System.arraycopy(abyte3, 1, abyte1, this.spr_u201D_ - (abyte3.length - 1), abyte3.length - 1);
            abyte4 = abyte2;
         }

         if (abyte4[0] != 0) {
            System.arraycopy(abyte2, 0, abyte1, this.spr_u203C_ - abyte2.length, abyte2.length);
            return abyte1;
         } else {
            System.arraycopy(abyte2, 1, abyte1, this.spr_u203C_ - (abyte2.length - 1), abyte2.length - 1);
            return abyte1;
         }
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   public sprqlj() {
      this.spr_u2026_ = new sprghk();
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprmuk sprmukx;
      sprmuk sprmuk;
      if (publickey instanceof sprxz) {
         sprmuk = sprmukx = (sprmuk)spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
      } else {
         try {
            sprmukx = (sprmuk)sprqpj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprsci.spr_u2440__u222F_/* $VF was: spr⑀∯ */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded())));
         } catch (Exception exception) {
            throw new InvalidKeyException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("#c.l/v`p%a/e.k3g`i%{`v9r%\")l`G\u0003E\u000fQ\u0014/r2q0m7q0`q)e.g2"));
         }

         sprmuk = sprmukx;
      }

      if (sprmuk.spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */().bitLength() < 505) {
         throw new InvalidKeyException(sprnjp.spr_u2156__u201C_/* $VF was: spr⅖“ */(";J)\u000f$@?\u000f'J1DpI?]pj\u0013h\u001f|\u0004\u0002b\u001fa\u001d}\u001aa\u001d"));
      }

      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2026_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprmukx);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprzg) {
         sprmuk sprmuk;
         if ((sprmuk = (sprmuk)sprqpj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey)).spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */().bitLength() < 505) {
            throw new InvalidKeyException(
               sprnjp.spr_u2156__u201C_/* $VF was: spr⅖“ */(";J)\u000f$@?\u000f'J1DpI?]pj\u0013h\u001f|\u0004\u0002b\u001fa\u001d}\u001aa\u001d")
            );
         }

         this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
         if (this.appRandom != null) {
            boolean flag = true;
            this.spr_u2026_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(sprmuk, this.appRandom));
         } else {
            this.spr_u2026_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprmuk);
         }
      } else {
         throw new InvalidKeyException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("#c.l/v`p%a/e.k3g`i%{`v9r%\")l`G\u0003E\u000fQ\u0014/r2q0m7q0`q)e.g2"));
      }
   }

   public static spryye spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      return publickey instanceof sprekj ? ((sprekj)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */() : sprqpj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }
}
