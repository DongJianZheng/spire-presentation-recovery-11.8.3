package com.spire.presentation.packages;

@sprtea
public class sprrep {
   private sprzto spr_u2020_;
   private static final int spr_u2026_ = 65536;
   private sprdkp spr_u203C_;
   private sprrpp spr_u201D_ = new sprrpp();
   private sprdkp[] spr_u2031_;

   @sprtea
   public sprrep(int i, sprzto sprzto) {
      this.spr_u2020_ = sprzto;
      int j;
      sprdkp[] asprdkp = new sprdkp[j = 2 * i];
      boolean flag = true;
      this.spr_u2031_ = asprdkp;

      int k;
      for (int i1 = k = 1; i1 < j; i1 = k) {
         sprdkp sprdkpx = new sprdkp();
         sprdkpx.spr_u2031_ = k;
         this.spr_u2031_[k++] = sprdkpx;
      }

      for (int l = k = 1; l < j; l = ++k) {
         sprdkp sprdkp = this.spr_u2031_[k];
         if (k > 1) {
            sprdkp.spr_u2018_ = this.spr_u2031_[k / 2];
         }

         if (k < i) {
            sprdkp.spr_u2020_ = this.spr_u2031_[2 * k];
            sprdkp.spr_u2026_ = this.spr_u2031_[2 * k + 1];
         }

         if (k >= i) {
            sprdkp.spr_u203C_ = k - i;
            sprdkp.spr_u201D_ = 1L;
            this.spr_u201D_.spr_u222B__u2514_/* $VF was: spr∫└ */(sprdkp.spr_u203C_, sprdkp);
         }
      }

      this.spr_u203C_ = this.spr_u2031_[1];
      this.spr_u203C_.spr_u258A__u2526_/* $VF was: spr▊┦ */();
   }

   @sprtea
   public void spr_u257F__u2526_(int arg0) {
      this.spr_u2326__u2526_((int)(arg0));
      ((com.spire.presentation.packages.sprrep)(this)).spr_u00AC__u2526_((int)(arg0));
      return;
   }

   @sprtea
   public int spr_u215F__u251E_() {
      int recoveredValue0 = this.spr_u257F__u2508_();
      int recoveredValue1 = recoveredValue0;
      ((com.spire.presentation.packages.sprrep)(this)).spr_u00AC__u2526_((int)(recoveredValue0));
      return (int)(recoveredValue1);
   }

   @sprtea
   public int spr_u2242__u2526_/* $VF was: spr≂┦ */(int i) {
      sprdkp sprdkpx = (sprdkp)this.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(i);
      int j = 0;

      for (sprdkp sprdkpx__local66_19 = sprdkpx; sprdkpx__local66_19 != this.spr_u203C_; sprdkpx__local66_19 = sprdkpx__local66_19.spr_u2018_) {
         sprdkpx__local66_19 = sprdkpx__local66_19.spr_u2018_;
         j++;
      }

      return j * 65536;
   }

   @sprtea
   public void spr_u00AC__u2526_/* $VF was: spr¬┦ */(int i) {
      sprdkp sprdkpx;
      sprdkp sprdkpx__local77_14 = sprdkpx = (sprdkp)this.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(i);

      while (true) {
         sprdkpx__local77_14.spr_u201D_++;
         if (sprdkpx__local77_14 == this.spr_u203C_) {
            return;
         }

         if (this.spr_u2031_[sprdkpx__local77_14.spr_u2031_ - 1].spr_u201D_ != sprdkpx__local77_14.spr_u201D_ - 1L) {
            sprdkpx__local77_14 = sprdkpx__local77_14;
         } else {
            sprrep sprrep = this;

            int j;
            for (j = sprdkpx__local77_14.spr_u2031_ - 1; sprrep.spr_u2031_[j - 1].spr_u201D_ < sprdkpx__local77_14.spr_u201D_; sprrep = this) {
               j--;
            }

            sprdkpx__local77_14 = sprdkpx__local77_14;
            this.spr_u2531__u251E_/* $VF was: spr┱┞ */(sprdkpx__local77_14.spr_u2031_, j);
         }

         sprdkpx__local77_14 = sprdkpx__local77_14 = sprdkpx__local77_14.spr_u2018_;
      }
   }

   private void spr_u2531__u251E_(int arg0, int arg1) {
      com.spire.presentation.packages.sprdkp[] recoveredValue0 = ((com.spire.presentation.packages.sprrep)(this)).spr_u2031_;
      com.spire.presentation.packages.sprdkp recoveredValue1 = recoveredValue0[arg0];
      com.spire.presentation.packages.sprdkp recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprdkp[] recoveredValue3 = ((com.spire.presentation.packages.sprrep)(this)).spr_u2031_;
      com.spire.presentation.packages.sprdkp recoveredValue4 = recoveredValue3[arg1];
      com.spire.presentation.packages.sprdkp recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprdkp[] recoveredValue6 = ((com.spire.presentation.packages.sprrep)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue6))[arg0] = recoveredValue5;
      com.spire.presentation.packages.sprdkp[] recoveredValue7 = ((com.spire.presentation.packages.sprrep)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue7))[arg1] = recoveredValue2;
      com.spire.presentation.packages.sprdkp[] recoveredValue8 = ((com.spire.presentation.packages.sprrep)(this)).spr_u2031_;
      com.spire.presentation.packages.sprdkp recoveredValue9 = recoveredValue8[arg0];
      ((com.spire.presentation.packages.sprdkp)(recoveredValue9)).spr_u2031_ = arg0;
      com.spire.presentation.packages.sprdkp[] recoveredValue10 = ((com.spire.presentation.packages.sprrep)(this)).spr_u2031_;
      com.spire.presentation.packages.sprdkp recoveredValue11 = recoveredValue10[arg1];
      ((com.spire.presentation.packages.sprdkp)(recoveredValue11)).spr_u2031_ = arg1;
      com.spire.presentation.packages.sprrep.spr_u2518__u2526_((com.spire.presentation.packages.sprdkp)(recoveredValue2), (com.spire.presentation.packages.sprdkp)(recoveredValue5));
      return;
   }

   private static void spr_u2518__u2526_(com.spire.presentation.packages.sprdkp arg0, com.spire.presentation.packages.sprdkp arg1) {
      com.spire.presentation.packages.sprdkp recoveredValue0 = ((com.spire.presentation.packages.sprdkp)(arg0)).spr_u2018_;
      com.spire.presentation.packages.sprdkp recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprdkp recoveredValue2 = ((com.spire.presentation.packages.sprdkp)(arg1)).spr_u2018_;
      com.spire.presentation.packages.sprdkp recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprdkp recoveredValue4 = ((com.spire.presentation.packages.sprdkp)(recoveredValue1)).spr_u2020_;
      if (((java.lang.Object)(recoveredValue4)) != ((java.lang.Object)(arg0))) {
         ((com.spire.presentation.packages.sprdkp)(recoveredValue1)).spr_u25CD__u2526_((com.spire.presentation.packages.sprdkp)(arg1));
         com.spire.presentation.packages.sprdkp recoveredValue5 = ((com.spire.presentation.packages.sprdkp)(recoveredValue3)).spr_u2020_;
         if (((java.lang.Object)(recoveredValue5)) != ((java.lang.Object)(arg1))) {
            ((com.spire.presentation.packages.sprdkp)(recoveredValue3)).spr_u25CD__u2526_((com.spire.presentation.packages.sprdkp)(arg0));
            return;
         } else {
            ((com.spire.presentation.packages.sprdkp)(recoveredValue3)).spr_u3181__u2526_((com.spire.presentation.packages.sprdkp)(arg0));
            return;
         }
      } else {
         ((com.spire.presentation.packages.sprdkp)(recoveredValue1)).spr_u3181__u2526_((com.spire.presentation.packages.sprdkp)(arg1));
         com.spire.presentation.packages.sprdkp recoveredValue6 = ((com.spire.presentation.packages.sprdkp)(recoveredValue3)).spr_u2020_;
         if (((java.lang.Object)(recoveredValue6)) != ((java.lang.Object)(arg1))) {
            ((com.spire.presentation.packages.sprdkp)(recoveredValue3)).spr_u25CD__u2526_((com.spire.presentation.packages.sprdkp)(arg0));
            return;
         } else {
            ((com.spire.presentation.packages.sprdkp)(recoveredValue3)).spr_u3181__u2526_((com.spire.presentation.packages.sprdkp)(arg0));
            return;
         }
      }
   }

   private void spr_u2326__u2526_(int arg0) {
      com.spire.presentation.packages.sprrpp recoveredValue0 = ((com.spire.presentation.packages.sprrep)(this)).spr_u201D_;
      java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.sprrpp)(recoveredValue0)).spr_u2534_((int)(arg0));
      com.spire.presentation.packages.sprdkp recoveredValue2 = (com.spire.presentation.packages.sprdkp)(recoveredValue1);
      com.spire.presentation.packages.sprdkp recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = 1;
      int recoveredValue6 = 0;
      com.spire.presentation.packages.sprdkp recoveredValue7 = (com.spire.presentation.packages.sprdkp)(recoveredValue3);
      int recoveredValue8 = (int)(recoveredValue4);
      int recoveredValue9 = (int)(recoveredValue5);
      int recoveredValue10 = (int)(recoveredValue6);
      com.spire.presentation.packages.sprdkp recoveredValue11 = (com.spire.presentation.packages.sprdkp)(recoveredValue3);
      looprecoveredValue12: while (true) {
         com.spire.presentation.packages.sprdkp recoveredValue13 = ((com.spire.presentation.packages.sprrep)(this)).spr_u203C_;
         if (((java.lang.Object)(recoveredValue11)) == ((java.lang.Object)(recoveredValue13))) {
            com.spire.presentation.packages.sprzto recoveredValue14 = ((com.spire.presentation.packages.sprrep)(this)).spr_u2020_;
            com.spire.presentation.packages.spryqo recoveredValue15 = (com.spire.presentation.packages.spryqo)(recoveredValue14);
            com.spire.presentation.packages.spryqo recoveredValue16 = recoveredValue15;
            ((com.spire.presentation.packages.spryqo)(recoveredValue15)).spr_u258E__u251A_((int)(recoveredValue8), (int)(recoveredValue10));
            return;
         } else {
            com.spire.presentation.packages.sprdkp recoveredValue17 = ((com.spire.presentation.packages.sprdkp)(recoveredValue7)).spr_u2018_;
            com.spire.presentation.packages.sprdkp recoveredValue18 = recoveredValue17;
            com.spire.presentation.packages.sprdkp recoveredValue19 = ((com.spire.presentation.packages.sprdkp)(recoveredValue17)).spr_u2026_;
            if (((java.lang.Object)(recoveredValue19)) != ((java.lang.Object)(recoveredValue7))) {
               int recoveredValue20 = 0;
               int recoveredValue21 = com.spire.presentation.packages.sproup.spr_u3028__u2523_((int)(recoveredValue8), (int)(recoveredValue9), (boolean)(((recoveredValue20 & 1) != 0)));
               int recoveredValue22 = recoveredValue21;
               int recoveredValue23 = recoveredValue10 + (1);
               int recoveredValue24 = (recoveredValue9 << 1);
               int recoveredValue25 = recoveredValue24;
               com.spire.presentation.packages.sprdkp recoveredValue26 = recoveredValue18;
               com.spire.presentation.packages.sprdkp recoveredValue27 = (com.spire.presentation.packages.sprdkp)(recoveredValue26);
               int recoveredValue28 = (int)(recoveredValue22);
               int recoveredValue29 = (int)(recoveredValue25);
               int recoveredValue30 = (int)(recoveredValue23);
               com.spire.presentation.packages.sprdkp recoveredValue31 = (com.spire.presentation.packages.sprdkp)(recoveredValue18);
               recoveredValue7 = recoveredValue27;
               recoveredValue8 = recoveredValue28;
               recoveredValue9 = recoveredValue29;
               recoveredValue10 = recoveredValue30;
               recoveredValue11 = recoveredValue31;
               continue looprecoveredValue12;
            } else {
               int recoveredValue32 = 1;
               int recoveredValue33 = com.spire.presentation.packages.sproup.spr_u3028__u2523_((int)(recoveredValue8), (int)(recoveredValue9), (boolean)(((recoveredValue32 & 1) != 0)));
               int recoveredValue34 = recoveredValue33;
               int recoveredValue35 = recoveredValue10 + (1);
               int recoveredValue36 = (recoveredValue9 << 1);
               int recoveredValue37 = recoveredValue36;
               com.spire.presentation.packages.sprdkp recoveredValue38 = recoveredValue18;
               com.spire.presentation.packages.sprdkp recoveredValue39 = (com.spire.presentation.packages.sprdkp)(recoveredValue38);
               int recoveredValue40 = (int)(recoveredValue34);
               int recoveredValue41 = (int)(recoveredValue37);
               int recoveredValue42 = (int)(recoveredValue35);
               com.spire.presentation.packages.sprdkp recoveredValue43 = (com.spire.presentation.packages.sprdkp)(recoveredValue18);
               recoveredValue7 = recoveredValue39;
               recoveredValue8 = recoveredValue40;
               recoveredValue9 = recoveredValue41;
               recoveredValue10 = recoveredValue42;
               recoveredValue11 = recoveredValue43;
               continue looprecoveredValue12;
            }
         }
      }
   }

   private int spr_u257F__u2508_() {
      com.spire.presentation.packages.sprdkp recoveredValue0 = ((com.spire.presentation.packages.sprrep)(this)).spr_u203C_;
      com.spire.presentation.packages.sprdkp recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprzto recoveredValue2 = ((com.spire.presentation.packages.sprrep)(this)).spr_u2020_;
      com.spire.presentation.packages.spryyo recoveredValue3 = (com.spire.presentation.packages.spryyo)(recoveredValue2);
      com.spire.presentation.packages.spryyo recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprdkp recoveredValue5 = (com.spire.presentation.packages.sprdkp)(recoveredValue1);
      com.spire.presentation.packages.sprdkp recoveredValue6 = (com.spire.presentation.packages.sprdkp)(recoveredValue1);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprdkp)(recoveredValue6)).spr_u2545__u2526_();
         if ((recoveredValue8 ? 1 : 0) != 0) {
            int recoveredValue9 = ((com.spire.presentation.packages.sprdkp)(recoveredValue5)).spr_u203C_;
            return (int)(recoveredValue9);
         } else {
            boolean recoveredValue10 = ((com.spire.presentation.packages.spryyo)(recoveredValue4)).spr_u2018__u2517_();
            if ((recoveredValue10 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprdkp recoveredValue11 = ((com.spire.presentation.packages.sprdkp)(recoveredValue5)).spr_u2020_;
               com.spire.presentation.packages.sprdkp recoveredValue12 = recoveredValue11;
               com.spire.presentation.packages.sprdkp recoveredValue13 = (com.spire.presentation.packages.sprdkp)(recoveredValue12);
               com.spire.presentation.packages.sprdkp recoveredValue14 = (com.spire.presentation.packages.sprdkp)(recoveredValue12);
               recoveredValue5 = recoveredValue13;
               recoveredValue6 = recoveredValue14;
               continue looprecoveredValue7;
            } else {
               com.spire.presentation.packages.sprdkp recoveredValue15 = ((com.spire.presentation.packages.sprdkp)(recoveredValue5)).spr_u2026_;
               com.spire.presentation.packages.sprdkp recoveredValue16 = recoveredValue15;
               com.spire.presentation.packages.sprdkp recoveredValue17 = (com.spire.presentation.packages.sprdkp)(recoveredValue16);
               com.spire.presentation.packages.sprdkp recoveredValue18 = (com.spire.presentation.packages.sprdkp)(recoveredValue16);
               recoveredValue5 = recoveredValue17;
               recoveredValue6 = recoveredValue18;
               continue looprecoveredValue7;
            }
         }
      }
   }
}
