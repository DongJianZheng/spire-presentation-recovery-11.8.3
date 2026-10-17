package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource.PSpecified;

public class sprsjj extends spruhj {
   public OAEPParameterSpec spr_u2031_;

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != OAEPParameterSpec.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(
            sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!a?a;x:/$n&n9j j&/'\u007f1lt\u007f5|'j0/ `t@\u0015J\u0004/$n&n9j j&|t`6e1l !")
         );
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!s.equalsIgnoreCase(sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0000G\u001eK")) && !s.equalsIgnoreCase("ASN.1")) {
         throw new IOException(new StringBuilder().insert(0, sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z:d:`#at\u007f5}5b1{1}ti;}9n /")).append(s).toString());
      }

      this.engineInit(abyte);
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof OAEPParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "a3k\"~\u0013\\\u0013C\u0017Z\u0017\\!^\u0017MR\\\u0017_\u0007G\u0000K\u0016\u000e\u0006ARG\u001cG\u0006G\u0013B\u001b]\u0017\u000e\u0013@Ra3k\"\u000e\u0013B\u0015A\u0000G\u0006F\u001f\u000e\u0002O\u0000O\u001fK\u0006K\u0000]RA\u0010D\u0017M\u0006"
            )
         );
      }

      this.spr_u2031_ = (OAEPParameterSpec)algorithmparameterspec;
   }

   @Override
   public byte[] engineGetEncoded() {
      sprddm sprddmxx = new sprddm(sprtji.spr_u215B__u2031_/* $VF was: spr⅛‱ */(this.spr_u2031_.getDigestAlgorithm()), sprpen.spr_u2031_);
      MGF1ParameterSpec mgf1parameterspec = (MGF1ParameterSpec)this.spr_u2031_.getMGFParameters();
      sprddm sprddmx = new sprddm(sprdl.spr_u21C6_, new sprddm(sprtji.spr_u215B__u2031_/* $VF was: spr⅛‱ */(mgf1parameterspec.getDigestAlgorithm()), sprpen.spr_u2031_));
      PSpecified pspecified = (PSpecified)this.spr_u2031_.getPSource();
      sprddm sprddmxx__local52_14 = new sprddm(sprdl.spr_u2444_, new sprfvg(pspecified.getValue()));
      spropm spropm = new spropm(sprddmxx__local52_14, sprddmx, sprddmxx__local52_14);

      try {
         return spropm.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J&};}tj:l;k=a3/\u001bN\u0011_\u0004n&n9j j&|"));
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return !this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0000G\u001eK")) ? null : this.engineGetEncoded();
   }

   @Override
   public String engineToString() {
      return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0015J\u0004/\u0004n&n9j j&|");
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         spropm spropm;
         if (!(spropm = com.spire.presentation.packages.spropm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte)).spr_u2046__u21C6_/* $VF was: spr⁆⇆ */().spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u21C6_)) {
            throw new IOException(
               new StringBuilder()
                  .insert(
                     0,
                     sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "[\u001cE\u001cA\u0005@RC\u0013]\u0019\u000e\u0015K\u001cK\u0000O\u0006G\u001d@RH\u0007@\u0011Z\u001bA\u001c\u0014R"
                     )
                  )
                  .append(spropm.spr_u2046__u21C6_/* $VF was: spr⁆⇆ */().spr_u250F_/* $VF was: spr┏ */())
                  .toString()
            );
         }

         this.spr_u2031_ = new OAEPParameterSpec(
            sprmdi.spr_u2524__u222F_/* $VF was: spr┤∯ */(spropm.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */()),
            OAEPParameterSpec.DEFAULT.getMGFAlgorithm(),
            new MGF1ParameterSpec(
               sprmdi.spr_u2524__u222F_/* $VF was: spr┤∯ */(
                  sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(spropm.spr_u2046__u21C6_/* $VF was: spr⁆⇆ */().spr_u25D1_/* $VF was: spr◑ */()).spr_u250F_/* $VF was: spr┏ */()
               )
            ),
            new PSpecified(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(spropm.spr_u2539__u21C7_/* $VF was: spr┹⇇ */().spr_u25D1_/* $VF was: spr◑ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         );
      } catch (ClassCastException classcastexception) {
         throw new IOException(sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a` /5/\"n8f0/\u001bN\u0011_t_5}5b1{1}tj:l;k=a3!"));
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(
            sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001dZRORX\u0013B\u001bJRa3k\"\u000e\"O\u0000O\u001fK\u0006K\u0000\u000e\u0017@\u0011A\u0016G\u001cI\\")
         );
      }
   }
}
