package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;

public class sprnic implements RSAPrivateKey, sprwb {
   private transient sprooc spr_u2020_ = new sprooc();
   private static BigInteger spr_u2026_ = BigInteger.valueOf(0L);
   public BigInteger spr_u203C_;
   public BigInteger spr_u201D_;
   public static final long spr_u2031_ = 5110188922551353628L;

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u2020_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   @Override
   public byte[] getEncoded() {
      return sprdqc.spr_u3027__u2046_/* $VF was: spr〧⁆ */(
         new sprije(sprm.spr_u2523_, sprume.spr_u201D_), new sprlbe(this.getModulus(), spr_u2026_, this.getPrivateExponent(), spr_u2026_, spr_u2026_, spr_u2026_, spr_u2026_, spr_u2026_)
      );
   }

   public sprnic() {
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2020_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u2020_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   @Override
   public String getAlgorithm() {
      return "RSA";
   }

   public sprnic(sprlbe sprlbe) {
      this.spr_u203C_ = sprlbe.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u201D_ = sprlbe.spr_u257C__u21C7_/* $VF was: spr╼⇇ */();
   }

   public sprnic(RSAPrivateKey rsaprivatekey) {
      this.spr_u203C_ = rsaprivatekey.getModulus();
      this.spr_u201D_ = rsaprivatekey.getPrivateExponent();
   }

   public sprnic(RSAPrivateKeySpec rsaprivatekeyspec) {
      this.spr_u203C_ = rsaprivatekeyspec.getModulus();
      this.spr_u201D_ = rsaprivatekeyspec.getPrivateExponent();
   }

   @Override
   public String getFormat() {
      return sprawba.spr_u2156__u201C_/* $VF was: spr⅖“ */("!*22RY");
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPrivateExponent().hashCode();
   }

   public sprnic(sprmtc sprmtc) {
      this.spr_u203C_ = sprmtc.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u201D_ = sprmtc.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
   }

   @Override
   public BigInteger getModulus() {
      return this.spr_u203C_;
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

   @Override
   public BigInteger getPrivateExponent() {
      return this.spr_u201D_;
   }
}
