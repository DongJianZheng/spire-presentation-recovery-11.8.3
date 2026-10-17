package com.spire.presentation.packages;

public abstract class sprjefa {
   private static final int spr_u203C_ = 32;
   public static int spr_u201D_ = 10;
   private sprpjfa spr_u2031_;

   public abstract void spr_u2527__u00A7__uFEFF__u2014_/* $VF was: spr┧§﻿— */(sprucfa[] asprucfa);

   public abstract void spr_u2536__u00B6__uFEFF__u2014_/* $VF was: spr┶¶﻿— */();

   public void spr_u2546__u00B6__uFEFF__u2014_/* $VF was: spr╆¶﻿— */(sprpjfa sprpjfa) {
      this.spr_u2031_ = sprpjfa;
   }

   public abstract void spr_u25A1__u00A7__uFEFF__u2014_/* $VF was: spr□§﻿— */();

   public spridfa spr_u251A__u00A7__uFEFF__u2014_/* $VF was: spr┚§﻿— */(long[] along) {
      spridfa spridfa = new spridfa();
      byte[] aint2 = new byte[33];
      byte b0 = 1;
      byte[] abyte = (byte[])aint2;
      int[] aint2__int_array_735_20 = new int[257];
      b0 = 1;
      int[] aint = aint2__int_array_735_20;
      aint2__int_array_735_20 = new int[257];
      b0 = 1;
      int[] aint1 = aint2__int_array_735_20;

      int i;
      for (int l1 = i = 0; l1 < 257; l1 = i) {
         aint1[i++] = -1;
      }

      along[256] = 1L;

      while (true) {
         int k = -1;
         long i1 = Long.MAX_VALUE;

         for (int i2 = i = 0; i2 <= 256; i2 = ++i) {
            if (along[i] != 0L && along[i] <= i1) {
               i1 = along[i];
               k = i;
            }
         }

         int l = -1;
         i1 = Long.MAX_VALUE;

         for (int j2 = i = 0; j2 <= 256; j2 = ++i) {
            if (along[i] != 0L && along[i] <= i1 && i != k) {
               i1 = along[i];
               l = i;
            }
         }

         if (l < 0) {
            for (int k2 = i = 0; k2 <= 256; k2 = ++i) {
               if (aint[i] != 0) {
                  abyte[aint[i]]++;
               }
            }

            for (int l2 = i = 32; l2 > 16; l2 = --i) {
               byte[] abyte1 = abyte;

               while ((abyte1[i] & 255) > 0) {
                  int j = i - 2;

                  for (byte[] abyte2 = abyte; (abyte2[j] & 255) == 0; j--) {
                     abyte2 = abyte;
                  }

                  abyte1 = abyte;
                  abyte[i] = (byte)((abyte[i] & 255) - 2);
                  abyte[i - 1]++;
                  abyte[j + 1] = (byte)((abyte[j + 1] & 255) + 2);
                  abyte[j]--;
               }
            }

            for (byte[] abyte3 = abyte; (abyte3[i] & 255) == 0; i--) {
               abyte3 = abyte;
            }

            abyte[i]--;
            System.arraycopy(abyte, 0, spridfa.spr_u25CF__u203B_/* $VF was: spr●※ */(), 0, spridfa.spr_u25CF__u203B_/* $VF was: spr●※ */().length);
            int k1 = 0;

            int j1;
            for (int i3 = i = 1; i3 <= 32; i3 = ++i) {
               for (int j3 = j1 = 0; j3 <= 255; j3 = ++j1) {
                  if (aint[j1] == i) {
                     byte[] abyte4 = spridfa.spr_u25A6__u2026__uFEFF__u2014_/* $VF was: spr▦…﻿— */();
                     int k3 = k1;
                     b0 = (byte)j1;
                     k1++;
                     abyte4[k3] = b0;
                  }
               }
            }

            spridfa.spr_u3181__u2026__uFEFF__u2014_/* $VF was: sprㆁ…﻿— */();
            return spridfa;
         }

         along[k] += along[l];
         along[l] = 0L;
         aint2__int_array_735_20 = aint1;
         aint[k]++;

         while (aint2__int_array_735_20[k] >= 0) {
            aint2__int_array_735_20 = aint1;
            aint[k = aint1[k]]++;
         }

         aint2__int_array_735_20 = aint1;
         aint[aint1[k] = l]++;

         while (aint2__int_array_735_20[l] >= 0) {
            aint2__int_array_735_20 = aint1;
            aint[l = aint1[l]]++;
         }
      }
   }

   public abstract void spr_u2509__u00A7__uFEFF__u2014_/* $VF was: spr┉§﻿— */(sprucfa[] asprucfa);

   public abstract spridfa[] spr_u2522__u00B6__uFEFF__u2014_/* $VF was: spr┢¶﻿— */();

   public sprpjfa spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */() {
      return this.spr_u2031_;
   }

   public sprjefa(sprpjfa sprpjfa) {
      this.spr_u2546__u00B6__uFEFF__u2014_/* $VF was: spr╆¶﻿— */(sprpjfa);
   }

   public abstract void spr_u250A__u2018_/* $VF was: spr┊‘ */();
}
