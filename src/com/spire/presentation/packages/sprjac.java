package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.PBEParameterSpec;

public class sprjac extends sprysb {
   public sprfbe spr_u2031_;

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof PBEParameterSpec)) {
         throw new InvalidParameterSpecException(
            spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "['N5j\u0017j\bn\u0011n\u0017X\u0015n\u0006+\u0017n\u0014~\fy\u0000oE\u007f\n+\fe\f\u007f\fj\tb\u0016nEjE[.H6:W+5I +\u0015j\u0017j\bn\u0011n\u0017xEj\tl\ny\f\u007f\rfE{\u0004y\u0004f\u0000\u007f\u0000y\u0016+\ni\u000fn\u0006\u007f"
            )
         );
      }

      PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
      this.spr_u2031_ = new sprfbe(pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
   }

   @Override
   public String engineToString() {
      return sprizd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007v\u0014nf\u000fwm\u0015xwm6O6P2I2O$");
   }

   @Override
   public byte[] engineGetEncoded() {
      try {
         return this.spr_u2031_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(new StringBuilder().insert(0, spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("*d\nd\u0015xD+")).append(ioexception.toString()).toString());
      }
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == PBEParameterSpec.class) {
         return new PBEParameterSpec(this.spr_u2031_.spr_u252A_/* $VF was: spr┪ */(), this.spr_u2031_.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
      } else {
         throw new InvalidParameterSpecException(
            sprizd.spr_u2156__u201C_/* $VF was: spr⅖“ */("H9V9R SwM6O6P2I2OwN'X4\u001d'\\$N2YwI8\u001d\u0007v\u0014nf\u000fwm\u0015xwM6O6P2I2O$\u001d8_=X4Iy")
         );
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      this.spr_u2031_ = sprfbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         this.engineInit(abyte);
      } else {
         throw new IOException(
            spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "^\u000b`\u000bd\u0012eE{\u0004y\u0004f\u0000\u007f\u0000y\u0016+\u0003d\u0017f\u0004\u007fEb\u000b+5@&XT9E['NE{\u0004y\u0004f\u0000\u007f\u0000y\u0016+\ni\u000fn\u0006\u007f"
            )
         );
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) ? this.engineGetEncoded() : null;
   }
}
