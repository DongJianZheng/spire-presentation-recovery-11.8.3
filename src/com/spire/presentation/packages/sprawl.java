package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

public class sprawl implements sprjj {
   private ByteArrayOutputStream spr_u2031_ ;

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      byte[] abyte = this.spr_u2031_.toByteArray();
      this.spr_u2031_.reset();
      sprwil sprwil;
      (sprwil = new sprwil()).spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      byte[] abyte2 = new byte[sprwil.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprwil.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return abyte1;
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return new sprddm(sprgt.spr_u2020_);
   }


   public sprawl(com.spire.presentation.packages.sprenl arg0) {
      this();
      return;
   }

   private sprawl() {
      super();
      java.io.ByteArrayOutputStream recoveredValue1 = new java.io.ByteArrayOutputStream();
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
