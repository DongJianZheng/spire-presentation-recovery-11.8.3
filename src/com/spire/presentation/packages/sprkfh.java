package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprkfh {
   private int spr_u201D_ = -1;
   private final InputStream spr_u2031_;

   public String spr_u3004__u233A_/* $VF was: spr〄⌺ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      int i;
      int k;
      if (this.spr_u201D_ != -1) {
         if (this.spr_u201D_ == 13) {
            return "";
         }

         i = this.spr_u201D_;
         this.spr_u201D_ = -1;
         k = i;
      } else {
         k = i = this.spr_u2031_.read();
      }

      while (k >= 0 && i != 13 && i != 10) {
         bytearrayoutputstream.write(i);
         k = i = this.spr_u2031_.read();
      }

      int j;
      if (i == 13 && (j = this.spr_u2031_.read()) != 10 && j >= 0) {
         this.spr_u201D_ = j;
      }

      return i < 0 ? null : sprkoe.spr_u2102__u201D_/* $VF was: sprℂ” */(bytearrayoutputstream.toByteArray());
   }

   public sprkfh(InputStream inputstream) {
      this.spr_u2031_ = inputstream;
   }
}
