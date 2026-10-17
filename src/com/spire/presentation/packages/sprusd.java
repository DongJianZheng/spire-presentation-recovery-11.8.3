package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;

public class sprusd extends OutputStream {
   public final sprovd spr_u2020_;

   private sprhoe spr_u2026_;
   private sprhoe spr_u203C_;
   private OutputStream spr_u201D_;
   private sprhoe spr_u2031_;

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u201D_.write(abyte);
   }

      public sprusd(com.spire.presentation.packages.sprovd arg0, java.io.OutputStream arg1, com.spire.presentation.packages.sprhoe arg2, com.spire.presentation.packages.sprhoe arg3, com.spire.presentation.packages.sprhoe arg4) {
      this.spr_u2020_ = arg0;
      super();
      this.spr_u201D_ = arg1;
      this.spr_u203C_ = arg2;
      this.spr_u2031_ = arg3;
      this.spr_u2026_ = arg4;
      return;
   }


   @Override
   public void close() throws IOException {
      this.spr_u201D_.close();
      this.spr_u2026_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      if (this.spr_u2020_.spr_u00AC_ != null) {
         sprvte sprvte = this.spr_u2020_.spr_u00AC_.spr_u2242_/* $VF was: spr≂ */(new HashMap());
         sprgve sprgve = new sprgve(sprvte.spr_u251F__u21C7_/* $VF was: spr┟⇇ */());
         this.spr_u2031_.spr_u2585__u21C6_/* $VF was: spr▅⇆ */(new sprhse(false, 1, sprgve));
      }

      this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u203C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u201D_.write(i);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u201D_.write(abyte, i, j);
   }
}
