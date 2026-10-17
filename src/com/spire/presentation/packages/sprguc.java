package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.DHParameterSpec;

public class sprguc extends AlgorithmParametersSpi {
   public DHParameterSpec spr_u2031_;

   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }

   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == DHParameterSpec.class) {
         return this.spr_u2031_;
      } else {
         throw new InvalidParameterSpecException(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("HmVmRtS#MbObPfIfO#NsX`\u001ds\\pNfY#Il\u001dGu#MbObPfIfOp\u001dl_iX`I-"));
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) ? this.engineGetEncoded() : null;
   }

   @Override
   public AlgorithmParameterSpec engineGetParameterSpec(Class oclass) throws InvalidParameterSpecException {
      if (oclass == null) {
         throw new NullPointerException(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001d\u0012\u001b\u0015\u0011\u0005\u0012\u0014\\\u0014\u0013@\u001b\u0005\b0\u001d\u0012\u001d\r\u0019\u0014\u0019\u0012/\u0010\u0019\u0003\\\r\t\u0013\b@\u0012\u000f\b@\u001e\u0005\\\u000e\t\f\u0010"
            )
         );
      } else {
         return this.spr_u2556__u2022_/* $VF was: spr╖• */(oclass);
      }
   }

   @Override
   public byte[] engineGetEncoded() {
      sprmbe sprmbe = new sprmbe(this.spr_u2031_.getP(), this.spr_u2031_.getG(), this.spr_u2031_.getL());

      try {
         return sprmbe.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("FOqRq\u001dfS`RgTmZ#yKmbObPfIfOp"));
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         this.engineInit(abyte);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(
                  0,
                  sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     ")\u000e\u0017\u000e\u0013\u0017\u0012@\f\u0001\u000e\u0001\u0011\u0005\b\u0005\u000e@\u001a\u000f\u000e\r\u001d\u0014\\"
                  )
               )
               .append(s)
               .toString()
         );
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprmbe sprmbe;
         if ((sprmbe = com.spire.presentation.packages.sprmbe.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte)).spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
            this.spr_u2031_ = new DHParameterSpec(
               sprmbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmbe.spr_u2584__u2020_/* $VF was: spr▄† */(), sprmbe.spr_u2535__uFE3C_/* $VF was: spr┵︼ */().intValue()
            );
         } else {
            this.spr_u2031_ = new DHParameterSpec(sprmbe.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmbe.spr_u2584__u2020_/* $VF was: spr▄† */());
         }
      } catch (ClassCastException classcastexception) {
         throw new IOException(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("slI#\\#KbQjY#yK\u001dS\\q\\nXwXq\u001dfS`RgTmZ-"));
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ".\u0013\u0014\\\u0001\\\u0016\u001d\f\u0015\u0004\\$4@,\u0001\u000e\u0001\u0011\u0005\b\u0005\u000e@\u0019\u000e\u001f\u000f\u0018\t\u0012\u0007R"
            )
         );
      }
   }

   @Override
   public String engineToString() {
      return spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("GTe[jX.ufQoPbS#mbObPfIfOp");
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof DHParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8(,\u0001\u000e\u0001\u0011\u0005\b\u0005\u000e3\f\u0005\u001f@\u000e\u0005\r\u0015\u0015\u0012\u0019\u0004\\\u0014\u0013@\u0015\u000e\u0015\u0014\u0015\u0001\u0010\t\u000f\u0005\\\u0001\\$\u0015\u0006\u001a\t\u0019M4\u0005\u0010\f\u0011\u0001\u0012@\u001d\f\u001b\u000f\u000e\t\b\b\u0011@\f\u0001\u000e\u0001\u0011\u0005\b\u0005\u000e\u0013\\\u000f\u001e\n\u0019\u0003\b"
            )
         );
      }

      this.spr_u2031_ = (DHParameterSpec)algorithmparameterspec;
   }
}
