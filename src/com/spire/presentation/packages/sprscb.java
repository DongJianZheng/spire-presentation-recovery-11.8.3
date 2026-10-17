package com.spire.presentation.packages;

import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class sprscb implements sprca {
   private sprhn spr_u2018_ = new sprkvd();
   private SecureRandom spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_ = 1024;
   private sprko spr_u201D_;
   private sprtzd spr_u2031_;

   @Override
   public sprije spr_u251F_/* $VF was: spr┟ */() {
      return new sprije(this.spr_u2031_, sprume.spr_u201D_);
   }

   public sprscb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2018_ = new spritd(provider);
      return this;
   }

   public sprscb() {
      this(sprdh.spr_u00A9_);
   }

   public sprscb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2018_ = new sprrwd(s);
      return this;
   }

   @Override
   public sprha spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprfya {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new SecureRandom();
      }

      try {
         Mac mac;
         this.spr_u2026_ = (mac = this.spr_u2018_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(this.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */())).getMacLength();
         byte[] abyte1 = new byte[this.spr_u2026_];
         boolean flag = true;
         byte[] abyte = abyte1;
         this.spr_u2020_.nextBytes(abyte);
         SecretKeyFactory secretkeyfactory = this.spr_u2018_.spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(this.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         PBEParameterSpec pbeparameterspec = new PBEParameterSpec(abyte, this.spr_u203C_);
         PBEKeySpec pbekeyspec = new PBEKeySpec(achar);
         SecretKey secretkey = secretkeyfactory.generateSecret(pbekeyspec);
         mac.init(secretkey, pbeparameterspec);
         return new sprkxa(this, abyte, mac, achar);
      } catch (Exception exception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fQ\u0018]\u0015ZYK\u0016\u001f\u001aM\u001c^\rZYr8|Y\\\u0018S\u001aJ\u0015^\rP\u000b\u0005Y"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprscb(sprtzd sprtzd) {
      this.spr_u2031_ = sprtzd;
   }

   public static com.spire.presentation.packages.sprtzd spr_u2535__u203B_(com.spire.presentation.packages.sprscb arg0) {
      com.spire.presentation.packages.sprtzd recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static int spr_u2538__u203B_(com.spire.presentation.packages.sprscb arg0) {
      int recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }
}
