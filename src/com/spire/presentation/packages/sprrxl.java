package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprrxl extends OutputStream {
   private sprien spr_u2026_;
   private sprien spr_u203C_;
   private sprien spr_u201D_;
   private OutputStream spr_u2031_;

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2031_.write(abyte);
   }

      public sprrxl(java.io.OutputStream arg0, com.spire.presentation.packages.sprien arg1, com.spire.presentation.packages.sprien arg2, com.spire.presentation.packages.sprien arg3) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u2026_ = arg1;
      this.spr_u201D_ = arg2;
      this.spr_u203C_ = arg3;
      return;
   }


   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.write(i);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.write(abyte, i, j);
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
      this.spr_u203C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2026_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }
}
