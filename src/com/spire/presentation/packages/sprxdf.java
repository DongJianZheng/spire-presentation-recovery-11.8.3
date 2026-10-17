package com.spire.presentation.packages;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class sprxdf extends sprggf {
   private final File spr_u2031_;

   public sprxdf(File file1) throws FileNotFoundException {
      if (file1.isDirectory()) {
         throw new IllegalArgumentException(sprjhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("H`^lO}C{U)BfX)Me@f[lH)Mz\fL~Zj`@lhhXh"));
      }

      if (!file1.exists()) {
         throw new FileNotFoundException(
            new StringBuilder().insert(0, file1.getAbsolutePath()).append(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017BXCD\u0006YIC\u0006R^^UC")).toString()
         );
      }

      if (!file1.canRead()) {
         throw new FileNotFoundException(
            new StringBuilder().insert(0, file1.getAbsolutePath()).append(sprjhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f`_)BfX)^lMmMk@l")).toString()
         );
      }

      this.spr_u2031_ = file1;
   }

   @Override
   public byte[] spr_u2523__u222C_/* $VF was: spr┣∬ */(sprjj sprjj, byte[] abyte) {
      try {
         FileInputStream fileinputstream = new FileInputStream(this.spr_u2031_);
         byte[] abyte1 = sprohf.spr_u2155__u222C_/* $VF was: spr⅕∬ */(sprjj, fileinputstream);
         fileinputstream.close();
         return abyte != null ? sprohf.spr_u2545__u222C_/* $VF was: spr╅∬ */(sprjj, abyte, abyte1) : abyte1;
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("SYGUJR\u0006CI\u0017VEITCDU\u0017")).append(this.spr_u2031_.getAbsolutePath()).toString()
         );
      }
   }
}
