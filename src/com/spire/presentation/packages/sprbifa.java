package com.spire.presentation.packages;

public class sprbifa {
   private static final int spr_u2031_ = 3;

   public static byte[] spr_u2587__u00B6__uFEFF__u2014_/* $VF was: spr▇¶﻿— */(sprvsea sprvsea, int i) {
      if (sprvsea == null) {
         throw new sprkyja(sprjrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005a\u0004p\u0017x5z\u0018a\u0017|\u0018p\u0004"));
      } else {
         byte[] abyte1 = new byte[i];
         boolean flag = true;
         byte[] abyte = abyte1;
         if (sprvsea.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte) != i) {
            throw new sprfbfa(
               sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "O\u0006b\tc\u0013,\u000bc\u0006hGh\u0006x\u0006\"GX\u000fi\u0015iGe\u0014,\tc\u0013,\u0002b\by\u0000dGn\u001ex\u0002\u007fGx\b,\u0015i\u0006hGj\u0015c\n,\u0014x\u0015i\u0006aI"
               )
            );
         } else {
            return abyte;
         }
      }
   }

   public static byte[] spr_u2157__u00B6__uFEFF__u2014_/* $VF was: spr⅗¶﻿— */(sprvsea sprvsea) {
      return spr_u2532__u2026__uFEFF__u2014_/* $VF was: spr┲…﻿— */(sprvsea.spr_u25D1__u250D_/* $VF was: spr◑┍ */());
   }

   public static byte[] spr_u2532__u2026__uFEFF__u2014_/* $VF was: spr┲…﻿— */(spreen spreen) {
      long i = spreen.spr_u25A6_/* $VF was: spr▦ */();
      int j = spreen.spr_u2501__u00A9_/* $VF was: spr━© */();
      int k = 0;

      while (j != 0) {
         k += j;
         spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(j, 1);
         j = spreen.spr_u2501__u00A9_/* $VF was: spr━© */();
         if (j == -1) {
            byte[] abyte2 = new byte[1];
            boolean flag1 = true;
            abyte2[0] = 0;
            return abyte2;
         }
      }

      byte[] abyte1 = new byte[k];
      boolean flag = true;
      byte[] abyte = abyte1;
      spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      int l = 0;
      int i1 = l;

      while (i1 < k) {
         j = spreen.spr_u2501__u00A9_/* $VF was: spr━© */();
         if (spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, l, j) != j) {
            throw new sprfbfa(
               sprjrf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "V\u0017{\u0018z\u00025\u001az\u0017qVt\u0006e\u001a|\u0015t\u0002|\u0019{Vq\u0017a\u0017;VA\u001ep\u0004pV|\u00055\u0018z\u00025\u0013{\u0019`\u0011}Vw\u000fa\u0013fVa\u00195\u0004p\u0017qVs\u0004z\u001b5\u0005a\u0004p\u0017xX"
               )
            );
         }

         i1 = l += j;
      }

      spreen.spr_u2501__u00A9_/* $VF was: spr━© */();
      return abyte;
   }

   public static void spr_u322F__u20E0__u2026__uFEFF__u2014_/* $VF was: spr㈯⃠…﻿— */(byte[] abyte, spreen spreen) {
      if (abyte != null) {
         int i;
         int k = i = 0;

         while (k < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */()) {
            int j = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(255, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */() - i);
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)j);
            spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
            k = i += j;
         }
      }

      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
   }

   public static sprvna spr_u2551__u00B6__uFEFF__u2014_/* $VF was: spr║¶﻿— */(sprvsea sprvsea, int i) {
      if (sprvsea == null) {
         throw new sprkyja("stream");
      }

      if (i <= 0) {
         throw new sprmmia(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017m\u000b_\u000ev\u0002"));
      }

      int j = 3 * i;
      int[] aint = sprsmfa.spr_u2516__u201D__uFEFF__u2014_/* $VF was: spr┖”﻿— */(i);
      byte[] abyte1 = new byte[j];
      int j1 = 1;
      byte[] abyte = abyte1;
      if (j != sprvsea.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte)) {
         throw new sprfbfa(
            sprjrf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "V\u0017{\u0018z\u00025\u001az\u0017qVe\u0017y\u0013a\u0002pX58z\u00025\u0013{\u0019`\u0011}Vw\u000fa\u0013fVa\u00195\u0004p\u0017qVs\u0004z\u001b5\u0002}\u00135\u0005a\u0004p\u0017xX"
            )
         );
      }

      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = k;
         j1 = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2581__u2528_/* $VF was: spr▁┨ */(abyte[3 * k] & 255, abyte[3 * k + 1] & 255, abyte[3 * k + 2] & 255));
         k++;
         aint[i1] = j1;
      }

      return new spriofa(aint);
   }

   public static void spr_u3028__u00B6__uFEFF__u2014_/* $VF was: spr〨¶﻿— */(byte[] abyte, sprvsea sprvsea) {
      spr_u322F__u20E0__u2026__uFEFF__u2014_/* $VF was: spr㈯⃠…﻿— */(abyte, sprvsea.spr_u25D1__u250D_/* $VF was: spr◑┍ */());
   }

   public static void spr_u06E9__u2026__uFEFF__u2014_/* $VF was: spr۩…﻿— */(sprvsea sprvsea, sprvna sprvna) {
      if (sprvsea == null) {
         throw new sprkyja("stream");
      }

      if (sprvna == null) {
         throw new sprkyja(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017m\u000bi\u0013x\u0002"));
      }

      int[] aint;
      byte[] abyte1 = new byte[(aint = sprvna.spr_u2557__u2019_/* $VF was: spr╗’ */()).length * 3];
      boolean flag = true;
      byte[] abyte = abyte1;
      int i = 0;

      int j;
      for (int l = j = 0; l < aint.length; l = j) {
         int k;
         byte b0 = (byte)((k = aint[j]) >> 16 & 0xFF);
         byte b1 = (byte)(k >> 8 & 0xFF);
         byte b2 = (byte)(k & 0xFF);
         abyte[i++] = b0;
         abyte[i++] = b1;
         int i1 = i++;
         j++;
         abyte[i1] = b2;
      }

      sprvsea.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }
}
