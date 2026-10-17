package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprqoj {
   private final sprfjj[] spr_u2031_;

   public sprszm spr_u2590__u233C_/* $VF was: spr▐⌼ */(InputStream inputstream, boolean i) throws IOException {
      StringBuffer stringbuffer = new StringBuffer();
      sprfjj sprfjjxx = null;

      String s;
      while (sprfjjxx == null && (s = this.spr_u2590__u2030_/* $VF was: spr▐‰ */(inputstream)) != null) {
         if ((sprfjjxx = this.spr_u25D0__u233E_/* $VF was: spr◐⌾ */(s)) != null && !sprfjjxx.spr_u252A__u233E_/* $VF was: spr┪⌾ */(s)) {
            throw new IOException(
               sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("FGG@DTFCO\u0006{cf\u0006OG_G\u0011\u0006MI^HO\u0006MIDRNT\u000bQCCYC\u000bNNGOCY\u0006\\GX\u0006N^[CHRNB")
            );
         }
      }

      if (sprfjjxx == null) {
         if (!i) {
            return null;
         } else {
            throw new IOException(
               sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ew\u000fp\fd\u000es\u000763S.6\u0007w\u0017wY6\ryC~\u0006w\u0007s\u00116\u0005y\u0016x\u0007")
            );
         }
      } else {
         sprfjj sprfjjx = null;

         label54:
         while (true) {
            for (sprfjj sprfjjxx__local35_25 = sprfjjx; sprfjjxx__local35_25 == null && (s = this.spr_u2590__u2030_/* $VF was: spr▐‰ */(inputstream)) != null; sprfjjxx__local35_25 = sprfjjx) {
               if ((sprfjjx = this.spr_u25D0__u233E_/* $VF was: spr◐⌾ */(s)) != null) {
                  if (!sprfjjxx__local35_25.spr_u2502__u233E_/* $VF was: spr│⌾ */(s)) {
                     throw new IOException(sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("FGG@DTFCO\u0006{cf\u0006OG_G\u0011\u0006CCJBNT\u0004@DI_CY\u0006FOXKJRHN"));
                  }
                  continue label54;
               }

               stringbuffer.append(s);
            }

            if (sprfjjx == null) {
               throw new IOException(
                  sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ew\u000fp\fd\u000es\u000763S.6\u0007w\u0017wY6\ryCp\fy\u0017s\u00116\u0005y\u0016x\u0007")
               );
            }

            if (stringbuffer.length() != 0) {
               try {
                  return sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtue.spr_u250A__u201D_/* $VF was: spr┊” */(stringbuffer.toString()));
               } catch (Exception exception) {
                  throw new IOException(sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("FGG@DTFCO\u0006{cf\u0006OG_G\u000bCEEDSERNTNB"));
               }
            } else {
               return null;
            }
         }
      }
   }

   public sprqoj(String s) {
      sprfjj[] asprfjj = new sprfjj[3];
      boolean flag = true;
      boolean flag1 = false;
      asprfjj[0] = new sprfjj(s, null);
      asprfjj[1] = new sprfjj(new StringBuilder().insert(0, sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */(";#S/C")).append(s).toString(), null);
      asprfjj[2] = new sprfjj("PKCS7", null);
      this.spr_u2031_ = asprfjj;
   }

   private String spr_u2590__u2030_(InputStream arg0) throws IOException {
      StringBuffer var3 = new StringBuffer();

      int var2;
      do {
         InputStream var10000 = arg0;

         while((var2 = var10000.read()) != 13 && var2 != 10 && var2 >= 0) {
            var10000 = arg0;
            var3.append((char)var2);
         }
      } while(var2 >= 0 && var3.length() == 0);

      if (var2 < 0) {
         return var3.length() == 0 ? null : var3.toString();
      } else {
         if (var2 == 13) {
            arg0.mark(1);
            if ((var2 = arg0.read()) == 10) {
               arg0.mark(1);
            }

            if (var2 > 0) {
               arg0.reset();
            }
         }

         return var3.toString();
      }
   }

   private sprfjj spr_u25D0__u233E_(String arg0) {
      int var2;
      for(int var10000 = var2 = 0; var10000 != this.spr_u2031_.length; var10000 = var2) {
         sprfjj var3;
         if ((var3 = this.spr_u2031_[var2]).spr_u252A__u233E_(arg0) || var3.spr_u2502__u233E_(arg0)) {
            return var3;
         }

         ++var2;
      }

      return null;
   }
}
