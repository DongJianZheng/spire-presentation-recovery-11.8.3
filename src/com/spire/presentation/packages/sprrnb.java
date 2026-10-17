package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPrivateKeySpec;
import java.util.Enumeration;

public class sprrnb implements DSAPrivateKey, sprwb {
   private static final long spr_u2026_ = -4677259546958385734L;
   private sprooc spr_u203C_ = new sprooc();
   public BigInteger spr_u201D_;
   public DSAParams spr_u2031_;

   @Override
   public DSAParams getParams() {
      return this.spr_u2031_;
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u203C_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public int hashCode() {
      return this.getX().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getQ().hashCode();
   }

   public sprrnb() {
   }

   @Override
   public byte[] getEncoded() {
      try {
         return new sprmke(new sprije(sprtk.spr_u2327_, new sprzde(this.spr_u2031_.getP(), this.spr_u2031_.getQ(), this.spr_u2031_.getG())), new sprooe(this.getX()))
            .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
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

   public sprrnb(DSAPrivateKeySpec dsaprivatekeyspec) {
      this.spr_u201D_ = dsaprivatekeyspec.getX();
      this.spr_u2031_ = new DSAParameterSpec(dsaprivatekeyspec.getP(), dsaprivatekeyspec.getQ(), dsaprivatekeyspec.getG());
   }

   @Override
   public BigInteger getX() {
      return this.spr_u201D_;
   }

   @Override
   public String getAlgorithm() {
      return "DSA";
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u203C_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u203C_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   @Override
   public String getFormat() {
      return sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("~*m2\rY");
   }

   public sprrnb(sprmke sprmke) throws IOException {
      sprzde sprzde = com.spire.presentation.packages.sprzde.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */());
      this.spr_u201D_ = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2031_ = new DSAParameterSpec(sprzde.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprzde.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprzde.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprrnb(sprlnd sprlnd) {
      this.spr_u201D_ = sprlnd.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2031_ = new DSAParameterSpec(
         sprlnd.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprlnd.spr_u25D1_/* $VF was: spr◑ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
         sprlnd.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */()
      );
   }

   public sprrnb(DSAPrivateKey dsaprivatekey) {
      this.spr_u201D_ = dsaprivatekey.getX();
      this.spr_u2031_ = dsaprivatekey.getParams();
   }
}
