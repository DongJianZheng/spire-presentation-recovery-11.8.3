package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprhpd extends OutputStream {
   public final sprmxd spr_u203C_;

   private sprhoe spr_u2020_;
   private sprhoe spr_u2026_;
   private sprhoe spr_u201D_;
   private OutputStream spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.write(abyte, i, j);
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.write(i);
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
      this.spr_u2020_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2026_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2031_.write(abyte);
   }

      public sprhpd(com.spire.presentation.packages.sprmxd arg0, java.io.OutputStream arg1, com.spire.presentation.packages.sprhoe arg2, com.spire.presentation.packages.sprhoe arg3, com.spire.presentation.packages.sprhoe arg4) {
      this.spr_u203C_ = arg0;
      super();
      this.spr_u2031_ = arg1;
      this.spr_u2026_ = arg2;
      this.spr_u201D_ = arg3;
      this.spr_u2020_ = arg4;
      return;
   }

}
