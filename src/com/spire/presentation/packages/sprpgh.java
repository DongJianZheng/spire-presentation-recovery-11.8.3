package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprpgh extends InputStream {
   private int spr_u201C_;
   private final byte[] spr_u2018_;
   private boolean spr_u2020_;
   private int spr_u2026_;
   private final InputStream spr_u203C_;
   private int spr_u201D_ = 0;
   private final byte[] spr_u2031_;

   public sprpgh(InputStream inputstream, String s) {
      this.spr_u201C_ = 0;
      this.spr_u2020_ = false;
      this.spr_u203C_ = inputstream;
      this.spr_u2018_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
      byte[] abyte = new byte[s.length() + 3];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = 0;
   }

   @Override
   public int read() throws IOException {
      int i1;
      if (this.spr_u2020_) {
         return -1;
      }

      int i;
      sprpgh sprpgh;
      if (this.spr_u201C_ < this.spr_u201D_) {
         i = this.spr_u2031_[this.spr_u201C_++] & 255;
         if (this.spr_u201C_ < this.spr_u201D_) {
            return i;
         }

         this.spr_u201C_ = this.spr_u201D_ = 0;
         sprpgh = this;
      } else {
         sprpgh = this;
         i = this.spr_u203C_.read();
      }

      sprpgh.spr_u2026_ = i;
      if (i < 0) {
         return -1;
      }

      if (i == 13 || i == 10) {
         int j;
         label63: {
            this.spr_u201C_ = 0;
            if (i == 13) {
               if ((j = this.spr_u203C_.read()) == 10) {
                  this.spr_u2031_[this.spr_u201D_++] = 10;
                  i1 = j = this.spr_u203C_.read();
                  break label63;
               }
            } else {
               j = this.spr_u203C_.read();
            }

            i1 = j;
         }

         if (i1 == 45) {
            this.spr_u2031_[this.spr_u201D_++] = 45;
            j = this.spr_u203C_.read();
         }

         if (j == 45) {
            this.spr_u2031_[this.spr_u201D_++] = 45;
            sprpgh = this;

            int k;
            label55: {
               int l;
               for (k = this.spr_u201D_; sprpgh.spr_u201D_ - k != this.spr_u2018_.length && (l = this.spr_u203C_.read()) >= 0; this.spr_u201D_++) {
                  this.spr_u2031_[this.spr_u201D_] = (byte)l;
                  if (this.spr_u2031_[this.spr_u201D_] != this.spr_u2018_[this.spr_u201D_ - k]) {
                     sprpgh = this;
                     this.spr_u201D_++;
                     break label55;
                  }

                  sprpgh = this;
               }

               sprpgh = this;
            }

            if (sprpgh.spr_u201D_ - k == this.spr_u2018_.length) {
               this.spr_u2020_ = true;
               return -1;
            }
         } else if (j >= 0) {
            this.spr_u2031_[this.spr_u201D_++] = (byte)j;
         }
      }

      return i;
   }
}
