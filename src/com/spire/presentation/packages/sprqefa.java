package com.spire.presentation.packages;

public class sprqefa extends sprshfa {
   private final sprfkfa spr_u00A9_ ;
   private static final int spr_u2019_ = 32768;
   private static final int spr_u00B6_ = 16;
   private int[] spr_u2026_;
   private int[] spr_u203C_;
   private int[] spr_u201D_;
   private int[] spr_u2031_;

   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1 = 0;

      byte b0;
      for (byte b2 = b0 = 0; b2 < abyte.length; b2 = b0) {
         short short1 = (short)(abyte[b0] & 0xFF);
         short short2 = (short)(abyte[b0 + 1] & 0xFF);
         short short3 = (short)(abyte[b0 + 2] & 0xFF);
         int l1 = this.spr_u00A9_.spr_u3004__u2557_/* $VF was: spr〄╗ */()[this.spr_u00A9_.spr_u258F__u00B6__uFEFF__u2014_/* $VF was: spr▏¶﻿— */() + short1 + this.spr_u2031_[short3]] & 255;
         int i2 = this.spr_u00A9_.spr_u3004__u2557_/* $VF was: spr〄╗ */()[this.spr_u00A9_.spr_u258F__u00B6__uFEFF__u2014_/* $VF was: spr▏¶﻿— */()
               + short1
               + sprogfa.spr_u201D__u00B6__uFEFF__u2014_/* $VF was: spr”¶﻿— */(this.spr_u2026_[short2] + this.spr_u203C_[short3], 16)]
            & 255;
         int j2 = this.spr_u00A9_.spr_u3004__u2557_/* $VF was: spr〄╗ */()[this.spr_u00A9_.spr_u258F__u00B6__uFEFF__u2014_/* $VF was: spr▏¶﻿— */() + short1 + this.spr_u201D_[short2]] & 255;
         double d0 = 1 - l1;
         double d1 = 1 - i2;
         double d2 = 1 - j2;
         double d3;
         byte[] abyte2;
         if (sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(
               (d3 = sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(1.0, d0), d1), short1))
                  - 1.0
            )
            < 0.001) {
            boolean flag = false;
            d0 = d1 = 0;
            abyte2 = abyte1;
         } else {
            d0 = 1.0 - (d0 - d3) / (1.0 - d3);
            d1 = 1.0 - (d1 - d3) / (1.0 - d3);
            d2 = 1.0 - (d2 - d3) / (1.0 - d3);
            abyte2 = abyte1;
         }

         int l2 = k1;
         double d5 = d0 * 255.0;
         k1++;
         abyte2[l2] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(d5, 255.0), 0.0);
         int i3 = k1;
         double d6 = d1 * 255.0;
         k1++;
         abyte1[i3] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(d6, 255.0), 0.0);
         int k2 = k1;
         double d4 = d2 * 255.0;
         k1++;
         abyte1[k2] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(d4, 255.0), 0.0);
         l2 = k1;
         d5 = d3 * 255.0;
         k1++;
         byte b1 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(d5, 255.0), 0.0);
         b0 += 3;
         abyte1[l2] = b1;
      }
   }

      public sprqefa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      com.spire.presentation.packages.sprfkfa recoveredValue1 = com.spire.presentation.packages.spriifa.spr_u2520__u00B6__uFEFF__u2014_();
      this.spr_u00A9_ = recoveredValue1;
      this.spr_u2533__u2019__uFEFF__u2014_();
      return;
   }



   private /* synthetic */ void spr_u2533__u2019__uFEFF__u2014_() {
        sprqefa sprqefa2 = this;
        sprqefa sprqefa3 = this;
        sprqefa3.spr_u2031_ = new int[256];
        sprqefa3.spr_u201D_ = new int[256];
        sprqefa2.spr_u203C_ = new int[256];
        sprqefa2.spr_u2026_ = new int[256];
        int n = 0;
        int n2 = -128;
        int n3 = n;
        while (n3 < 255) {
            sprqefa sprqefa4 = this;
            sprqefa4.spr_u2031_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprqefa.spr_u3180__u2019__uFEFF__u2014_(1.402) * n2 + 32768, 16);
            sprqefa4.spr_u201D_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprqefa.spr_u3180__u2019__uFEFF__u2014_(1.772) * n2 + 32768, 16);
            sprqefa4.spr_u203C_[n] = -sprqefa.spr_u3180__u2019__uFEFF__u2014_(0.71414) * n2;
            sprqefa4.spr_u2026_[n++] = -sprqefa.spr_u3180__u2019__uFEFF__u2014_(0.34414) * n2 + 32768;
            ++n2;
            n3 = n;
        }
    }


   private static /* synthetic */ int spr_u3180__u2019__uFEFF__u2014_(double value) {
      return (int)(value * 65536.0 + 0.5);
   }
}
