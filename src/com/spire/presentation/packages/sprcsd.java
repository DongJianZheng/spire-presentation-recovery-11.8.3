package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class sprcsd implements sproa {
   private SecretKey spr_u203C_;
   private sprije spr_u201D_;
   private Cipher spr_u2031_;
   public final com.spire.presentation.packages.spruud spr_u2026_;

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }

   public sprcsd(spruud spruud, sprtzd sprtzd, int i, SecureRandom securerandom) throws sprzod {
      super();
      spruud spruudx = spruud;
      this.spr_u2026_ = spruud;
      KeyGenerator keygenerator = spruud.spr_u201D__u21C7_/* $VF was: spr”⇇ */(spruudx).spr_u251E__u21A0_/* $VF was: spr┞↠ */(sprtzd);
      if (securerandom == null) {
         securerandom = new SecureRandom();
      }

      sprcsd sprcsd;
      if (i < 0) {
         sprcsd = this;
         keygenerator.init(securerandom);
      } else {
         keygenerator.init(i, securerandom);
         sprcsd = this;
      }

      sprcsd.spr_u2031_ = spruud.spr_u201D__u21C7_/* $VF was: spr”⇇ */(spruud).spr_u25CF__u21A1_/* $VF was: spr●↡ */(sprtzd);
      this.spr_u203C_ = keygenerator.generateKey();
      AlgorithmParameters algorithmparameters = spruud.spr_u201D__u21C7_/* $VF was: spr”⇇ */(spruud).spr_u2502__u21A0_/* $VF was: spr│↠ */(sprtzd, this.spr_u203C_, securerandom);

      try {
         this.spr_u2031_.init(1, this.spr_u203C_, algorithmparameters, securerandom);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprzod(
            new StringBuilder()
               .insert(0, sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\\\nP\u0007WKF\u0004\u0012\u0002\\\u0002F\u0002S\u0007[\u0011WKQ\u0002B\u0003W\u0019\bK"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }

      if (algorithmparameters == null) {
         algorithmparameters = this.spr_u2031_.getParameters();
      }

      this.spr_u201D_ = spruud.spr_u201D__u21C7_/* $VF was: spr”⇇ */(spruud).spr_u2544__u2042_/* $VF was: spr╄⁂ */(sprtzd, algorithmparameters);
   }

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new sprgib(this.spr_u201D_, this.spr_u203C_);
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new CipherOutputStream(outputstream, this.spr_u2031_);
   }
}
