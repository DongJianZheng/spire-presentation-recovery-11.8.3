package com.spire.presentation.packages;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

public class sprbdf extends sprggf {
   private final InputStream spr_u2031_;

   @Override
   public byte[] spr_u2523__u222C_/* $VF was: spr┣∬ */(sprjj sprjj, byte[] abyte) {
      byte[] abyte1 = sprohf.spr_u2155__u222C_/* $VF was: spr⅕∬ */(sprjj, this.spr_u2031_);
      return abyte != null ? sprohf.spr_u2545__u222C_/* $VF was: spr╅∬ */(sprjj, abyte, abyte1) : abyte1;
   }

   public sprbdf(InputStream inputstream) {
      this.spr_u2031_ = inputstream;
   }

   public sprbdf(File file1) throws FileNotFoundException {
      if (file1.isDirectory()) {
         throw new IllegalArgumentException(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u000eo\u0002~\u0013r\u0015dGs\biG|\u000bq\bj\u0002y"));
      }

      this.spr_u2031_ = new FileInputStream(file1);
   }
}
