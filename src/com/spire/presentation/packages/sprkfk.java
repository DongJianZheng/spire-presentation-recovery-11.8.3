package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprkfk extends IOException {
   private InputStream spr_u2026_;
   private int spr_u203C_;
   private static final long spr_u201D_ = 8192L;
   private Throwable spr_u2031_;

   

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   

   public int spr_u2022__u2446_/* $VF was: spr•⑆ */() {
      return this.spr_u203C_;
   }

   @Override
   public String getMessage() {
      return new StringBuilder()
         .insert(0, super.getMessage())
         .append(sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r4y(}\\~\bL\bX\u000f\r?B\u0018HF\r"))
         .append(this.spr_u203C_)
         .toString();
   }

   

   public InputStream spr_u224B__uFE3B_/* $VF was: spr≋︻ */() {
      return this.spr_u2026_ == null ? new spropk(this) : this.spr_u2026_;
   }


   public sprkfk(java.lang.String arg0) {
      this((java.lang.String)(arg0), (java.lang.Throwable)(null));
      return;
   }

   public sprkfk(java.lang.String arg0, java.lang.Throwable arg1, int arg2, java.io.InputStream arg3) {
      super((java.lang.String)(arg0));
      this.spr_u2031_ = arg1;
      this.spr_u203C_ = arg2;
      if (arg3 == null) {
         this.spr_u2026_ = null;
         return;
      } else {
         byte[] recoveredValue0 = new byte[8192];
         byte[] recoveredValue1 = recoveredValue0;
         java.io.ByteArrayOutputStream recoveredValue3 = new java.io.ByteArrayOutputStream();
         java.io.ByteArrayOutputStream recoveredValue4 = recoveredValue3;
         try {
            int recoveredValue5 = ((java.io.InputStream)(arg3)).read((byte[])(recoveredValue1));
            int recoveredValue6 = recoveredValue5;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(recoveredValue5);
            looprecoveredValue9: while (true) {
               if (recoveredValue8 < 0) {
                  ((java.io.ByteArrayOutputStream)(recoveredValue4)).flush();
                  ((java.io.ByteArrayOutputStream)(recoveredValue4)).close();
                  java.io.ByteArrayInputStream recoveredValue12 = new java.io.ByteArrayInputStream((byte[])((((java.io.ByteArrayOutputStream)(recoveredValue4)).toByteArray())));
                  this.spr_u2026_ = recoveredValue12;
                  ((java.io.InputStream)(arg3)).close();
                  return;
               } else {
                  int recoveredValue13 = ((java.io.ByteArrayOutputStream)(recoveredValue4)).size();
                  int recoveredValue14 = (recoveredValue13 + recoveredValue7);
                  long recoveredValue15 = (long)(recoveredValue14);
                  int recoveredValue16 = (recoveredValue15 > 8192L ? 1 : recoveredValue15 == 8192L ? 0 : -1);
                  if (recoveredValue16 <= 0) {
                     ((java.io.ByteArrayOutputStream)(recoveredValue4)).write((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue7));
                     int recoveredValue17 = ((java.io.InputStream)(arg3)).read((byte[])(recoveredValue1));
                     int recoveredValue18 = recoveredValue17;
                     int recoveredValue19 = (int)(recoveredValue18);
                     int recoveredValue20 = (int)(recoveredValue17);
                     recoveredValue7 = recoveredValue19;
                     recoveredValue8 = recoveredValue20;
                     continue looprecoveredValue9;
                  } else {
                     int recoveredValue21 = ((java.io.ByteArrayOutputStream)(recoveredValue4)).size();
                     int recoveredValue22 = (8192 - recoveredValue21);
                     int recoveredValue23 = recoveredValue22;
                     ((java.io.ByteArrayOutputStream)(recoveredValue4)).write((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue23));
                     ((java.io.ByteArrayOutputStream)(recoveredValue4)).flush();
                     ((java.io.ByteArrayOutputStream)(recoveredValue4)).close();
                     java.io.ByteArrayInputStream recoveredValue26 = new java.io.ByteArrayInputStream((byte[])((((java.io.ByteArrayOutputStream)(recoveredValue4)).toByteArray())));
                     this.spr_u2026_ = recoveredValue26;
                     ((java.io.InputStream)(arg3)).close();
                     return;
                  }
               }
            }
         } catch (java.lang.Exception recoveredValue27) {
            return;
         }
      }
   }

   public sprkfk(java.lang.String arg0, java.lang.Throwable arg1) {
      super((java.lang.String)(arg0));
      this.spr_u2031_ = arg1;
      this.spr_u2026_ = null;
      this.spr_u203C_ = 0;
      return;
   }
}
