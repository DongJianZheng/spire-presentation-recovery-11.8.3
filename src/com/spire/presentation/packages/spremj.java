package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class spremj implements sprbo, DHPrivateKey, sprof {
   private BigInteger spr_u2026_;
   private transient sprtlj spr_u203C_ = new sprtlj();
   private transient sprlvh spr_u201D_;
   public static final long spr_u2031_ = 4819350091141529678L;

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u203C_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   @Override
   public int hashCode() {
      return this.getX().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getL();
   }

   @Override
   public String getFormat() {
      return sprcmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("V>E&%M");
   }

   @Override
   public DHParameterSpec getParams() {
      return new DHParameterSpec(this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u201D_.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public spremj(sprwrk sprwrk) {
      this.spr_u2026_ = sprwrk.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u201D_ = new sprlvh(sprwrk.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprwrk.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u203C_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   public spremj(DHPrivateKey dhprivatekey) {
      this.spr_u2026_ = dhprivatekey.getX();
      this.spr_u201D_ = new sprlvh(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG());
   }

   public spremj() {
   }

   @Override
   public String getAlgorithm() {
      return sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("/k-f\u0007f\u0006");
   }

   @Override
   public sprlvh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_;
   }

   @Override
   public BigInteger getX() {
      return this.spr_u2026_;
   }

   @Override
   public byte[] getEncoded() {
      try {
         return new sprcom(
               new sprddm(sprgt.spr_u2019_, new sprppm(this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u201D_.spr_u2584__u2020_/* $VF was: spr▄† */())), new sprktm(this.getX())
            )
            .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
   }

   public spremj(sprsxh sprsxh) {
      this.spr_u2026_ = sprsxh.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u201D_ = new sprlvh(sprsxh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprsxh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public spremj(sprcom sprcom) throws IOException {
      sprppm sprppm = com.spire.presentation.packages.sprppm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */());
      this.spr_u2026_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u201D_ = new sprlvh(sprppm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprppm.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u203C_.spr_u2109_/* $VF was: spr℉ */();
   }

   public spremj(DHPrivateKeySpec dhprivatekeyspec) {
      this.spr_u2026_ = dhprivatekeyspec.getX();
      this.spr_u201D_ = new sprlvh(dhprivatekeyspec.getP(), dhprivatekeyspec.getG());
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

   public spremj(sprbo sprbo) {
      this.spr_u2026_ = sprbo.getX();
      this.spr_u201D_ = sprbo.spr_u25D1_/* $VF was: spr◑ */();
   }
}
