package com.spire.presentation.packages;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public class sprefga {
   public char[] spr_u203C_;
   public int spr_u201D_;
   public Charset spr_u2031_ = null;

   public sprefga(char[] achar) throws sprrofa {
      this.spr_u203C_ = null;
      this.spr_u201D_ = 1;
      this.spr_u203C_ = achar;
   }

   public String spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      if (this.spr_u2031_ != null) {
         return this.spr_u2031_.decode(ByteBuffer.wrap(abyte, 0, abyte.length)).toString();
      }

      char[] achar1 = new char[abyte.length];
      char c0 = '\u0001';
      char[] achar = achar1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         c0 = this.spr_u203C_[0xFF & abyte[i]];
         i++;
         achar[k] = c0;
      }

      return new String(achar);
   }

   public sprefga(Charset charset) throws sprrofa {
      this.spr_u203C_ = null;
      this.spr_u201D_ = 1;
      this.spr_u2031_ = charset;
   }
}
