package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public abstract class spreqj extends SignatureSpi implements sprdl, sprhl {
   public sprys spr_u203C_;
   public sprjp spr_u201D_;
   public sprgf spr_u2031_;

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprttg.spr_u2156__u201C_/* $VF was: spr⅖“ */("5g7`>l\u0003l$Y1{1d5}5{p|>z%y f\"}5m"));
   }

   public spreqj(sprgf sprgf, sprjp sprjp, sprys sprys) {
      this.spr_u2031_ = sprgf;
      this.spr_u201D_ = sprjp;
      this.spr_u203C_ = sprys;
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte2 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      BigInteger[] abiginteger;
      try {
         abiginteger = this.spr_u203C_.spr_u2517__u2013_/* $VF was: spr┗– */(this.spr_u201D_.spr_u252D__u2013_/* $VF was: spr┭– */(), abyte);
      } catch (Exception exception) {
         throw new SignatureException(sprvtb.spr_u2156__u201C_/* $VF was: spr⅖“ */(",H;U;\u001a-_*U-S']iI ]'[=O;_iX0N,Ig"));
      }

      return this.spr_u201D_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprttg.spr_u2156__u201C_/* $VF was: spr⅖“ */("5g7`>l\u0003l$Y1{1d5}5{p|>z%y f\"}5m"));
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprvtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("_'] T,i,N\u0019[;[$_=_;\u001a<T:O9J&H=_-"));
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         BigInteger[] abiginteger = this.spr_u201D_.spr_u2476_/* $VF was: spr⑶ */(abyte);
         return this.spr_u203C_.spr_u2158__u2013_/* $VF was: spr⅘– */(this.spr_u201D_.spr_u252D__u2013_/* $VF was: spr┭– */(), abiginteger[0], abiginteger[1]);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }
}
