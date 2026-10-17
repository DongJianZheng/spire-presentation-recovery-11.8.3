package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprnhc implements sprsb, DHPublicKey {
   private BigInteger spr_u203C_;
   public static final long spr_u201D_ = 8712728417091216948L;
   private transient spraob spr_u2031_;

   public sprnhc(sprxtb sprxtb) {
      this.spr_u203C_ = sprxtb.spr_u3181_();
      this.spr_u2031_ = new spraob(sprxtb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprxtb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public BigInteger getY() {
      return this.spr_u203C_;
   }

   @Override
   public int hashCode() {
      return this.getY().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getL();
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof DHPublicKey)) {
         return false;
      }

      DHPublicKey dhpublickey = (DHPublicKey)object;
      return this.getY().equals(dhpublickey.getY())
         && this.getParams().getG().equals(dhpublickey.getParams().getG())
         && this.getParams().getP().equals(dhpublickey.getParams().getP())
         && this.getParams().getL() == dhpublickey.getParams().getL();
   }

   @Override
   public DHParameterSpec getParams() {
      return new DHParameterSpec(this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprnhc(sprdce sprdce) {
      sprmfe sprmfe = com.spire.presentation.packages.sprmfe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
      sprooe sprooe = null;

      try {
         sprooe = (sprooe)sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprdaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("_p@\u007fZwR>_pPq\u0016mBlC}BkD{\u0016wX>rMw>FkTr_}\u0016uSg"));
      }

      this.spr_u203C_ = sprooe.spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2031_ = new spraob(sprmfe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmfe.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprnhc(DHPublicKeySpec dhpublickeyspec) {
      this.spr_u203C_ = dhpublickeyspec.getY();
      this.spr_u2031_ = new spraob(dhpublickeyspec.getP(), dhpublickeyspec.getG());
   }

   public sprnhc(sprsb sprsb) {
      this.spr_u203C_ = sprsb.getY();
      this.spr_u2031_ = sprsb.spr_u25D1_/* $VF was: spr◑ */();
   }

   public sprnhc(BigInteger biginteger, spraob spraob) {
      this.spr_u203C_ = biginteger;
      this.spr_u2031_ = spraob;
   }

   @Override
   public spraob spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   @Override
   public String getAlgorithm() {
      return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\b'\u0005\r\u0005\f");
   }

   @Override
   public String getFormat() {
      return sprdaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0018+\u0006'");
   }

   @Override
   public byte[] getEncoded() {
      try {
         return new sprdce(
               new sprije(sprdh.spr_u2018_, new sprmfe(this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */())), new sprooe(this.spr_u203C_)
            )
            .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprnhc(DHPublicKey dhpublickey) {
      this.spr_u203C_ = dhpublickey.getY();
      this.spr_u2031_ = new spraob(dhpublickey.getParams().getP(), dhpublickey.getParams().getG());
   }

   public sprnhc(sprzkd sprzkd) {
      this.spr_u203C_ = sprzkd.spr_u3181_();
      this.spr_u2031_ = new spraob(sprzkd.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprzkd.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }
}
