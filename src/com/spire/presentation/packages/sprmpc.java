package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public class sprmpc extends AlgorithmParametersSpi {
   public sprnnb spr_u2031_;

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof sprnnb)) {
         throw new InvalidParameterSpecException(
            sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "s\u001ag\u0001\u0007a\u0005ed4F4Y0@0F\u0006D0WuF0E ]'Q1\u0014![u];]!]4X<G0\u00144\u0014\u0012{\u0006`f\u0000d\u0004uU9S:F<@=YuD4F4Y0@0F&\u0014:V?Q6@"
            )
         );
      }

      this.spr_u2031_ = (sprnnb)algorithmparameterspec;
   }

   @Override
   public AlgorithmParameterSpec engineGetParameterSpec(Class oclass) throws InvalidParameterSpecException {
      if (oclass == null) {
         throw new NullPointerException(spruao.spr_u2156__u201C_/* $VF was: spr⅖“ */("TdRcXs[b\u0015bZ6RsAFTdT{PbPdffPu\u0015{@eA6[yA6Ws\u0015x@zY"));
      } else {
         return this.spr_u2556__u2022_/* $VF was: spr╖• */(oclass);
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprbne sprbne = (sprbne)sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
         this.spr_u2031_ = sprnnb.spr_u254B__u2030_/* $VF was: spr╋‰ */(new sprsme(sprbne));
      } catch (ClassCastException classcastexception) {
         throw new IOException(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b[!\u00144\u0014#U9]1\u0014\u0012{\u0006`f\u0000d\u0004ud4F4Y0@0FuQ;W:P<Z2\u001a"));
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(spruao.spr_u2156__u201C_/* $VF was: spr⅖“ */("XZb\u0015w\u0015`Tz\\r\u0015QzEa%\u0001'\u00056ewGwXsAsG6PxVyQ\u007f[q\u001b"));
      }
   }

   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == sprrob.class) {
         return this.spr_u2031_;
      } else {
         throw new InvalidParameterSpecException(
            sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" Z>Z:C;\u0014%U'U8Q!Q'\u0014&D0WuD4G&Q1\u0014![us\u001ag\u0001\u0007a\u0005e\u0014%U'U8Q!Q'Gu[7^0W!\u001a")
         );
      }
   }

   @Override
   public String engineToString() {
      return spruao.spr_u2156__u201C_/* $VF was: spr⅖“ */("rYfB\u0006\"\u0004&\u0015FTdT{PbPdF");
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return !this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("l{\u0001e\r")) ? null : this.engineGetEncoded();
   }

   @Override
   public byte[] engineGetEncoded() {
      sprsme sprsme = new sprsme(
         new sprtzd(this.spr_u2031_.spr_u3180__uFEFF__u2014_/* $VF was: sprㆀ﻿— */()),
         new sprtzd(this.spr_u2031_.spr_u2539_/* $VF was: spr┹ */()),
         new sprtzd(this.spr_u2031_.spr_u2543__uFEFF__u2014_/* $VF was: spr╃﻿— */())
      );

      try {
         return sprsme.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(spruao.spr_u2156__u201C_/* $VF was: spr⅖“ */("pdGyG6PxVyQ\u007f[q\u0015QzEa%\u0001'\u0005FTdT{PbPdF"));
      }
   }

   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("l{\u0001e\r"))) {
         throw new IOException(new StringBuilder().insert(0, spruao.spr_u2156__u201C_/* $VF was: spr⅖“ */("`x^xZa[6EwGwXsAsG6SyG{Tb\u0015")).append(s).toString());
      }

      this.engineInit(abyte);
   }
}
