package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

public class sprbjj implements RSAPublicKey {
   private BigInteger spr_u2018_;
   private transient sprddm spr_u2020_;
   private BigInteger spr_u2026_;
   public static final sprddm spr_u203C_ = new sprddm(sprdl.spr_u252A_, sprpen.spr_u2031_);
   private transient sprkik spr_u201D_;
   public static final long spr_u2031_ = 2675817738516720772L;

   public sprbjj(RSAPublicKey rsapublickey) {
      this.spr_u2020_ = spr_u203C_;
      this.spr_u2026_ = rsapublickey.getModulus();
      this.spr_u2018_ = rsapublickey.getPublicExponent();
      this.spr_u201D_ = new sprkik(false, this.spr_u2026_, this.spr_u2018_);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof RSAPublicKey)) {
         return false;
      }

      RSAPublicKey rsapublickey = (RSAPublicKey)object;
      return this.getModulus().equals(rsapublickey.getModulus()) && this.getPublicExponent().equals(rsapublickey.getPublicExponent());
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprxwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0019wjf?T&_)\u0016\u0001S3\u0016\u0011"))
         .append(sprgij.spr_u254B__u233E_/* $VF was: spr╋⌾ */(this.getModulus()))
         .append("]")
         .append(sprlfk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0007"))
         .append(sprgij.spr_u2546__u233E_/* $VF was: spr╆⌾ */(this.getPublicExponent()))
         .append("]")
         .append(s);
      stringbuffer.append(sprxwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0016j\u0016j\u0016j\u0016'Y.C&C9\fj")).append(this.getModulus().toString(16)).append(s);
      stringbuffer.append(sprlfk.spr_u2156__u201C_/* $VF was: spr⅖“ */(",V>O5@|F$S3M9M(\u0019|")).append(this.getPublicExponent().toString(16)).append(s);
      return stringbuffer.toString();
   }

   @Override
   public BigInteger getModulus() {
      return this.spr_u2026_;
   }

   @Override
   public String getFormat() {
      return sprlfk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\ri\u0013e");
   }

   @Override
   public BigInteger getPublicExponent() {
      return this.spr_u2018_;
   }

   public sprbjj(RSAPublicKeySpec rsapublickeyspec) {
      this.spr_u2020_ = spr_u203C_;
      this.spr_u2026_ = rsapublickeyspec.getModulus();
      this.spr_u2018_ = rsapublickeyspec.getPublicExponent();
      this.spr_u201D_ = new sprkik(false, this.spr_u2026_, this.spr_u2018_);
   }

   public sprkik spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u201D_;
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2020_.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2545_)
         ? sprxwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0019w\u0019e\u000b\u001b\u001ae\u0019")
         : "RSA";
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPublicExponent().hashCode();
   }

   public sprbjj(sprddm sprddm, sprkik sprkik) {
      this.spr_u2020_ = sprddm;
      this.spr_u2026_ = sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u2018_ = sprkik.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
      this.spr_u201D_ = sprkik;
   }

   @Override
   public byte[] getEncoded() {
      return sprjij.spr_u2046__u2242_/* $VF was: spr⁆≂ */(this.spr_u2020_, new sprfvm(this.getModulus(), this.getPublicExponent()));
   }

   public sprbjj(sprkik sprkik) {
      this(spr_u203C_, sprkik);
   }

   public sprbjj(sprvhm sprvhm) {
      this.spr_u2526__u233E_/* $VF was: spr┦⌾ */(sprvhm);
   }

   private void spr_u2526__u233E_(com.spire.presentation.packages.sprvhm arg0) {
      try {
         com.spire.presentation.packages.sprxgf recoveredValue0 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u2156__u21A0_();
         com.spire.presentation.packages.sprfvm recoveredValue1 = com.spire.presentation.packages.sprfvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
         com.spire.presentation.packages.sprfvm recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprddm recoveredValue3 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
         ((com.spire.presentation.packages.sprbjj)(this)).spr_u2020_ = recoveredValue3;
         java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprfvm)(recoveredValue2)).spr_u2542__uFE3B_();
         ((com.spire.presentation.packages.sprbjj)(this)).spr_u2026_ = recoveredValue4;
         java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprfvm)(recoveredValue1)).spr_u2157__uFE34_();
         ((com.spire.presentation.packages.sprbjj)(this)).spr_u2018_ = recoveredValue5;
         com.spire.presentation.packages.sprkik recoveredValue9 = new com.spire.presentation.packages.sprkik((boolean)(((0 & 1) != 0)), (java.math.BigInteger)((((com.spire.presentation.packages.sprbjj)(this)).spr_u2026_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprbjj)(this)).spr_u2018_)));
         ((com.spire.presentation.packages.sprbjj)(this)).spr_u201D_ = recoveredValue9;
         return;
      } catch (java.io.IOException recoveredValue10) {
         java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxwy.spr_u2156__u201C_((java.lang.String)(("_$@+Z#Rj_$P%\u00169B8C)B?D/\u0016#Xjd\u0019wjF?T&_)\u0016!S3"))))));
         throw recoveredValue14;
      }
   }
}
