package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class sprfch extends sprnfh {
   public final int spr_u203C_;
   public final int spr_u201D_ = this.read();
   public final int spr_u2031_;

   public boolean spr_u253C__u2339_/* $VF was: spr┼⌹ */() {
      return this.spr_u203C_ == 64;
   }

   public sprfch(InputStream inputstream) throws IOException {
      super(inputstream);
      if (this.spr_u201D_ < 0) {
         throw new EOFException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("L_YBJS@IN\u0007YULFDEEB\tEPSL\u0007FA\tDAH@DL"));
      }

      this.spr_u203C_ = this.spr_u201D_ & 192;
      int i;
      if ((i = this.spr_u201D_ & 63) >= 63) {
         i = 0;
         int j = 0;

         do {
            if ((j = inputstream.read()) < 0) {
               throw new EOFException(sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0005\u007f\u0018l\tf\u0013h]i\b}\tg\u0018}]{\u001ch]m\u0004{\u0018|"));
            }

            int k;
            i = (k = i << 7) | j & 127;
         } while ((j & 128) != 0);
      }

      this.spr_u2031_ = i;
   }

   public boolean spr_u252E__u232E_/* $VF was: spr┮⌮ */() {
      return this.spr_u203C_ == 0;
   }

   public boolean spr_u2155__u232E_/* $VF was: spr⅕⌮ */() {
      return this.spr_u203C_ == 128;
   }

   public int spr_u232E__u00AC_/* $VF was: spr⌮¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();
      stringbuilder.append(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("jofnjb\u0001"));
      StringBuilder stringbuilder1;
      switch (this.spr_u203C_) {
         case 0:
            stringbuilder1 = stringbuilder;


            stringbuilder.append(sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(a\u0014y\u0018}\u000en\u0011/"));
            break;
         case 64:
            stringbuilder1 = stringbuilder;
            stringbuilder.append(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("fYWENJF]NFI\t"));
            break;
         case 128:
            stringbuilder.append(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("dFI]BQSzWLD@A@D\t"));
         default:
            stringbuilder1 = stringbuilder;
            break;
         case 192:
            stringbuilder1 = stringbuilder;
            stringbuilder.append(sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-}\u0014y\u001c{\u0018/"));
      }

      stringbuilder1.append(new StringBuilder().insert(0, sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(")n\u001a/@/")).append(this.spr_u2031_).toString());
      stringbuilder.append(")");
      return stringbuilder.toString();
   }

   public boolean spr_u253D__u2339_/* $VF was: spr┽⌹ */() {
      return this.spr_u203C_ == 192;
   }

   public int spr_u251D__u2013_/* $VF was: spr┝– */() {
      return this.spr_u203C_;
   }
}
