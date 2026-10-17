package com.spire.presentation.packages;

import java.nio.ByteBuffer;

public class sprzcf {
   private sprgf spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_ = 0;

   public sprzcf(byte[] abyte, sprgf sprgf) {
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = sprgf;
   }

   public byte[] spr_u06E9__u2042_/* $VF was: spr۩⁂ */(int i) {
      ByteBuffer bytebuffer;
      for (ByteBuffer bytebuffer2 = bytebuffer = ByteBuffer.allocate(i); bytebuffer2.hasRemaining(); bytebuffer2 = bytebuffer) {
         ByteBuffer bytebuffer1;
         (bytebuffer1 = ByteBuffer.allocate(this.spr_u201D_.length + 4)).put(this.spr_u201D_);
         bytebuffer1.putInt(this.spr_u2031_);
         byte[] abyte = bytebuffer1.array();
         byte[] abyte2 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         sprzcf sprzcf;
         if (bytebuffer.remaining() < abyte1.length) {
            sprzcf = this;
            bytebuffer.put(abyte1, 0, bytebuffer.remaining());
         } else {
            bytebuffer.put(abyte1);
            sprzcf = this;
         }

         sprzcf.spr_u2031_++;
      }

      return bytebuffer.array();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 1;
      int l1 = 4 << 4 ^ 1;
      int i2 = (3 ^ 5) << 3 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
