package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprqbm {
   public byte[] spr_u203C_;
   public int spr_u201D_;
   private boolean spr_u2031_;

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u203C_;
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_ ^ sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprqbm)) {
         return false;
      }

      sprqbm sprqbm = (sprqbm)object;
      return this.spr_u201D_ == sprqbm.spr_u201D_ && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_, sprqbm.spr_u203C_);
   }

   public sprqbm(int i, byte[] abyte) {
      this(i, false, abyte);
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      int i;
      OutputStream outputstream1;
      if ((i = this.spr_u203C_.length + 1) < 192 && !this.spr_u2031_) {
         outputstream1 = outputstream;
         outputstream.write((byte)i);
      } else if (i <= 8383 && !this.spr_u2031_) {
         i -= 192;
         outputstream1 = outputstream;
         outputstream.write((byte)((i >> 8 & 0xFF) + 192));
         outputstream.write((byte)i);
      } else {
         outputstream1 = outputstream;
         outputstream.write(255);
         outputstream.write((byte)(i >> 24));
         outputstream.write((byte)(i >> 16));
         outputstream.write((byte)(i >> 8));
         outputstream.write((byte)i);
      }

      outputstream1.write(this.spr_u201D_);
      outputstream.write(this.spr_u203C_);
   }

   public sprqbm(int i, boolean j, byte[] abyte) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = (boolean)j;
      this.spr_u203C_ = abyte;
   }
}
