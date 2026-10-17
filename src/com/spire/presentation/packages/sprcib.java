package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprcib extends sprfib {
   public sprocb spr_u2031_;

   @Override
   public KeyPair generateKeyPair() {
      sprwnd sprwnd;
      sprlhb sprlhb = (sprlhb)(sprwnd = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u252B_/* $VF was: spr┫ */();
      sprzcb sprzcb = (sprzcb)sprwnd.spr_u2155_/* $VF was: spr⅕ */();
      return new KeyPair(new sprodb(sprzcb), new sprreb(sprlhb));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec) throws InvalidAlgorithmParameterException {
      this.spr_u2031_ = new sprocb();
      super.initialize(algorithmparameterspec);
      sprhhb sprhhb = (sprhhb)algorithmparameterspec;
      spreza spreza = new spreza(new SecureRandom(), new sprfcb(sprhhb.spr_u21AE__u2042_/* $VF was: spr↮⁂ */(), sprhhb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */()));
      this.spr_u2031_.spr_u250D_/* $VF was: spr┍ */(spreza);
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      spryma spryma = new spryma();

      try {
         this.initialize(spryma);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
      }
   }

   public sprcib() {
      super(sprvrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017h\u001fg3n9n\u0019H\u001b&h"));
   }

   public sprcib(String s) {
      super(s);
   }
}
