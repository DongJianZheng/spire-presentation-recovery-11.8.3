package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprpbd {
   public sprzuc spr_u201D_;
   public byte[] spr_u2031_;

   public sprzuc spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2031_;
   }

   public static sprpbd spr_u232B__uFE34_/* $VF was: spr⌫︴ */(sprsc sprsc, InputStream inputstream) throws IOException {
      sprzuc sprzuc = null;
      if (sprzsc.spr_u2553__u2023_/* $VF was: spr╓‣ */(sprsc)) {
         sprzuc = sprzuc.spr_u2592__uFE34_/* $VF was: spr▒︴ */(inputstream);
      }

      byte[] abyte = sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(inputstream);
      return new sprpbd(sprzuc, abyte);
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u251C__u2023_/* $VF was: spr├‣ */(outputstream);
      }

      sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(this.spr_u2031_, outputstream);
   }

   public sprpbd(sprzuc sprzuc, byte[] abyte) {
      if (abyte == null) {
         throw new IllegalArgumentException(sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("t&:2=4' !0tu04=;<!s76u= ?9"));
      }

      this.spr_u201D_ = sprzuc;
      this.spr_u2031_ = abyte;
   }
}
