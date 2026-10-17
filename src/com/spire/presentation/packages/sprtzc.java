package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;

public class sprtzc implements DSAPublicKey {
   private static final long spr_u203C_ = 1752452449903495175L;
   private transient DSAParams spr_u201D_;
   private BigInteger spr_u2031_;

   public sprtzc(sprdce sprdce) {
      sprooe sprooe;
      try {
         sprooe = (sprooe)sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            spruna.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0001p\u000ej\u0006bOo\u0001`\u0000&\u001cr\u001ds\fr\u001at\n&\u0006hOB<GOv\u001ad\u0003o\f&\u0004c\u0016")
         );
      }

      this.spr_u2031_ = sprooe.spr_u2540_/* $VF was: spr╀ */();
      if (this.spr_u257F__u2030_/* $VF was: spr╿‰ */(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */())) {
         sprzde sprzde = com.spire.presentation.packages.sprzde.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
         this.spr_u201D_ = new DSAParameterSpec(sprzde.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprzde.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprzde.spr_u2584__u2020_/* $VF was: spr▄† */());
      }
   }

   @Override
   public byte[] getEncoded() {
      return this.spr_u201D_ == null
         ? sprdqc.spr_u252B__u2046_/* $VF was: spr┫⁆ */(new sprije(sprtk.spr_u2327_), new sprooe(this.spr_u2031_))
         : sprdqc.spr_u252B__u2046_/* $VF was: spr┫⁆ */(
            new sprije(sprtk.spr_u2327_, new sprzde(this.spr_u201D_.getP(), this.spr_u201D_.getQ(), this.spr_u201D_.getG()).spr_u201C_/* $VF was: spr“ */()), new sprooe(this.spr_u2031_)
         );
   }

   public sprtzc(DSAPublicKey dsapublickey) {
      this.spr_u2031_ = dsapublickey.getY();
      this.spr_u201D_ = dsapublickey.getParams();
   }

   public sprtzc(DSAPublicKeySpec dsapublickeyspec) {
      this.spr_u2031_ = dsapublickeyspec.getY();
      this.spr_u201D_ = new DSAParameterSpec(dsapublickeyspec.getP(), dsapublickeyspec.getQ(), dsapublickeyspec.getG());
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof DSAPublicKey)) {
         return false;
      }

      DSAPublicKey dsapublickey = (DSAPublicKey)object;
      return this.getY().equals(dsapublickey.getY())
         && this.getParams().getG().equals(dsapublickey.getParams().getG())
         && this.getParams().getP().equals(dsapublickey.getParams().getP())
         && this.getParams().getQ().equals(dsapublickey.getParams().getQ());
   }

   @Override
   public int hashCode() {
      return this.getY().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getQ().hashCode();
   }

   @Override
   public String getAlgorithm() {
      return "DSA";
   }

   public sprtzc(BigInteger biginteger, DSAParameterSpec dsaparameterspec) {
      this.spr_u2031_ = biginteger;
      this.spr_u201D_ = dsaparameterspec;
   }

   @Override
   public String getFormat() {
      return sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("lx\u0001f\r");
   }

   @Override
   public BigInteger getY() {
      return this.spr_u2031_;
   }

   public sprtzc(spruld spruld) {
      this.spr_u2031_ = spruld.spr_u3181_();
      this.spr_u201D_ = new DSAParameterSpec(
         spruld.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         spruld.spr_u25D1_/* $VF was: spr◑ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
         spruld.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */()
      );
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(spruna.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0006h\n(\u001cc\u001fg\u001dg\u001bi\u001d"));
      stringbuffer.append(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012g\u0017\u0014\u0006A4X?Wv\u007f3M")).append(s);
      stringbuffer.append(spruna.spr_u2156__u201C_/* $VF was: spr⅖“ */("O&O&O&O&O&O&\u0016<O")).append(this.getY().toString(16)).append(s);
      return stringbuffer.toString();
   }

   @Override
   public DSAParams getParams() {
      return this.spr_u201D_;
   }

   private boolean spr_u257F__u2030_(com.spire.presentation.packages.spra arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprume recoveredValue0 = com.spire.presentation.packages.sprume.spr_u201D_;
         com.spire.presentation.packages.sprvva recoveredValue1 = ((com.spire.presentation.packages.spra)(arg0)).spr_u201C_();
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprume)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
         if ((recoveredValue2 ? 1 : 0) != 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
