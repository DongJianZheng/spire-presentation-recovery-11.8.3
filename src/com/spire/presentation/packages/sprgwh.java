package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprgwh implements DHPublicKey {
   public static final long spr_u2026_ = -216691575254424324L;
   private sprvhm spr_u203C_;
   private BigInteger spr_u201D_;
   private DHParameterSpec spr_u2031_;

   @Override
   public String getFormat() {
      return spreyl.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0013-\r!");
   }

   @Override
   public byte[] getEncoded() {
      return this.spr_u203C_ != null
         ? sprjij.spr_u2504__u222F_/* $VF was: spr┄∯ */(this.spr_u203C_)
         : sprjij.spr_u2046__u2242_/* $VF was: spr⁆≂ */(new sprddm(sprdl.spr_u2509_, new sproom(this.spr_u2031_.getP(), this.spr_u2031_.getG(), this.spr_u2031_.getL())), new sprktm(this.spr_u201D_));
   }

   public sprgwh(DHPublicKeySpec dhpublickeyspec) {
      this.spr_u201D_ = dhpublickeyspec.getY();
      this.spr_u2031_ = new DHParameterSpec(dhpublickeyspec.getP(), dhpublickeyspec.getG());
   }

   public sprgwh(DHPublicKey dhpublickey) {
      this.spr_u201D_ = dhpublickey.getY();
      this.spr_u2031_ = dhpublickey.getParams();
   }

   public sprgwh(BigInteger biginteger, DHParameterSpec dhparameterspec) {
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = dhparameterspec;
   }

   @Override
   public DHParameterSpec getParams() {
      return this.spr_u2031_;
   }

   public sprgwh(sprvhm sprvhm) {
      this.spr_u203C_ = sprvhm;

      sprktm sprktm;
      try {
         sprktm = (sprktm)sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprzxk.spr_u2156__u201C_/* $VF was: spr⅖“ */("B[]TG\\O\u0015B[MZ\u000bF_G^V_@YP\u000b\\E\u0015o}\u000bE^WG\\H\u0015@PR"));
      }

      this.spr_u201D_ = sprktm.spr_u2540_/* $VF was: spr╀ */();
      sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
      sprlem sprlem;
      if ((sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2509_) || this.spr_u252D__u233E_/* $VF was: spr┭⌾ */(sprszm)
         )
       {
         sproom sproom;
         if ((sproom = com.spire.presentation.packages.sproom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm)).spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
            this.spr_u2031_ = new DHParameterSpec(
               sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */(), sproom.spr_u2535__uFE3C_/* $VF was: spr┵︼ */().intValue()
            );
         } else {
            this.spr_u2031_ = new DHParameterSpec(sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */());
         }
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u2023_)) {
         sprdgm sprdgm = com.spire.presentation.packages.sprdgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm);
         this.spr_u2031_ = new DHParameterSpec(sprdgm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprdgm.spr_u2584__u2020_/* $VF was: spr▄† */());
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, spreyl.spr_u2156__u201C_/* $VF was: spr⅖“ */("HvVvRoS8\\tZwOqIpP8IaM}\u00078")).append(sprlem).toString()
         );
      }
   }

   @Override
   public String getAlgorithm() {
      return sprzxk.spr_u2156__u201C_/* $VF was: spr⅖“ */("qc");
   }

   @Override
   public BigInteger getY() {
      return this.spr_u201D_;
   }

   public sprgwh(sprryk sprryk) {
      this.spr_u201D_ = sprryk.spr_u3181_();
      this.spr_u2031_ = new DHParameterSpec(
         sprryk.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprryk.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprryk.spr_u25D1_/* $VF was: spr◑ */().spr_u2535__uFE3C_/* $VF was: spr┵︼ */()
      );
   }

   private boolean spr_u252D__u233E_(com.spire.presentation.packages.sprszm arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 != 2) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue1 <= 3) {
            com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
            com.spire.presentation.packages.sprktm recoveredValue3 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
            com.spire.presentation.packages.sprktm recoveredValue4 = recoveredValue3;
            com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprktm recoveredValue6 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
            com.spire.presentation.packages.sprktm recoveredValue7 = recoveredValue6;
            java.math.BigInteger recoveredValue8 = ((com.spire.presentation.packages.sprktm)(recoveredValue4)).spr_u2540_();
            java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprktm)(recoveredValue7)).spr_u2540_();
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
