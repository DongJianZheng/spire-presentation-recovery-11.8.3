package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprgaf extends SignatureSpi {
   private final sprgf spr_u201D_;
   private final sprqyf spr_u2031_;

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte1 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         return this.spr_u2031_.spr_u2476_/* $VF was: spr⑶ */(abyte);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t]\u000bZ\u0002V?V\u0018c\rA\r^\tG\tALF\u0002@\u0019C\u001c\\\u001eG\tW"));
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte2 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      return this.spr_u2031_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   public sprgaf(sprgf sprgf, sprqyf sprqyf) {
      this.spr_u201D_ = sprgf;
      this.spr_u2031_ = sprqyf;
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G)E.L\"q\"V\u0017C5C*G3G5\u00022L4W7R(P3G#"));
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.appRandom = securerandom;
      this.engineInitSign(privatekey);
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t]\u000bZ\u0002V?V\u0018c\rA\r^\tG\tALF\u0002@\u0019C\u001c\\\u001eG\tW"));
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprpdf) {
         sprbj sprbj = ((sprpdf)publickey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprbj);
      } else {
         throw new InvalidKeyException(sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2L,L(U)\u00027W%N.AgI\"[gR&Q4G#\u00023Mgq\u0017j\u000el\u0004ql"));
      }
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprxff) {
         sprcvf sprcvf = ((sprxff)privatekey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         if (this.appRandom != null) {
            boolean flag = true;
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(sprcvf, this.appRandom));
         } else {
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprcvf);
         }
      } else {
         throw new InvalidKeyException(
            sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019]\u0007]\u0003D\u0002\u0013\u001cA\u0005E\rG\t\u0013\u0007V\u0015\u0013\u001cR\u001f@\tWLG\u0003\u0013?c$z\"p?\u0018"
            )
         );
      }
   }
}
