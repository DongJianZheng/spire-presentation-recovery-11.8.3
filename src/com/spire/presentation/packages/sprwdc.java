package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public class sprwdc extends sprysb {
   private byte[] spr_u201D_;
   private int spr_u2031_ = 128;

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (algorithmparameterspec instanceof IvParameterSpec) {
         this.spr_u201D_ = ((IvParameterSpec)algorithmparameterspec).getIV();
      } else {
         throw new InvalidParameterSpecException(
            spryae.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00104\t#+#4'-'+\u0011)':b+'(700<&y66b0,060#5+*'y#y\u0001\u0018\u0011\rwy2808/<6<0*b8.>-++-*4b)#+#4'-'+1y-;(<!-")
         );
      }
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == IvParameterSpec.class) {
         return new IvParameterSpec(this.spr_u201D_);
      } else {
         throw new InvalidParameterSpecException(
            sprdaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("kXuXqAp\u0016nWlWsSjSl\u0016mF{U>F\u007fEmSz\u0016jY>u_eJ\u0003>F\u007fD\u007f[{B{Dm\u0016qTtS}B0")
         );
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         sprtfe sprtfex;
         sprtfe sprtfex__local38_17 = sprtfex = sprtfe.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprgle(abyte).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
         this.spr_u2031_ = sprtfex__local38_17.spr_u2513__u21C7_/* $VF was: spr┓⇇ */();
         this.spr_u201D_ = sprtfex__local38_17.spr_u252A_/* $VF was: spr┪ */();
      } else if (s.equals(spryae.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0003\u000e"))) {
         this.engineInit(abyte);
      } else {
         throw new IOException(sprdaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("KXuXqAp\u0016nWlWsSjSlE>PqDsWj\u0016wX>\u007fH\u0016nWlWsSjSlE>Y|\\{Uj"));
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
   public byte[] engineGetEncoded(String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         return new sprtfe(this.engineGetEncoded(), this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
      } else {
         return s.equals(spryae.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0003\u000e")) ? this.engineGetEncoded() : null;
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
   public String engineToString() {
      return sprdaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("u_eJ\u0003>f\u007fD\u007f[{B{Dm");
   }
}
