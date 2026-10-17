package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprksc implements DHPublicKey {
   private transient DHParameterSpec spr_u2026_;
   private BigInteger spr_u203C_;
   private transient sprdce spr_u201D_;
   public static final long spr_u2031_ = -216691575254424324L;

   @Override
   public BigInteger getY() {
      return this.spr_u203C_;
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

   public sprksc(DHPublicKey dhpublickey) {
      this.spr_u203C_ = dhpublickey.getY();
      this.spr_u2026_ = dhpublickey.getParams();
   }

   public sprksc(DHPublicKeySpec dhpublickeyspec) {
      this.spr_u203C_ = dhpublickeyspec.getY();
      this.spr_u2026_ = new DHParameterSpec(dhpublickeyspec.getP(), dhpublickeyspec.getG());
   }

   public sprksc(BigInteger biginteger, DHParameterSpec dhparameterspec) {
      this.spr_u203C_ = biginteger;
      this.spr_u2026_ = dhparameterspec;
   }

   @Override
   public DHParameterSpec getParams() {
      return this.spr_u2026_;
   }

   @Override
   public String getAlgorithm() {
      return sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lc");
   }

   public sprksc(sprmgd sprmgd) {
      this.spr_u203C_ = sprmgd.spr_u3181_();
      this.spr_u2026_ = new DHParameterSpec(
         sprmgd.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprmgd.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprmgd.spr_u25D1_/* $VF was: spr◑ */().spr_u2535__uFE3C_/* $VF was: spr┵︼ */()
      );
   }

   public sprksc(sprdce sprdce) {
      this.spr_u201D_ = sprdce;

      sprooe sprooe;
      try {
         sprooe = (sprooe)sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(".x1w+\u007f#6.x!yge3d2u3c5sg\u007f)6\u0003^gf2t+\u007f$6,s>"));
      }

      this.spr_u203C_ = sprooe.spr_u2540_/* $VF was: spr╀ */();
      sprbne sprbne = com.spire.presentation.packages.sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
      sprtzd sprtzd;
      if ((sprtzd = sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).equals(sprm.spr_u2504_) || this.spr_u222D__u2031_/* $VF was: spr∭‱ */(sprbne)) {
         sprmbe sprmbe;
         if ((sprmbe = com.spire.presentation.packages.sprmbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne)).spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
            this.spr_u2026_ = new DHParameterSpec(
               sprmbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmbe.spr_u2584__u2020_/* $VF was: spr▄† */(), sprmbe.spr_u2535__uFE3C_/* $VF was: spr┵︼ */().intValue()
            );
         } else {
            this.spr_u2026_ = new DHParameterSpec(sprmbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmbe.spr_u2584__u2020_/* $VF was: spr▄† */());
         }
      } else if (sprtzd.equals(sprtk.spr_uFE3C_)) {
         sprwbe sprwbe = com.spire.presentation.packages.sprwbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne);
         this.spr_u2026_ = new DHParameterSpec(
            sprwbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */().spr_u2540_/* $VF was: spr╀ */(), sprwbe.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u2540_/* $VF was: spr╀ */()
         );
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("}EcEg\\f\u000biGoDzB|Ce\u000b|RxN2\u000b")).append(sprtzd).toString()
         );
      }
   }

   @Override
   public int hashCode() {
      return this.getY().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getL();
   }

   @Override
   public byte[] getEncoded() {
      return this.spr_u201D_ != null
         ? sprdqc.spr_u2243__u2046_/* $VF was: spr≃⁆ */(this.spr_u201D_)
         : sprdqc.spr_u252B__u2046_/* $VF was: spr┫⁆ */(
            new sprije(sprm.spr_u2504_, new sprmbe(this.spr_u2026_.getP(), this.spr_u2026_.getG(), this.spr_u2026_.getL()).spr_u201C_/* $VF was: spr“ */()), new sprooe(this.spr_u203C_)
         );
   }

   @Override
   public String getFormat() {
      return sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f8r&~");
   }

   private boolean spr_u222D__u2031_(com.spire.presentation.packages.sprbne arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 != 2) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue1 <= 3) {
            com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
            com.spire.presentation.packages.sprooe recoveredValue3 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
            com.spire.presentation.packages.sprooe recoveredValue4 = recoveredValue3;
            com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprooe recoveredValue6 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
            com.spire.presentation.packages.sprooe recoveredValue7 = recoveredValue6;
            java.math.BigInteger recoveredValue8 = ((com.spire.presentation.packages.sprooe)(recoveredValue4)).spr_u2540_();
            java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprooe)(recoveredValue7)).spr_u2540_();
            int recoveredValue10 = ((java.math.BigInteger)(recoveredValue9)).bitLength();
            long recoveredValue11 = (long)(recoveredValue10);
            java.math.BigInteger recoveredValue12 = java.math.BigInteger.valueOf((long)(recoveredValue11));
            int recoveredValue13 = ((java.math.BigInteger)(recoveredValue8)).compareTo((java.math.BigInteger)(recoveredValue12));
            if (recoveredValue13 <= 0) {
               return ((1 & 1) != 0);
            } else {
               return ((0 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((1 & 1) != 0);
      }
   }
}
