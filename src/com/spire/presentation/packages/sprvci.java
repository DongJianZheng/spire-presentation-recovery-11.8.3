package com.spire.presentation.packages;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class sprvci extends DHPrivateKeySpec {
   private final DHParameterSpec spr_u2031_;

   public DHParameterSpec spr_u253E__u2013_/* $VF was: spr┾– */() {
      return this.spr_u2031_;
   }

   public sprvci(BigInteger biginteger, DHParameterSpec dhparameterspec) {
      super(biginteger, dhparameterspec.getP(), dhparameterspec.getG());
      this.spr_u2031_ = dhparameterspec;
   }
}
