package com.spire.presentation.packages;

@sprtea
public class sprrhp {
   private static final byte spr_u2018_ = 80;
   @sprtea
   public static final int spr_u2020_ = 1;
   private static final int spr_u2026_ = 82;
   @sprtea
   public static final int spr_u203C_ = 268435456;
   @sprtea
   public static final int spr_u201D_ = 4;
   @sprtea
   public static final short spr_u2031_ = 20556;

   public static byte[] spr_u00B6__u2526_/* $VF was: spr¶┦ */(byte[] abyte) throws Exception {
      try {
         return spr_u2120__u251E_/* $VF was: spr℠┞ */(abyte);
      } catch (Exception exception) {
         return null;
      }
   }

   @sprtea
   public static void spr_u2517__u2526_/* $VF was: spr┗┦ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         byte b0 = (byte)(abyte[i] & 0xFF ^ 80);
         i++;
         abyte[k] = b0;
      }
   }

   public static byte[] spr_u2120__u251E_/* $VF was: spr℠┞ */(byte[] abyte) {
      if (abyte != null && abyte.length != 0) {
         sprpdja sprpdja = new sprpdja(abyte);

         try {
            sprujo sprujo = new sprujo(sprpdja);

            try {
               if ((sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L) != sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2031__u2013_/* $VF was: spr‱– */()) {
                  throw new IllegalStateException(sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\n(B\b-\u0019B+\u000b!\u0007m\u000b>B#\r9B;\u0003!\u000b)L"));
               }

               long i = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
               int j;
               if ((j = spr_u233A__u2526_/* $VF was: spr⌺┦ */(sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */())) == 0) {
                  throw new IllegalStateException(sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\t'\u0012$\u0017;\u0015 \u00020G\u0011(\u0000G\"\u0002&\u0014=\b:I"));
               }

               int k = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
               sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + 18L);
               if (sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */() != 20556) {
                  throw new IllegalStateException(sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\n(B\b-\u0019B+\u000b!\u0007m\u000b>B#\r9B;\u0003!\u000b)L"));
               }

               sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + 46L);
               int l = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
               sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + ((l & 65535) + 2));
               int i1 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
               sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + ((i1 & 65535) + 2));
               int j1 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
               sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + ((j1 & 65535) + 2));
               int k1 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
               sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + k1);
               if (j == 131073 || j == 131074) {
                  sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + 2L);
                  int l1 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
                  sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + l1);
                  if (j == 131074) {
                     sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + 10L);
                     int i2 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
                     sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + i2);
                     sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + 4L);
                     long j2 = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
                     sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + j2);
                  }
               }

               if (sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + (i & 4294967295L)
                  != sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2031__u2013_/* $VF was: spr‱– */()) {
                  throw new IllegalStateException(
                     sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u000f1G\u0011(\u0000G2\u000e8\u0002t\u000e'G:\b G\"\u00068\u000e0I")
                  );
               }

               byte[] abyte1 = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */((int)(i & 4294967295L));
               if (sproup.spr_u2449__u252B_/* $VF was: spr⑉┫ */(k, 268435456)) {
                  spr_u2517__u2526_/* $VF was: spr┗┦ */(abyte1);
               }

               if (sproup.spr_u2449__u252B_/* $VF was: spr⑉┫ */(k, 4)) {
                  abyte1 = sprvgp.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte1);
               }

               return abyte1;
            } finally {
               if (sprujo != null) {
                  sprujo.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         } finally {
            if (sprpdja != null) {
               sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } else {
         return null;
      }
   }

   public static String spr_u252C__u2526_/* $VF was: spr┬┦ */(byte[] abyte) {
      int i = spr_u2589__u2526_/* $VF was: spr▉┦ */(abyte);
      int j;
      int k = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, j = 84 + i + 2);
      return sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, j + 2, k & 65535);
   }

   public static boolean spr_u257E__u251E_/* $VF was: spr╾┞ */(byte[] abyte) {
      return (spr_uFE3B__u2526_/* $VF was: spr︻┦ */(abyte) & 4294967295L & 1L) != 0L;
   }

   public static int spr_u253F__u251E_/* $VF was: spr┿┞ */(byte[] abyte) {
      return spr_u2154__u251E_/* $VF was: spr⅔┞ */(abyte) - spr_u2530__u2526_/* $VF was: spr┰┦ */(abyte);
   }

   private static long spr_uFE3B__u2526_(byte[] arg0) {
      int recoveredValue0 = 12;
      long recoveredValue1 = com.spire.presentation.packages.sprtzja.spr_u2589__u2447__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue0));
      return recoveredValue1;
   }

   private static int spr_u2589__u2526_(byte[] arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprtzja.spr_u233C__u2447__uFEFF__u2014_((byte[])(arg0), (int)(82));
      return recoveredValue0;
   }

   private static int spr_u2530__u2526_(byte[] arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprtzja.spr_u2538__u2447__uFEFF__u2014_((byte[])(arg0), (int)(4));
      return recoveredValue0;
   }

   private static int spr_u2154__u251E_(byte[] arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprtzja.spr_u2538__u2447__uFEFF__u2014_((byte[])(arg0), (int)(0));
      return recoveredValue0;
   }

   private static int spr_u233A__u2526_(int arg0) {
      switch (arg0) {
         case 65536: {
         int recoveredValue0 = (int)(65536);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return (int)(recoveredValue0);
            }
         }
         }
         case 131073: {
         return (int)(131073);
         }
         case 131074: {
         return (int)(131074);
         }
         default: {
         return (int)(0);
         }
      }
   }
}
