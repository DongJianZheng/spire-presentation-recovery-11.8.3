package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprymb implements sprsb, DHPublicKey {
   private BigInteger spr_u203C_;
   private spraob spr_u201D_;
   public static final long spr_u2031_ = 8712728417091216948L;

   public sprymb(sprxtb sprxtb) {
      this.spr_u203C_ = sprxtb.spr_u3181_();
      this.spr_u201D_ = new spraob(sprxtb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprxtb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public String getFormat() {
      return sprlyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("qF\u001cX\u0010");
   }

   public sprymb(sprzkd sprzkd) {
      this.spr_u203C_ = sprzkd.spr_u3181_();
      this.spr_u201D_ = new spraob(sprzkd.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprzkd.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprymb(sprsb sprsb) {
      this.spr_u203C_ = sprsb.getY();
      this.spr_u201D_ = sprsb.spr_u25D1_/* $VF was: spr◑ */();
   }

   public sprymb(DHPublicKey dhpublickey) {
      this.spr_u203C_ = dhpublickey.getY();
      this.spr_u201D_ = new spraob(dhpublickey.getParams().getP(), dhpublickey.getParams().getG());
   }

   @Override
   public String getAlgorithm() {
      return spryoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fe\u001dh7h6");
   }

   public sprymb(sprdce sprdce) {
      sprmfe sprmfe = com.spire.presentation.packages.sprmfe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
      sprooe sprooe = null;

      try {
         sprooe = (sprooe)sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            sprlyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001G\u001eH\u0004@\f\t\u0001G\u000eFHZ\u001c[\u001dJ\u001c\\\u001aLH@\u0006\t,z)\t\u0018\\\nE\u0001JHB\rP")
         );
      }

      this.spr_u203C_ = sprooe.spr_u2540_/* $VF was: spr╀ */();
      this.spr_u201D_ = new spraob(sprmfe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmfe.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprymb(DHPublicKeySpec dhpublickeyspec) {
      this.spr_u203C_ = dhpublickeyspec.getY();
      this.spr_u201D_ = new spraob(dhpublickeyspec.getP(), dhpublickeyspec.getG());
   }

   @Override
   public byte[] getEncoded() {
      return sprdqc.spr_u252B__u2046_/* $VF was: spr┫⁆ */(
         new sprije(sprdh.spr_u2018_, new sprmfe(this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u201D_.spr_u2584__u2020_/* $VF was: spr▄† */())), new sprooe(this.spr_u203C_)
      );
   }

   public sprymb(BigInteger biginteger, spraob spraob) {
      this.spr_u203C_ = biginteger;
      this.spr_u201D_ = spraob;
   }

   @Override
   public BigInteger getY() {
      return this.spr_u203C_;
   }

   @Override
   public spraob spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_;
   }

   @Override
   public DHParameterSpec getParams() {
      return new DHParameterSpec(this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u201D_.spr_u2584__u2020_/* $VF was: spr▄† */());
   }
}
