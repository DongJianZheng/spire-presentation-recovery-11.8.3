package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;

public class sprhhc extends KeyPairGenerator {
   public sprdgd spr_u2026_;
   public static final int spr_u203C_ = 12;
   public static final BigInteger spr_u201D_ = BigInteger.valueOf(65537L);
   public sprold spr_u2031_;

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2031_ = new sprold(spr_u201D_, securerandom, i, 12);
      this.spr_u2026_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2031_);
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof RSAKeyGenParameterSpec)) {
         throw new InvalidAlgorithmParameterException(
            sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Q\u000eS\u000eL\nU\nSON\rK\nB\u001b\u0001\u0001N\u001b\u0001\u000e\u0001=r.j\nX(D\u0001q\u000eS\u000eL\nU\nS<Q\nB"
            )
         );
      }

      RSAKeyGenParameterSpec rsakeygenparameterspec = (RSAKeyGenParameterSpec)algorithmparameterspec;
      this.spr_u2031_ = new sprold(rsakeygenparameterspec.getPublicExponent(), securerandom, rsakeygenparameterspec.getKeysize(), 12);
      this.spr_u2026_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2031_);
   }

   @Override
   public KeyPair generateKeyPair() {
      sprwnd sprwnd;
      sprmtc sprmtc = (sprmtc)(sprwnd = this.spr_u2026_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprisc sprisc = (sprisc)sprwnd.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprhjc(sprmtc), new sprylc(sprisc));
   }

   public sprhhc() {
      super("RSA");
      this.spr_u2026_ = new sprdgd();
      this.spr_u2031_ = new sprold(spr_u201D_, new SecureRandom(), 2048, 12);
      this.spr_u2026_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2031_);
   }

   public sprhhc(String s) {
      super(s);
   }
}
