package com.spire.presentation.packages;

import java.io.IOException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;

public class sprafea {
   public static final String spr_u2023_ = "zTXt";
   public static final String spr_u2013_ = "iTXt";
   public static final byte[] spr_uFEFF__u2014_ = spr_u2030__u2013__uFEFF__u2014_/* $VF was: spr‰–﻿— */("PLTE");
   public static final String spr_u00AC_ = "tEXt";
   public static final String spr_uFE3B_ = "pHYs";
   public static final String spr_u203B_ = "IEND";
   public static final String spr_u00A7_ = "gAMA";
   public static final String spr_u2046_ = "tIME";
   public static final String spr_u2122_ = "IDAT";
   public static final byte[] spr_u2021_ = spr_u2030__u2013__uFEFF__u2014_/* $VF was: spr‰–﻿— */("IEND");
   public static final String spr_u2022_ = "iCCP";
   public static final String spr_u00AE_ = "PLTE";
   public static final String spr_u00A9_ = "sBIT";
   public static final String spr_u2019_ = "cHRM";
   public static final String spr_u00B6_ = "tRNS";
   public static final byte[] spr_u201C_ = spr_u2030__u2013__uFEFF__u2014_/* $VF was: spr‰–﻿— */("IDAT");
   public static final String spr_u2018_ = "IHDR";
   public static final byte[] spr_u2020_ = spr_u2030__u2013__uFEFF__u2014_/* $VF was: spr‰–﻿— */("IHDR");
   public static final String spr_u2026_ = "sPLT";
   public static final String spr_u203C_ = "hIST";
   public static final String spr_u201D_ = "sRGB";
   public static final String spr_u2031_ = "bKGD";

   public static final byte[] spr_u25A0__u2013__uFEFF__u2014_/* $VF was: spr■–﻿— */(byte[] abyte, boolean i) {
      return spr_u2042__u2013__uFEFF__u2014_/* $VF was: spr⁂–﻿— */(abyte, 0, abyte.length, (boolean)i);
   }

      public static final boolean spr_u222D__u2013__uFEFF__u2014_(com.spire.presentation.packages.sprwkea arg0, com.spire.presentation.packages.sprwkea arg1) {
      if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1)))) {
         return ((1 & 1) != 0);
      }
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         if (arg1 == null) {
            return ((0 & 1) != 0);
         } else {
            java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2020_;
            java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprwkea)(arg1)).spr_u2020_;
            boolean recoveredValue2 = ((java.lang.String)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
            if (!((recoveredValue2 ? 1 : 0) != 0)) {
               return ((0 & 1) != 0);
            }
            java.lang.Class recoveredValue3 = ((java.lang.Object)(arg0)).getClass();
            java.lang.Class recoveredValue4 = ((java.lang.Object)(arg1)).getClass();
            if (!(((java.lang.Object)(recoveredValue3)) == ((java.lang.Object)(recoveredValue4)))) {
               return ((0 & 1) != 0);
            }
            boolean recoveredValue5 = ((com.spire.presentation.packages.sprwkea)(arg1)).spr_u3180__u2013__uFEFF__u2014_();
            if (!((recoveredValue5 ? 1 : 0) != 0)) {
               return ((1 & 1) != 0);
            }
            boolean recoveredValue6 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprdeea);
            if (!((recoveredValue6 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprdeea recoveredValue7 = (com.spire.presentation.packages.sprdeea)((java.lang.Object)(arg0));
               java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprdeea)(recoveredValue7)).spr_u2447_();
               com.spire.presentation.packages.sprdeea recoveredValue9 = (com.spire.presentation.packages.sprdeea)((java.lang.Object)(arg1));
               java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprdeea)(recoveredValue9)).spr_u2447_();
               boolean recoveredValue11 = ((java.lang.String)(recoveredValue8)).equals((java.lang.Object)(recoveredValue10));
               return recoveredValue11;
            }
            boolean recoveredValue12 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprzgea);
            if (!((recoveredValue12 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprzgea recoveredValue13 = (com.spire.presentation.packages.sprzgea)((java.lang.Object)(arg0));
               java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprzgea)(recoveredValue13)).spr_u2533__u2013__uFEFF__u2014_();
               com.spire.presentation.packages.sprzgea recoveredValue15 = (com.spire.presentation.packages.sprzgea)((java.lang.Object)(arg1));
               java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprzgea)(recoveredValue15)).spr_u2533__u2013__uFEFF__u2014_();
               boolean recoveredValue17 = ((java.lang.String)(recoveredValue14)).equals((java.lang.Object)(recoveredValue16));
               return recoveredValue17;
            }
            return ((0 & 1) != 0);
         }
      }
   }


   public static int spr_u2578__u2013__uFEFF__u2014_/* $VF was: spr╸–﻿— */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         if (abyte[i] == 0) {
            return i;
         }
      }

      return -1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean spr_u25A5__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▥﻿—﻿— */(String s, sprbcea sprbcea) {
      if (spr_u258F__u2013__uFEFF__u2014_/* $VF was: spr▏–﻿— */(s)) {
         return true;
      }

      boolean flag = sprwkea.spr_u2586__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▆﻿—﻿— */(s);
      switch (sprthea.spr_u2031_[sprbcea.ordinal()]) {
         case 1:

            return true;
         case 2:
            if (!flag && !spr_u2525__u2013__uFEFF__u2014_/* $VF was: spr┥–﻿— */(s)) {
               return false;
            }

            return true;
         case 3:
            return flag;
         case 4:
            return false;
         default:
            return false;
      }
   }

   public static String spr_u215D__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅝﻿—﻿— */(byte[] abyte) {
      return spriiea.spr_u2031_.spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte);
   }

   public static List<sprwkea> spr_u257B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╻﻿—﻿— */(List<sprwkea> list, spruja spruja) {
      ArrayList arraylist = new ArrayList();

      for (sprwkea sprwkea : list) {
         if (spruja.spr_u252A__u2018_/* $VF was: spr┪‘ */(sprwkea)) {
            arraylist.add(sprwkea);
         }
      }

      return arraylist;
   }

   public static byte[] spr_u2030__u2013__uFEFF__u2014_/* $VF was: spr‰–﻿— */(String s) {
      return spriiea.spr_u201D_.spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
   }

   public static byte[] spr_u2042__u2013__uFEFF__u2014_/* $VF was: spr⁂–﻿— */(byte[] abyte, int i, int j, boolean k) {
      try {
         ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte, i, j);
         InputStream inputstream = k ? bytearrayinputstream : new InflaterInputStream(bytearrayinputstream);
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStream outputstream = k ? new DeflaterOutputStream(bytearrayoutputstream) : bytearrayoutputstream;
         spr_u25A1__u2013__uFEFF__u2014_/* $VF was: spr□–﻿— */(inputstream, outputstream);
         inputstream.close();
         bytearrayinputstream.close();
         outputstream.close();
         byte[] abyte1 = bytearrayoutputstream.toByteArray();
         bytearrayoutputstream.close();
         return abyte1;
      } catch (Exception exception) {
         throw new sprseea(exception);
      }
   }

   public static boolean spr_u253D__u2013__uFEFF__u2014_/* $VF was: spr┽–﻿— */(sprwkea sprwkea) {
      return sprwkea instanceof sprdeea;
   }

   public static boolean spr_u2525__u2013__uFEFF__u2014_/* $VF was: spr┥–﻿— */(String s) {
      return !Character.isUpperCase(s.charAt(3));
   }

   public static byte[] spr_u322F__u20E0__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr㈯⃠﻿—﻿— */(String s) {
      return spriiea.spr_u2031_.spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
   }

   public static boolean spr_u258C__u2013__uFEFF__u2014_/* $VF was: spr▌–﻿— */(int i, int j) {
      return (i & j) != 0;
   }

   public static int spr_u215A__u2013__uFEFF__u2014_/* $VF was: spr⅚–﻿— */(List<sprwkea> list, spruja spruja) {
      Iterator iterator = list.iterator();
      int i = 0;

      while (iterator.hasNext()) {
         sprwkea sprwkea = (sprwkea)iterator.next();
         if (spruja.spr_u252A__u2018_/* $VF was: spr┪‘ */(sprwkea)) {
            i++;
            iterator.remove();
         }
      }

      return i;
   }

   public static boolean spr_u250E__u2013__uFEFF__u2014_/* $VF was: spr┎–﻿— */(String s) {
      return Character.isUpperCase(s.charAt(1));
   }

   public static boolean spr_u258C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▌﻿—﻿— */(sprwkea sprwkea) {
      return sprwkea instanceof sprmiea;
   }

   public static boolean spr_u258F__u2013__uFEFF__u2014_/* $VF was: spr▏–﻿— */(String s) {
      return Character.isUpperCase(s.charAt(0));
   }

   public static String spr_u25A7__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▧﻿—﻿— */(byte[] abyte, int i, int j) {
      return spriiea.spr_u201D_.spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, i, j);
   }

   public static String spr_u257A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╺﻿—﻿— */(byte[] abyte) {
      return spriiea.spr_u201D_.spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte);
   }

   public static String spr_u2594__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▔﻿—﻿— */(byte[] abyte, int i, int j) {
      return spriiea.spr_u2031_.spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, i, j);
   }


    private static  void spr_u25A1__u2013__uFEFF__u2014_(InputStream arg0, OutputStream arg1) throws IOException {
        int n;
        byte[] byArray = new byte[1024];
        InputStream inputStream = arg0;
        while ((n = inputStream.read(byArray)) > 0) {
            inputStream = arg0;
            arg1.write(byArray, 0, n);
        }
    }
}
