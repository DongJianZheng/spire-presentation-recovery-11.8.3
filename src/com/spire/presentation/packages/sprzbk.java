package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class sprzbk implements DHPrivateKey, sprof {
   private transient DHParameterSpec spr_u2018_;
   private transient sprtlj spr_u2020_ = new sprtlj();
   private transient sprquk spr_u2026_;
   public static final long spr_u203C_ = 311058815616901812L;
   private transient sprcom spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public BigInteger getX() {
      return this.spr_u2031_;
   }

   public sprzbk(DHPrivateKeySpec dhprivatekeyspec) {
      this.spr_u2031_ = dhprivatekeyspec.getX();
      if (dhprivatekeyspec instanceof sprvci) {
         this.spr_u2018_ = ((sprvci)dhprivatekeyspec).spr_u253E__u2013_/* $VF was: spr┾– */();
      } else {
         this.spr_u2018_ = new DHParameterSpec(dhprivatekeyspec.getP(), dhprivatekeyspec.getG());
      }
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2020_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public DHParameterSpec getParams() {
      return this.spr_u2018_;
   }

   @Override
   public String toString() {
      return sprdwj.spr_u2531__u2440_/* $VF was: spr┱⑀ */(sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eZ"), this.spr_u2031_, new sprwsk(this.spr_u2018_.getP(), this.spr_u2018_.getG()));
   }

   public sprzbk(sprcom sprcom) throws IOException {
      sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */());
      sprktm sprktm = (sprktm)sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */();
      sprlem sprlemx;
      sprlem sprlemx__local51_14 = sprlemx = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */();
      this.spr_u201D_ = sprcom;
      this.spr_u2031_ = sprktm.spr_u2540_/* $VF was: spr╀ */();
      if (sprlemx__local51_14.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2509_)) {
         sproom sproom;
         if ((sproom = com.spire.presentation.packages.sproom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm)).spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
            this.spr_u2018_ = new DHParameterSpec(
               sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */(), sproom.spr_u2535__uFE3C_/* $VF was: spr┵︼ */().intValue()
            );
            this.spr_u2026_ = new sprquk(
               this.spr_u2031_,
               new sprwsk(sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */(), null, sproom.spr_u2535__uFE3C_/* $VF was: spr┵︼ */().intValue())
            );
         } else {
            this.spr_u2018_ = new DHParameterSpec(sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */());
            this.spr_u2026_ = new sprquk(this.spr_u2031_, new sprwsk(sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */()));
         }
      } else if (sprlemx__local51_14.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u2023_)) {
         sprdgm sprdgm = com.spire.presentation.packages.sprdgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm);
         this.spr_u2018_ = new sprrhi(
            sprdgm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprdgm.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprdgm.spr_u2584__u2020_/* $VF was: spr▄† */(), sprdgm.spr_u215B__uFE3B_/* $VF was: spr⅛︻ */(), 0
         );
         this.spr_u2026_ = new sprquk(
            this.spr_u2031_,
            new sprwsk(
               sprdgm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
               sprdgm.spr_u2584__u2020_/* $VF was: spr▄† */(),
               sprdgm.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
               sprdgm.spr_u215B__uFE3B_/* $VF was: spr⅛︻ */(),
               null
            )
         );
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("8<&<\"%#r,>*=?;9: r9+=7wr")).append(sprlemx__local51_14).toString()
         );
      }
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u2020_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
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

   @Override
   public int hashCode() {
      return this.getX().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getL();
   }

   @Override
   public String getAlgorithm() {
      return sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eZ");
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u2020_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   @Override
   public byte[] getEncoded() {
      try {
         if (this.spr_u201D_ != null) {
            return this.spr_u201D_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         }

         sprcom sprcom;
         if (this.spr_u2018_ instanceof sprrhi && ((sprrhi)this.spr_u2018_).spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() != null) {
            sprwsk sprwsk;
            sprsuk sprsuk = (sprwsk = ((sprrhi)this.spr_u2018_).spr_u2121__uFE3B_/* $VF was: spr℡︻ */()).spr_u232D__uFE3C_/* $VF was: spr⌭︼ */();
            sprhdm sprhdm = null;
            if (sprsuk != null) {
               sprhdm = new sprhdm(sprsuk.spr_u222E__u2031_/* $VF was: spr∮‱ */(), sprsuk.spr_u322D__u20DF__uFE3B_/* $VF was: spr㈭⃟︻ */());
            }

            sprcom = new sprcom(
               new sprddm(
                  sprbr.spr_u2023_,
                  new sprdgm(
                        sprwsk.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
                        sprwsk.spr_u2584__u2020_/* $VF was: spr▄† */(),
                        sprwsk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
                        sprwsk.spr_u215B__uFE3B_/* $VF was: spr⅛︻ */(),
                        sprhdm
                     )
                     .spr_u201C_/* $VF was: spr“ */()
               ),
               new sprktm(this.getX())
            );
         } else {
            sprcom = new sprcom(
               new sprddm(sprdl.spr_u2509_, new sproom(this.spr_u2018_.getP(), this.spr_u2018_.getG(), this.spr_u2018_.getL()).spr_u201C_/* $VF was: spr“ */()), new sprktm(this.getX())
            );
         }

         return sprcom.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (Exception exception) {
         return null;
      }
   }

   @Override
   public String getFormat() {
      return sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0019\u000e\u0001nj");
   }

   public sprzbk(DHPrivateKey dhprivatekey) {
      this.spr_u2031_ = dhprivatekey.getX();
      this.spr_u2018_ = dhprivatekey.getParams();
   }

   public sprquk spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      if (this.spr_u2026_ != null) {
         return this.spr_u2026_;
      } else {
         return this.spr_u2018_ instanceof sprrhi
            ? new sprquk(this.spr_u2031_, ((sprrhi)this.spr_u2018_).spr_u2121__uFE3B_/* $VF was: spr℡︻ */())
            : new sprquk(this.spr_u2031_, new sprwsk(this.spr_u2018_.getP(), this.spr_u2018_.getG(), null, this.spr_u2018_.getL()));
      }
   }

   public sprzbk() {
   }

   public sprzbk(sprquk sprquk) {
      this.spr_u2031_ = sprquk.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2018_ = new sprrhi(sprquk.spr_u25D1_/* $VF was: spr◑ */());
   }
}
