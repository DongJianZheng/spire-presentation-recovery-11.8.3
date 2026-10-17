package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public class sprdni extends sprpfi {
   private byte[] spr_u201D_;
   private int spr_u2031_ = 128;

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (algorithmparameterspec instanceof IvParameterSpec) {
         this.spr_u201D_ = ((IvParameterSpec)algorithmparameterspec).getIV();
      } else {
         throw new InvalidParameterSpecException(
            sprtwg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ")\u00100\u0007\u0012\u0007\r\u0003\u0014\u0003\u00125\u0010\u0003\u0003F\u0012\u0003\u0011\u0013\t\u0014\u0005\u0002@\u0012\u000fF\t\b\t\u0012\t\u0007\f\u000f\u0013\u0003@\u0007@%!54S@\u0016\u0001\u0014\u0001\u000b\u0005\u0012\u0005\u0014\u0013F\u0001\n\u0007\t\u0012\u000f\u0014\u000e\rF\u0010\u0007\u0012\u0007\r\u0003\u0014\u0003\u0012\u0015@\t\u0002\f\u0005\u0005\u0014"
            )
         );
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u201D_, 0, this.spr_u201D_.length);
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != IvParameterSpec.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(
            sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=\u001a#\u001a'\u0003&T8\u0015:\u0015%\u0011<\u0011:T;\u0004-\u0017h\u0004)\u0007;\u0011,T<\u001bh7\t'\u001cAh\u0004)\u0006)\u0019-\u0000-\u0006;T'\u0016\"\u0011+\u0000f"
            )
         );
      } else {
         return new IvParameterSpec(this.spr_u201D_);
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         return new sprqmm(this.engineGetEncoded(), this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
      } else {
         return s.equals(sprtwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("2'7")) ? this.engineGetEncoded() : null;
      }
   }

   @Override
   public byte[] engineGetEncoded() {
      byte[] abyte1 = new byte[this.spr_u201D_.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u201D_, 0, abyte, 0, this.spr_u201D_.length);
      return abyte;
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         sprqmm sprqmmx;
         sprqmm sprqmmx__local68_17 = sprqmmx = sprqmm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprrzm(abyte).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
         this.spr_u2031_ = sprqmmx__local68_17.spr_u2513__u21C7_/* $VF was: spr┓⇇ */();
         this.spr_u201D_ = sprqmmx__local68_17.spr_u252A_/* $VF was: spr┪ */();
      } else if (s.equals(sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a5\u001f"))) {
         this.engineInit(abyte);
      } else {
         throw new IOException(
            sprtwg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5\b\u000b\b\u000f\u0011\u000eF\u0010\u0007\u0012\u0007\r\u0003\u0014\u0003\u0012\u0015@\u0000\u000f\u0014\r\u0007\u0014F\t\b@/6F\u0010\u0007\u0012\u0007\r\u0003\u0014\u0003\u0012\u0015@\t\u0002\f\u0005\u0005\u0014"
            )
         );
      }
   }

   @Override
   public String engineToString() {
      return sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\t'\u001cAh$)\u0006)\u0019-\u0000-\u0006;");
   }
}
