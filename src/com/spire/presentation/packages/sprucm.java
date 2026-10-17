package com.spire.presentation.packages;

import java.io.IOException;

public class sprucm extends sprxam {
   public long spr_u203C_;
   public int spr_u201D_;
   public byte[] spr_u2031_;

   public int spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_u201D_;
   }

   public sprucm(sprmam sprmam) throws IOException {
      super(sprmam);
      this.spr_u201D_ = sprmam.read();
      byte[] abyte = new byte[sprmam.read()];
      boolean flag = true;
      this.spr_u2031_ = abyte;

      int i;
      for (int l = i = 0; l != this.spr_u2031_.length; l = i) {
         int j;
         if ((j = sprmam.read()) < 0) {
            throw new IOException(sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("qdiholq-ylil=yoxsn|yxi=ds-uh|ix\u007f"));
         }

         int k = i;
         byte b0 = (byte)j;
         i++;
         this.spr_u2031_[k] = b0;
      }

      this.spr_u203C_ = (long)sprmam.read() << 24 | sprmam.read() << 16 | sprmam.read() << 8 | sprmam.read();
      if (this.spr_u203C_ < 0L) {
         throw new IOException(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("=v%z#~=?5~%~qk#j?|0k4{qv??9z0{4m"));
      }
   }

   public byte[] spr_u3181__u232C_/* $VF was: sprㆁ⌬ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public long spr_u25A9__u232B_/* $VF was: spr▩⌫ */() {
      return this.spr_u203C_ * 1000L;
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return sprkoe.spr_u2102__u201D_/* $VF was: sprℂ” */(this.spr_u2031_);
   }
}
