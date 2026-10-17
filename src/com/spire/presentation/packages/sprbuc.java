package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprbuc {
   public long spr_u201D_;
   public byte[] spr_u2031_;

   public long spr_u251C__uFE3B_/* $VF was: spr├︻ */() {
      return this.spr_u201D_;
   }

   public sprbuc(long i, byte[] abyte) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = abyte;
   }

   public byte[] spr_u25A1__uFE34_/* $VF was: spr□︴ */() {
      return this.spr_u2031_;
   }

   public static sprbuc spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      long i = sprzsc.spr_u253E__u2023_/* $VF was: spr┾‣ */(inputstream);
      byte[] abyte = sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(inputstream);
      return new sprbuc(i, abyte);
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprzsc.spr_u2505__u2023_/* $VF was: spr┅‣ */(this.spr_u201D_, outputstream);
      sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(this.spr_u2031_, outputstream);
   }
}
