package com.spire.presentation.packages;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;

public abstract class sprydga extends Charset {
   public int[] spr_u201D_;
   public int[][] spr_u2031_;

   @Override
   public boolean contains(Charset charset) {
      return this.getClass().isInstance(charset);
   }

   public static boolean spr_u2553__u2042__uFEFF__u2014_/* $VF was: spr╓⁂﻿— */() {
      float f;
      try {
         f = Float.parseFloat(
            System.getProperty(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\t\u001a\tB\u000b\u0000\t\u001f\u001bB\u001e\t\u001a\u001f\u0001\u0003\u0006"))
         );
      } catch (Exception exception) {
         return (f = 0.0F) >= 49.0;
      }

      return f >= 49.0;
   }

   @Override
   public CharsetEncoder newEncoder() {
      return new sprsxfa(this, this);
   }

   public static int[][] spr_u250D__u203B__uFEFF__u2014_/* $VF was: spr┍※﻿— */(int[] aint) {
      int[][] aint2 = new int[256][];
      boolean flag = true;
      int[][] aint1 = aint2;

      int i;
      for (int k = i = 0; k < 256; k = ++i) {
         int j;
         if ((j = aint[i]) > -1) {
            spr_u257E__u2042__uFEFF__u2014_/* $VF was: spr╾⁂﻿— */(aint1, j, i);
         }
      }

      return aint1;
   }

   public static int[] spr_u2122__u2042__uFEFF__u2014_/* $VF was: spr™⁂﻿— */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint4 = new int[aint.length];
      int l = 1;
      int[] aint3 = aint4;
      System.arraycopy(aint, 0, aint3, 0, aint.length);

      int i;
      for (int j = i = 0; j < aint1.length; j = i) {
         int k = aint1[i];
         l = aint2[i];
         i++;
         aint3[k] = l;
      }

      return aint3;
   }

   public static int[][] spr_u2022__u2042__uFEFF__u2014_/* $VF was: spr•⁂﻿— */(int[][] aint, int[] aint1, int[] aint2) {
      int i;
      for (int j = i = 0; j < aint1.length; j = i) {
         spr_u257E__u2042__uFEFF__u2014_/* $VF was: spr╾⁂﻿— */(aint, aint1[i], aint2[i++]);
      }

      return aint;
   }

   public sprydga(String s, String[] astring, int[] aint, int[][] aint1) {
      super(s, astring);
      this.spr_u201D_ = aint;
      this.spr_u2031_ = aint1;
   }

   @Override
   public CharsetDecoder newDecoder() {
      return new sprgega(this, this);
   }

   public static String spr_u250C__u203B__uFEFF__u2014_/* $VF was: spr┌※﻿— */(int[] aint) {
      int[][] aint1 = spr_u250D__u203B__uFEFF__u2014_/* $VF was: spr┍※﻿— */(aint);
      StringBuffer stringbuffer = new StringBuffer();
      int i = 0;
      stringbuffer.append(sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("%O7O?Xv]?U7WvR8O\rf\rfvx\u001ez\u0004d\u0002t\ty\u000fo\u0013\u001bk\u001b-1_"));
      int j = 0;

      for (int l = j; l < aint1.length; l = ++j) {
         int[] aint2;
         if ((aint2 = aint1[j]) == null) {
            if (i % 8 == 0 && ++i > 1) {
               stringbuffer.append(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("fa"));
            }

            stringbuffer.append(sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("U#W:\u0017v"));
         } else {
            if (i > 0) {
               stringbuffer.append(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("fa"));
            }

            i = 0;
            stringbuffer.append(sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u001by\u0014vS?\\>\u001b4B\"^v\u0006v\u000b."));
            if (j < 16) {
               stringbuffer.append('0');
            }

            stringbuffer.append(Integer.toHexString(j));
            stringbuffer.append(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("fa"));
            int k = 0;

            for (l = k; l < aint2.length; l = ++k) {
               if (aint2[k] == -1) {
                  l = k;
                  stringbuffer.append(sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bv\u0016g\u0017v"));
               } else {
                  stringbuffer.append(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0010"));
                  if (aint2[k] < 16) {
                     stringbuffer.append('0');
                  }

                  stringbuffer.append(Integer.toHexString(aint2[k])).append(sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017v"));
                  l = k;
               }

               if ((l + 1) % 8 == 0) {
                  stringbuffer.append(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("fa"));
               }
            }

            stringbuffer.append(sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0017v1_"));
         }
      }

      stringbuffer.append(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("fa\u0011S"));
      return stringbuffer.toString();
   }

   public static int[][] spr_u257E__u2042__uFEFF__u2014_/* $VF was: spr╾⁂﻿— */(int[][] aint, int i, int j) {
      int k = i >>> 8 & 0xFF;
      int l = i & 0xFF;
      int[] aint1 = aint[k];
      if (j <= -1) {
         if (aint1 != null) {
            aint1[l] = -1;
         }

         return aint;
      } else {
         if (aint1 == null) {
            int[] aint2 = new int[256];
            boolean flag = true;
            aint1 = aint2;

            int i1;
            for (int j1 = i1 = 0; j1 < aint1.length; j1 = i1) {
               aint1[i1++] = -1;
            }

            aint[k] = aint1;
         }

         aint1[l] = j;
         return aint;
      }
   }
}
