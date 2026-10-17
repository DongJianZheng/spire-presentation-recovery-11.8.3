package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;

public class sprzgf extends KeyGeneratorSpi {
   private sprcii spr_u203C_;
   private SecureRandom spr_u201D_;
   private spriai spr_u2031_;

   @Override
   public void engineInit(SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprfto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001et4v0p8k?$?k%$\"q!t>v%a5"));
   }

   @Override
   public SecretKey engineGenerateKey() {
      if (this.spr_u203C_ != null) {
         sprlbf sprlbf = (sprlbf)this.spr_u203C_.spr_u2157_/* $VF was: spr⅗ */();
         sprki sprki = new sprseg(this.spr_u201D_).spr_u2247__u00AC_/* $VF was: spr≇¬ */(sprlbf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         sprkdk sprkdkx = new sprkdk(
            new SecretKeySpec(sprki.spr_u2519__u2013_/* $VF was: spr┙– */(), this.spr_u203C_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), sprki.spr_u2525__u2013_/* $VF was: spr┥– */()
         );

         try {
            sprki.destroy();
            return sprkdkx;
         } catch (DestroyFailedException destroyfailedexception) {
            throw new IllegalStateException(sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e9\f|\u00160\u0010=\u001b)\u0005|\u0013=\u001c0\u00108"));
         }
      } else {
         sprxze sprxze = (sprxze)this.spr_u2031_.spr_u25D1__u2042_/* $VF was: spr◑⁂ */();
         sprotf sprotf = new sprotf(sprxze.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte = this.spr_u2031_.spr_u2525__u2013_/* $VF was: spr┥– */();
         byte[] abyte1 = sprotf.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(abyte);
         sprkdk sprkdk = new sprkdk(new SecretKeySpec(abyte1, this.spr_u2031_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), abyte);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         return sprkdk;
      }
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprfto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001et4v0p8k?$?k%$\"q!t>v%a5"));
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      this.spr_u201D_ = securerandom;
      if (algorithmparameterspec instanceof sprcii) {
         this.spr_u203C_ = (sprcii)algorithmparameterspec;
         this.spr_u2031_ = null;
      } else if (algorithmparameterspec instanceof spriai) {
         this.spr_u203C_ = null;
         this.spr_u2031_ = (spriai)algorithmparameterspec;
      } else {
         throw new InvalidAlgorithmParameterException(sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00002\u001e2\u001a+\u001b|\u0006,\u0010?"));
      }
   }
}
