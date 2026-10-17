package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;

public class sprsoj extends SignatureSpi {
   private static final byte[] spr_u203C_;
   private final String spr_u201D_;
   private sprvm spr_u2031_;

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      spryye spryye;
      sprsoj sprsoj;
      if ((spryye = spr_u251A__u2440_/* $VF was: spr┚⑀ */(publickey)) instanceof sprnuk) {
         sprsoj = this;
         this.spr_u2031_ = this.spr_u06E9__u2444_/* $VF was: spr۩⑄ */("Ed25519");
      } else {
         if (!(spryye instanceof sprpxk)) {
            throw new IllegalStateException(sprrnr.spr_u2156__u201C_/* $VF was: spr⅖“ */("0@6[5^*\\1K!\u000e5['B,MeE WeZ<^ "));
         }

         sprsoj = this;
         this.spr_u2031_ = this.spr_u06E9__u2444_/* $VF was: spr۩⑄ */("Ed448");
      }

      sprsoj.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineSetParameter(String s, Object object) throws InvalidParameterException {
      throw new UnsupportedOperationException(sprrnr.spr_u2156__u201C_/* $VF was: spr⅖“ */("K+I,@ } Z\u0015O7O(K1K7\u000e0@6[5^*\\1K!"));
   }

   @Override
   public Object engineGetParameter(String s) throws InvalidParameterException {
      throw new UnsupportedOperationException(sprxnc.spr_u2156__u201C_/* $VF was: spr⅖“ */("F/D(M$d$W\u0011B3B,F5F3\u00034M2V1S.Q5F%"));
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u203C_ = abyte;
   }

   public sprsoj(String s) {
      this.spr_u201D_ = s;
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      spryye spryye;
      sprsoj sprsoj;
      if ((spryye = spr_u2026__u2444_/* $VF was: spr…⑄ */(privatekey)) instanceof sprbyk) {
         sprsoj = this;
         this.spr_u2031_ = this.spr_u06E9__u2444_/* $VF was: spr۩⑄ */("Ed25519");
      } else {
         if (!(spryye instanceof sprhzk)) {
            throw new IllegalStateException(sprrnr.spr_u2156__u201C_/* $VF was: spr⅖“ */("[+]0^5A7Z Je^7G3O1KeE WeZ<^ "));
         }

         sprsoj = this;
         this.spr_u2031_ = this.spr_u06E9__u2444_/* $VF was: spr۩⑄ */("Ed448");
      }

      sprsoj.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, spryye);
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      return this.spr_u2031_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      try {
         return this.spr_u2031_.spr_u2511_/* $VF was: spr┑ */();
      } catch (sprmml sprmml) {
         throw new SignatureException(sprmml.getMessage());
      }
   }

   private sprvm spr_u06E9__u2444_(String arg0) throws InvalidKeyException {
      if (this.spr_u201D_ != null && !arg0.equals(this.spr_u201D_)) {
         throw new InvalidKeyException((new StringBuilder()).insert(0, sprxnc.spr_u2156__u201C_("J/B1S3L1Q(B5FaH$ZaE.Qa")).append(this.spr_u201D_).toString());
      } else {
         return (sprvm)(arg0.equals("Ed448") ? new sprcmk(spr_u203C_) : new sprmgk());
      }
   }

   private static com.spire.presentation.packages.spryye spr_u2026__u2444_(java.security.PrivateKey arg0) throws java.security.InvalidKeyException {
      com.spire.presentation.packages.spryye recoveredValue0 = com.spire.presentation.packages.sprnkj.spr_u222B__u2046_((java.security.PrivateKey)(arg0));
      return recoveredValue0;
   }

   private static com.spire.presentation.packages.spryye spr_u251A__u2440_(java.security.PublicKey arg0) throws java.security.InvalidKeyException {
      com.spire.presentation.packages.spryye recoveredValue0 = com.spire.presentation.packages.sprnkj.spr_u215A__u2046_((java.security.PublicKey)(arg0));
      return recoveredValue0;
   }
}
