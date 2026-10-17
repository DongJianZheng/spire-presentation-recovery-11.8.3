package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPrivateKeySpec;
import java.util.Enumeration;

public class sprsbk implements DSAPrivateKey, sprof {
   private static final long spr_u2026_ = -4677259546958385734L;
   private transient sprtlj spr_u203C_ = new sprtlj();
   private BigInteger spr_u201D_;
   private transient DSAParams spr_u2031_;

   @Override
   public DSAParams getParams() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      BigInteger biginteger = this.getParams().getG().modPow(this.spr_u201D_, this.getParams().getP());
      stringbuffer.append(sprldha.spr_u2156__u201C_/* $VF was: spr⅖“ */("A0DCU\u0011l\u0015d\u0017`CN\u0006|C^"))
         .append(sprkck.spr_u2326__u2444_/* $VF was: spr⌦⑄ */(biginteger, this.getParams()))
         .append("]")
         .append(s);
      stringbuffer.append(sprboy.spr_u2156__u201C_/* $VF was: spr⅖“ */("nqnqnqnqnqnq\u0017kn")).append(biginteger.toString(16)).append(s);
      return stringbuffer.toString();
   }

   public sprsbk(sprcom sprcom) throws IOException {
      sprxem sprxem = com.spire.presentation.packages.sprxem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */());
      sprktm sprktm = (sprktm)sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */();
      this.spr_u201D_ = sprktm.spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2031_ = new DSAParameterSpec(sprxem.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprxem.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprxem.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public byte[] getEncoded() {
      return sprjij.spr_u322E__u20DE__u222E_/* $VF was: spr㈮⃞∮ */(
         new sprddm(sprbr.spr_u2339_, new sprxem(this.spr_u2031_.getP(), this.spr_u2031_.getQ(), this.spr_u2031_.getG()).spr_u201C_/* $VF was: spr“ */()), new sprktm(this.getX())
      );
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u203C_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   public sprsbk(DSAPrivateKey dsaprivatekey) {
      this.spr_u201D_ = dsaprivatekey.getX();
      this.spr_u2031_ = dsaprivatekey.getParams();
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof DSAPrivateKey)) {
         return false;
      }

      DSAPrivateKey dsaprivatekey = (DSAPrivateKey)object;
      return this.getX().equals(dsaprivatekey.getX())
         && this.getParams().getG().equals(dsaprivatekey.getParams().getG())
         && this.getParams().getP().equals(dsaprivatekey.getParams().getP())
         && this.getParams().getQ().equals(dsaprivatekey.getParams().getQ());
   }

   @Override
   public String getAlgorithm() {
      return "DSA";
   }

   @Override
   public BigInteger getX() {
      return this.spr_u201D_;
   }

   public sprsbk(sprusk sprusk) {
      this.spr_u201D_ = sprusk.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2031_ = new DSAParameterSpec(
         sprusk.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprusk.spr_u25D1_/* $VF was: spr◑ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
         sprusk.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */()
      );
   }

   @Override
   public String getFormat() {
      return sprldha.spr_u2156__u201C_/* $VF was: spr⅖“ */("3N V@=");
   }

   public sprsbk() {
   }

   @Override
   public int hashCode() {
      return this.getX().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getQ().hashCode();
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u203C_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u203C_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprsbk(DSAPrivateKeySpec dsaprivatekeyspec) {
      this.spr_u201D_ = dsaprivatekeyspec.getX();
      this.spr_u2031_ = new DSAParameterSpec(dsaprivatekeyspec.getP(), dsaprivatekeyspec.getQ(), dsaprivatekeyspec.getG());
   }
}
