package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class sprqgc implements sprkb, DHPrivateKey, sprwb {
   private transient spraob spr_u2026_;
   private BigInteger spr_u203C_;
   public static final long spr_u201D_ = 4819350091141529678L;
   private transient sprooc spr_u2031_ = new sprooc();

   public sprqgc(sprkb sprkb) {
      this.spr_u203C_ = sprkb.getX();
      this.spr_u2026_ = sprkb.spr_u25D1_/* $VF was: spr◑ */();
   }

   @Override
   public String getFormat() {
      return sprukaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018X\u000b@k+");
   }

   public sprqgc(sprqsb sprqsb) {
      this.spr_u203C_ = sprqsb.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2026_ = new spraob(sprqsb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprqsb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprqgc(sprimd sprimd) {
      this.spr_u203C_ = sprimd.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2026_ = new spraob(sprimd.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprimd.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public int hashCode() {
      return this.getX().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getL();
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u2031_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   public sprqgc(DHPrivateKeySpec dhprivatekeyspec) {
      this.spr_u203C_ = dhprivatekeyspec.getX();
      this.spr_u2026_ = new spraob(dhprivatekeyspec.getP(), dhprivatekeyspec.getG());
   }

   public sprqgc() {
   }

   @Override
   public spraob spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2026_;
   }

   @Override
   public byte[] getEncoded() {
      try {
         return new sprmke(
               new sprije(sprdh.spr_u2018_, new sprmfe(this.spr_u2026_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2026_.spr_u2584__u2020_/* $VF was: spr▄† */())), new sprooe(this.getX())
            )
            .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprqgc(sprmke sprmke) throws IOException {
      sprmfe sprmfe = com.spire.presentation.packages.sprmfe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */());
      this.spr_u203C_ = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2026_ = new spraob(sprmfe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmfe.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprqgc(DHPrivateKey dhprivatekey) {
      this.spr_u203C_ = dhprivatekey.getX();
      this.spr_u2026_ = new spraob(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG());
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
   public BigInteger getX() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u2031_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2031_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public DHParameterSpec getParams() {
      return new DHParameterSpec(this.spr_u2026_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2026_.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public String getAlgorithm() {
      return spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("lVn[D[E");
   }
}
