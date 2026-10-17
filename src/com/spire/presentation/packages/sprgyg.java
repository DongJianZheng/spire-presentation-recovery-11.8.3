package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;

public class sprgyg implements sprvl {
   private final Cipher spr_u201D_;
   public final com.spire.presentation.packages.sprlbh spr_u2031_;

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201D_.getBlockSize();
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new sprgek(outputstream, this.spr_u201D_);
   }

   public sprgyg(sprlbh sprlbh, byte[] abyte) throws sprtqg {
      this.spr_u2031_ = sprlbh;
      this.spr_u201D_ = sprlbh.spr_u2594__u2326_/* $VF was: spr▔⌦ */(sprlbh)
         .spr_u233E__u232B_/* $VF was: spr⌾⌫ */(sprlbh.spr_u250E__u2326_/* $VF was: spr┎⌦ */(sprlbh), sprlbh.spr_u2585__u2326_/* $VF was: spr▅⌦ */(sprlbh));

      try {
         if (sprlbh.spr_u2585__u2326_/* $VF was: spr▅⌦ */(sprlbh)) {
            byte[] abyte2 = new byte[this.spr_u201D_.getBlockSize()];
            boolean flag = true;
            byte[] abyte1 = abyte2;
            this.spr_u201D_.init(1, sprkrg.spr_u257E__u2326_/* $VF was: spr╾⌦ */(sprlbh.spr_u250E__u2326_/* $VF was: spr┎⌦ */(sprlbh), abyte), new IvParameterSpec(abyte1));
         } else {
            this.spr_u201D_.init(1, sprkrg.spr_u257E__u2326_/* $VF was: spr╾⌦ */(sprlbh.spr_u250E__u2326_/* $VF was: spr┎⌦ */(sprlbh), abyte));
         }
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprttg.spr_u2156__u201C_/* $VF was: spr⅖“ */("`>\u007f1e9mpb5pj)")).append(invalidkeyexception.getMessage()).toString(),
            invalidkeyexception
         );
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprign.spr_u2156__u201C_/* $VF was: spr⅖“ */(" I?E%M-\u0004(H.K;M=L$\u00049E;E$A=A;\u001ei"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString(),
            invalidalgorithmparameterexception
         );
      }
   }

   @Override
   public sprsm spr_u2153__uFEFF__u2014_/* $VF was: spr⅓﻿— */() {
      return sprlbh.spr_u2585__u2326_/* $VF was: spr▅⌦ */(this.spr_u2031_) ? new sprwrg() : null;
   }
}
