package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public class sprncc extends sprysb {
   private byte[] spr_u2031_;

   @Override
   public String engineToString() {
      return sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007s\u000bvng/E/Z+C+E=");
   }

   @Override
   public byte[] engineGetEncoded() throws IOException {
      return this.engineGetEncoded("ASN.1");
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == IvParameterSpec.class) {
         return new IvParameterSpec(this.spr_u2031_);
      } else {
         throw new InvalidParameterSpecException(
            sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001c}\u0002}\u0006d\u00073\u0019r\u001br\u0004v\u001dv\u001b3\u001ac\fpIc\b`\u001av\r3\u001d|IZ?3\u0019r\u001br\u0004v\u001dv\u001b`I|\u000by\fp\u001d="
            )
         );
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (s.equals(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cv\u0019"))) {
         this.engineInit(abyte);
      } else if (s.equals("ASN.1")) {
         sprgle sprgle = new sprgle(abyte);
         sprybe sprybe = new sprybe((sprbne)sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
         this.engineInit(sprybe.spr_u252A_/* $VF was: spr┪ */());
      } else {
         throw new IOException(
            sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0007x\u0007|\u001e}Ic\ba\b~\fg\fa\u001a3\u000f|\u001b~\bgIz\u00073 EIc\ba\b~\fg\fa\u001a3\u0006q\u0003v\ng")
         );
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         return new sprybe(this.engineGetEncoded(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cv\u0019"))).spr_u2018_/* $VF was: spr‘ */();
      } else if (s.equals(sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("A(D"))) {
         byte[] abyte1 = new byte[this.spr_u2031_.length];
         boolean flag = true;
         byte[] abyte = abyte1;
         System.arraycopy(this.spr_u2031_, 0, abyte, 0, this.spr_u2031_.length);
         return abyte;
      } else {
         return null;
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof IvParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "~8g/E/Z+C+E\u001dG+TnE+F;^<R*\u0017:Xn^ ^:^/['D+\u0017/\u0017\u0007anG/E/Z+C+E=\u0017/[)X<^:_#\u0017>V<V#R:R<DnX,]+T:"
            )
         );
      }

      this.spr_u2031_ = ((IvParameterSpec)algorithmparameterspec).getIV();
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
   }
}
