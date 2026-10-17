package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public class sprmnd implements sprlc {
   private ByteArrayOutputStream spr_u2031_ = new ByteArrayOutputStream();

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[] abyte1;
      System.arraycopy(abyte1 = this.spr_u2031_.toByteArray(), 0, abyte, i, abyte1.length);
      this.spr_u2504_/* $VF was: spr┄ */();
      return abyte1.length;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.reset();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.write(abyte, i, j);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2031_.size();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_.write(i);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spremo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bb\n{");
   }
}
