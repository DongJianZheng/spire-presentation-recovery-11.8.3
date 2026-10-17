package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class sprlwh implements DHPrivateKey, sprof {
   private DHParameterSpec spr_u2020_;
   public BigInteger spr_u2026_;
   private sprof spr_u203C_ = new sprtlj();
   private sprcom spr_u201D_;
   public static final long spr_u2031_ = 311058815616901812L;

   @Override
   public String getFormat() {
      return sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("7!$9DR");
   }

   public sprlwh(sprquk sprquk) {
      this.spr_u2026_ = sprquk.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2020_ = new DHParameterSpec(
         sprquk.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprquk.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprquk.spr_u25D1_/* $VF was: spr◑ */().spr_u2535__uFE3C_/* $VF was: spr┵︼ */()
      );
   }

   public sprlwh() {
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u203C_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   public sprlwh(sprcom sprcom) throws IOException {
      sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */());
      sprktm sprktm = com.spire.presentation.packages.sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */());
      sprlem sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */();
      this.spr_u201D_ = sprcom;
      this.spr_u2026_ = sprktm.spr_u2540_/* $VF was: spr╀ */();
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2509_)) {
         sproom sproom;
         if ((sproom = com.spire.presentation.packages.sproom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm)).spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
            this.spr_u2020_ = new DHParameterSpec(
               sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */(), sproom.spr_u2535__uFE3C_/* $VF was: spr┵︼ */().intValue()
            );
         } else {
            this.spr_u2020_ = new DHParameterSpec(sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */());
         }
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u2023_)) {
         sprdgm sprdgm = com.spire.presentation.packages.sprdgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm);
         this.spr_u2020_ = new DHParameterSpec(sprdgm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprdgm.spr_u2584__u2020_/* $VF was: spr▄† */());
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fF\u0011F\u0015_\u0014\b\u001bD\u001dG\bA\u000e@\u0017\b\u000eQ\nM@\b"))
               .append(sprlem)
               .toString()
         );
      }
   }

   public sprlwh(DHPrivateKey dhprivatekey) {
      this.spr_u2026_ = dhprivatekey.getX();
      this.spr_u2020_ = dhprivatekey.getParams();
   }

   @Override
   public String getAlgorithm() {
      return sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\"");
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u203C_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   @Override
   public BigInteger getX() {
      return this.spr_u2026_;
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u203C_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprlwh(DHPrivateKeySpec dhprivatekeyspec) {
      this.spr_u2026_ = dhprivatekeyspec.getX();
      this.spr_u2020_ = new DHParameterSpec(dhprivatekeyspec.getP(), dhprivatekeyspec.getG());
   }

   @Override
   public DHParameterSpec getParams() {
      return this.spr_u2020_;
   }

   @Override
   public byte[] getEncoded() {
      try {
         return this.spr_u201D_ != null
            ? this.spr_u201D_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")
            : new sprcom(new sprddm(sprdl.spr_u2509_, new sproom(this.spr_u2020_.getP(), this.spr_u2020_.getG(), this.spr_u2020_.getL())), new sprktm(this.getX()))
               .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
   }
}
