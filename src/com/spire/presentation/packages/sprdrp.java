package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprdrp extends OutputStream {
   public final sprhrp spr_u2031_;

   @Override
   public void flush() {
   }

   public sprdrp(sprhrp sprhrp) {
      this.spr_u2031_ = sprhrp;
   }

   @Override
   public void write(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
   }

   @Override
   public void close() {
   }

   @Override
   public void write(int i) {
      this.spr_u2031_.spr_u2592__u00A9_/* $VF was: spr▒© */((byte)i);
   }

   @Override
   public String toString() {
      return this + sprfma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013 H;M:I\u001cI=X.Pg\u0014");
   }
}
