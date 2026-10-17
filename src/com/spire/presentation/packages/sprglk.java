package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SignatureException;

public class sprglk implements sprqz {
   public final sprakk spr_u203C_;
   public final sprlem spr_u201D_;
   public final sprgkk spr_u2031_;

   public sprglk(sprakk sprakk, sprlem sprlem, sprgkk sprgkk) {
      this.spr_u203C_ = sprakk;
      this.spr_u201D_ = sprlem;
      this.spr_u2031_ = sprgkk;
   }

   @Override
   public sprlem spr_u257D__uFEFF__u2014_/* $VF was: spr╽﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      try {
         byte[] abyte = this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */();
         return this.spr_u201D_.spr_u251D__u2500_/* $VF was: spr┝─ */(sprws.spr_u00A7_) ? sprakk.spr_u2446__u2022_/* $VF was: spr⑆• */(abyte) : abyte;
      } catch (SignatureException signatureexception) {
         throw new sprtig(
            new StringBuilder()
               .insert(0, sprkpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("a`g}tlmwj8kzpymvmvc8wqcvelqja\"$"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u2031_;
   }
}
