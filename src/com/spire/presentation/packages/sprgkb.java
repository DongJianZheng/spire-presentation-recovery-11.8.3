package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class sprgkb extends KeyGeneratorSpi {
   public int spr_u2020_;
   public sprwed spr_u2026_;
   public int spr_u203C_;
   public boolean spr_u201D_ = true;
   public String spr_u2031_;

   public sprgkb(String s, int i, sprwed sprwed) {
      this.spr_u2031_ = s;
      this.spr_u2020_ = this.spr_u203C_ = i;
      this.spr_u2026_ = sprwed;
   }

   @Override
   public SecretKey engineGenerateKey() {
      if (this.spr_u201D_) {
         this.spr_u2026_.spr_u250D_/* $VF was: spr┍ */(new sprccb(new SecureRandom(), this.spr_u203C_));
         this.spr_u201D_ = false;
      }

      return new SecretKeySpec(this.spr_u2026_.spr_u258B__uFE3C_/* $VF was: spr▋︼ */(), this.spr_u2031_);
   }

   @Override
   public void engineInit(SecureRandom securerandom) {
      if (securerandom != null) {
         this.spr_u2026_.spr_u250D_/* $VF was: spr┍ */(new sprccb(securerandom, this.spr_u203C_));
         this.spr_u201D_ = false;
      }
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      try {
         if (securerandom == null) {
            securerandom = new SecureRandom();
         }

         this.spr_u2026_.spr_u250D_/* $VF was: spr┍ */(new sprccb(securerandom, i));
         this.spr_u201D_ = false;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new InvalidParameterException(illegalargumentexception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(sprbjk.spr_u2156__u201C_/* $VF was: spr⅖“ */("}3G|z1C0V1V2G9W"));
   }
}
