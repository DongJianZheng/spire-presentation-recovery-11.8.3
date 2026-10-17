package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;

public class sprdwc extends SecureRandom {
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   public boolean spr_u251A__uFE34_/* $VF was: spr┚︴ */() {
      return this.spr_u203C_ == this.spr_u201D_.length;
   }

   @Override
   public long nextLong() {
      long i = 0L;
      return (i = 0L | (long)this.spr_u2531__uFE34_/* $VF was: spr┱︴ */() << 56)
         | (long)this.spr_u2531__uFE34_/* $VF was: spr┱︴ */() << 48
         | (long)this.spr_u2531__uFE34_/* $VF was: spr┱︴ */() << 40
         | (long)this.spr_u2531__uFE34_/* $VF was: spr┱︴ */() << 32
         | (long)this.spr_u2531__uFE34_/* $VF was: spr┱︴ */() << 24
         | (long)this.spr_u2531__uFE34_/* $VF was: spr┱︴ */() << 16
         | (long)this.spr_u2531__uFE34_/* $VF was: spr┱︴ */() << 8
         | this.spr_u2531__uFE34_/* $VF was: spr┱︴ */();
   }

   public sprdwc(byte[][] abyte) {
      this(false, abyte);
   }

   public sprdwc(boolean i, byte[] abyte) {
this((boolean)i, new byte[][]{abyte});
   }

   @Override
   public int nextInt() {
      int i = 0;
      i = (i = 0 | this.spr_u2531__uFE34_/* $VF was: spr┱︴ */() << 24) | this.spr_u2531__uFE34_/* $VF was: spr┱︴ */() << 16;
      sprdwc sprdwc;
      if (this.spr_u2031_ == 2) {
         sprdwc = this;
         this.spr_u2031_--;
      } else {
         i |= this.spr_u2531__uFE34_/* $VF was: spr┱︴ */() << 8;
         sprdwc = this;
      }

      if (sprdwc.spr_u2031_ == 1) {
         this.spr_u2031_--;
         return i;
      } else {
         return i | this.spr_u2531__uFE34_/* $VF was: spr┱︴ */();
      }
   }

   public sprdwc(byte[] abyte) {
this(false, new byte[][]{abyte});
   }

   public sprdwc(boolean i, byte[][] abyte) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      int j;
      for (int k = j = 0; k != abyte.length; k = ++j) {
         try {
            bytearrayoutputstream.write(abyte[j]);
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(sprytp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eQ\u0013\u0017\t\u0010\u000eQ\u000bU]F\u001c\\\bU]Q\u000fB\u001cIS"));
         }
      }

      this.spr_u201D_ = bytearrayoutputstream.toByteArray();
      if (i) {
         this.spr_u2031_ = this.spr_u201D_.length % 4;
      }
   }

   @Override
   public void nextBytes(byte[] abyte) {
      System.arraycopy(this.spr_u201D_, this.spr_u203C_, abyte, 0, abyte.length);
      this.spr_u203C_ += abyte.length;
   }

   @Override
   public byte[] generateSeed(int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.nextBytes(abyte);
      return abyte;
   }

   private int spr_u2531__uFE34_() {
      return this.spr_u201D_[this.spr_u203C_++] & 255;
   }
}
