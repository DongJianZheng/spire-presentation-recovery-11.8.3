package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class sprmth implements sprbo, DHPrivateKey, sprof {
   public sprlvh spr_u2026_;
   public static final long spr_u203C_ = 4819350091141529678L;
   private sprtlj spr_u201D_ = new sprtlj();
   public BigInteger spr_u2031_;

   public sprmth(DHPrivateKeySpec dhprivatekeyspec) {
      this.spr_u2031_ = dhprivatekeyspec.getX();
      this.spr_u2026_ = new sprlvh(dhprivatekeyspec.getP(), dhprivatekeyspec.getG());
   }

   public sprmth(sprbo sprbo) {
      this.spr_u2031_ = sprbo.getX();
      this.spr_u2026_ = sprbo.spr_u25D1_/* $VF was: spr◑ */();
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u201D_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   @Override
   public DHParameterSpec getParams() {
      return new DHParameterSpec(this.spr_u2026_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2026_.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprmth(sprwrk sprwrk) {
      this.spr_u2031_ = sprwrk.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2026_ = new sprlvh(sprwrk.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprwrk.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public BigInteger getX() {
      return this.spr_u2031_;
   }

   @Override
   public sprlvh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2026_;
   }

   public sprmth(sprsxh sprsxh) {
      this.spr_u2031_ = sprsxh.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2026_ = new sprlvh(sprsxh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprsxh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public String getAlgorithm() {
      return sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005n\u0007c-c,");
   }

   public sprmth(DHPrivateKey dhprivatekey) {
      this.spr_u2031_ = dhprivatekey.getX();
      this.spr_u2026_ = new sprlvh(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG());
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u201D_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   public sprmth(sprcom sprcom) throws IOException {
      sprppm sprppm = com.spire.presentation.packages.sprppm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */());
      this.spr_u2031_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2026_ = new sprlvh(sprppm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprppm.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprmth() {
   }

   @Override
   public byte[] getEncoded() {
      return sprjij.spr_u322E__u20DE__u222E_/* $VF was: spr㈮⃞∮ */(
         new sprddm(sprgt.spr_u2019_, new sprppm(this.spr_u2026_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2026_.spr_u2584__u2020_/* $VF was: spr▄† */())), new sprktm(this.getX())
      );
   }

   @Override
   public String getFormat() {
      return spreny.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u000f)\u0017I|");
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u201D_.spr_u2109_/* $VF was: spr℉ */();
   }
}
