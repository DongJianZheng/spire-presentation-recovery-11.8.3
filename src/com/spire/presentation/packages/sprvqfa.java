package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public abstract class sprvqfa {
   public static Object spr_u2339__u2120_/* $VF was: spr⌹℠ */(Raster raster) {
      int i;
      switch (i = raster.getDataBuffer().getDataType()) {
         case 0:

            byte[] abyte = new byte[raster.getNumBands()];
            boolean flag3 = true;
            return abyte;
         case 1:
            short[] ashort = new short[raster.getNumBands()];
            boolean flag2 = true;
            return ashort;
         case 2:
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u00138\u0013<\n=]7\u001c'\u001cs\u001f&\u001b5\u0018!]'\u0004#\u0018i]"))
                  .append(i)
                  .toString()
            );
         case 3:
            int[] aint = new int[raster.getNumBands()];
            boolean flag1 = true;
            return aint;
         case 4:
            float[] afloat = new float[raster.getNumBands()];
            boolean flag = true;
            return afloat;
         case 5:
            double[] adouble = new double[raster.getNumBands()];
            boolean flag4 = true;
            return adouble;
      }
   }

   public static void spr_u201D__u2021__uFEFF__u2014_/* $VF was: spr”‡﻿— */(int[] aint, BufferedImage bufferedimage) {
      WritableRaster writableraster = bufferedimage.getRaster();
      int i = bufferedimage.getHeight();
      int j = bufferedimage.getWidth();
      switch (bufferedimage.getType()) {
         case 0:
         case 3:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:

            spr_u3028__u201C__uFEFF__u2014_/* $VF was: spr〨“﻿— */(bufferedimage, j, i, aint);
            return;
         case 1:
         case 2:
            spr_u2046__u2021__uFEFF__u2014_/* $VF was: spr⁆‡﻿— */(writableraster, aint);
            return;
         case 4:
            spr_u322F__u20E0__u201D__uFEFF__u2014_/* $VF was: spr㈯⃠”﻿— */(writableraster, aint);
            return;
         case 5:
            spr_u2102__u201C__uFEFF__u2014_/* $VF was: sprℂ“﻿— */(writableraster, j, i, aint);
            return;
         case 6:
            spr_u2510__u201D__uFEFF__u2014_/* $VF was: spr┐”﻿— */(writableraster, j, i, aint);
            return;
         default:
            String s = sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("V>f(s5`$f4#9n1d5#$z fp&#");
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = bufferedimage.getType();
            throw new IllegalArgumentException(String.format(s, aobject));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ 5;
      int l1 = 5 << 4 ^ 1 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static int[] spr_u222F__u2021__uFEFF__u2014_/* $VF was: spr∯‡﻿— */(BufferedImage bufferedimage) {
      WritableRaster writableraster = bufferedimage.getRaster();
      int i = bufferedimage.getHeight();
      int j;
      int[] aint1 = new int[(j = bufferedimage.getWidth()) * i];
      boolean flag = true;
      int[] aint = aint1;
      switch (bufferedimage.getType()) {
         case 0:
         case 3:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:

            spr_u203B__u201D__uFEFF__u2014_/* $VF was: spr※”﻿— */(bufferedimage, j, i, aint);
            return aint;
         case 1:
         case 2:
            spr_u222E__u201D__uFEFF__u2014_/* $VF was: spr∮”﻿— */(writableraster, aint);
            return aint;
         case 4:
            spr_u3004__u201C__uFEFF__u2014_/* $VF was: spr〄“﻿— */(writableraster, aint);
            return aint;
         case 5:
            spr_u2509__u201D__uFEFF__u2014_/* $VF was: spr┉”﻿— */(writableraster, j, i, aint);
            return aint;
         case 6:
            spr_u201D__u201D__uFEFF__u2014_/* $VF was: spr””﻿— */(writableraster, j, i, aint);
            return aint;
         default:
            String s = sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u00136\u0005#\u00180\t6\u0019s\u0014>\u001c4\u0018s\t*\r6]v\u000e");
            Object[] aobject = new Object[1];
            boolean flag1 = true;
            aobject[0] = bufferedimage.getType();
            throw new IllegalArgumentException(String.format(s, aobject));
      }
   }

   private static void spr_u222E__u201D__uFEFF__u2014_(java.awt.image.Raster arg0, int[] arg1) {
      java.awt.image.DataBuffer recoveredValue0 = ((java.awt.image.Raster)(arg0)).getDataBuffer();
      java.awt.image.DataBufferInt recoveredValue1 = (java.awt.image.DataBufferInt)(recoveredValue0);
      int[] recoveredValue2 = ((java.awt.image.DataBufferInt)(recoveredValue1)).getData();
      int recoveredValue3 = arg1.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(0), (java.lang.Object)(arg1), (int)(0), (int)(recoveredValue3));
      return;
   }

   private static void spr_u2046__u2021__uFEFF__u2014_(java.awt.image.Raster arg0, int[] arg1) {
      java.awt.image.DataBuffer recoveredValue0 = ((java.awt.image.Raster)(arg0)).getDataBuffer();
      java.awt.image.DataBufferInt recoveredValue1 = (java.awt.image.DataBufferInt)(recoveredValue0);
      int[] recoveredValue2 = ((java.awt.image.DataBufferInt)(recoveredValue1)).getData();
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = arg1.length;
      java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue3), (int)(0), (int)(recoveredValue4));
      return;
   }

   private static void spr_u322F__u20E0__u201D__uFEFF__u2014_(java.awt.image.Raster arg0, int[] arg1) {
      java.awt.image.DataBuffer recoveredValue0 = ((java.awt.image.Raster)(arg0)).getDataBuffer();
      java.awt.image.DataBufferInt recoveredValue1 = (java.awt.image.DataBufferInt)(recoveredValue0);
      int[] recoveredValue2 = ((java.awt.image.DataBufferInt)(recoveredValue1)).getData();
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = recoveredValue3.length;
         if (recoveredValue6 >= recoveredValue8) {
            return;
         } else {
            int recoveredValue9 = arg1[recoveredValue5];
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (recoveredValue9 >> 16);
            int recoveredValue12 = (recoveredValue11 & 255);
            int recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (recoveredValue10 >> 8);
            int recoveredValue15 = (recoveredValue14 & 255);
            int recoveredValue16 = recoveredValue15;
            int recoveredValue17 = (recoveredValue10 & 255);
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (recoveredValue18 << 16);
            int recoveredValue20 = (-16777216 | recoveredValue19);
            int recoveredValue21 = (recoveredValue16 << 8);
            int recoveredValue22 = (recoveredValue20 | recoveredValue21);
            int recoveredValue23 = (recoveredValue22 | recoveredValue13);
            int recoveredValue24 = recoveredValue23;
            int recoveredValue25 = recoveredValue5 + (1);
            recoveredValue3[recoveredValue5] = recoveredValue24;
            int recoveredValue26 = (int)(recoveredValue25);
            int recoveredValue27 = (int)(recoveredValue25);
            recoveredValue5 = recoveredValue26;
            recoveredValue6 = recoveredValue27;
            continue looprecoveredValue7;
         }
      }
   }

   private static void spr_u2509__u201D__uFEFF__u2014_(java.awt.image.Raster arg0, int arg1, int arg2, int[] arg3) {
      java.awt.image.DataBuffer recoveredValue0 = ((java.awt.image.Raster)(arg0)).getDataBuffer();
      java.awt.image.DataBufferByte recoveredValue1 = (java.awt.image.DataBufferByte)(recoveredValue0);
      byte[] recoveredValue2 = ((java.awt.image.DataBufferByte)(recoveredValue1)).getData();
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue4);
      int recoveredValue8 = (int)(recoveredValue5);
      int recoveredValue9 = (int)(recoveredValue6);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= arg2) {
            return;
         } else {
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue7);
            int recoveredValue14 = (int)(recoveredValue8);
            int recoveredValue15 = (int)(recoveredValue12);
            int recoveredValue16 = (int)(0);
            looprecoveredValue17: while (true) {
               if (recoveredValue16 >= arg1) {
                  int recoveredValue18 = recoveredValue9 + (1);
                  int recoveredValue19 = (int)(recoveredValue13);
                  int recoveredValue20 = (int)(recoveredValue14);
                  int recoveredValue21 = (int)(recoveredValue18);
                  int recoveredValue22 = (int)(recoveredValue18);
                  recoveredValue7 = recoveredValue19;
                  recoveredValue8 = recoveredValue20;
                  recoveredValue9 = recoveredValue21;
                  recoveredValue10 = recoveredValue22;
                  continue looprecoveredValue11;
               } else {
                  byte recoveredValue23 = recoveredValue3[recoveredValue14];
                  int recoveredValue24 = (recoveredValue23 & 255);
                  int recoveredValue25 = recoveredValue14 + (1);
                  int recoveredValue26 = recoveredValue24;
                  byte recoveredValue27 = recoveredValue3[recoveredValue25];
                  int recoveredValue28 = (recoveredValue27 & 255);
                  int recoveredValue29 = recoveredValue25 + (1);
                  int recoveredValue30 = recoveredValue28;
                  byte recoveredValue31 = recoveredValue3[recoveredValue29];
                  int recoveredValue32 = (recoveredValue31 & 255);
                  int recoveredValue33 = recoveredValue29 + (1);
                  int recoveredValue34 = recoveredValue32;
                  int recoveredValue35 = (recoveredValue34 << 16);
                  int recoveredValue36 = (-16777216 | recoveredValue35);
                  int recoveredValue37 = (recoveredValue30 << 8);
                  int recoveredValue38 = (recoveredValue36 | recoveredValue37);
                  int recoveredValue39 = (recoveredValue38 | recoveredValue26);
                  int recoveredValue40 = recoveredValue39;
                  int recoveredValue41 = recoveredValue13 + (1);
                  int recoveredValue42 = recoveredValue15 + (1);
                  arg3[recoveredValue13] = recoveredValue40;
                  int recoveredValue43 = (int)(recoveredValue41);
                  int recoveredValue44 = (int)(recoveredValue33);
                  int recoveredValue45 = (int)(recoveredValue42);
                  int recoveredValue46 = (int)(recoveredValue42);
                  recoveredValue13 = recoveredValue43;
                  recoveredValue14 = recoveredValue44;
                  recoveredValue15 = recoveredValue45;
                  recoveredValue16 = recoveredValue46;
                  continue looprecoveredValue17;
               }
            }
         }
      }
   }

   private static void spr_u3028__u201C__uFEFF__u2014_(java.awt.image.BufferedImage arg0, int arg1, int arg2, int[] arg3) {
      java.awt.image.ColorModel recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
      java.awt.image.ColorModel recoveredValue1 = recoveredValue0;
      java.awt.image.WritableRaster recoveredValue2 = ((java.awt.image.BufferedImage)(arg0)).getRaster();
      java.awt.image.WritableRaster recoveredValue3 = recoveredValue2;
      java.lang.Object recoveredValue4 = com.spire.presentation.packages.sprvqfa.spr_u2339__u2120_((java.awt.image.Raster)(recoveredValue2));
      java.lang.Object recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(recoveredValue7);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= arg2) {
            return;
         } else {
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue8);
            int recoveredValue14 = (int)(recoveredValue12);
            int recoveredValue15 = (int)(0);
            looprecoveredValue16: while (true) {
               if (recoveredValue15 >= arg1) {
                  int recoveredValue17 = recoveredValue9 + (1);
                  int recoveredValue18 = (int)(recoveredValue13);
                  int recoveredValue19 = (int)(recoveredValue17);
                  int recoveredValue20 = (int)(recoveredValue17);
                  recoveredValue8 = recoveredValue18;
                  recoveredValue9 = recoveredValue19;
                  recoveredValue10 = recoveredValue20;
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue21 = arg3[recoveredValue13];
                  int recoveredValue22 = recoveredValue21;
                  int recoveredValue23 = recoveredValue13 + (1);
                  int recoveredValue24 = recoveredValue14 + (1);
                  java.lang.Object recoveredValue25 = ((java.awt.image.ColorModel)(recoveredValue1)).getDataElements((int)(recoveredValue22), (java.lang.Object)(recoveredValue5));
                  ((java.awt.image.WritableRaster)(recoveredValue3)).setDataElements((int)(recoveredValue14), (int)(recoveredValue9), (java.lang.Object)(recoveredValue25));
                  int recoveredValue26 = (int)(recoveredValue23);
                  int recoveredValue27 = (int)(recoveredValue24);
                  int recoveredValue28 = (int)(recoveredValue24);
                  recoveredValue13 = recoveredValue26;
                  recoveredValue14 = recoveredValue27;
                  recoveredValue15 = recoveredValue28;
                  continue looprecoveredValue16;
               }
            }
         }
      }
   }

   private static void spr_u203B__u201D__uFEFF__u2014_(java.awt.image.BufferedImage arg0, int arg1, int arg2, int[] arg3) {
      java.awt.image.ColorModel recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
      java.awt.image.ColorModel recoveredValue1 = recoveredValue0;
      java.awt.image.WritableRaster recoveredValue2 = ((java.awt.image.BufferedImage)(arg0)).getRaster();
      java.awt.image.WritableRaster recoveredValue3 = recoveredValue2;
      java.lang.Object recoveredValue4 = com.spire.presentation.packages.sprvqfa.spr_u2339__u2120_((java.awt.image.Raster)(recoveredValue2));
      java.lang.Object recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(recoveredValue7);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= arg2) {
            return;
         } else {
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue8);
            int recoveredValue14 = (int)(recoveredValue12);
            int recoveredValue15 = (int)(0);
            looprecoveredValue16: while (true) {
               if (recoveredValue15 >= arg1) {
                  int recoveredValue17 = recoveredValue9 + (1);
                  int recoveredValue18 = (int)(recoveredValue13);
                  int recoveredValue19 = (int)(recoveredValue17);
                  int recoveredValue20 = (int)(recoveredValue17);
                  recoveredValue8 = recoveredValue18;
                  recoveredValue9 = recoveredValue19;
                  recoveredValue10 = recoveredValue20;
                  continue looprecoveredValue11;
               } else {
                  java.lang.Object recoveredValue21 = ((java.awt.image.Raster)(recoveredValue3)).getDataElements((int)(recoveredValue14), (int)(recoveredValue9), (java.lang.Object)(recoveredValue5));
                  int recoveredValue22 = ((java.awt.image.ColorModel)(recoveredValue1)).getRGB((java.lang.Object)(recoveredValue21));
                  int recoveredValue23 = recoveredValue22;
                  int recoveredValue24 = recoveredValue13 + (1);
                  int recoveredValue25 = recoveredValue14 + (1);
                  arg3[recoveredValue13] = recoveredValue23;
                  int recoveredValue26 = (int)(recoveredValue24);
                  int recoveredValue27 = (int)(recoveredValue25);
                  int recoveredValue28 = (int)(recoveredValue25);
                  recoveredValue13 = recoveredValue26;
                  recoveredValue14 = recoveredValue27;
                  recoveredValue15 = recoveredValue28;
                  continue looprecoveredValue16;
               }
            }
         }
      }
   }

   private static void spr_u2510__u201D__uFEFF__u2014_(java.awt.image.Raster arg0, int arg1, int arg2, int[] arg3) {
      java.awt.image.DataBuffer recoveredValue0 = ((java.awt.image.Raster)(arg0)).getDataBuffer();
      java.awt.image.DataBufferByte recoveredValue1 = (java.awt.image.DataBufferByte)(recoveredValue0);
      byte[] recoveredValue2 = ((java.awt.image.DataBufferByte)(recoveredValue1)).getData();
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue4);
      int recoveredValue8 = (int)(recoveredValue5);
      int recoveredValue9 = (int)(recoveredValue6);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= arg2) {
            return;
         } else {
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue7);
            int recoveredValue14 = (int)(recoveredValue8);
            int recoveredValue15 = (int)(recoveredValue12);
            int recoveredValue16 = (int)(0);
            looprecoveredValue17: while (true) {
               if (recoveredValue16 >= arg1) {
                  int recoveredValue18 = recoveredValue9 + (1);
                  int recoveredValue19 = (int)(recoveredValue13);
                  int recoveredValue20 = (int)(recoveredValue14);
                  int recoveredValue21 = (int)(recoveredValue18);
                  int recoveredValue22 = (int)(recoveredValue18);
                  recoveredValue7 = recoveredValue19;
                  recoveredValue8 = recoveredValue20;
                  recoveredValue9 = recoveredValue21;
                  recoveredValue10 = recoveredValue22;
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue23 = arg3[recoveredValue13];
                  int recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = recoveredValue13 + (1);
                  int recoveredValue26 = (recoveredValue23 >> 24);
                  int recoveredValue27 = (recoveredValue26 & 255);
                  byte recoveredValue28 = (byte)(recoveredValue27);
                  byte recoveredValue29 = recoveredValue28;
                  int recoveredValue30 = (recoveredValue24 >> 16);
                  int recoveredValue31 = (recoveredValue30 & 255);
                  byte recoveredValue32 = (byte)(recoveredValue31);
                  byte recoveredValue33 = recoveredValue32;
                  int recoveredValue34 = (recoveredValue24 >> 8);
                  int recoveredValue35 = (recoveredValue34 & 255);
                  byte recoveredValue36 = (byte)(recoveredValue35);
                  byte recoveredValue37 = recoveredValue36;
                  int recoveredValue38 = (recoveredValue24 & 255);
                  byte recoveredValue39 = (byte)(recoveredValue38);
                  byte recoveredValue40 = recoveredValue39;
                  int recoveredValue41 = recoveredValue14 + (1);
                  recoveredValue3[recoveredValue14] = recoveredValue29;
                  int recoveredValue42 = recoveredValue41 + (1);
                  recoveredValue3[recoveredValue41] = recoveredValue40;
                  int recoveredValue43 = recoveredValue42 + (1);
                  recoveredValue3[recoveredValue42] = recoveredValue37;
                  int recoveredValue44 = recoveredValue43 + (1);
                  int recoveredValue45 = recoveredValue15 + (1);
                  recoveredValue3[recoveredValue43] = recoveredValue33;
                  int recoveredValue46 = (int)(recoveredValue25);
                  int recoveredValue47 = (int)(recoveredValue44);
                  int recoveredValue48 = (int)(recoveredValue45);
                  int recoveredValue49 = (int)(recoveredValue45);
                  recoveredValue13 = recoveredValue46;
                  recoveredValue14 = recoveredValue47;
                  recoveredValue15 = recoveredValue48;
                  recoveredValue16 = recoveredValue49;
                  continue looprecoveredValue17;
               }
            }
         }
      }
   }

   private static void spr_u3004__u201C__uFEFF__u2014_(java.awt.image.Raster arg0, int[] arg1) {
      java.awt.image.DataBuffer recoveredValue0 = ((java.awt.image.Raster)(arg0)).getDataBuffer();
      java.awt.image.DataBufferInt recoveredValue1 = (java.awt.image.DataBufferInt)(recoveredValue0);
      int[] recoveredValue2 = ((java.awt.image.DataBufferInt)(recoveredValue1)).getData();
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = recoveredValue3.length;
         if (recoveredValue6 >= recoveredValue8) {
            return;
         } else {
            int recoveredValue9 = recoveredValue3[recoveredValue5];
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (recoveredValue9 >> 16);
            int recoveredValue12 = (recoveredValue11 & 255);
            int recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (recoveredValue10 >> 8);
            int recoveredValue15 = (recoveredValue14 & 255);
            int recoveredValue16 = recoveredValue15;
            int recoveredValue17 = (recoveredValue10 & 255);
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (recoveredValue18 << 16);
            int recoveredValue20 = (-16777216 | recoveredValue19);
            int recoveredValue21 = (recoveredValue16 << 8);
            int recoveredValue22 = (recoveredValue20 | recoveredValue21);
            int recoveredValue23 = (recoveredValue22 | recoveredValue13);
            int recoveredValue24 = recoveredValue23;
            int recoveredValue25 = recoveredValue5 + (1);
            arg1[recoveredValue5] = recoveredValue24;
            int recoveredValue26 = (int)(recoveredValue25);
            int recoveredValue27 = (int)(recoveredValue25);
            recoveredValue5 = recoveredValue26;
            recoveredValue6 = recoveredValue27;
            continue looprecoveredValue7;
         }
      }
   }

   private static void spr_u2102__u201C__uFEFF__u2014_(java.awt.image.Raster arg0, int arg1, int arg2, int[] arg3) {
      java.awt.image.DataBuffer recoveredValue0 = ((java.awt.image.Raster)(arg0)).getDataBuffer();
      java.awt.image.DataBufferByte recoveredValue1 = (java.awt.image.DataBufferByte)(recoveredValue0);
      byte[] recoveredValue2 = ((java.awt.image.DataBufferByte)(recoveredValue1)).getData();
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue4);
      int recoveredValue8 = (int)(recoveredValue5);
      int recoveredValue9 = (int)(recoveredValue6);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= arg2) {
            return;
         } else {
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue7);
            int recoveredValue14 = (int)(recoveredValue8);
            int recoveredValue15 = (int)(recoveredValue12);
            int recoveredValue16 = (int)(0);
            looprecoveredValue17: while (true) {
               if (recoveredValue16 >= arg1) {
                  int recoveredValue18 = recoveredValue9 + (1);
                  int recoveredValue19 = (int)(recoveredValue13);
                  int recoveredValue20 = (int)(recoveredValue14);
                  int recoveredValue21 = (int)(recoveredValue18);
                  int recoveredValue22 = (int)(recoveredValue18);
                  recoveredValue7 = recoveredValue19;
                  recoveredValue8 = recoveredValue20;
                  recoveredValue9 = recoveredValue21;
                  recoveredValue10 = recoveredValue22;
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue23 = arg3[recoveredValue13];
                  int recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = recoveredValue13 + (1);
                  int recoveredValue26 = (recoveredValue23 >> 16);
                  int recoveredValue27 = (recoveredValue26 & 255);
                  byte recoveredValue28 = (byte)(recoveredValue27);
                  byte recoveredValue29 = recoveredValue28;
                  int recoveredValue30 = (recoveredValue24 >> 8);
                  int recoveredValue31 = (recoveredValue30 & 255);
                  byte recoveredValue32 = (byte)(recoveredValue31);
                  byte recoveredValue33 = recoveredValue32;
                  int recoveredValue34 = (recoveredValue24 & 255);
                  byte recoveredValue35 = (byte)(recoveredValue34);
                  byte recoveredValue36 = recoveredValue35;
                  int recoveredValue37 = recoveredValue14 + (1);
                  recoveredValue3[recoveredValue14] = recoveredValue36;
                  int recoveredValue38 = recoveredValue37 + (1);
                  recoveredValue3[recoveredValue37] = recoveredValue33;
                  int recoveredValue39 = recoveredValue38 + (1);
                  int recoveredValue40 = recoveredValue15 + (1);
                  recoveredValue3[recoveredValue38] = recoveredValue29;
                  int recoveredValue41 = (int)(recoveredValue25);
                  int recoveredValue42 = (int)(recoveredValue39);
                  int recoveredValue43 = (int)(recoveredValue40);
                  int recoveredValue44 = (int)(recoveredValue40);
                  recoveredValue13 = recoveredValue41;
                  recoveredValue14 = recoveredValue42;
                  recoveredValue15 = recoveredValue43;
                  recoveredValue16 = recoveredValue44;
                  continue looprecoveredValue17;
               }
            }
         }
      }
   }

   private static void spr_u201D__u201D__uFEFF__u2014_(java.awt.image.Raster arg0, int arg1, int arg2, int[] arg3) {
      java.awt.image.DataBuffer recoveredValue0 = ((java.awt.image.Raster)(arg0)).getDataBuffer();
      java.awt.image.DataBufferByte recoveredValue1 = (java.awt.image.DataBufferByte)(recoveredValue0);
      byte[] recoveredValue2 = ((java.awt.image.DataBufferByte)(recoveredValue1)).getData();
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue4);
      int recoveredValue8 = (int)(recoveredValue5);
      int recoveredValue9 = (int)(recoveredValue6);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= arg2) {
            return;
         } else {
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue7);
            int recoveredValue14 = (int)(recoveredValue8);
            int recoveredValue15 = (int)(recoveredValue12);
            int recoveredValue16 = (int)(0);
            looprecoveredValue17: while (true) {
               if (recoveredValue16 >= arg1) {
                  int recoveredValue18 = recoveredValue9 + (1);
                  int recoveredValue19 = (int)(recoveredValue13);
                  int recoveredValue20 = (int)(recoveredValue14);
                  int recoveredValue21 = (int)(recoveredValue18);
                  int recoveredValue22 = (int)(recoveredValue18);
                  recoveredValue7 = recoveredValue19;
                  recoveredValue8 = recoveredValue20;
                  recoveredValue9 = recoveredValue21;
                  recoveredValue10 = recoveredValue22;
                  continue looprecoveredValue11;
               } else {
                  byte recoveredValue23 = recoveredValue3[recoveredValue14];
                  int recoveredValue24 = (recoveredValue23 & 255);
                  int recoveredValue25 = recoveredValue14 + (1);
                  int recoveredValue26 = recoveredValue24;
                  byte recoveredValue27 = recoveredValue3[recoveredValue25];
                  int recoveredValue28 = (recoveredValue27 & 255);
                  int recoveredValue29 = recoveredValue25 + (1);
                  int recoveredValue30 = recoveredValue28;
                  byte recoveredValue31 = recoveredValue3[recoveredValue29];
                  int recoveredValue32 = (recoveredValue31 & 255);
                  int recoveredValue33 = recoveredValue29 + (1);
                  int recoveredValue34 = recoveredValue32;
                  byte recoveredValue35 = recoveredValue3[recoveredValue33];
                  int recoveredValue36 = (recoveredValue35 & 255);
                  int recoveredValue37 = recoveredValue33 + (1);
                  int recoveredValue38 = recoveredValue36;
                  int recoveredValue39 = (recoveredValue26 << 24);
                  int recoveredValue40 = (recoveredValue38 << 16);
                  int recoveredValue41 = (recoveredValue39 | recoveredValue40);
                  int recoveredValue42 = (recoveredValue34 << 8);
                  int recoveredValue43 = (recoveredValue41 | recoveredValue42);
                  int recoveredValue44 = (recoveredValue43 | recoveredValue30);
                  int recoveredValue45 = recoveredValue44;
                  int recoveredValue46 = recoveredValue13 + (1);
                  int recoveredValue47 = recoveredValue15 + (1);
                  arg3[recoveredValue13] = recoveredValue45;
                  int recoveredValue48 = (int)(recoveredValue46);
                  int recoveredValue49 = (int)(recoveredValue37);
                  int recoveredValue50 = (int)(recoveredValue47);
                  int recoveredValue51 = (int)(recoveredValue47);
                  recoveredValue13 = recoveredValue48;
                  recoveredValue14 = recoveredValue49;
                  recoveredValue15 = recoveredValue50;
                  recoveredValue16 = recoveredValue51;
                  continue looprecoveredValue17;
               }
            }
         }
      }
   }
}
