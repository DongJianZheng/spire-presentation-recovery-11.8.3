package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;

public class sprgtf extends KeyGeneratorSpi {
   private spriai spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprcii spr_u2031_;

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
         throw new InvalidAlgorithmParameterException(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fF\u0011F\u0015_\u0014\b\tX\u001fK"));
      }
   }

   @Override
   public void engineInit(SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F9l;h=`&gig&}iz<y9f;},m"));
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\nM\bI\u000eA\u0015FZF\u0015\\Z[\u000fX\nG\b\\\u001fL"));
   }

   @Override
   public SecretKey engineGenerateKey() {
      if (this.spr_u2031_ != null) {
         sprgrf sprgrf = (sprgrf)this.spr_u2031_.spr_u2157_/* $VF was: spr⅗ */();
         sprki sprki = new sprmxf(this.spr_u201D_).spr_u2247__u00AC_/* $VF was: spr≇¬ */(sprgrf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         sprkdk sprkdkx = new sprkdk(
            new SecretKeySpec(sprki.spr_u2519__u2013_/* $VF was: spr┙– */(), this.spr_u2031_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), sprki.spr_u2525__u2013_/* $VF was: spr┥– */()
         );

         try {
            sprki.destroy();
            return sprkdkx;
         } catch (DestroyFailedException destroyfailedexception) {
            throw new IllegalStateException(sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"l0)*e,h'|9)/h e,m"));
         }
      } else {
         sprukf sprukf = (sprukf)this.spr_u203C_.spr_u25D1__u2042_/* $VF was: spr◑⁂ */();
         sprlcg sprlcg = new sprlcg(sprukf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte = this.spr_u203C_.spr_u2525__u2013_/* $VF was: spr┥– */();
         byte[] abyte1 = sprlcg.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(abyte);
         sprkdk sprkdk = new sprkdk(new SecretKeySpec(abyte1, this.spr_u203C_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), abyte);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         return sprkdk;
      }
   }
}
