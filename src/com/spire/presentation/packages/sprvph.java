package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;

public class sprvph implements RSAPrivateKey, sprof {
   public static final long spr_u2020_ = 5110188922551353628L;
   public BigInteger spr_u2026_;
   private transient sprtlj spr_u203C_ = new sprtlj();
   private static BigInteger spr_u201D_ = BigInteger.valueOf(0L);
   public BigInteger spr_u2031_;

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u203C_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   public sprvph(RSAPrivateKey rsaprivatekey) {
      this.spr_u2026_ = rsaprivatekey.getModulus();
      this.spr_u2031_ = rsaprivatekey.getPrivateExponent();
   }

   @Override
   public String getAlgorithm() {
      return "RSA";
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof RSAPrivateKey)) {
         return false;
      }

      if (object == this) {
         return true;
      }

      RSAPrivateKey rsaprivatekey = (RSAPrivateKey)object;
      return this.getModulus().equals(rsaprivatekey.getModulus()) && this.getPrivateExponent().equals(rsaprivatekey.getPrivateExponent());
   }

   public sprvph(RSAPrivateKeySpec rsaprivatekeyspec) {
      this.spr_u2026_ = rsaprivatekeyspec.getModulus();
      this.spr_u2031_ = rsaprivatekeyspec.getPrivateExponent();
   }

   public sprvph() {
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPrivateExponent().hashCode();
   }

   @Override
   public byte[] getEncoded() {
      return sprjij.spr_u322E__u20DE__u222E_/* $VF was: spr㈮⃞∮ */(
         new sprddm(sprdl.spr_u252A_, sprpen.spr_u2031_), new sprctm(this.getModulus(), spr_u201D_, this.getPrivateExponent(), spr_u201D_, spr_u201D_, spr_u201D_, spr_u201D_, spr_u201D_)
      );
   }

   @Override
   public BigInteger getPrivateExponent() {
      return this.spr_u2031_;
   }

   @Override
   public BigInteger getModulus() {
      return this.spr_u2026_;
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u203C_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u203C_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   public sprvph(sprkik sprkik) {
      this.spr_u2026_ = sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u2031_ = sprkik.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
   }

   @Override
   public String getFormat() {
      return spryvi.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0016g\u000e\u0007e");
   }
}
