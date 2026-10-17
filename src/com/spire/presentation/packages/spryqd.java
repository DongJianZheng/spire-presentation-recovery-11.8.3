package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class spryqd implements sproa {
   private Cipher spr_u2026_;
   private sprije spr_u201D_;
   private SecretKey spr_u2031_;
   public final com.spire.presentation.packages.sprasd spr_u203C_;

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new sprgib(this.spr_u201D_, this.spr_u2031_);
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new CipherOutputStream(outputstream, this.spr_u2026_);
   }

   public spryqd(sprasd sprasd, sprtzd sprtzd, int i, SecureRandom securerandom) throws sprlqd {
      super();
      sprasd sprasdx = sprasd;
      this.spr_u203C_ = sprasd;
      KeyGenerator keygenerator = sprasd.spr_u251D__u21A1_/* $VF was: spr┝↡ */(sprasdx).spr_u251E__u21A0_/* $VF was: spr┞↠ */(sprtzd);
      if (securerandom == null) {
         securerandom = new SecureRandom();
      }

      spryqd spryqd;
      if (i < 0) {
         spryqd = this;
         keygenerator.init(securerandom);
      } else {
         if (sprtzd.equals(sprm.spr_u246B_) && i == 192) {
            i = 168;
         }

         keygenerator.init(i, securerandom);
         spryqd = this;
      }

      spryqd.spr_u2026_ = sprasd.spr_u251D__u21A1_/* $VF was: spr┝↡ */(sprasd).spr_u25CF__u21A1_/* $VF was: spr●↡ */(sprtzd);
      this.spr_u2031_ = keygenerator.generateKey();
      AlgorithmParameters algorithmparameters = sprasd.spr_u251D__u21A1_/* $VF was: spr┝↡ */(sprasd).spr_u2502__u21A0_/* $VF was: spr│↠ */(sprtzd, this.spr_u2031_, securerandom);

      try {
         this.spr_u2026_.init(1, this.spr_u2031_, algorithmparameters, securerandom);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("+L?@2G~V1\u00027L7V7C2K$G~A7R6G,\u0018~"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }

      if (algorithmparameters == null) {
         algorithmparameters = this.spr_u2026_.getParameters();
      }

      this.spr_u201D_ = sprasd.spr_u251D__u21A1_/* $VF was: spr┝↡ */(sprasd).spr_u2544__u2042_/* $VF was: spr╄⁂ */(sprtzd, algorithmparameters);
   }
}
