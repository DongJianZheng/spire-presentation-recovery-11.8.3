package com.spire.presentation.packages;

public class sprwofa {
   public static byte[] spr_uFEFF__u2014__u201D__uFEFF__u2014_/* $VF was: spr﻿—”﻿— */(int i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i >> 24 & 0xFF);
      abyte[1] = (byte)(i >> 16 & 0xFF);
      abyte[2] = (byte)(i >> 8 & 0xFF);
      abyte[3] = (byte)i;
      return abyte;
   }

   public static int spr_u251A__u201D__uFEFF__u2014_/* $VF was: spr┚”﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0014\b\b\u000f"));
      } else if (i >= 0 && i + 4 <= abyte.length) {
         return (abyte[i] & 0xFF) << 24 | (abyte[i + 1] & 0xFF) << 16 | (abyte[i + 2] & 0xFF) << 8 | abyte[i + 3] & 0xFF;
      } else {
         throw new sprawja(
            "index", spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0001#I/\u0007\"\f>I \b*\u00055I)\u001c2\u001a/\r#I2\u0001#I$\u00102\f5I'\u001b4\b?G")
         );
      }
   }

   public static float spr_uFE3B__u2021__uFEFF__u2014_/* $VF was: spr︻‡﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0014\b\b\u000f"));
      } else if (i >= 0 && i + 4 <= abyte.length) {
         byte[] abyte2 = new byte[4];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         abyte1[0] = abyte[i + 3];
         abyte1[1] = abyte[i + 2];
         abyte1[2] = abyte[i + 1];
         abyte1[3] = abyte[i + 0];
         return sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(abyte1, 0);
      } else {
         throw new sprawja(
            "index", spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0001#I/\u0007\"\f>I \b*\u00055I)\u001c2\u001a/\r#I2\u0001#I$\u00102\f5I'\u001b4\b?G")
         );
      }
   }

   public static void spr_u2243__u201D__uFEFF__u2014_/* $VF was: spr≃”﻿— */(int i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >> 24 & 0xFF);
      abyte[j + 1] = (byte)(i >> 16 & 0xFF);
      abyte[j + 2] = (byte)(i >> 8 & 0xFF);
      abyte[j + 3] = (byte)i;
   }

   public static byte[] spr_u2503__u201D__uFEFF__u2014_/* $VF was: spr┃”﻿— */(int i) {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)((i & 65535) >> 8);
      abyte[1] = (byte)(i & 65535);
      return abyte;
   }

   public static void spr_u2444__u201D__uFEFF__u2014_/* $VF was: spr⑄”﻿— */(double d0, byte[] abyte, int i) {
      byte[] abyte1 = sprtzja.spr_u251A__u2447__uFEFF__u2014_/* $VF was: spr┚⑇﻿— */(d0);
      abyte[i + 0] = abyte1[7];
      abyte[i + 1] = abyte1[6];
      abyte[i + 2] = abyte1[5];
      abyte[i + 3] = abyte1[4];
      abyte[i + 4] = abyte1[3];
      abyte[i + 5] = abyte1[2];
      abyte[i + 6] = abyte1[1];
      abyte[i + 7] = abyte1[0];
   }

   public static byte[] spr_u2122__u201D__uFEFF__u2014_/* $VF was: spr™”﻿— */(short i) {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i >> 8);
      abyte[1] = (byte)i;
      return abyte;
   }

   public static byte[] spr_u215B__u201D__uFEFF__u2014_/* $VF was: spr⅛”﻿— */(double d0) {
      byte[] abyte = sprtzja.spr_u251A__u2447__uFEFF__u2014_/* $VF was: spr┚⑇﻿— */(d0);
      byte[] abyte2 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      abyte1[0] = abyte[7];
      abyte1[1] = abyte[6];
      abyte1[2] = abyte[5];
      abyte1[3] = abyte[4];
      abyte1[4] = abyte[3];
      abyte1[5] = abyte[2];
      abyte1[6] = abyte[1];
      abyte1[7] = abyte[0];
      return abyte1;
   }

   public static byte[] spr_u215A__u201C__uFEFF__u2014_/* $VF was: spr⅚“﻿— */(long i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i >> 56 & 255L);
      abyte[1] = (byte)(i >> 48 & 255L);
      abyte[2] = (byte)(i >> 40 & 255L);
      abyte[3] = (byte)(i >> 32 & 255L);
      abyte[4] = (byte)(i >> 24 & 255L);
      abyte[5] = (byte)(i >> 16 & 255L);
      abyte[6] = (byte)(i >> 8 & 255L);
      abyte[7] = (byte)i;
      return abyte;
   }

   public static void spr_u203C__u201D__uFEFF__u2014_/* $VF was: spr‼”﻿— */(short i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >> 8);
      abyte[j + 1] = (byte)i;
   }

   public static int spr_u252B__u201D__uFEFF__u2014_/* $VF was: spr┫”﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0014\b\b\u000f"));
      } else if (i >= 0 && i + 2 <= abyte.length) {
         return (abyte[i] & 0xFF) << 8 | abyte[i + 1] & 0xFF;
      } else {
         throw new sprawja(
            "index", spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0001#I/\u0007\"\f>I \b*\u00055I)\u001c2\u001a/\r#I2\u0001#I$\u00102\f5I'\u001b4\b?G")
         );
      }
   }

   public static long spr_u2122__u201D__uFEFF__u2014_/* $VF was: spr™”﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0014\b\b\u000f"));
      } else if (i >= 0 && i + 8 <= abyte.length) {
         return (long)(abyte[i] & 0xFF) << 56
            | (long)(abyte[i + 1] & 0xFF) << 48
            | (long)(abyte[i + 2] & 0xFF) << 40
            | (long)(abyte[i + 3] & 0xFF) << 32
            | (long)(abyte[i + 4] & 0xFF) << 24
            | (long)(abyte[i + 5] & 0xFF) << 16
            | (long)(abyte[i + 6] & 0xFF) << 8
            | abyte[i + 7] & 0xFF;
      } else {
         throw new sprawja(
            "index", spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0001#I/\u0007\"\f>I \b*\u00055I)\u001c2\u001a/\r#I2\u0001#I$\u00102\f5I'\u001b4\b?G")
         );
      }
   }

   public static void spr_u00AE__u2021__uFEFF__u2014_/* $VF was: spr®‡﻿— */(float f, byte[] abyte, int i) {
      byte[] abyte1 = sprtzja.spr_u2159__u2446__uFEFF__u2014_/* $VF was: spr⅙⑆﻿— */(f);
      abyte[i] = abyte1[3];
      abyte[i + 1] = abyte1[2];
      abyte[i + 2] = abyte1[1];
      abyte[i + 3] = abyte1[0];
   }

   public static void spr_u00AC__u201D__uFEFF__u2014_/* $VF was: spr¬”﻿— */(long i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >> 56 & 255L);
      abyte[j + 1] = (byte)(i >> 48 & 255L);
      abyte[j + 2] = (byte)(i >> 40 & 255L);
      abyte[j + 3] = (byte)(i >> 32 & 255L);
      abyte[j + 4] = (byte)(i >> 24 & 255L);
      abyte[j + 5] = (byte)(i >> 16 & 255L);
      abyte[j + 6] = (byte)(i >> 8 & 255L);
      abyte[j + 7] = (byte)i;
   }

   public static long spr_u2517__u201D__uFEFF__u2014_/* $VF was: spr┗”﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0014\b\b\u000f"));
      } else if (i >= 0 && i + 4 <= abyte.length) {
         return ((abyte[i] & 255) << 24 | (abyte[i + 1] & 255) << 16 | (abyte[i + 2] & 255) << 8 | abyte[i + 3] & 0xFF) & 4294967295L;
      } else {
         throw new sprawja(
            "index", spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0001#I/\u0007\"\f>I \b*\u00055I)\u001c2\u001a/\r#I2\u0001#I$\u00102\f5I'\u001b4\b?G")
         );
      }
   }

   public static short spr_u322F__u20E0__u201C__uFEFF__u2014_/* $VF was: spr㈯⃠“﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0014\b\b\u000f"));
      } else if (i >= 0 && i + 2 <= abyte.length) {
         return (short)((abyte[i] & 255) << 8 | abyte[i + 1] & 0xFF);
      } else {
         throw new sprawja(
            "index", spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0001#I/\u0007\"\f>I \b*\u00055I)\u001c2\u001a/\r#I2\u0001#I$\u00102\f5I'\u001b4\b?G")
         );
      }
   }

   public static double spr_u2023__u201D__uFEFF__u2014_/* $VF was: spr‣”﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0014\b\b\u000f"));
      } else if (i >= 0 && i + 4 <= abyte.length) {
         byte[] abyte2 = new byte[8];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         abyte1[0] = abyte[i + 7];
         abyte1[1] = abyte[i + 6];
         abyte1[2] = abyte[i + 5];
         abyte1[3] = abyte[i + 4];
         abyte1[4] = abyte[i + 3];
         abyte1[5] = abyte[i + 2];
         abyte1[6] = abyte[i + 1];
         abyte1[7] = abyte[i + 0];
         return sprtzja.spr_u2545__u2447__uFEFF__u2014_/* $VF was: spr╅⑇﻿— */(abyte1, 0);
      } else {
         throw new sprawja(
            "index", spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0001#I/\u0007\"\f>I \b*\u00055I)\u001c2\u001a/\r#I2\u0001#I$\u00102\f5I'\u001b4\b?G")
         );
      }
   }

   public static void spr_u253F__u201D__uFEFF__u2014_/* $VF was: spr┿”﻿— */(int i, byte[] abyte, int j) {
      abyte[j] = (byte)((i & 65535) >> 8);
      abyte[j + 1] = (byte)(i & 65535);
   }

   public static void spr_u21C7__u2021__uFEFF__u2014_/* $VF was: spr⇇‡﻿— */(long i, byte[] abyte, int j) {
      abyte[j] = (byte)((i & 4294967295L) >> 24 & 255L);
      abyte[j + 1] = (byte)((i & 4294967295L) >> 16 & 255L);
      abyte[j + 2] = (byte)((i & 4294967295L) >> 8 & 255L);
      abyte[j + 3] = (byte)(i & 4294967295L);
   }

   public static long spr_u2540__u201D__uFEFF__u2014_/* $VF was: spr╀”﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0014\b\b\u000f"));
      } else if (i >= 0 && i + 8 <= abyte.length) {
         return (long)(abyte[i] & 0xFF) << 56
            | (long)(abyte[i + 1] & 0xFF) << 48
            | (long)(abyte[i + 2] & 0xFF) << 40
            | (long)(abyte[i + 3] & 0xFF) << 32
            | (long)(abyte[i + 4] & 0xFF) << 24
            | (long)(abyte[i + 5] & 0xFF) << 16
            | (long)(abyte[i + 6] & 0xFF) << 8
            | abyte[i + 7] & 0xFF;
      } else {
         throw new sprawja(
            "index", spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0001#I/\u0007\"\f>I \b*\u00055I)\u001c2\u001a/\r#I2\u0001#I$\u00102\f5I'\u001b4\b?G")
         );
      }
   }

   public static byte[] spr_u2578__u201D__uFEFF__u2014_/* $VF was: spr╸”﻿— */(float f) {
      byte[] abyte = sprtzja.spr_u2159__u2446__uFEFF__u2014_/* $VF was: spr⅙⑆﻿— */(f);
      byte[] abyte2 = new byte[4];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      abyte1[0] = abyte[3];
      abyte1[1] = abyte[2];
      abyte1[2] = abyte[1];
      abyte1[3] = abyte[0];
      return abyte1;
   }

   public static void spr_u215E__u201D__uFEFF__u2014_/* $VF was: spr⅞”﻿— */(long i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >> 56 & 255L);
      abyte[j + 1] = (byte)(i >> 48 & 255L);
      abyte[j + 2] = (byte)(i >> 40 & 255L);
      abyte[j + 3] = (byte)(i >> 32 & 255L);
      abyte[j + 4] = (byte)(i >> 24 & 255L);
      abyte[j + 5] = (byte)(i >> 16 & 255L);
      abyte[j + 6] = (byte)(i >> 8 & 255L);
      abyte[j + 7] = (byte)i;
   }

   public static byte[] spr_u25A9__u201D__uFEFF__u2014_/* $VF was: spr▩”﻿— */(long i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i >> 56 & 255L);
      abyte[1] = (byte)(i >> 48 & 255L);
      abyte[2] = (byte)(i >> 40 & 255L);
      abyte[3] = (byte)(i >> 32 & 255L);
      abyte[4] = (byte)(i >> 24 & 255L);
      abyte[5] = (byte)(i >> 16 & 255L);
      abyte[6] = (byte)(i >> 8 & 255L);
      abyte[7] = (byte)i;
      return abyte;
   }

   public static byte[] spr_u215D__u201C__uFEFF__u2014_/* $VF was: spr⅝“﻿— */(long i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)((i & 4294967295L) >> 24 & 255L);
      abyte[1] = (byte)((i & 4294967295L) >> 16 & 255L);
      abyte[2] = (byte)((i & 4294967295L) >> 8 & 255L);
      abyte[3] = (byte)(i & 4294967295L);
      return abyte;
   }
}
