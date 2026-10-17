package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprfij extends SignatureSpi implements sprdl, sprhl {
   private int spr_u2026_;
   private sprgf spr_u203C_;
   private int spr_u201D_ = 64;
   private sprjp spr_u2031_;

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
            throw new InvalidKeyException(
               sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "M\u001c@\u0013A\t\u000e\u000fK\u001eA\u001a@\u0014]\u0018\u000e\u0016K\u0004\u000e\tW\rK]G\u0013\u000e8m:a.zP\u001cM\u001fO\u0003O\u001bK\u000e\u000eG\u001a@\u0018\\"
               )
            );
         }

         sprmuk = sprmukx;
      }

      if (sprmuk.spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */().bitLength() > 256) {
         throw new InvalidKeyException(
            sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eC\u001c\u0006\nS\u0011\u0006\n@ET\u0004H\u0002CE@\nTEc&a*u1\u000bW\u0016T\u0014H\u0014P\u0010")
         );
      }

      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprmukx);
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte5;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      BigInteger[] abiginteger;
      try {
         abyte5 = new byte[this.spr_u2026_];
         flag1 = true;
         byte[] abyte2 = abyte5;
         byte[] abyte4 = new byte[this.spr_u2026_];
         boolean flag = true;
         byte[] abyte3 = abyte4;
         System.arraycopy(abyte, 0, abyte3, 0, this.spr_u2026_);
         System.arraycopy(abyte, this.spr_u2026_, abyte2, 0, this.spr_u2026_);
         BigInteger[] abiginteger1 = new BigInteger[2];
         flag = true;
         abiginteger = abiginteger1;
         boolean flag2 = false;
         abiginteger[0] = new BigInteger(1, abyte2);
         abiginteger[1] = new BigInteger(1, abyte3);
      } catch (Exception exception) {
         throw new SignatureException(
            sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u000f\\\u0012\\]J\u0018M\u0012J\u0014@\u001a\u000e\u000eG\u001a@\u001cZ\b\\\u0018\u000e\u001fW\tK\u000e\u0000")
         );
      }

      return this.spr_u2031_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(
         sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000H\u0002O\u000bC6C\u0011v\u0004T\u0004K\u0000R\u0000TES\u000bU\u0010V\u0015I\u0017R\u0000B")
      );
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018@\u001aG\u0013K.K\t~\u001c\\\u001cC\u0018Z\u0018\\][\u0013]\b^\rA\u000fZ\u0018J")
      );
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000H\u0002O\u000bC6C\u0011v\u0004T\u0004K\u0000R\u0000TES\u000bU\u0010V\u0015I\u0017R\u0000B")
      );
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprzg) {
         sprmuk sprmuk;
         if ((sprmuk = (sprmuk)sprqpj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey)).spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */().bitLength() > 256) {
            throw new InvalidKeyException(
               sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eC\u001c\u0006\nS\u0011\u0006\n@ET\u0004H\u0002CE@\nTEc&a*u1\u000bW\u0016T\u0014H\u0014P\u0010")
            );
         }

         this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
         if (this.appRandom != null) {
            boolean flag = true;
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(sprmuk, this.appRandom));
         } else {
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprmuk);
         }
      } else {
         throw new InvalidKeyException(
            sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "M\u001c@\u0013A\t\u000e\u000fK\u001eA\u001a@\u0014]\u0018\u000e\u0016K\u0004\u000e\tW\rK]G\u0013\u000e8m:a.zP\u001cM\u001fO\u0003O\u001bK\u000e\u000eG\u001a@\u0018\\"
            )
         );
      }
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte5 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte5;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         abyte5 = new byte[this.spr_u201D_];
         flag = true;
         byte[] abyte1 = abyte5;
         BigInteger[] abiginteger = this.spr_u2031_.spr_u2476_/* $VF was: spr⑶ */(abyte);
         byte[] abyte2 = abiginteger[0].toByteArray();
         byte[] abyte3;
         byte[] abyte4;
         if ((abyte3 = abiginteger[1].toByteArray())[0] != 0) {
            System.arraycopy(abyte3, 0, abyte1, this.spr_u2026_ - abyte3.length, abyte3.length);
            abyte4 = abyte2;
         } else {
            System.arraycopy(abyte3, 1, abyte1, this.spr_u2026_ - (abyte3.length - 1), abyte3.length - 1);
            abyte4 = abyte2;
         }

         if (abyte4[0] != 0) {
            System.arraycopy(abyte2, 0, abyte1, this.spr_u201D_ - abyte2.length, abyte2.length);
            return abyte1;
         } else {
            System.arraycopy(abyte2, 1, abyte1, this.spr_u201D_ - (abyte2.length - 1), abyte2.length - 1);
            return abyte1;
         }
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   public sprfij() {
      this.spr_u2026_ = this.spr_u201D_ / 2;
      this.spr_u203C_ = new sprncl();
      this.spr_u2031_ = new sprghk();
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public static spryye spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      return publickey instanceof sprekj ? ((sprekj)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */() : sprqpj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
   }
}
