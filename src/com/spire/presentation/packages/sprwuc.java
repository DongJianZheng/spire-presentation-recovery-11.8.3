package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;

public class sprwuc extends KeyPairGenerator {
   public sprred spr_u2018_ = new sprred();
   public boolean spr_u2020_;
   public int spr_u2026_;
   public SecureRandom spr_u203C_;
   public sprfhd spr_u201D_;
   public int spr_u2031_ = 1024;

   public sprwuc() {
      super("DSA");
      this.spr_u2026_ = 20;
      this.spr_u203C_ = new SecureRandom();
      this.spr_u2020_ = false;
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      if (i >= 512 && i <= 4096 && (i >= 1024 || i % 64 == 0) && (i < 1024 || i % 1024 == 0)) {
         this.spr_u2031_ = i;
         this.spr_u203C_ = securerandom;
      } else {
         throw new InvalidParameterException(
            sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "NUODSFII\u001dLHRI\u0001_D\u001dGONP\u0001\b\u0010\u000f\u0001\u0010\u0001\t\u0011\u0004\u0017\u001d@SE\u001d@\u001dLHMIHMMX\u0001RG\u001d\u0010\r\u0013\t\u0001\\CRWX\u0001\f\u0011\u000f\u0015"
            )
         );
      }
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof DSAParameterSpec)) {
         throw new InvalidAlgorithmParameterException(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */(">V<V#R:R<\u0017!U$R-CnY!CnVns\u001dv\u001eV<V#R:R<d>R-"));
      }

      DSAParameterSpec dsaparameterspec = (DSAParameterSpec)algorithmparameterspec;
      this.spr_u201D_ = new sprfhd(securerandom, new sprcld(dsaparameterspec.getP(), dsaparameterspec.getQ(), dsaparameterspec.getG()));
      this.spr_u2018_.spr_u250D_/* $VF was: spr┍ */(this.spr_u201D_);
      this.spr_u2020_ = true;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2020_) {
         sprynd sprynd;
         (sprynd = new sprynd()).spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u2031_, this.spr_u2026_, this.spr_u203C_);
         this.spr_u201D_ = new sprfhd(this.spr_u203C_, sprynd.spr_u2580__uFE3B_/* $VF was: spr▀︻ */());
         this.spr_u2018_.spr_u250D_/* $VF was: spr┍ */(this.spr_u201D_);
         this.spr_u2020_ = true;
      }

      sprwnd sprwnd;
      spruld spruld = (spruld)(sprwnd = this.spr_u2018_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprlnd sprlnd = (sprlnd)sprwnd.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprtzc(spruld), new sprfxc(sprlnd));
   }
}
