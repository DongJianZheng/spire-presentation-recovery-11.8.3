package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprqrh implements sprdj, DHPublicKey {
   private BigInteger spr_u203C_;
   public static final long spr_u201D_ = 8712728417091216948L;
   private sprlvh spr_u2031_;

   @Override
   public String getFormat() {
      return sprpeka.spr_u2156__u201C_/* $VF was: spr⅖“ */("u/\u00181\u0014");
   }

   public sprqrh(sprovh sprovh) {
      this.spr_u203C_ = sprovh.spr_u3181_();
      this.spr_u2031_ = new sprlvh(sprovh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprovh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public sprlvh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   @Override
   public BigInteger getY() {
      return this.spr_u203C_;
   }

   public sprqrh(sprdj sprdj) {
      this.spr_u203C_ = sprdj.getY();
      this.spr_u2031_ = sprdj.spr_u25D1_/* $VF was: spr◑ */();
   }

   public sprqrh(DHPublicKeySpec dhpublickeyspec) {
      this.spr_u203C_ = dhpublickeyspec.getY();
      this.spr_u2031_ = new sprlvh(dhpublickeyspec.getP(), dhpublickeyspec.getG());
   }

   @Override
   public DHParameterSpec getParams() {
      return new DHParameterSpec(this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public byte[] getEncoded() {
      return sprjij.spr_u2046__u2242_/* $VF was: spr⁆≂ */(
         new sprddm(sprgt.spr_u2019_, new sprppm(this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */())), new sprktm(this.spr_u203C_)
      );
   }

   public sprqrh(DHPublicKey dhpublickey) {
      this.spr_u203C_ = dhpublickey.getY();
      this.spr_u2031_ = new sprlvh(dhpublickey.getParams().getP(), dhpublickey.getParams().getG());
   }

   public sprqrh(sprvhm sprvhm) {
      sprppm sprppm = com.spire.presentation.packages.sprppm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
      sprktm sprktm = null;

      try {
         sprktm = (sprktm)sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */("d4{;a3izd4k5-)y(x9y/\u007f?-3czI\tLz}/o6d9-1h#"));
      }

      this.spr_u203C_ = sprktm.spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2031_ = new sprlvh(sprppm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprppm.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprqrh(sprssk sprssk) {
      this.spr_u203C_ = sprssk.spr_u3181_();
      this.spr_u2031_ = new sprlvh(sprssk.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprssk.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprqrh(BigInteger biginteger, sprlvh sprlvh) {
      this.spr_u203C_ = biginteger;
      this.spr_u2031_ = sprlvh;
   }

   @Override
   public String getAlgorithm() {
      return sprpeka.spr_u2156__u201C_/* $VF was: spr⅖“ */("hmj`@`A");
   }
}
