package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprvsp extends OutputStream {
   public final sprnxp spr_u2031_;

   @Override
   public void write(int i) throws IOException {
      if (sprnxp.spr_u25A4__u252B_/* $VF was: spr▤┫ */(this.spr_u2031_)) {
         throw new IOException(sprttn.spr_u2156__u201C_/* $VF was: spr⅖“ */("S$_;U,"));
      }

      this.spr_u2031_.spr_u201D_.spr_u2592__u00A9_/* $VF was: spr▒© */((byte)i);
      this.spr_u2031_.spr_u2500__u00AE_/* $VF was: spr─® */();
   }

   @Override
   public void flush() throws IOException {
      if (!sprnxp.spr_u25A4__u252B_/* $VF was: spr▤┫ */(this.spr_u2031_)) {
         this.spr_u2031_.flush();
      }
   }

   public sprvsp(sprnxp sprnxp) {
      this.spr_u2031_ = sprnxp;
   }

   @Override
   public String toString() {
      return this.spr_u2031_ + sprqjba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b<P'U&Q\u0000Q!@2H{\f");
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      if (sprnxp.spr_u25A4__u252B_/* $VF was: spr▤┫ */(this.spr_u2031_)) {
         throw new IOException(sprttn.spr_u2156__u201C_/* $VF was: spr⅖“ */("S$_;U,"));
      }

      this.spr_u2031_.spr_u201D_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
      this.spr_u2031_.spr_u2500__u00AE_/* $VF was: spr─® */();
   }
}
