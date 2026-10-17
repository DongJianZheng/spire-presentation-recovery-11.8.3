package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.PBEParameterSpec;

public class sprpzb extends sprysb {
   public sprkee spr_u2031_;

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         this.engineInit(abyte);
      } else {
         throw new IOException(
            spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "^\u000b`\u000bd\u0012eE{\u0004y\u0004f\u0000\u007f\u0000y\u0016+\u0003d\u0017f\u0004\u007fEb\u000b+5I.O#9E{\u0004y\u0004f\u0000\u007f\u0000y\u0016+\ni\u000fn\u0006\u007f"
            )
         );
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) ? this.engineGetEncoded() : null;
   }

   @Override
   public byte[] engineGetEncoded() {
      try {
         return this.spr_u2031_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(new StringBuilder().insert(0, sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("RZrZmF<\u0015")).append(ioexception.toString()).toString());
      }
   }

   @Override
   public String engineToString() {
      return spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("['@!MW+5j\u0017j\bn\u0011n\u0017x");
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == PBEParameterSpec.class) {
         return new PBEParameterSpec(this.spr_u2031_.spr_u2501__u2031_/* $VF was: spr━‱ */(), this.spr_u2031_.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue());
      } else {
         throw new InvalidParameterSpecException(
            sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h[v[rBs\u0015mToTpPiPo\u0015nExV=E|FnPy\u0015iZ=e_~Ys/\u0015MwX\u0015mToTpPiPoF=Z\u007f_xVi\u001b")
         );
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof PBEParameterSpec)) {
         throw new InvalidParameterSpecException(
            spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "['N5j\u0017j\bn\u0011n\u0017X\u0015n\u0006+\u0017n\u0014~\fy\u0000oE\u007f\n+\fe\f\u007f\fj\tb\u0016nEjE['@!MW+5I +\u0015j\u0017j\bn\u0011n\u0017xEj\tl\ny\f\u007f\rfE{\u0004y\u0004f\u0000\u007f\u0000y\u0016+\ni\u000fn\u0006\u007f"
            )
         );
      }

      PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
      this.spr_u2031_ = new sprkee(pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      this.spr_u2031_ = sprkee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
   }
}
