package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class sprlyc implements DHPrivateKey, sprwb {
   private transient DHParameterSpec spr_u2020_;
   public static final long spr_u2026_ = 311058815616901812L;
   private transient sprooc spr_u203C_ = new sprooc();
   private transient sprmke spr_u201D_;
   private BigInteger spr_u2031_;

   public sprlyc(sprmke sprmke) throws IOException {
      sprbne sprbne = com.spire.presentation.packages.sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */());
      sprooe sprooe = (sprooe)sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */();
      sprtzd sprtzdx;
      sprtzd sprtzdx__local21_14 = sprtzdx = sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */();
      this.spr_u201D_ = sprmke;
      this.spr_u2031_ = sprooe.spr_u2540_/* $VF was: spr╀ */();
      if (sprtzdx__local21_14.equals(sprm.spr_u2504_)) {
         sprmbe sprmbe;
         if ((sprmbe = com.spire.presentation.packages.sprmbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne)).spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
            this.spr_u2020_ = new DHParameterSpec(
               sprmbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmbe.spr_u2584__u2020_/* $VF was: spr▄† */(), sprmbe.spr_u2535__uFE3C_/* $VF was: spr┵︼ */().intValue()
            );
         } else {
            this.spr_u2020_ = new DHParameterSpec(sprmbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmbe.spr_u2584__u2020_/* $VF was: spr▄† */());
         }
      } else if (sprtzdx__local21_14.equals(sprtk.spr_uFE3C_)) {
         sprwbe sprwbe = com.spire.presentation.packages.sprwbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne);
         this.spr_u2020_ = new DHParameterSpec(
            sprwbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */().spr_u2540_/* $VF was: spr╀ */(), sprwbe.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u2540_/* $VF was: spr╀ */()
         );
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("4|*|.e/2 ~&}3{5z,25k1w{2")).append(sprtzdx__local21_14).toString()
         );
      }
   }

   @Override
   public DHParameterSpec getParams() {
      return this.spr_u2020_;
   }

   @Override
   public int hashCode() {
      return this.getX().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getL();
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u203C_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   public sprlyc(DHPrivateKey dhprivatekey) {
      this.spr_u2031_ = dhprivatekey.getX();
      this.spr_u2020_ = dhprivatekey.getParams();
   }

   @Override
   public String getAlgorithm() {
      return sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("MB");
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u203C_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprlyc(DHPrivateKeySpec dhprivatekeyspec) {
      this.spr_u2031_ = dhprivatekeyspec.getX();
      this.spr_u2020_ = new DHParameterSpec(dhprivatekeyspec.getP(), dhprivatekeyspec.getG());
   }

   @Override
   public byte[] getEncoded() {
      try {
         return this.spr_u201D_ != null
            ? this.spr_u201D_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")
            : new sprmke(
                  new sprije(sprm.spr_u2504_, new sprmbe(this.spr_u2020_.getP(), this.spr_u2020_.getG(), this.spr_u2020_.getL()).spr_u201C_/* $VF was: spr“ */()), new sprooe(this.getX())
               )
               .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (Exception exception) {
         return null;
      }
   }

   public sprlyc() {
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof DHPrivateKey)) {
         return false;
      }

      DHPrivateKey dhprivatekey = (DHPrivateKey)object;
      return this.getX().equals(dhprivatekey.getX())
         && this.getParams().getG().equals(dhprivatekey.getParams().getG())
         && this.getParams().getP().equals(dhprivatekey.getParams().getP())
         && this.getParams().getL() == dhprivatekey.getParams().getL();
   }

   public sprlyc(sprrkd sprrkd) {
      this.spr_u2031_ = sprrkd.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2020_ = new DHParameterSpec(
         sprrkd.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprrkd.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprrkd.spr_u25D1_/* $VF was: spr◑ */().spr_u2535__uFE3C_/* $VF was: spr┵︼ */()
      );
   }

   @Override
   public BigInteger getX() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u203C_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   @Override
   public String getFormat() {
      return sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u0002Ab*");
   }
}
