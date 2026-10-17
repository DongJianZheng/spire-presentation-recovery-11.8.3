package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class sprozm extends sprazm {
   private boolean spr_u2026_;
   private int spr_u203C_;
   private boolean spr_u201D_ = false;
   private int spr_u2031_;

   public sprozm(InputStream inputstream, int i) throws IOException {
      super(inputstream, i);
      this.spr_u2026_ = true;
      this.spr_u2031_ = inputstream.read();
      this.spr_u203C_ = inputstream.read();
      if (this.spr_u203C_ < 0) {
         throw new EOFException();
      }

      this.spr_u3020__u21C6_/* $VF was: spr〠⇆ */();
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u3020__u21C6_/* $VF was: spr〠⇆ */()) {
         return -1;
      }

      int i;
      if ((i = super.spr_u201D_.read()) < 0) {
         throw new EOFException();
      }

      int j = this.spr_u2031_;
      this.spr_u2031_ = this.spr_u203C_;
      this.spr_u203C_ = i;
      return j;
   }

   public void spr_u00AC__u222C_/* $VF was: spr¬∬ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
      this.spr_u3020__u21C6_/* $VF was: spr〠⇆ */();
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u2026_ || j < 3) {
         return super.read(abyte, i, j);
      } else if (this.spr_u201D_) {
         return -1;
      } else {
         int k;
         if ((k = super.spr_u201D_.read(abyte, i + 2, j - 2)) < 0) {
            throw new EOFException();
         } else {
            abyte[i] = (byte)this.spr_u2031_;
            abyte[i + 1] = (byte)this.spr_u203C_;
            this.spr_u2031_ = super.spr_u201D_.read();
            this.spr_u203C_ = super.spr_u201D_.read();
            if (this.spr_u203C_ < 0) {
               throw new EOFException();
            } else {
               return k + 2;
            }
         }
      }
   }

   private boolean spr_u3020__u21C6_() {
      if (!this.spr_u201D_ && this.spr_u2026_ && this.spr_u2031_ == 0 && this.spr_u203C_ == 0) {
         this.spr_u201D_ = true;
         this.spr_u2582__u21C6_(true);
      }

      return this.spr_u201D_;
   }
}
