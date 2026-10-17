package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.color.ICC_ColorSpace;
import java.awt.image.ColorModel;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.plugins.jpeg.JPEGHuffmanTable;
import javax.imageio.plugins.jpeg.JPEGQTable;

public class sprxlea {
   public static final int spr_u2476_ = 12;
   public static final int spr_u2509_ = 206;
   public static final int spr_u233E_ = 6;
   public static final int spr_u2447_ = 196;
   public static final int spr_u246B_ = 201;
   public static final int spr_u233C_ = 198;
   public static final int spr_u2508_ = 238;
   public static final int spr_u2501_ = 4;
   public static final int spr_u2449_ = 220;
   public static final int spr_u2500_ = 231;
   public static final int spr_u2503_ = 254;
   public static final int spr_u2507_ = 199;
   public static final int spr_u2444_ = 205;
   public static final int spr_u2440_ = 0;
   public static final int spr_u2505_ = -1;
   public static final int spr_u2504_ = 230;
   public static final int spr_u250A_ = 216;
   public static final int spr_u250B_ = 203;
   public static final int spr_u250C_ = 11;
   public static final int spr_u2506_ = 234;
   public static final int spr_u250D_ = 194;
   public static final int spr_u2511_ = 218;
   public static final int spr_u2510_ = 7;
   public static final int spr_u244A_ = 212;
   public static final int spr_u222F_ = 236;
   public static final int[][] spr_u2242_;
   public static final int spr_u21C7_ = 229;
   public static final int spr_u21AE_ = 195;
   public static final int spr_u2247_ = 3;
   public static final int spr_u222D_ = 235;
   public static final float spr_u21A1_ = 0.75F;
   public static final int spr_u2328_ = 2;
   public static final int spr_u232E_ = 214;
   public static final int spr_u222B_ = 239;
   public static final int spr_u21C6_ = 1;
   public static final int spr_u06E9_ = 224;
   public static final int spr_u233A_ = 209;
   public static final int spr_u222C_ = 217;
   public static final int spr_u2326_ = 213;
   public static final int spr_u2243_ = 0;
   public static final int spr_u2327_ = 3;
   public static final int spr_u232B_ = 221;
   public static final int spr_u2339_ = 237;
   public static final int spr_u21A0_ = 1;
   public static final int spr_u233B_ = 2;
   public static final int spr_u224C_ = 228;
   public static final int spr_u232D_ = 210;
   public static final int spr_u222E_ = 193;
   public static final int spr_u232C_ = 222;
   public static final int spr_u224B_ = 207;
   public static final String spr_uFE34_ = "0.5";
   public static final int spr_u2042_ = 225;
   public static final int[] spr_u2030_;
   public static final int spr_uFE3C_ = 0;
   public static final int spr_u2023_ = 197;
   public static final int spr_u2013_ = 215;
   public static final int spr_uFEFF__u2014_ = 200;
   public static final int spr_u00AC_ = 208;
   public static final String spr_uFE3B_ = "Sun Microsystems, Inc.";
   public static final int spr_u203B_ = 226;
   public static final int spr_u00A7_ = 219;
   public static final int spr_u2046_ = 1;
   public static final int spr_u2122_ = 1;
   public static final int spr_u2021_ = 211;
   public static final int spr_u2022_ = 202;
   public static final int spr_u00AE_ = 192;
   public static final int spr_u00A9_ = 233;
   public static final int spr_u2019_ = 204;
   public static final int spr_u00B6_ = 2;
   public static final int spr_u201C_ = 227;
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 223;
   public static final String[] spr_u203C_;
   public static final int spr_u201D_ = 232;
   public static final int spr_u2031_ = 10;

   public static boolean spr_u251E__u00A9__uFEFF__u2014_/* $VF was: spr┞©﻿— */(ColorSpace colorspace) {
      boolean flag = false;
      if (colorspace instanceof ICC_ColorSpace
         && !colorspace.isCS_sRGB()
         && !colorspace.equals(ColorSpace.getInstance(1001))
         && !colorspace.equals(ColorSpace.getInstance(1003))
         && !colorspace.equals(ColorSpace.getInstance(1004))
         && !colorspace.equals(ColorSpace.getInstance(1002))) {
         flag = true;
      }

      return flag;
   }

   public static JPEGHuffmanTable[] spr_u2446__u00AC__uFEFF__u2014_/* $VF was: spr⑆¬﻿— */(boolean i) {
      JPEGHuffmanTable[] ajpeghuffmantable1 = new JPEGHuffmanTable[2];
      boolean flag = true;
      JPEGHuffmanTable[] ajpeghuffmantable = ajpeghuffmantable1;
      if (i) {
         ajpeghuffmantable[0] = JPEGHuffmanTable.StdDCLuminance;
         ajpeghuffmantable[1] = JPEGHuffmanTable.StdDCChrominance;
         return ajpeghuffmantable;
      } else {
         ajpeghuffmantable[0] = JPEGHuffmanTable.StdACLuminance;
         ajpeghuffmantable[1] = JPEGHuffmanTable.StdACChrominance;
         return ajpeghuffmantable;
      }
   }

   public static float spr_u252C__u00AC__uFEFF__u2014_/* $VF was: spr┬¬﻿— */(float f) {
      if (f <= 0.0F) {
         f = 0.01F;
      }

      if (f > 1.0F) {
         f = 1.0F;
      }

      float f1;
      float f2;
      return f < 0.5F ? (f1 = 0.5F / f) : (f2 = 2.0F - f * 2.0F);
   }

   public static JPEGQTable[] spr_u2121__u00AC__uFEFF__u2014_/* $VF was: spr℡¬﻿— */() {
      JPEGQTable[] ajpegqtable1 = new JPEGQTable[2];
      boolean flag = true;
      JPEGQTable[] ajpegqtable = ajpegqtable1;
      ajpegqtable[0] = JPEGQTable.K1Div2Luminance;
      ajpegqtable[1] = JPEGQTable.K2Div2Chrominance;
      return ajpegqtable;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0001N\u0016");
      astring[1] = sprato.spr_u2156__u201C_/* $VF was: spr⅖“ */("p0\u007f'");
      astring[2] = sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b[\u0016");
      astring[3] = sprato.spr_u2156__u201C_/* $VF was: spr⅖“ */("*j'");
      spr_u203C_ = astring;
      int[][] aint = new int[4][];
      flag = true;
      int[] aint2 = new int[1];
      boolean flag1 = true;
      aint2[0] = 0;
      aint[0] = aint2;
      int[] aint3 = new int[2];
      flag1 = true;
      aint3[0] = 0;
      aint3[1] = 1;
      aint[1] = aint3;
      int[] aint4 = new int[3];
      flag1 = true;
      aint4[0] = 0;
      aint4[1] = 1;
      aint4[2] = 2;
      aint[2] = aint4;
      int[] aint5 = new int[4];
      flag1 = true;
      aint5[0] = 0;
      aint5[1] = 1;
      aint5[2] = 2;
      aint5[3] = 3;
      aint[3] = aint5;
      spr_u2242_ = aint;
      int[] aint1 = new int[3];
      flag = true;
      aint1[0] = 2;
      aint1[1] = 1;
      aint1[2] = 0;
      spr_u2030_ = aint1;
   }

   public static boolean spr_u2506__u00A9__uFEFF__u2014_/* $VF was: spr┆©﻿— */(ImageTypeSpecifier imagetypespecifier, boolean i) {
      ColorModel colormodel;
      if ((colormodel = imagetypespecifier.getColorModel()).hasAlpha()) {
         return false;
      }

      int j;
      if ((j = imagetypespecifier.getNumComponents()) == 1) {
         return true;
      }

      if (j != 3) {
         return false;
      }

      if (i) {
         if (colormodel.getColorSpace().getType() == 5) {
            return true;
         }
      } else if (colormodel.getColorSpace().getType() == 3) {
         return true;
      }

      return false;
   }

   public static int spr_u2556__u00AC__uFEFF__u2014_/* $VF was: spr╖¬﻿— */(ImageTypeSpecifier imagetypespecifier, boolean i) {
      byte b0 = -1;
      switch (imagetypespecifier.getColorModel().getColorSpace().getType()) {
         case 3:

            boolean flag1 = true;
            return 1;
         case 5:
            return i ? 1 : 0;
         case 6:
            boolean flag = false;
            return 0;
         case 9:
            b0 = (byte)(i ? 2 : -1);
         case 4:
         case 7:
         case 8:
         default:
            return b0;
      }
   }
}
