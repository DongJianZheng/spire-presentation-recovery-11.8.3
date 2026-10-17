package com.spire.presentation.packages;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprych extends FilterOutputStream {
   private static final int spr_u2018_ = 54;
   private int spr_u2020_;
   private static final spryme spr_u2026_ = new spryme();
   private final byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   private static final int spr_u2031_ = 74;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      int k = 54 - this.spr_u2020_;
      if (j < k) {
         System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u2020_, j);
         this.spr_u2020_ += j;
      } else {
         int l = 0;
         if (this.spr_u2020_ > 0) {
            System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u2020_, k);
            l += k;
            this.spr_u258F__u233A_/* $VF was: spr▏⌺ */(this.spr_u201D_, 0);
         }

         int i1;
         for (int j1 = j; (i1 = j1 - l) >= 54; j1 = j) {
            int k1 = l;
            l += 54;
            this.spr_u258F__u233A_/* $VF was: spr▏⌺ */(abyte, i + k1);
         }

         System.arraycopy(abyte, i + l, this.spr_u201D_, 0, i1);
         this.spr_u2020_ = i1;
      }
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.write(abyte, 0, abyte.length);
   }

   @Override
   public void close() throws IOException {
      if (this.spr_u2020_ > 0) {
         int i = spr_u2026_.spr_u222B_/* $VF was: spr∫ */(this.spr_u201D_, 0, this.spr_u2020_, this.spr_u203C_, 0);
         this.spr_u2020_ = 0;
         this.spr_u203C_[i++] = 13;
         this.spr_u203C_[i++] = 10;
         this.out.write(this.spr_u203C_, 0, i);
      }

      this.out.close();
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u201D_[this.spr_u2020_++] = (byte)i;
      if (this.spr_u2020_ == 54) {
         this.spr_u258F__u233A_/* $VF was: spr▏⌺ */(this.spr_u201D_, 0);
         this.spr_u2020_ = 0;
      }
   }

   public sprych(OutputStream outputstream) {
      super(outputstream);
      byte[] abyte1 = new byte[54];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[74];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u2020_ = 0;
      this.spr_u203C_[72] = 13;
      this.spr_u203C_[73] = 10;
   }

   private void spr_u258F__u233A_(byte[] arg0, int arg1) throws IOException {
      spr_u2026_.spr_u222B_(arg0, arg1, 54, this.spr_u203C_, 0);
      this.out.write(this.spr_u203C_, 0, 74);
   }
}
