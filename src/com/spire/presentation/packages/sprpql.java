package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class sprpql implements sprpp {
   private sprpvl spr_u203C_ = new sprpvl(new sprrul());
   private Mac spr_u201D_;
   private MessageDigest spr_u2031_;

   public sprpql spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_ = new sprpvl(new sprkhi(provider));
      return this;
   }

   @Override
   public byte[] spr_u258E__uFEFF__u2014_/* $VF was: spr▎﻿— */(byte[] abyte, byte[] abyte1) throws sprcsl {
      try {
         this.spr_u201D_.init(new SecretKeySpec(abyte, this.spr_u201D_.getAlgorithm()));
         return this.spr_u201D_.doFinal(abyte1);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprppx.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0012O\u001fS\u0001CSO\u001d\u0006\u0000C\u0007S\u0003\u001cS"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

      public void spr_u25A4__u2013_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1) throws com.spire.presentation.packages.sprcsl {
      com.spire.presentation.packages.sprpvl recoveredValue0 = ((com.spire.presentation.packages.sprpql)(this)).spr_u203C_;
      com.spire.presentation.packages.sprlem recoveredValue1 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
      java.security.MessageDigest recoveredValue2 = ((com.spire.presentation.packages.sprpvl)(recoveredValue0)).spr_u2157__u224B_((com.spire.presentation.packages.sprlem)(recoveredValue1));
      ((com.spire.presentation.packages.sprpql)(this)).spr_u2031_ = recoveredValue2;
      com.spire.presentation.packages.sprpvl recoveredValue3 = ((com.spire.presentation.packages.sprpql)(this)).spr_u203C_;
      com.spire.presentation.packages.sprlem recoveredValue4 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
      javax.crypto.Mac recoveredValue5 = ((com.spire.presentation.packages.sprpvl)(recoveredValue3)).spr_u2582__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue4));
      ((com.spire.presentation.packages.sprpql)(this)).spr_u201D_ = recoveredValue5;
      return;
   }


   public sprpql spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_ = new sprpvl(new sprxil(s));
      return this;
   }

   @Override
   public byte[] spr_u2591__uFEFF__u2014_/* $VF was: spr░﻿— */(byte[] abyte) {
      return this.spr_u2031_.digest(abyte);
   }
}
