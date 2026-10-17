package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprlpe extends spruse {
   private final ByteArrayOutputStream spr_u2031_ = new ByteArrayOutputStream();

   public sprlpe(OutputStream outputstream) throws IOException {
      super(outputstream);
   }

   @Override
   public OutputStream spr_u2578__u21C6_/* $VF was: spr╸⇆ */() {
      return this.spr_u2031_;
   }

   public void spr_u2585__u21C6_/* $VF was: spr▅⇆ */(spra spra) throws IOException {
      spra.spr_u201C_/* $VF was: spr“ */().spr_u2588__u201D_/* $VF was: spr█” */(new sprpve(this.spr_u2031_));
   }

   public sprlpe(OutputStream outputstream, int i, boolean j) throws IOException {
      super(outputstream, i, (boolean)j);
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      this.spr_u215F__u222B_/* $VF was: spr⅟∫ */(48, this.spr_u2031_.toByteArray());
   }
}
