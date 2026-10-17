package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;

public class sprynb implements RSAPrivateKey, sprwb {
   private static BigInteger spr_u2020_ = BigInteger.valueOf(0L);
   private sprooc spr_u2026_ = new sprooc();
   public BigInteger spr_u203C_;
   public static final long spr_u201D_ = 5110188922551353628L;
   public BigInteger spr_u2031_;

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u2026_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   public sprynb() {
   }

   @Override
   public byte[] getEncoded() {
      return sprdqc.spr_u3027__u2046_/* $VF was: spr〧⁆ */(
         new sprije(sprm.spr_u2523_, sprume.spr_u201D_), new sprlbe(this.getModulus(), spr_u2020_, this.getPrivateExponent(), spr_u2020_, spr_u2020_, spr_u2020_, spr_u2020_, spr_u2020_)
      );
   }

   public sprynb(sprmtc sprmtc) {
      this.spr_u2031_ = sprmtc.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u203C_ = sprmtc.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
   }

   @Override
   public String getFormat() {
      return spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("#B0ZP1");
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

   public sprynb(RSAPrivateKeySpec rsaprivatekeyspec) {
      this.spr_u2031_ = rsaprivatekeyspec.getModulus();
      this.spr_u203C_ = rsaprivatekeyspec.getPrivateExponent();
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2026_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPrivateExponent().hashCode();
   }

   @Override
   public String getAlgorithm() {
      return "RSA";
   }

   @Override
   public BigInteger getPrivateExponent() {
      return this.spr_u203C_;
   }

   public sprynb(RSAPrivateKey rsaprivatekey) {
      this.spr_u2031_ = rsaprivatekey.getModulus();
      this.spr_u203C_ = rsaprivatekey.getPrivateExponent();
   }

   @Override
   public BigInteger getModulus() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u2026_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }
}
