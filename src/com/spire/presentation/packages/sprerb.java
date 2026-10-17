package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprerb implements DHPublicKey {
   private DHParameterSpec spr_u2026_;
   private BigInteger spr_u203C_;
   public static final long spr_u201D_ = -216691575254424324L;
   private sprdce spr_u2031_;

   @Override
   public DHParameterSpec getParams() {
      return this.spr_u2026_;
   }

   public sprerb(sprmgd sprmgd) {
      this.spr_u203C_ = sprmgd.spr_u3181_();
      this.spr_u2026_ = new DHParameterSpec(
         sprmgd.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprmgd.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprmgd.spr_u25D1_/* $VF was: spr◑ */().spr_u2535__uFE3C_/* $VF was: spr┵︼ */()
      );
   }

   public sprerb(DHPublicKeySpec dhpublickeyspec) {
      this.spr_u203C_ = dhpublickeyspec.getY();
      this.spr_u2026_ = new DHParameterSpec(dhpublickeyspec.getP(), dhpublickeyspec.getG());
   }

   @Override
   public String getFormat() {
      return sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eNsP\u007f");
   }

   @Override
   public BigInteger getY() {
      return this.spr_u203C_;
   }

   @Override
   public byte[] getEncoded() {
      return this.spr_u2031_ != null
         ? sprdqc.spr_u2243__u2046_/* $VF was: spr≃⁆ */(this.spr_u2031_)
         : sprdqc.spr_u252B__u2046_/* $VF was: spr┫⁆ */(new sprije(sprm.spr_u2504_, new sprmbe(this.spr_u2026_.getP(), this.spr_u2026_.getG(), this.spr_u2026_.getL())), new sprooe(this.spr_u203C_));
   }

   @Override
   public String getAlgorithm() {
      return sprgkj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\t");
   }

   public sprerb(BigInteger biginteger, DHParameterSpec dhparameterspec) {
      this.spr_u203C_ = biginteger;
      this.spr_u2026_ = dhparameterspec;
   }

   public sprerb(DHPublicKey dhpublickey) {
      this.spr_u203C_ = dhpublickey.getY();
      this.spr_u2026_ = dhpublickey.getParams();
   }

   public sprerb(sprdce sprdce) {
      this.spr_u2031_ = sprdce;

      sprooe sprooe;
      try {
         sprooe = (sprooe)sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u000e0\u0001*\t\"@/\u000e \u000ff\u00132\u00123\u00032\u00154\u0005f\t(@\u0002(f\u00103\u0002*\t%@-\u0005?")
         );
      }

      this.spr_u203C_ = sprooe.spr_u2540_/* $VF was: spr╀ */();
      sprbne sprbne = com.spire.presentation.packages.sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdce.spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u25D1_/* $VF was: spr◑ */());
      sprtzd sprtzd;
      if ((sprtzd = sprdce.spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u250F_/* $VF was: spr┏ */()).equals(sprm.spr_u2504_) || this.spr_u222D__u2031_/* $VF was: spr∭‱ */(sprbne)) {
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
            new StringBuilder().insert(0, sprgkj.spr_u2156__u201C_/* $VF was: spr⅖“ */("`/~/z6{at-r.g(a)xaa8e$/a")).append(sprtzd).toString()
         );
      }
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
