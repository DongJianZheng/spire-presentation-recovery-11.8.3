package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.PBEParameterSpec;

public class sprbmi extends sprpfi {
   public sprinm spr_u2031_;

   @Override
   public byte[] engineGetEncoded(String s) {
      return this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) ? this.engineGetEncoded() : null;
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      this.spr_u2031_ = sprinm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != PBEParameterSpec.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("XmFmBtC#]b_b@fYf_#^sH`\rsLp^fI#Yl\rSoHiE\u001c#}Ah#]b_b@fYf_p\rlOiH`Y-"));
      } else {
         return new PBEParameterSpec(this.spr_u2031_.spr_u2501__u2031_/* $VF was: spr━‱ */(), this.spr_u2031_.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue());
      }
   }

   @Override
   public byte[] engineGetEncoded() {
      try {
         return this.spr_u2031_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(
            new StringBuilder().insert(0, sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001fu\u001fj\u0003;P")).append(ioexception.toString()).toString()
         );
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof PBEParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("SoF}b_b@fYf_P]fN#_f\\vDqHg\rwB#DmDwDbAj^f\rb\rSoHiE\u001c#}Ah#]b_b@fYf_p\rbAdBqDwEn\rsLqLnHwHq^#BaGfNw")
         );
      }

      PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
      this.spr_u2031_ = new sprinm(pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         this.engineInit(abyte);
      } else {
         throw new IOException(
            sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "%t\u001bt\u001fm\u001e:\u0000{\u0002{\u001d\u007f\u0004\u007f\u0002iP|\u001fh\u001d{\u0004:\u0019tPJ2Q4\\B:\u0000{\u0002{\u001d\u007f\u0004\u007f\u0002iPu\u0012p\u0015y\u0004"
            )
         );
      }
   }

   @Override
   public String engineToString() {
      return sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("SoHiE\u001c#}b_b@fYf_p");
   }
}
