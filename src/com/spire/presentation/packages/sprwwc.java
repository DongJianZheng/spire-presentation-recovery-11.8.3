package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprwwc {
   public String spr_u201D_;
   public byte[] spr_u2031_;

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(this.spr_u201D_), outputstream);
      if (this.spr_u2031_ == null) {
         sprzsc.spr_u21C6__u2023_/* $VF was: spr⇆‣ */(0, outputstream);
      } else {
         sprzsc.spr_u21C6__u2023_/* $VF was: spr⇆‣ */(1, outputstream);
         outputstream.write(this.spr_u2031_);
      }
   }

   public byte[] spr_u2510__u2023_/* $VF was: spr┐‣ */() {
      return this.spr_u2031_;
   }

   public sprwwc(String s, byte[] abyte) {
      if (s == null || s.length() < 1 || s.length() >= 65536) {
         throw new IllegalArgumentException(
            sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("`G5^`\u0012*G4FgZ&D\"\u0012+W)U3ZgT5]*\u0012v\u00123]g\u001aulv\u0004g\u001fg\u0003n")
         );
      }

      if (abyte != null && abyte.length != 20) {
         throw new IllegalArgumentException(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nxEj\u001cCLxE,\rfXxY+Ej[n\rgHeJ\u007fE+\u00106\r9\u001d'\rbK+]yHxHeY"));
      }

      this.spr_u201D_ = s;
      this.spr_u2031_ = abyte;
   }

   public String spr_uFE3C__u2023_/* $VF was: spr︼‣ */() {
      return this.spr_u201D_;
   }

   public static sprwwc spr_u232B__uFE34_/* $VF was: spr⌫︴ */(sprsc sprsc, InputStream inputstream) throws IOException {
      byte[] abyte;
      if ((abyte = sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(inputstream)).length < 1) {
         throw new spryad((short)47);
      }

      String s = sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
      byte[] abyte1 = null;
      switch (sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream)) {
         case 0:

            if (sprzsc.spr_u2553__u2023_/* $VF was: spr╓‣ */(sprsc)) {
               throw new spryad((short)47);
            }
            break;
         case 1:
            abyte1 = sprzsc.spr_u2511__u2023_/* $VF was: spr┑‣ */(20, inputstream);
            break;
         default:
            throw new spryad((short)47);
      }

      return new sprwwc(s, abyte1);
   }
}
