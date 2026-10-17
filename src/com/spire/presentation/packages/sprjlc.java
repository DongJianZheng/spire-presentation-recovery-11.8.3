package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public abstract class sprjlc extends SignatureSpi implements sprm, sprs {
   public spruj spr_u203C_;
   public sprec spr_u201D_;
   public sprlc spr_u2031_;

   public sprjlc(sprlc sprlc, spruj spruj, sprec sprec) {
      this.spr_u2031_ = sprlc;
      this.spr_u203C_ = spruj;
      this.spr_u201D_ = sprec;
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprggk.spr_u2156__u201C_/* $VF was: spr⅖“ */("?G=@4L\tL.y;[;D?]?[z\\4Z/Y*F(]?M"));
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         BigInteger[] abiginteger = this.spr_u203C_.spr_u2476_/* $VF was: spr⑶ */(abyte);
         return this.spr_u201D_.spr_u232C__uFEFF__u2014_/* $VF was: spr⌬﻿— */(abiginteger[0], abiginteger[1]);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(spraiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?+=,4 \t .\u0015;7;(?1?7z046/5**(1?!"));
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprggk.spr_u2156__u201C_/* $VF was: spr⅖“ */("?G=@4L\tL.y;[;D?]?[z\\4Z/Y*F(]?M"));
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte2 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      BigInteger[] abiginteger;
      try {
         abiginteger = this.spr_u201D_.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte);
      } catch (Exception exception) {
         throw new SignatureException(spraiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" (757z!?&5!3+=e),=+;1/7?e8<. )k"));
      }

      return this.spr_u203C_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }
}
