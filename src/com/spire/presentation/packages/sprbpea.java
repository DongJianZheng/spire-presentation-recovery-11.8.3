package com.spire.presentation.packages;

public class sprbpea {
   private int spr_u201D_;
   private int spr_u2031_ = 0;

   public sprbpea(int i, int j, int k) {
      this.spr_u201D_ = 0;
      int l;
      int i1;
      if (j >= 8) {
         l = j >> 3;
         i1 = k;
      } else {
         l = 1;
         i1 = k;
      }

      this.spr_u201D_ = l * i1;
      this.spr_u2031_ = i + 1;
   }

   public byte[] spr_u2531__u00B6__uFEFF__u2014_/* $VF was: spr┱¶﻿— */(byte[] abyte) {
      sprpdja sprpdjax = new sprpdja();
      int i = abyte.length / this.spr_u2031_;

      int j;
      for (int k = j = 0; k < i; k = j) {
         byte b0;
         sprpdja sprpdjax__local30_18 = sprpdjax;
         if (((b0 = abyte[this.spr_u2031_ * j]) & 255) != 0) {
            switch (b0) {
               case 1:

                  this.spr_u2326__u00B6__uFEFF__u2014_/* $VF was: spr⌦¶﻿— */(abyte, j, this.spr_u2031_);
                  break;
               case 2:
                  this.spr_u2582__u00A7__uFEFF__u2014_/* $VF was: spr▂§﻿— */(abyte, j, this.spr_u2031_);
                  break;
               case 3:
                  this.spr_u2505__u00B6__uFEFF__u2014_/* $VF was: spr┅¶﻿— */(abyte, j, this.spr_u2031_);
                  break;
               case 4:
                  this.spr_u2524__u00A7__uFEFF__u2014_/* $VF was: spr┤§﻿— */(abyte, j, this.spr_u2031_);
                  break;
               default:
                  throw new sprquha();
            }
         } else {
         }

         int l = j * this.spr_u2031_ + 1;
         j++;
         sprpdjax__local30_18.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, l, this.spr_u2031_ - 1);
      }

      return sprpdjax.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   private void spr_u2505__u00B6__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      if (arg1 != 0) {
         int recoveredValue0 = 1;
         int recoveredValue1 = (int)(recoveredValue0);
         int recoveredValue2 = (int)(1);
         looprecoveredValue3: while (true) {
            int recoveredValue4 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
            if (recoveredValue2 > recoveredValue4) {
               int recoveredValue5 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
               int recoveredValue6 = (1 + recoveredValue5);
               int recoveredValue7 = recoveredValue6;
               int recoveredValue8 = (int)(recoveredValue7);
               int recoveredValue9 = (int)(recoveredValue6);
               looprecoveredValue10: while (true) {
                  if (recoveredValue9 >= arg2) {
                     return;
                  } else {
                     int recoveredValue11 = (arg1 * arg2);
                     int recoveredValue12 = (recoveredValue11 + recoveredValue8);
                     int recoveredValue13 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
                     int recoveredValue14 = (recoveredValue12 - recoveredValue13);
                     byte recoveredValue15 = arg0[recoveredValue14];
                     byte recoveredValue16 = recoveredValue15;
                     int recoveredValue17 = (arg1 - 1);
                     int recoveredValue18 = (recoveredValue17 * arg2);
                     int recoveredValue19 = (recoveredValue18 + recoveredValue8);
                     byte recoveredValue20 = arg0[recoveredValue19];
                     byte recoveredValue21 = recoveredValue20;
                     int recoveredValue22 = (arg1 * arg2);
                     int recoveredValue23 = (recoveredValue22 + recoveredValue8);
                     int recoveredValue24 = (arg1 * arg2);
                     int recoveredValue25 = (recoveredValue24 + recoveredValue8);
                     byte recoveredValue26 = arg0[recoveredValue25];
                     int recoveredValue27 = (recoveredValue26 & 255);
                     double recoveredValue28 = (double)(recoveredValue27);
                     int recoveredValue29 = (recoveredValue16 & 255);
                     int recoveredValue30 = (recoveredValue21 & 255);
                     int recoveredValue31 = (recoveredValue29 + recoveredValue30);
                     double recoveredValue32 = (double)(recoveredValue31);
                     double recoveredValue33 = (recoveredValue32 / 2.0D);
                     double recoveredValue34 = com.spire.presentation.packages.sprrgga.spr_u2547__u2042__uFEFF__u2014_((double)(recoveredValue33));
                     double recoveredValue35 = (recoveredValue28 + recoveredValue34);
                     int recoveredValue36 = (int)(recoveredValue35);
                     byte recoveredValue37 = (byte)(recoveredValue36);
                     int recoveredValue38 = recoveredValue8 + (1);
                     arg0[recoveredValue23] = recoveredValue37;
                     int recoveredValue39 = (int)(recoveredValue38);
                     int recoveredValue40 = (int)(recoveredValue38);
                     recoveredValue8 = recoveredValue39;
                     recoveredValue9 = recoveredValue40;
                     continue looprecoveredValue10;
                  }
               }
            } else {
               int recoveredValue41 = (arg1 * arg2);
               int recoveredValue42 = (recoveredValue41 + recoveredValue1);
               int recoveredValue43 = (arg1 * arg2);
               int recoveredValue44 = (recoveredValue43 + recoveredValue1);
               byte recoveredValue45 = arg0[recoveredValue44];
               int recoveredValue46 = (recoveredValue45 & 255);
               double recoveredValue47 = (double)(recoveredValue46);
               int recoveredValue48 = (arg1 - 1);
               int recoveredValue49 = (recoveredValue48 * arg2);
               int recoveredValue50 = (recoveredValue49 + recoveredValue1);
               byte recoveredValue51 = arg0[recoveredValue50];
               int recoveredValue52 = (recoveredValue51 & 255);
               double recoveredValue53 = (double)(recoveredValue52);
               double recoveredValue54 = (recoveredValue53 / 2.0D);
               double recoveredValue55 = com.spire.presentation.packages.sprrgga.spr_u2547__u2042__uFEFF__u2014_((double)(recoveredValue54));
               double recoveredValue56 = (recoveredValue47 + recoveredValue55);
               int recoveredValue57 = (int)(recoveredValue56);
               byte recoveredValue58 = (byte)(recoveredValue57);
               int recoveredValue59 = recoveredValue1 + (1);
               arg0[recoveredValue42] = recoveredValue58;
               int recoveredValue60 = (int)(recoveredValue59);
               int recoveredValue61 = (int)(recoveredValue59);
               recoveredValue1 = recoveredValue60;
               recoveredValue2 = recoveredValue61;
               continue looprecoveredValue3;
            }
         }
      } else {
         int recoveredValue62 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
         int recoveredValue63 = (1 + recoveredValue62);
         int recoveredValue64 = recoveredValue63;
         int recoveredValue65 = (int)(recoveredValue64);
         int recoveredValue66 = (int)(recoveredValue63);
         looprecoveredValue67: while (true) {
            if (recoveredValue66 >= arg2) {
               return;
            } else {
               int recoveredValue68 = (arg1 * arg2);
               int recoveredValue69 = (recoveredValue68 + recoveredValue65);
               int recoveredValue70 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
               int recoveredValue71 = (recoveredValue69 - recoveredValue70);
               byte recoveredValue72 = arg0[recoveredValue71];
               byte recoveredValue73 = recoveredValue72;
               int recoveredValue74 = (arg1 * arg2);
               int recoveredValue75 = (recoveredValue74 + recoveredValue65);
               int recoveredValue76 = (arg1 * arg2);
               int recoveredValue77 = (recoveredValue76 + recoveredValue65);
               byte recoveredValue78 = arg0[recoveredValue77];
               int recoveredValue79 = (recoveredValue78 & 255);
               double recoveredValue80 = (double)(recoveredValue79);
               int recoveredValue81 = (recoveredValue73 & 255);
               double recoveredValue82 = (double)(recoveredValue81);
               double recoveredValue83 = (recoveredValue82 / 2.0D);
               double recoveredValue84 = com.spire.presentation.packages.sprrgga.spr_u2547__u2042__uFEFF__u2014_((double)(recoveredValue83));
               double recoveredValue85 = (recoveredValue80 + recoveredValue84);
               int recoveredValue86 = (int)(recoveredValue85);
               byte recoveredValue87 = (byte)(recoveredValue86);
               int recoveredValue88 = recoveredValue65 + (1);
               arg0[recoveredValue75] = recoveredValue87;
               int recoveredValue89 = (int)(recoveredValue88);
               int recoveredValue90 = (int)(recoveredValue88);
               recoveredValue65 = recoveredValue89;
               recoveredValue66 = recoveredValue90;
               continue looprecoveredValue67;
            }
         }
      }
   }

   private void spr_u2582__u00A7__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      if (arg1 != 0) {
         int recoveredValue0 = 1;
         int recoveredValue1 = (int)(recoveredValue0);
         int recoveredValue2 = (int)(1);
         looprecoveredValue3: while (true) {
            if (recoveredValue2 >= arg2) {
               return;
            } else {
               int recoveredValue4 = (arg1 - 1);
               int recoveredValue5 = (recoveredValue4 * arg2);
               int recoveredValue6 = (recoveredValue5 + recoveredValue1);
               byte recoveredValue7 = arg0[recoveredValue6];
               byte recoveredValue8 = recoveredValue7;
               int recoveredValue9 = (arg1 * arg2);
               int recoveredValue10 = (recoveredValue9 + recoveredValue1);
               int recoveredValue11 = (arg1 * arg2);
               int recoveredValue12 = (recoveredValue11 + recoveredValue1);
               byte recoveredValue13 = arg0[recoveredValue12];
               int recoveredValue14 = (recoveredValue13 & 255);
               int recoveredValue15 = (recoveredValue8 & 255);
               int recoveredValue16 = (recoveredValue14 + recoveredValue15);
               byte recoveredValue17 = (byte)(recoveredValue16);
               int recoveredValue18 = recoveredValue1 + (1);
               arg0[recoveredValue10] = recoveredValue17;
               int recoveredValue19 = (int)(recoveredValue18);
               int recoveredValue20 = (int)(recoveredValue18);
               recoveredValue1 = recoveredValue19;
               recoveredValue2 = recoveredValue20;
               continue looprecoveredValue3;
            }
         }
      } else {
         return;
      }
   }

   private void spr_u2326__u00B6__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
      int recoveredValue1 = (1 + recoveredValue0);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(recoveredValue1);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg2) {
            return;
         } else {
            int recoveredValue6 = (arg1 * arg2);
            int recoveredValue7 = (recoveredValue6 + recoveredValue3);
            int recoveredValue8 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
            int recoveredValue9 = (recoveredValue7 - recoveredValue8);
            byte recoveredValue10 = arg0[recoveredValue9];
            byte recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (arg1 * arg2);
            int recoveredValue13 = (recoveredValue12 + recoveredValue3);
            int recoveredValue14 = (arg1 * arg2);
            int recoveredValue15 = (recoveredValue14 + recoveredValue3);
            byte recoveredValue16 = arg0[recoveredValue15];
            int recoveredValue17 = (recoveredValue16 & 255);
            int recoveredValue18 = (recoveredValue11 & 255);
            int recoveredValue19 = (recoveredValue17 + recoveredValue18);
            byte recoveredValue20 = (byte)(recoveredValue19);
            int recoveredValue21 = recoveredValue3 + (1);
            arg0[recoveredValue13] = recoveredValue20;
            int recoveredValue22 = (int)(recoveredValue21);
            int recoveredValue23 = (int)(recoveredValue21);
            recoveredValue3 = recoveredValue22;
            recoveredValue4 = recoveredValue23;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u2524__u00A7__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      if (arg1 != 0) {
         int recoveredValue0 = 1;
         int recoveredValue1 = (int)(recoveredValue0);
         int recoveredValue2 = (int)(1);
         looprecoveredValue3: while (true) {
            int recoveredValue4 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
            if (recoveredValue2 > recoveredValue4) {
               int recoveredValue5 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
               int recoveredValue6 = (1 + recoveredValue5);
               int recoveredValue7 = recoveredValue6;
               int recoveredValue8 = (int)(recoveredValue7);
               int recoveredValue9 = (int)(recoveredValue6);
               looprecoveredValue10: while (true) {
                  if (recoveredValue9 >= arg2) {
                     return;
                  } else {
                     int recoveredValue11 = (arg1 * arg2);
                     int recoveredValue12 = (recoveredValue11 + recoveredValue8);
                     int recoveredValue13 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
                     int recoveredValue14 = (recoveredValue12 - recoveredValue13);
                     byte recoveredValue15 = arg0[recoveredValue14];
                     byte recoveredValue16 = recoveredValue15;
                     int recoveredValue17 = (arg1 - 1);
                     int recoveredValue18 = (recoveredValue17 * arg2);
                     int recoveredValue19 = (recoveredValue18 + recoveredValue8);
                     byte recoveredValue20 = arg0[recoveredValue19];
                     byte recoveredValue21 = recoveredValue20;
                     int recoveredValue22 = (arg1 - 1);
                     int recoveredValue23 = (recoveredValue22 * arg2);
                     int recoveredValue24 = (recoveredValue23 + recoveredValue8);
                     int recoveredValue25 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
                     int recoveredValue26 = (recoveredValue24 - recoveredValue25);
                     byte recoveredValue27 = arg0[recoveredValue26];
                     byte recoveredValue28 = recoveredValue27;
                     int recoveredValue29 = (arg1 * arg2);
                     int recoveredValue30 = (recoveredValue29 + recoveredValue8);
                     int recoveredValue31 = (arg1 * arg2);
                     int recoveredValue32 = (recoveredValue31 + recoveredValue8);
                     byte recoveredValue33 = arg0[recoveredValue32];
                     int recoveredValue34 = (recoveredValue33 & 255);
                     byte recoveredValue35 = com.spire.presentation.packages.sprspea.spr_u253D__u00B6__uFEFF__u2014_((byte)(recoveredValue16), (byte)(recoveredValue21), (byte)(recoveredValue28));
                     int recoveredValue36 = (recoveredValue35 & 255);
                     int recoveredValue37 = (recoveredValue34 + recoveredValue36);
                     byte recoveredValue38 = (byte)(recoveredValue37);
                     int recoveredValue39 = recoveredValue8 + (1);
                     arg0[recoveredValue30] = recoveredValue38;
                     int recoveredValue40 = (int)(recoveredValue39);
                     int recoveredValue41 = (int)(recoveredValue39);
                     recoveredValue8 = recoveredValue40;
                     recoveredValue9 = recoveredValue41;
                     continue looprecoveredValue10;
                  }
               }
            } else {
               int recoveredValue42 = (arg1 * arg2);
               int recoveredValue43 = (recoveredValue42 + recoveredValue1);
               int recoveredValue44 = (arg1 * arg2);
               int recoveredValue45 = (recoveredValue44 + recoveredValue1);
               byte recoveredValue46 = arg0[recoveredValue45];
               int recoveredValue47 = (recoveredValue46 & 255);
               int recoveredValue48 = (arg1 - 1);
               int recoveredValue49 = (recoveredValue48 * arg2);
               int recoveredValue50 = (recoveredValue49 + recoveredValue1);
               byte recoveredValue51 = arg0[recoveredValue50];
               byte recoveredValue52 = com.spire.presentation.packages.sprspea.spr_u253D__u00B6__uFEFF__u2014_((byte)((byte)(0)), (byte)(recoveredValue51), (byte)((byte)(0)));
               int recoveredValue53 = (recoveredValue52 & 255);
               int recoveredValue54 = (recoveredValue47 + recoveredValue53);
               byte recoveredValue55 = (byte)(recoveredValue54);
               int recoveredValue56 = recoveredValue1 + (1);
               arg0[recoveredValue43] = recoveredValue55;
               int recoveredValue57 = (int)(recoveredValue56);
               int recoveredValue58 = (int)(recoveredValue56);
               recoveredValue1 = recoveredValue57;
               recoveredValue2 = recoveredValue58;
               continue looprecoveredValue3;
            }
         }
      } else {
         byte recoveredValue59 = arg0[0];
         int recoveredValue60 = (recoveredValue59 & 255);
         byte recoveredValue61 = com.spire.presentation.packages.sprspea.spr_u253D__u00B6__uFEFF__u2014_((byte)((byte)(0)), (byte)((byte)(0)), (byte)((byte)(0)));
         int recoveredValue62 = (recoveredValue61 & 255);
         int recoveredValue63 = (recoveredValue60 + recoveredValue62);
         byte recoveredValue64 = (byte)(recoveredValue63);
         arg0[0] = recoveredValue64;
         int recoveredValue65 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
         int recoveredValue66 = (1 + recoveredValue65);
         int recoveredValue67 = recoveredValue66;
         int recoveredValue68 = (int)(recoveredValue67);
         int recoveredValue69 = (int)(recoveredValue66);
         looprecoveredValue70: while (true) {
            if (recoveredValue69 >= arg2) {
               return;
            } else {
               int recoveredValue71 = (arg1 * arg2);
               int recoveredValue72 = (recoveredValue71 + recoveredValue68);
               int recoveredValue73 = ((com.spire.presentation.packages.sprbpea)(this)).spr_u201D_;
               int recoveredValue74 = (recoveredValue72 - recoveredValue73);
               byte recoveredValue75 = arg0[recoveredValue74];
               byte recoveredValue76 = recoveredValue75;
               int recoveredValue77 = (arg1 * arg2);
               int recoveredValue78 = (recoveredValue77 + recoveredValue68);
               int recoveredValue79 = (arg1 * arg2);
               int recoveredValue80 = (recoveredValue79 + recoveredValue68);
               byte recoveredValue81 = arg0[recoveredValue80];
               int recoveredValue82 = (recoveredValue81 & 255);
               byte recoveredValue83 = com.spire.presentation.packages.sprspea.spr_u253D__u00B6__uFEFF__u2014_((byte)(recoveredValue76), (byte)((byte)(0)), (byte)((byte)(0)));
               int recoveredValue84 = (recoveredValue83 & 255);
               int recoveredValue85 = (recoveredValue82 + recoveredValue84);
               byte recoveredValue86 = (byte)(recoveredValue85);
               int recoveredValue87 = recoveredValue68 + (1);
               arg0[recoveredValue78] = recoveredValue86;
               int recoveredValue88 = (int)(recoveredValue87);
               int recoveredValue89 = (int)(recoveredValue87);
               recoveredValue68 = recoveredValue88;
               recoveredValue69 = recoveredValue89;
               continue looprecoveredValue70;
            }
         }
      }
   }
}
