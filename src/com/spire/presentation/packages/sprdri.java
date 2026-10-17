package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.PBEParameterSpec;

public class sprdri extends sprpfi {
   public spryrm spr_u2031_;

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      this.spr_u2031_ = spryrm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
   }

   @Override
   public byte[] engineGetEncoded() {
      try {
         return this.spr_u2031_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(
            new StringBuilder().insert(0, spradda.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0019c\u0019|\u0005-V")).append(ioexception.toString()).toString()
         );
      }
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != PBEParameterSpec.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(
            sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               " Z>Z:C;\u0014%U'U8Q!Q'\u0014&D0WuD4G&Q1\u0014![ud\u0017\u007f\u0011rg\u0014\u0005v\u0010\u0014%U'U8Q!Q'Gu[7^0W!\u001a"
            )
         );
      } else {
         return new PBEParameterSpec(this.spr_u2031_.spr_u2501__u2031_/* $VF was: spr━‱ */(), this.spr_u2031_.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue());
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         this.engineInit(abyte);
      } else {
         throw new IOException(
            spradda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "#b\u001db\u0019{\u0018,\u0006m\u0004m\u001bi\u0002i\u0004\u007fVj\u0019~\u001bm\u0002,\u001fbV\\4G2JD,\u0006m\u0004m\u001bi\u0002i\u0004\u007fVc\u0014f\u0013o\u0002"
            )
         );
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) ? this.engineGetEncoded() : null;
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof PBEParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "d\u0017q\u0005U'U8Q!Q'g%Q6\u0014'Q$A<F0Pu@:\u0014<Z<@<U9]&QuUud\u0017\u007f\u0011rg\u0014\u0005v\u0010\u0014%U'U8Q!Q'GuU9S:F<@=YuD4F4Y0@0F&\u0014:V?Q6@"
            )
         );
      }

      PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
      this.spr_u2031_ = new spryrm(pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
   }

   @Override
   public String engineToString() {
      return spradda.spr_u2156__u201C_/* $VF was: spr⅖“ */("&N=H0>V\\\u0017~\u0017a\u0013x\u0013~\u0005");
   }
}
