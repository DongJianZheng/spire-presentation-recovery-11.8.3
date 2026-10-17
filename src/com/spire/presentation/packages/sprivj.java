package com.spire.presentation.packages;

import java.security.cert.CertPathParameters;
import java.security.cert.X509Certificate;
import java.util.Set;

public class sprivj implements CertPathParameters {
   private final sprgak spr_u203C_;
   private final Set<X509Certificate> spr_u201D_;
   private final int spr_u2031_;

   public Set spr_u21A1__u201D_/* $VF was: spr↡” */() {
      return this.spr_u201D_;
   }

   public int spr_u2582__u201D_/* $VF was: spr▂” */() {
      return this.spr_u2031_;
   }

   @Override
   public Object clone() {
      return this;
   }

   public sprgak spr_u2022__u2440_/* $VF was: spr•⑀ */() {
      return this.spr_u203C_;
   }

   private sprivj(com.spire.presentation.packages.spritj arg0) {
      super();
      com.spire.presentation.packages.sprgak recoveredValue0 = com.spire.presentation.packages.spritj.spr_u224B__u2444_((com.spire.presentation.packages.spritj)(arg0));
      this.spr_u203C_ = recoveredValue0;
      java.util.Set recoveredValue1 = com.spire.presentation.packages.spritj.spr_u2046__u2444_((com.spire.presentation.packages.spritj)(arg0));
      java.util.Set recoveredValue2 = java.util.Collections.unmodifiableSet((java.util.Set)(recoveredValue1));
      this.spr_u201D_ = recoveredValue2;
      int recoveredValue3 = com.spire.presentation.packages.spritj.spr_u2154__u2440_((com.spire.presentation.packages.spritj)(arg0));
      this.spr_u2031_ = recoveredValue3;
   }

   public sprivj(com.spire.presentation.packages.spritj arg0, com.spire.presentation.packages.sprbbk arg1) {
      this((com.spire.presentation.packages.spritj)(arg0));
   }
}
