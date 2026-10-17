package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprmjea extends sprdeea {
   private int spr_u2046_;
   public static final String spr_u2122_ = "zTXt";

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      int i = -1;
      int j;
      int k = j = 0;

      while (true) {
         if (k < sprpfea.spr_u2031_.length) {
            if (sprpfea.spr_u2031_[j] != 0) {
               k = ++j;
               continue;
            }

            k = i = j;
            break;
         }

         k = i;
         break;
      }

      if (k >= 0 && i <= sprpfea.spr_u2031_.length - 2) {
         this.spr_u00B6_ = spriiea.spr_u201D_.spr_u252C__u215B_/* $VF was: spr┬⅛ */(sprpfea.spr_u2031_, 0, i);
         byte b0;
         if ((b0 = sprpfea.spr_u2031_[i + 1]) != 0) {
            this.spr_u201C_ = "";
         } else {
            byte[] abyte = sprafea.spr_u2042__u2013__uFEFF__u2014_/* $VF was: spr⁂–﻿— */(sprpfea.spr_u2031_, i + 2, sprpfea.spr_u2031_.length - i - 2, false);
            this.spr_u201C_ = spriiea.spr_u201D_.spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte);
         }
      } else {
         throw new sprseea(
            sprseea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000e\u0012\bS\u0016'4\u0007L\u0010\u0004\u0006\u0002\u0018VS\u0002\u001cL\u0000\t\u0003\r\u0001\r\u0007\u0003\u0001L\u0015\u0003\u0006\u0002\u0017"
            )
         );
      }
   }

   public sprmjea(sprndea sprndea) {
      super("zTXt", sprndea);
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprmjea sprmjeax;
      sprmjea sprmjeax__local56_15 = sprmjeax = (sprmjea)sprwkea;
      this.spr_u00B6_ = sprmjeax__local56_15.spr_u00B6_;
      this.spr_u201C_ = sprmjeax__local56_15.spr_u201C_;
   }

   public int spr_u250B__u2502_/* $VF was: spr┋│ */() {
      return this.spr_u2046_;
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      if (this.spr_u00B6_.isEmpty()) {
         throw new sprseea(sprtjp.spr_u2156__u201C_/* $VF was: spr⅖“ */("?O\u0013^KI\u0003_\u0005AKA\u000eSKG\u001eY\u001f\n\tOKD\u0004DKO\u0006Z\u001fS"));
      }

      try {
         ByteArrayOutputStream bytearrayoutputstream;
         ByteArrayOutputStream bytearrayoutputstream1 = bytearrayoutputstream = new ByteArrayOutputStream();
         bytearrayoutputstream.write(spriiea.spr_u201D_.spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u00B6_));
         bytearrayoutputstream.write(0);
         bytearrayoutputstream1.write(0);
         bytearrayoutputstream.write(sprafea.spr_u25A0__u2013__uFEFF__u2014_/* $VF was: spr■–﻿— */(spriiea.spr_u201D_.spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u201C_), true));
         byte[] abyte = bytearrayoutputstream1.toByteArray();
         bytearrayoutputstream1.close();
         sprpfea sprpfea;
         (sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(abyte.length, false)).spr_u2031_ = abyte;
         return sprpfea;
      } catch (IOException ioexception) {
         throw new sprseea(ioexception);
      }
   }
}
