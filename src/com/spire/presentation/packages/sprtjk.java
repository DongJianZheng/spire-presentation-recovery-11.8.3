package com.spire.presentation.packages;


import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprtjk extends InputStream {
   public int spr_u201D_ = 0;
   private InputStream spr_u2031_;

   public sprtjk(InputStream inputstream) {
      this.spr_u2031_ = inputstream;
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u201D_ == Integer.MIN_VALUE) {
         return -1;
      }

      if (this.spr_u201D_ == 0) {
         String s = null;

         while ((s = this.spr_u3180__u2444_/* $VF was: sprㆀ⑄ */()) != null && s.length() == 0) {
         }

         if (s == null) {
            return -1;
         }

         this.spr_u201D_ = Integer.parseInt(s.trim(), 16);
         if (this.spr_u201D_ == 0) {
            this.spr_u3180__u2444_/* $VF was: sprㆀ⑄ */();
            this.spr_u201D_ = Integer.MIN_VALUE;
            return -1;
         }
      }

      int i = this.spr_u2031_.read();
      this.spr_u201D_--;
      return i;
   }

   private /* synthetic */ String spr_u3180__u2444_() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int n = 0;
        do {
            if ((n = this.spr_u2031_.read()) == -1) {
                if (byteArrayOutputStream.size() == 0) {
                    return null;
                }
                return byteArrayOutputStream.toString().trim();
            }
            byteArrayOutputStream.write(n & 0xFF);
        } while (n != 10);
        return byteArrayOutputStream.toString().trim();
    }
}
