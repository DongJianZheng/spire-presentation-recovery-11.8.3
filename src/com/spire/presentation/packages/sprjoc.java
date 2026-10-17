package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.DHParameterSpec;

public class sprjoc extends sprysb {
   public spraob spr_u2031_;

   @Override
   public byte[] engineGetEncoded() {
      sprmfe sprmfe = new sprmfe(this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */());

      try {
         return sprmfe.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eI)T)\u001b>U8T?R5\\{~7|:V:W\u000bZ)Z6^/^)H"));
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return !this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7wZiV")) ? null : this.engineGetEncoded();
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprmfe sprmfe = com.spire.presentation.packages.sprmfe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         this.spr_u2031_ = new spraob(sprmfe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmfe.spr_u2584__u2020_/* $VF was: spr▄† */());
      } catch (ClassCastException classcastexception) {
         throw new IOException(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("u4O{Z{M:W2_{~7|:V:W{k:I:V>O>I{^5X4_2U<\u0015"));
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(
            sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("!6\u001by\u000ey\u00198\u00030\u000by*5(8\u00028\u0003y?8\u001d8\u0002<\u001b<\u001dy\n7\f6\u000b0\u0001>A")
         );
      }
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == spraob.class) {
         return this.spr_u2031_;
      } else if (oclass == DHParameterSpec.class) {
         return new DHParameterSpec(this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */());
      } else {
         throw new InvalidParameterSpecException(
            sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("N5P5T,U{K:I:V>O>I{H+^8\u001b+Z(H>_{O4\u001b\u001eW\u001cZ6Z7\u001b+Z)Z6^/^)H{T9Q>X/\u0015")
         );
      }
   }

   @Override
   public String engineToString() {
      return sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u0003\u001e\u000e4\u000e5O\t\u000e+\u000e4\n-\n+\u001c");
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("cu\u000ek\u0002"))) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":7\u00047\u0000.\u0001y\u001f8\u001d8\u0002<\u001b<\u001dy\t6\u001d4\u000e-O"))
               .append(s)
               .toString()
         );
      }

      this.engineInit(abyte);
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof spraob) && !(algorithmparameterspec instanceof DHParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fs\u000bZ)Z6^/^)h+^8\u001b)^*N2I>_{O4\u001b2U2O2Z7R(^{Z{~7|:V:W{Z7\\4I2O3V{K:I:V>O>I(\u001b4Y1^8O")
         );
      }

      if (algorithmparameterspec instanceof spraob) {
         this.spr_u2031_ = (spraob)algorithmparameterspec;
      } else {
         DHParameterSpec dhparameterspec = (DHParameterSpec)algorithmparameterspec;
         this.spr_u2031_ = new spraob(dhparameterspec.getP(), dhparameterspec.getG());
      }
   }
}
