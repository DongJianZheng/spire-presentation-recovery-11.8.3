package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprdwl implements sprsv, sprku {
   private final int spr_u2026_;
   private final sprlem spr_u203C_;
   private static final int spr_u201D_ = 32768;
   private final File spr_u2031_;

   public sprdwl(sprlem sprlem, File file1, int i) {
      this.spr_u203C_ = sprlem;
      this.spr_u2031_ = file1;
      this.spr_u2026_ = i;
   }

   public sprdwl(File file1) {
      this(file1, 32768);
   }

   @Override
   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException, sprlyl {
      FileInputStream fileinputstream = new FileInputStream(this.spr_u2031_);
      sprkqe.spr_u252D__u222C_/* $VF was: spr┭∬ */(fileinputstream, outputstream, this.spr_u2026_);
      fileinputstream.close();
   }

   @Override
   public sprlem spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public Object spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() throws IOException, sprlyl {
      return new BufferedInputStream(new FileInputStream(this.spr_u2031_), this.spr_u2026_);
   }

   public sprdwl(File file1, int i) {
      this(sprgz.spr_u201D_, file1, i);
   }
}
