package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.imageio.IIOException;
import javax.imageio.ImageReadParam;
import javax.imageio.stream.ImageInputStream;

public final class sprinea {
   private static final byte[] spr_u203C_;
   private final ImageInputStream spr_u201D_;
   private final sprskea spr_u2031_;

   static {
      byte[] abyte = new byte[120];
      boolean flag = true;
      abyte[0] = 24;
      abyte[1] = 7;
      abyte[2] = 23;
      abyte[3] = 25;
      abyte[4] = 40;
      abyte[5] = 6;
      abyte[6] = 39;
      abyte[7] = 41;
      abyte[8] = 22;
      abyte[9] = 26;
      abyte[10] = 38;
      abyte[11] = 42;
      abyte[12] = 56;
      abyte[13] = 5;
      abyte[14] = 55;
      abyte[15] = 57;
      abyte[16] = 21;
      abyte[17] = 27;
      abyte[18] = 54;
      abyte[19] = 58;
      abyte[20] = 37;
      abyte[21] = 43;
      abyte[22] = 72;
      abyte[23] = 4;
      abyte[24] = 71;
      abyte[25] = 73;
      abyte[26] = 20;
      abyte[27] = 28;
      abyte[28] = 53;
      abyte[29] = 59;
      abyte[30] = 70;
      abyte[31] = 74;
      abyte[32] = 36;
      abyte[33] = 44;
      abyte[34] = 88;
      abyte[35] = 69;
      abyte[36] = 75;
      abyte[37] = 52;
      abyte[38] = 60;
      abyte[39] = 3;
      abyte[40] = 87;
      abyte[41] = 89;
      abyte[42] = 19;
      abyte[43] = 29;
      abyte[44] = 86;
      abyte[45] = 90;
      abyte[46] = 35;
      abyte[47] = 45;
      abyte[48] = 68;
      abyte[49] = 76;
      abyte[50] = 85;
      abyte[51] = 91;
      abyte[52] = 51;
      abyte[53] = 61;
      abyte[54] = 104;
      abyte[55] = 2;
      abyte[56] = 103;
      abyte[57] = 105;
      abyte[58] = 18;
      abyte[59] = 30;
      abyte[60] = 102;
      abyte[61] = 106;
      abyte[62] = 34;
      abyte[63] = 46;
      abyte[64] = 84;
      abyte[65] = 92;
      abyte[66] = 67;
      abyte[67] = 77;
      abyte[68] = 101;
      abyte[69] = 107;
      abyte[70] = 50;
      abyte[71] = 62;
      abyte[72] = 120;
      abyte[73] = 1;
      abyte[74] = 119;
      abyte[75] = 121;
      abyte[76] = 83;
      abyte[77] = 93;
      abyte[78] = 17;
      abyte[79] = 31;
      abyte[80] = 100;
      abyte[81] = 108;
      abyte[82] = 66;
      abyte[83] = 78;
      abyte[84] = 118;
      abyte[85] = 122;
      abyte[86] = 33;
      abyte[87] = 47;
      abyte[88] = 117;
      abyte[89] = 123;
      abyte[90] = 49;
      abyte[91] = 63;
      abyte[92] = 99;
      abyte[93] = 109;
      abyte[94] = 82;
      abyte[95] = 94;
      abyte[96] = 0;
      abyte[97] = 116;
      abyte[98] = 124;
      abyte[99] = 65;
      abyte[100] = 79;
      abyte[101] = 16;
      abyte[102] = 32;
      abyte[103] = 98;
      abyte[104] = 110;
      abyte[105] = 48;
      abyte[106] = 115;
      abyte[107] = 125;
      abyte[108] = 81;
      abyte[109] = 95;
      abyte[110] = 64;
      abyte[111] = 114;
      abyte[112] = 126;
      abyte[113] = 97;
      abyte[114] = 111;
      abyte[115] = 80;
      abyte[116] = 113;
      abyte[117] = 127;
      abyte[118] = 96;
      abyte[119] = 112;
      spr_u203C_ = abyte;
   }

   public void spr_u2328__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌨﻿—﻿— */(WritableRaster writableraster, boolean i, ImageReadParam imagereadparam, int j, int k) throws IOException {
      if (i) {
         this.spr_u201D_.seek(this.spr_u201D_.getStreamPosition() + 5L);
      }

      int l = j;
      ArrayList arraylist = new ArrayList();

      for (boolean flag = (boolean)i; flag && this.spr_u2031_.spr_u2018__u2517_/* $VF was: spr‘┗ */() == 1; flag = (boolean)i) {
         l = this.spr_u2533__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┳﻿—﻿— */(l, k, arraylist);
      }

      int i1 = 0;
      if (this.spr_u2031_.spr_u2018__u2517_/* $VF was: spr‘┗ */() != 1 || (i1 = (int)this.spr_u2031_.spr_u21AE__u2504_/* $VF was: spr↮┄ */(4)) >= 1 && i1 <= 11) {
         sprijea sprijea = this.spr_u251F__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┟﻿—﻿— */(l, k, i1, (boolean)i);
         sprsmea sprsmea = null;
         if (i1 > 0) {
            sprsmea = new sprsmea(i1);
         }

         WritableRaster writableraster1;
         WritableRaster writableraster2;
         sprinea sprinea;
         if (i) {
            Rectangle rectangle = new Rectangle(j, k);
            sprinea = this;
            writableraster2 = (writableraster1 = this.spr_u2545__u2120_/* $VF was: spr╅℠ */(writableraster, imagereadparam, rectangle))
               .createWritableChild(0, 0, l, k, 0, 0, null);
         } else {
            writableraster1 = writableraster;
            writableraster2 = writableraster;
            sprinea = this;
         }

         sprinea.spr_u2526__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┦﻿—﻿— */(writableraster2, sprijea, sprsmea);

         Iterator iterator;
         for (Iterator iterator1 = iterator = arraylist.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            ((sprpca)iterator.next()).spr_u253B__u2018_/* $VF was: spr┻‘ */(writableraster1);
         }

         if (writableraster1 != writableraster) {
            spr_u3004__u2120_/* $VF was: spr〄℠ */(writableraster1, writableraster, imagereadparam);
         }
      } else {
         throw new IIOException(
            new StringBuilder()
               .insert(0, sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("M?|\"{ zpY5l\u0000.#z\"k1c|.3a<a\"M1m8k\u0012g$}p2p?pr,.n.a?j."))
               .append(i1)
               .toString()
         );
      }
   }

   public static void spr_u3004__u2120_/* $VF was: spr〄℠ */(Raster raster, WritableRaster writableraster, ImageReadParam imagereadparam) {
      Rectangle rectangle = imagereadparam != null && imagereadparam.getSourceRegion() != null ? imagereadparam.getSourceRegion() : raster.getBounds();
      int i = imagereadparam != null ? imagereadparam.getSourceXSubsampling() : 1;
      int j = imagereadparam != null ? imagereadparam.getSourceYSubsampling() : 1;
      int k = imagereadparam != null ? imagereadparam.getSubsamplingXOffset() : 0;
      int l = imagereadparam != null ? imagereadparam.getSubsamplingYOffset() : 0;
      Point point = imagereadparam != null ? imagereadparam.getDestinationOffset() : new Point(0, 0);
      if (i == 1 && j == 1) {
         writableraster.setRect(point.x, point.y, raster.createChild(rectangle.x, rectangle.y, rectangle.width, rectangle.height, 0, 0, null));
      } else {
         byte[] abyte1 = new byte[4];
         boolean flag = true;
         byte[] abyte = abyte1;
         int i1 = writableraster.getWidth() + writableraster.getMinX();
         int j1 = writableraster.getHeight() + writableraster.getMinY();
         int k1 = point.y;
         int l1 = rectangle.y + l;

         for (int k2 = k1; k2 < j1; k2 = k1) {
            int i2 = point.x;
            int j2 = rectangle.x + k;

            for (int l2 = i2; l2 < i1; l2 = i2) {
               raster.getDataElements(j2, l1, abyte);
               writableraster.setDataElements(i2++, k1, abyte);
               j2 += i;
            }

            k1++;
            l1 += j;
         }
      }
   }

   public sprinea(ImageInputStream imageinputstream) {
      this.spr_u201D_ = imageinputstream;
      this.spr_u2031_ = new sprskea(imageinputstream);
   }

   private java.awt.image.WritableRaster spr_u2545__u2120_(java.awt.image.WritableRaster arg0, javax.imageio.ImageReadParam arg1, java.awt.Rectangle arg2) {
      int recoveredValue0 = 0;
      if (arg1 == null) {
         java.awt.Rectangle recoveredValue1 = ((java.awt.image.WritableRaster)(arg0)).getBounds();
         boolean recoveredValue2 = ((java.awt.Rectangle)(recoveredValue1)).contains((java.awt.Rectangle)(arg2));
         if ((recoveredValue2 ? 1 : 0) != 0) {
            if (recoveredValue0 == 0) {
               return (java.awt.image.WritableRaster)(arg0);
            } else {
               int recoveredValue3 = ((java.awt.Rectangle)(arg2)).x;
               int recoveredValue4 = ((java.awt.Rectangle)(arg2)).y;
               int recoveredValue5 = ((java.awt.Rectangle)(arg2)).width;
               int recoveredValue6 = ((java.awt.Rectangle)(arg2)).height;
               java.awt.image.WritableRaster recoveredValue7 = ((java.awt.image.WritableRaster)(arg0)).createWritableChild((int)(recoveredValue3), (int)(recoveredValue4), (int)(recoveredValue5), (int)(recoveredValue6), (int)(0), (int)(0), (int[])(null));
               return (java.awt.image.WritableRaster)(recoveredValue7);
            }
         } else {
            int recoveredValue8 = ((java.awt.Rectangle)(arg2)).width;
            int recoveredValue9 = ((java.awt.Rectangle)(arg2)).height;
            java.awt.image.WritableRaster recoveredValue10 = com.spire.presentation.packages.sprinea.spr_u252D__u2120_((java.awt.image.WritableRaster)(arg0), (int)(recoveredValue8), (int)(recoveredValue9));
            return (java.awt.image.WritableRaster)(recoveredValue10);
         }
      } else {
         java.awt.Rectangle recoveredValue11 = ((javax.imageio.ImageReadParam)(arg1)).getSourceRegion();
         if (recoveredValue11 == null) {
            int recoveredValue12 = ((javax.imageio.ImageReadParam)(arg1)).getSourceXSubsampling();
            if (recoveredValue12 != 1) {
               int recoveredValue13 = ((java.awt.Rectangle)(arg2)).width;
               int recoveredValue14 = ((java.awt.Rectangle)(arg2)).height;
               java.awt.image.WritableRaster recoveredValue15 = com.spire.presentation.packages.sprinea.spr_u252D__u2120_((java.awt.image.WritableRaster)(arg0), (int)(recoveredValue13), (int)(recoveredValue14));
               return (java.awt.image.WritableRaster)(recoveredValue15);
            } else {
               int recoveredValue16 = ((javax.imageio.ImageReadParam)(arg1)).getSourceYSubsampling();
               if (recoveredValue16 == 1) {
                  java.awt.Point recoveredValue17 = ((javax.imageio.ImageReadParam)(arg1)).getDestinationOffset();
                  ((java.awt.Rectangle)(arg2)).setLocation((java.awt.Point)(recoveredValue17));
                  int recoveredValue18 = 1;
                  java.awt.Rectangle recoveredValue19 = ((java.awt.image.WritableRaster)(arg0)).getBounds();
                  boolean recoveredValue20 = ((java.awt.Rectangle)(recoveredValue19)).contains((java.awt.Rectangle)(arg2));
                  if ((recoveredValue20 ? 1 : 0) != 0) {
                     if (recoveredValue18 == 0) {
                        return (java.awt.image.WritableRaster)(arg0);
                     } else {
                        int recoveredValue21 = ((java.awt.Rectangle)(arg2)).x;
                        int recoveredValue22 = ((java.awt.Rectangle)(arg2)).y;
                        int recoveredValue23 = ((java.awt.Rectangle)(arg2)).width;
                        int recoveredValue24 = ((java.awt.Rectangle)(arg2)).height;
                        java.awt.image.WritableRaster recoveredValue25 = ((java.awt.image.WritableRaster)(arg0)).createWritableChild((int)(recoveredValue21), (int)(recoveredValue22), (int)(recoveredValue23), (int)(recoveredValue24), (int)(0), (int)(0), (int[])(null));
                        return (java.awt.image.WritableRaster)(recoveredValue25);
                     }
                  } else {
                     int recoveredValue26 = ((java.awt.Rectangle)(arg2)).width;
                     int recoveredValue27 = ((java.awt.Rectangle)(arg2)).height;
                     java.awt.image.WritableRaster recoveredValue28 = com.spire.presentation.packages.sprinea.spr_u252D__u2120_((java.awt.image.WritableRaster)(arg0), (int)(recoveredValue26), (int)(recoveredValue27));
                     return (java.awt.image.WritableRaster)(recoveredValue28);
                  }
               } else {
                  int recoveredValue29 = ((java.awt.Rectangle)(arg2)).width;
                  int recoveredValue30 = ((java.awt.Rectangle)(arg2)).height;
                  java.awt.image.WritableRaster recoveredValue31 = com.spire.presentation.packages.sprinea.spr_u252D__u2120_((java.awt.image.WritableRaster)(arg0), (int)(recoveredValue29), (int)(recoveredValue30));
                  return (java.awt.image.WritableRaster)(recoveredValue31);
               }
            }
         } else {
            java.awt.Rectangle recoveredValue32 = ((javax.imageio.ImageReadParam)(arg1)).getSourceRegion();
            boolean recoveredValue33 = ((java.awt.Rectangle)(recoveredValue32)).contains((java.awt.Rectangle)(arg2));
            if ((recoveredValue33 ? 1 : 0) == 0) {
               int recoveredValue34 = ((java.awt.Rectangle)(arg2)).width;
               int recoveredValue35 = ((java.awt.Rectangle)(arg2)).height;
               java.awt.image.WritableRaster recoveredValue36 = com.spire.presentation.packages.sprinea.spr_u252D__u2120_((java.awt.image.WritableRaster)(arg0), (int)(recoveredValue34), (int)(recoveredValue35));
               return (java.awt.image.WritableRaster)(recoveredValue36);
            } else {
               int recoveredValue37 = ((javax.imageio.ImageReadParam)(arg1)).getSourceXSubsampling();
               if (recoveredValue37 != 1) {
                  int recoveredValue38 = ((java.awt.Rectangle)(arg2)).width;
                  int recoveredValue39 = ((java.awt.Rectangle)(arg2)).height;
                  java.awt.image.WritableRaster recoveredValue40 = com.spire.presentation.packages.sprinea.spr_u252D__u2120_((java.awt.image.WritableRaster)(arg0), (int)(recoveredValue38), (int)(recoveredValue39));
                  return (java.awt.image.WritableRaster)(recoveredValue40);
               } else {
                  int recoveredValue41 = ((javax.imageio.ImageReadParam)(arg1)).getSourceYSubsampling();
                  if (recoveredValue41 == 1) {
                     java.awt.Point recoveredValue42 = ((javax.imageio.ImageReadParam)(arg1)).getDestinationOffset();
                     ((java.awt.Rectangle)(arg2)).setLocation((java.awt.Point)(recoveredValue42));
                     int recoveredValue43 = 1;
                     java.awt.Rectangle recoveredValue44 = ((java.awt.image.WritableRaster)(arg0)).getBounds();
                     boolean recoveredValue45 = ((java.awt.Rectangle)(recoveredValue44)).contains((java.awt.Rectangle)(arg2));
                     if ((recoveredValue45 ? 1 : 0) != 0) {
                        if (recoveredValue43 == 0) {
                           return (java.awt.image.WritableRaster)(arg0);
                        } else {
                           int recoveredValue46 = ((java.awt.Rectangle)(arg2)).x;
                           int recoveredValue47 = ((java.awt.Rectangle)(arg2)).y;
                           int recoveredValue48 = ((java.awt.Rectangle)(arg2)).width;
                           int recoveredValue49 = ((java.awt.Rectangle)(arg2)).height;
                           java.awt.image.WritableRaster recoveredValue50 = ((java.awt.image.WritableRaster)(arg0)).createWritableChild((int)(recoveredValue46), (int)(recoveredValue47), (int)(recoveredValue48), (int)(recoveredValue49), (int)(0), (int)(0), (int[])(null));
                           return (java.awt.image.WritableRaster)(recoveredValue50);
                        }
                     } else {
                        int recoveredValue51 = ((java.awt.Rectangle)(arg2)).width;
                        int recoveredValue52 = ((java.awt.Rectangle)(arg2)).height;
                        java.awt.image.WritableRaster recoveredValue53 = com.spire.presentation.packages.sprinea.spr_u252D__u2120_((java.awt.image.WritableRaster)(arg0), (int)(recoveredValue51), (int)(recoveredValue52));
                        return (java.awt.image.WritableRaster)(recoveredValue53);
                     }
                  } else {
                     int recoveredValue54 = ((java.awt.Rectangle)(arg2)).width;
                     int recoveredValue55 = ((java.awt.Rectangle)(arg2)).height;
                     java.awt.image.WritableRaster recoveredValue56 = com.spire.presentation.packages.sprinea.spr_u252D__u2120_((java.awt.image.WritableRaster)(arg0), (int)(recoveredValue54), (int)(recoveredValue55));
                     return (java.awt.image.WritableRaster)(recoveredValue56);
                  }
               }
            }
         }
      }
   }

   private static java.awt.image.WritableRaster spr_u252D__u2120_(java.awt.image.WritableRaster arg0, int arg1, int arg2) {
      java.awt.image.SampleModel recoveredValue0 = ((java.awt.image.WritableRaster)(arg0)).getSampleModel();
      java.awt.image.SampleModel recoveredValue1 = ((java.awt.image.SampleModel)(recoveredValue0)).createCompatibleSampleModel((int)(arg1), (int)(arg2));
      java.awt.image.DataBuffer recoveredValue2 = ((java.awt.image.SampleModel)(recoveredValue1)).createDataBuffer();
      java.awt.image.WritableRaster recoveredValue3 = java.awt.image.Raster.createWritableRaster((java.awt.image.SampleModel)(recoveredValue1), (java.awt.image.DataBuffer)(recoveredValue2), (java.awt.Point)(null));
      return (java.awt.image.WritableRaster)(recoveredValue3);
   }

   private com.spire.presentation.packages.sprijea spr_u251F__uFEFF__u2014__uFEFF__u2014_(int arg0, int arg1, int arg2, boolean arg3) throws java.io.IOException {
      int recoveredValue0 = 1;
      int recoveredValue1 = 0;
      java.lang.Object recoveredValue2 = null;
      if ((arg3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprwlea[] recoveredValue3 = new com.spire.presentation.packages.sprwlea[recoveredValue0];
         com.spire.presentation.packages.sprwlea[] recoveredValue4 = recoveredValue3;
         int recoveredValue5 = 0;
         int recoveredValue6 = (int)(recoveredValue5);
         int recoveredValue7 = (int)(0);
         looprecoveredValue8: while (true) {
            int recoveredValue9 = recoveredValue4.length;
            if (recoveredValue7 >= recoveredValue9) {
               com.spire.presentation.packages.sprijea recoveredValue11 = new com.spire.presentation.packages.sprijea((java.awt.image.Raster)((java.awt.image.Raster)(recoveredValue2)), (int)(recoveredValue1), (com.spire.presentation.packages.sprwlea[])(recoveredValue4));
               return (com.spire.presentation.packages.sprijea)(recoveredValue11);
            } else {
               com.spire.presentation.packages.sprwlea recoveredValue14 = new com.spire.presentation.packages.sprwlea((com.spire.presentation.packages.sprskea)((((com.spire.presentation.packages.sprinea)(this)).spr_u2031_)), (int)(arg2));
               int recoveredValue15 = recoveredValue6 + (1);
               ((java.lang.Object[])(recoveredValue4))[recoveredValue6] = recoveredValue14;
               int recoveredValue16 = (int)(recoveredValue15);
               int recoveredValue17 = (int)(recoveredValue15);
               recoveredValue6 = recoveredValue16;
               recoveredValue7 = recoveredValue17;
               continue looprecoveredValue8;
            }
         }
      } else {
         com.spire.presentation.packages.sprskea recoveredValue18 = ((com.spire.presentation.packages.sprinea)(this)).spr_u2031_;
         int recoveredValue19 = ((com.spire.presentation.packages.sprskea)(recoveredValue18)).spr_u2018__u2517_();
         if (recoveredValue19 != 1) {
            com.spire.presentation.packages.sprwlea[] recoveredValue20 = new com.spire.presentation.packages.sprwlea[recoveredValue0];
            com.spire.presentation.packages.sprwlea[] recoveredValue21 = recoveredValue20;
            int recoveredValue22 = 0;
            int recoveredValue23 = (int)(recoveredValue22);
            int recoveredValue24 = (int)(0);
            looprecoveredValue25: while (true) {
               int recoveredValue26 = recoveredValue21.length;
               if (recoveredValue24 >= recoveredValue26) {
                  com.spire.presentation.packages.sprijea recoveredValue28 = new com.spire.presentation.packages.sprijea((java.awt.image.Raster)((java.awt.image.Raster)(recoveredValue2)), (int)(recoveredValue1), (com.spire.presentation.packages.sprwlea[])(recoveredValue21));
                  return (com.spire.presentation.packages.sprijea)(recoveredValue28);
               } else {
                  com.spire.presentation.packages.sprwlea recoveredValue31 = new com.spire.presentation.packages.sprwlea((com.spire.presentation.packages.sprskea)((((com.spire.presentation.packages.sprinea)(this)).spr_u2031_)), (int)(arg2));
                  int recoveredValue32 = recoveredValue23 + (1);
                  ((java.lang.Object[])(recoveredValue21))[recoveredValue23] = recoveredValue31;
                  int recoveredValue33 = (int)(recoveredValue32);
                  int recoveredValue34 = (int)(recoveredValue32);
                  recoveredValue23 = recoveredValue33;
                  recoveredValue24 = recoveredValue34;
                  continue looprecoveredValue25;
               }
            }
         } else {
            com.spire.presentation.packages.sprskea recoveredValue35 = ((com.spire.presentation.packages.sprinea)(this)).spr_u2031_;
            long recoveredValue36 = ((com.spire.presentation.packages.sprskea)(recoveredValue35)).spr_u21AE__u2504_((int)(3));
            int recoveredValue37 = (int)(recoveredValue36);
            int recoveredValue38 = (recoveredValue37 + 2);
            int recoveredValue39 = recoveredValue38;
            int recoveredValue40 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue39));
            int recoveredValue41 = recoveredValue40;
            int recoveredValue42 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg1), (int)(recoveredValue39));
            int recoveredValue43 = recoveredValue42;
            int[] recoveredValue44 = new int[4];
            recoveredValue44[0] = 65280;
            recoveredValue44[1] = 255;
            recoveredValue44[2] = -16777216;
            recoveredValue44[3] = 16711680;
            java.awt.image.WritableRaster recoveredValue45 = java.awt.image.Raster.createPackedRaster((int)(3), (int)(recoveredValue41), (int)(recoveredValue43), (int[])(recoveredValue44), (java.awt.Point)(null));
            java.awt.image.WritableRaster recoveredValue46 = recoveredValue45;
            java.awt.image.WritableRaster recoveredValue47 = com.spire.presentation.packages.sprhjea.spr_u2020__u2121_((java.awt.image.WritableRaster)(recoveredValue45));
            ((com.spire.presentation.packages.sprinea)(this)).spr_u2328__uFEFF__u2014__uFEFF__u2014_((java.awt.image.WritableRaster)(recoveredValue47), (boolean)(((0 & 1) != 0)), (javax.imageio.ImageReadParam)(null), (int)(recoveredValue41), (int)(recoveredValue43));
            java.awt.image.DataBuffer recoveredValue48 = ((java.awt.image.WritableRaster)(recoveredValue46)).getDataBuffer();
            java.awt.image.DataBufferInt recoveredValue49 = (java.awt.image.DataBufferInt)(recoveredValue48);
            int[] recoveredValue50 = ((java.awt.image.DataBufferInt)(recoveredValue49)).getData();
            int[] recoveredValue51 = recoveredValue50;
            int recoveredValue52 = -2147483648;
            int[] recoveredValue53 = recoveredValue51;
            int recoveredValue54 = recoveredValue51.length;
            int recoveredValue55 = recoveredValue54;
            int recoveredValue56 = 0;
            int recoveredValue57 = (int)(recoveredValue52);
            int recoveredValue58 = (int)(recoveredValue56);
            int recoveredValue59 = (int)(0);
            looprecoveredValue60: while (true) {
               if (recoveredValue59 >= recoveredValue55) {
                  int recoveredValue61 = (recoveredValue57 + 1);
                  int recoveredValue62 = recoveredValue61;
                  java.awt.image.DataBuffer recoveredValue63 = ((java.awt.image.WritableRaster)(recoveredValue46)).getDataBuffer();
                  int[] recoveredValue64 = new int[1];
                  recoveredValue64[0] = 65535;
                  java.awt.image.WritableRaster recoveredValue65 = java.awt.image.Raster.createPackedRaster((java.awt.image.DataBuffer)(recoveredValue63), (int)(recoveredValue41), (int)(recoveredValue43), (int)(recoveredValue41), (int[])(recoveredValue64), (java.awt.Point)(null));
                  java.awt.image.WritableRaster recoveredValue66 = recoveredValue65;
                  com.spire.presentation.packages.sprwlea[] recoveredValue67 = new com.spire.presentation.packages.sprwlea[recoveredValue62];
                  com.spire.presentation.packages.sprwlea[] recoveredValue68 = recoveredValue67;
                  int recoveredValue69 = 0;
                  int recoveredValue70 = (int)(recoveredValue69);
                  int recoveredValue71 = (int)(0);
                  looprecoveredValue72: while (true) {
                     int recoveredValue73 = recoveredValue68.length;
                     if (recoveredValue71 >= recoveredValue73) {
                        com.spire.presentation.packages.sprijea recoveredValue75 = new com.spire.presentation.packages.sprijea((java.awt.image.Raster)(recoveredValue66), (int)(recoveredValue39), (com.spire.presentation.packages.sprwlea[])(recoveredValue68));
                        return (com.spire.presentation.packages.sprijea)(recoveredValue75);
                     } else {
                        com.spire.presentation.packages.sprwlea recoveredValue78 = new com.spire.presentation.packages.sprwlea((com.spire.presentation.packages.sprskea)((((com.spire.presentation.packages.sprinea)(this)).spr_u2031_)), (int)(arg2));
                        int recoveredValue79 = recoveredValue70 + (1);
                        ((java.lang.Object[])(recoveredValue68))[recoveredValue70] = recoveredValue78;
                        int recoveredValue80 = (int)(recoveredValue79);
                        int recoveredValue81 = (int)(recoveredValue79);
                        recoveredValue70 = recoveredValue80;
                        recoveredValue71 = recoveredValue81;
                        continue looprecoveredValue72;
                     }
                  }
               } else {
                  int recoveredValue82 = recoveredValue53[recoveredValue58];
                  int recoveredValue83 = recoveredValue82;
                  int recoveredValue84 = recoveredValue58 + (1);
                  int recoveredValue85 = (recoveredValue83 & 65535);
                  int recoveredValue86 = java.lang.Math.max((int)(recoveredValue57), (int)(recoveredValue85));
                  int recoveredValue87 = recoveredValue86;
                  int recoveredValue88 = (int)(recoveredValue87);
                  int recoveredValue89 = (int)(recoveredValue84);
                  int recoveredValue90 = (int)(recoveredValue84);
                  recoveredValue57 = recoveredValue88;
                  recoveredValue58 = recoveredValue89;
                  recoveredValue59 = recoveredValue90;
                  continue looprecoveredValue60;
               }
            }
         }
      }
   }

   private static int spr_u2512__u2120_(int arg0, int arg1) {
      int recoveredValue0 = (1 << arg1);
      int recoveredValue1 = (arg0 + recoveredValue0);
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = (recoveredValue2 >> arg1);
      return (int)(recoveredValue3);
   }

   private int spr_u2533__uFEFF__u2014__uFEFF__u2014_(int arg0, int arg1, java.util.List<com.spire.presentation.packages.sprpca> arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprskea recoveredValue0 = ((com.spire.presentation.packages.sprinea)(this)).spr_u2031_;
      long recoveredValue1 = ((com.spire.presentation.packages.sprskea)(recoveredValue0)).spr_u21AE__u2504_((int)(2));
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      switch (recoveredValue2) {
         case 0: case 1: {
         com.spire.presentation.packages.sprinea recoveredValue4 = (com.spire.presentation.packages.sprinea)(this);
         looprecoveredValue5: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sprskea recoveredValue6 = ((com.spire.presentation.packages.sprinea)(recoveredValue4)).spr_u2031_;
               long recoveredValue7 = ((com.spire.presentation.packages.sprskea)(recoveredValue6)).spr_u21AE__u2504_((int)(3));
               long recoveredValue8 = (recoveredValue7 + 2L);
               int recoveredValue9 = (int)(recoveredValue8);
               byte recoveredValue10 = (byte)(recoveredValue9);
               byte recoveredValue11 = recoveredValue10;
               int recoveredValue12 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue11));
               int recoveredValue13 = recoveredValue12;
               int recoveredValue14 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg1), (int)(recoveredValue11));
               int recoveredValue15 = recoveredValue14;
               int recoveredValue16 = (4 * recoveredValue13);
               int[] recoveredValue17 = new int[4];
               recoveredValue17[0] = 0;
               recoveredValue17[1] = 1;
               recoveredValue17[2] = 2;
               recoveredValue17[3] = 3;
               java.awt.image.WritableRaster recoveredValue18 = java.awt.image.Raster.createInterleavedRaster((int)(0), (int)(recoveredValue13), (int)(recoveredValue15), (int)(recoveredValue16), (int)(4), (int[])(recoveredValue17), (java.awt.Point)(null));
               java.awt.image.WritableRaster recoveredValue19 = recoveredValue18;
               ((com.spire.presentation.packages.sprinea)(recoveredValue4)).spr_u2328__uFEFF__u2014__uFEFF__u2014_((java.awt.image.WritableRaster)(recoveredValue18), (boolean)(((0 & 1) != 0)), (javax.imageio.ImageReadParam)(null), (int)(recoveredValue13), (int)(recoveredValue15));
               if (!(recoveredValue3 != 0)) {
                  com.spire.presentation.packages.sproiea recoveredValue21 = new com.spire.presentation.packages.sproiea((java.awt.image.Raster)(recoveredValue19), (byte)(recoveredValue11));
                  ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue21));
                  return (int)(arg0);
               }
               com.spire.presentation.packages.sprhdea recoveredValue23 = new com.spire.presentation.packages.sprhdea((java.awt.image.Raster)(recoveredValue19), (byte)(recoveredValue11));
               ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue23));
               return (int)(arg0);
            }
            com.spire.presentation.packages.sprinea recoveredValue24 = (com.spire.presentation.packages.sprinea)(recoveredValue4);
            recoveredValue4 = recoveredValue24;
            continue looprecoveredValue5;
         }
         }
         case 2: {
         com.spire.presentation.packages.sprmdea recoveredValue26 = new com.spire.presentation.packages.sprmdea();
         ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue26));
         return (int)(arg0);
         }
         case 3: {
         com.spire.presentation.packages.sprskea recoveredValue27 = ((com.spire.presentation.packages.sprinea)(this)).spr_u2031_;
         long recoveredValue28 = ((com.spire.presentation.packages.sprskea)(recoveredValue27)).spr_u21AE__u2504_((int)(8));
         int recoveredValue29 = (int)(recoveredValue28);
         int recoveredValue30 = (recoveredValue29 + 1);
         int recoveredValue31 = recoveredValue30;
         if (recoveredValue30 <= 16) {
            if (recoveredValue31 <= 4) {
               if (recoveredValue31 <= 2) {
                  int recoveredValue32 = 2;
                  int recoveredValue33 = (recoveredValue32 * 4);
                  byte[] recoveredValue34 = new byte[recoveredValue33];
                  byte[] recoveredValue35 = recoveredValue34;
                  java.awt.image.DataBufferByte recoveredValue38 = new java.awt.image.DataBufferByte((byte[])(recoveredValue35), (int)(((recoveredValue31 * 4))));
                  int recoveredValue39 = (recoveredValue31 * 4);
                  int[] recoveredValue40 = new int[4];
                  recoveredValue40[0] = 0;
                  recoveredValue40[1] = 1;
                  recoveredValue40[2] = 2;
                  recoveredValue40[3] = 3;
                  java.awt.image.WritableRaster recoveredValue41 = java.awt.image.Raster.createInterleavedRaster((java.awt.image.DataBuffer)(recoveredValue38), (int)(recoveredValue31), (int)(1), (int)(recoveredValue39), (int)(4), (int[])(recoveredValue40), (java.awt.Point)(null));
                  ((com.spire.presentation.packages.sprinea)(this)).spr_u2328__uFEFF__u2014__uFEFF__u2014_((java.awt.image.WritableRaster)(recoveredValue41), (boolean)(((0 & 1) != 0)), (javax.imageio.ImageReadParam)(null), (int)(recoveredValue31), (int)(1));
                  int recoveredValue42 = 4;
                  int recoveredValue43 = (int)(recoveredValue42);
                  int recoveredValue44 = (int)(4);
                  looprecoveredValue45: while (true) {
                     int recoveredValue46 = recoveredValue35.length;
                     if (recoveredValue44 >= recoveredValue46) {
                        if (recoveredValue31 <= 16) {
                           if (recoveredValue31 <= 4) {
                              if (recoveredValue31 <= 2) {
                                 byte recoveredValue47 = (byte)(3);
                                 byte recoveredValue48 = recoveredValue47;
                                 int recoveredValue49 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue48));
                                 int recoveredValue50 = recoveredValue49;
                                 com.spire.presentation.packages.sprhmea recoveredValue52 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue35), (byte)(recoveredValue48));
                                 ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue52));
                                 return (int)(recoveredValue49);
                              } else {
                                 byte recoveredValue53 = (byte)(2);
                                 byte recoveredValue54 = recoveredValue53;
                                 int recoveredValue55 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue54));
                                 int recoveredValue56 = recoveredValue55;
                                 com.spire.presentation.packages.sprhmea recoveredValue58 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue35), (byte)(recoveredValue54));
                                 ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue58));
                                 return (int)(recoveredValue55);
                              }
                           } else {
                              byte recoveredValue59 = (byte)(1);
                              byte recoveredValue60 = recoveredValue59;
                              int recoveredValue61 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue60));
                              int recoveredValue62 = recoveredValue61;
                              com.spire.presentation.packages.sprhmea recoveredValue64 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue35), (byte)(recoveredValue60));
                              ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue64));
                              return (int)(recoveredValue61);
                           }
                        } else {
                           byte recoveredValue65 = (byte)(0);
                           byte recoveredValue66 = recoveredValue65;
                           int recoveredValue67 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue66));
                           int recoveredValue68 = recoveredValue67;
                           com.spire.presentation.packages.sprhmea recoveredValue70 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue35), (byte)(recoveredValue66));
                           ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue70));
                           return (int)(recoveredValue67);
                        }
                     } else {
                        byte recoveredValue71 = recoveredValue35[recoveredValue43];
                        int recoveredValue72 = (recoveredValue43 - 4);
                        byte recoveredValue73 = recoveredValue35[recoveredValue72];
                        int recoveredValue74 = (recoveredValue71 + recoveredValue73);
                        byte recoveredValue75 = (byte)(recoveredValue74);
                        int recoveredValue76 = recoveredValue43 + (1);
                        recoveredValue35[recoveredValue43] = recoveredValue75;
                        int recoveredValue77 = (int)(recoveredValue76);
                        int recoveredValue78 = (int)(recoveredValue76);
                        recoveredValue43 = recoveredValue77;
                        recoveredValue44 = recoveredValue78;
                        continue looprecoveredValue45;
                     }
                  }
               } else {
                  int recoveredValue79 = 4;
                  int recoveredValue80 = (recoveredValue79 * 4);
                  byte[] recoveredValue81 = new byte[recoveredValue80];
                  byte[] recoveredValue82 = recoveredValue81;
                  java.awt.image.DataBufferByte recoveredValue85 = new java.awt.image.DataBufferByte((byte[])(recoveredValue82), (int)(((recoveredValue31 * 4))));
                  int recoveredValue86 = (recoveredValue31 * 4);
                  int[] recoveredValue87 = new int[4];
                  recoveredValue87[0] = 0;
                  recoveredValue87[1] = 1;
                  recoveredValue87[2] = 2;
                  recoveredValue87[3] = 3;
                  java.awt.image.WritableRaster recoveredValue88 = java.awt.image.Raster.createInterleavedRaster((java.awt.image.DataBuffer)(recoveredValue85), (int)(recoveredValue31), (int)(1), (int)(recoveredValue86), (int)(4), (int[])(recoveredValue87), (java.awt.Point)(null));
                  ((com.spire.presentation.packages.sprinea)(this)).spr_u2328__uFEFF__u2014__uFEFF__u2014_((java.awt.image.WritableRaster)(recoveredValue88), (boolean)(((0 & 1) != 0)), (javax.imageio.ImageReadParam)(null), (int)(recoveredValue31), (int)(1));
                  int recoveredValue89 = 4;
                  int recoveredValue90 = (int)(recoveredValue89);
                  int recoveredValue91 = (int)(4);
                  looprecoveredValue92: while (true) {
                     int recoveredValue93 = recoveredValue82.length;
                     if (recoveredValue91 >= recoveredValue93) {
                        if (recoveredValue31 <= 16) {
                           if (recoveredValue31 <= 4) {
                              if (recoveredValue31 <= 2) {
                                 byte recoveredValue94 = (byte)(3);
                                 byte recoveredValue95 = recoveredValue94;
                                 int recoveredValue96 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue95));
                                 int recoveredValue97 = recoveredValue96;
                                 com.spire.presentation.packages.sprhmea recoveredValue99 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue82), (byte)(recoveredValue95));
                                 ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue99));
                                 return (int)(recoveredValue96);
                              } else {
                                 byte recoveredValue100 = (byte)(2);
                                 byte recoveredValue101 = recoveredValue100;
                                 int recoveredValue102 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue101));
                                 int recoveredValue103 = recoveredValue102;
                                 com.spire.presentation.packages.sprhmea recoveredValue105 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue82), (byte)(recoveredValue101));
                                 ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue105));
                                 return (int)(recoveredValue102);
                              }
                           } else {
                              byte recoveredValue106 = (byte)(1);
                              byte recoveredValue107 = recoveredValue106;
                              int recoveredValue108 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue107));
                              int recoveredValue109 = recoveredValue108;
                              com.spire.presentation.packages.sprhmea recoveredValue111 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue82), (byte)(recoveredValue107));
                              ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue111));
                              return (int)(recoveredValue108);
                           }
                        } else {
                           byte recoveredValue112 = (byte)(0);
                           byte recoveredValue113 = recoveredValue112;
                           int recoveredValue114 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue113));
                           int recoveredValue115 = recoveredValue114;
                           com.spire.presentation.packages.sprhmea recoveredValue117 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue82), (byte)(recoveredValue113));
                           ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue117));
                           return (int)(recoveredValue114);
                        }
                     } else {
                        byte recoveredValue118 = recoveredValue82[recoveredValue90];
                        int recoveredValue119 = (recoveredValue90 - 4);
                        byte recoveredValue120 = recoveredValue82[recoveredValue119];
                        int recoveredValue121 = (recoveredValue118 + recoveredValue120);
                        byte recoveredValue122 = (byte)(recoveredValue121);
                        int recoveredValue123 = recoveredValue90 + (1);
                        recoveredValue82[recoveredValue90] = recoveredValue122;
                        int recoveredValue124 = (int)(recoveredValue123);
                        int recoveredValue125 = (int)(recoveredValue123);
                        recoveredValue90 = recoveredValue124;
                        recoveredValue91 = recoveredValue125;
                        continue looprecoveredValue92;
                     }
                  }
               }
            } else {
               int recoveredValue126 = 16;
               int recoveredValue127 = (recoveredValue126 * 4);
               byte[] recoveredValue128 = new byte[recoveredValue127];
               byte[] recoveredValue129 = recoveredValue128;
               java.awt.image.DataBufferByte recoveredValue132 = new java.awt.image.DataBufferByte((byte[])(recoveredValue129), (int)(((recoveredValue31 * 4))));
               int recoveredValue133 = (recoveredValue31 * 4);
               int[] recoveredValue134 = new int[4];
               recoveredValue134[0] = 0;
               recoveredValue134[1] = 1;
               recoveredValue134[2] = 2;
               recoveredValue134[3] = 3;
               java.awt.image.WritableRaster recoveredValue135 = java.awt.image.Raster.createInterleavedRaster((java.awt.image.DataBuffer)(recoveredValue132), (int)(recoveredValue31), (int)(1), (int)(recoveredValue133), (int)(4), (int[])(recoveredValue134), (java.awt.Point)(null));
               ((com.spire.presentation.packages.sprinea)(this)).spr_u2328__uFEFF__u2014__uFEFF__u2014_((java.awt.image.WritableRaster)(recoveredValue135), (boolean)(((0 & 1) != 0)), (javax.imageio.ImageReadParam)(null), (int)(recoveredValue31), (int)(1));
               int recoveredValue136 = 4;
               int recoveredValue137 = (int)(recoveredValue136);
               int recoveredValue138 = (int)(4);
               looprecoveredValue139: while (true) {
                  int recoveredValue140 = recoveredValue129.length;
                  if (recoveredValue138 >= recoveredValue140) {
                     if (recoveredValue31 <= 16) {
                        if (recoveredValue31 <= 4) {
                           if (recoveredValue31 <= 2) {
                              byte recoveredValue141 = (byte)(3);
                              byte recoveredValue142 = recoveredValue141;
                              int recoveredValue143 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue142));
                              int recoveredValue144 = recoveredValue143;
                              com.spire.presentation.packages.sprhmea recoveredValue146 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue129), (byte)(recoveredValue142));
                              ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue146));
                              return (int)(recoveredValue143);
                           } else {
                              byte recoveredValue147 = (byte)(2);
                              byte recoveredValue148 = recoveredValue147;
                              int recoveredValue149 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue148));
                              int recoveredValue150 = recoveredValue149;
                              com.spire.presentation.packages.sprhmea recoveredValue152 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue129), (byte)(recoveredValue148));
                              ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue152));
                              return (int)(recoveredValue149);
                           }
                        } else {
                           byte recoveredValue153 = (byte)(1);
                           byte recoveredValue154 = recoveredValue153;
                           int recoveredValue155 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue154));
                           int recoveredValue156 = recoveredValue155;
                           com.spire.presentation.packages.sprhmea recoveredValue158 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue129), (byte)(recoveredValue154));
                           ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue158));
                           return (int)(recoveredValue155);
                        }
                     } else {
                        byte recoveredValue159 = (byte)(0);
                        byte recoveredValue160 = recoveredValue159;
                        int recoveredValue161 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue160));
                        int recoveredValue162 = recoveredValue161;
                        com.spire.presentation.packages.sprhmea recoveredValue164 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue129), (byte)(recoveredValue160));
                        ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue164));
                        return (int)(recoveredValue161);
                     }
                  } else {
                     byte recoveredValue165 = recoveredValue129[recoveredValue137];
                     int recoveredValue166 = (recoveredValue137 - 4);
                     byte recoveredValue167 = recoveredValue129[recoveredValue166];
                     int recoveredValue168 = (recoveredValue165 + recoveredValue167);
                     byte recoveredValue169 = (byte)(recoveredValue168);
                     int recoveredValue170 = recoveredValue137 + (1);
                     recoveredValue129[recoveredValue137] = recoveredValue169;
                     int recoveredValue171 = (int)(recoveredValue170);
                     int recoveredValue172 = (int)(recoveredValue170);
                     recoveredValue137 = recoveredValue171;
                     recoveredValue138 = recoveredValue172;
                     continue looprecoveredValue139;
                  }
               }
            }
         } else {
            int recoveredValue173 = 256;
            int recoveredValue174 = (recoveredValue173 * 4);
            byte[] recoveredValue175 = new byte[recoveredValue174];
            byte[] recoveredValue176 = recoveredValue175;
            java.awt.image.DataBufferByte recoveredValue179 = new java.awt.image.DataBufferByte((byte[])(recoveredValue176), (int)(((recoveredValue31 * 4))));
            int recoveredValue180 = (recoveredValue31 * 4);
            int[] recoveredValue181 = new int[4];
            recoveredValue181[0] = 0;
            recoveredValue181[1] = 1;
            recoveredValue181[2] = 2;
            recoveredValue181[3] = 3;
            java.awt.image.WritableRaster recoveredValue182 = java.awt.image.Raster.createInterleavedRaster((java.awt.image.DataBuffer)(recoveredValue179), (int)(recoveredValue31), (int)(1), (int)(recoveredValue180), (int)(4), (int[])(recoveredValue181), (java.awt.Point)(null));
            ((com.spire.presentation.packages.sprinea)(this)).spr_u2328__uFEFF__u2014__uFEFF__u2014_((java.awt.image.WritableRaster)(recoveredValue182), (boolean)(((0 & 1) != 0)), (javax.imageio.ImageReadParam)(null), (int)(recoveredValue31), (int)(1));
            int recoveredValue183 = 4;
            int recoveredValue184 = (int)(recoveredValue183);
            int recoveredValue185 = (int)(4);
            looprecoveredValue186: while (true) {
               int recoveredValue187 = recoveredValue176.length;
               if (recoveredValue185 >= recoveredValue187) {
                  if (recoveredValue31 <= 16) {
                     if (recoveredValue31 <= 4) {
                        if (recoveredValue31 <= 2) {
                           byte recoveredValue188 = (byte)(3);
                           byte recoveredValue189 = recoveredValue188;
                           int recoveredValue190 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue189));
                           int recoveredValue191 = recoveredValue190;
                           com.spire.presentation.packages.sprhmea recoveredValue193 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue176), (byte)(recoveredValue189));
                           ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue193));
                           return (int)(recoveredValue190);
                        } else {
                           byte recoveredValue194 = (byte)(2);
                           byte recoveredValue195 = recoveredValue194;
                           int recoveredValue196 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue195));
                           int recoveredValue197 = recoveredValue196;
                           com.spire.presentation.packages.sprhmea recoveredValue199 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue176), (byte)(recoveredValue195));
                           ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue199));
                           return (int)(recoveredValue196);
                        }
                     } else {
                        byte recoveredValue200 = (byte)(1);
                        byte recoveredValue201 = recoveredValue200;
                        int recoveredValue202 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue201));
                        int recoveredValue203 = recoveredValue202;
                        com.spire.presentation.packages.sprhmea recoveredValue205 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue176), (byte)(recoveredValue201));
                        ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue205));
                        return (int)(recoveredValue202);
                     }
                  } else {
                     byte recoveredValue206 = (byte)(0);
                     byte recoveredValue207 = recoveredValue206;
                     int recoveredValue208 = com.spire.presentation.packages.sprinea.spr_u2512__u2120_((int)(arg0), (int)(recoveredValue207));
                     int recoveredValue209 = recoveredValue208;
                     com.spire.presentation.packages.sprhmea recoveredValue211 = new com.spire.presentation.packages.sprhmea((byte[])(recoveredValue176), (byte)(recoveredValue207));
                     ((java.util.List)(arg2)).add((int)(0), (java.lang.Object)(recoveredValue211));
                     return (int)(recoveredValue208);
                  }
               } else {
                  byte recoveredValue212 = recoveredValue176[recoveredValue184];
                  int recoveredValue213 = (recoveredValue184 - 4);
                  byte recoveredValue214 = recoveredValue176[recoveredValue213];
                  int recoveredValue215 = (recoveredValue212 + recoveredValue214);
                  byte recoveredValue216 = (byte)(recoveredValue215);
                  int recoveredValue217 = recoveredValue184 + (1);
                  recoveredValue176[recoveredValue184] = recoveredValue216;
                  int recoveredValue218 = (int)(recoveredValue217);
                  int recoveredValue219 = (int)(recoveredValue217);
                  recoveredValue184 = recoveredValue218;
                  recoveredValue185 = recoveredValue219;
                  continue looprecoveredValue186;
               }
            }
         }
         }
         default: {
         java.lang.AssertionError recoveredValue228 = new java.lang.AssertionError((java.lang.Object)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprtza.spr_u2156__u201C_((java.lang.String)(("\u001f~ q:y20\"b7~%v9b;D/`3*v"))))))))).append((int)(recoveredValue3))))).toString())));
         throw recoveredValue228;
         }
      }
   }

   private void spr_u2526__uFEFF__u2014__uFEFF__u2014_(java.awt.image.WritableRaster arg0, com.spire.presentation.packages.sprijea arg1, com.spire.presentation.packages.sprsmea arg2) throws java.io.IOException {
      int recoveredValue0 = ((java.awt.image.WritableRaster)(arg0)).getWidth();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.WritableRaster)(arg0)).getHeight();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u203C_;
      int recoveredValue11;
      joinrecoveredValue5: {
if (recoveredValue4 != 0) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u203C_;
         int recoveredValue7 = (1 << recoveredValue6);
         int recoveredValue8 = (recoveredValue7 - 1);
         recoveredValue11 = (int)(recoveredValue8);
         break joinrecoveredValue5;
      } else {
         recoveredValue11 = (int)(-1);
         break joinrecoveredValue5;
      }
      }
      int recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprwlea[] recoveredValue13 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u2031_;
      com.spire.presentation.packages.sprwlea recoveredValue14 = recoveredValue13[0];
      com.spire.presentation.packages.sprwlea recoveredValue15 = recoveredValue14;
      byte[] recoveredValue16 = new byte[4];
      byte[] recoveredValue17 = recoveredValue16;
      int recoveredValue18 = 0;
      com.spire.presentation.packages.sprwlea recoveredValue19 = (com.spire.presentation.packages.sprwlea)(recoveredValue15);
      int recoveredValue20 = (int)(recoveredValue18);
      int recoveredValue21 = (int)(0);
      looprecoveredValue22: while (true) {
         if (recoveredValue21 >= recoveredValue3) {
            return;
         } else {
            int recoveredValue23 = 0;
            com.spire.presentation.packages.sprwlea recoveredValue24 = (com.spire.presentation.packages.sprwlea)(recoveredValue19);
            int recoveredValue25 = (int)(recoveredValue20);
            int recoveredValue26 = (int)(recoveredValue23);
            int recoveredValue27 = (int)(0);
            looprecoveredValue28: while (true) {
               if (recoveredValue27 >= recoveredValue1) {
                  int recoveredValue29 = recoveredValue25 + (1);
                  com.spire.presentation.packages.sprwlea recoveredValue30 = (com.spire.presentation.packages.sprwlea)(recoveredValue24);
                  int recoveredValue31 = (int)(recoveredValue29);
                  int recoveredValue32 = (int)(recoveredValue29);
                  recoveredValue19 = recoveredValue30;
                  recoveredValue20 = recoveredValue31;
                  recoveredValue21 = recoveredValue32;
                  continue looprecoveredValue22;
               } else {
                  int recoveredValue33 = (recoveredValue26 & recoveredValue12);
                  com.spire.presentation.packages.sprwlea recoveredValue49;
                  joinrecoveredValue34: {
            if (recoveredValue33 != 0) {
                     recoveredValue49 = (com.spire.presentation.packages.sprwlea)(recoveredValue24);
                     break joinrecoveredValue34;
                  } else {
                     java.awt.image.Raster recoveredValue36 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u201D_;
                     if (recoveredValue36 == null) {
                        recoveredValue49 = (com.spire.presentation.packages.sprwlea)(recoveredValue24);
                        break joinrecoveredValue34;
                     } else {
                        java.awt.image.Raster recoveredValue38 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u201D_;
                        int recoveredValue39 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u203C_;
                        int recoveredValue40 = (recoveredValue26 >> recoveredValue39);
                        int recoveredValue41 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u203C_;
                        int recoveredValue42 = (recoveredValue25 >> recoveredValue41);
                        int recoveredValue43 = ((java.awt.image.Raster)(recoveredValue38)).getSample((int)(recoveredValue40), (int)(recoveredValue42), (int)(0));
                        int recoveredValue44 = recoveredValue43;
                        com.spire.presentation.packages.sprwlea[] recoveredValue45 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u2031_;
                        com.spire.presentation.packages.sprwlea recoveredValue46 = recoveredValue45[recoveredValue44];
                        com.spire.presentation.packages.sprwlea recoveredValue47 = recoveredValue46;
                        recoveredValue49 = (com.spire.presentation.packages.sprwlea)(recoveredValue47);
                        break joinrecoveredValue34;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprldea recoveredValue50 = ((com.spire.presentation.packages.sprwlea)(recoveredValue49)).spr_u201D_;
                  com.spire.presentation.packages.sprskea recoveredValue51 = ((com.spire.presentation.packages.sprinea)(this)).spr_u2031_;
                  short recoveredValue52 = ((com.spire.presentation.packages.sprldea)(recoveredValue50)).spr_u2533__u2120_((com.spire.presentation.packages.sprskea)(recoveredValue51));
                  short recoveredValue53 = recoveredValue52;
                  com.spire.presentation.packages.sprwlea recoveredValue82;
                  int recoveredValue83;
                  int recoveredValue84;
                  joinrecoveredValue54: {
            if (recoveredValue52 >= 256) {
                     if (recoveredValue53 >= 280) {
                        this.spr_u21AE__uFEFF__u2014__uFEFF__u2014_((java.awt.image.WritableRaster)(arg0), (com.spire.presentation.packages.sprsmea)(arg2), (byte[])(recoveredValue17), (int)(recoveredValue25), (int)(recoveredValue26), (short)(recoveredValue53));
                        recoveredValue82 = (com.spire.presentation.packages.sprwlea)(recoveredValue49);
            recoveredValue83 = (int)(recoveredValue25);
            recoveredValue84 = (int)(recoveredValue26);
                        break joinrecoveredValue54;
                     } else {
                        int recoveredValue56 = recoveredValue26 + (-1);
                        int recoveredValue57 = this.spr_u2553__uFEFF__u2014__uFEFF__u2014_((java.awt.image.WritableRaster)(arg0), (com.spire.presentation.packages.sprsmea)(arg2), (int)(recoveredValue1), (com.spire.presentation.packages.sprwlea)(recoveredValue49), (byte[])(recoveredValue17), (short)(recoveredValue53), (int)(recoveredValue26), (int)(recoveredValue25));
                        int recoveredValue58 = recoveredValue57;
                        int recoveredValue59 = (recoveredValue56 + recoveredValue58);
                        int recoveredValue60 = (recoveredValue59 / recoveredValue1);
                        int recoveredValue61 = (recoveredValue25 + recoveredValue60);
                        int recoveredValue62 = recoveredValue61;
                        int recoveredValue63 = (recoveredValue56 + recoveredValue58);
                        int recoveredValue64 = (recoveredValue63 % recoveredValue1);
                        int recoveredValue65 = recoveredValue64;
                        if (recoveredValue62 >= recoveredValue3) {
                           recoveredValue82 = (com.spire.presentation.packages.sprwlea)(recoveredValue49);
            recoveredValue83 = (int)(recoveredValue62);
            recoveredValue84 = (int)(recoveredValue65);
                           break joinrecoveredValue54;
                        } else {
                           if (recoveredValue65 >= recoveredValue1) {
                              recoveredValue82 = (com.spire.presentation.packages.sprwlea)(recoveredValue49);
            recoveredValue83 = (int)(recoveredValue62);
            recoveredValue84 = (int)(recoveredValue65);
                              break joinrecoveredValue54;
                           } else {
                              java.awt.image.Raster recoveredValue68 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u201D_;
                              if (recoveredValue68 == null) {
                                 recoveredValue82 = (com.spire.presentation.packages.sprwlea)(recoveredValue49);
            recoveredValue83 = (int)(recoveredValue62);
            recoveredValue84 = (int)(recoveredValue65);
                                 break joinrecoveredValue54;
                              } else {
                                 java.awt.image.Raster recoveredValue70 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u201D_;
                                 int recoveredValue71 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u203C_;
                                 int recoveredValue72 = (recoveredValue65 >> recoveredValue71);
                                 int recoveredValue73 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u203C_;
                                 int recoveredValue74 = (recoveredValue62 >> recoveredValue73);
                                 int recoveredValue75 = ((java.awt.image.Raster)(recoveredValue70)).getSample((int)(recoveredValue72), (int)(recoveredValue74), (int)(0));
                                 int recoveredValue76 = recoveredValue75;
                                 com.spire.presentation.packages.sprwlea[] recoveredValue77 = ((com.spire.presentation.packages.sprijea)(arg1)).spr_u2031_;
                                 com.spire.presentation.packages.sprwlea recoveredValue78 = recoveredValue77[recoveredValue76];
                                 com.spire.presentation.packages.sprwlea recoveredValue79 = recoveredValue78;
                                 recoveredValue82 = (com.spire.presentation.packages.sprwlea)(recoveredValue79);
            recoveredValue83 = (int)(recoveredValue62);
            recoveredValue84 = (int)(recoveredValue65);
                                 break joinrecoveredValue54;
                              }
                           }
                        }
                     }
                  } else {
                     this.spr_u224C__uFEFF__u2014__uFEFF__u2014_((java.awt.image.WritableRaster)(arg0), (com.spire.presentation.packages.sprsmea)(arg2), (com.spire.presentation.packages.sprwlea)(recoveredValue49), (byte[])(recoveredValue17), (int)(recoveredValue25), (int)(recoveredValue26), (short)(recoveredValue53));
                     recoveredValue82 = (com.spire.presentation.packages.sprwlea)(recoveredValue49);
            recoveredValue83 = (int)(recoveredValue25);
            recoveredValue84 = (int)(recoveredValue26);
                     break joinrecoveredValue54;
                  }
                  }
                  int recoveredValue85 = recoveredValue84 + (1);
                  com.spire.presentation.packages.sprwlea recoveredValue86 = (com.spire.presentation.packages.sprwlea)(recoveredValue82);
                  int recoveredValue87 = (int)(recoveredValue83);
                  int recoveredValue88 = (int)(recoveredValue85);
                  int recoveredValue89 = (int)(recoveredValue85);
                  recoveredValue24 = recoveredValue86;
                  recoveredValue25 = recoveredValue87;
                  recoveredValue26 = recoveredValue88;
                  recoveredValue27 = recoveredValue89;
                  continue looprecoveredValue28;
               }
            }
         }
      }
   }

   private void spr_u21AE__uFEFF__u2014__uFEFF__u2014_(java.awt.image.WritableRaster arg0, com.spire.presentation.packages.sprsmea arg1, byte[] arg2, int arg3, int arg4, short arg5) {
      int recoveredValue0 = (arg5 - 256);
      int recoveredValue1 = (recoveredValue0 - 24);
      int recoveredValue2 = ((com.spire.presentation.packages.sprsmea)(arg1)).spr_u2501__u2013_((int)(recoveredValue1));
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue3 >> 16);
      int recoveredValue5 = (recoveredValue4 & 255);
      byte recoveredValue6 = (byte)(recoveredValue5);
      arg2[0] = recoveredValue6;
      int recoveredValue7 = (recoveredValue3 >> 8);
      int recoveredValue8 = (recoveredValue7 & 255);
      byte recoveredValue9 = (byte)(recoveredValue8);
      arg2[1] = recoveredValue9;
      int recoveredValue10 = (recoveredValue3 & 255);
      byte recoveredValue11 = (byte)(recoveredValue10);
      arg2[2] = recoveredValue11;
      int recoveredValue12 = (recoveredValue3 >>> 24);
      byte recoveredValue13 = (byte)(recoveredValue12);
      arg2[3] = recoveredValue13;
      ((java.awt.image.WritableRaster)(arg0)).setDataElements((int)(arg4), (int)(arg3), (java.lang.Object)(arg2));
      return;
   }

   private void spr_u224C__uFEFF__u2014__uFEFF__u2014_(java.awt.image.WritableRaster arg0, com.spire.presentation.packages.sprsmea arg1, com.spire.presentation.packages.sprwlea arg2, byte[] arg3, int arg4, int arg5, short arg6) throws java.io.IOException {
      com.spire.presentation.packages.sprldea recoveredValue0 = ((com.spire.presentation.packages.sprwlea)(arg2)).spr_u2020_;
      com.spire.presentation.packages.sprskea recoveredValue1 = ((com.spire.presentation.packages.sprinea)(this)).spr_u2031_;
      short recoveredValue2 = ((com.spire.presentation.packages.sprldea)(recoveredValue0)).spr_u2533__u2120_((com.spire.presentation.packages.sprskea)(recoveredValue1));
      byte recoveredValue3 = (byte)(recoveredValue2);
      byte recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprldea recoveredValue5 = ((com.spire.presentation.packages.sprwlea)(arg2)).spr_u2026_;
      com.spire.presentation.packages.sprskea recoveredValue6 = ((com.spire.presentation.packages.sprinea)(this)).spr_u2031_;
      short recoveredValue7 = ((com.spire.presentation.packages.sprldea)(recoveredValue5)).spr_u2533__u2120_((com.spire.presentation.packages.sprskea)(recoveredValue6));
      byte recoveredValue8 = (byte)(recoveredValue7);
      byte recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprldea recoveredValue10 = ((com.spire.presentation.packages.sprwlea)(arg2)).spr_u2031_;
      com.spire.presentation.packages.sprskea recoveredValue11 = ((com.spire.presentation.packages.sprinea)(this)).spr_u2031_;
      short recoveredValue12 = ((com.spire.presentation.packages.sprldea)(recoveredValue10)).spr_u2533__u2120_((com.spire.presentation.packages.sprskea)(recoveredValue11));
      byte recoveredValue13 = (byte)(recoveredValue12);
      byte recoveredValue14 = recoveredValue13;
      arg3[0] = recoveredValue4;
      byte recoveredValue15 = (byte)(arg6);
      arg3[1] = recoveredValue15;
      arg3[2] = recoveredValue9;
      arg3[3] = recoveredValue14;
      ((java.awt.image.WritableRaster)(arg0)).setDataElements((int)(arg5), (int)(arg4), (java.lang.Object)(arg3));
      if (arg1 == null) {
         return;
      } else {
         int recoveredValue16 = (recoveredValue14 & 255);
         int recoveredValue17 = (recoveredValue16 << 24);
         int recoveredValue18 = (recoveredValue4 & 255);
         int recoveredValue19 = (recoveredValue18 << 16);
         int recoveredValue20 = (recoveredValue17 | recoveredValue19);
         int recoveredValue21 = (arg6 & 255);
         int recoveredValue22 = (recoveredValue21 << 8);
         int recoveredValue23 = (recoveredValue20 | recoveredValue22);
         int recoveredValue24 = (recoveredValue9 & 255);
         int recoveredValue25 = (recoveredValue23 | recoveredValue24);
         ((com.spire.presentation.packages.sprsmea)(arg1)).spr_u2543__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue25));
         return;
      }
   }

   private int spr_u2553__uFEFF__u2014__uFEFF__u2014_(java.awt.image.WritableRaster arg0, com.spire.presentation.packages.sprsmea arg1, int arg2, com.spire.presentation.packages.sprwlea arg3, byte[] arg4, short arg5, int arg6, int arg7) throws java.io.IOException {
      int recoveredValue0 = (arg5 - 256);
      int recoveredValue1 = this.spr_u2526__u2120_((int)(recoveredValue0));
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprldea recoveredValue3 = ((com.spire.presentation.packages.sprwlea)(arg3)).spr_u203C_;
      com.spire.presentation.packages.sprskea recoveredValue4 = ((com.spire.presentation.packages.sprinea)(this)).spr_u2031_;
      short recoveredValue5 = ((com.spire.presentation.packages.sprldea)(recoveredValue3)).spr_u2533__u2120_((com.spire.presentation.packages.sprskea)(recoveredValue4));
      int recoveredValue6 = this.spr_u2526__u2120_((int)(recoveredValue5));
      int recoveredValue7 = recoveredValue6;
      int recoveredValue32;
      int recoveredValue33;
      int recoveredValue34;
      joinrecoveredValue8: {
if (recoveredValue6 <= 120) {
         byte[] recoveredValue9 = com.spire.presentation.packages.sprinea.spr_u203C_;
         int recoveredValue10 = (recoveredValue7 - 1);
         byte recoveredValue11 = recoveredValue9[recoveredValue10];
         int recoveredValue12 = (recoveredValue11 & 15);
         int recoveredValue13 = (8 - recoveredValue12);
         int recoveredValue14 = (arg6 - recoveredValue13);
         int recoveredValue15 = recoveredValue14;
         byte[] recoveredValue16 = com.spire.presentation.packages.sprinea.spr_u203C_;
         int recoveredValue17 = (recoveredValue7 - 1);
         byte recoveredValue18 = recoveredValue16[recoveredValue17];
         int recoveredValue19 = (recoveredValue18 >> 4);
         int recoveredValue20 = (arg7 - recoveredValue19);
         int recoveredValue21 = recoveredValue20;
         recoveredValue32 = (int)(recoveredValue15);
recoveredValue33 = (int)(recoveredValue21);
recoveredValue34 = (int)(recoveredValue15);
         break joinrecoveredValue8;
      } else {
         int recoveredValue23 = (recoveredValue7 - 120);
         int recoveredValue24 = recoveredValue23;
         int recoveredValue25 = (recoveredValue24 / arg2);
         int recoveredValue26 = (arg7 - recoveredValue25);
         int recoveredValue27 = recoveredValue26;
         int recoveredValue28 = (recoveredValue24 % arg2);
         int recoveredValue29 = (arg6 - recoveredValue28);
         int recoveredValue30 = recoveredValue29;
         recoveredValue32 = (int)(recoveredValue30);
recoveredValue33 = (int)(recoveredValue27);
recoveredValue34 = (int)(recoveredValue29);
         break joinrecoveredValue8;
      }
      }
      int recoveredValue49;
      int recoveredValue50;
      joinrecoveredValue35: {
if (recoveredValue34 >= 0) {
         int recoveredValue42;
         int recoveredValue43;
         joinrecoveredValue36: {
   if (recoveredValue32 < arg2) {
            recoveredValue42 = (int)(recoveredValue32);
   recoveredValue43 = (int)(recoveredValue33);
            break joinrecoveredValue36;
         } else {
            int recoveredValue38 = recoveredValue33 + (1);
            int recoveredValue39 = (recoveredValue32 - arg2);
            int recoveredValue40 = recoveredValue39;
            recoveredValue42 = (int)(recoveredValue40);
   recoveredValue43 = (int)(recoveredValue38);
            break joinrecoveredValue36;
         }
         }
         recoveredValue49 = (int)(recoveredValue42);
recoveredValue50 = (int)(recoveredValue43);
         break joinrecoveredValue35;
      } else {
         int recoveredValue45 = (recoveredValue32 + arg2);
         int recoveredValue46 = recoveredValue33 + (-1);
         int recoveredValue47 = recoveredValue45;
         recoveredValue49 = (int)(recoveredValue47);
recoveredValue50 = (int)(recoveredValue46);
         break joinrecoveredValue35;
      }
      }
      int recoveredValue51 = recoveredValue2;
      int recoveredValue52 = (int)(arg6);
      int recoveredValue53 = (int)(arg7);
      int recoveredValue54 = (int)(recoveredValue49);
      int recoveredValue55 = (int)(recoveredValue50);
      int recoveredValue56 = (int)(recoveredValue51);
      int recoveredValue57 = (int)(recoveredValue51);
      looprecoveredValue58: while (true) {
         if (recoveredValue57 <= 0) {
            return (int)(recoveredValue2);
         } else {
            int recoveredValue64;
            int recoveredValue65;
            joinrecoveredValue59: {
      if (recoveredValue52 != arg2) {
               recoveredValue64 = (int)(recoveredValue52);
      recoveredValue65 = (int)(recoveredValue53);
               break joinrecoveredValue59;
            } else {
               int recoveredValue61 = recoveredValue53 + (1);
               int recoveredValue62 = 0;
               recoveredValue64 = (int)(recoveredValue62);
      recoveredValue65 = (int)(recoveredValue61);
               break joinrecoveredValue59;
            }
            }
            java.lang.Object recoveredValue66 = ((java.awt.image.WritableRaster)(arg0)).getDataElements((int)(recoveredValue54), (int)(recoveredValue55), (java.lang.Object)(arg4));
            int recoveredValue67 = recoveredValue54 + (1);
            ((java.awt.image.WritableRaster)(arg0)).setDataElements((int)(recoveredValue64), (int)(recoveredValue65), (java.lang.Object)(arg4));
            int recoveredValue73;
            int recoveredValue74;
            joinrecoveredValue68: {
      if (recoveredValue67 != arg2) {
               recoveredValue73 = (int)(recoveredValue67);
      recoveredValue74 = (int)(recoveredValue55);
               break joinrecoveredValue68;
            } else {
               int recoveredValue70 = recoveredValue55 + (1);
               int recoveredValue71 = 0;
               recoveredValue73 = (int)(recoveredValue71);
      recoveredValue74 = (int)(recoveredValue70);
               break joinrecoveredValue68;
            }
            }
            joinrecoveredValue75: {
      if (arg1 == null) {
               
               break joinrecoveredValue75;
            } else {
               byte recoveredValue77 = arg4[3];
               int recoveredValue78 = (recoveredValue77 & 255);
               int recoveredValue79 = (recoveredValue78 << 24);
               byte recoveredValue80 = arg4[0];
               int recoveredValue81 = (recoveredValue80 & 255);
               int recoveredValue82 = (recoveredValue81 << 16);
               int recoveredValue83 = (recoveredValue79 | recoveredValue82);
               byte recoveredValue84 = arg4[1];
               int recoveredValue85 = (recoveredValue84 & 255);
               int recoveredValue86 = (recoveredValue85 << 8);
               int recoveredValue87 = (recoveredValue83 | recoveredValue86);
               byte recoveredValue88 = arg4[2];
               int recoveredValue89 = (recoveredValue88 & 255);
               int recoveredValue90 = (recoveredValue87 | recoveredValue89);
               ((com.spire.presentation.packages.sprsmea)(arg1)).spr_u2543__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue90));
               
               break joinrecoveredValue75;
            }
            }
            int recoveredValue92 = recoveredValue64 + (1);
            int recoveredValue93 = recoveredValue56 + (-1);
            int recoveredValue94 = (int)(recoveredValue92);
            int recoveredValue95 = (int)(recoveredValue65);
            int recoveredValue96 = (int)(recoveredValue73);
            int recoveredValue97 = (int)(recoveredValue74);
            int recoveredValue98 = (int)(recoveredValue93);
            int recoveredValue99 = (int)(recoveredValue93);
            recoveredValue52 = recoveredValue94;
            recoveredValue53 = recoveredValue95;
            recoveredValue54 = recoveredValue96;
            recoveredValue55 = recoveredValue97;
            recoveredValue56 = recoveredValue98;
            recoveredValue57 = recoveredValue99;
            continue looprecoveredValue58;
         }
      }
   }

   private int spr_u2526__u2120_(int arg0) throws java.io.IOException {
      if (!(arg0 >= 4)) {
         int recoveredValue0 = (arg0 + 1);
         return (int)(recoveredValue0);
      }
      int recoveredValue1 = (arg0 - 2);
      int recoveredValue2 = (recoveredValue1 >> 1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg0 & 1);
      int recoveredValue5 = (2 + recoveredValue4);
      int recoveredValue6 = (recoveredValue5 << recoveredValue3);
      com.spire.presentation.packages.sprskea recoveredValue7 = ((com.spire.presentation.packages.sprinea)(this)).spr_u2031_;
      long recoveredValue8 = ((com.spire.presentation.packages.sprskea)(recoveredValue7)).spr_u21AE__u2504_((int)(recoveredValue3));
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (recoveredValue6 + recoveredValue9);
      int recoveredValue11 = (recoveredValue10 + 1);
      return (int)(recoveredValue11);
   }
}
