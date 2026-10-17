package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class spradn extends OutputStream {
   public final sprsfn spr_u2031_;

   private int spr_u2026_;
   private byte[] spr_u203C_;
   private sprubn spr_u201D_;

   @Override
   public void write(int i) throws IOException {
      this.spr_u203C_[this.spr_u2026_++] = (byte)i;
      if (this.spr_u2026_ == this.spr_u203C_.length) {
         sprfvg.spr_u2327__u232E_/* $VF was: spr⌧⌮ */(this.spr_u201D_, true, this.spr_u203C_, 0, this.spr_u203C_.length);
         this.spr_u2026_ = 0;
      }
   }

   @Override
   public void close() throws IOException {
      if (this.spr_u2026_ != 0) {
         sprfvg.spr_u2327__u232E_/* $VF was: spr⌧⌮ */(this.spr_u201D_, true, this.spr_u203C_, 0, this.spr_u2026_);
      }

      this.spr_u201D_.spr_u25D1__u2501_/* $VF was: spr◑━ */();
      this.spr_u2031_.spr_u25A8__u222B_/* $VF was: spr▨∫ */();
   }

   

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      int k;
      int l = (k = this.spr_u203C_.length) - this.spr_u2026_;
      if (j < l) {
         System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u2026_, j);
         this.spr_u2026_ += j;
      } else {
         int i1 = 0;
         if (this.spr_u2026_ > 0) {
            System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u2026_, l);
            i1 += l;
            sprfvg.spr_u2327__u232E_/* $VF was: spr⌧⌮ */(this.spr_u201D_, true, this.spr_u203C_, 0, k);
         }

         int j1;
         for (int k1 = j; (j1 = k1 - i1) >= k; k1 = j) {
            sprfvg.spr_u2327__u232E_/* $VF was: spr⌧⌮ */(this.spr_u201D_, true, abyte, i + i1, k);
            i1 += k;
         }

         System.arraycopy(abyte, i + i1, this.spr_u203C_, 0, j1);
         this.spr_u2026_ = j1;
      }
   }


   public spradn(com.spire.presentation.packages.sprsfn arg0, byte[] arg1) {
      this.spr_u2031_ = arg0;
      super();
      this.spr_u203C_ = arg1;
      this.spr_u2026_ = 0;
      com.spire.presentation.packages.sprubn recoveredValue2 = new com.spire.presentation.packages.sprubn((java.io.OutputStream)((((com.spire.presentation.packages.sprcbn)(arg0)).spr_u2031_)));
      this.spr_u201D_ = recoveredValue2;
      return;
   }
}
