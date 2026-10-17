package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class sprjkb implements DHPrivateKey, sprwb {
   public BigInteger spr_u2020_;
   private sprwb spr_u2026_ = new sprooc();
   public static final long spr_u203C_ = 311058815616901812L;
   private sprmke spr_u201D_;
   private DHParameterSpec spr_u2031_;

   @Override
   public DHParameterSpec getParams() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] getEncoded() {
      try {
         return this.spr_u201D_ != null
            ? this.spr_u201D_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")
            : new sprmke(new sprije(sprm.spr_u2504_, new sprmbe(this.spr_u2031_.getP(), this.spr_u2031_.getG(), this.spr_u2031_.getL())), new sprooe(this.getX()))
               .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprjkb(DHPrivateKeySpec dhprivatekeyspec) {
      this.spr_u2020_ = dhprivatekeyspec.getX();
      this.spr_u2031_ = new DHParameterSpec(dhprivatekeyspec.getP(), dhprivatekeyspec.getG());
   }

   public sprjkb() {
   }

   @Override
   public BigInteger getX() {
      return this.spr_u2020_;
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2026_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public String getAlgorithm() {
      return sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003R");
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u2026_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   @Override
   public String getFormat() {
      return sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u001b$\u0003Dh");
   }

   public sprjkb(DHPrivateKey dhprivatekey) {
      this.spr_u2020_ = dhprivatekey.getX();
      this.spr_u2031_ = dhprivatekey.getParams();
   }

   public sprjkb(sprrkd sprrkd) {
      this.spr_u2020_ = sprrkd.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2031_ = new DHParameterSpec(
         sprrkd.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprrkd.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprrkd.spr_u25D1_/* $VF was: spr◑ */().spr_u2535__uFE3C_/* $VF was: spr┵︼ */()
      );
   }

   public sprjkb(sprmke sprmke) throws IOException {
      sprbne sprbne = com.spire.presentation.packages.sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u25D1_/* $VF was: spr◑ */());
      sprooe sprooe = com.spire.presentation.packages.sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */());
      sprtzd sprtzd = sprmke.spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u250F_/* $VF was: spr┏ */();
      this.spr_u201D_ = sprmke;
      this.spr_u2020_ = sprooe.spr_u2540_/* $VF was: spr╀ */();
      if (sprtzd.equals(sprm.spr_u2504_)) {
         sprmbe sprmbe;
         if ((sprmbe = com.spire.presentation.packages.sprmbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne)).spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
            this.spr_u2031_ = new DHParameterSpec(
               sprmbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmbe.spr_u2584__u2020_/* $VF was: spr▄† */(), sprmbe.spr_u2535__uFE3C_/* $VF was: spr┵︼ */().intValue()
            );
         } else {
            this.spr_u2031_ = new DHParameterSpec(sprmbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmbe.spr_u2584__u2020_/* $VF was: spr▄† */());
         }
      } else if (sprtzd.equals(sprtk.spr_uFE3C_)) {
         sprwbe sprwbe = com.spire.presentation.packages.sprwbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne);
         this.spr_u2031_ = new DHParameterSpec(
            sprwbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */().spr_u2540_/* $VF was: spr╀ */(), sprwbe.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u2540_/* $VF was: spr╀ */()
         );
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("2t,t(m):&v u5s3r*:3c7\u007f}:")).append(sprtzd).toString()
         );
      }
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u2026_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }
}
