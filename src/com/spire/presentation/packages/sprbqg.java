package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprbqg extends OutputStream {
   private final byte[] spr_u203C_;
   private final OutputStream spr_u201D_;
   public int spr_u2031_ = 0;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      if (j >= this.spr_u203C_.length) {
         this.spr_u201D_.write(this.spr_u203C_, 0, this.spr_u2031_);
         this.spr_u2031_ = this.spr_u203C_.length;
         System.arraycopy(abyte, i + j - this.spr_u203C_.length, this.spr_u203C_, 0, this.spr_u203C_.length);
         this.spr_u201D_.write(abyte, i, j - this.spr_u203C_.length);
      } else {
         int k;
         for (int l = k = 0; l != j; l = k) {
            int i1 = i + k;
            k++;
            this.write(abyte[i1]);
         }
      }
   }

   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public sprbqg(OutputStream outputstream, int i) {
      this.spr_u201D_ = outputstream;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   @Override
   public void write(int i) throws IOException {
      if (this.spr_u2031_ == this.spr_u203C_.length) {
         byte b0 = this.spr_u203C_[0];
         System.arraycopy(this.spr_u203C_, 1, this.spr_u203C_, 0, this.spr_u203C_.length - 1);
         this.spr_u203C_[this.spr_u203C_.length - 1] = (byte)i;
         this.spr_u201D_.write(b0);
      } else {
         this.spr_u203C_[this.spr_u2031_++] = (byte)i;
      }
   }
}
