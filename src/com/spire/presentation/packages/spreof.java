package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;

public class spreof extends KeyGeneratorSpi {
   private sprcii spr_u203C_;
   private spriai spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      this.spr_u2031_ = securerandom;
      if (algorithmparameterspec instanceof sprcii) {
         this.spr_u203C_ = (sprcii)algorithmparameterspec;
         this.spr_u201D_ = null;
      } else if (algorithmparameterspec instanceof spriai) {
         this.spr_u203C_ = null;
         this.spr_u201D_ = (spriai)algorithmparameterspec;
      } else {
         throw new InvalidAlgorithmParameterException(sprwjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016i\bi\fp\r'\u0010w\u0006d"));
      }
   }

   @Override
   public void engineInit(SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("k1A3E5M.JaJ.PaW4T1K3P$@"));
   }

   @Override
   public SecretKey engineGenerateKey() {
      if (this.spr_u203C_ != null) {
         sprzsf sprzsf = (sprzsf)this.spr_u203C_.spr_u2157_/* $VF was: spr⅗ */();
         sprki sprki = new sprzvf(this.spr_u2031_).spr_u2247__u00AC_/* $VF was: spr≇¬ */(sprzsf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         sprkdk sprkdkx = new sprkdk(
            new SecretKeySpec(sprki.spr_u2519__u2013_/* $VF was: spr┙– */(), this.spr_u203C_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), sprki.spr_u2525__u2013_/* $VF was: spr┥– */()
         );

         try {
            sprki.destroy();
            return sprkdkx;
         } catch (DestroyFailedException destroyfailedexception) {
            throw new IllegalStateException(sprwjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bb\u001a'\u0000k\u0006f\rr\u0013'\u0005f\nk\u0006c"));
         }
      } else {
         sprbpf sprbpf = (sprbpf)this.spr_u201D_.spr_u25D1__u2042_/* $VF was: spr◑⁂ */();
         sprdvf sprdvf = new sprdvf(sprbpf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte = this.spr_u201D_.spr_u2525__u2013_/* $VF was: spr┥– */();
         byte[] abyte1 = sprdvf.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(abyte);
         sprkdk sprkdk = new sprkdk(new SecretKeySpec(abyte1, this.spr_u201D_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), abyte);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         return sprkdk;
      }
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("k1A3E5M.JaJ.PaW4T1K3P$@"));
   }
}
