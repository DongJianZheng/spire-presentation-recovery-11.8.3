package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

public class sprtqh implements RSAPublicKey {
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   public static final long spr_u2031_ = 2675817738516720772L;

   @Override
   public String getFormat() {
      return spruua.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kg&y*");
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u001fnl\u007f9M F/\u000f\u0007J5")).append(s);
      stringbuffer.append(spruua.spr_u2156__u201C_/* $VF was: spr⅖“ */("3i3i3i3i3i3i~&w<\u007f<`s3")).append(this.getModulus().toString(16)).append(s);
      stringbuffer.append(spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u000fl\u000f<Z.C%LlJ4_#A)A8\u0015l")).append(this.getPublicExponent().toString(16)).append(s);
      return stringbuffer.toString();
   }

   @Override
   public BigInteger getModulus() {
      return this.spr_u201D_;
   }

   public sprtqh(RSAPublicKey rsapublickey) {
      this.spr_u201D_ = rsapublickey.getModulus();
      this.spr_u203C_ = rsapublickey.getPublicExponent();
   }

   @Override
   public byte[] getEncoded() {
      return sprjij.spr_u2046__u2242_/* $VF was: spr⁆≂ */(new sprddm(sprdl.spr_u252A_, sprpen.spr_u2031_), new sprfvm(this.getModulus(), this.getPublicExponent()));
   }

   public sprtqh(sprvhm sprvhm) {
      try {
         sprfvm sprfvmx;
         sprfvm sprfvmx__local46_17 = sprfvmx = sprfvm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
         this.spr_u201D_ = sprfvmx__local46_17.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
         this.spr_u203C_ = sprfvmx__local46_17.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(spruua.spr_u2156__u201C_/* $VF was: spr⅖“ */(" }?r%z-3 }/|i`=a<p=f;viz'3\u001b@\b39f+\u007f pix,j"));
      }
   }

   public sprtqh(RSAPublicKeySpec rsapublickeyspec) {
      this.spr_u201D_ = rsapublickeyspec.getModulus();
      this.spr_u203C_ = rsapublickeyspec.getPublicExponent();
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
   public String getAlgorithm() {
      return "RSA";
   }

   public sprtqh(sprkik sprkik) {
      this.spr_u201D_ = sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u203C_ = sprkik.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPublicExponent().hashCode();
   }

   @Override
   public BigInteger getPublicExponent() {
      return this.spr_u203C_;
   }
}
