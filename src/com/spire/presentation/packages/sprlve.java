package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprlve extends OutputStream {
   public final sprcoe spr_u201D_;

   private int spr_u2026_;
   private sprpve spr_u203C_;
   private byte[] spr_u2031_;

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_[this.spr_u2026_++] = (byte)i;
      if (this.spr_u2026_ == this.spr_u2031_.length) {
         sprlqe.spr_u2158__u222B_/* $VF was: spr⅘∫ */(this.spr_u203C_, this.spr_u2031_);
         this.spr_u2026_ = 0;
      }
   }

   @Override
   public void close() throws IOException {
      if (this.spr_u2026_ != 0) {
         byte[] abyte1 = new byte[this.spr_u2026_];
         boolean flag = true;
         byte[] abyte = abyte1;
         System.arraycopy(this.spr_u2031_, 0, abyte, 0, this.spr_u2026_);
         sprlqe.spr_u2158__u222B_/* $VF was: spr⅘∫ */(this.spr_u203C_, abyte);
      }

      this.spr_u201D_.spr_u25A8__u222B_/* $VF was: spr▨∫ */();
   }

   

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      int l = j;

      while (l > 0) {
         int k = Math.min(j, this.spr_u2031_.length - this.spr_u2026_);
         System.arraycopy(abyte, i, this.spr_u2031_, this.spr_u2026_, k);
         this.spr_u2026_ += k;
         if (this.spr_u2026_ < this.spr_u2031_.length) {
            return;
         }

         sprlqe.spr_u2158__u222B_/* $VF was: spr⅘∫ */(this.spr_u203C_, this.spr_u2031_);
         this.spr_u2026_ = 0;
         i += k;
         l = j -= k;
      }
   }


   public sprlve(com.spire.presentation.packages.sprcoe arg0, byte[] arg1) {
      this.spr_u201D_ = arg0;
      super();
      this.spr_u2031_ = arg1;
      this.spr_u2026_ = 0;
      com.spire.presentation.packages.sprpve recoveredValue2 = new com.spire.presentation.packages.sprpve((java.io.OutputStream)((((com.spire.presentation.packages.sprate)(arg0)).spr_u2031_)));
      this.spr_u203C_ = recoveredValue2;
      return;
   }
}
