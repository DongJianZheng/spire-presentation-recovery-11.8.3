package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprzla extends OutputStream {
   private final byte[] spr_u203C_;
   private final OutputStream spr_u201D_;
   private int spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      if (j < this.spr_u203C_.length - this.spr_u2031_) {
         System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u2031_, j);
         this.spr_u2031_ += j;
      } else {
         int k = this.spr_u203C_.length - this.spr_u2031_;
         System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u2031_, k);
         this.spr_u2031_ += k;
         this.flush();
         i += k;

         for (int l = j = j - k; l >= this.spr_u203C_.length; l = j -= this.spr_u203C_.length) {
            this.spr_u201D_.write(abyte, i, this.spr_u203C_.length);
            i += this.spr_u203C_.length;
         }

         if (j > 0) {
            System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u2031_, j);
            this.spr_u2031_ += j;
         }
      }
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u203C_[this.spr_u2031_++] = (byte)i;
      if (this.spr_u2031_ == this.spr_u203C_.length) {
         this.flush();
      }
   }

   public sprzla(OutputStream outputstream) {
      this.spr_u201D_ = outputstream;
      byte[] abyte = new byte[4096];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   @Override
   public void flush() throws IOException {
      this.spr_u201D_.write(this.spr_u203C_, 0, this.spr_u2031_);
      this.spr_u2031_ = 0;
      sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u203C_, (byte)0);
   }

   public sprzla(OutputStream outputstream, int i) {
      this.spr_u201D_ = outputstream;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   @Override
   public void close() throws IOException {
      this.flush();
      this.spr_u201D_.close();
   }
}
