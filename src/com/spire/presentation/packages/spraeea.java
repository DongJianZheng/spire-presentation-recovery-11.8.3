package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.IndexColorModel;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.util.Iterator;
import java.util.SortedMap;
import java.util.TreeMap;
import javax.imageio.stream.ImageInputStream;

public class spraeea {
   private final BufferedImage spr_u2026_;
   public static SortedMap<Integer, Integer> spr_u203C_ = new TreeMap<>();
   public static SortedMap<Integer, Integer> spr_u201D_ = new TreeMap<>();
   private final sprheea spr_u2031_;

   public spraeea(ImageInputStream imageinputstream, boolean i, boolean[] aboolean, boolean j) throws IOException {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      abyte1[0] = 0;
      abyte1[1] = 0;
      byte[] abyte = abyte1;
      int k = imageinputstream.read(abyte);
      if (abyte[0] == 66 && abyte[1] == 77) {
         imageinputstream.readInt();
         imageinputstream.readInt();
         imageinputstream.readInt();
         this.spr_u2031_ = spr_u2440__u00AC__uFEFF__u2014_/* $VF was: spr⑀¬﻿— */(imageinputstream);
         aboolean[0] = this.spr_u2031_.spr_u2022_ == 64;
         this.spr_u2026_ = j ? null : spr_u2588__u00AC__uFEFF__u2014_/* $VF was: spr█¬﻿— */(this.spr_u2031_, imageinputstream, (boolean)i);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\nu\u0005o\rgDp\rd\nb\u0010v\u0016fD$?"))
               .append(abyte[0])
               .append(",")
               .append(abyte[1])
               .append(sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u0005]D\u0012P]`0r]D\u0012P\u0010C\t"))
               .toString()
         );
      }
   }

   public static void spr_u233C__u2509_/* $VF was: spr⌼┉ */() {
      spr_u203C_.clear();
   }

   public static BufferedImage spr_u2154__u00AC__uFEFF__u2014_/* $VF was: spr⅔¬﻿— */(sprheea sprheea, ImageInputStream imageinputstream, sprenea[] asprenea) throws IOException {
      byte[] aint1 = new byte[asprenea.length];
      int k3 = 1;
      byte[] abyte = (byte[])aint1;
      aint1 = new byte[asprenea.length];
      k3 = 1;
      byte[] abyte1 = aint1;
      aint1 = new byte[asprenea.length];
      k3 = 1;
      byte[] abyte2 = aint1;
      spr_u2519__u00A9__uFEFF__u2014_/* $VF was: spr┙©﻿— */(asprenea, abyte, abyte1, abyte2);
      IndexColorModel indexcolormodel = new IndexColorModel(1, 2, abyte, abyte1, abyte2);
      BufferedImage bufferedimage;
      WritableRaster writableraster = (bufferedimage = new BufferedImage(sprheea.spr_u201C_, sprheea.spr_u2020_, 12, indexcolormodel)).getRaster();
      int i = sprheea.spr_u201C_;
      int j = sprheea.spr_u201C_;
      if (j % 32 != 0) {
         j = (j / 32 + 1) * 32;
      }

      int k = (j - i) / 8;
      int l;
      int[] aint1__int_array_735_50 = new int[l = j / 8];
      k3 = 1;
      int[] aint = aint1__int_array_735_50;

      int i1;
      for (int k2 = i1 = sprheea.spr_u2020_ - 1; k2 >= 0; k2 = --i1) {
         int j1;
         for (int l2 = j1 = 0; l2 < l; l2 = j1) {
            int j3 = j1;
            k3 = imageinputstream.readUnsignedByte();
            j1++;
            aint[j3] = k3;
         }

         for (int i3 = j1 = 0; i3 < sprheea.spr_u201C_; i3 = j1) {
            int k1 = j1 / 8;
            int l1 = aint[k1];
            int i2 = j1 % 8;
            int j2 = l1 >> 7 - i2 & 1;
            writableraster.setSample(j1++, i1, 0, j2);
         }
      }

      return bufferedimage;
   }

   public static BufferedImage spr_u2500__u00A9__uFEFF__u2014_/* $VF was: spr─©﻿— */(ImageInputStream imageinputstream, boolean i) throws IOException {
      boolean[] aboolean = new boolean[1];
      boolean flag = true;
      aboolean[0] = false;
      return new spraeea(imageinputstream, (boolean)i, aboolean, false).spr_u2158__u2120_/* $VF was: spr⅘℠ */();
   }

   public static BufferedImage spr_u322C__u20DD__u00AC__uFEFF__u2014_/* $VF was: spr㈬⃝¬﻿— */(sprheea sprheea, ImageInputStream imageinputstream, boolean i) throws IOException {
      BufferedImage bufferedimage;
      WritableRaster writableraster = (bufferedimage = new BufferedImage(sprheea.spr_u201C_, sprheea.spr_u2020_, i ? 2 : 1)).getRaster();
      WritableRaster writableraster1 = i ? bufferedimage.getAlphaRaster() : null;

      int j;
      int k;
      for (int i2 = j = sprheea.spr_u2020_ - 1; i2 >= 0; i2 = --j) {
         for (int l1 = k = 0; l1 < sprheea.spr_u201C_; l1 = ++k) {
            int l = imageinputstream.readUnsignedByte();
            int i1 = imageinputstream.readUnsignedByte();
            int j1 = imageinputstream.readUnsignedByte();
            int k1 = imageinputstream.readUnsignedByte();
            writableraster.setSample(k, j, 0, j1);
            writableraster.setSample(k, j, 1, i1);
            writableraster.setSample(k, j, 2, l);
            if (writableraster1 != null) {
               writableraster1.setSample(k, j, 0, k1);
            }
         }
      }

      return bufferedimage;
   }

   public BufferedImage spr_u2158__u2120_/* $VF was: spr⅘℠ */() {
      return this.spr_u2026_;
   }

   public static BufferedImage spr_u233A__u00A9__uFEFF__u2014_/* $VF was: spr⌺©﻿— */(sprheea sprheea, ImageInputStream imageinputstream, sprenea[] asprenea, boolean i) throws IOException {
      Object object = null;
      if (sprheea.spr_u2022_ == 1 && sprheea.spr_u2026_ == 0) {
         return spr_u2154__u00AC__uFEFF__u2014_/* $VF was: spr⅔¬﻿— */(sprheea, imageinputstream, asprenea);
      } else if (sprheea.spr_u2022_ == 4 && sprheea.spr_u2026_ == 0) {
         return spr_u2505__u00A9__uFEFF__u2014_/* $VF was: spr┅©﻿— */(sprheea, imageinputstream, asprenea);
      } else if (sprheea.spr_u2022_ == 8 && sprheea.spr_u2026_ == 0) {
         return spr_u253A__u00AC__uFEFF__u2014_/* $VF was: spr┺¬﻿— */(sprheea, imageinputstream, asprenea);
      } else if (sprheea.spr_u2022_ == 24 && sprheea.spr_u2026_ == 0) {
         return spr_u250C__u00A9__uFEFF__u2014_/* $VF was: spr┌©﻿— */(sprheea, imageinputstream);
      } else if (sprheea.spr_u2022_ == 32 && sprheea.spr_u2026_ == 0) {
         return spr_u322C__u20DD__u00AC__uFEFF__u2014_/* $VF was: spr㈬⃝¬﻿— */(sprheea, imageinputstream, (boolean)i);
      } else if (sprheea.spr_u2022_ == 64 && sprheea.spr_u2026_ == 0) {
         return spr_u2516__u00A9__uFEFF__u2014_/* $VF was: spr┖©﻿— */(sprheea, imageinputstream, (boolean)i);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1m\u000fm\u000bt\n#\u0002l\u0016n\u0005w^#\u0006j\u0010pY"))
               .append(sprheea.spr_u2022_)
               .append(sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e]A\u0012O\rP\u0018Q\u000eK\u0012L@"))
               .append(sprheea.spr_u2026_)
               .toString()
         );
      }
   }

   public static BufferedImage spr_u2516__u00A9__uFEFF__u2014_/* $VF was: spr┖©﻿— */(sprheea sprheea, ImageInputStream imageinputstream, boolean i) throws IOException {
      i = true;
      BufferedImage bufferedimage;
      WritableRaster writableraster = (bufferedimage = new BufferedImage(sprheea.spr_u201C_, sprheea.spr_u2020_, i ? 2 : 1)).getRaster();
      WritableRaster writableraster1 = i ? bufferedimage.getAlphaRaster() : null;

      int j;
      int k;
      for (int i1 = j = sprheea.spr_u2020_ - 1; i1 >= 0; i1 = --j) {
         for (int l = k = 0; l < sprheea.spr_u201C_; l = ++k) {
            short short1 = imageinputstream.readShort();
            short short2 = imageinputstream.readShort();
            short short3 = imageinputstream.readShort();
            short short4 = imageinputstream.readShort();
            writableraster.setSample(k, j, 0, spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(short3));
            writableraster.setSample(k, j, 1, spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(short2));
            writableraster.setSample(k, j, 2, spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(short1));
            if (writableraster1 != null) {
               writableraster1.setSample(k, j, 0, spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(short4));
            }
         }
      }

      return bufferedimage;
   }

   public static byte spr_u2019__u00A9__uFEFF__u2014_(int arg0) {
      java.util.SortedMap recoveredValue0 = com.spire.presentation.packages.spraeea.spr_u201D_;
      java.lang.Integer recoveredValue1 = java.lang.Integer.valueOf((int)(arg0));
      boolean recoveredValue2 = ((java.util.SortedMap)(recoveredValue0)).containsKey((java.lang.Object)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         java.util.SortedMap recoveredValue3 = com.spire.presentation.packages.spraeea.spr_u201D_;
         java.lang.Integer recoveredValue4 = java.lang.Integer.valueOf((int)(arg0));
         java.lang.Object recoveredValue5 = ((java.util.SortedMap)(recoveredValue3)).get((java.lang.Object)(recoveredValue4));
         java.lang.Integer recoveredValue6 = (java.lang.Integer)((java.lang.Object)(recoveredValue5));
         byte recoveredValue7 = ((java.lang.Integer)(recoveredValue6)).byteValue();
         return (byte)(recoveredValue7);
      }
      if (arg0 < 0) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcnaa.spr_u2156__u201C_((java.lang.String)(("\u0007l\bl\u0016@\u000bn\u0014l\nf\nwU5\u0006j\u0010#\tv\u0017wDa\u0001#\rmDXT-J;U:V^Dg\rb\u0014b\u0017l\n"))))));
         throw recoveredValue11;
      } else {
         if (arg0 > 8192) {
            java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcnaa.spr_u2156__u201C_((java.lang.String)(("\u0007l\bl\u0016@\u000bn\u0014l\nf\nwU5\u0006j\u0010#\tv\u0017wDa\u0001#\rmDXT-J;U:V^Dg\rb\u0014b\u0017l\n"))))));
            throw recoveredValue15;
         } else {
            java.util.SortedMap recoveredValue16 = com.spire.presentation.packages.spraeea.spr_u201D_;
            java.lang.Object recoveredValue17 = ((java.util.SortedMap)(recoveredValue16)).firstKey();
            java.lang.Integer recoveredValue18 = (java.lang.Integer)((java.lang.Object)(recoveredValue17));
            java.lang.Integer recoveredValue19 = recoveredValue18;
            java.util.SortedMap recoveredValue20 = com.spire.presentation.packages.spraeea.spr_u201D_;
            java.util.Set recoveredValue21 = ((java.util.SortedMap)(recoveredValue20)).keySet();
            java.util.Iterator recoveredValue22 = ((java.util.Set)(recoveredValue21)).iterator();
            java.util.Iterator recoveredValue23 = recoveredValue22;
            java.lang.Integer recoveredValue24 = (java.lang.Integer)(recoveredValue19);
            java.util.Iterator recoveredValue25 = (java.util.Iterator)(recoveredValue22);
            looprecoveredValue26: while (true) {
               boolean recoveredValue27 = ((java.util.Iterator)(recoveredValue25)).hasNext();
               if ((recoveredValue27 ? 1 : 0) == 0) {
                  return (byte)((byte)(-1));
               } else {
                  java.lang.Object recoveredValue28 = ((java.util.Iterator)(recoveredValue23)).next();
                  java.lang.Integer recoveredValue29 = (java.lang.Integer)((java.lang.Object)(recoveredValue28));
                  java.lang.Integer recoveredValue30 = recoveredValue29;
                  int recoveredValue31 = ((java.lang.Integer)(recoveredValue29)).intValue();
                  if (!(recoveredValue31 < arg0)) {
                     int recoveredValue32 = ((java.lang.Integer)(recoveredValue30)).intValue();
                     int recoveredValue33 = (recoveredValue32 - arg0);
                     int recoveredValue34 = ((java.lang.Integer)(recoveredValue24)).intValue();
                     int recoveredValue35 = (arg0 - recoveredValue34);
                     if (!(recoveredValue33 <= recoveredValue35)) {
                        java.util.SortedMap recoveredValue36 = com.spire.presentation.packages.spraeea.spr_u201D_;
                        java.lang.Object recoveredValue37 = ((java.util.SortedMap)(recoveredValue36)).get((java.lang.Object)(recoveredValue24));
                        java.lang.Integer recoveredValue38 = (java.lang.Integer)((java.lang.Object)(recoveredValue37));
                        byte recoveredValue39 = ((java.lang.Integer)(recoveredValue38)).byteValue();
                        return (byte)(recoveredValue39);
                     }
                     java.util.SortedMap recoveredValue40 = com.spire.presentation.packages.spraeea.spr_u201D_;
                     java.lang.Object recoveredValue41 = ((java.util.SortedMap)(recoveredValue40)).get((java.lang.Object)(recoveredValue30));
                     java.lang.Integer recoveredValue42 = (java.lang.Integer)((java.lang.Object)(recoveredValue41));
                     byte recoveredValue43 = ((java.lang.Integer)(recoveredValue42)).byteValue();
                     return (byte)(recoveredValue43);
                  }
                  java.lang.Integer recoveredValue44 = recoveredValue30;
                  java.lang.Integer recoveredValue45 = (java.lang.Integer)(recoveredValue44);
                  java.util.Iterator recoveredValue46 = (java.util.Iterator)(recoveredValue23);
                  recoveredValue24 = recoveredValue45;
                  recoveredValue25 = recoveredValue46;
                  continue looprecoveredValue26;
               }
            }
         }
      }
   }

   public static sprheea spr_u2509__u00A9__uFEFF__u2014_/* $VF was: spr┉©﻿— */(ImageInputStream imageinputstream, int i) throws IOException {
      return new sprheea(imageinputstream, i);
   }

   static {
      spr_u201D_.put(0, 0);
      spr_u201D_.put(2, 1);
      spr_u201D_.put(5, 2);
      spr_u201D_.put(7, 3);
      spr_u201D_.put(10, 4);
      spr_u201D_.put(12, 5);
      spr_u201D_.put(15, 6);
      spr_u201D_.put(17, 7);
      spr_u201D_.put(20, 8);
      spr_u201D_.put(22, 9);
      spr_u201D_.put(25, 10);
      spr_u201D_.put(27, 11);
      spr_u201D_.put(30, 12);
      spr_u201D_.put(33, 13);
      spr_u201D_.put(36, 14);
      spr_u201D_.put(39, 15);
      spr_u201D_.put(42, 16);
      spr_u201D_.put(46, 17);
      spr_u201D_.put(50, 18);
      spr_u201D_.put(53, 19);
      spr_u201D_.put(57, 20);
      spr_u201D_.put(61, 21);
      spr_u201D_.put(66, 22);
      spr_u201D_.put(70, 23);
      spr_u201D_.put(75, 24);
      spr_u201D_.put(80, 25);
      spr_u201D_.put(85, 26);
      spr_u201D_.put(90, 27);
      spr_u201D_.put(95, 28);
      spr_u201D_.put(101, 29);
      spr_u201D_.put(106, 30);
      spr_u201D_.put(112, 31);
      spr_u201D_.put(118, 32);
      spr_u201D_.put(125, 33);
      spr_u201D_.put(131, 34);
      spr_u201D_.put(138, 35);
      spr_u201D_.put(145, 36);
      spr_u201D_.put(152, 37);
      spr_u201D_.put(159, 38);
      spr_u201D_.put(166, 39);
      spr_u201D_.put(174, 40);
      spr_u201D_.put(182, 41);
      spr_u201D_.put(190, 42);
      spr_u201D_.put(198, 43);
      spr_u201D_.put(206, 44);
      spr_u201D_.put(215, 45);
      spr_u201D_.put(224, 46);
      spr_u201D_.put(233, 47);
      spr_u201D_.put(242, 48);
      spr_u201D_.put(252, 49);
      spr_u201D_.put(261, 50);
      spr_u201D_.put(271, 51);
      spr_u201D_.put(281, 52);
      spr_u201D_.put(292, 53);
      spr_u201D_.put(302, 54);
      spr_u201D_.put(313, 55);
      spr_u201D_.put(324, 56);
      spr_u201D_.put(335, 57);
      spr_u201D_.put(347, 58);
      spr_u201D_.put(358, 59);
      spr_u201D_.put(370, 60);
      spr_u201D_.put(382, 61);
      spr_u201D_.put(395, 62);
      spr_u201D_.put(407, 63);
      spr_u201D_.put(420, 64);
      spr_u201D_.put(433, 65);
      spr_u201D_.put(446, 66);
      spr_u201D_.put(460, 67);
      spr_u201D_.put(474, 68);
      spr_u201D_.put(488, 69);
      spr_u201D_.put(502, 70);
      spr_u201D_.put(516, 71);
      spr_u201D_.put(531, 72);
      spr_u201D_.put(546, 73);
      spr_u201D_.put(561, 74);
      spr_u201D_.put(576, 75);
      spr_u201D_.put(592, 76);
      spr_u201D_.put(608, 77);
      spr_u201D_.put(624, 78);
      spr_u201D_.put(641, 79);
      spr_u201D_.put(657, 80);
      spr_u201D_.put(674, 81);
      spr_u201D_.put(691, 82);
      spr_u201D_.put(709, 83);
      spr_u201D_.put(726, 84);
      spr_u201D_.put(744, 85);
      spr_u201D_.put(762, 86);
      spr_u201D_.put(781, 87);
      spr_u201D_.put(799, 88);
      spr_u201D_.put(818, 89);
      spr_u201D_.put(838, 90);
      spr_u201D_.put(857, 91);
      spr_u201D_.put(877, 92);
      spr_u201D_.put(897, 93);
      spr_u201D_.put(917, 94);
      spr_u201D_.put(937, 95);
      spr_u201D_.put(958, 96);
      spr_u201D_.put(979, 97);
      spr_u201D_.put(1001, 98);
      spr_u201D_.put(1022, 99);
      spr_u201D_.put(1044, 100);
      spr_u201D_.put(1066, 101);
      spr_u201D_.put(1088, 102);
      spr_u201D_.put(1111, 103);
      spr_u201D_.put(1134, 104);
      spr_u201D_.put(1157, 105);
      spr_u201D_.put(1181, 106);
      spr_u201D_.put(1204, 107);
      spr_u201D_.put(1228, 108);
      spr_u201D_.put(1253, 109);
      spr_u201D_.put(1277, 110);
      spr_u201D_.put(1302, 111);
      spr_u201D_.put(1327, 112);
      spr_u201D_.put(1353, 113);
      spr_u201D_.put(1378, 114);
      spr_u201D_.put(1404, 115);
      spr_u201D_.put(1431, 116);
      spr_u201D_.put(1457, 117);
      spr_u201D_.put(1484, 118);
      spr_u201D_.put(1511, 119);
      spr_u201D_.put(1539, 120);
      spr_u201D_.put(1566, 121);
      spr_u201D_.put(1594, 122);
      spr_u201D_.put(1623, 123);
      spr_u201D_.put(1651, 124);
      spr_u201D_.put(1680, 125);
      spr_u201D_.put(1709, 126);
      spr_u201D_.put(1739, 127);
      spr_u201D_.put(1768, 128);
      spr_u201D_.put(1798, 129);
      spr_u201D_.put(1829, 130);
      spr_u201D_.put(1859, 131);
      spr_u201D_.put(1890, 132);
      spr_u201D_.put(1921, 133);
      spr_u201D_.put(1953, 134);
      spr_u201D_.put(1985, 135);
      spr_u201D_.put(2017, 136);
      spr_u201D_.put(2049, 137);
      spr_u201D_.put(2082, 138);
      spr_u201D_.put(2115, 139);
      spr_u201D_.put(2148, 140);
      spr_u201D_.put(2182, 141);
      spr_u201D_.put(2216, 142);
      spr_u201D_.put(2250, 143);
      spr_u201D_.put(2285, 144);
      spr_u201D_.put(2320, 145);
      spr_u201D_.put(2355, 146);
      spr_u201D_.put(2390, 147);
      spr_u201D_.put(2426, 148);
      spr_u201D_.put(2462, 149);
      spr_u201D_.put(2498, 150);
      spr_u201D_.put(2535, 151);
      spr_u201D_.put(2572, 152);
      spr_u201D_.put(2610, 153);
      spr_u201D_.put(2647, 154);
      spr_u201D_.put(2685, 155);
      spr_u201D_.put(2723, 156);
      spr_u201D_.put(2762, 157);
      spr_u201D_.put(2801, 158);
      spr_u201D_.put(2840, 159);
      spr_u201D_.put(2880, 160);
      spr_u201D_.put(2920, 161);
      spr_u201D_.put(2960, 162);
      spr_u201D_.put(3000, 163);
      spr_u201D_.put(3041, 164);
      spr_u201D_.put(3082, 165);
      spr_u201D_.put(3124, 166);
      spr_u201D_.put(3166, 167);
      spr_u201D_.put(3208, 168);
      spr_u201D_.put(3250, 169);
      spr_u201D_.put(3293, 170);
      spr_u201D_.put(3336, 171);
      spr_u201D_.put(3380, 172);
      spr_u201D_.put(3423, 173);
      spr_u201D_.put(3467, 174);
      spr_u201D_.put(3512, 175);
      spr_u201D_.put(3557, 176);
      spr_u201D_.put(3602, 177);
      spr_u201D_.put(3647, 178);
      spr_u201D_.put(3693, 179);
      spr_u201D_.put(3739, 180);
      spr_u201D_.put(3785, 181);
      spr_u201D_.put(3832, 182);
      spr_u201D_.put(3879, 183);
      spr_u201D_.put(3927, 184);
      spr_u201D_.put(3974, 185);
      spr_u201D_.put(4022, 186);
      spr_u201D_.put(4071, 187);
      spr_u201D_.put(4120, 188);
      spr_u201D_.put(4169, 189);
      spr_u201D_.put(4218, 190);
      spr_u201D_.put(4268, 191);
      spr_u201D_.put(4318, 192);
      spr_u201D_.put(4369, 193);
      spr_u201D_.put(4419, 194);
      spr_u201D_.put(4471, 195);
      spr_u201D_.put(4522, 196);
      spr_u201D_.put(4574, 197);
      spr_u201D_.put(4626, 198);
      spr_u201D_.put(4679, 199);
      spr_u201D_.put(4732, 200);
      spr_u201D_.put(4785, 201);
      spr_u201D_.put(4838, 202);
      spr_u201D_.put(4892, 203);
      spr_u201D_.put(4947, 204);
      spr_u201D_.put(5001, 205);
      spr_u201D_.put(5056, 206);
      spr_u201D_.put(5111, 207);
      spr_u201D_.put(5167, 208);
      spr_u201D_.put(5223, 209);
      spr_u201D_.put(5280, 210);
      spr_u201D_.put(5336, 211);
      spr_u201D_.put(5393, 212);
      spr_u201D_.put(5451, 213);
      spr_u201D_.put(5509, 214);
      spr_u201D_.put(5567, 215);
      spr_u201D_.put(5625, 216);
      spr_u201D_.put(5684, 217);
      spr_u201D_.put(5743, 218);
      spr_u201D_.put(5803, 219);
      spr_u201D_.put(5863, 220);
      spr_u201D_.put(5923, 221);
      spr_u201D_.put(5984, 222);
      spr_u201D_.put(6045, 223);
      spr_u201D_.put(6106, 224);
      spr_u201D_.put(6168, 225);
      spr_u201D_.put(6230, 226);
      spr_u201D_.put(6293, 227);
      spr_u201D_.put(6356, 228);
      spr_u201D_.put(6419, 229);
      spr_u201D_.put(6482, 230);
      spr_u201D_.put(6546, 231);
      spr_u201D_.put(6611, 232);
      spr_u201D_.put(6675, 233);
      spr_u201D_.put(6740, 234);
      spr_u201D_.put(6806, 235);
      spr_u201D_.put(6871, 236);
      spr_u201D_.put(6938, 237);
      spr_u201D_.put(7004, 238);
      spr_u201D_.put(7071, 239);
      spr_u201D_.put(7138, 240);
      spr_u201D_.put(7206, 241);
      spr_u201D_.put(7274, 242);
      spr_u201D_.put(7342, 243);
      spr_u201D_.put(7411, 244);
      spr_u201D_.put(7480, 245);
      spr_u201D_.put(7550, 246);
      spr_u201D_.put(7619, 247);
      spr_u201D_.put(7690, 248);
      spr_u201D_.put(7760, 249);
      spr_u201D_.put(7831, 250);
      spr_u201D_.put(7903, 251);
      spr_u201D_.put(7974, 252);
      spr_u201D_.put(8047, 253);
      spr_u201D_.put(8119, 254);
      spr_u201D_.put(8192, 255);
   }

   public static sprheea spr_u2440__u00AC__uFEFF__u2014_/* $VF was: spr⑀¬﻿— */(ImageInputStream imageinputstream) throws IOException {
      return new sprheea(imageinputstream, true);
   }

   public static int spr_u00A7__u00A9__uFEFF__u2014_/* $VF was: spr§©﻿— */() {
      return spr_u203C_.size();
   }

   public static byte spr_u233E__u00AC__uFEFF__u2014_(int arg0) {
      java.util.SortedMap recoveredValue0 = com.spire.presentation.packages.spraeea.spr_u201D_;
      java.lang.Integer recoveredValue1 = java.lang.Integer.valueOf((int)(arg0));
      boolean recoveredValue2 = ((java.util.SortedMap)(recoveredValue0)).containsKey((java.lang.Object)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         java.util.SortedMap recoveredValue3 = com.spire.presentation.packages.spraeea.spr_u201D_;
         java.lang.Integer recoveredValue4 = java.lang.Integer.valueOf((int)(arg0));
         java.lang.Object recoveredValue5 = ((java.util.SortedMap)(recoveredValue3)).get((java.lang.Object)(recoveredValue4));
         java.lang.Integer recoveredValue6 = (java.lang.Integer)((java.lang.Object)(recoveredValue5));
         byte recoveredValue7 = ((java.lang.Integer)(recoveredValue6)).byteValue();
         return (byte)(recoveredValue7);
      }
      if (arg0 < 0) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnica.spr_u2156__u201C_((java.lang.String)(("\u001eM\u0011M\u000fa\u0012O\rM\u0013G\u0013VL\u0014\u001fK\t\u0002\u0010W\u000eV]@\u0018\u0002\u0014L]yM\fS\u001aL\u001bO\u007f]F\u0014C\rC\u000eM\u0013"))))));
         throw recoveredValue11;
      } else {
         if (arg0 > 8192) {
            java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnica.spr_u2156__u201C_((java.lang.String)(("\u001eM\u0011M\u000fa\u0012O\rM\u0013G\u0013VL\u0014\u001fK\t\u0002\u0010W\u000eV]@\u0018\u0002\u0014L]yM\fS\u001aL\u001bO\u007f]F\u0014C\rC\u000eM\u0013"))))));
            throw recoveredValue15;
         } else {
            java.util.SortedMap recoveredValue16 = com.spire.presentation.packages.spraeea.spr_u203C_;
            java.lang.Integer recoveredValue17 = java.lang.Integer.valueOf((int)(arg0));
            boolean recoveredValue18 = ((java.util.SortedMap)(recoveredValue16)).containsKey((java.lang.Object)(recoveredValue17));
            if (!((recoveredValue18 ? 1 : 0) == 0)) {
               java.util.SortedMap recoveredValue19 = com.spire.presentation.packages.spraeea.spr_u203C_;
               java.lang.Integer recoveredValue20 = java.lang.Integer.valueOf((int)(arg0));
               java.lang.Object recoveredValue21 = ((java.util.SortedMap)(recoveredValue19)).get((java.lang.Object)(recoveredValue20));
               java.lang.Integer recoveredValue22 = (java.lang.Integer)((java.lang.Object)(recoveredValue21));
               byte recoveredValue23 = ((java.lang.Integer)(recoveredValue22)).byteValue();
               return (byte)(recoveredValue23);
            }
            java.util.SortedMap recoveredValue24 = com.spire.presentation.packages.spraeea.spr_u201D_;
            java.lang.Object recoveredValue25 = ((java.util.SortedMap)(recoveredValue24)).firstKey();
            java.lang.Integer recoveredValue26 = (java.lang.Integer)((java.lang.Object)(recoveredValue25));
            java.lang.Integer recoveredValue27 = recoveredValue26;
            java.util.SortedMap recoveredValue28 = com.spire.presentation.packages.spraeea.spr_u201D_;
            java.util.Set recoveredValue29 = ((java.util.SortedMap)(recoveredValue28)).keySet();
            java.util.Iterator recoveredValue30 = ((java.util.Set)(recoveredValue29)).iterator();
            java.util.Iterator recoveredValue31 = recoveredValue30;
            java.lang.Integer recoveredValue32 = (java.lang.Integer)(recoveredValue27);
            java.util.Iterator recoveredValue33 = (java.util.Iterator)(recoveredValue30);
            looprecoveredValue34: while (true) {
               boolean recoveredValue35 = ((java.util.Iterator)(recoveredValue33)).hasNext();
               if ((recoveredValue35 ? 1 : 0) == 0) {
                  return (byte)((byte)(-1));
               } else {
                  java.lang.Object recoveredValue36 = ((java.util.Iterator)(recoveredValue31)).next();
                  java.lang.Integer recoveredValue37 = (java.lang.Integer)((java.lang.Object)(recoveredValue36));
                  java.lang.Integer recoveredValue38 = recoveredValue37;
                  int recoveredValue39 = ((java.lang.Integer)(recoveredValue37)).intValue();
                  if (!(recoveredValue39 < arg0)) {
                     int recoveredValue40 = ((java.lang.Integer)(recoveredValue38)).intValue();
                     int recoveredValue41 = (recoveredValue40 - arg0);
                     int recoveredValue42 = ((java.lang.Integer)(recoveredValue32)).intValue();
                     int recoveredValue43 = (arg0 - recoveredValue42);
                     if (recoveredValue41 <= recoveredValue43) {
                        java.util.SortedMap recoveredValue44 = com.spire.presentation.packages.spraeea.spr_u201D_;
                        java.lang.Object recoveredValue45 = ((java.util.SortedMap)(recoveredValue44)).get((java.lang.Object)(recoveredValue38));
                        java.lang.Integer recoveredValue46 = (java.lang.Integer)((java.lang.Object)(recoveredValue45));
                        java.lang.Integer recoveredValue47 = recoveredValue46;
                        java.util.SortedMap recoveredValue48 = com.spire.presentation.packages.spraeea.spr_u203C_;
                        int recoveredValue49 = ((java.util.SortedMap)(recoveredValue48)).size();
                        if (recoveredValue49 <= 1024) {
                           java.util.SortedMap recoveredValue50 = com.spire.presentation.packages.spraeea.spr_u203C_;
                           java.lang.Integer recoveredValue51 = java.lang.Integer.valueOf((int)(arg0));
                           java.lang.Object recoveredValue52 = ((java.util.SortedMap)(recoveredValue50)).put((java.lang.Object)(recoveredValue51), (java.lang.Object)(recoveredValue47));
                           byte recoveredValue53 = ((java.lang.Integer)(recoveredValue47)).byteValue();
                           return (byte)(recoveredValue53);
                        } else {
                           java.util.SortedMap recoveredValue54 = com.spire.presentation.packages.spraeea.spr_u203C_;
                           java.util.SortedMap recoveredValue55 = com.spire.presentation.packages.spraeea.spr_u203C_;
                           java.lang.Object recoveredValue56 = ((java.util.SortedMap)(recoveredValue55)).firstKey();
                           java.lang.Object recoveredValue57 = ((java.util.SortedMap)(recoveredValue54)).remove((java.lang.Object)(recoveredValue56));
                           java.util.SortedMap recoveredValue58 = com.spire.presentation.packages.spraeea.spr_u203C_;
                           java.lang.Integer recoveredValue59 = java.lang.Integer.valueOf((int)(arg0));
                           java.lang.Object recoveredValue60 = ((java.util.SortedMap)(recoveredValue58)).put((java.lang.Object)(recoveredValue59), (java.lang.Object)(recoveredValue47));
                           byte recoveredValue61 = ((java.lang.Integer)(recoveredValue47)).byteValue();
                           return (byte)(recoveredValue61);
                        }
                     } else {
                        java.util.SortedMap recoveredValue62 = com.spire.presentation.packages.spraeea.spr_u201D_;
                        java.lang.Object recoveredValue63 = ((java.util.SortedMap)(recoveredValue62)).get((java.lang.Object)(recoveredValue32));
                        java.lang.Integer recoveredValue64 = (java.lang.Integer)((java.lang.Object)(recoveredValue63));
                        java.lang.Integer recoveredValue65 = recoveredValue64;
                        java.util.SortedMap recoveredValue66 = com.spire.presentation.packages.spraeea.spr_u203C_;
                        int recoveredValue67 = ((java.util.SortedMap)(recoveredValue66)).size();
                        if (recoveredValue67 <= 1024) {
                           java.util.SortedMap recoveredValue68 = com.spire.presentation.packages.spraeea.spr_u203C_;
                           java.lang.Integer recoveredValue69 = java.lang.Integer.valueOf((int)(arg0));
                           java.lang.Object recoveredValue70 = ((java.util.SortedMap)(recoveredValue68)).put((java.lang.Object)(recoveredValue69), (java.lang.Object)(recoveredValue65));
                           byte recoveredValue71 = ((java.lang.Integer)(recoveredValue65)).byteValue();
                           return (byte)(recoveredValue71);
                        } else {
                           java.util.SortedMap recoveredValue72 = com.spire.presentation.packages.spraeea.spr_u203C_;
                           java.util.SortedMap recoveredValue73 = com.spire.presentation.packages.spraeea.spr_u203C_;
                           java.lang.Object recoveredValue74 = ((java.util.SortedMap)(recoveredValue73)).firstKey();
                           java.lang.Object recoveredValue75 = ((java.util.SortedMap)(recoveredValue72)).remove((java.lang.Object)(recoveredValue74));
                           java.util.SortedMap recoveredValue76 = com.spire.presentation.packages.spraeea.spr_u203C_;
                           java.lang.Integer recoveredValue77 = java.lang.Integer.valueOf((int)(arg0));
                           java.lang.Object recoveredValue78 = ((java.util.SortedMap)(recoveredValue76)).put((java.lang.Object)(recoveredValue77), (java.lang.Object)(recoveredValue65));
                           byte recoveredValue79 = ((java.lang.Integer)(recoveredValue65)).byteValue();
                           return (byte)(recoveredValue79);
                        }
                     }
                  }
                  java.lang.Integer recoveredValue80 = recoveredValue38;
                  java.lang.Integer recoveredValue81 = (java.lang.Integer)(recoveredValue80);
                  java.util.Iterator recoveredValue82 = (java.util.Iterator)(recoveredValue31);
                  recoveredValue32 = recoveredValue81;
                  recoveredValue33 = recoveredValue82;
                  continue looprecoveredValue34;
               }
            }
         }
      }
   }

   public sprheea spr_u2541__u00AC__uFEFF__u2014_/* $VF was: spr╁¬﻿— */() {
      return this.spr_u2031_;
   }

   public static BufferedImage spr_u2505__u00A9__uFEFF__u2014_/* $VF was: spr┅©﻿— */(sprheea sprheea, ImageInputStream imageinputstream, sprenea[] asprenea) throws IOException {
      byte[] aint1 = new byte[asprenea.length];
      boolean flag = true;
      byte[] abyte = (byte[])aint1;
      aint1 = new byte[asprenea.length];
      flag = true;
      byte[] abyte1 = aint1;
      aint1 = new byte[asprenea.length];
      flag = true;
      byte[] abyte2 = aint1;
      spr_u2519__u00A9__uFEFF__u2014_/* $VF was: spr┙©﻿— */(asprenea, abyte, abyte1, abyte2);
      IndexColorModel indexcolormodel = new IndexColorModel(4, sprheea.spr_u203C_, abyte, abyte1, abyte2);
      BufferedImage bufferedimage;
      WritableRaster writableraster = (bufferedimage = new BufferedImage(sprheea.spr_u201C_, sprheea.spr_u2020_, 12, indexcolormodel)).getRaster();
      int i;
      if ((i = sprheea.spr_u201C_ * 4) % 32 != 0) {
         i = (i / 32 + 1) * 32;
      }

      int j;
      int[] aint1__int_array_735_529 = new int[j = i / 8];
      flag = true;
      int[] aint = aint1__int_array_735_529;

      int k;
      for (int i2 = k = sprheea.spr_u2020_ - 1; i2 >= 0; i2 = --k) {
         int l;
         for (int j2 = l = 0; j2 < j; j2 = l) {
            int i1 = imageinputstream.readUnsignedByte();
            aint[l++] = i1;
         }

         for (int k2 = l = 0; k2 < sprheea.spr_u201C_; k2 = l) {
            int l1 = l / 2;
            int j1 = l % 2;
            int k1 = aint[l1] >> 4 * (1 - j1) & 15;
            writableraster.setSample(l++, k, 0, k1);
         }
      }

      return bufferedimage;
   }

   public static BufferedImage spr_u2588__u00AC__uFEFF__u2014_/* $VF was: spr█¬﻿— */(sprheea sprheea, ImageInputStream imageinputstream, boolean i) throws IOException {
      sprenea[] asprenea = null;
      if (sprheea.spr_u2022_ <= 8) {
         asprenea = spr_u224C__u00AC__uFEFF__u2014_/* $VF was: spr≌¬﻿— */(sprheea, imageinputstream);
      }

      return spr_u233A__u00A9__uFEFF__u2014_/* $VF was: spr⌺©﻿— */(sprheea, imageinputstream, asprenea, (boolean)i);
   }

   public static BufferedImage spr_u253A__u00AC__uFEFF__u2014_/* $VF was: spr┺¬﻿— */(sprheea sprheea, ImageInputStream imageinputstream, sprenea[] asprenea) throws IOException {
      byte[] abyte3 = new byte[asprenea.length];
      boolean flag = true;
      byte[] abyte = abyte3;
      abyte3 = new byte[asprenea.length];
      flag = true;
      byte[] abyte1 = abyte3;
      abyte3 = new byte[asprenea.length];
      flag = true;
      byte[] abyte2 = abyte3;
      spr_u2519__u00A9__uFEFF__u2014_/* $VF was: spr┙©﻿— */(asprenea, abyte, abyte1, abyte2);
      IndexColorModel indexcolormodel = new IndexColorModel(8, sprheea.spr_u203C_, abyte, abyte1, abyte2);
      BufferedImage bufferedimage;
      WritableRaster writableraster = (bufferedimage = new BufferedImage(sprheea.spr_u201C_, sprheea.spr_u2020_, 13, indexcolormodel)).getRaster();
      int i = sprheea.spr_u201C_;
      int j = sprheea.spr_u201C_;
      if (j % 4 != 0) {
         j = (j / 4 + 1) * 4;
      }

      int k = j - i;

      int l;
      for (int k1 = l = sprheea.spr_u2020_ - 1; k1 >= 0; k1 = l) {
         int i1;
         for (int l1 = i1 = 0; l1 < sprheea.spr_u201C_; l1 = i1) {
            int j1 = imageinputstream.readUnsignedByte();
            writableraster.setSample(i1++, l, 0, j1);
         }

         l--;
         imageinputstream.skipBytes(k);
      }

      return bufferedimage;
   }

   public static BufferedImage spr_u250C__u00A9__uFEFF__u2014_/* $VF was: spr┌©﻿— */(sprheea sprheea, ImageInputStream imageinputstream) throws IOException {
      BufferedImage bufferedimage;
      WritableRaster writableraster = (bufferedimage = new BufferedImage(sprheea.spr_u201C_, sprheea.spr_u2020_, 1)).getRaster();
      int i;
      int j = i = sprheea.spr_u201C_ * 3;
      if (j % 4 != 0) {
         j = (j / 4 + 1) * 4;
      }

      int k = j - i;

      int l;
      for (int j2 = l = sprheea.spr_u2020_ - 1; j2 >= 0; j2 = l) {
         int i1;
         for (int i2 = i1 = 0; i2 < sprheea.spr_u201C_; i2 = i1) {
            int j1 = imageinputstream.readUnsignedByte();
            int k1 = imageinputstream.readUnsignedByte();
            int l1 = imageinputstream.readUnsignedByte();
            int k2 = i1;
            writableraster.setSample(i1, l, 0, l1);
            writableraster.setSample(i1, l, 1, k1);
            i1++;
            writableraster.setSample(k2, l, 2, j1);
         }

         l--;
         imageinputstream.skipBytes(k);
      }

      return bufferedimage;
   }

   public static boolean spr_u2449__u00AC__uFEFF__u2014_/* $VF was: spr⑉¬﻿— */(ImageInputStream imageinputstream) throws IOException {
      boolean[] aboolean1 = new boolean[1];
      boolean flag = true;
      aboolean1[0] = false;
      boolean[] aboolean = aboolean1;
      new spraeea(imageinputstream, false, aboolean, true);
      return aboolean[0];
   }

   private static void spr_u2519__u00A9__uFEFF__u2014_(sprenea[] arg0, byte[] arg1, byte[] arg2, byte[] arg3) {
      int var4;
      for(int var10000 = var4 = 0; var10000 < arg0.length; var10000 = var4) {
         arg1[var4] = (byte)arg0[var4].spr_u2031_[2];
         arg2[var4] = (byte)arg0[var4].spr_u2031_[1];
         int var10001 = var4;
         byte var10002 = (byte)arg0[var4].spr_u2031_[0];
         ++var4;
         arg3[var10001] = var10002;
      }

   }


    private static  sprenea[] spr_u224C__u00AC__uFEFF__u2014_(sprheea arg0, ImageInputStream arg1) throws IOException {
        int n;
        sprenea[] spreneaArray = new sprenea[arg0.spr_u203C_];
        int n2 = n = 0;
        while (n2 < arg0.spr_u203C_) {
            sprenea sprenea2 = new sprenea(arg1);
            spreneaArray[n++] = sprenea2;
            n2 = n;
        }
        return spreneaArray;
    }
}
