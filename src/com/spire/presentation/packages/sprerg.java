package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprerg extends OutputStream {
   private int spr_u203C_ = 0;
   public final OutputStream spr_u201D_;
   private final boolean spr_u2031_;

   @Override
   public void close() throws IOException {
      if (!this.spr_u2031_ && this.spr_u203C_ == 13) {
         this.spr_u201D_.write(10);
      }

      this.spr_u201D_.close();
   }

   public sprerg(OutputStream outputstream, boolean i) {
      this.spr_u201D_ = outputstream;
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public void write(int i) throws IOException {
      if (!this.spr_u2031_) {
         sprerg sprerg;
         if (i == 10 && this.spr_u203C_ != 13) {
            sprerg = this;
            this.spr_u201D_.write(13);
         } else {
            if (this.spr_u203C_ == 13 && i != 10) {
               this.spr_u201D_.write(10);
            }

            sprerg = this;
         }

         sprerg.spr_u203C_ = i;
      }

      this.spr_u201D_.write(i);
   }
}
