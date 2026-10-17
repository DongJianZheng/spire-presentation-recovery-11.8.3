package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

public class sprhjc implements RSAPublicKey {
   private BigInteger spr_u2020_;
   private transient sprije spr_u2026_;
   public static final long spr_u203C_ = 2675817738516720772L;
   private static final sprije spr_u201D_ = new sprije(sprm.spr_u2523_, sprume.spr_u201D_);
   private BigInteger spr_u2031_;

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0018E\u0014\u0005\u0002N\u0001J\u0003J\u0005D\u0003"));
      stringbuffer.append(spridfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%D67'b\u0015{\u001etW\\\u0012n")).append(s);
      stringbuffer.append(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u000bQ\u000bQ\u000bQ\u000bQ\u000bQ\u000b\u001cD\u0015^\u001d^\u0002\u0011Q"))
         .append(this.getModulus().toString(16))
         .append(s);
      stringbuffer.append(spridfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7W7Wg\u0002u\u001b~\u00147\u0012o\u0007x\u0019r\u0019cM7"))
         .append(this.getPublicExponent().toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   @Override
   public String getAlgorithm() {
      return "RSA";
   }

   public sprhjc(RSAPublicKey rsapublickey) {
      this.spr_u2026_ = spr_u201D_;
      this.spr_u2031_ = rsapublickey.getModulus();
      this.spr_u2020_ = rsapublickey.getPublicExponent();
   }

   public sprhjc(sprdce sprdce) {
      this.spr_u25A9__u2031_/* $VF was: spr▩‱ */(sprdce);
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPublicExponent().hashCode();
   }

   @Override
   public BigInteger getModulus() {
      return this.spr_u2031_;
   }

   public sprhjc(sprmtc sprmtc) {
      this.spr_u2026_ = spr_u201D_;
      this.spr_u2031_ = sprmtc.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u2020_ = sprmtc.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
   }

   public sprhjc(RSAPublicKeySpec rsapublickeyspec) {
      this.spr_u2026_ = spr_u201D_;
      this.spr_u2031_ = rsapublickeyspec.getModulus();
      this.spr_u2020_ = rsapublickeyspec.getPublicExponent();
   }

   @Override
   public BigInteger getPublicExponent() {
      return this.spr_u2020_;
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
   public String getFormat() {
      return spridfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("OY\"G.");
   }

   @Override
   public byte[] getEncoded() {
      return sprdqc.spr_u252B__u2046_/* $VF was: spr┫⁆ */(this.spr_u2026_, new sprfae(this.getModulus(), this.getPublicExponent()));
   }

   private void spr_u25A9__u2031_(com.spire.presentation.packages.sprdce arg0) {
      try {
         com.spire.presentation.packages.sprvva recoveredValue0 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u2156__u21A0_();
         com.spire.presentation.packages.sprfae recoveredValue1 = com.spire.presentation.packages.sprfae.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
         com.spire.presentation.packages.sprfae recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprije recoveredValue3 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
         ((com.spire.presentation.packages.sprhjc)(this)).spr_u2026_ = recoveredValue3;
         java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprfae)(recoveredValue2)).spr_u2542__uFE3B_();
         ((com.spire.presentation.packages.sprhjc)(this)).spr_u2031_ = recoveredValue4;
         java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprfae)(recoveredValue1)).spr_u2157__uFE34_();
         ((com.spire.presentation.packages.sprhjc)(this)).spr_u2020_ = recoveredValue5;
         return;
      } catch (java.io.IOException recoveredValue6) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdcz.spr_u2156__u201C_((java.lang.String)(("B\u001f]\u0010G\u0018OQB\u001fM\u001e\u000b\u0002_\u0003^\u0012_\u0004Y\u0014\u000b\u0018EQy\"jQ[\u0004I\u001dB\u0012\u000b\u001aN\b"))))));
         throw recoveredValue10;
      }
   }
}
