package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprtsp extends InputStream {
   public final sprsqp spr_u2031_;

   public sprtsp(sprsqp sprsqp) {
      this.spr_u2031_ = sprsqp;
   }

   @Override
   public String toString() {
      return this.spr_u2031_ + sprhkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\a\u001cx\u0007|!|\u0000m\u0013eZ!");
   }

   @Override
   public int read() throws IOException {
      if (sprsqp.spr_u257E__u2536_/* $VF was: spr╾┶ */(this.spr_u2031_)) {
         throw new IOException(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011)\u001d6\u0017!"));
      } else {
         return this.spr_u2031_.spr_u203C_.spr_u2031_ == 0L && this.spr_u2031_.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u2031_.spr_u203C_, 2048L) == -1L
            ? -1
            : this.spr_u2031_.spr_u203C_.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF;
      }
   }

   @Override
   public int available() throws IOException {
      if (sprsqp.spr_u257E__u2536_/* $VF was: spr╾┶ */(this.spr_u2031_)) {
         throw new IOException(sprhkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011d\u001d{\u0017l"));
      } else {
         return (int)Math.min(this.spr_u2031_.spr_u203C_.spr_u2031_, 2147483647L);
      }
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (sprsqp.spr_u257E__u2536_/* $VF was: spr╾┶ */(this.spr_u2031_)) {
         throw new IOException(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011)\u001d6\u0017!"));
      }

      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(abyte.length, i, j);
      return this.spr_u2031_.spr_u203C_.spr_u2031_ == 0L && this.spr_u2031_.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u2031_.spr_u203C_, 2048L) == -1L
         ? -1
         : this.spr_u2031_.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
   }
}
