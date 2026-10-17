package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;

public class sprmvd implements sprha {
   private Mac spr_u2020_;
   private SecureRandom spr_u203C_;
   private sprije spr_u201D_;
   private SecretKey spr_u2031_;
   public final com.spire.presentation.packages.sprkqd spr_u2026_;

   public AlgorithmParameterSpec spr_u2546__u21A1_/* $VF was: spr╆↡ */(sprtzd sprtzd, SecretKey secretkey) throws sprlqd {
      try {
         if (sprtzd.equals(sprm.spr_u2519_)) {
            byte[] abyte1 = new byte[8];
            boolean flag = true;
            byte[] abyte = abyte1;
            this.spr_u203C_.nextBytes(abyte);
            return new RC2ParameterSpec(secretkey.getEncoded().length * 8, abyte);
         } else {
            return sprkqd.spr_u2533__u21A0_/* $VF was: spr┳↠ */(this.spr_u2026_).spr_u2553__u21A1_/* $VF was: spr╓↡ */(sprtzd).generateParameters().getParameterSpec(IvParameterSpec.class);
         }
      } catch (GeneralSecurityException generalsecurityexception) {
         return null;
      }
   }

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new sprgib(this.spr_u201D_, this.spr_u2031_);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2020_.doFinal();
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprdbd(this.spr_u2020_);
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }

   public sprmvd(sprkqd sprkqd, sprtzd sprtzd, int i, SecureRandom securerandom) throws sprlqd {
      super();
      sprkqd sprkqdx = sprkqd;
      this.spr_u2026_ = sprkqd;
      KeyGenerator keygenerator = sprkqd.spr_u2533__u21A0_/* $VF was: spr┳↠ */(sprkqdx).spr_u251E__u21A0_/* $VF was: spr┞↠ */(sprtzd);
      if (securerandom == null) {
         securerandom = new SecureRandom();
      }

      this.spr_u203C_ = securerandom;
      sprmvd sprmvd;
      if (i < 0) {
         sprmvd = this;
         keygenerator.init(securerandom);
      } else {
         keygenerator.init(i, securerandom);
         sprmvd = this;
      }

      sprmvd.spr_u2031_ = keygenerator.generateKey();
      AlgorithmParameterSpec algorithmparameterspec = this.spr_u2546__u21A1_/* $VF was: spr╆↡ */(sprtzd, this.spr_u2031_);
      this.spr_u201D_ = sprkqd.spr_u2533__u21A0_/* $VF was: spr┳↠ */(sprkqd).spr_u2581__u2042_/* $VF was: spr▁⁂ */(sprtzd, algorithmparameterspec);
      this.spr_u2020_ = sprkqd.spr_u2533__u21A0_/* $VF was: spr┳↠ */(sprkqd).spr_u233B__u21A0_/* $VF was: spr⌻↠ */(this.spr_u2031_, this.spr_u201D_);
   }
}
