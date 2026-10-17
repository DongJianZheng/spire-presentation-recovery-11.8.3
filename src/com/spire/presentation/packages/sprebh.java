package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Signature;

public class sprebh implements sprtm {
   private int spr_u2018_;
   private sprjzg spr_u2020_;
   private SecureRandom spr_u2026_;
   private int spr_u203C_;
   private sprmrg spr_u201D_;
   private sprcyg spr_u2031_ = new sprcyg(new sprrul());

   public sprebh spr_u2242__u232B_/* $VF was: spr≂⌫ */(String s) {
      this.spr_u201D_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      return this;
   }

   @Override
   public sprli spr_u25A0__u2013_/* $VF was: spr■– */(int i, sprmah sprmah) throws sprtqg {
      return sprmah instanceof sprprg
         ? this.spr_u2506__u232B_/* $VF was: spr┆⌫ */(i, sprmah.spr_u2595__u2013_/* $VF was: spr▕– */(), ((sprprg)sprmah).spr_u25D1__u2042_/* $VF was: spr◑⁂ */())
         : this.spr_u2506__u232B_/* $VF was: spr┆⌫ */(i, sprmah.spr_u2595__u2013_/* $VF was: spr▕– */(), this.spr_u2020_.spr_u258F__u2326_/* $VF was: spr▏⌦ */(sprmah));
   }

   public sprebh spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprcyg(new sprxil(s));
      this.spr_u2020_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      this.spr_u201D_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      return this;
   }

   public sprebh spr_u258A__u2326_/* $VF was: spr▊⌦ */(Provider provider) {
      this.spr_u201D_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      return this;
   }

   public sprebh spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprcyg(new sprkhi(provider));
      this.spr_u2020_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      this.spr_u201D_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      return this;
   }

   public sprli spr_u2506__u232B_/* $VF was: spr┆⌫ */(int i, long j, PrivateKey privatekey) throws sprtqg {
      sprsm sprsmx = this.spr_u201D_.spr_u2535__u2013_/* $VF was: spr┵– */().spr_u2534_/* $VF was: spr┴ */(this.spr_u2018_);
      sprsm sprsmx__local50_13 = this.spr_u201D_.spr_u2535__u2013_/* $VF was: spr┵– */().spr_u2534_/* $VF was: spr┴ */(this.spr_u2018_);
      Signature signature = this.spr_u2031_.spr_u2155__u2326_/* $VF was: spr⅕⌦ */(this.spr_u203C_, this.spr_u2018_);

      try {
         if (this.spr_u2026_ != null) {
            signature.initSign(privatekey, this.spr_u2026_);
         } else {
            signature.initSign(privatekey);
         }
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprtqg(sprjyk.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@6O,G$\u000e+K9\u0000"), invalidkeyexception);
      }

      return new sprvqg(this, i, j, sprsmx__local50_13, sprsmx__local50_13, signature);
   }

   public sprebh(int i, int j) {
      this.spr_u201D_ = new sprmrg();
      this.spr_u2020_ = new sprjzg();
      this.spr_u203C_ = i;
      this.spr_u2018_ = j;
   }

   public sprebh spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2026_ = securerandom;
      return this;
   }

   public static int spr_u2528__u232B_(sprebh arg0) {
      return arg0.spr_u203C_;
   }


    public static  int spr_u253A__u2326_(sprebh arg0) {
        return arg0.spr_u2018_;
    }
}
