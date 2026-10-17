package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SignatureException;

public class sprsyc implements sprrc {
   public final sprjvc spr_u203C_;
   public final sproyc spr_u201D_;
   public final sprtzd spr_u2031_;

   @Override
   public sprtzd spr_u257D__uFEFF__u2014_/* $VF was: spr╽﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u203C_;
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      try {
         byte[] abyte = this.spr_u203C_.spr_u2046_/* $VF was: spr⁆ */();
         return this.spr_u2031_.spr_uFE3B__u21C7_/* $VF was: spr︻⇇ */(sprmg.spr_u2022_) ? sproyc.spr_u2446__u2022_/* $VF was: spr⑆• */(abyte) : abyte;
      } catch (SignatureException signatureexception) {
         throw new sprzza(
            new StringBuilder()
               .insert(0, sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("fd`yshjsm<l~w}jrjrd<pudrbhvnf&#"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   public sprsyc(sproyc sproyc, sprtzd sprtzd, sprjvc sprjvc) {
      this.spr_u201D_ = sproyc;
      this.spr_u2031_ = sprtzd;
      this.spr_u203C_ = sprjvc;
   }
}
