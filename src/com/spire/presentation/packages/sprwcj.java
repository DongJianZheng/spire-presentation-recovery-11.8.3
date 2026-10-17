package com.spire.presentation.packages;

import java.security.DigestException;
import java.security.MessageDigest;

public class sprwcj extends MessageDigest {
   public int spr_u201D_;
   public sprgf spr_u2031_;

   public sprwcj(sprgf sprgf) {
      super(sprgf.spr_u2589_/* $VF was: spr▉ */());
      this.spr_u2031_ = sprgf;
      this.spr_u201D_ = sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   @Override
   public void engineReset() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int engineGetDigestLength() {
      return this.spr_u201D_;
   }

   @Override
   public int engineDigest(byte[] abyte, int i, int j) throws DigestException {
      if (j < this.spr_u201D_) {
         throw new DigestException(
            sprxbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013 \u00115\n \u000fa\u0007(\u0004$\u00105\u0010a\r.\u0017a\u0011$\u00174\u0011/\u0006%")
         );
      }

      if (abyte.length - i < this.spr_u201D_) {
         throw new DigestException(
            sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\nu\u0010n\u0005}\nx\n~\roCh\u0013z\u0000~Cr\r;\u0017s\u0006;\fn\u0017k\u0016oCy\u0016}\u0005~\u0011;\u0017tCh\u0017t\u0011~Co\u000b~C\u007f\n|\u0006h\u0017"
            )
         );
      }

      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      return this.spr_u201D_;
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public byte[] engineDigest() {
      byte[] abyte1 = new byte[this.spr_u201D_];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return abyte;
   }

   @Override
   public void engineUpdate(byte i) {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }
}
