package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;

public class sprvxl extends OutputStream {
   public final sprfwl spr_u2031_;

   private sprien spr_u201C_;
   private sprien spr_u2018_;
   private OutputStream spr_u2020_;
   private final OutputStream spr_u2026_;
   private final sprmh spr_u203C_;
   private sprien spr_u201D_;

      public sprvxl(com.spire.presentation.packages.sprfwl arg0, com.spire.presentation.packages.sprmh arg1, java.io.OutputStream arg2, com.spire.presentation.packages.sprien arg3, com.spire.presentation.packages.sprien arg4, com.spire.presentation.packages.sprien arg5) {
      this.spr_u2031_ = arg0;
      super();
      this.spr_u203C_ = arg1;
      this.spr_u2020_ = arg2;
      java.io.OutputStream recoveredValue0 = ((com.spire.presentation.packages.sprmh)(arg1)).spr_u2440_((java.io.OutputStream)(arg2));
      this.spr_u2026_ = recoveredValue0;
      this.spr_u2018_ = arg3;
      this.spr_u201C_ = arg4;
      this.spr_u201D_ = arg5;
      return;
   }


   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2026_.write(abyte);
   }

   @Override
   public void close() throws IOException {
      this.spr_u2026_.close();
      if (this.spr_u203C_ instanceof sprpw) {
         this.spr_u2020_.write(((sprpw)this.spr_u203C_).spr_uFE34__u2013_/* $VF was: spr︴– */());
         this.spr_u2020_.close();
      }

      this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      if (this.spr_u2031_.spr_u00AE_ != null) {
         sprjpm sprjpm = this.spr_u2031_.spr_u00AE_.spr_u2242_/* $VF was: spr≂ */(Collections.EMPTY_MAP);
         sprufn sprufn = new sprufn(sprjpm.spr_u251F__u21C7_/* $VF was: spr┟⇇ */());
         this.spr_u201C_.spr_u258D__u2502_/* $VF was: spr▍│ */(new sprycn(false, 1, sprufn));
      }

      this.spr_u201C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2018_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2026_.write(abyte, i, j);
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2026_.write(i);
   }
}
