package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.PBEParameterSpec;

public class sprqri extends sprpfi {
   public sprqrm spr_u2031_;

   @Override
   public byte[] engineGetEncoded(String s) {
      return this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) ? this.engineGetEncoded() : null;
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof PBEParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0014\u000e\u0001\u001c%>%!!8!>\u0017<!/d>!=1%6) l0#d%*%0%% -?!l%l\u0014\u0007\u0007\u001fu~d\u001c\u0006\td<%>%!!8!>7l% ##6%0$)l4-6-))0)6?d#&&!/0"
            )
         );
      }

      PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
      this.spr_u2031_ = new sprqrm(pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != PBEParameterSpec.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(
            sprlui.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u00191\u00071\u0003(\u0002\u007f\u001c>\u001e>\u0001:\u0018:\u001e\u007f\u001f/\t<L/\r,\u001f:\b\u007f\u00180L\u000f'\u001c?n^\u007f<\u001d)\u007f\u001c>\u001e>\u0001:\u0018:\u001e,L0\u000e5\t<\u0018q"
            )
         );
      } else {
         return new PBEParameterSpec(this.spr_u2031_.spr_u252A_/* $VF was: spr┪ */(), this.spr_u2031_.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
      }
   }

   @Override
   public byte[] engineGetEncoded() {
      try {
         return this.spr_u2031_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(new StringBuilder().insert(0, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003+#+<7md")).append(ioexception.toString()).toString());
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         this.engineInit(abyte);
      } else {
         throw new IOException(
            sprlui.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\n\u00024\u00020\u001b1L/\r-\r2\t+\t-\u001f\u007f\n0\u001e2\r+L6\u0002\u007f<\u0014/\f]mL\u000f.\u001aL/\r-\r2\t+\t-\u001f\u007f\u0003=\u0006:\u000f+"
            )
         );
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      this.spr_u2031_ = sprqrm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
   }

   @Override
   public String engineToString() {
      return sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0007\u0007\u001fu~d\u001c\u0006\td\u001c%>%!!8!>7");
   }
}
