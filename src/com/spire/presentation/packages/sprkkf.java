package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;

public class sprkkf extends KeyGeneratorSpi {
   private spriai spr_u2026_;
   private sprwuf spr_u203C_;
   private sprcii spr_u201D_;
   private SecureRandom spr_u2031_;

   public sprkkf() {
      this(null);
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprctr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d57731;*<e<*&e!0\"5=7& 6"));
   }

   @Override
   public SecretKey engineGenerateKey() {
      if (this.spr_u201D_ != null) {
         sprcnf sprcnf = (sprcnf)this.spr_u201D_.spr_u2157_/* $VF was: spr⅗ */();
         sprki sprki = new sprsmg(this.spr_u2031_).spr_u2247__u00AC_/* $VF was: spr≇¬ */(sprcnf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         sprkdk sprkdkx = new sprkdk(
            new SecretKeySpec(sprki.spr_u2519__u2013_/* $VF was: spr┙– */(), this.spr_u201D_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), sprki.spr_u2525__u2013_/* $VF was: spr┥– */()
         );

         try {
            sprki.destroy();
            return sprkdkx;
         } catch (DestroyFailedException destroyfailedexception) {
            throw new IllegalStateException(sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */(":K(\u000e2B4O?[!\u000e7O8B4J"));
         }
      } else {
         sprosf sprosf = (sprosf)this.spr_u2026_.spr_u25D1__u2042_/* $VF was: spr◑⁂ */();
         sprwjg sprwjg = new sprwjg(sprosf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte = this.spr_u2026_.spr_u2525__u2013_/* $VF was: spr┥– */();
         byte[] abyte1 = sprwjg.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(abyte);
         sprkdk sprkdk = new sprkdk(new SecretKeySpec(abyte1, this.spr_u2026_.spr_u2593__u233C_/* $VF was: spr▓⌼ */()), abyte);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         return sprkdk;
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      this.spr_u2031_ = securerandom;
      if (algorithmparameterspec instanceof sprcii) {
         this.spr_u201D_ = (sprcii)algorithmparameterspec;
         this.spr_u2026_ = null;
         String s;
         if (this.spr_u203C_ != null
            && !(s = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())).equals(this.spr_u201D_.spr_u2157_/* $VF was: spr⅗ */().getAlgorithm())) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, sprctr.spr_u2156__u201C_/* $VF was: spr⅖“ */(".7<r\"7+7731=7r)=&9 6e&*r")).append(s).toString()
            );
         }
      } else {
         if (!(algorithmparameterspec instanceof spriai)) {
            throw new InvalidAlgorithmParameterException(sprctr.spr_u2156__u201C_/* $VF was: spr⅖“ */("0<.<*%+r6\" 1"));
         }

         this.spr_u201D_ = null;
         this.spr_u2026_ = (spriai)algorithmparameterspec;
         String s1;
         if (this.spr_u203C_ != null
            && !(s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())).equals(this.spr_u2026_.spr_u25D1__u2042_/* $VF was: spr◑⁂ */().getAlgorithm())) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */(":K(\u000e6K?K#O%A#\u000e=A2E4JqZ>\u000e")).append(s1).toString()
            );
         }
      }
   }

   @Override
   public void engineInit(SecureRandom securerandom) {
      throw new UnsupportedOperationException(sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("a!K#O%G>@q@>Zq]$^!A#Z4J"));
   }

   public sprkkf(sprwuf sprwuf) {
      this.spr_u203C_ = sprwuf;
   }
}
