package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class sprhxg extends InputStream {
   public InputStream spr_u2026_;
   public int spr_u203C_;
   public int[] spr_u201D_;
   public byte[] spr_u2031_;

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.spr_u2026_.read()) >= 0) {
         int j = this.spr_u201D_[this.spr_u203C_];
         this.spr_u201D_[this.spr_u203C_] = i;
         this.spr_u203C_ = (this.spr_u203C_ + 1) % this.spr_u201D_.length;
         return j;
      } else {
         return -1;
      }
   }

   @Override
   public int read(byte[] abyte) throws IOException {
      return this.read(abyte, 0, abyte.length);
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if ((i | j | i + j | abyte.length - (i + j)) < 0) {
         throw new IndexOutOfBoundsException();
      }

      if (j == 0) {
         return 0;
      }

      int k = Math.min(this.spr_u2031_.length, j);
      int l;
      if ((l = this.spr_u2026_.read(this.spr_u2031_, 0, k)) < 0) {
         return -1;
      }

      int i1 = Math.min(l, this.spr_u201D_.length);

      int j1;
      for (int j2 = j1 = 0; j2 < i1; j2 = j1) {
         int k2 = i + j1;
         byte b0 = (byte)this.spr_u201D_[(this.spr_u203C_ + j1) % this.spr_u201D_.length];
         j1++;
         abyte[k2] = b0;
      }

      int k1 = j1 = l - i1;

      for (int l1 = k1; l1 < l; l1 = k1) {
         this.spr_u201D_[this.spr_u203C_] = this.spr_u2031_[k1] & 255;
         int i2 = this.spr_u203C_ + 1;
         k1++;
         this.spr_u203C_ = i2 % this.spr_u201D_.length;
      }

      if (j1 != 0) {
         System.arraycopy(this.spr_u2031_, 0, abyte, i + i1, j1);
      }

      return l;
   }

   public sprhxg(InputStream inputstream) throws IOException {
      super();
      int j = 0;
      int[] aint = new int[22];
      boolean flag1 = true;
      this.spr_u201D_ = aint;
      byte[] abyte = new byte[8192];
      boolean flag = true;
      this.spr_u2031_ = abyte;

      for (int i = 0; j != this.spr_u201D_.length; j = ++i) {
         if ((this.spr_u201D_[i] = inputstream.read()) < 0) {
            throw new EOFException();
         }
      }

      this.spr_u203C_ = 0;
      this.spr_u2026_ = inputstream;
   }

   public int[] spr_u2155__u232C_/* $VF was: spr⅕⌬ */() {
      int[] aint1 = new int[this.spr_u201D_.length];
      int k1 = 1;
      int[] aint = aint1;
      int i = 0;

      int j;
      for (int k = j = this.spr_u203C_; k != this.spr_u201D_.length; k = j) {
         int j1 = i++;
         k1 = this.spr_u201D_[j];
         j++;
         aint[j1] = k1;
      }

      for (int l = j = 0; l != this.spr_u203C_; l = j) {
         int i1 = i++;
         k1 = this.spr_u201D_[j];
         j++;
         aint[i1] = k1;
      }

      return aint;
   }
}
