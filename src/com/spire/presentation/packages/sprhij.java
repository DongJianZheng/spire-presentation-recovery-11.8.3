package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

public class sprhij extends spruhj {
   public PSSParameterSpec spr_u2031_;

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      return !s.equalsIgnoreCase(sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u000b-\u0015!")) && !s.equalsIgnoreCase("ASN.1") ? null : this.engineGetEncoded();
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0005\u0002\u001b\u000e"))) {
         throw new IOException(new StringBuilder().insert(0, sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("MKsKwRv\u0005hDjDu@l@j\u0005~JjHyQ8")).append(s).toString());
      }

      this.engineInit(abyte);
   }

   @Override
   public String engineToString() {
      return sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("{dx\u0017{VYVFR_RYD");
   }

   @Override
   public byte[] engineGetEncoded() throws IOException {
      PSSParameterSpec pssparameterspec = this.spr_u2031_;
      sprlem sprlem = sprtji.spr_u215B__u2031_/* $VF was: spr⅛‱ */(this.spr_u2031_.getDigestAlgorithm());
      sprddm sprddmxx;
      PSSParameterSpec pssparameterspec1;
      if (!sprwr.spr_u2026_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem) && !sprwr.spr_uFE34_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
         sprddmxx = new sprddm(sprlem, sprpen.spr_u2031_);
         pssparameterspec1 = pssparameterspec;
      } else {
         sprddmxx = new sprddm(sprlem);
         pssparameterspec1 = pssparameterspec;
      }

      MGF1ParameterSpec mgf1parameterspec;
      if ((mgf1parameterspec = (MGF1ParameterSpec)pssparameterspec1.getMGFParameters()) != null) {
         sprddm sprddmx = new sprddm(sprdl.spr_u21C6_, new sprddm(sprtji.spr_u215B__u2031_/* $VF was: spr⅛‱ */(mgf1parameterspec.getDigestAlgorithm()), sprpen.spr_u2031_));
         return new sprrsm(sprddmxx, sprddmx, new sprktm(pssparameterspec.getSaltLength()), new sprktm(pssparameterspec.getTrailerField()))
            .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } else {
         sprddm sprddmx = new sprddm(pssparameterspec.getMGFAlgorithm().equals("SHAKE128") ? sprwr.spr_u2026_ : sprwr.spr_uFE34_);
         return new sprrsm(sprddmxx, sprddmx, new sprktm(pssparameterspec.getSaltLength()), new sprktm(pssparameterspec.getTrailerField()))
            .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      }
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != PSSParameterSpec.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(
            sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("mKsKwRv\u0005hDjDu@l@j\u0005kU}F8UyVk@|\u0005lJ8uKv8UyWyH}Q}Wk\u0005wGr@{Q6")
         );
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof PSSParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "{dxgJEJZNCNExGNT\u000bENF^^YRO\u0017_X\u000b^E^_^J[BDN\u0017JY\u000bgxd\u000bVGPDEBCCZ\u000bGJEJZNCNEX\u0017DUARHC"
            )
         );
      }

      this.spr_u2031_ = (PSSParameterSpec)algorithmparameterspec;
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprrsm sprrsm;
         sprlem sprlem;
         if ((sprlem = (sprrsm = com.spire.presentation.packages.sprrsm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte)).spr_u2046__u21C6_/* $VF was: spr⁆⇆ */().spr_u250F_/* $VF was: spr┏ */())
            .spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u21C6_)) {
            this.spr_u2031_ = new PSSParameterSpec(
               sprmdi.spr_u2524__u222F_/* $VF was: spr┤∯ */(sprrsm.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */()),
               PSSParameterSpec.DEFAULT.getMGFAlgorithm(),
               new MGF1ParameterSpec(
                  sprmdi.spr_u2524__u222F_/* $VF was: spr┤∯ */(
                     sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrsm.spr_u2046__u21C6_/* $VF was: spr⁆⇆ */().spr_u25D1_/* $VF was: spr◑ */()).spr_u250F_/* $VF was: spr┏ */()
                  )
               ),
               sprrsm.spr_u233E__u21C7_/* $VF was: spr⌾⇇ */().intValue(),
               sprrsm.spr_uFE3B__u21C6_/* $VF was: spr︻⇆ */().intValue()
            );
         } else {
            if (!sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2026_) && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_uFE34_)) {
               throw new IOException(
                  new StringBuilder()
                     .insert(0, sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("PvNvJoK8HyVs\u0005\u007f@v@jDlLwK8CmK{QqJv\u001f8"))
                     .append(sprrsm.spr_u2046__u21C6_/* $VF was: spr⁆⇆ */().spr_u250F_/* $VF was: spr┏ */())
                     .toString()
               );
            }

            this.spr_u2031_ = new PSSParameterSpec(
               sprmdi.spr_u2524__u222F_/* $VF was: spr┤∯ */(sprrsm.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */()),
               sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2026_) ? "SHAKE128" : "SHAKE256",
               null,
               sprrsm.spr_u233E__u21C7_/* $VF was: spr⌾⇇ */().intValue(),
               sprrsm.spr_uFE3B__u21C6_/* $VF was: spr︻⇆ */().intValue()
            );
         }
      } catch (ClassCastException classcastexception) {
         throw new IOException(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("yDC\u000bV\u000bAJ[BS\u000bgxd\u000bgJEJZNCNE\u000bRETDSBYL\u0019"));
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("VJl\u0005y\u0005nDtL|\u0005HvK\u0005HDjDu@l@j\u0005}K{J|LvB6"));
      }
   }
}
