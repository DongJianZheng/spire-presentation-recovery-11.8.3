package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class sprcnb implements sprkb, DHPrivateKey, sprwb {
   public BigInteger spr_u2026_;
   public static final long spr_u203C_ = 4819350091141529678L;
   public spraob spr_u201D_;
   private sprooc spr_u2031_ = new sprooc();

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2031_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprcnb(sprmke sprmke) throws IOException {
      sprmfe sprmfe = com.spire.presentation.packages.sprmfe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */());
      this.spr_u2026_ = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u201D_ = new spraob(sprmfe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmfe.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprcnb(sprkb sprkb) {
      this.spr_u2026_ = sprkb.getX();
      this.spr_u201D_ = sprkb.spr_u25D1_/* $VF was: spr◑ */();
   }

   @Override
   public String getFormat() {
      return sproyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0000X\u00188s");
   }

   @Override
   public spraob spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_;
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u2031_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   @Override
   public String getAlgorithm() {
      return sprzgia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nL\bA\"A#");
   }

   public sprcnb(DHPrivateKeySpec dhprivatekeyspec) {
      this.spr_u2026_ = dhprivatekeyspec.getX();
      this.spr_u201D_ = new spraob(dhprivatekeyspec.getP(), dhprivatekeyspec.getG());
   }

   @Override
   public BigInteger getX() {
      return this.spr_u2026_;
   }

   public sprcnb(sprimd sprimd) {
      this.spr_u2026_ = sprimd.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u201D_ = new spraob(sprimd.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprimd.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprcnb(DHPrivateKey dhprivatekey) {
      this.spr_u2026_ = dhprivatekey.getX();
      this.spr_u201D_ = new spraob(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG());
   }

   public sprcnb(sprqsb sprqsb) {
      this.spr_u2026_ = sprqsb.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u201D_ = new spraob(sprqsb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprqsb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public byte[] getEncoded() {
      return sprdqc.spr_u3027__u2046_/* $VF was: spr〧⁆ */(
         new sprije(sprdh.spr_u2018_, new sprmfe(this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u201D_.spr_u2584__u2020_/* $VF was: spr▄† */())), new sprooe(this.getX())
      );
   }

   @Override
   public DHParameterSpec getParams() {
      return new DHParameterSpec(this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u201D_.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u2031_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   public sprcnb() {
   }
}
