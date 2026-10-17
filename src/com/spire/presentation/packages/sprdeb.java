package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprdeb extends OutputStream {
   public final sprjfb spr_u201D_;

   private sprlc spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public sprdeb(sprjfb sprjfb, sprlc sprlc) {
      this.spr_u201D_ = sprjfb;
      this.spr_u2031_ = sprlc;
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
   }

   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return abyte;
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }
}
