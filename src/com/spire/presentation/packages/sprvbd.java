package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.DSAKey;
import java.security.spec.AlgorithmParameterSpec;

public class sprvbd extends SignatureSpi implements sprm, sprs {
   private spruj spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprlc spr_u2031_;

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprhgb sprhgb;
      sprvbd sprvbd;
      if (publickey instanceof DSAKey) {
         sprhgb = sprtbd.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         sprvbd = this;
      } else {
         try {
            byte[] abyte = publickey.getEncoded();
            if (!((publickey = new sprtzc(sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte))) instanceof DSAKey)) {
               throw new InvalidKeyException(spryvi.spr_u2156__u201C_/* $VF was: spr⅖“ */("G<JzP}V8G2C3M.A}O8]}P$T8\u00044J}`\u000ee}F<W8@}W4C3A/"));
            }

            sprhgb = sprtbd.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
         } catch (Exception exception) {
            throw new InvalidKeyException(
               sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0019\u001d\u0014[\u000e\\\b\u0019\u0019\u0013\u001d\u0012\u0013\u000f\u001f\\\u0011\u0019\u0003\\\u000e\u0005\n\u0019Z\u0015\u0014\\>/;\\\u0018\u001d\t\u0019\u001e\\\t\u0015\u001d\u0012\u001f\u000e"
               )
            );
         }

         sprvbd = this;
      }

      sprvbd.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(false, sprhgb);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(spryvi.spr_u2156__u201C_/* $VF was: spr⅖“ */("A3C4J8w8P\rE/E0A)A/\u0004(J.Q-T2V)A9"));
   }

   public sprvbd(sprlc sprlc, spruj spruj) {
      this.spr_u2031_ = sprlc;
      this.spr_u203C_ = spruj;
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(
         sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u001f\u0012\u001d\u0015\u0014\u0019)\u0019\u000e,\u001b\u000e\u001b\u0011\u001f\b\u001f\u000eZ\t\u0014\u000f\u000f\f\n\u0013\b\b\u001f\u0018"
         )
      );
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprt sprt = sprtbd.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
      if (this.spr_u201D_ != null) {
         sprt = new spraed(sprt, this.spr_u201D_);
      }

      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(spryvi.spr_u2156__u201C_/* $VF was: spr⅖“ */("A3C4J8w8P\rE/E0A)A/\u0004(J.Q-T2V)A9"));
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte2 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      BigInteger[] abiginteger;
      try {
         abiginteger = this.spr_u2546__u2031_/* $VF was: spr╆‱ */(abyte);
      } catch (Exception exception) {
         throw new SignatureException(
            sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019\b\u000e\u0015\u000eZ\u0018\u001f\u001f\u0015\u0018\u0013\u0012\u001d\\\t\u0015\u001d\u0012\u001b\b\u000f\u000e\u001f\\\u0018\u0005\u000e\u0019\tR"
            )
         );
      }

      return this.spr_u203C_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u201D_ = securerandom;
      this.engineInitSign(privatekey);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         BigInteger[] abiginteger;
         return this.spr_u2535__u2031_/* $VF was: spr┵‱ */((abiginteger = this.spr_u203C_.spr_u2476_/* $VF was: spr⑶ */(abyte))[0], abiginteger[1]);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   private java.math.BigInteger[] spr_u2546__u2031_(byte[] arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprvva recoveredValue0 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(arg0));
      com.spire.presentation.packages.sprbne recoveredValue1 = (com.spire.presentation.packages.sprbne)(recoveredValue0);
      com.spire.presentation.packages.sprbne recoveredValue2 = recoveredValue1;
      java.math.BigInteger[] recoveredValue3 = new java.math.BigInteger[2];
      com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprooe recoveredValue5 = (com.spire.presentation.packages.sprooe)(recoveredValue4);
      java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprooe)(recoveredValue5)).spr_u2540_();
      ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue6;
      com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprooe recoveredValue8 = (com.spire.presentation.packages.sprooe)(recoveredValue7);
      java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprooe)(recoveredValue8)).spr_u2540_();
      ((java.lang.Object[])(recoveredValue3))[1] = recoveredValue9;
      return (java.math.BigInteger[])(recoveredValue3);
   }

   private byte[] spr_u2535__u2031_(java.math.BigInteger arg0, java.math.BigInteger arg1) throws java.io.IOException {
      com.spire.presentation.packages.sprooe[] recoveredValue0 = new com.spire.presentation.packages.sprooe[2];
      com.spire.presentation.packages.sprooe recoveredValue2 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg0));
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue2;
      com.spire.presentation.packages.sprooe recoveredValue4 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg1));
      ((java.lang.Object[])(recoveredValue0))[1] = recoveredValue4;
      com.spire.presentation.packages.sprooe[] recoveredValue5 = recoveredValue0;
      com.spire.presentation.packages.sprpse recoveredValue7 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(recoveredValue5));
      java.lang.String recoveredValue8 = "DER";
      byte[] recoveredValue9 = ((com.spire.presentation.packages.sprpse)(recoveredValue7)).spr_u2339__u201C_((java.lang.String)(recoveredValue8));
      return (byte[])(recoveredValue9);
   }
}
