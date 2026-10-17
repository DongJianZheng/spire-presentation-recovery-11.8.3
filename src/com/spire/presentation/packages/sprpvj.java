package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public class sprpvj extends AlgorithmParametersSpi {
   public DSAParameterSpec spr_u2031_;

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof DSAParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000b\u0019\u000e\u001a.8.'*>*8\u001c:*)o8*;:#=/+j;%o#!#;#.&&9*j.j\u000b\u0019\u000ej.&(%=#;\"\"j?+=+\"/;/=9o%- *);"
            )
         );
      }

      this.spr_u2031_ = (DSAParameterSpec)algorithmparameterspec;
   }

   @Override
   public String engineToString() {
      return sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0000\u0000s\u0011232,6563 ");
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) ? this.engineGetEncoded() : null;
   }

   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }

   @Override
   public AlgorithmParameterSpec engineGetParameterSpec(Class oclass) throws InvalidParameterSpecException {
      if (oclass == null) {
         throw new NullPointerException(sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".8(?\"/!>o> j(/;\u001a.8.'*>*8\u001c:*)o':9;j!%;j-/o$:&#"));
      } else {
         return this.spr_u2556__u2022_/* $VF was: spr╖• */(oclass);
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bofqj"))) {
         throw new IOException(new StringBuilder().insert(0, sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a$$$ =!j?+=+\"/;/=j)%='.>o")).append(s).toString());
      }

      this.engineInit(abyte);
   }

   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != DSAParameterSpec.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("&/8/<6=a# ! >$'$!a 16\"s122 $7a'.s\u0005\u0000\u0000s1232,6563 a<#9$05}"));
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public byte[] engineGetEncoded() {
      sprxem sprxem = new sprxem(this.spr_u2031_.getP(), this.spr_u2031_.getQ(), this.spr_u2031_.getG());

      try {
         return sprxem.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f=8 8o/!) .&$(j\u000b\u0019\u000e\u001a.8.'*>*8<"));
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprxem sprxem = com.spire.presentation.packages.sprxem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         this.spr_u2031_ = new DSAParameterSpec(sprxem.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprxem.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprxem.spr_u2584__u2020_/* $VF was: spr▄† */());
      } catch (ClassCastException classcastexception) {
         throw new IOException(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d.'a2a% ?(7a\u0017\u0012\u0012a\u0003 ! >$'$!a6/0.7(=&}"));
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001%;j.j9+##+j\u000b\u0019\u000ej\u001f+=+\"/;/=j*$,%+#!-a"));
      }
   }
}
