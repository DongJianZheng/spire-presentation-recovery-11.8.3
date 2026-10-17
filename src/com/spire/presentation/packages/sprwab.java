package com.spire.presentation.packages;

import java.nio.ByteBuffer;

public class sprwab {
   private int spr_u203C_ = 0;
   private byte[] spr_u201D_;
   private sprlc spr_u2031_;

   public byte[] spr_u06E9__u2042_/* $VF was: spr۩⁂ */(int i) {
      ByteBuffer bytebuffer;
      for (ByteBuffer bytebuffer2 = bytebuffer = ByteBuffer.allocate(i); bytebuffer2.hasRemaining(); bytebuffer2 = bytebuffer) {
         ByteBuffer bytebuffer1;
         (bytebuffer1 = ByteBuffer.allocate(this.spr_u201D_.length + 4)).put(this.spr_u201D_);
         bytebuffer1.putInt(this.spr_u203C_);
         byte[] abyte = bytebuffer1.array();
         byte[] abyte2 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         sprwab sprwab;
         if (bytebuffer.remaining() < abyte1.length) {
            sprwab = this;
            bytebuffer.put(abyte1, 0, bytebuffer.remaining());
         } else {
            bytebuffer.put(abyte1);
            sprwab = this;
         }

         sprwab.spr_u203C_++;
      }

      return bytebuffer.array();
   }

   public sprwab(byte[] abyte, sprlc sprlc) {
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = sprlc;
   }
}
