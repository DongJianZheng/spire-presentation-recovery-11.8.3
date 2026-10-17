package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.Properties;

public abstract class sprgbg {
   public int[] spr_u00A7_;
   public int[] spr_u2046_;
   public sprsxf spr_u2122_;
   public int[] spr_u2021_;
   public sprsxf spr_u2022_;
   public sprsxf spr_u00AE_;
   public int[] spr_u00A9_;
   public sprsxf spr_u2019_;
   public sprsxf spr_u00B6_;
   public sprsxf spr_u201C_;
   public sprsxf spr_u2018_;
   public int[] spr_u2020_;
   public int[] spr_u2026_;
   public int[] spr_u203C_;
   public sprsxf spr_u201D_;
   public int[] spr_u2031_;

   public sprsyf spr_u2018__u224B_/* $VF was: spr‘≋ */(sprqag sprqag, int i) {
      if (sprqag.spr_uFEFF__u2014_ == 128) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2122_, i);
      } else if (sprqag.spr_uFEFF__u2014_ == 129) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u201D_, i);
      } else if (sprqag.spr_uFEFF__u2014_ == 192) {
         return sprqag.spr_u233B_ == 4 ? this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u201D_, i) : this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2122_, i);
      } else if (sprqag.spr_uFEFF__u2014_ == 255) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u201D_, i);
      } else {
         return sprqag.spr_uFEFF__u2014_ == 256 ? this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2122_, i) : null;
      }
   }

   public static int[] spr_u215E__u2243_/* $VF was: spr⅞≃ */(Properties properties, String s, int i) {
      byte[] abyte = sprfqe.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(spr_u2535__u224B_/* $VF was: spr┵≋ */(properties.getProperty(s)));
      int[] aint1 = new int[i];
      int i1 = 1;
      int[] aint = aint1;

      int j;
      for (int k = j = 0; k < abyte.length / 4; k = j) {
         int l = j;
         i1 = sprpxe.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, j * 4);
         j++;
         aint[l] = i1;
      }

      return aint;
   }

   public sprsyf spr_u2327__u224B_/* $VF was: spr⌧≋ */(sprqag sprqag, int i) {
      if (sprqag.spr_uFEFF__u2014_ == 128) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u00AE_, i);
      } else if (sprqag.spr_uFEFF__u2014_ == 129) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2019_, i);
      } else if (sprqag.spr_uFEFF__u2014_ == 192) {
         return sprqag.spr_u233B_ == 4 ? this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2019_, i) : this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u00AE_, i);
      } else if (sprqag.spr_uFEFF__u2014_ == 255) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2019_, i);
      } else {
         return sprqag.spr_uFEFF__u2014_ == 256 ? this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u00AE_, i) : null;
      }
   }

   public static int[] spr_u2023__u224B_/* $VF was: spr‣≋ */(DataInputStream datainputstream) throws IOException {
      int[] aint1 = new int[datainputstream.readInt()];
      int l = 1;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j != aint.length; j = i) {
         int k = i;
         l = datainputstream.readInt();
         i++;
         aint[k] = l;
      }

      return aint;
   }

   public sprsyf spr_u2030__u224B_/* $VF was: spr‰≋ */(sprqag sprqag) {
      byte b0 = 0;
      if (sprqag.spr_uFEFF__u2014_ == 129) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u201C_, b0);
      } else if (sprqag.spr_uFEFF__u2014_ == 192 && sprqag.spr_u233B_ == 4) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u201C_, b0);
      } else {
         return sprqag.spr_uFEFF__u2014_ == 255 ? this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u201C_, b0) : null;
      }
   }

   public sprsyf spr_u2153__u2243_/* $VF was: spr⅓≃ */(sprqag sprqag, int i) {
      if (sprqag.spr_uFEFF__u2014_ == 129) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2018_, i);
      } else if (sprqag.spr_uFEFF__u2014_ == 192 && sprqag.spr_u233B_ == 4) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2018_, i);
      } else {
         return sprqag.spr_uFEFF__u2014_ == 255 ? this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2018_, i) : null;
      }
   }

   public sprsyf spr_u2243__u224B_/* $VF was: spr≃≋ */(sprqag sprqag, int i) {
      if (sprqag.spr_uFEFF__u2014_ == 128) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2022_, i);
      } else if (sprqag.spr_uFEFF__u2014_ == 129) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u00B6_, i);
      } else if (sprqag.spr_uFEFF__u2014_ == 192) {
         return sprqag.spr_u233B_ == 4 ? this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u00B6_, i) : this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2022_, i);
      } else if (sprqag.spr_uFEFF__u2014_ == 255) {
         return this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u00B6_, i);
      } else {
         return sprqag.spr_uFEFF__u2014_ == 256 ? this.spr_u201C__u224B_/* $VF was: spr“≋ */(this.spr_u2022_, i) : null;
      }
   }

   private sprsyf spr_u201C__u224B_(sprsxf arg0, int arg1) {
      sprsyf var3 = new sprsyf(arg0);
      var3.spr_u244A__u224B_(arg1 * var3.spr_u252F__u2013_());
      return var3;
   }


    private static  byte[] spr_u2535__u224B_(String arg0) {
        int n;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int n2 = n = 0;
        while (n2 != arg0.length()) {
            if (arg0.charAt(n) != ',') {
                byteArrayOutputStream.write(arg0.charAt(n));
            }
            n2 = ++n;
        }
        return byteArrayOutputStream.toByteArray();
    }
}
