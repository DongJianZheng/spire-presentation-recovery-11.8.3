package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

public class sprykc extends sprpmc {
   public PSSParameterSpec spr_u2031_;

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      return !s.equalsIgnoreCase(sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\fS\u0012_")) && !s.equalsIgnoreCase("ASN.1") ? null : this.engineGetEncoded();
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprqhe sprqhe = com.spire.presentation.packages.sprqhe.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
         this.spr_u2031_ = new PSSParameterSpec(
            sprqhe.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(),
            sprqhe.spr_u2046__u21C6_/* $VF was: spr⁆⇆ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(),
            new MGF1ParameterSpec(
               sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprqhe.spr_u2046__u21C6_/* $VF was: spr⁆⇆ */().spr_u25D1_/* $VF was: spr◑ */())
                  .spr_u250F_/* $VF was: spr┏ */()
                  .spr_u2539__u2018_/* $VF was: spr┹‘ */()
            ),
            sprqhe.spr_u233E__u21C7_/* $VF was: spr⌾⇇ */().intValue(),
            sprqhe.spr_uFE3B__u21C6_/* $VF was: spr︻⇆ */().intValue()
         );
      } catch (ClassCastException classcastexception) {
         throw new IOException(
            sprywj.spr_u2156__u201C_/* $VF was: spr⅖“ */("$s\u001e<\u000b<\u001c}\u0006u\u000e<:O9<:}\u0018}\u0007y\u001ey\u0018<\u000fr\ts\u000eu\u0004{D")
         );
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(
            sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(M\u0012\u0002\u0007\u0002\u0010C\nK\u0002\u00026q5\u00026C\u0014C\u000bG\u0012G\u0014\u0002\u0003L\u0005M\u0002K\bEH"
            )
         );
      }
   }

   @Override
   public String engineToString() {
      return sprywj.spr_u2156__u201C_/* $VF was: spr⅖“ */("L9OJL\u000bn\u000bq\u000fh\u000fn\u0019");
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == PSSParameterSpec.class && this.spr_u2031_ != null) {
         return this.spr_u2031_;
      } else {
         throw new InvalidParameterSpecException(
            sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0013L\rL\tU\b\u0002\u0016C\u0014C\u000bG\u0012G\u0014\u0002\u0015R\u0003AFR\u0007Q\u0015G\u0002\u0002\u0012MFr5qFR\u0007P\u0007O\u0003V\u0003P\u0015\u0002\t@\fG\u0005VH"
            )
         );
      }
   }

   @Override
   public byte[] engineGetEncoded() throws IOException {
      PSSParameterSpec pssparameterspec = this.spr_u2031_;
      sprije sprijex = new sprije(sprflb.spr_u215B__u2031_/* $VF was: spr⅛‱ */(pssparameterspec.getDigestAlgorithm()), sprume.spr_u201D_);
      MGF1ParameterSpec mgf1parameterspec = (MGF1ParameterSpec)pssparameterspec.getMGFParameters();
      sprije sprijex__local68_14 = new sprije(sprm.spr_u2521_, new sprije(sprflb.spr_u215B__u2031_/* $VF was: spr⅛‱ */(mgf1parameterspec.getDigestAlgorithm()), sprume.spr_u201D_));
      return new sprqhe(sprijex__local68_14, sprijex__local68_14, new sprooe(pssparameterspec.getSaltLength()), new sprooe(pssparameterspec.getTrailerField()))
         .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof PSSParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprywj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "L9O:}\u0018}\u0007y\u001ey\u0018O\u001ay\t<\u0018y\u001bi\u0003n\u000fxJh\u0005<\u0003r\u0003h\u0003}\u0006u\u0019yJ}\u0004<:O9<\u000bp\rs\u0018u\u001et\u0007<\u001a}\u0018}\u0007y\u001ey\u0018oJs\bv\u000f\u007f\u001e"
            )
         );
      }

      this.spr_u2031_ = (PSSParameterSpec)algorithmparameterspec;
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\fS\u0012_"))) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprywj.spr_u2156__u201C_/* $VF was: spr⅖“ */("?r\u0001r\u0005k\u0004<\u001a}\u0018}\u0007y\u001ey\u0018<\fs\u0018q\u000bhJ"))
               .append(s)
               .toString()
         );
      }

      this.engineInit(abyte);
   }
}
