package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprpnl {
   public boolean spr_u2026_;
   public byte[] spr_u203C_;
   public boolean spr_u201D_;
   public int spr_u2031_;

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (object instanceof sprpnl) {
         sprpnl sprpnl = (sprpnl)object;
         if (this.spr_u2031_ == sprpnl.spr_u2031_ && this.spr_u201D_ == sprpnl.spr_u201D_) {
            return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_, sprpnl.spr_u203C_);
         }
      }

      return false;
   }

   public sprpnl(int i, boolean j, boolean k, byte[] abyte) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = (boolean)j;
      this.spr_u2026_ = (boolean)k;
      this.spr_u203C_ = abyte;
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      int i = this.spr_u203C_.length + 1;
      sprpnl sprpnl;
      if (this.spr_u2026_) {
         sprpnl = this;
         outputstream.write(255);
         outputstream.write((byte)(i >> 24));
         outputstream.write((byte)(i >> 16));
         outputstream.write((byte)(i >> 8));
         outputstream.write((byte)i);
      } else if (i < 192) {
         sprpnl = this;
         outputstream.write((byte)i);
      } else if (i <= 8383) {
         sprpnl = this;
         i -= 192;
         outputstream.write((byte)((i >> 8 & 0xFF) + 192));
         outputstream.write((byte)i);
      } else {
         outputstream.write(255);
         outputstream.write((byte)(i >> 24));
         outputstream.write((byte)(i >> 16));
         outputstream.write((byte)(i >> 8));
         outputstream.write((byte)i);
         sprpnl = this;
      }

      OutputStream outputstream1;
      if (sprpnl.spr_u201D_) {
         outputstream.write(128 | this.spr_u2031_);
         outputstream1 = outputstream;
      } else {
         outputstream.write(this.spr_u2031_);
         outputstream1 = outputstream;
      }

      outputstream1.write(this.spr_u203C_);
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      return (this.spr_u201D_ ? 1 : 0) + 7 * this.spr_u2031_ + 49 * sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_);
   }

   public boolean spr_u21C6__u2476_/* $VF was: spr⇆⑶ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2013__u21C7_/* $VF was: spr–⇇ */() {
      return this.spr_u201D_;
   }
}
