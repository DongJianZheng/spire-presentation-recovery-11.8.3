package com.spire.presentation.packages;

public class sprihfa implements sprgha {
   private final spricfa spr_u2031_;

   @Override
   public sprfpfa spr_u215D__u2018_/* $VF was: spr⅝‘ */() {
      throw new sprrdia();
   }

   public sprihfa(spricfa spricfa) {
      this.spr_u2031_ = spricfa;
   }

   @Override
   public boolean spr_u254B__u2018_/* $VF was: spr╋‘ */() {
      return false;
   }

   @Override
   public void spr_u2550__u2019_/* $VF was: spr═’ */(sprcrfa sprcrfa, sprhba sprhba) {
      int i = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (sprlufa.spr_u2326__u2122__uFEFF__u2014_/* $VF was: spr⌦™﻿— */() > 0 && i > sprlufa.spr_u2326__u2122__uFEFF__u2014_/* $VF was: spr⌦™﻿— */()) {
         throw new sprxlia();
      }

      int k;
      int i1;
      int[] aint;
      sprihfa sprihfa;
      label138: {
         int j = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
         k = sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */();
         int l = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
         i1 = sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */();
         int j1 = sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         int k1 = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         int[] aint1 = new int[i];
         boolean flag = true;
         aint = aint1;
         if (j == 0 && k == spricfa.spr_u2583__u00B6__uFEFF__u2014_/* $VF was: spr▃¶﻿— */(this.spr_u2031_)) {
            if (spricfa.spr_u250B__u2026__uFEFF__u2014_/* $VF was: spr┋…﻿— */(this.spr_u2031_) != null) {
               int j5 = k * j1;
               int k6 = l * k;
               sprihfa = this;
               System.arraycopy(spricfa.spr_u250B__u2026__uFEFF__u2014_/* $VF was: spr┋…﻿— */(this.spr_u2031_), k6, aint, 0, j5);
               break label138;
            }

            if (spricfa.spr_u258A__u2026__uFEFF__u2014_/* $VF was: spr▊…﻿— */(this.spr_u2031_) != null) {
               int l4 = k * j1;
               int i6 = l * k * 4;

               int l6;
               for (int i10 = l6 = 0; i10 < l4; i10 = ++l6) {
                  int j7 = sprwofa.spr_u251A__u201D__uFEFF__u2014_/* $VF was: spr┚”﻿— */(spricfa.spr_u258A__u2026__uFEFF__u2014_/* $VF was: spr▊…﻿— */(this.spr_u2031_), i6);
                  i6 += 4;
                  aint[l6] = j7;
               }
            } else {
               int i5;
               int j6;
               byte[] abyte1;
               int k7;
               if ((k7 = (abyte1 = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(j6 = (i5 = k * j1) * 4)).length / 4 * 4) == 0) {
                  throw new sprxlia(
                     sprbad.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "$4\u0015|\u0012)\u0016:\u0015.P=\u001c0\u001f?\u0011(\u00158P5\u0003|\u00043\u001f|\u00031\u00110\u001c|\u00043P?\u001f2\u00045\u001e)\u0015|\u0000=\u0002(\u0019=\u001c|\u001c3\u00118\u00192\u0017r"
                     )
                  );
               }

               int i8 = l * k * 4;
               int j8 = 0;

               while (j6 > 0) {
                  int k8 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(j6, k7);
                  this.spr_u2031_.spr_u257E__u2122__uFEFF__u2014_/* $VF was: spr╾™﻿— */().spr_u2509__u2502_/* $VF was: spr┉│ */(i8, 0);
                  if (this.spr_u2031_.spr_u257E__u2122__uFEFF__u2014_/* $VF was: spr╾™﻿— */().spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, k8) != k8) {
                     throw new sprvefa(
                        sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           ";Z\u0016U\u0017OXI\u001dZ\u001c\u001b\fS\u001d\u001b\u001bZ\u001bS\u001d_XX\u0017W\u0017IX_\u0019O\u0019\u0015Xx\u0019U\u0016T\f\u001b\u001bT\u0016O\u0011U\r^X^\u0000^\u001bN\fR\u0017UV"
                        )
                     );
                  }

                  k7 = k8;
                  i8 += k8;
                  j6 -= k8;

                  byte b1;
                  for (byte b3 = b1 = 0; b3 < k7; b3 = b1) {
                     int l8 = sprwofa.spr_u251A__u201D__uFEFF__u2014_/* $VF was: spr┚”﻿— */(abyte1, b1);
                     int k10 = j8++;
                     b1 += 4;
                     aint[k10] = l8;
                  }
               }
            }
         } else if (spricfa.spr_u250B__u2026__uFEFF__u2014_/* $VF was: spr┋…﻿— */(this.spr_u2031_) != null) {
            int l1 = l * spricfa.spr_u2583__u00B6__uFEFF__u2014_/* $VF was: spr▃¶﻿— */(this.spr_u2031_) + j;

            int i2;
            for (int i9 = i2 = 0; i9 < j1; i9 = i2) {
               System.arraycopy(spricfa.spr_u250B__u2026__uFEFF__u2014_/* $VF was: spr┋…﻿— */(this.spr_u2031_), l1, aint, i2 * k1, k1);
               i2++;
               l1 += spricfa.spr_u2583__u00B6__uFEFF__u2014_/* $VF was: spr▃¶﻿— */(this.spr_u2031_);
            }
         } else if (spricfa.spr_u258A__u2026__uFEFF__u2014_/* $VF was: spr▊…﻿— */(this.spr_u2031_) != null) {
            int k4 = 0;

            int k5;
            for (int j9 = k5 = 0; j9 < j1; j9 = ++k5) {
               int j2 = ((l + k5) * spricfa.spr_u2583__u00B6__uFEFF__u2014_/* $VF was: spr▃¶﻿— */(this.spr_u2031_) + j) * 4;

               int k2;
               for (int k9 = k2 = 0; k9 < k1; k9 = ++k2) {
                  int l2 = sprwofa.spr_u251A__u201D__uFEFF__u2014_/* $VF was: spr┚”﻿— */(spricfa.spr_u258A__u2026__uFEFF__u2014_/* $VF was: spr▊…﻿— */(this.spr_u2031_), j2);
                  int l10 = k4++;
                  j2 += 4;
                  aint[l10] = l2;
               }
            }
         } else {
            int l5;
            byte[] abyte;
            int i7;
            if ((i7 = (abyte = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(l5 = k1 * 4)).length / 4 * 4) == 0) {
               throw new sprxlia(
                  sprbad.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "$4\u0015|\u0012)\u0016:\u0015.P=\u001c0\u001f?\u0011(\u00158P5\u0003|\u00043\u001f|\u00031\u00110\u001c|\u00043P?\u001f2\u00045\u001e)\u0015|\u0000=\u0002(\u0019=\u001c|\u001c3\u00118\u00192\u0017r"
                  )
               );
            }

            int l7 = 0;

            int i3;
            for (int l9 = i3 = 0; l9 < j1; l9 = ++i3) {
               int j3 = i7;
               int k3 = ((l + i3) * spricfa.spr_u2583__u00B6__uFEFF__u2014_/* $VF was: spr▃¶﻿— */(this.spr_u2031_) + j) * 4;
               int l3 = l5;

               while (l3 > 0) {
                  int i4 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(l3, j3);
                  this.spr_u2031_.spr_u257E__u2122__uFEFF__u2014_/* $VF was: spr╾™﻿— */().spr_u2509__u2502_/* $VF was: spr┉│ */(k3, 0);
                  if (this.spr_u2031_.spr_u257E__u2122__uFEFF__u2014_/* $VF was: spr╾™﻿— */().spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, i4) != i4) {
                     throw new sprvefa(
                        sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           ";Z\u0016U\u0017OXI\u001dZ\u001c\u001b\fS\u001d\u001b\u001bZ\u001bS\u001d_XX\u0017W\u0017IX_\u0019O\u0019\u0015Xx\u0019U\u0016T\f\u001b\u001bT\u0016O\u0011U\r^X^\u0000^\u001bN\fR\u0017UV"
                        )
                     );
                  }

                  k3 += i4;
                  l3 -= i4;
                  j3 = i4;

                  byte b0;
                  for (byte b2 = b0 = 0; b2 < j3; b2 = b0) {
                     int j4 = sprwofa.spr_u251A__u201D__uFEFF__u2014_/* $VF was: spr┚”﻿— */(abyte, b0);
                     int j10 = l7++;
                     b0 += 4;
                     aint[j10] = j4;
                  }
               }
            }
         }

         sprihfa = this;
      }

      if (sprihfa.spr_u2031_.spr_u2579__u2512_/* $VF was: spr╹┒ */() != null) {
         this.spr_u2109__u2026__uFEFF__u2014_/* $VF was: spr℉…﻿— */(aint);
      }

      sprhba.spr_u25A0__u2018_/* $VF was: spr■‘ */(
         sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), aint, sprcrfa.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(), new sprkrfa(k, i1)
      );
   }

   @Override
   public void spr_u2328__u2019_/* $VF was: spr⌨’ */(sprcrfa sprcrfa, sprfpfa sprfpfa, sprwfa sprwfa) {
      throw new sprrdia();
   }

   private void spr_u2109__u2026__uFEFF__u2014_(int[] arg0) {
      com.spire.presentation.packages.spricfa recoveredValue0 = ((com.spire.presentation.packages.sprihfa)(this)).spr_u2031_;
      com.spire.presentation.packages.sprvna recoveredValue1 = ((com.spire.presentation.packages.spricfa)(recoveredValue0)).spr_u2579__u2512_();
      com.spire.presentation.packages.sprvna recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sproqfa recoveredValue4 = new com.spire.presentation.packages.sproqfa((com.spire.presentation.packages.sprvna)(recoveredValue2));
      com.spire.presentation.packages.sproqfa recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = arg0.length;
         if (recoveredValue8 >= recoveredValue10) {
            return;
         } else {
            int recoveredValue11 = arg0[recoveredValue7];
            int recoveredValue12 = ((com.spire.presentation.packages.sproqfa)(recoveredValue5)).spr_u00A9__u2019_((int)(recoveredValue11));
            int recoveredValue13 = ((com.spire.presentation.packages.sprvna)(recoveredValue2)).spr_u2554__u2018_((int)(recoveredValue12));
            int recoveredValue14 = recoveredValue7 + (1);
            arg0[recoveredValue7] = recoveredValue13;
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(recoveredValue14);
            recoveredValue7 = recoveredValue15;
            recoveredValue8 = recoveredValue16;
            continue looprecoveredValue9;
         }
      }
   }
}
