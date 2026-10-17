package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprxoj implements sprdj, DHPublicKey {
   public static final long spr_u203C_ = 8712728417091216948L;
   private transient sprlvh spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public sprlvh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_;
   }

   public sprxoj(sprssk sprssk) {
      this.spr_u2031_ = sprssk.spr_u3181_();
      this.spr_u201D_ = new sprlvh(sprssk.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprssk.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public byte[] getEncoded() {
      try {
         return new sprvhm(
               new sprddm(sprgt.spr_u2019_, new sprppm(this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u201D_.spr_u2584__u2020_/* $VF was: spr▄† */())), new sprktm(this.spr_u2031_)
            )
            .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprxoj(DHPublicKeySpec dhpublickeyspec) {
      this.spr_u2031_ = dhpublickeyspec.getY();
      this.spr_u201D_ = new sprlvh(dhpublickeyspec.getP(), dhpublickeyspec.getG());
   }

   public sprxoj(DHPublicKey dhpublickey) {
      this.spr_u2031_ = dhpublickey.getY();
      this.spr_u201D_ = new sprlvh(dhpublickey.getParams().getP(), dhpublickey.getParams().getG());
   }

   public sprxoj(sprdj sprdj) {
      this.spr_u2031_ = sprdj.getY();
      this.spr_u201D_ = sprdj.spr_u25D1_/* $VF was: spr◑ */();
   }

   @Override
   public String getAlgorithm() {
      return sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("|0~=T=U");
   }

   @Override
   public String getFormat() {
      return sprvzb.spr_u2156__u201C_/* $VF was: spr⅖“ */("UV8H4");
   }

   @Override
   public DHParameterSpec getParams() {
      return new DHParameterSpec(this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u201D_.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprxoj(sprvhm sprvhm) {
      sprppm sprppm = com.spire.presentation.packages.sprppm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
      sprktm sprktm = null;

      try {
         sprktm = (sprktm)sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("5W*X0P8\u00195W:V|J(K)Z(L.\\|P2\u0019\u0018j\u001d\u0019,L>U5Z|R9@"));
      }

      this.spr_u2031_ = sprktm.spr_u2540_/* $VF was: spr╀ */();
      this.spr_u201D_ = new sprlvh(sprppm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprppm.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public sprxoj(BigInteger biginteger, sprlvh sprlvh) {
      this.spr_u2031_ = biginteger;
      this.spr_u201D_ = sprlvh;
   }

   public sprxoj(sprovh sprovh) {
      this.spr_u2031_ = sprovh.spr_u3181_();
      this.spr_u201D_ = new sprlvh(sprovh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprovh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   @Override
   public BigInteger getY() {
      return this.spr_u2031_;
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
   public int hashCode() {
      return this.getY().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getL();
   }
}
