package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprgxj extends SignatureSpi implements sprdl, sprhl {
   private SecureRandom spr_u2026_;
   private sprjp spr_u203C_;
   private sprys spr_u201D_ = sprkmk.spr_u2031_;
   private sprgf spr_u2031_;

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\b\u0012\n\u0015\u0003\u0019>\u0019\u0019,\f\u000e\f\u0011\b\b\b\u000eM\t\u0003\u000f\u0018\f\u001d\u0013\u001f\b\b\u0018"
         )
      );
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprbj sprbj = sprkck.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
      if (this.spr_u2026_ != null) {
         sprbj = new sprbgk(sprbj, this.spr_u2026_);
      }

      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte2 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      BigInteger[] abiginteger;
      try {
         abiginteger = this.spr_u201D_.spr_u2517__u2013_/* $VF was: spr┗– */(this.spr_u203C_.spr_u252D__u2013_/* $VF was: spr┭– */(), abyte);
      } catch (Exception exception) {
         throw new SignatureException(
            sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Z\u0006G\u0006\b\u0010M\u0017G\u0010A\u001aOT[\u001dO\u001aI\u0000]\u0006MTJ\r\\\u0011[Z")
         );
      }

      return this.spr_u203C_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      spryye spryye = sprkck.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(
         sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\b\u0012\n\u0015\u0003\u0019>\u0019\u0019,\f\u000e\f\u0011\b\b\b\u000eM\t\u0003\u000f\u0018\f\u001d\u0013\u001f\b\b\u0018"
         )
      );
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u001aO\u001dF\u0011o\u0011\\$I\u0006I\u0019M\u0000M\u0006\b\u0001F\u0007]\u0004X\u001bZ\u0000M\u0010")
      );
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u2026_ = securerandom;
      this.engineInitSign(privatekey);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         BigInteger[] abiginteger = this.spr_u203C_.spr_u2476_/* $VF was: spr⑶ */(abyte);
         return this.spr_u201D_.spr_u2158__u2013_/* $VF was: spr⅘– */(this.spr_u203C_.spr_u252D__u2013_/* $VF was: spr┭– */(), abiginteger[0], abiginteger[1]);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   public sprgxj(sprgf sprgf, sprjp sprjp) {
      this.spr_u2031_ = sprgf;
      this.spr_u203C_ = sprjp;
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }
}
