package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprmzd implements sprql, sprvi {
   private final File spr_u2026_;
   private static final int spr_u203C_ = 32768;
   private final byte[] spr_u201D_;
   private final sprtzd spr_u2031_;

   @Override
   public Object spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public sprtzd spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2031_;
   }

   public sprmzd(File file1) {
      this(file1, 32768);
   }

   public sprmzd(File file1, int i) {
      this(new sprtzd(sprgl.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */()), file1, i);
   }

   @Override
   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() throws IOException, sprlqd {
      return new BufferedInputStream(new FileInputStream(this.spr_u2026_), 32768);
   }

   @Override
   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException, sprlqd {
      FileInputStream fileinputstream;
      FileInputStream fileinputstream1 = fileinputstream = new FileInputStream(this.spr_u2026_);

      int i;
      while ((i = fileinputstream1.read(this.spr_u201D_, 0, this.spr_u201D_.length)) > 0) {
         fileinputstream1 = fileinputstream;
         outputstream.write(this.spr_u201D_, 0, i);
      }

      fileinputstream.close();
   }

   public sprmzd(sprtzd sprtzd, File file1, int i) {
      this.spr_u2031_ = sprtzd;
      this.spr_u2026_ = file1;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }
}
