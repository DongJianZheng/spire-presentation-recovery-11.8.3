package com.spire.presentation.packages;

public class sprwyq {
   public long spr_u2020_;
   private byte spr_u2026_;
   public long spr_u203C_;
   public byte spr_u201D_;
   private byte[] spr_u2031_;

   public byte spr_u2042__u2538_(int arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      byte recoveredValue2 = ((com.spire.presentation.packages.sprwyq)(this)).spr_u2026_;
      switch (recoveredValue2) {
         case 0: {
         com.spire.presentation.packages.sprwyq recoveredValue3 = (com.spire.presentation.packages.sprwyq)(this);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprwyq recoveredValue5 = (com.spire.presentation.packages.sprwyq)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               byte[] recoveredValue6 = ((com.spire.presentation.packages.sprwyq)(recoveredValue3)).spr_u2031_;
               byte recoveredValue7 = recoveredValue6[arg0];
               byte recoveredValue8 = recoveredValue7;
               return (byte)(recoveredValue7);
            }
         }
         }
         case 3: {
         long recoveredValue9 = (long)(arg0);
         long recoveredValue10 = ((com.spire.presentation.packages.sprwyq)(this)).spr_u203C_;
         long recoveredValue11 = (recoveredValue10 & 4294967295L);
         long recoveredValue12 = (recoveredValue9 - recoveredValue11);
         long recoveredValue13 = (recoveredValue12 & 4294967295L);
         long recoveredValue14 = ((com.spire.presentation.packages.sprwyq)(this)).spr_u2020_;
         long recoveredValue15 = (recoveredValue14 & 4294967295L);
         int recoveredValue16 = (recoveredValue13 > recoveredValue15 ? 1 : recoveredValue13 == recoveredValue15 ? 0 : -1);
         if (!(recoveredValue16 >= 0)) {
            byte recoveredValue17 = ((com.spire.presentation.packages.sprwyq)(this)).spr_u201D_;
            byte recoveredValue18 = recoveredValue17;
            return (byte)(recoveredValue17);
         }
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sprwyq)(this)).spr_u2031_;
         int recoveredValue20 = recoveredValue19.length;
         int recoveredValue21 = recoveredValue20;
         int recoveredValue22 = 0;
         long recoveredValue23 = 0L;
         long recoveredValue24 = 0L;
         int recoveredValue25 = (recoveredValue1 + 2);
         int recoveredValue26 = recoveredValue25;
         int recoveredValue27 = (int)(recoveredValue0);
         int recoveredValue28 = (int)(recoveredValue26);
         int recoveredValue29 = (int)(recoveredValue22);
         long recoveredValue30 = (long)(recoveredValue23);
         long recoveredValue31 = (long)(recoveredValue24);
         looprecoveredValue32: while (true) {
            long recoveredValue33 = (long)(arg0);
            long recoveredValue34 = (recoveredValue30 & 4294967295L);
            int recoveredValue35 = (recoveredValue33 > recoveredValue34 ? 1 : recoveredValue33 == recoveredValue34 ? 0 : -1);
            if (!(recoveredValue35 >= 0)) {
               return (byte)((byte)(recoveredValue27));
            }
            byte[] recoveredValue36 = ((com.spire.presentation.packages.sprwyq)(this)).spr_u2031_;
            int recoveredValue37 = recoveredValue28 + (1);
            byte recoveredValue38 = recoveredValue36[recoveredValue28];
            byte recoveredValue39 = recoveredValue38;
            byte[] recoveredValue40 = ((com.spire.presentation.packages.sprwyq)(this)).spr_u2031_;
            byte recoveredValue41 = recoveredValue40[recoveredValue37];
            int recoveredValue42 = (recoveredValue41 & 255);
            int recoveredValue43 = (recoveredValue42 << 8);
            int recoveredValue44 = (recoveredValue43 & 65535);
            byte[] recoveredValue45 = ((com.spire.presentation.packages.sprwyq)(this)).spr_u2031_;
            int recoveredValue46 = (recoveredValue37 + 1);
            byte recoveredValue47 = recoveredValue45[recoveredValue46];
            int recoveredValue48 = (recoveredValue47 & 255);
            int recoveredValue49 = (recoveredValue48 & 65535);
            int recoveredValue50 = (recoveredValue44 | recoveredValue49);
            long recoveredValue51 = (long)(recoveredValue50);
            long recoveredValue52 = recoveredValue51;
            int recoveredValue53 = (recoveredValue37 + 2);
            int recoveredValue54 = recoveredValue53;
            long recoveredValue55 = (long)(arg0);
            long recoveredValue56 = (recoveredValue52 & 4294967295L);
            int recoveredValue57 = (recoveredValue55 > recoveredValue56 ? 1 : recoveredValue55 == recoveredValue56 ? 0 : -1);
            if (!(recoveredValue57 >= 0)) {
               byte recoveredValue58 = recoveredValue39;
               ((com.spire.presentation.packages.sprwyq)(this)).spr_u203C_ = recoveredValue30;
               long recoveredValue59 = (recoveredValue52 & 4294967295L);
               long recoveredValue60 = (recoveredValue30 & 4294967295L);
               long recoveredValue61 = (recoveredValue59 - recoveredValue60);
               ((com.spire.presentation.packages.sprwyq)(this)).spr_u2020_ = recoveredValue61;
               ((com.spire.presentation.packages.sprwyq)(this)).spr_u201D_ = recoveredValue39;
               return (byte)(recoveredValue39);
            }
            long recoveredValue62 = recoveredValue52;
            if (recoveredValue54 < recoveredValue21) {
               int recoveredValue63 = (int)(recoveredValue27);
               int recoveredValue64 = (int)(recoveredValue54);
               int recoveredValue65 = (int)(recoveredValue39);
               long recoveredValue66 = (long)(recoveredValue62);
               long recoveredValue67 = (long)(recoveredValue52);
               recoveredValue27 = recoveredValue63;
               recoveredValue28 = recoveredValue64;
               recoveredValue29 = recoveredValue65;
               recoveredValue30 = recoveredValue66;
               recoveredValue31 = recoveredValue67;
               continue looprecoveredValue32;
            } else {
               return (byte)((byte)(recoveredValue27));
            }
         }
         }
         default: {
         return (byte)((byte)(recoveredValue0));
         }
      }
   }

   public void spr_u233A__u00AE_/* $VF was: spr⌺® */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public byte spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   public boolean spr_u203B__u2538_/* $VF was: spr※┸ */(int i) {
      return this.spr_u2026_ != 0 || i < this.spr_u2031_.length;
   }

   public void spr_u2109__u252C_/* $VF was: spr℉┬ */(byte i) {
      this.spr_u2026_ = (byte)i;
   }
}
