package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;

public class sprxqf extends KeyGeneratorSpi {
   private SecureRandom spr_u203C_;
   private spriai spr_u201D_;
   private sprcii spr_u2031_;

   @Override
   public void engineInit(SecureRandom securerandom) {
      throw new UnsupportedOperationException(
         spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0017\u0001\u0015\u0005\u0013\r\b\nG\n\b\u0010G\u0017\u0012\u0014\u0017\u000b\u0015\u0010\u0002\u0000")
      );
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      this.spr_u203C_ = securerandom;
      if (algorithmparameterspec instanceof sprcii) {
         this.spr_u2031_ = (sprcii)algorithmparameterspec;
         this.spr_u201D_ = null;
      } else if (algorithmparameterspec instanceof spriai) {
         this.spr_u2031_ = null;
         this.spr_u201D_ = (spriai)algorithmparameterspec;
      } else {
         throw new InvalidAlgorithmParameterException(sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("O.Q.U7T`I0_#"));
      }
   }

   @Override
   public SecretKey engineGenerateKey() {
      if (this.spr_u2031_ != null) {
         sprejf sprejf = (sprejf)this.spr_u2031_.spr_u2157_/* $VF was: spr⅗ */();
         sprki sprki = new sprnhg(this.spr_u203C_).spr_u2247__u00AC_/* $VF was: spr≇¬ */(sprejf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         sprkdk sprkdkx = new sprkdk(
            new SecretKeySpec(sprki.spr_u2519__u2013_/* $VF was: spr┙– */(), this.spr_u2031_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), sprki.spr_u2525__u2013_/* $VF was: spr┥– */()
         );

         try {
            sprki.destroy();
            return sprkdkx;
         } catch (DestroyFailedException destroyfailedexception) {
            throw new IllegalStateException(
               spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0001\u001eD\u0004\b\u0002\u0005\t\u0011\u0017D\u0001\u0005\u000e\b\u0002\u0000")
            );
         }
      } else {
         spruof spruof = (spruof)this.spr_u201D_.spr_u25D1__u2042_/* $VF was: spr◑⁂ */();
         sprsgg sprsgg = new sprsgg(spruof.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte = this.spr_u201D_.spr_u2525__u2013_/* $VF was: spr┥– */();
         byte[] abyte1 = sprsgg.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(abyte);
         sprkdk sprkdk = new sprkdk(new SecretKeySpec(abyte1, this.spr_u201D_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), abyte);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         return sprkdk;
      }
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fJ%H!N)U.\u001a.U4\u001a3O0J/H4_$"));
   }
}
