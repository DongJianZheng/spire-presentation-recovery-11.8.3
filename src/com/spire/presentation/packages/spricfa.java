package com.spire.presentation.packages;

public final class spricfa extends sprtqea {
   private byte[] spr_u2018_;
   private static final int spr_u2020_ = 4;
   private static int spr_u2026_;
   private final int spr_u203C_;
   private int[] spr_u201D_;
   private final int spr_u2031_;

   public void spr_u257A__u00B6__uFEFF__u2014_/* $VF was: spr╺¶﻿— */(int i, int j, sprvna sprvna) {
      throw new sprrdia();
   }

   public spricfa(int i, int j, int[] aint) {
      this.spr_u2031_ = i;
      this.spr_u203C_ = j;
      this.spr_u201D_ = aint;
      this.spr_uFE3B__u00A7__uFEFF__u2014_/* $VF was: spr︻§﻿— */(new sprihfa(this));
   }

   @Override
   public void spr_u2026__u00B6__uFEFF__u2014_/* $VF was: spr…¶﻿— */(int i, int j, int k, int l) {
      throw new sprrdia();
   }

   public spricfa(int i, int j) {
      this.spr_u2031_ = i;
      this.spr_u203C_ = j;
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      this.spr_uFE3B__u00A7__uFEFF__u2014_/* $VF was: spr︻§﻿— */(new sprihfa(this));
   }

   public static int spr_u2547__u251A_/* $VF was: spr╇┚ */() {
      return spr_u2026_;
   }

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25A4__u00AE__uFEFF__u2014_/* $VF was: spr▤®﻿— */(int i) {
      throw new sprrdia();
   }

   @Override
   public void spr_u2122__u2122__uFEFF__u2014_/* $VF was: spr™™﻿— */(sprcrfa sprcrfa, int[] aint) {
      sprmsea.spr_u2533__u2122__uFEFF__u2014_/* $VF was: spr┳™﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), aint, this.spr_u2031_, this.spr_u203C_).spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(sprcrfa);
      int i = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      int j = sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */();
      int k = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
      int l = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int i1 = sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (i == 0 && j == this.spr_u2031_) {
         if (this.spr_u201D_ != null) {
            int j4 = j * i1;
            int k5 = k * j;
            System.arraycopy(aint, 0, this.spr_u201D_, k5, j4);
            return;
         }

         if (this.spr_u2018_ != null) {
            int l3 = j * i1;
            int i5 = k * j * 4;

            int l5;
            for (int k8 = l5 = 0; k8 < l3; i5 += 4) {
               int j6;
               sprwofa.spr_u2243__u201D__uFEFF__u2014_/* $VF was: spr≃”﻿— */(j6 = aint[l5], this.spr_u2018_, i5);
               k8 = ++l5;
            }
         } else {
            int i4;
            int j5;
            byte[] abyte1;
            int k6;
            if ((k6 = (abyte1 = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(j5 = (i4 = j * i1) * 4)).length / 4 * 4) == 0) {
               throw new sprxlia(sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n?;w<\"81;%~62;14?#;3~>-w*81w-:?;2w*8~419*>0\";w.6,#762w-6(>00p"));
            }

            int i7 = k * j * 4;
            int j7 = 0;

            for (int l8 = j5; l8 > 0; l8 = j5) {
               int k7 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(k6, j5);

               byte b1;
               for (byte b3 = b1 = 0; b3 < k7; b3 = b1) {
                  int l7;
                  l8 = l7 = aint[j7];
                  j7++;
                  byte b4 = b1;
                  b1 += 4;
                  sprwofa.spr_u2243__u201D__uFEFF__u2014_/* $VF was: spr≃”﻿— */(l8, abyte1, b4);
               }

               this.spr_u257E__u2122__uFEFF__u2014_/* $VF was: spr╾™﻿— */().spr_u2509__u2502_/* $VF was: spr┉│ */(i7, 0);
               this.spr_u257E__u2122__uFEFF__u2014_/* $VF was: spr╾™﻿— */().spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, k7);
               i7 += k7;
               j5 -= k7;
            }
         }
      } else if (this.spr_u201D_ != null) {
         int j1 = k * this.spr_u2031_ + i;

         int k1;
         for (int i9 = k1 = 0; i9 < i1; i9 = k1) {
            System.arraycopy(aint, k1 * l, this.spr_u201D_, j1, l);
            k1++;
            j1 += this.spr_u2031_;
         }
      } else if (this.spr_u2018_ != null) {
         int k3 = 0;

         int k4;
         for (int i8 = k4 = 0; i8 < i1; i8 = ++k4) {
            int l1 = ((k + k4) * this.spr_u2031_ + i) * 4;

            int i2;
            for (i8 = i2 = 0; i8 < l; l1 += 4) {
               int j2;
               i8 = j2 = aint[k3];
               k3++;
               sprwofa.spr_u2243__u201D__uFEFF__u2014_/* $VF was: spr≃”﻿— */(i8, this.spr_u2018_, l1);
               i8 = ++i2;
            }
         }
      } else {
         int l4;
         byte[] abyte;
         int i6;
         if ((i6 = (abyte = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(l4 = l * 4)).length / 4 * 4) == 0) {
            throw new sprxlia(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("@(q`v5r&q24!x,{#u4q$4)g``/{`g-u,x``/4#{.`)z5q`d!f4}!x`g!b)z':"));
         }

         int l6 = 0;

         int k2;
         for (int j8 = k2 = 0; j8 < i1; j8 = ++k2) {
            int l2 = l4;
            int i3 = ((k + k2) * this.spr_u2031_ + i) * 4;

            for (j8 = l2; j8 > 0; j8 = l2) {
               int j3 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(l2, i6);

               byte b0;
               for (byte b2 = b0 = 0; b2 < j3; b2 = b0) {
                  j8 = aint[l6];
                  byte b5 = b0;
                  b0 += 4;
                  l6++;
                  sprwofa.spr_u2243__u201D__uFEFF__u2014_/* $VF was: spr≃”﻿— */(j8, abyte, b5);
               }

               this.spr_u257E__u2122__uFEFF__u2014_/* $VF was: spr╾™﻿— */().spr_u2509__u2502_/* $VF was: spr┉│ */(i3, 0);
               this.spr_u257E__u2122__uFEFF__u2014_/* $VF was: spr╾™﻿— */().spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, j3);
               i3 += j3;
               l2 -= j3;
            }
         }
      }
   }

   @Override
   public void spr_uFE34__u2520_/* $VF was: spr︴┠ */(float f) {
      throw new sprrdia();
   }

   public static void spr_u257F__u00B6__uFEFF__u2014_/* $VF was: spr╿¶﻿— */(int i) {
      spr_u2026_ = i;
   }

   @Override
   public int spr_u258F__u25A5_/* $VF was: spr▏▥ */() {
      return 32;
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean spr_u2013__u2122__uFEFF__u2014_/* $VF was: spr–™﻿— */() {
      throw new sprrdia();
   }

   @Override
   public final void spr_u3020__u2122__uFEFF__u2014_/* $VF was: spr〠™﻿— */(sprcrfa sprcrfa) {
      throw new sprrdia();
   }

   @Override
   public void spr_u250B__u2122__uFEFF__u2014_/* $VF was: spr┋™﻿— */(spreen spreen) {
      throw new sprrdia();
   }

   @Override
   public void spr_u2546__u2122__uFEFF__u2014_/* $VF was: spr╆™﻿— */() {
      throw new sprrdia();
   }

   public static int spr_u2583__u00B6__uFEFF__u2014_(spricfa arg0) {
      return arg0.spr_u2031_;
   }

   public static int[] spr_u250B__u2026__uFEFF__u2014_(spricfa arg0) {
      return arg0.spr_u201D_;
   }

   public static byte[] spr_u258A__u2026__uFEFF__u2014_(spricfa arg0) {
      return arg0.spr_u2018_;
   }

   private void spr_u250A__u2018_() {
      int recoveredValue0 = ((com.spire.presentation.packages.spricfa)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.spricfa)(this)).spr_u203C_;
      int recoveredValue2 = (recoveredValue0 * recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = com.spire.presentation.packages.sprdlfa.spr_u254B__u2019__uFEFF__u2014_();
      if (!(recoveredValue4 != 1)) {
         int recoveredValue5 = (recoveredValue3 * 4);
         int recoveredValue6 = recoveredValue5;
         long recoveredValue7 = (long)(recoveredValue6);
         com.spire.presentation.packages.sprvsea recoveredValue8 = com.spire.presentation.packages.sprdlfa.spr_u2588__u2019__uFEFF__u2014_((long)(recoveredValue7));
         ((com.spire.presentation.packages.spricfa)(this)).spr_u00AC__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprvsea)(recoveredValue8));
         return;
      }
      tryExitrecoveredValue9: {
try {
         int recoveredValue10 = com.spire.presentation.packages.spricfa.spr_u2026_;
         if (!(recoveredValue10 == 0)) {
            com.spire.presentation.packages.sprxlia recoveredValue12 = new com.spire.presentation.packages.sprxlia();
            throw recoveredValue12;
         }
         int[] recoveredValue13 = new int[recoveredValue3];
         ((com.spire.presentation.packages.spricfa)(this)).spr_u201D_ = recoveredValue13;
         
         break tryExitrecoveredValue9;
      } catch (java.lang.OutOfMemoryError recoveredValue15) {
         int[] recoveredValue16 = ((com.spire.presentation.packages.spricfa)(this)).spr_u201D_;
         if (recoveredValue16 != null) {
            return;
         } else {
            int recoveredValue17 = (recoveredValue3 * 4);
            int recoveredValue18 = recoveredValue17;
            tryExitrecoveredValue19: {
      try {
               int recoveredValue20 = com.spire.presentation.packages.spricfa.spr_u2026_;
               if (!(recoveredValue20 == 1)) {
                  com.spire.presentation.packages.sprxlia recoveredValue22 = new com.spire.presentation.packages.sprxlia();
                  throw recoveredValue22;
               }
               byte[] recoveredValue23 = new byte[recoveredValue18];
               ((com.spire.presentation.packages.spricfa)(this)).spr_u2018_ = recoveredValue23;
               
               break tryExitrecoveredValue19;
            } catch (java.lang.OutOfMemoryError recoveredValue25) {
               byte[] recoveredValue26 = ((com.spire.presentation.packages.spricfa)(this)).spr_u2018_;
               if (recoveredValue26 != null) {
                  return;
               } else {
                  long recoveredValue27 = (long)(recoveredValue18);
                  com.spire.presentation.packages.sprvsea recoveredValue28 = com.spire.presentation.packages.sprdlfa.spr_u2588__u2019__uFEFF__u2014_((long)(recoveredValue27));
                  ((com.spire.presentation.packages.spricfa)(this)).spr_u00AC__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprvsea)(recoveredValue28));
                  return;
               }
            }
            }
            byte[] recoveredValue29 = ((com.spire.presentation.packages.spricfa)(this)).spr_u2018_;
            if (recoveredValue29 != null) {
               return;
            } else {
               long recoveredValue30 = (long)(recoveredValue18);
               com.spire.presentation.packages.sprvsea recoveredValue31 = com.spire.presentation.packages.sprdlfa.spr_u2588__u2019__uFEFF__u2014_((long)(recoveredValue30));
               ((com.spire.presentation.packages.spricfa)(this)).spr_u00AC__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprvsea)(recoveredValue31));
               return;
            }
         }
      }
      }
      int[] recoveredValue32 = ((com.spire.presentation.packages.spricfa)(this)).spr_u201D_;
      if (recoveredValue32 != null) {
         return;
      } else {
         int recoveredValue33 = (recoveredValue3 * 4);
         int recoveredValue34 = recoveredValue33;
         tryExitrecoveredValue35: {
   try {
            int recoveredValue36 = com.spire.presentation.packages.spricfa.spr_u2026_;
            if (!(recoveredValue36 == 1)) {
               com.spire.presentation.packages.sprxlia recoveredValue38 = new com.spire.presentation.packages.sprxlia();
               throw recoveredValue38;
            }
            byte[] recoveredValue39 = new byte[recoveredValue34];
            ((com.spire.presentation.packages.spricfa)(this)).spr_u2018_ = recoveredValue39;
            
            break tryExitrecoveredValue35;
         } catch (java.lang.OutOfMemoryError recoveredValue41) {
            byte[] recoveredValue42 = ((com.spire.presentation.packages.spricfa)(this)).spr_u2018_;
            if (recoveredValue42 != null) {
               return;
            } else {
               long recoveredValue43 = (long)(recoveredValue34);
               com.spire.presentation.packages.sprvsea recoveredValue44 = com.spire.presentation.packages.sprdlfa.spr_u2588__u2019__uFEFF__u2014_((long)(recoveredValue43));
               ((com.spire.presentation.packages.spricfa)(this)).spr_u00AC__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprvsea)(recoveredValue44));
               return;
            }
         }
         }
         byte[] recoveredValue45 = ((com.spire.presentation.packages.spricfa)(this)).spr_u2018_;
         if (recoveredValue45 != null) {
            return;
         } else {
            long recoveredValue46 = (long)(recoveredValue34);
            com.spire.presentation.packages.sprvsea recoveredValue47 = com.spire.presentation.packages.sprdlfa.spr_u2588__u2019__uFEFF__u2014_((long)(recoveredValue46));
            ((com.spire.presentation.packages.spricfa)(this)).spr_u00AC__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprvsea)(recoveredValue47));
            return;
         }
      }
   }
}
