package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class sprtud implements sprkk {
   private sprsud spr_u203C_ = new sprsud(new sprkvd());
   private MessageDigest spr_u201D_;
   private Mac spr_u2031_;

      public void spr_u244A__uFEFF__u2014_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1) throws com.spire.presentation.packages.sprzod {
      com.spire.presentation.packages.sprsud recoveredValue0 = ((com.spire.presentation.packages.sprtud)(this)).spr_u203C_;
      com.spire.presentation.packages.sprtzd recoveredValue1 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
      java.security.MessageDigest recoveredValue2 = ((com.spire.presentation.packages.sprsud)(recoveredValue0)).spr_u322E__u20DE__u21AE_((com.spire.presentation.packages.sprtzd)(recoveredValue1));
      ((com.spire.presentation.packages.sprtud)(this)).spr_u201D_ = recoveredValue2;
      com.spire.presentation.packages.sprsud recoveredValue3 = ((com.spire.presentation.packages.sprtud)(this)).spr_u203C_;
      com.spire.presentation.packages.sprtzd recoveredValue4 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_();
      javax.crypto.Mac recoveredValue5 = ((com.spire.presentation.packages.sprsud)(recoveredValue3)).spr_u258A__u21A1_((com.spire.presentation.packages.sprtzd)(recoveredValue4));
      ((com.spire.presentation.packages.sprtud)(this)).spr_u2031_ = recoveredValue5;
      return;
   }


   public sprtud spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_ = new sprsud(new spritd(provider));
      return this;
   }

   public sprtud spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_ = new sprsud(new sprrwd(s));
      return this;
   }

   @Override
   public byte[] spr_u258E__uFEFF__u2014_/* $VF was: spr▎﻿— */(byte[] abyte, byte[] abyte1) throws sprzod {
      try {
         this.spr_u2031_.init(new SecretKeySpec(abyte, this.spr_u2031_.getAlgorithm()));
         return this.spr_u2031_.doFinal(abyte1);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprzod(
            new StringBuilder().insert(0, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("&u)x5f%4)z`g%`5dz4")).append(generalsecurityexception.getMessage()).toString(),
            generalsecurityexception
         );
      }
   }

   @Override
   public byte[] spr_u2591__uFEFF__u2014_/* $VF was: spr░﻿— */(byte[] abyte) {
      return this.spr_u201D_.digest(abyte);
   }
}
