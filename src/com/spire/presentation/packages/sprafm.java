package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class sprafm extends InputStream {
   private int spr_u203C_;
   private boolean spr_u201D_;
   private sprmam spr_u2031_;

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      while (this.spr_u203C_ == 0) {
         if (!this.spr_u201D_ || this.spr_u21A1__u2500_/* $VF was: spr↡─ */() < 0) {
            return -1;
         }
      }

      int k = this.spr_u203C_ <= j && this.spr_u203C_ >= 0 ? this.spr_u203C_ : j;
      if ((k = this.spr_u2031_.read(abyte, i, k)) < 0) {
         throw new EOFException(
            sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0001Y\u0014F\u0010_\u0004Y\u0014\u000b\u0014E\u0015\u000b\u001eMQX\u0005Y\u0014J\u001c\u000b\u0018EQ{\u0010Y\u0005B\u0010G8E\u0001^\u0005x\u0005Y\u0014J\u001c"
            )
         );
      }

      this.spr_u203C_ -= k;
      if (this.spr_u201D_ && this.spr_u203C_ == 0) {
         this.spr_u21A1__u2500_/* $VF was: spr↡─ */();
      }

      return k;
   }

   public sprafm(sprmam sprmam, boolean i, int j) {
      this.spr_u2031_ = sprmam;
      this.spr_u201D_ = (boolean)i;
      this.spr_u203C_ = j;
   }

   @Override
   public int read() throws IOException {
      while (this.spr_u203C_ == 0) {
         if (!this.spr_u201D_ || this.spr_u21A1__u2500_/* $VF was: spr↡─ */() < 0) {
            return -1;
         }
      }

      int i;
      if ((i = this.spr_u2031_.read()) < 0) {
         throw new EOFException(
            sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007Z\u0012E\u0016\\\u0002Z\u0012\b\u0012F\u0013\b\u0018NW[\u0003Z\u0012I\u001a\b\u001eFWx\u0016Z\u0003A\u0016D>F\u0007]\u0003{\u0003Z\u0012I\u001a"
            )
         );
      }

      this.spr_u203C_--;
      if (this.spr_u201D_ && this.spr_u203C_ == 0) {
         this.spr_u21A1__u2500_/* $VF was: spr↡─ */();
      }

      return i;
   }

   @Override
   public int available() throws IOException {
      int i;
      if ((i = this.spr_u2031_.available()) <= this.spr_u203C_ || this.spr_u203C_ < 0) {
         return i;
      } else {
         return this.spr_u201D_ && this.spr_u203C_ == 0 ? 1 : this.spr_u203C_;
      }
   }

   private int spr_u21A1__u2500_() throws IOException {
      int var1;
      if ((var1 = this.spr_u2031_.read()) < 0) {
         return -1;
      } else {
         this.spr_u201D_ = false;
         sprafm var10000;
         if (var1 < 192) {
            var10000 = this;
            this.spr_u203C_ = var1;
         } else if (var1 <= 223) {
            int var10002 = var1 - 192 << 8;
            var10000 = this;
            this.spr_u203C_ = var10002 + this.spr_u2031_.read() + 192;
         } else if (var1 == 255) {
            int var2 = this.spr_u2031_.read() << 24;
            var10000 = this;
            this.spr_u203C_ = var2 | this.spr_u2031_.read() << 16 | this.spr_u2031_.read() << 8 | this.spr_u2031_.read();
         } else {
            var10000 = this;
            this.spr_u201D_ = true;
            this.spr_u203C_ = 1 << (var1 & 31);
         }

         return var10000.spr_u203C_;
      }
   }
}
