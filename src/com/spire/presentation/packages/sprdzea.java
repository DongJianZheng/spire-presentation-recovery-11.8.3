package com.spire.presentation.packages;

import java.util.Iterator;

public class sprdzea extends sprjefa {
   private final int[] spr_u00B6_;
   private final spridfa[] spr_u201C_;
   private int spr_u2018_;
   private final long[][] spr_u2020_;
   private final spridfa[] spr_u2026_;
   private int spr_u203C_;
   private final long[][] spr_u2031_;

   @Override
   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      int i;
      for (int k = i = 0; k < this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2153__u00B6__uFEFF__u2014_/* $VF was: spr⅓¶﻿— */(); k = ++i) {
         int j = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_uFE34__u00B6__uFEFF__u2014_/* $VF was: spr︴¶﻿— */()[i];
         sprgffa sprgffa = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[j];
         Iterator iterator = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2122__u00AE__uFEFF__u2014_/* $VF was: spr™®﻿— */().spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

         while (iterator.hasNext()) {
            spridfa spridfa;
            if (((spridfa = (spridfa)iterator.next()).spr_u2109__u00B6__uFEFF__u2014_/* $VF was: spr℉¶﻿— */() & 255) == 1) {
               if ((spridfa.spr_u00B6__u250D_/* $VF was: spr¶┍ */() & 255) == (sprgffa.spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */() & 255)) {
                  this.spr_u201C_[sprgffa.spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */() & 0xFF] = spridfa;
               }
            } else if ((spridfa.spr_u00B6__u250D_/* $VF was: spr¶┍ */() & 255) == (sprgffa.spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */() & 255)) {
               this.spr_u2026_[sprgffa.spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */() & 0xFF] = spridfa;
            }
         }
      }

      sprsmfa.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00B6_, 0, this.spr_u00B6_.length);
      if (this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2122__u2018__uFEFF__u2014_/* $VF was: spr™‘﻿— */() > 0) {
         this.spr_u203C_ = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2122__u2018__uFEFF__u2014_/* $VF was: spr™‘﻿— */();
      }
   }

   @Override
   public spridfa[] spr_u2522__u00B6__uFEFF__u2014_/* $VF was: spr┢¶﻿— */() {
      sprvrx sprvrx = new sprvrx();
      boolean[] aboolean2 = new boolean[sprnafa.spr_u2022_];
      boolean flag = true;
      boolean[] aboolean = aboolean2;
      aboolean2 = new boolean[sprnafa.spr_u2022_];
      flag = true;
      boolean[] aboolean1 = aboolean2;
      sprbgfa sprbgfa = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */();

      int i;
      for (int j = i = 0; j < sprbgfa.spr_u201C_.length; j = ++i) {
         byte b0 = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[sprbgfa.spr_u201C_[i]]
            .spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */();
         byte b1 = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[sprbgfa.spr_u201C_[i]]
            .spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */();
         if (!aboolean[b0 & 0xFF]) {
            spridfa spridfax = this.spr_u251A__u00A7__uFEFF__u2014_/* $VF was: spr┚§﻿— */(this.spr_u2031_[b0 & 0xFF]);
            spridfax.spr_u2513__u2026__uFEFF__u2014_/* $VF was: spr┓…﻿— */((byte)0);
            spridfax.spr_u2243__u2026__uFEFF__u2014_/* $VF was: spr≃…﻿— */(b0);
            sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spridfax);
            aboolean[b0 & 0xFF] = true;
         }

         if (!aboolean1[b1 & 0xFF]) {
            spridfa spridfa = this.spr_u251A__u00A7__uFEFF__u2014_/* $VF was: spr┚§﻿— */(this.spr_u2020_[b1 & 0xFF]);
            spridfa.spr_u2243__u2026__uFEFF__u2014_/* $VF was: spr≃…﻿— */(b1);
            spridfa.spr_u2513__u2026__uFEFF__u2014_/* $VF was: spr┓…﻿— */((byte)1);
            sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spridfa);
            aboolean1[b1 & 0xFF] = true;
         }
      }

      spridfa[] aspridfa = new spridfa[0];
      boolean flag1 = true;
      return (com.spire.presentation.packages.spridfa[])sprvrx.toArray(aspridfa);
   }

   public void spr_u2555__u00B6__uFEFF__u2014_/* $VF was: spr╕¶﻿— */(short[] ashort, int i, long[] along, long[] along1) {
      int j;
      if ((j = ashort[0] - i) < 0) {
         j = -j;
      }

      int k = 0;

      for (int i2 = j; i2 != 0; j = i2) {
         i2 = j >> 1;
         k++;
      }

      along[k]++;
      int l = 0;

      int i1;
      for (int j1 = i1 = 1; j1 < sprnafa.spr_u2031_; j1 = ++i1) {
         if ((j = ashort[spriffa.spr_u201D_[i1]]) == 0) {
            l++;
         } else {
            for (int k1 = l; k1 > 15; k1 = l) {
               long j2 = along1[240] + 1L;
               l -= 16;
               along1[240] = j2;
            }

            if (j < 0) {
               j = -j;
            }

            k = 1;

            for (int l1 = j; (j = l1 >> 1) != 0; k++) {
               l1 = j;
            }

            along1[(l << 4) + k]++;
            l = 0;
         }
      }

      if (l > 0) {
         along1[0]++;
      }
   }

   @Override
   public void spr_u2527__u00A7__uFEFF__u2014_/* $VF was: spr┧§﻿— */(sprucfa[] asprucfa) {
      int i;
      for (int k = i = 0; k < asprucfa.length; k = i) {
         int j = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_uFE34__u00B6__uFEFF__u2014_/* $VF was: spr︴¶﻿— */()[i];
         this.spr_u2555__u00B6__uFEFF__u2014_/* $VF was: spr╕¶﻿— */(
            asprucfa[i].spr_u2534__u00AE_/* $VF was: spr┴® */(),
            this.spr_u00B6_[j],
            this.spr_u2031_[this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[j].spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */()
               & 0xFF],
            this.spr_u2020_[this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[j].spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */()
               & 0xFF]
         );
         int[] aint = this.spr_u00B6_;
         short short1 = asprucfa[i].spr_u2534__u00AE_/* $VF was: spr┴® */()[0];
         i++;
         aint[j] = short1;
      }
   }

   @Override
   public void spr_u2509__u00A7__uFEFF__u2014_(com.spire.presentation.packages.sprucfa[] arg0) {
      com.spire.presentation.packages.sprpjfa recoveredValue0 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue0)).spr_u2122__u2018__uFEFF__u2014_();
      if (recoveredValue1 == 0) {
         int recoveredValue2 = 0;
         int recoveredValue3 = (int)(recoveredValue2);
         int recoveredValue4 = (int)(0);
         looprecoveredValue5: while (true) {
            com.spire.presentation.packages.sprpjfa recoveredValue6 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
            int recoveredValue7 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue6)).spr_u2153__u00B6__uFEFF__u2014_();
            if (recoveredValue4 >= recoveredValue7) {
               com.spire.presentation.packages.sprpjfa recoveredValue8 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
               int recoveredValue9 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue8)).spr_u2122__u2018__uFEFF__u2014_();
               if (recoveredValue9 == 0) {
                  return;
               } else {
                  int recoveredValue10 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u203C_;
                  if (recoveredValue10 == 0) {
                     com.spire.presentation.packages.sprpjfa recoveredValue11 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                     int recoveredValue12 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue11)).spr_u2122__u2018__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprdzea)(this)).spr_u203C_ = recoveredValue12;
                     int recoveredValue13 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_;
                     int recoveredValue14 = (recoveredValue13 + 1);
                     ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_ = recoveredValue14;
                     int recoveredValue15 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_;
                     int recoveredValue16 = (recoveredValue15 & 7);
                     ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_ = recoveredValue16;
                     return;
                  } else {
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprpjfa recoveredValue17 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.sprbgfa recoveredValue18 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue17)).spr_u257F__u2026__uFEFF__u2014_();
               int[] recoveredValue19 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue18)).spr_uFE34__u00B6__uFEFF__u2014_();
               int recoveredValue20 = recoveredValue19[recoveredValue3];
               int recoveredValue21 = recoveredValue20;
               com.spire.presentation.packages.sprpjfa recoveredValue22 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.sprsafa recoveredValue23 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue22)).spr_u2546__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprgffa[] recoveredValue24 = ((com.spire.presentation.packages.sprsafa)(recoveredValue23)).spr_u2026__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprgffa recoveredValue25 = recoveredValue24[recoveredValue21];
               com.spire.presentation.packages.sprgffa recoveredValue26 = recoveredValue25;
               com.spire.presentation.packages.sprucfa recoveredValue27 = arg0[recoveredValue3];
               short[] recoveredValue28 = ((com.spire.presentation.packages.sprucfa)(recoveredValue27)).spr_u2534__u00AE_();
               int[] recoveredValue29 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u00B6_;
               byte recoveredValue30 = ((com.spire.presentation.packages.sprgffa)(recoveredValue26)).spr_u2539__u2018_();
               int recoveredValue31 = (recoveredValue30 & 255);
               int recoveredValue32 = recoveredValue29[recoveredValue31];
               com.spire.presentation.packages.spridfa[] recoveredValue33 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2026_;
               byte recoveredValue34 = ((com.spire.presentation.packages.sprgffa)(recoveredValue26)).spr_u224C__u2026__uFEFF__u2014_();
               int recoveredValue35 = (recoveredValue34 & 255);
               com.spire.presentation.packages.spridfa recoveredValue36 = recoveredValue33[recoveredValue35];
               com.spire.presentation.packages.spridfa[] recoveredValue37 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u201C_;
               byte recoveredValue38 = ((com.spire.presentation.packages.sprgffa)(recoveredValue26)).spr_u251B__u2026__uFEFF__u2014_();
               int recoveredValue39 = (recoveredValue38 & 255);
               com.spire.presentation.packages.spridfa recoveredValue40 = recoveredValue37[recoveredValue39];
               this.spr_u253C__u00B6__uFEFF__u2014_((short[])(recoveredValue28), (int)(recoveredValue32), (com.spire.presentation.packages.spridfa)(recoveredValue36), (com.spire.presentation.packages.spridfa)(recoveredValue40));
               int[] recoveredValue41 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u00B6_;
               byte recoveredValue42 = ((com.spire.presentation.packages.sprgffa)(recoveredValue26)).spr_u2539__u2018_();
               int recoveredValue43 = (recoveredValue42 & 255);
               com.spire.presentation.packages.sprucfa recoveredValue44 = arg0[recoveredValue3];
               short[] recoveredValue45 = ((com.spire.presentation.packages.sprucfa)(recoveredValue44)).spr_u2534__u00AE_();
               short recoveredValue46 = recoveredValue45[0];
               int recoveredValue47 = recoveredValue3 + (1);
               recoveredValue41[recoveredValue43] = recoveredValue46;
               int recoveredValue48 = (int)(recoveredValue47);
               int recoveredValue49 = (int)(recoveredValue47);
               recoveredValue3 = recoveredValue48;
               recoveredValue4 = recoveredValue49;
               continue looprecoveredValue5;
            }
         }
      } else {
         int recoveredValue50 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u203C_;
         if (recoveredValue50 != 0) {
            int recoveredValue51 = 0;
            int recoveredValue52 = (int)(recoveredValue51);
            int recoveredValue53 = (int)(0);
            looprecoveredValue54: while (true) {
               com.spire.presentation.packages.sprpjfa recoveredValue55 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
               int recoveredValue56 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue55)).spr_u2153__u00B6__uFEFF__u2014_();
               if (recoveredValue53 >= recoveredValue56) {
                  com.spire.presentation.packages.sprpjfa recoveredValue57 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                  int recoveredValue58 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue57)).spr_u2122__u2018__uFEFF__u2014_();
                  if (recoveredValue58 == 0) {
                     return;
                  } else {
                     int recoveredValue59 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u203C_;
                     if (recoveredValue59 == 0) {
                        com.spire.presentation.packages.sprpjfa recoveredValue60 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                        int recoveredValue61 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue60)).spr_u2122__u2018__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprdzea)(this)).spr_u203C_ = recoveredValue61;
                        int recoveredValue62 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_;
                        int recoveredValue63 = (recoveredValue62 + 1);
                        ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_ = recoveredValue63;
                        int recoveredValue64 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_;
                        int recoveredValue65 = (recoveredValue64 & 7);
                        ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_ = recoveredValue65;
                        return;
                     } else {
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprpjfa recoveredValue66 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                  com.spire.presentation.packages.sprbgfa recoveredValue67 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue66)).spr_u257F__u2026__uFEFF__u2014_();
                  int[] recoveredValue68 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue67)).spr_uFE34__u00B6__uFEFF__u2014_();
                  int recoveredValue69 = recoveredValue68[recoveredValue52];
                  int recoveredValue70 = recoveredValue69;
                  com.spire.presentation.packages.sprpjfa recoveredValue71 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                  com.spire.presentation.packages.sprsafa recoveredValue72 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue71)).spr_u2546__u2026__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgffa[] recoveredValue73 = ((com.spire.presentation.packages.sprsafa)(recoveredValue72)).spr_u2026__u2026__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgffa recoveredValue74 = recoveredValue73[recoveredValue70];
                  com.spire.presentation.packages.sprgffa recoveredValue75 = recoveredValue74;
                  com.spire.presentation.packages.sprucfa recoveredValue76 = arg0[recoveredValue52];
                  short[] recoveredValue77 = ((com.spire.presentation.packages.sprucfa)(recoveredValue76)).spr_u2534__u00AE_();
                  int[] recoveredValue78 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u00B6_;
                  byte recoveredValue79 = ((com.spire.presentation.packages.sprgffa)(recoveredValue75)).spr_u2539__u2018_();
                  int recoveredValue80 = (recoveredValue79 & 255);
                  int recoveredValue81 = recoveredValue78[recoveredValue80];
                  com.spire.presentation.packages.spridfa[] recoveredValue82 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2026_;
                  byte recoveredValue83 = ((com.spire.presentation.packages.sprgffa)(recoveredValue75)).spr_u224C__u2026__uFEFF__u2014_();
                  int recoveredValue84 = (recoveredValue83 & 255);
                  com.spire.presentation.packages.spridfa recoveredValue85 = recoveredValue82[recoveredValue84];
                  com.spire.presentation.packages.spridfa[] recoveredValue86 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u201C_;
                  byte recoveredValue87 = ((com.spire.presentation.packages.sprgffa)(recoveredValue75)).spr_u251B__u2026__uFEFF__u2014_();
                  int recoveredValue88 = (recoveredValue87 & 255);
                  com.spire.presentation.packages.spridfa recoveredValue89 = recoveredValue86[recoveredValue88];
                  this.spr_u253C__u00B6__uFEFF__u2014_((short[])(recoveredValue77), (int)(recoveredValue81), (com.spire.presentation.packages.spridfa)(recoveredValue85), (com.spire.presentation.packages.spridfa)(recoveredValue89));
                  int[] recoveredValue90 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u00B6_;
                  byte recoveredValue91 = ((com.spire.presentation.packages.sprgffa)(recoveredValue75)).spr_u2539__u2018_();
                  int recoveredValue92 = (recoveredValue91 & 255);
                  com.spire.presentation.packages.sprucfa recoveredValue93 = arg0[recoveredValue52];
                  short[] recoveredValue94 = ((com.spire.presentation.packages.sprucfa)(recoveredValue93)).spr_u2534__u00AE_();
                  short recoveredValue95 = recoveredValue94[0];
                  int recoveredValue96 = recoveredValue52 + (1);
                  recoveredValue90[recoveredValue92] = recoveredValue95;
                  int recoveredValue97 = (int)(recoveredValue96);
                  int recoveredValue98 = (int)(recoveredValue96);
                  recoveredValue52 = recoveredValue97;
                  recoveredValue53 = recoveredValue98;
                  continue looprecoveredValue54;
               }
            }
         } else {
            int recoveredValue99 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_;
            this.spr_u2521__u00B6__uFEFF__u2014_((int)(recoveredValue99));
            int recoveredValue100 = 0;
            int recoveredValue101 = (int)(recoveredValue100);
            int recoveredValue102 = (int)(0);
            looprecoveredValue103: while (true) {
               com.spire.presentation.packages.sprpjfa recoveredValue104 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
               int recoveredValue105 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue104)).spr_u2153__u00B6__uFEFF__u2014_();
               if (recoveredValue102 >= recoveredValue105) {
                  com.spire.presentation.packages.sprpjfa recoveredValue106 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                  int recoveredValue107 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue106)).spr_u2122__u2018__uFEFF__u2014_();
                  if (recoveredValue107 == 0) {
                     return;
                  } else {
                     int recoveredValue108 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u203C_;
                     if (recoveredValue108 == 0) {
                        com.spire.presentation.packages.sprpjfa recoveredValue109 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                        int recoveredValue110 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue109)).spr_u2122__u2018__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprdzea)(this)).spr_u203C_ = recoveredValue110;
                        int recoveredValue111 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_;
                        int recoveredValue112 = (recoveredValue111 + 1);
                        ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_ = recoveredValue112;
                        int recoveredValue113 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_;
                        int recoveredValue114 = (recoveredValue113 & 7);
                        ((com.spire.presentation.packages.sprdzea)(this)).spr_u2018_ = recoveredValue114;
                        return;
                     } else {
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprpjfa recoveredValue115 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                  com.spire.presentation.packages.sprbgfa recoveredValue116 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue115)).spr_u257F__u2026__uFEFF__u2014_();
                  int[] recoveredValue117 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue116)).spr_uFE34__u00B6__uFEFF__u2014_();
                  int recoveredValue118 = recoveredValue117[recoveredValue101];
                  int recoveredValue119 = recoveredValue118;
                  com.spire.presentation.packages.sprpjfa recoveredValue120 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                  com.spire.presentation.packages.sprsafa recoveredValue121 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue120)).spr_u2546__u2026__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgffa[] recoveredValue122 = ((com.spire.presentation.packages.sprsafa)(recoveredValue121)).spr_u2026__u2026__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgffa recoveredValue123 = recoveredValue122[recoveredValue119];
                  com.spire.presentation.packages.sprgffa recoveredValue124 = recoveredValue123;
                  com.spire.presentation.packages.sprucfa recoveredValue125 = arg0[recoveredValue101];
                  short[] recoveredValue126 = ((com.spire.presentation.packages.sprucfa)(recoveredValue125)).spr_u2534__u00AE_();
                  int[] recoveredValue127 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u00B6_;
                  byte recoveredValue128 = ((com.spire.presentation.packages.sprgffa)(recoveredValue124)).spr_u2539__u2018_();
                  int recoveredValue129 = (recoveredValue128 & 255);
                  int recoveredValue130 = recoveredValue127[recoveredValue129];
                  com.spire.presentation.packages.spridfa[] recoveredValue131 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2026_;
                  byte recoveredValue132 = ((com.spire.presentation.packages.sprgffa)(recoveredValue124)).spr_u224C__u2026__uFEFF__u2014_();
                  int recoveredValue133 = (recoveredValue132 & 255);
                  com.spire.presentation.packages.spridfa recoveredValue134 = recoveredValue131[recoveredValue133];
                  com.spire.presentation.packages.spridfa[] recoveredValue135 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u201C_;
                  byte recoveredValue136 = ((com.spire.presentation.packages.sprgffa)(recoveredValue124)).spr_u251B__u2026__uFEFF__u2014_();
                  int recoveredValue137 = (recoveredValue136 & 255);
                  com.spire.presentation.packages.spridfa recoveredValue138 = recoveredValue135[recoveredValue137];
                  this.spr_u253C__u00B6__uFEFF__u2014_((short[])(recoveredValue126), (int)(recoveredValue130), (com.spire.presentation.packages.spridfa)(recoveredValue134), (com.spire.presentation.packages.spridfa)(recoveredValue138));
                  int[] recoveredValue139 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u00B6_;
                  byte recoveredValue140 = ((com.spire.presentation.packages.sprgffa)(recoveredValue124)).spr_u2539__u2018_();
                  int recoveredValue141 = (recoveredValue140 & 255);
                  com.spire.presentation.packages.sprucfa recoveredValue142 = arg0[recoveredValue101];
                  short[] recoveredValue143 = ((com.spire.presentation.packages.sprucfa)(recoveredValue142)).spr_u2534__u00AE_();
                  short recoveredValue144 = recoveredValue143[0];
                  int recoveredValue145 = recoveredValue101 + (1);
                  recoveredValue139[recoveredValue141] = recoveredValue144;
                  int recoveredValue146 = (int)(recoveredValue145);
                  int recoveredValue147 = (int)(recoveredValue145);
                  recoveredValue101 = recoveredValue146;
                  recoveredValue102 = recoveredValue147;
                  continue looprecoveredValue103;
               }
            }
         }
      }
   }

   public void spr_u2023__u00B6__uFEFF__u2014_/* $VF was: spr‣¶﻿— */(sprucfa[] asprucfa) {
      int i;
      for (int k = i = 0; k < this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2153__u00B6__uFEFF__u2014_/* $VF was: spr⅓¶﻿— */(); k = i) {
         int j = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_uFE34__u00B6__uFEFF__u2014_/* $VF was: spr︴¶﻿— */()[i];
         sprgffa sprgffa = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[j];
         this.spr_u2555__u00B6__uFEFF__u2014_/* $VF was: spr╕¶﻿— */(
            asprucfa[i].spr_u2534__u00AE_/* $VF was: spr┴® */(),
            this.spr_u00B6_[j],
            this.spr_u2031_[sprgffa.spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */() & 0xFF],
            this.spr_u2020_[sprgffa.spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */() & 0xFF]
         );
         int[] aint = this.spr_u00B6_;
         short short1 = asprucfa[i].spr_u2534__u00AE_/* $VF was: spr┴® */()[0];
         i++;
         aint[j] = short1;
      }
   }

   @Override
   public void spr_u2536__u00B6__uFEFF__u2014_/* $VF was: spr┶¶﻿— */() {
      sprbgfa sprbgfa = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */();

      int i;
      for (int l = i = 0; l < sprbgfa.spr_u201C_.length; l = i) {
         if (this.spr_u2031_[this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[sprbgfa.spr_u201C_[i]]
                  .spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */()
               & 0xFF]
            == null) {
            long[][] along = this.spr_u2031_;
            int i1 = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[sprbgfa.spr_u201C_[i]]
                  .spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */()
               & 255;
            long[] along3 = new long[257];
            boolean flag1 = true;
            along[i1] = along3;
         }

         if (this.spr_u2020_[this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[sprbgfa.spr_u201C_[i]]
                  .spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */()
               & 0xFF]
            == null) {
            long[][] along1 = this.spr_u2020_;
            int j = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[sprbgfa.spr_u201C_[i]]
                  .spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */()
               & 255;
            long[] along2 = new long[257];
            boolean flag = true;
            along1[j] = along2;
         }

         int k = sprbgfa.spr_u201C_[i];
         i++;
         this.spr_u00B6_[k] = 0;
      }
   }

   @Override
   public void spr_u25A1__u00A7__uFEFF__u2014_/* $VF was: spr□§﻿— */() {
      this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2584__u00B6__uFEFF__u2014_/* $VF was: spr▄¶﻿— */().spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public sprdzea(sprpjfa sprpjfa) {
      super(sprpjfa);
      int[] aint = new int[sprnafa.spr_u2026_];
      boolean flag1 = true;
      this.spr_u00B6_ = aint;
      long[][] along = new long[sprnafa.spr_u2022_][];
      boolean flag = true;
      this.spr_u2020_ = along;
      spridfa[] aspridfa = new spridfa[sprnafa.spr_u2022_];
      flag = true;
      this.spr_u201C_ = aspridfa;
      along = new long[sprnafa.spr_u2022_][];
      flag = true;
      this.spr_u2031_ = along;
      spridfa[] aspridfa1 = new spridfa[sprnafa.spr_u2022_];
      flag = true;
      this.spr_u2026_ = aspridfa1;
   }

   private void spr_u2521__u00B6__uFEFF__u2014_(int arg0) {
      com.spire.presentation.packages.sprpjfa recoveredValue0 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
      com.spire.presentation.packages.sprsjfa recoveredValue1 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue0)).spr_u2584__u00B6__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprsjfa)(recoveredValue1)).spr_u222D__u00AE_();
      com.spire.presentation.packages.sprpjfa recoveredValue3 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
      com.spire.presentation.packages.sprsjfa recoveredValue4 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue3)).spr_u2584__u00B6__uFEFF__u2014_();
      int recoveredValue5 = (208 + arg0);
      byte recoveredValue6 = (byte)(recoveredValue5);
      ((com.spire.presentation.packages.sprsjfa)(recoveredValue4)).spr_u201C__u00B6__uFEFF__u2014_((byte)(recoveredValue6));
      int[] recoveredValue8 = this.spr_u00B6_;
      int[] recoveredValue9 = this.spr_u00B6_;
      int recoveredValue10 = recoveredValue9.length;
      com.spire.presentation.packages.sprsmfa.spr_u2532__u201D__uFEFF__u2014_((int[])(recoveredValue8), (int)(0), (int)(recoveredValue10));
      return;
   }

   private void spr_u253C__u00B6__uFEFF__u2014_(short[] arg0, int arg1, com.spire.presentation.packages.spridfa arg2, com.spire.presentation.packages.spridfa arg3) {
      short recoveredValue0 = arg0[0];
      int recoveredValue1 = (recoveredValue0 - arg1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1;
      int recoveredValue10;
      int recoveredValue11;
      joinrecoveredValue4: {
if (recoveredValue2 >= 0) {
         recoveredValue10 = (int)(recoveredValue2);
recoveredValue11 = (int)(recoveredValue3);
         break joinrecoveredValue4;
      } else {
         int recoveredValue6 = recoveredValue3 + (-1);
         int recoveredValue7 = -(recoveredValue2);
         int recoveredValue8 = recoveredValue7;
         recoveredValue10 = (int)(recoveredValue8);
recoveredValue11 = (int)(recoveredValue6);
         break joinrecoveredValue4;
      }
      }
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue10);
      int recoveredValue14 = (int)(recoveredValue12);
      int recoveredValue15 = (int)(recoveredValue10);
      looprecoveredValue16: while (true) {
         if (recoveredValue15 == 0) {
            int recoveredValue17 = com.spire.presentation.packages.sprjefa.spr_u201D_;
            int recoveredValue18 = (recoveredValue17 + 1);
            if (!(recoveredValue14 <= recoveredValue18)) {
               com.spire.presentation.packages.sprcqq recoveredValue22 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprqtca.spr_u2156__u201C_((java.lang.String)(("\u001cd:%\u001aF\n%=j;c"))))));
               throw recoveredValue22;
            }
            com.spire.presentation.packages.sprpjfa recoveredValue23 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
            com.spire.presentation.packages.sprsjfa recoveredValue24 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue23)).spr_u2584__u00B6__uFEFF__u2014_();
            int[] recoveredValue25 = ((com.spire.presentation.packages.spridfa)(arg2)).spr_u00AE__u2026__uFEFF__u2014_();
            int recoveredValue26 = recoveredValue25[recoveredValue14];
            int[] recoveredValue27 = ((com.spire.presentation.packages.spridfa)(arg2)).spr_u232E__u2026__uFEFF__u2014_();
            int recoveredValue28 = recoveredValue27[recoveredValue14];
            ((com.spire.presentation.packages.sprsjfa)(recoveredValue24)).spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue26), (int)(recoveredValue28));
            joinrecoveredValue29: {
      if (recoveredValue14 == 0) {
               
               break joinrecoveredValue29;
            } else {
               com.spire.presentation.packages.sprpjfa recoveredValue31 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.sprsjfa recoveredValue32 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue31)).spr_u2584__u00B6__uFEFF__u2014_();
               ((com.spire.presentation.packages.sprsjfa)(recoveredValue32)).spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue11), (int)(recoveredValue14));
               
               break joinrecoveredValue29;
            }
            }
            int recoveredValue34 = 0;
            int recoveredValue35 = 1;
            int recoveredValue36 = (int)(recoveredValue13);
            int recoveredValue37 = (int)(recoveredValue11);
            int recoveredValue38 = (int)(recoveredValue14);
            int recoveredValue39 = (int)(recoveredValue34);
            int recoveredValue40 = (int)(recoveredValue35);
            int recoveredValue41 = (int)(1);
            looprecoveredValue42: while (true) {
               int recoveredValue43 = com.spire.presentation.packages.sprnafa.spr_u2031_;
               if (recoveredValue41 >= recoveredValue43) {
                  joinrecoveredValue44: {
            if (recoveredValue39 <= 0) {
                     
                     break joinrecoveredValue44;
                  } else {
                     com.spire.presentation.packages.sprpjfa recoveredValue46 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                     com.spire.presentation.packages.sprsjfa recoveredValue47 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue46)).spr_u2584__u00B6__uFEFF__u2014_();
                     int[] recoveredValue48 = ((com.spire.presentation.packages.spridfa)(arg3)).spr_u00AE__u2026__uFEFF__u2014_();
                     int recoveredValue49 = recoveredValue48[0];
                     int[] recoveredValue50 = ((com.spire.presentation.packages.spridfa)(arg3)).spr_u232E__u2026__uFEFF__u2014_();
                     int recoveredValue51 = recoveredValue50[0];
                     ((com.spire.presentation.packages.sprsjfa)(recoveredValue47)).spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue49), (int)(recoveredValue51));
                     
                     break joinrecoveredValue44;
                  }
                  }
                  return;
               } else {
                  int[] recoveredValue53 = com.spire.presentation.packages.spriffa.spr_u201D_;
                  int recoveredValue54 = recoveredValue53[recoveredValue40];
                  short recoveredValue55 = arg0[recoveredValue54];
                  short recoveredValue56 = recoveredValue55;
                  if (recoveredValue55 != 0) {
                     int recoveredValue57 = (int)(recoveredValue39);
                     int recoveredValue58 = (int)(recoveredValue39);
                     looprecoveredValue59: while (true) {
                        if (recoveredValue58 <= 15) {
                           short recoveredValue60 = recoveredValue56;
                           int recoveredValue67;
                           int recoveredValue68;
                           joinrecoveredValue61: {
                     if (recoveredValue56 >= 0) {
                              recoveredValue67 = (int)(recoveredValue56);
                     recoveredValue68 = (int)(recoveredValue60);
                              break joinrecoveredValue61;
                           } else {
                              int recoveredValue63 = recoveredValue60 + (-1);
                              int recoveredValue64 = -(recoveredValue56);
                              int recoveredValue65 = recoveredValue64;
                              recoveredValue67 = (int)(recoveredValue65);
                     recoveredValue68 = (int)(recoveredValue63);
                              break joinrecoveredValue61;
                           }
                           }
                           int recoveredValue69 = 1;
                           int recoveredValue70 = (int)(recoveredValue67);
                           int recoveredValue71 = (int)(recoveredValue69);
                           int recoveredValue72 = (int)(recoveredValue67);
                           looprecoveredValue73: while (true) {
                              int recoveredValue74 = (recoveredValue72 >> 1);
                              int recoveredValue75 = recoveredValue74;
                              if (recoveredValue74 == 0) {
                                 int recoveredValue76 = com.spire.presentation.packages.sprjefa.spr_u201D_;
                                 if (!(recoveredValue71 <= recoveredValue76)) {
                                    com.spire.presentation.packages.sprcqq recoveredValue80 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprobi.spr_u2156__u201C_((java.lang.String)(("26\u0014w\u00144\u0004w\u00138\u00151"))))));
                                    throw recoveredValue80;
                                 }
                                 int recoveredValue81 = (recoveredValue57 << 4);
                                 int recoveredValue82 = (recoveredValue81 + recoveredValue71);
                                 int recoveredValue83 = recoveredValue82;
                                 com.spire.presentation.packages.sprpjfa recoveredValue84 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprsjfa recoveredValue85 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue84)).spr_u2584__u00B6__uFEFF__u2014_();
                                 int[] recoveredValue86 = ((com.spire.presentation.packages.spridfa)(arg3)).spr_u00AE__u2026__uFEFF__u2014_();
                                 int recoveredValue87 = recoveredValue86[recoveredValue83];
                                 int[] recoveredValue88 = ((com.spire.presentation.packages.spridfa)(arg3)).spr_u232E__u2026__uFEFF__u2014_();
                                 int recoveredValue89 = recoveredValue88[recoveredValue83];
                                 ((com.spire.presentation.packages.sprsjfa)(recoveredValue85)).spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue87), (int)(recoveredValue89));
                                 com.spire.presentation.packages.sprpjfa recoveredValue90 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprsjfa recoveredValue91 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue90)).spr_u2584__u00B6__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprsjfa)(recoveredValue91)).spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue68), (int)(recoveredValue71));
                                 int recoveredValue92 = 0;
                                 int recoveredValue93 = recoveredValue40 + (1);
                                 int recoveredValue94 = (int)(recoveredValue75);
                                 int recoveredValue95 = (int)(recoveredValue68);
                                 int recoveredValue96 = (int)(recoveredValue71);
                                 int recoveredValue97 = (int)(recoveredValue92);
                                 int recoveredValue98 = (int)(recoveredValue93);
                                 int recoveredValue99 = (int)(recoveredValue93);
                                 recoveredValue36 = recoveredValue94;
                                 recoveredValue37 = recoveredValue95;
                                 recoveredValue38 = recoveredValue96;
                                 recoveredValue39 = recoveredValue97;
                                 recoveredValue40 = recoveredValue98;
                                 recoveredValue41 = recoveredValue99;
                                 continue looprecoveredValue42;
                              } else {
                                 int recoveredValue100 = recoveredValue71 + (1);
                                 int recoveredValue101 = (int)(recoveredValue75);
                                 int recoveredValue102 = (int)(recoveredValue100);
                                 int recoveredValue103 = (int)(recoveredValue75);
                                 recoveredValue70 = recoveredValue101;
                                 recoveredValue71 = recoveredValue102;
                                 recoveredValue72 = recoveredValue103;
                                 continue looprecoveredValue73;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprpjfa recoveredValue104 = ((com.spire.presentation.packages.sprdzea)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                           com.spire.presentation.packages.sprsjfa recoveredValue105 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue104)).spr_u2584__u00B6__uFEFF__u2014_();
                           int[] recoveredValue106 = ((com.spire.presentation.packages.spridfa)(arg3)).spr_u00AE__u2026__uFEFF__u2014_();
                           int recoveredValue107 = recoveredValue106[240];
                           int[] recoveredValue108 = ((com.spire.presentation.packages.spridfa)(arg3)).spr_u232E__u2026__uFEFF__u2014_();
                           int recoveredValue109 = recoveredValue57 + (-16);
                           int recoveredValue110 = recoveredValue108[240];
                           ((com.spire.presentation.packages.sprsjfa)(recoveredValue105)).spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue107), (int)(recoveredValue110));
                           int recoveredValue111 = (int)(recoveredValue109);
                           int recoveredValue112 = (int)(recoveredValue109);
                           recoveredValue57 = recoveredValue111;
                           recoveredValue58 = recoveredValue112;
                           continue looprecoveredValue59;
                        }
                     }
                  } else {
                     int recoveredValue113 = recoveredValue39 + (1);
                     int recoveredValue114 = recoveredValue40 + (1);
                     int recoveredValue115 = (int)(recoveredValue56);
                     int recoveredValue116 = (int)(recoveredValue37);
                     int recoveredValue117 = (int)(recoveredValue38);
                     int recoveredValue118 = (int)(recoveredValue113);
                     int recoveredValue119 = (int)(recoveredValue114);
                     int recoveredValue120 = (int)(recoveredValue114);
                     recoveredValue36 = recoveredValue115;
                     recoveredValue37 = recoveredValue116;
                     recoveredValue38 = recoveredValue117;
                     recoveredValue39 = recoveredValue118;
                     recoveredValue40 = recoveredValue119;
                     recoveredValue41 = recoveredValue120;
                     continue looprecoveredValue42;
                  }
               }
            }
         } else {
            int recoveredValue121 = (recoveredValue13 >> 1);
            int recoveredValue122 = recoveredValue14 + (1);
            int recoveredValue123 = recoveredValue121;
            int recoveredValue124 = (int)(recoveredValue123);
            int recoveredValue125 = (int)(recoveredValue122);
            int recoveredValue126 = (int)(recoveredValue121);
            recoveredValue13 = recoveredValue124;
            recoveredValue14 = recoveredValue125;
            recoveredValue15 = recoveredValue126;
            continue looprecoveredValue16;
         }
      }
   }
}
