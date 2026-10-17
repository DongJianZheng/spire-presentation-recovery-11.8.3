package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgmea;
import com.spire.presentation.packages.sprheea;
import com.spire.presentation.packages.sprreea;
import com.spire.presentation.packages.sprxmea;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.image.IndexColorModel;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;

public class sprhcea {
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 << 2 ^ 3;
      int k1 = 5 << 4 ^ 3 << 2 ^ 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 1;

      while (i1 >= 0) {
         j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static void spr_u2021__u00A9__uFEFF__u2014_/* $VF was: spr‡©﻿— */(BufferedImage bufferedimage, int i, ImageOutputStream imageoutputstream) throws IOException {
      ArrayList arraylist;
      (arraylist = new ArrayList(1)).add(bufferedimage);
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = i;
      boolean[] aboolean = new boolean[1];
      boolean flag1 = true;
      aboolean[0] = false;
      spr_u00B6__u00A9__uFEFF__u2014_/* $VF was: spr¶©﻿— */(arraylist, aint, aboolean, imageoutputstream);
   }

   public static void spr_u2444__u00AC__uFEFF__u2014_/* $VF was: spr⑄¬﻿— */(BufferedImage bufferedimage, int i, ImageOutputStream imageoutputstream) throws IOException {
      WritableRaster writableraster = bufferedimage.getAlphaRaster();
      if (bufferedimage.getColorModel() instanceof IndexColorModel && bufferedimage.getColorModel().hasAlpha()) {
         int i3 = bufferedimage.getWidth();
         int j3 = bufferedimage.getHeight();
         byte[] abyte4 = new byte[sprgmea.spr_u250B__u00A9__uFEFF__u2014_/* $VF was: spr┋©﻿— */(i3, i)];
         boolean flag1 = true;
         byte[] abyte2 = abyte4;
         IndexColorModel indexcolormodel = (IndexColorModel)bufferedimage.getColorModel();
         WritableRaster writableraster1 = bufferedimage.getRaster();

         int l3;
         for (int k5 = l3 = j3 - 1; k5 >= 0; k5 = l3) {
            int i4;
            for (int l5 = i4 = 0; l5 < i3; l5 = i4) {
               int i2 = i4 / 8;
               int j4 = i4 % 8;
               int k2 = ~indexcolormodel.getAlpha(writableraster1.getSample(i4, l3, 0)) & 1;
               byte b1 = spr_u2447__u00AC__uFEFF__u2014_/* $VF was: spr⑇¬﻿— */(abyte2[i2], j4, k2);
               i4++;
               abyte2[i2] = b1;
            }

            l3--;
            imageoutputstream.write(abyte2);
         }
      } else if (writableraster == null) {
         int j = bufferedimage.getHeight();
         int l;
         byte[] abyte5 = new byte[l = sprgmea.spr_u250B__u00A9__uFEFF__u2014_/* $VF was: spr┋©﻿— */(bufferedimage.getWidth(), i)];
         boolean flag = true;
         byte[] abyte = abyte5;

         int i1;
         for (int k4 = i1 = 0; k4 < l; k4 = i1) {
            abyte[i1++] = 0;
         }

         for (int l4 = i1 = j - 1; l4 >= 0; l4 = i1) {
            i1--;
            imageoutputstream.write(abyte);
         }
      } else {
         int l2 = bufferedimage.getWidth();
         int k = bufferedimage.getHeight();
         byte[] abyte3 = new byte[sprgmea.spr_u250B__u00A9__uFEFF__u2014_/* $VF was: spr┋©﻿— */(l2, 1)];
         byte b0 = 1;
         byte[] abyte1 = abyte3;

         int k3;
         for (int i5 = k3 = k - 1; i5 >= 0; i5 = k3) {
            int j1;
            for (int j5 = j1 = 0; j5 < l2; j5 = j1) {
               int k1 = j1 / 8;
               int l1 = j1 % 8;
               int j2 = ~writableraster.getSample(j1, k3, 0) & 1;
               b0 = spr_u2447__u00AC__uFEFF__u2014_/* $VF was: spr⑇¬﻿— */(abyte1[k1], l1, j2);
               j1++;
               abyte1[k1] = b0;
            }

            k3--;
            imageoutputstream.write(abyte1);
         }
      }

      imageoutputstream.flush();
   }

   public static void spr_u251B__u00A9__uFEFF__u2014_/* $VF was: spr┛©﻿— */(BufferedImage bufferedimage, ImageOutputStream imageoutputstream) throws IOException {
      spr_u2021__u00A9__uFEFF__u2014_/* $VF was: spr‡©﻿— */(bufferedimage, -1, imageoutputstream);
   }

   public static BufferedImage spr_u2020__u00AC__uFEFF__u2014_/* $VF was: spr†¬﻿— */(BufferedImage bufferedimage, int i) {
      BufferedImage bufferedimage1 = null;
      switch (i) {
         case 1:

            return sprxmea.spr_u2031__u00A9__uFEFF__u2014_/* $VF was: spr‱©﻿— */(bufferedimage);
         case 4:
            return sprxmea.spr_u2020__u00A9__uFEFF__u2014_/* $VF was: spr†©﻿— */(bufferedimage);
         case 8:
            return sprxmea.spr_u2517__u00A9__uFEFF__u2014_/* $VF was: spr┗©﻿— */(bufferedimage);
         case 24:
            int j;
            if ((j = bufferedimage.getColorModel().getPixelSize()) != 24 && j != 32) {
               return sprxmea.spr_u2153__u00AC__uFEFF__u2014_/* $VF was: spr⅓¬﻿— */(bufferedimage);
            }

            return bufferedimage;
         case 32:
            int k;
            if ((k = bufferedimage.getColorModel().getPixelSize()) == 24 || k == 32) {
               return bufferedimage;
            } else {
               bufferedimage1 = sprxmea.spr_u224B__u00AC__uFEFF__u2014_/* $VF was: spr≋¬﻿— */(bufferedimage);
            }
         default:
            return bufferedimage1;
      }
   }

   public static void spr_u00B6__u00A9__uFEFF__u2014_(java.util.List<java.awt.image.BufferedImage> arg0, int[] arg1, boolean[] arg2, javax.imageio.stream.ImageOutputStream arg3) throws java.io.IOException {
      int recoveredValue0 = ((java.util.List)(arg0)).size();
      int recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprhcea.spr_u322E__u20DE__u00AC__uFEFF__u2014_((int)(recoveredValue0), (int)(1), (javax.imageio.stream.ImageOutputStream)(arg3));
      int recoveredValue2 = (recoveredValue1 * 16);
      int recoveredValue3 = (6 + recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      java.util.ArrayList recoveredValue6 = new java.util.ArrayList((int)(recoveredValue1));
      java.util.ArrayList recoveredValue7 = recoveredValue6;
      java.util.ArrayList recoveredValue9 = new java.util.ArrayList((int)(recoveredValue1));
      java.util.ArrayList recoveredValue10 = recoveredValue9;
      java.lang.Object recoveredValue11 = null;
      if (arg2 == null) {
         java.lang.Object recoveredValue12 = null;
         int recoveredValue13 = 0;
         int recoveredValue14 = (int)(recoveredValue4);
         javax.imageio.ImageWriter recoveredValue15 = (javax.imageio.ImageWriter)((javax.imageio.ImageWriter)(recoveredValue12));
         int recoveredValue16 = (int)(recoveredValue13);
         int recoveredValue17 = (int)(0);
         looprecoveredValue18: while (true) {
            if (recoveredValue17 >= recoveredValue1) {
               int recoveredValue19 = 0;
               int recoveredValue20 = (int)(recoveredValue19);
               int recoveredValue21 = (int)(0);
               looprecoveredValue22: while (true) {
                  if (recoveredValue21 >= recoveredValue1) {
                     ((javax.imageio.stream.ImageOutputStream)(arg3)).flush();
                     return;
                  } else {
                     java.lang.Object recoveredValue23 = ((java.util.List)(arg0)).get((int)(recoveredValue20));
                     java.awt.image.BufferedImage recoveredValue24 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue23));
                     java.awt.image.BufferedImage recoveredValue25 = recoveredValue24;
                     java.lang.Object recoveredValue26 = ((java.util.List)(recoveredValue10)).get((int)(recoveredValue20));
                     java.awt.image.BufferedImage recoveredValue27 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue26));
                     java.awt.image.BufferedImage recoveredValue28 = recoveredValue27;
                     if (arg2 == null) {
                        java.lang.Object recoveredValue29 = ((java.util.List)(recoveredValue7)).get((int)(recoveredValue20));
                        com.spire.presentation.packages.sprheea recoveredValue30 = (com.spire.presentation.packages.sprheea)((java.lang.Object)(recoveredValue29));
                        com.spire.presentation.packages.sprheea recoveredValue31 = recoveredValue30;
                        ((com.spire.presentation.packages.sprheea)(recoveredValue30)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                        short recoveredValue32 = ((com.spire.presentation.packages.sprheea)(recoveredValue30)).spr_u2022_;
                        if (recoveredValue32 > 8) {
                           com.spire.presentation.packages.sprhcea.spr_u3004__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue28), (com.spire.presentation.packages.sprheea)(recoveredValue31), (javax.imageio.stream.ImageOutputStream)(arg3));
                           if (arg1 != null) {
                              int recoveredValue33 = arg1[recoveredValue20];
                              com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue25), (int)(recoveredValue33), (javax.imageio.stream.ImageOutputStream)(arg3));
                              int recoveredValue34 = recoveredValue20 + (1);
                              int recoveredValue35 = (int)(recoveredValue34);
                              int recoveredValue36 = (int)(recoveredValue34);
                              recoveredValue20 = recoveredValue35;
                              recoveredValue21 = recoveredValue36;
                              continue looprecoveredValue22;
                           } else {
                              short recoveredValue37 = ((com.spire.presentation.packages.sprheea)(recoveredValue31)).spr_u2022_;
                              com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue25), (int)(recoveredValue37), (javax.imageio.stream.ImageOutputStream)(arg3));
                              int recoveredValue38 = recoveredValue20 + (1);
                              int recoveredValue39 = (int)(recoveredValue38);
                              int recoveredValue40 = (int)(recoveredValue38);
                              recoveredValue20 = recoveredValue39;
                              recoveredValue21 = recoveredValue40;
                              continue looprecoveredValue22;
                           }
                        } else {
                           java.awt.image.ColorModel recoveredValue41 = ((java.awt.image.BufferedImage)(recoveredValue28)).getColorModel();
                           java.awt.image.IndexColorModel recoveredValue42 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue41));
                           java.awt.image.IndexColorModel recoveredValue43 = recoveredValue42;
                           com.spire.presentation.packages.sprgmea.spr_u2505__u00AC__uFEFF__u2014_((java.awt.image.IndexColorModel)(recoveredValue42), (javax.imageio.stream.ImageOutputStream)(arg3));
                           com.spire.presentation.packages.sprhcea.spr_u3004__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue28), (com.spire.presentation.packages.sprheea)(recoveredValue31), (javax.imageio.stream.ImageOutputStream)(arg3));
                           if (arg1 != null) {
                              int recoveredValue44 = arg1[recoveredValue20];
                              com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue25), (int)(recoveredValue44), (javax.imageio.stream.ImageOutputStream)(arg3));
                              int recoveredValue45 = recoveredValue20 + (1);
                              int recoveredValue46 = (int)(recoveredValue45);
                              int recoveredValue47 = (int)(recoveredValue45);
                              recoveredValue20 = recoveredValue46;
                              recoveredValue21 = recoveredValue47;
                              continue looprecoveredValue22;
                           } else {
                              short recoveredValue48 = ((com.spire.presentation.packages.sprheea)(recoveredValue31)).spr_u2022_;
                              com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue25), (int)(recoveredValue48), (javax.imageio.stream.ImageOutputStream)(arg3));
                              int recoveredValue49 = recoveredValue20 + (1);
                              int recoveredValue50 = (int)(recoveredValue49);
                              int recoveredValue51 = (int)(recoveredValue49);
                              recoveredValue20 = recoveredValue50;
                              recoveredValue21 = recoveredValue51;
                              continue looprecoveredValue22;
                           }
                        }
                     } else {
                        boolean recoveredValue52 = arg2[recoveredValue20];
                        if ((recoveredValue52 ? 1 : 0) != 0) {
                           java.lang.Object recoveredValue53 = ((java.util.List)(recoveredValue11)).get((int)(recoveredValue20));
                           byte[] recoveredValue54 = (byte[])((java.lang.Object)(recoveredValue53));
                           byte[] recoveredValue55 = recoveredValue54;
                           ((javax.imageio.stream.ImageOutputStream)(arg3)).write((byte[])(recoveredValue55));
                           int recoveredValue56 = recoveredValue20 + (1);
                           int recoveredValue57 = (int)(recoveredValue56);
                           int recoveredValue58 = (int)(recoveredValue56);
                           recoveredValue20 = recoveredValue57;
                           recoveredValue21 = recoveredValue58;
                           continue looprecoveredValue22;
                        } else {
                           java.lang.Object recoveredValue59 = ((java.util.List)(recoveredValue7)).get((int)(recoveredValue20));
                           com.spire.presentation.packages.sprheea recoveredValue60 = (com.spire.presentation.packages.sprheea)((java.lang.Object)(recoveredValue59));
                           com.spire.presentation.packages.sprheea recoveredValue61 = recoveredValue60;
                           ((com.spire.presentation.packages.sprheea)(recoveredValue60)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                           short recoveredValue62 = ((com.spire.presentation.packages.sprheea)(recoveredValue60)).spr_u2022_;
                           if (recoveredValue62 > 8) {
                              com.spire.presentation.packages.sprhcea.spr_u3004__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue28), (com.spire.presentation.packages.sprheea)(recoveredValue61), (javax.imageio.stream.ImageOutputStream)(arg3));
                              if (arg1 != null) {
                                 int recoveredValue63 = arg1[recoveredValue20];
                                 com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue25), (int)(recoveredValue63), (javax.imageio.stream.ImageOutputStream)(arg3));
                                 int recoveredValue64 = recoveredValue20 + (1);
                                 int recoveredValue65 = (int)(recoveredValue64);
                                 int recoveredValue66 = (int)(recoveredValue64);
                                 recoveredValue20 = recoveredValue65;
                                 recoveredValue21 = recoveredValue66;
                                 continue looprecoveredValue22;
                              } else {
                                 short recoveredValue67 = ((com.spire.presentation.packages.sprheea)(recoveredValue61)).spr_u2022_;
                                 com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue25), (int)(recoveredValue67), (javax.imageio.stream.ImageOutputStream)(arg3));
                                 int recoveredValue68 = recoveredValue20 + (1);
                                 int recoveredValue69 = (int)(recoveredValue68);
                                 int recoveredValue70 = (int)(recoveredValue68);
                                 recoveredValue20 = recoveredValue69;
                                 recoveredValue21 = recoveredValue70;
                                 continue looprecoveredValue22;
                              }
                           } else {
                              java.awt.image.ColorModel recoveredValue71 = ((java.awt.image.BufferedImage)(recoveredValue28)).getColorModel();
                              java.awt.image.IndexColorModel recoveredValue72 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue71));
                              java.awt.image.IndexColorModel recoveredValue73 = recoveredValue72;
                              com.spire.presentation.packages.sprgmea.spr_u2505__u00AC__uFEFF__u2014_((java.awt.image.IndexColorModel)(recoveredValue72), (javax.imageio.stream.ImageOutputStream)(arg3));
                              com.spire.presentation.packages.sprhcea.spr_u3004__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue28), (com.spire.presentation.packages.sprheea)(recoveredValue61), (javax.imageio.stream.ImageOutputStream)(arg3));
                              if (arg1 != null) {
                                 int recoveredValue74 = arg1[recoveredValue20];
                                 com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue25), (int)(recoveredValue74), (javax.imageio.stream.ImageOutputStream)(arg3));
                                 int recoveredValue75 = recoveredValue20 + (1);
                                 int recoveredValue76 = (int)(recoveredValue75);
                                 int recoveredValue77 = (int)(recoveredValue75);
                                 recoveredValue20 = recoveredValue76;
                                 recoveredValue21 = recoveredValue77;
                                 continue looprecoveredValue22;
                              } else {
                                 short recoveredValue78 = ((com.spire.presentation.packages.sprheea)(recoveredValue61)).spr_u2022_;
                                 com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue25), (int)(recoveredValue78), (javax.imageio.stream.ImageOutputStream)(arg3));
                                 int recoveredValue79 = recoveredValue20 + (1);
                                 int recoveredValue80 = (int)(recoveredValue79);
                                 int recoveredValue81 = (int)(recoveredValue79);
                                 recoveredValue20 = recoveredValue80;
                                 recoveredValue21 = recoveredValue81;
                                 continue looprecoveredValue22;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue82 = ((java.util.List)(arg0)).get((int)(recoveredValue16));
               java.awt.image.BufferedImage recoveredValue83 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue82));
               java.awt.image.BufferedImage recoveredValue84 = recoveredValue83;
               if (arg1 != null) {
                  int recoveredValue85 = arg1[recoveredValue16];
                  int recoveredValue86 = recoveredValue85;
                  if (recoveredValue86 != -1) {
                     java.awt.image.BufferedImage recoveredValue87 = com.spire.presentation.packages.sprhcea.spr_u2020__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue84), (int)(recoveredValue86));
                     java.awt.image.BufferedImage recoveredValue88 = recoveredValue87;
                     boolean recoveredValue89 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue88));
                     com.spire.presentation.packages.sprheea recoveredValue90 = com.spire.presentation.packages.sprgmea.spr_u2582__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue88), (int)(0), (int)(0));
                     com.spire.presentation.packages.sprheea recoveredValue91 = recoveredValue90;
                     com.spire.presentation.packages.sprreea recoveredValue92 = com.spire.presentation.packages.sprhcea.spr_u21C7__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprheea)(recoveredValue90));
                     com.spire.presentation.packages.sprreea recoveredValue93 = recoveredValue92;
                     if (arg2 == null) {
                        int recoveredValue94 = ((com.spire.presentation.packages.sprheea)(recoveredValue91)).spr_u2020_;
                        int recoveredValue95 = (recoveredValue94 * 2);
                        ((com.spire.presentation.packages.sprheea)(recoveredValue91)).spr_u2020_ = recoveredValue95;
                        ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u00B6_ = recoveredValue14;
                        int recoveredValue96 = ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u201C_;
                        int recoveredValue97 = (recoveredValue14 + recoveredValue96);
                        int recoveredValue98 = recoveredValue97;
                        int recoveredValue99 = recoveredValue16 + (1);
                        ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                        boolean recoveredValue100 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue91));
                        int recoveredValue101 = (int)(recoveredValue98);
                        javax.imageio.ImageWriter recoveredValue102 = (javax.imageio.ImageWriter)(recoveredValue15);
                        int recoveredValue103 = (int)(recoveredValue99);
                        int recoveredValue104 = (int)(recoveredValue99);
                        recoveredValue14 = recoveredValue101;
                        recoveredValue15 = recoveredValue102;
                        recoveredValue16 = recoveredValue103;
                        recoveredValue17 = recoveredValue104;
                        continue looprecoveredValue18;
                     } else {
                        boolean recoveredValue105 = arg2[recoveredValue16];
                        if ((recoveredValue105 ? 1 : 0) == 0) {
                           boolean recoveredValue106 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(null));
                           int recoveredValue107 = ((com.spire.presentation.packages.sprheea)(recoveredValue91)).spr_u2020_;
                           int recoveredValue108 = (recoveredValue107 * 2);
                           ((com.spire.presentation.packages.sprheea)(recoveredValue91)).spr_u2020_ = recoveredValue108;
                           ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u00B6_ = recoveredValue14;
                           int recoveredValue109 = ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u201C_;
                           int recoveredValue110 = (recoveredValue14 + recoveredValue109);
                           int recoveredValue111 = recoveredValue110;
                           int recoveredValue112 = recoveredValue16 + (1);
                           ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                           boolean recoveredValue113 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue91));
                           int recoveredValue114 = (int)(recoveredValue111);
                           javax.imageio.ImageWriter recoveredValue115 = (javax.imageio.ImageWriter)(recoveredValue15);
                           int recoveredValue116 = (int)(recoveredValue112);
                           int recoveredValue117 = (int)(recoveredValue112);
                           recoveredValue14 = recoveredValue114;
                           recoveredValue15 = recoveredValue115;
                           recoveredValue16 = recoveredValue116;
                           recoveredValue17 = recoveredValue117;
                           continue looprecoveredValue18;
                        } else {
                           if (recoveredValue15 != null) {
                              byte[] recoveredValue118 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue15), (java.awt.image.BufferedImage)(recoveredValue88));
                              byte[] recoveredValue119 = recoveredValue118;
                              boolean recoveredValue120 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(recoveredValue119));
                              int recoveredValue121 = recoveredValue119.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u201C_ = recoveredValue121;
                              int recoveredValue122 = ((com.spire.presentation.packages.sprheea)(recoveredValue91)).spr_u2020_;
                              int recoveredValue123 = (recoveredValue122 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue91)).spr_u2020_ = recoveredValue123;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u00B6_ = recoveredValue14;
                              int recoveredValue124 = ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u201C_;
                              int recoveredValue125 = (recoveredValue14 + recoveredValue124);
                              int recoveredValue126 = recoveredValue125;
                              int recoveredValue127 = recoveredValue16 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue128 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue91));
                              int recoveredValue129 = (int)(recoveredValue126);
                              javax.imageio.ImageWriter recoveredValue130 = (javax.imageio.ImageWriter)(recoveredValue15);
                              int recoveredValue131 = (int)(recoveredValue127);
                              int recoveredValue132 = (int)(recoveredValue127);
                              recoveredValue14 = recoveredValue129;
                              recoveredValue15 = recoveredValue130;
                              recoveredValue16 = recoveredValue131;
                              recoveredValue17 = recoveredValue132;
                              continue looprecoveredValue18;
                           } else {
                              javax.imageio.ImageWriter recoveredValue133 = com.spire.presentation.packages.sprhcea.spr_u2542__u00AC__uFEFF__u2014_();
                              javax.imageio.ImageWriter recoveredValue134 = recoveredValue133;
                              byte[] recoveredValue135 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue134), (java.awt.image.BufferedImage)(recoveredValue88));
                              byte[] recoveredValue136 = recoveredValue135;
                              boolean recoveredValue137 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(recoveredValue136));
                              int recoveredValue138 = recoveredValue136.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u201C_ = recoveredValue138;
                              int recoveredValue139 = ((com.spire.presentation.packages.sprheea)(recoveredValue91)).spr_u2020_;
                              int recoveredValue140 = (recoveredValue139 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue91)).spr_u2020_ = recoveredValue140;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u00B6_ = recoveredValue14;
                              int recoveredValue141 = ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u201C_;
                              int recoveredValue142 = (recoveredValue14 + recoveredValue141);
                              int recoveredValue143 = recoveredValue142;
                              int recoveredValue144 = recoveredValue16 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue93)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue145 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue91));
                              int recoveredValue146 = (int)(recoveredValue143);
                              javax.imageio.ImageWriter recoveredValue147 = (javax.imageio.ImageWriter)(recoveredValue134);
                              int recoveredValue148 = (int)(recoveredValue144);
                              int recoveredValue149 = (int)(recoveredValue144);
                              recoveredValue14 = recoveredValue146;
                              recoveredValue15 = recoveredValue147;
                              recoveredValue16 = recoveredValue148;
                              recoveredValue17 = recoveredValue149;
                              continue looprecoveredValue18;
                           }
                        }
                     }
                  } else {
                     java.awt.image.BufferedImage recoveredValue150 = recoveredValue84;
                     boolean recoveredValue151 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue150));
                     com.spire.presentation.packages.sprheea recoveredValue152 = com.spire.presentation.packages.sprgmea.spr_u2582__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue150), (int)(0), (int)(0));
                     com.spire.presentation.packages.sprheea recoveredValue153 = recoveredValue152;
                     com.spire.presentation.packages.sprreea recoveredValue154 = com.spire.presentation.packages.sprhcea.spr_u21C7__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprheea)(recoveredValue152));
                     com.spire.presentation.packages.sprreea recoveredValue155 = recoveredValue154;
                     if (arg2 == null) {
                        int recoveredValue156 = ((com.spire.presentation.packages.sprheea)(recoveredValue153)).spr_u2020_;
                        int recoveredValue157 = (recoveredValue156 * 2);
                        ((com.spire.presentation.packages.sprheea)(recoveredValue153)).spr_u2020_ = recoveredValue157;
                        ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u00B6_ = recoveredValue14;
                        int recoveredValue158 = ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u201C_;
                        int recoveredValue159 = (recoveredValue14 + recoveredValue158);
                        int recoveredValue160 = recoveredValue159;
                        int recoveredValue161 = recoveredValue16 + (1);
                        ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                        boolean recoveredValue162 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue153));
                        int recoveredValue163 = (int)(recoveredValue160);
                        javax.imageio.ImageWriter recoveredValue164 = (javax.imageio.ImageWriter)(recoveredValue15);
                        int recoveredValue165 = (int)(recoveredValue161);
                        int recoveredValue166 = (int)(recoveredValue161);
                        recoveredValue14 = recoveredValue163;
                        recoveredValue15 = recoveredValue164;
                        recoveredValue16 = recoveredValue165;
                        recoveredValue17 = recoveredValue166;
                        continue looprecoveredValue18;
                     } else {
                        boolean recoveredValue167 = arg2[recoveredValue16];
                        if ((recoveredValue167 ? 1 : 0) == 0) {
                           boolean recoveredValue168 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(null));
                           int recoveredValue169 = ((com.spire.presentation.packages.sprheea)(recoveredValue153)).spr_u2020_;
                           int recoveredValue170 = (recoveredValue169 * 2);
                           ((com.spire.presentation.packages.sprheea)(recoveredValue153)).spr_u2020_ = recoveredValue170;
                           ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u00B6_ = recoveredValue14;
                           int recoveredValue171 = ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u201C_;
                           int recoveredValue172 = (recoveredValue14 + recoveredValue171);
                           int recoveredValue173 = recoveredValue172;
                           int recoveredValue174 = recoveredValue16 + (1);
                           ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                           boolean recoveredValue175 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue153));
                           int recoveredValue176 = (int)(recoveredValue173);
                           javax.imageio.ImageWriter recoveredValue177 = (javax.imageio.ImageWriter)(recoveredValue15);
                           int recoveredValue178 = (int)(recoveredValue174);
                           int recoveredValue179 = (int)(recoveredValue174);
                           recoveredValue14 = recoveredValue176;
                           recoveredValue15 = recoveredValue177;
                           recoveredValue16 = recoveredValue178;
                           recoveredValue17 = recoveredValue179;
                           continue looprecoveredValue18;
                        } else {
                           if (recoveredValue15 != null) {
                              byte[] recoveredValue180 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue15), (java.awt.image.BufferedImage)(recoveredValue150));
                              byte[] recoveredValue181 = recoveredValue180;
                              boolean recoveredValue182 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(recoveredValue181));
                              int recoveredValue183 = recoveredValue181.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u201C_ = recoveredValue183;
                              int recoveredValue184 = ((com.spire.presentation.packages.sprheea)(recoveredValue153)).spr_u2020_;
                              int recoveredValue185 = (recoveredValue184 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue153)).spr_u2020_ = recoveredValue185;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u00B6_ = recoveredValue14;
                              int recoveredValue186 = ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u201C_;
                              int recoveredValue187 = (recoveredValue14 + recoveredValue186);
                              int recoveredValue188 = recoveredValue187;
                              int recoveredValue189 = recoveredValue16 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue190 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue153));
                              int recoveredValue191 = (int)(recoveredValue188);
                              javax.imageio.ImageWriter recoveredValue192 = (javax.imageio.ImageWriter)(recoveredValue15);
                              int recoveredValue193 = (int)(recoveredValue189);
                              int recoveredValue194 = (int)(recoveredValue189);
                              recoveredValue14 = recoveredValue191;
                              recoveredValue15 = recoveredValue192;
                              recoveredValue16 = recoveredValue193;
                              recoveredValue17 = recoveredValue194;
                              continue looprecoveredValue18;
                           } else {
                              javax.imageio.ImageWriter recoveredValue195 = com.spire.presentation.packages.sprhcea.spr_u2542__u00AC__uFEFF__u2014_();
                              javax.imageio.ImageWriter recoveredValue196 = recoveredValue195;
                              byte[] recoveredValue197 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue196), (java.awt.image.BufferedImage)(recoveredValue150));
                              byte[] recoveredValue198 = recoveredValue197;
                              boolean recoveredValue199 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(recoveredValue198));
                              int recoveredValue200 = recoveredValue198.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u201C_ = recoveredValue200;
                              int recoveredValue201 = ((com.spire.presentation.packages.sprheea)(recoveredValue153)).spr_u2020_;
                              int recoveredValue202 = (recoveredValue201 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue153)).spr_u2020_ = recoveredValue202;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u00B6_ = recoveredValue14;
                              int recoveredValue203 = ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u201C_;
                              int recoveredValue204 = (recoveredValue14 + recoveredValue203);
                              int recoveredValue205 = recoveredValue204;
                              int recoveredValue206 = recoveredValue16 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue155)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue207 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue153));
                              int recoveredValue208 = (int)(recoveredValue205);
                              javax.imageio.ImageWriter recoveredValue209 = (javax.imageio.ImageWriter)(recoveredValue196);
                              int recoveredValue210 = (int)(recoveredValue206);
                              int recoveredValue211 = (int)(recoveredValue206);
                              recoveredValue14 = recoveredValue208;
                              recoveredValue15 = recoveredValue209;
                              recoveredValue16 = recoveredValue210;
                              recoveredValue17 = recoveredValue211;
                              continue looprecoveredValue18;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue212 = -1;
                  if (recoveredValue212 != -1) {
                     java.awt.image.BufferedImage recoveredValue213 = com.spire.presentation.packages.sprhcea.spr_u2020__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue84), (int)(recoveredValue212));
                     java.awt.image.BufferedImage recoveredValue214 = recoveredValue213;
                     boolean recoveredValue215 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue214));
                     com.spire.presentation.packages.sprheea recoveredValue216 = com.spire.presentation.packages.sprgmea.spr_u2582__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue214), (int)(0), (int)(0));
                     com.spire.presentation.packages.sprheea recoveredValue217 = recoveredValue216;
                     com.spire.presentation.packages.sprreea recoveredValue218 = com.spire.presentation.packages.sprhcea.spr_u21C7__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprheea)(recoveredValue216));
                     com.spire.presentation.packages.sprreea recoveredValue219 = recoveredValue218;
                     if (arg2 == null) {
                        int recoveredValue220 = ((com.spire.presentation.packages.sprheea)(recoveredValue217)).spr_u2020_;
                        int recoveredValue221 = (recoveredValue220 * 2);
                        ((com.spire.presentation.packages.sprheea)(recoveredValue217)).spr_u2020_ = recoveredValue221;
                        ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u00B6_ = recoveredValue14;
                        int recoveredValue222 = ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u201C_;
                        int recoveredValue223 = (recoveredValue14 + recoveredValue222);
                        int recoveredValue224 = recoveredValue223;
                        int recoveredValue225 = recoveredValue16 + (1);
                        ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                        boolean recoveredValue226 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue217));
                        int recoveredValue227 = (int)(recoveredValue224);
                        javax.imageio.ImageWriter recoveredValue228 = (javax.imageio.ImageWriter)(recoveredValue15);
                        int recoveredValue229 = (int)(recoveredValue225);
                        int recoveredValue230 = (int)(recoveredValue225);
                        recoveredValue14 = recoveredValue227;
                        recoveredValue15 = recoveredValue228;
                        recoveredValue16 = recoveredValue229;
                        recoveredValue17 = recoveredValue230;
                        continue looprecoveredValue18;
                     } else {
                        boolean recoveredValue231 = arg2[recoveredValue16];
                        if ((recoveredValue231 ? 1 : 0) == 0) {
                           boolean recoveredValue232 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(null));
                           int recoveredValue233 = ((com.spire.presentation.packages.sprheea)(recoveredValue217)).spr_u2020_;
                           int recoveredValue234 = (recoveredValue233 * 2);
                           ((com.spire.presentation.packages.sprheea)(recoveredValue217)).spr_u2020_ = recoveredValue234;
                           ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u00B6_ = recoveredValue14;
                           int recoveredValue235 = ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u201C_;
                           int recoveredValue236 = (recoveredValue14 + recoveredValue235);
                           int recoveredValue237 = recoveredValue236;
                           int recoveredValue238 = recoveredValue16 + (1);
                           ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                           boolean recoveredValue239 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue217));
                           int recoveredValue240 = (int)(recoveredValue237);
                           javax.imageio.ImageWriter recoveredValue241 = (javax.imageio.ImageWriter)(recoveredValue15);
                           int recoveredValue242 = (int)(recoveredValue238);
                           int recoveredValue243 = (int)(recoveredValue238);
                           recoveredValue14 = recoveredValue240;
                           recoveredValue15 = recoveredValue241;
                           recoveredValue16 = recoveredValue242;
                           recoveredValue17 = recoveredValue243;
                           continue looprecoveredValue18;
                        } else {
                           if (recoveredValue15 != null) {
                              byte[] recoveredValue244 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue15), (java.awt.image.BufferedImage)(recoveredValue214));
                              byte[] recoveredValue245 = recoveredValue244;
                              boolean recoveredValue246 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(recoveredValue245));
                              int recoveredValue247 = recoveredValue245.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u201C_ = recoveredValue247;
                              int recoveredValue248 = ((com.spire.presentation.packages.sprheea)(recoveredValue217)).spr_u2020_;
                              int recoveredValue249 = (recoveredValue248 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue217)).spr_u2020_ = recoveredValue249;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u00B6_ = recoveredValue14;
                              int recoveredValue250 = ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u201C_;
                              int recoveredValue251 = (recoveredValue14 + recoveredValue250);
                              int recoveredValue252 = recoveredValue251;
                              int recoveredValue253 = recoveredValue16 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue254 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue217));
                              int recoveredValue255 = (int)(recoveredValue252);
                              javax.imageio.ImageWriter recoveredValue256 = (javax.imageio.ImageWriter)(recoveredValue15);
                              int recoveredValue257 = (int)(recoveredValue253);
                              int recoveredValue258 = (int)(recoveredValue253);
                              recoveredValue14 = recoveredValue255;
                              recoveredValue15 = recoveredValue256;
                              recoveredValue16 = recoveredValue257;
                              recoveredValue17 = recoveredValue258;
                              continue looprecoveredValue18;
                           } else {
                              javax.imageio.ImageWriter recoveredValue259 = com.spire.presentation.packages.sprhcea.spr_u2542__u00AC__uFEFF__u2014_();
                              javax.imageio.ImageWriter recoveredValue260 = recoveredValue259;
                              byte[] recoveredValue261 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue260), (java.awt.image.BufferedImage)(recoveredValue214));
                              byte[] recoveredValue262 = recoveredValue261;
                              boolean recoveredValue263 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(recoveredValue262));
                              int recoveredValue264 = recoveredValue262.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u201C_ = recoveredValue264;
                              int recoveredValue265 = ((com.spire.presentation.packages.sprheea)(recoveredValue217)).spr_u2020_;
                              int recoveredValue266 = (recoveredValue265 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue217)).spr_u2020_ = recoveredValue266;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u00B6_ = recoveredValue14;
                              int recoveredValue267 = ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u201C_;
                              int recoveredValue268 = (recoveredValue14 + recoveredValue267);
                              int recoveredValue269 = recoveredValue268;
                              int recoveredValue270 = recoveredValue16 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue219)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue271 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue217));
                              int recoveredValue272 = (int)(recoveredValue269);
                              javax.imageio.ImageWriter recoveredValue273 = (javax.imageio.ImageWriter)(recoveredValue260);
                              int recoveredValue274 = (int)(recoveredValue270);
                              int recoveredValue275 = (int)(recoveredValue270);
                              recoveredValue14 = recoveredValue272;
                              recoveredValue15 = recoveredValue273;
                              recoveredValue16 = recoveredValue274;
                              recoveredValue17 = recoveredValue275;
                              continue looprecoveredValue18;
                           }
                        }
                     }
                  } else {
                     java.awt.image.BufferedImage recoveredValue276 = recoveredValue84;
                     boolean recoveredValue277 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue276));
                     com.spire.presentation.packages.sprheea recoveredValue278 = com.spire.presentation.packages.sprgmea.spr_u2582__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue276), (int)(0), (int)(0));
                     com.spire.presentation.packages.sprheea recoveredValue279 = recoveredValue278;
                     com.spire.presentation.packages.sprreea recoveredValue280 = com.spire.presentation.packages.sprhcea.spr_u21C7__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprheea)(recoveredValue278));
                     com.spire.presentation.packages.sprreea recoveredValue281 = recoveredValue280;
                     if (arg2 == null) {
                        int recoveredValue282 = ((com.spire.presentation.packages.sprheea)(recoveredValue279)).spr_u2020_;
                        int recoveredValue283 = (recoveredValue282 * 2);
                        ((com.spire.presentation.packages.sprheea)(recoveredValue279)).spr_u2020_ = recoveredValue283;
                        ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u00B6_ = recoveredValue14;
                        int recoveredValue284 = ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u201C_;
                        int recoveredValue285 = (recoveredValue14 + recoveredValue284);
                        int recoveredValue286 = recoveredValue285;
                        int recoveredValue287 = recoveredValue16 + (1);
                        ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                        boolean recoveredValue288 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue279));
                        int recoveredValue289 = (int)(recoveredValue286);
                        javax.imageio.ImageWriter recoveredValue290 = (javax.imageio.ImageWriter)(recoveredValue15);
                        int recoveredValue291 = (int)(recoveredValue287);
                        int recoveredValue292 = (int)(recoveredValue287);
                        recoveredValue14 = recoveredValue289;
                        recoveredValue15 = recoveredValue290;
                        recoveredValue16 = recoveredValue291;
                        recoveredValue17 = recoveredValue292;
                        continue looprecoveredValue18;
                     } else {
                        boolean recoveredValue293 = arg2[recoveredValue16];
                        if ((recoveredValue293 ? 1 : 0) == 0) {
                           boolean recoveredValue294 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(null));
                           int recoveredValue295 = ((com.spire.presentation.packages.sprheea)(recoveredValue279)).spr_u2020_;
                           int recoveredValue296 = (recoveredValue295 * 2);
                           ((com.spire.presentation.packages.sprheea)(recoveredValue279)).spr_u2020_ = recoveredValue296;
                           ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u00B6_ = recoveredValue14;
                           int recoveredValue297 = ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u201C_;
                           int recoveredValue298 = (recoveredValue14 + recoveredValue297);
                           int recoveredValue299 = recoveredValue298;
                           int recoveredValue300 = recoveredValue16 + (1);
                           ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                           boolean recoveredValue301 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue279));
                           int recoveredValue302 = (int)(recoveredValue299);
                           javax.imageio.ImageWriter recoveredValue303 = (javax.imageio.ImageWriter)(recoveredValue15);
                           int recoveredValue304 = (int)(recoveredValue300);
                           int recoveredValue305 = (int)(recoveredValue300);
                           recoveredValue14 = recoveredValue302;
                           recoveredValue15 = recoveredValue303;
                           recoveredValue16 = recoveredValue304;
                           recoveredValue17 = recoveredValue305;
                           continue looprecoveredValue18;
                        } else {
                           if (recoveredValue15 != null) {
                              byte[] recoveredValue306 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue15), (java.awt.image.BufferedImage)(recoveredValue276));
                              byte[] recoveredValue307 = recoveredValue306;
                              boolean recoveredValue308 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(recoveredValue307));
                              int recoveredValue309 = recoveredValue307.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u201C_ = recoveredValue309;
                              int recoveredValue310 = ((com.spire.presentation.packages.sprheea)(recoveredValue279)).spr_u2020_;
                              int recoveredValue311 = (recoveredValue310 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue279)).spr_u2020_ = recoveredValue311;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u00B6_ = recoveredValue14;
                              int recoveredValue312 = ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u201C_;
                              int recoveredValue313 = (recoveredValue14 + recoveredValue312);
                              int recoveredValue314 = recoveredValue313;
                              int recoveredValue315 = recoveredValue16 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue316 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue279));
                              int recoveredValue317 = (int)(recoveredValue314);
                              javax.imageio.ImageWriter recoveredValue318 = (javax.imageio.ImageWriter)(recoveredValue15);
                              int recoveredValue319 = (int)(recoveredValue315);
                              int recoveredValue320 = (int)(recoveredValue315);
                              recoveredValue14 = recoveredValue317;
                              recoveredValue15 = recoveredValue318;
                              recoveredValue16 = recoveredValue319;
                              recoveredValue17 = recoveredValue320;
                              continue looprecoveredValue18;
                           } else {
                              javax.imageio.ImageWriter recoveredValue321 = com.spire.presentation.packages.sprhcea.spr_u2542__u00AC__uFEFF__u2014_();
                              javax.imageio.ImageWriter recoveredValue322 = recoveredValue321;
                              byte[] recoveredValue323 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue322), (java.awt.image.BufferedImage)(recoveredValue276));
                              byte[] recoveredValue324 = recoveredValue323;
                              boolean recoveredValue325 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(recoveredValue324));
                              int recoveredValue326 = recoveredValue324.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u201C_ = recoveredValue326;
                              int recoveredValue327 = ((com.spire.presentation.packages.sprheea)(recoveredValue279)).spr_u2020_;
                              int recoveredValue328 = (recoveredValue327 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue279)).spr_u2020_ = recoveredValue328;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u00B6_ = recoveredValue14;
                              int recoveredValue329 = ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u201C_;
                              int recoveredValue330 = (recoveredValue14 + recoveredValue329);
                              int recoveredValue331 = recoveredValue330;
                              int recoveredValue332 = recoveredValue16 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue281)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue333 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue279));
                              int recoveredValue334 = (int)(recoveredValue331);
                              javax.imageio.ImageWriter recoveredValue335 = (javax.imageio.ImageWriter)(recoveredValue322);
                              int recoveredValue336 = (int)(recoveredValue332);
                              int recoveredValue337 = (int)(recoveredValue332);
                              recoveredValue14 = recoveredValue334;
                              recoveredValue15 = recoveredValue335;
                              recoveredValue16 = recoveredValue336;
                              recoveredValue17 = recoveredValue337;
                              continue looprecoveredValue18;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         java.util.ArrayList recoveredValue339 = new java.util.ArrayList((int)(recoveredValue1));
         java.util.ArrayList recoveredValue340 = recoveredValue339;
         java.lang.Object recoveredValue341 = null;
         int recoveredValue342 = 0;
         int recoveredValue343 = (int)(recoveredValue4);
         javax.imageio.ImageWriter recoveredValue344 = (javax.imageio.ImageWriter)((javax.imageio.ImageWriter)(recoveredValue341));
         int recoveredValue345 = (int)(recoveredValue342);
         int recoveredValue346 = (int)(0);
         looprecoveredValue347: while (true) {
            if (recoveredValue346 >= recoveredValue1) {
               int recoveredValue348 = 0;
               int recoveredValue349 = (int)(recoveredValue348);
               int recoveredValue350 = (int)(0);
               looprecoveredValue351: while (true) {
                  if (recoveredValue350 >= recoveredValue1) {
                     ((javax.imageio.stream.ImageOutputStream)(arg3)).flush();
                     return;
                  } else {
                     java.lang.Object recoveredValue352 = ((java.util.List)(arg0)).get((int)(recoveredValue349));
                     java.awt.image.BufferedImage recoveredValue353 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue352));
                     java.awt.image.BufferedImage recoveredValue354 = recoveredValue353;
                     java.lang.Object recoveredValue355 = ((java.util.List)(recoveredValue10)).get((int)(recoveredValue349));
                     java.awt.image.BufferedImage recoveredValue356 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue355));
                     java.awt.image.BufferedImage recoveredValue357 = recoveredValue356;
                     if (arg2 == null) {
                        java.lang.Object recoveredValue358 = ((java.util.List)(recoveredValue7)).get((int)(recoveredValue349));
                        com.spire.presentation.packages.sprheea recoveredValue359 = (com.spire.presentation.packages.sprheea)((java.lang.Object)(recoveredValue358));
                        com.spire.presentation.packages.sprheea recoveredValue360 = recoveredValue359;
                        ((com.spire.presentation.packages.sprheea)(recoveredValue359)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                        short recoveredValue361 = ((com.spire.presentation.packages.sprheea)(recoveredValue359)).spr_u2022_;
                        if (recoveredValue361 > 8) {
                           com.spire.presentation.packages.sprhcea.spr_u3004__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue357), (com.spire.presentation.packages.sprheea)(recoveredValue360), (javax.imageio.stream.ImageOutputStream)(arg3));
                           if (arg1 != null) {
                              int recoveredValue362 = arg1[recoveredValue349];
                              com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue354), (int)(recoveredValue362), (javax.imageio.stream.ImageOutputStream)(arg3));
                              int recoveredValue363 = recoveredValue349 + (1);
                              int recoveredValue364 = (int)(recoveredValue363);
                              int recoveredValue365 = (int)(recoveredValue363);
                              recoveredValue349 = recoveredValue364;
                              recoveredValue350 = recoveredValue365;
                              continue looprecoveredValue351;
                           } else {
                              short recoveredValue366 = ((com.spire.presentation.packages.sprheea)(recoveredValue360)).spr_u2022_;
                              com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue354), (int)(recoveredValue366), (javax.imageio.stream.ImageOutputStream)(arg3));
                              int recoveredValue367 = recoveredValue349 + (1);
                              int recoveredValue368 = (int)(recoveredValue367);
                              int recoveredValue369 = (int)(recoveredValue367);
                              recoveredValue349 = recoveredValue368;
                              recoveredValue350 = recoveredValue369;
                              continue looprecoveredValue351;
                           }
                        } else {
                           java.awt.image.ColorModel recoveredValue370 = ((java.awt.image.BufferedImage)(recoveredValue357)).getColorModel();
                           java.awt.image.IndexColorModel recoveredValue371 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue370));
                           java.awt.image.IndexColorModel recoveredValue372 = recoveredValue371;
                           com.spire.presentation.packages.sprgmea.spr_u2505__u00AC__uFEFF__u2014_((java.awt.image.IndexColorModel)(recoveredValue371), (javax.imageio.stream.ImageOutputStream)(arg3));
                           com.spire.presentation.packages.sprhcea.spr_u3004__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue357), (com.spire.presentation.packages.sprheea)(recoveredValue360), (javax.imageio.stream.ImageOutputStream)(arg3));
                           if (arg1 != null) {
                              int recoveredValue373 = arg1[recoveredValue349];
                              com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue354), (int)(recoveredValue373), (javax.imageio.stream.ImageOutputStream)(arg3));
                              int recoveredValue374 = recoveredValue349 + (1);
                              int recoveredValue375 = (int)(recoveredValue374);
                              int recoveredValue376 = (int)(recoveredValue374);
                              recoveredValue349 = recoveredValue375;
                              recoveredValue350 = recoveredValue376;
                              continue looprecoveredValue351;
                           } else {
                              short recoveredValue377 = ((com.spire.presentation.packages.sprheea)(recoveredValue360)).spr_u2022_;
                              com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue354), (int)(recoveredValue377), (javax.imageio.stream.ImageOutputStream)(arg3));
                              int recoveredValue378 = recoveredValue349 + (1);
                              int recoveredValue379 = (int)(recoveredValue378);
                              int recoveredValue380 = (int)(recoveredValue378);
                              recoveredValue349 = recoveredValue379;
                              recoveredValue350 = recoveredValue380;
                              continue looprecoveredValue351;
                           }
                        }
                     } else {
                        boolean recoveredValue381 = arg2[recoveredValue349];
                        if ((recoveredValue381 ? 1 : 0) != 0) {
                           java.lang.Object recoveredValue382 = ((java.util.List)(recoveredValue340)).get((int)(recoveredValue349));
                           byte[] recoveredValue383 = (byte[])((java.lang.Object)(recoveredValue382));
                           byte[] recoveredValue384 = recoveredValue383;
                           ((javax.imageio.stream.ImageOutputStream)(arg3)).write((byte[])(recoveredValue384));
                           int recoveredValue385 = recoveredValue349 + (1);
                           int recoveredValue386 = (int)(recoveredValue385);
                           int recoveredValue387 = (int)(recoveredValue385);
                           recoveredValue349 = recoveredValue386;
                           recoveredValue350 = recoveredValue387;
                           continue looprecoveredValue351;
                        } else {
                           java.lang.Object recoveredValue388 = ((java.util.List)(recoveredValue7)).get((int)(recoveredValue349));
                           com.spire.presentation.packages.sprheea recoveredValue389 = (com.spire.presentation.packages.sprheea)((java.lang.Object)(recoveredValue388));
                           com.spire.presentation.packages.sprheea recoveredValue390 = recoveredValue389;
                           ((com.spire.presentation.packages.sprheea)(recoveredValue389)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                           short recoveredValue391 = ((com.spire.presentation.packages.sprheea)(recoveredValue389)).spr_u2022_;
                           if (recoveredValue391 > 8) {
                              com.spire.presentation.packages.sprhcea.spr_u3004__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue357), (com.spire.presentation.packages.sprheea)(recoveredValue390), (javax.imageio.stream.ImageOutputStream)(arg3));
                              if (arg1 != null) {
                                 int recoveredValue392 = arg1[recoveredValue349];
                                 com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue354), (int)(recoveredValue392), (javax.imageio.stream.ImageOutputStream)(arg3));
                                 int recoveredValue393 = recoveredValue349 + (1);
                                 int recoveredValue394 = (int)(recoveredValue393);
                                 int recoveredValue395 = (int)(recoveredValue393);
                                 recoveredValue349 = recoveredValue394;
                                 recoveredValue350 = recoveredValue395;
                                 continue looprecoveredValue351;
                              } else {
                                 short recoveredValue396 = ((com.spire.presentation.packages.sprheea)(recoveredValue390)).spr_u2022_;
                                 com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue354), (int)(recoveredValue396), (javax.imageio.stream.ImageOutputStream)(arg3));
                                 int recoveredValue397 = recoveredValue349 + (1);
                                 int recoveredValue398 = (int)(recoveredValue397);
                                 int recoveredValue399 = (int)(recoveredValue397);
                                 recoveredValue349 = recoveredValue398;
                                 recoveredValue350 = recoveredValue399;
                                 continue looprecoveredValue351;
                              }
                           } else {
                              java.awt.image.ColorModel recoveredValue400 = ((java.awt.image.BufferedImage)(recoveredValue357)).getColorModel();
                              java.awt.image.IndexColorModel recoveredValue401 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue400));
                              java.awt.image.IndexColorModel recoveredValue402 = recoveredValue401;
                              com.spire.presentation.packages.sprgmea.spr_u2505__u00AC__uFEFF__u2014_((java.awt.image.IndexColorModel)(recoveredValue401), (javax.imageio.stream.ImageOutputStream)(arg3));
                              com.spire.presentation.packages.sprhcea.spr_u3004__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue357), (com.spire.presentation.packages.sprheea)(recoveredValue390), (javax.imageio.stream.ImageOutputStream)(arg3));
                              if (arg1 != null) {
                                 int recoveredValue403 = arg1[recoveredValue349];
                                 com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue354), (int)(recoveredValue403), (javax.imageio.stream.ImageOutputStream)(arg3));
                                 int recoveredValue404 = recoveredValue349 + (1);
                                 int recoveredValue405 = (int)(recoveredValue404);
                                 int recoveredValue406 = (int)(recoveredValue404);
                                 recoveredValue349 = recoveredValue405;
                                 recoveredValue350 = recoveredValue406;
                                 continue looprecoveredValue351;
                              } else {
                                 short recoveredValue407 = ((com.spire.presentation.packages.sprheea)(recoveredValue390)).spr_u2022_;
                                 com.spire.presentation.packages.sprhcea.spr_u2444__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue354), (int)(recoveredValue407), (javax.imageio.stream.ImageOutputStream)(arg3));
                                 int recoveredValue408 = recoveredValue349 + (1);
                                 int recoveredValue409 = (int)(recoveredValue408);
                                 int recoveredValue410 = (int)(recoveredValue408);
                                 recoveredValue349 = recoveredValue409;
                                 recoveredValue350 = recoveredValue410;
                                 continue looprecoveredValue351;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue411 = ((java.util.List)(arg0)).get((int)(recoveredValue345));
               java.awt.image.BufferedImage recoveredValue412 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue411));
               java.awt.image.BufferedImage recoveredValue413 = recoveredValue412;
               if (arg1 != null) {
                  int recoveredValue414 = arg1[recoveredValue345];
                  int recoveredValue415 = recoveredValue414;
                  if (recoveredValue415 != -1) {
                     java.awt.image.BufferedImage recoveredValue416 = com.spire.presentation.packages.sprhcea.spr_u2020__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue413), (int)(recoveredValue415));
                     java.awt.image.BufferedImage recoveredValue417 = recoveredValue416;
                     boolean recoveredValue418 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue417));
                     com.spire.presentation.packages.sprheea recoveredValue419 = com.spire.presentation.packages.sprgmea.spr_u2582__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue417), (int)(0), (int)(0));
                     com.spire.presentation.packages.sprheea recoveredValue420 = recoveredValue419;
                     com.spire.presentation.packages.sprreea recoveredValue421 = com.spire.presentation.packages.sprhcea.spr_u21C7__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprheea)(recoveredValue419));
                     com.spire.presentation.packages.sprreea recoveredValue422 = recoveredValue421;
                     if (arg2 == null) {
                        int recoveredValue423 = ((com.spire.presentation.packages.sprheea)(recoveredValue420)).spr_u2020_;
                        int recoveredValue424 = (recoveredValue423 * 2);
                        ((com.spire.presentation.packages.sprheea)(recoveredValue420)).spr_u2020_ = recoveredValue424;
                        ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u00B6_ = recoveredValue343;
                        int recoveredValue425 = ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u201C_;
                        int recoveredValue426 = (recoveredValue343 + recoveredValue425);
                        int recoveredValue427 = recoveredValue426;
                        int recoveredValue428 = recoveredValue345 + (1);
                        ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                        boolean recoveredValue429 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue420));
                        int recoveredValue430 = (int)(recoveredValue427);
                        javax.imageio.ImageWriter recoveredValue431 = (javax.imageio.ImageWriter)(recoveredValue344);
                        int recoveredValue432 = (int)(recoveredValue428);
                        int recoveredValue433 = (int)(recoveredValue428);
                        recoveredValue343 = recoveredValue430;
                        recoveredValue344 = recoveredValue431;
                        recoveredValue345 = recoveredValue432;
                        recoveredValue346 = recoveredValue433;
                        continue looprecoveredValue347;
                     } else {
                        boolean recoveredValue434 = arg2[recoveredValue345];
                        if ((recoveredValue434 ? 1 : 0) == 0) {
                           boolean recoveredValue435 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(null));
                           int recoveredValue436 = ((com.spire.presentation.packages.sprheea)(recoveredValue420)).spr_u2020_;
                           int recoveredValue437 = (recoveredValue436 * 2);
                           ((com.spire.presentation.packages.sprheea)(recoveredValue420)).spr_u2020_ = recoveredValue437;
                           ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u00B6_ = recoveredValue343;
                           int recoveredValue438 = ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u201C_;
                           int recoveredValue439 = (recoveredValue343 + recoveredValue438);
                           int recoveredValue440 = recoveredValue439;
                           int recoveredValue441 = recoveredValue345 + (1);
                           ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                           boolean recoveredValue442 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue420));
                           int recoveredValue443 = (int)(recoveredValue440);
                           javax.imageio.ImageWriter recoveredValue444 = (javax.imageio.ImageWriter)(recoveredValue344);
                           int recoveredValue445 = (int)(recoveredValue441);
                           int recoveredValue446 = (int)(recoveredValue441);
                           recoveredValue343 = recoveredValue443;
                           recoveredValue344 = recoveredValue444;
                           recoveredValue345 = recoveredValue445;
                           recoveredValue346 = recoveredValue446;
                           continue looprecoveredValue347;
                        } else {
                           if (recoveredValue344 != null) {
                              byte[] recoveredValue447 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue344), (java.awt.image.BufferedImage)(recoveredValue417));
                              byte[] recoveredValue448 = recoveredValue447;
                              boolean recoveredValue449 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(recoveredValue448));
                              int recoveredValue450 = recoveredValue448.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u201C_ = recoveredValue450;
                              int recoveredValue451 = ((com.spire.presentation.packages.sprheea)(recoveredValue420)).spr_u2020_;
                              int recoveredValue452 = (recoveredValue451 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue420)).spr_u2020_ = recoveredValue452;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u00B6_ = recoveredValue343;
                              int recoveredValue453 = ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u201C_;
                              int recoveredValue454 = (recoveredValue343 + recoveredValue453);
                              int recoveredValue455 = recoveredValue454;
                              int recoveredValue456 = recoveredValue345 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue457 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue420));
                              int recoveredValue458 = (int)(recoveredValue455);
                              javax.imageio.ImageWriter recoveredValue459 = (javax.imageio.ImageWriter)(recoveredValue344);
                              int recoveredValue460 = (int)(recoveredValue456);
                              int recoveredValue461 = (int)(recoveredValue456);
                              recoveredValue343 = recoveredValue458;
                              recoveredValue344 = recoveredValue459;
                              recoveredValue345 = recoveredValue460;
                              recoveredValue346 = recoveredValue461;
                              continue looprecoveredValue347;
                           } else {
                              javax.imageio.ImageWriter recoveredValue462 = com.spire.presentation.packages.sprhcea.spr_u2542__u00AC__uFEFF__u2014_();
                              javax.imageio.ImageWriter recoveredValue463 = recoveredValue462;
                              byte[] recoveredValue464 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue463), (java.awt.image.BufferedImage)(recoveredValue417));
                              byte[] recoveredValue465 = recoveredValue464;
                              boolean recoveredValue466 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(recoveredValue465));
                              int recoveredValue467 = recoveredValue465.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u201C_ = recoveredValue467;
                              int recoveredValue468 = ((com.spire.presentation.packages.sprheea)(recoveredValue420)).spr_u2020_;
                              int recoveredValue469 = (recoveredValue468 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue420)).spr_u2020_ = recoveredValue469;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u00B6_ = recoveredValue343;
                              int recoveredValue470 = ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u201C_;
                              int recoveredValue471 = (recoveredValue343 + recoveredValue470);
                              int recoveredValue472 = recoveredValue471;
                              int recoveredValue473 = recoveredValue345 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue422)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue474 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue420));
                              int recoveredValue475 = (int)(recoveredValue472);
                              javax.imageio.ImageWriter recoveredValue476 = (javax.imageio.ImageWriter)(recoveredValue463);
                              int recoveredValue477 = (int)(recoveredValue473);
                              int recoveredValue478 = (int)(recoveredValue473);
                              recoveredValue343 = recoveredValue475;
                              recoveredValue344 = recoveredValue476;
                              recoveredValue345 = recoveredValue477;
                              recoveredValue346 = recoveredValue478;
                              continue looprecoveredValue347;
                           }
                        }
                     }
                  } else {
                     java.awt.image.BufferedImage recoveredValue479 = recoveredValue413;
                     boolean recoveredValue480 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue479));
                     com.spire.presentation.packages.sprheea recoveredValue481 = com.spire.presentation.packages.sprgmea.spr_u2582__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue479), (int)(0), (int)(0));
                     com.spire.presentation.packages.sprheea recoveredValue482 = recoveredValue481;
                     com.spire.presentation.packages.sprreea recoveredValue483 = com.spire.presentation.packages.sprhcea.spr_u21C7__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprheea)(recoveredValue481));
                     com.spire.presentation.packages.sprreea recoveredValue484 = recoveredValue483;
                     if (arg2 == null) {
                        int recoveredValue485 = ((com.spire.presentation.packages.sprheea)(recoveredValue482)).spr_u2020_;
                        int recoveredValue486 = (recoveredValue485 * 2);
                        ((com.spire.presentation.packages.sprheea)(recoveredValue482)).spr_u2020_ = recoveredValue486;
                        ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u00B6_ = recoveredValue343;
                        int recoveredValue487 = ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u201C_;
                        int recoveredValue488 = (recoveredValue343 + recoveredValue487);
                        int recoveredValue489 = recoveredValue488;
                        int recoveredValue490 = recoveredValue345 + (1);
                        ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                        boolean recoveredValue491 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue482));
                        int recoveredValue492 = (int)(recoveredValue489);
                        javax.imageio.ImageWriter recoveredValue493 = (javax.imageio.ImageWriter)(recoveredValue344);
                        int recoveredValue494 = (int)(recoveredValue490);
                        int recoveredValue495 = (int)(recoveredValue490);
                        recoveredValue343 = recoveredValue492;
                        recoveredValue344 = recoveredValue493;
                        recoveredValue345 = recoveredValue494;
                        recoveredValue346 = recoveredValue495;
                        continue looprecoveredValue347;
                     } else {
                        boolean recoveredValue496 = arg2[recoveredValue345];
                        if ((recoveredValue496 ? 1 : 0) == 0) {
                           boolean recoveredValue497 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(null));
                           int recoveredValue498 = ((com.spire.presentation.packages.sprheea)(recoveredValue482)).spr_u2020_;
                           int recoveredValue499 = (recoveredValue498 * 2);
                           ((com.spire.presentation.packages.sprheea)(recoveredValue482)).spr_u2020_ = recoveredValue499;
                           ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u00B6_ = recoveredValue343;
                           int recoveredValue500 = ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u201C_;
                           int recoveredValue501 = (recoveredValue343 + recoveredValue500);
                           int recoveredValue502 = recoveredValue501;
                           int recoveredValue503 = recoveredValue345 + (1);
                           ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                           boolean recoveredValue504 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue482));
                           int recoveredValue505 = (int)(recoveredValue502);
                           javax.imageio.ImageWriter recoveredValue506 = (javax.imageio.ImageWriter)(recoveredValue344);
                           int recoveredValue507 = (int)(recoveredValue503);
                           int recoveredValue508 = (int)(recoveredValue503);
                           recoveredValue343 = recoveredValue505;
                           recoveredValue344 = recoveredValue506;
                           recoveredValue345 = recoveredValue507;
                           recoveredValue346 = recoveredValue508;
                           continue looprecoveredValue347;
                        } else {
                           if (recoveredValue344 != null) {
                              byte[] recoveredValue509 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue344), (java.awt.image.BufferedImage)(recoveredValue479));
                              byte[] recoveredValue510 = recoveredValue509;
                              boolean recoveredValue511 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(recoveredValue510));
                              int recoveredValue512 = recoveredValue510.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u201C_ = recoveredValue512;
                              int recoveredValue513 = ((com.spire.presentation.packages.sprheea)(recoveredValue482)).spr_u2020_;
                              int recoveredValue514 = (recoveredValue513 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue482)).spr_u2020_ = recoveredValue514;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u00B6_ = recoveredValue343;
                              int recoveredValue515 = ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u201C_;
                              int recoveredValue516 = (recoveredValue343 + recoveredValue515);
                              int recoveredValue517 = recoveredValue516;
                              int recoveredValue518 = recoveredValue345 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue519 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue482));
                              int recoveredValue520 = (int)(recoveredValue517);
                              javax.imageio.ImageWriter recoveredValue521 = (javax.imageio.ImageWriter)(recoveredValue344);
                              int recoveredValue522 = (int)(recoveredValue518);
                              int recoveredValue523 = (int)(recoveredValue518);
                              recoveredValue343 = recoveredValue520;
                              recoveredValue344 = recoveredValue521;
                              recoveredValue345 = recoveredValue522;
                              recoveredValue346 = recoveredValue523;
                              continue looprecoveredValue347;
                           } else {
                              javax.imageio.ImageWriter recoveredValue524 = com.spire.presentation.packages.sprhcea.spr_u2542__u00AC__uFEFF__u2014_();
                              javax.imageio.ImageWriter recoveredValue525 = recoveredValue524;
                              byte[] recoveredValue526 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue525), (java.awt.image.BufferedImage)(recoveredValue479));
                              byte[] recoveredValue527 = recoveredValue526;
                              boolean recoveredValue528 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(recoveredValue527));
                              int recoveredValue529 = recoveredValue527.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u201C_ = recoveredValue529;
                              int recoveredValue530 = ((com.spire.presentation.packages.sprheea)(recoveredValue482)).spr_u2020_;
                              int recoveredValue531 = (recoveredValue530 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue482)).spr_u2020_ = recoveredValue531;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u00B6_ = recoveredValue343;
                              int recoveredValue532 = ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u201C_;
                              int recoveredValue533 = (recoveredValue343 + recoveredValue532);
                              int recoveredValue534 = recoveredValue533;
                              int recoveredValue535 = recoveredValue345 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue484)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue536 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue482));
                              int recoveredValue537 = (int)(recoveredValue534);
                              javax.imageio.ImageWriter recoveredValue538 = (javax.imageio.ImageWriter)(recoveredValue525);
                              int recoveredValue539 = (int)(recoveredValue535);
                              int recoveredValue540 = (int)(recoveredValue535);
                              recoveredValue343 = recoveredValue537;
                              recoveredValue344 = recoveredValue538;
                              recoveredValue345 = recoveredValue539;
                              recoveredValue346 = recoveredValue540;
                              continue looprecoveredValue347;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue541 = -1;
                  if (recoveredValue541 != -1) {
                     java.awt.image.BufferedImage recoveredValue542 = com.spire.presentation.packages.sprhcea.spr_u2020__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue413), (int)(recoveredValue541));
                     java.awt.image.BufferedImage recoveredValue543 = recoveredValue542;
                     boolean recoveredValue544 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue543));
                     com.spire.presentation.packages.sprheea recoveredValue545 = com.spire.presentation.packages.sprgmea.spr_u2582__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue543), (int)(0), (int)(0));
                     com.spire.presentation.packages.sprheea recoveredValue546 = recoveredValue545;
                     com.spire.presentation.packages.sprreea recoveredValue547 = com.spire.presentation.packages.sprhcea.spr_u21C7__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprheea)(recoveredValue545));
                     com.spire.presentation.packages.sprreea recoveredValue548 = recoveredValue547;
                     if (arg2 == null) {
                        int recoveredValue549 = ((com.spire.presentation.packages.sprheea)(recoveredValue546)).spr_u2020_;
                        int recoveredValue550 = (recoveredValue549 * 2);
                        ((com.spire.presentation.packages.sprheea)(recoveredValue546)).spr_u2020_ = recoveredValue550;
                        ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u00B6_ = recoveredValue343;
                        int recoveredValue551 = ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u201C_;
                        int recoveredValue552 = (recoveredValue343 + recoveredValue551);
                        int recoveredValue553 = recoveredValue552;
                        int recoveredValue554 = recoveredValue345 + (1);
                        ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                        boolean recoveredValue555 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue546));
                        int recoveredValue556 = (int)(recoveredValue553);
                        javax.imageio.ImageWriter recoveredValue557 = (javax.imageio.ImageWriter)(recoveredValue344);
                        int recoveredValue558 = (int)(recoveredValue554);
                        int recoveredValue559 = (int)(recoveredValue554);
                        recoveredValue343 = recoveredValue556;
                        recoveredValue344 = recoveredValue557;
                        recoveredValue345 = recoveredValue558;
                        recoveredValue346 = recoveredValue559;
                        continue looprecoveredValue347;
                     } else {
                        boolean recoveredValue560 = arg2[recoveredValue345];
                        if ((recoveredValue560 ? 1 : 0) == 0) {
                           boolean recoveredValue561 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(null));
                           int recoveredValue562 = ((com.spire.presentation.packages.sprheea)(recoveredValue546)).spr_u2020_;
                           int recoveredValue563 = (recoveredValue562 * 2);
                           ((com.spire.presentation.packages.sprheea)(recoveredValue546)).spr_u2020_ = recoveredValue563;
                           ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u00B6_ = recoveredValue343;
                           int recoveredValue564 = ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u201C_;
                           int recoveredValue565 = (recoveredValue343 + recoveredValue564);
                           int recoveredValue566 = recoveredValue565;
                           int recoveredValue567 = recoveredValue345 + (1);
                           ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                           boolean recoveredValue568 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue546));
                           int recoveredValue569 = (int)(recoveredValue566);
                           javax.imageio.ImageWriter recoveredValue570 = (javax.imageio.ImageWriter)(recoveredValue344);
                           int recoveredValue571 = (int)(recoveredValue567);
                           int recoveredValue572 = (int)(recoveredValue567);
                           recoveredValue343 = recoveredValue569;
                           recoveredValue344 = recoveredValue570;
                           recoveredValue345 = recoveredValue571;
                           recoveredValue346 = recoveredValue572;
                           continue looprecoveredValue347;
                        } else {
                           if (recoveredValue344 != null) {
                              byte[] recoveredValue573 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue344), (java.awt.image.BufferedImage)(recoveredValue543));
                              byte[] recoveredValue574 = recoveredValue573;
                              boolean recoveredValue575 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(recoveredValue574));
                              int recoveredValue576 = recoveredValue574.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u201C_ = recoveredValue576;
                              int recoveredValue577 = ((com.spire.presentation.packages.sprheea)(recoveredValue546)).spr_u2020_;
                              int recoveredValue578 = (recoveredValue577 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue546)).spr_u2020_ = recoveredValue578;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u00B6_ = recoveredValue343;
                              int recoveredValue579 = ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u201C_;
                              int recoveredValue580 = (recoveredValue343 + recoveredValue579);
                              int recoveredValue581 = recoveredValue580;
                              int recoveredValue582 = recoveredValue345 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue583 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue546));
                              int recoveredValue584 = (int)(recoveredValue581);
                              javax.imageio.ImageWriter recoveredValue585 = (javax.imageio.ImageWriter)(recoveredValue344);
                              int recoveredValue586 = (int)(recoveredValue582);
                              int recoveredValue587 = (int)(recoveredValue582);
                              recoveredValue343 = recoveredValue584;
                              recoveredValue344 = recoveredValue585;
                              recoveredValue345 = recoveredValue586;
                              recoveredValue346 = recoveredValue587;
                              continue looprecoveredValue347;
                           } else {
                              javax.imageio.ImageWriter recoveredValue588 = com.spire.presentation.packages.sprhcea.spr_u2542__u00AC__uFEFF__u2014_();
                              javax.imageio.ImageWriter recoveredValue589 = recoveredValue588;
                              byte[] recoveredValue590 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue589), (java.awt.image.BufferedImage)(recoveredValue543));
                              byte[] recoveredValue591 = recoveredValue590;
                              boolean recoveredValue592 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(recoveredValue591));
                              int recoveredValue593 = recoveredValue591.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u201C_ = recoveredValue593;
                              int recoveredValue594 = ((com.spire.presentation.packages.sprheea)(recoveredValue546)).spr_u2020_;
                              int recoveredValue595 = (recoveredValue594 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue546)).spr_u2020_ = recoveredValue595;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u00B6_ = recoveredValue343;
                              int recoveredValue596 = ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u201C_;
                              int recoveredValue597 = (recoveredValue343 + recoveredValue596);
                              int recoveredValue598 = recoveredValue597;
                              int recoveredValue599 = recoveredValue345 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue548)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue600 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue546));
                              int recoveredValue601 = (int)(recoveredValue598);
                              javax.imageio.ImageWriter recoveredValue602 = (javax.imageio.ImageWriter)(recoveredValue589);
                              int recoveredValue603 = (int)(recoveredValue599);
                              int recoveredValue604 = (int)(recoveredValue599);
                              recoveredValue343 = recoveredValue601;
                              recoveredValue344 = recoveredValue602;
                              recoveredValue345 = recoveredValue603;
                              recoveredValue346 = recoveredValue604;
                              continue looprecoveredValue347;
                           }
                        }
                     }
                  } else {
                     java.awt.image.BufferedImage recoveredValue605 = recoveredValue413;
                     boolean recoveredValue606 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue605));
                     com.spire.presentation.packages.sprheea recoveredValue607 = com.spire.presentation.packages.sprgmea.spr_u2582__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue605), (int)(0), (int)(0));
                     com.spire.presentation.packages.sprheea recoveredValue608 = recoveredValue607;
                     com.spire.presentation.packages.sprreea recoveredValue609 = com.spire.presentation.packages.sprhcea.spr_u21C7__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprheea)(recoveredValue607));
                     com.spire.presentation.packages.sprreea recoveredValue610 = recoveredValue609;
                     if (arg2 == null) {
                        int recoveredValue611 = ((com.spire.presentation.packages.sprheea)(recoveredValue608)).spr_u2020_;
                        int recoveredValue612 = (recoveredValue611 * 2);
                        ((com.spire.presentation.packages.sprheea)(recoveredValue608)).spr_u2020_ = recoveredValue612;
                        ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u00B6_ = recoveredValue343;
                        int recoveredValue613 = ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u201C_;
                        int recoveredValue614 = (recoveredValue343 + recoveredValue613);
                        int recoveredValue615 = recoveredValue614;
                        int recoveredValue616 = recoveredValue345 + (1);
                        ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                        boolean recoveredValue617 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue608));
                        int recoveredValue618 = (int)(recoveredValue615);
                        javax.imageio.ImageWriter recoveredValue619 = (javax.imageio.ImageWriter)(recoveredValue344);
                        int recoveredValue620 = (int)(recoveredValue616);
                        int recoveredValue621 = (int)(recoveredValue616);
                        recoveredValue343 = recoveredValue618;
                        recoveredValue344 = recoveredValue619;
                        recoveredValue345 = recoveredValue620;
                        recoveredValue346 = recoveredValue621;
                        continue looprecoveredValue347;
                     } else {
                        boolean recoveredValue622 = arg2[recoveredValue345];
                        if ((recoveredValue622 ? 1 : 0) == 0) {
                           boolean recoveredValue623 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(null));
                           int recoveredValue624 = ((com.spire.presentation.packages.sprheea)(recoveredValue608)).spr_u2020_;
                           int recoveredValue625 = (recoveredValue624 * 2);
                           ((com.spire.presentation.packages.sprheea)(recoveredValue608)).spr_u2020_ = recoveredValue625;
                           ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u00B6_ = recoveredValue343;
                           int recoveredValue626 = ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u201C_;
                           int recoveredValue627 = (recoveredValue343 + recoveredValue626);
                           int recoveredValue628 = recoveredValue627;
                           int recoveredValue629 = recoveredValue345 + (1);
                           ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                           boolean recoveredValue630 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue608));
                           int recoveredValue631 = (int)(recoveredValue628);
                           javax.imageio.ImageWriter recoveredValue632 = (javax.imageio.ImageWriter)(recoveredValue344);
                           int recoveredValue633 = (int)(recoveredValue629);
                           int recoveredValue634 = (int)(recoveredValue629);
                           recoveredValue343 = recoveredValue631;
                           recoveredValue344 = recoveredValue632;
                           recoveredValue345 = recoveredValue633;
                           recoveredValue346 = recoveredValue634;
                           continue looprecoveredValue347;
                        } else {
                           if (recoveredValue344 != null) {
                              byte[] recoveredValue635 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue344), (java.awt.image.BufferedImage)(recoveredValue605));
                              byte[] recoveredValue636 = recoveredValue635;
                              boolean recoveredValue637 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(recoveredValue636));
                              int recoveredValue638 = recoveredValue636.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u201C_ = recoveredValue638;
                              int recoveredValue639 = ((com.spire.presentation.packages.sprheea)(recoveredValue608)).spr_u2020_;
                              int recoveredValue640 = (recoveredValue639 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue608)).spr_u2020_ = recoveredValue640;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u00B6_ = recoveredValue343;
                              int recoveredValue641 = ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u201C_;
                              int recoveredValue642 = (recoveredValue343 + recoveredValue641);
                              int recoveredValue643 = recoveredValue642;
                              int recoveredValue644 = recoveredValue345 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue645 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue608));
                              int recoveredValue646 = (int)(recoveredValue643);
                              javax.imageio.ImageWriter recoveredValue647 = (javax.imageio.ImageWriter)(recoveredValue344);
                              int recoveredValue648 = (int)(recoveredValue644);
                              int recoveredValue649 = (int)(recoveredValue644);
                              recoveredValue343 = recoveredValue646;
                              recoveredValue344 = recoveredValue647;
                              recoveredValue345 = recoveredValue648;
                              recoveredValue346 = recoveredValue649;
                              continue looprecoveredValue347;
                           } else {
                              javax.imageio.ImageWriter recoveredValue650 = com.spire.presentation.packages.sprhcea.spr_u2542__u00AC__uFEFF__u2014_();
                              javax.imageio.ImageWriter recoveredValue651 = recoveredValue650;
                              byte[] recoveredValue652 = com.spire.presentation.packages.sprhcea.spr_u2545__u00AC__uFEFF__u2014_((javax.imageio.ImageWriter)(recoveredValue651), (java.awt.image.BufferedImage)(recoveredValue605));
                              byte[] recoveredValue653 = recoveredValue652;
                              boolean recoveredValue654 = ((java.util.List)(recoveredValue340)).add((java.lang.Object)(recoveredValue653));
                              int recoveredValue655 = recoveredValue653.length;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u201C_ = recoveredValue655;
                              int recoveredValue656 = ((com.spire.presentation.packages.sprheea)(recoveredValue608)).spr_u2020_;
                              int recoveredValue657 = (recoveredValue656 * 2);
                              ((com.spire.presentation.packages.sprheea)(recoveredValue608)).spr_u2020_ = recoveredValue657;
                              ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u00B6_ = recoveredValue343;
                              int recoveredValue658 = ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u201C_;
                              int recoveredValue659 = (recoveredValue343 + recoveredValue658);
                              int recoveredValue660 = recoveredValue659;
                              int recoveredValue661 = recoveredValue345 + (1);
                              ((com.spire.presentation.packages.sprreea)(recoveredValue610)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg3));
                              boolean recoveredValue662 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue608));
                              int recoveredValue663 = (int)(recoveredValue660);
                              javax.imageio.ImageWriter recoveredValue664 = (javax.imageio.ImageWriter)(recoveredValue651);
                              int recoveredValue665 = (int)(recoveredValue661);
                              int recoveredValue666 = (int)(recoveredValue661);
                              recoveredValue343 = recoveredValue663;
                              recoveredValue344 = recoveredValue664;
                              recoveredValue345 = recoveredValue665;
                              recoveredValue346 = recoveredValue666;
                              continue looprecoveredValue347;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void spr_u2553__u00AC__uFEFF__u2014_/* $VF was: spr╓¬﻿— */(List<BufferedImage> list, int[] aint, ImageOutputStream imageoutputstream) throws IOException {
      spr_u00B6__u00A9__uFEFF__u2014_/* $VF was: spr¶©﻿— */(list, aint, null, imageoutputstream);
   }

   public static sprreea spr_u21C7__u00A9__uFEFF__u2014_/* $VF was: spr⇇©﻿— */(sprheea sprheea) {
      sprreea sprreea;
      (sprreea = new sprreea()).spr_u203C_ = sprheea.spr_u201C_ == 256 ? 0 : sprheea.spr_u201C_;
      sprreea.spr_u2026_ = sprheea.spr_u2020_ == 256 ? 0 : sprheea.spr_u2020_;
      sprreea.spr_u2020_ = sprheea.spr_u203C_ >= 256 ? 0 : sprheea.spr_u203C_;
      sprreea.spr_u2031_ = 0;
      sprreea.spr_u201D_ = 1;
      sprreea.spr_u2018_ = sprheea.spr_u2022_;
      int i = sprheea.spr_u2022_ <= 8 ? (1 << sprheea.spr_u2022_) * 4 : 0;
      int j = sprgmea.spr_u2506__u00AC__uFEFF__u2014_/* $VF was: spr┆¬﻿— */(sprheea.spr_u201C_, sprheea.spr_u2020_, sprheea.spr_u2022_);
      int k = sprgmea.spr_u2506__u00AC__uFEFF__u2014_/* $VF was: spr┆¬﻿— */(sprheea.spr_u201C_, sprheea.spr_u2020_, 1);
      int l = sprheea.spr_u00A9_ + i + j + k;
      sprreea.spr_u201C_ = l;
      sprreea.spr_u00B6_ = 0;
      return sprreea;
   }

   public static void spr_u322E__u20DE__u00AC__uFEFF__u2014_/* $VF was: spr㈮⃞¬﻿— */(int i, int j, ImageOutputStream imageoutputstream) throws IOException {
      imageoutputstream.writeShort(0);
      imageoutputstream.writeShort((short)j);
      imageoutputstream.writeShort((short)i);
   }

   public static void spr_u203B__u00A9__uFEFF__u2014_/* $VF was: spr※©﻿— */(List<BufferedImage> list, ImageOutputStream imageoutputstream) throws IOException {
      spr_u00B6__u00A9__uFEFF__u2014_/* $VF was: spr¶©﻿— */(list, null, null, imageoutputstream);
   }

   private static /* synthetic */ byte spr_u2447__u00AC__uFEFF__u2014_(byte arg0, int arg1, int arg2) {
        int n = 1 << 7 - arg1;
        arg0 = (byte)(arg0 & ~n);
        arg0 = (byte)(arg0 | arg2 << 7 - arg1);
        return arg0;
    }

   private static javax.imageio.ImageWriter spr_u2542__u00AC__uFEFF__u2014_() {
      java.lang.Object recoveredValue0 = null;
      java.lang.String recoveredValue1 = "png";
      java.util.Iterator recoveredValue2 = javax.imageio.ImageIO.getImageWritersByFormatName((java.lang.String)(recoveredValue1));
      java.util.Iterator recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         return (javax.imageio.ImageWriter)((javax.imageio.ImageWriter)(recoveredValue0));
      } else {
         java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).next();
         javax.imageio.ImageWriter recoveredValue6 = (javax.imageio.ImageWriter)((java.lang.Object)(recoveredValue5));
         javax.imageio.ImageWriter recoveredValue7 = recoveredValue6;
         return (javax.imageio.ImageWriter)(recoveredValue7);
      }
   }

   private static byte[] spr_u2545__u00AC__uFEFF__u2014_(javax.imageio.ImageWriter arg0, java.awt.image.BufferedImage arg1) throws java.io.IOException {
      java.io.ByteArrayOutputStream recoveredValue1 = new java.io.ByteArrayOutputStream();
      javax.imageio.stream.ImageOutputStream recoveredValue2 = javax.imageio.ImageIO.createImageOutputStream((java.lang.Object)(recoveredValue1));
      javax.imageio.stream.ImageOutputStream recoveredValue3 = recoveredValue2;
      ((javax.imageio.ImageWriter)(arg0)).setOutput((java.lang.Object)(recoveredValue3));
      ((javax.imageio.ImageWriter)(arg0)).write((java.awt.image.RenderedImage)(arg1));
      ((java.io.ByteArrayOutputStream)(recoveredValue1)).flush();
      byte[] recoveredValue4 = ((java.io.ByteArrayOutputStream)(recoveredValue1)).toByteArray();
      byte[] recoveredValue5 = recoveredValue4;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue3)).close();
      ((java.io.ByteArrayOutputStream)(recoveredValue1)).close();
      return (byte[])(recoveredValue5);
   }

   private static void spr_u3004__u00AC__uFEFF__u2014_(java.awt.image.BufferedImage arg0, com.spire.presentation.packages.sprheea arg1, javax.imageio.stream.ImageOutputStream arg2) throws java.io.IOException {
      java.awt.image.WritableRaster recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getRaster();
      java.awt.image.WritableRaster recoveredValue1 = recoveredValue0;
      short recoveredValue2 = ((com.spire.presentation.packages.sprheea)(arg1)).spr_u2022_;
      switch (recoveredValue2) {
         case 1: {
         java.awt.image.WritableRaster recoveredValue3 = (java.awt.image.WritableRaster)(recoveredValue1);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               java.awt.image.WritableRaster recoveredValue5 = (java.awt.image.WritableRaster)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               com.spire.presentation.packages.sprgmea.spr_u232D__u00AC__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue3), (javax.imageio.stream.ImageOutputStream)(arg2));
               return;
            }
         }
         }
         case 4: {
         com.spire.presentation.packages.sprgmea.spr_u2026__u00A9__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue1), (javax.imageio.stream.ImageOutputStream)(arg2));
         return;
         }
         case 8: {
         com.spire.presentation.packages.sprgmea.spr_u2547__u00AC__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue1), (javax.imageio.stream.ImageOutputStream)(arg2));
         return;
         }
         case 24: {
         com.spire.presentation.packages.sprgmea.spr_u2527__u00AC__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue1), (javax.imageio.stream.ImageOutputStream)(arg2));
         return;
         }
         case 32: {
         java.awt.image.WritableRaster recoveredValue6 = ((java.awt.image.BufferedImage)(arg0)).getAlphaRaster();
         java.awt.image.WritableRaster recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprgmea.spr_u2580__u00AC__uFEFF__u2014_((java.awt.image.Raster)(recoveredValue1), (java.awt.image.Raster)(recoveredValue7), (javax.imageio.stream.ImageOutputStream)(arg2));
         return;
         }
         default: {
         return;
         }
      }
   }
}
