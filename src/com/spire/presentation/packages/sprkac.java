package com.spire.presentation.packages;

import java.security.MessageDigest;

public class sprkac extends MessageDigest {
   public sprlc spr_u2031_;

   public sprkac(sprlc sprlc) {
      super(sprlc.spr_u2589_/* $VF was: spr▉ */());
      this.spr_u2031_ = sprlc;
   }

   @Override
   public void engineReset() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void engineUpdate(byte i) {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public byte[] engineDigest() {
      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return abyte;
   }
}
