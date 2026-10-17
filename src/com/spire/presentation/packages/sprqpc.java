package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprqpc {
   private final String spr_u2026_;
   private final String spr_u203C_;
   private final String spr_u201D_;
   private final String spr_u2031_;

   public sprbne spr_u2022__u2030_/* $VF was: spr•‰ */(InputStream inputstream) throws IOException {
      StringBuffer stringbuffer = new StringBuffer();

      sprqpc sprqpc;
      while (true) {
         String s;
         if ((s = this.spr_u2590__u2030_/* $VF was: spr▐‰ */(inputstream)) != null && !s.startsWith(this.spr_u203C_)) {
            if (!s.startsWith(this.spr_u2031_)) {
               continue;
            }

            sprqpc = this;
            break;
         }

         sprqpc = this;
         break;
      }

      while (true) {
         String s1;
         if ((s1 = sprqpc.spr_u2590__u2030_/* $VF was: spr▐‰ */(inputstream)) == null || s1.startsWith(this.spr_u2026_)) {
            break;
         }

         if (s1.startsWith(this.spr_u201D_)) {
            break;
         }

         stringbuffer.append(s1);
         sprqpc = this;
      }

      if (stringbuffer.length() != 0) {
         try {
            return sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(spryqa.spr_u250A__u201D_/* $VF was: spr┊” */(stringbuffer.toString()));
         } catch (Exception exception) {
            throw new IOException(sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("xhyoz{xlq)ELX)qhah5l{jz|{}p{pm"));
         }
      } else {
         return null;
      }
   }

   public sprqpc(String s) {
      this.spr_u203C_ = "-----BEGIN " + s + "-----";
      this.spr_u2031_ = new StringBuilder().insert(0, sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("XKXKX$0!<(U>@VLF")).append(s).append("-----").toString();
      this.spr_u2026_ = new StringBuilder().insert(0, "-----END ").append(s).append("-----").toString();
      this.spr_u201D_ = new StringBuilder().insert(0, sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("8$8$8L[M5Q 9,)")).append(s).append("-----").toString();
   }
   private String spr_u2590__u2030_(java.io.InputStream inputstream) throws java.io.IOException {
      StringBuffer stringbuffer = new StringBuffer();
      int value;
      do {
         while ((value = inputstream.read()) != 13 && value != 10 && value >= 0) {
            stringbuffer.append((char)value);
         }
      } while (value >= 0 && stringbuffer.length() == 0);

      if (value < 0) {
         return stringbuffer.length() == 0 ? null : stringbuffer.toString();
      }

      if (value == 13) {
         inputstream.mark(1);
         if ((value = inputstream.read()) == 10) {
            inputstream.mark(1);
         }
         if (value > 0) {
            inputstream.reset();
         }
      }

      return stringbuffer.toString();
   }

}
