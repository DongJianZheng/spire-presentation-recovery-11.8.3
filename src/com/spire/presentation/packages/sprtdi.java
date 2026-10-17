package com.spire.presentation.packages;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprtdi extends DHPublicKeySpec {
   private final DHParameterSpec spr_u2031_;

   public sprtdi(BigInteger biginteger, DHParameterSpec dhparameterspec) {
      super(biginteger, dhparameterspec.getP(), dhparameterspec.getG());
      this.spr_u2031_ = dhparameterspec;
   }

   public DHParameterSpec spr_u253E__u2013_/* $VF was: spr┾– */() {
      return this.spr_u2031_;
   }
}
