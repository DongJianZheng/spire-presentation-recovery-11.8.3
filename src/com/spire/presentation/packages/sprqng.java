package com.spire.presentation.packages;

import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.spec.PBEParameterSpec;

public class sprqng implements sprpd {
   private sprrr spr_u2020_ = new sprrul();
   private sprlem spr_u2026_;
   private int spr_u203C_;
   private SecureRandom spr_u201D_;
   private int spr_u2031_ = 1024;

   @Override
   public sprddm spr_u251F_/* $VF was: spr┟ */() {
      return new sprddm(this.spr_u2026_, sprpen.spr_u2031_);
   }

   public sprqng spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2020_ = new sprkhi(provider);
      return this;
   }

   public sprqng spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2020_ = new sprxil(s);
      return this;
   }

   @Override
   public sprsf spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprhjg {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new SecureRandom();
      }

      try {
         Mac mac;
         this.spr_u203C_ = (mac = this.spr_u2020_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(this.spr_u2026_.spr_u2539__u2018_/* $VF was: spr┹‘ */())).getMacLength();
         byte[] abyte1 = new byte[this.spr_u203C_];
         boolean flag = true;
         byte[] abyte = abyte1;
         this.spr_u201D_.nextBytes(abyte);
         PBEParameterSpec pbeparameterspec = new PBEParameterSpec(abyte, this.spr_u2031_);
         spruck spruck = new spruck(achar);
         mac.init(spruck, pbeparameterspec);
         return new sprjfg(this, abyte, mac, spruck);
      } catch (Exception exception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, spryym.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000i\u0014e\u0019bUs\u001a'\u0016u\u0010f\u0001bUJ4DUd\u0014k\u0016r\u0019f\u0001h\u0007=U"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprqng(sprlem sprlem) {
      this.spr_u2026_ = sprlem;
   }

   public sprqng spr_u2517__u2042_/* $VF was: spr┗⁂ */(int i) {
      this.spr_u2031_ = i;
      return this;
   }

   public sprqng() {
      this(sprgt.spr_u2020_);
   }

   public static int spr_uFEFF__u2014__u2326_(com.spire.presentation.packages.sprqng arg0) {
      int recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprlem spr_u2476__u2327_(com.spire.presentation.packages.sprqng arg0) {
      com.spire.presentation.packages.sprlem recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }
}
