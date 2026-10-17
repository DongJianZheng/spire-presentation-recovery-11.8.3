package com.spire.presentation.packages;

public class sprgnfa implements sprcca {
   private final sprklfa spr_u201D_;
   private final spricfa spr_u2031_;

   public sprgnfa(sprklfa sprklfa, spricfa spricfa) {
      this.spr_u201D_ = sprklfa;
      this.spr_u2031_ = spricfa;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2591__u2018_/* $VF was: spr░‘ */(sprcrfa sprcrfa) {
      if (sprlrea.spr_u2155__u00A7__uFEFF__u2014_/* $VF was: spr⅕§﻿— */() > 0
         && sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > sprlrea.spr_u2155__u00A7__uFEFF__u2014_/* $VF was: spr⅕§﻿— */()) {
         throw new sprxlia();
      }

      int i = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int j = sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      int k = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      int l = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
      int i1 = this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int j1 = this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (this.spr_u201D_.spr_u2020__u250D_/* $VF was: spr†┍ */() != null) {
         if (k == 0 && l == 0 && i == i1 && j == j1) {
            this.spr_u2031_.spr_u252C__u00A7__uFEFF__u2014_/* $VF was: spr┬§﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), this.spr_u201D_.spr_u2020__u250D_/* $VF was: spr†┍ */());
         } else {
            int[] aint5 = new int[i * j];
            int k7 = 1;
            int[] aint2 = aint5;
            int[] aint3 = this.spr_u201D_.spr_u2020__u250D_/* $VF was: spr†┍ */();

            int j3;
            for (int l6 = j3 = 0; l6 < j; l6 = ++j3) {
               int l3 = j3 * i;
               int j4 = (j3 + l) * i1;

               int l4;
               for (int i7 = l4 = 0; i7 < i; i7 = l4) {
                  int j5 = l4 + k + j4;
                  int l5 = l4 + l3;
                  k7 = aint3[j5];
                  l4++;
                  aint2[l5] = k7;
               }
            }

            this.spr_u2031_.spr_u252C__u00A7__uFEFF__u2014_/* $VF was: spr┬§﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), aint2);
         }
      } else if (this.spr_u201D_.spr_u00A7__u00AC_/* $VF was: spr§¬ */() != null) {
         int[] aint4 = new int[i * j];
         int j7 = 1;
         int[] aint1 = aint4;
         byte[] abyte1 = this.spr_u201D_.spr_u00A7__u00AC_/* $VF was: spr§¬ */();

         int i3;
         for (int j6 = i3 = 0; j6 < j; j6 = ++i3) {
            int k3 = i3 * i;
            int i4 = (i3 + l) * i1;

            int k4;
            for (int k6 = k4 = 0; k6 < i; k6 = k4) {
               int i5 = (k4 + k + i4) * 4;
               int k5 = k4 + k3;
               j7 = sprwofa.spr_u251A__u201D__uFEFF__u2014_/* $VF was: spr┚”﻿— */(abyte1, i5);
               k4++;
               aint1[k5] = j7;
            }
         }

         this.spr_u2031_.spr_u252C__u00A7__uFEFF__u2014_/* $VF was: spr┬§﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), aint1);
      } else {
         byte[] aint6 = new byte[4];
         int l7 = 1;
         byte[] abyte = (byte[])aint6;
         int[] aint6__int_array_735_76 = new int[i * j];
         l7 = 1;
         int[] aint = aint6__int_array_735_76;
         sprvsea sprvsea = new sprvsea(new sprpdja(this.spr_u201D_.spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */().spr_u2512__u2328_/* $VF was: spr┒⌨ */()));
         boolean flag = false /* VF: Semaphore variable */;

         try {
            flag = true;

            for (int k1 = 0; k1 < j; k1++) {
               int l1 = k1 * i;
               int i2 = (k1 + l) * i1;

               int j2;
               for (int i6 = j2 = 0; i6 < i; i6 = j2) {
                  int k2 = (j2 + k + i2) * 4;
                  int l2 = j2 + l1;
                  sprvsea.spr_u2509__u2502_/* $VF was: spr┉│ */(k2, 0);
                  if (sprvsea.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte) != abyte.length) {
                     throw new sprvefa(
                        sprqok.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           " \u0011\r\u001e\f\u0004C\u0002\u0006\u0011\u0007P\u0000\u001f\u000f\u001f\u0011P\u0007\u0011\u0017\u0011MP6\u001e\u0002\u0012\u000f\u0015C\u0004\fP\u0000\u001f\r\u0004\n\u001e\u0016\u0015C\u0015\u001b\u0015\u0000\u0005\u0017\u0019\f\u001eM"
                        )
                     );
                  }

                  l7 = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte, 0);
                  j2++;
                  aint[l2] = l7;
               }
            }

            flag = false;
         } finally {
            if (flag) {
               if (sprvsea != null) {
                  sprvsea.dispose();
               }
            }
         }

         sprgnfa sprgnfa;
         if (sprvsea != null) {
            sprgnfa = this;
            sprvsea.dispose();
         } else {
            sprgnfa = this;
         }

         sprgnfa.spr_u2031_.spr_u252C__u00A7__uFEFF__u2014_/* $VF was: spr┬§﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), aint);
      }
   }
}
