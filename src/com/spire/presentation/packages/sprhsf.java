package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;

public class sprhsf extends KeyGeneratorSpi {
   private spriai spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprcii spr_u2031_;

   @Override
   public SecretKey engineGenerateKey() {
      if (this.spr_u2031_ != null) {
         sprbmf sprbmf = (sprbmf)this.spr_u2031_.spr_u2157_/* $VF was: spr⅗ */();
         sprki sprki = new sprbcg(this.spr_u201D_).spr_u2247__u00AC_/* $VF was: spr≇¬ */(sprbmf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         sprkdk sprkdkx = new sprkdk(
            new SecretKeySpec(sprki.spr_u2519__u2013_/* $VF was: spr┙– */(), this.spr_u2031_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), sprki.spr_u2525__u2013_/* $VF was: spr┥– */()
         );

         try {
            sprki.destroy();
            return sprkdkx;
         } catch (DestroyFailedException destroyfailedexception) {
            throw new IllegalStateException(sprbva.spr_u2156__u201C_/* $VF was: spr⅖“ */("Iv[3A\u007fGrLfR3DrK\u007fGw"));
         }
      } else {
         sprvlf sprvlf = (sprvlf)this.spr_u203C_.spr_u25D1__u2042_/* $VF was: spr◑⁂ */();
         spruyf spruyf = new spruyf(sprvlf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte = this.spr_u203C_.spr_u2525__u2013_/* $VF was: spr┥– */();
         byte[] abyte1 = spruyf.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(abyte);
         sprkdk sprkdk = new sprkdk(new SecretKeySpec(abyte1, this.spr_u203C_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), abyte);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         return sprkdk;
      }
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprpdo.spr_u2156__u201C_/* $VF was: spr⅖“ */("T3~1z7r,ucu,och6k3t1o&\u007f"));
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      this.spr_u201D_ = securerandom;
      if (algorithmparameterspec instanceof sprcii) {
         this.spr_u2031_ = (sprcii)algorithmparameterspec;
         this.spr_u203C_ = null;
      } else if (algorithmparameterspec instanceof spriai) {
         this.spr_u2031_ = null;
         this.spr_u203C_ = (spriai)algorithmparameterspec;
      } else {
         throw new InvalidAlgorithmParameterException(sprbva.spr_u2156__u201C_/* $VF was: spr⅖“ */("W}I}MdL3QcGp"));
      }
   }

   @Override
   public void engineInit(SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprpdo.spr_u2156__u201C_/* $VF was: spr⅖“ */("T3~1z7r,ucu,och6k3t1o&\u007f"));
   }
}
