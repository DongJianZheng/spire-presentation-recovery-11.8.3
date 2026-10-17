package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class spreuc {
   public short spr_u201D_;
   public Object spr_u2031_;

   public static boolean spr_u2509__uFE3B_/* $VF was: spr┉︻ */(short i, Object object) {
      switch (i) {
         case 0:

            return object instanceof String;
         default:
            throw new IllegalArgumentException(sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dN[M_\u0007\u001aII\u0000[N\u001aUTSOPJOHT_D\u001aV[LOE"));
      }
   }

   public String spr_u2122__uFE3B_/* $VF was: spr™︻ */() {
      if (!spr_u2509__uFE3B_/* $VF was: spr┉︻ */((short)0, this.spr_u2031_)) {
         throw new IllegalStateException(
            sprmzn.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0003m\u0000iJ,\u0004\u007fMb\u0002xMmMD\u0002\u007f\u0019B\fa\b,\u001ex\u001fe\u0003k")
         );
      } else {
         return (String)this.spr_u2031_;
      }
   }

   public short spr_u222C__uFE3B_/* $VF was: spr∬︻ */() {
      return this.spr_u201D_;
   }

   public static spreuc spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      short short1;
      switch (short1 = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream)) {
         case 0:

            byte[] abyte;
            if ((abyte = sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(inputstream)).length < 1) {
               throw new spryad((short)50);
            } else {
               String s = sprywa.spr_u2102__u201D_/* $VF was: sprℂ” */(abyte);
               return new spreuc(short1, s);
            }
         default:
            throw new spryad((short)50);
      }
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprzsc.spr_u2159__u2023_/* $VF was: spr⅙‣ */(this.spr_u201D_, outputstream);
      switch (this.spr_u201D_) {
         case 0:

            byte[] abyte;
            if ((abyte = sprywa.spr_u2026__u2021_/* $VF was: spr…‡ */((String)this.spr_u2031_)).length < 1) {
               throw new spryad((short)80);
            } else {
               sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(abyte, outputstream);
               return;
            }
         default:
            throw new spryad((short)80);
      }
   }

   public Object spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public spreuc(short i, Object object) {
      if (!spr_u2509__uFE3B_/* $VF was: spr┉︻ */((short)i, object)) {
         throw new IllegalArgumentException(
            sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007TAWE\u001d\u0000SS\u001aNUT\u001aAT\u0000SNIT[NYE\u001aO\\\u0000NH_\u0000YOHR_CN\u0000NYJE")
         );
      }

      this.spr_u201D_ = (short)i;
      this.spr_u2031_ = object;
   }
}
