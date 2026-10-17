package com.spire.presentation.packages;

public class sprvsc {
   public byte[] spr_u2018_;
   public spruc spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public sprsc spr_u201D_;
   public int spr_u2031_;

   public int spr_u2122__uFE34_/* $VF was: spr™︴ */(int i) {
      return (i + this.spr_u2026_) / this.spr_u203C_;
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2031_;
   }

   

   public byte[] spr_u2591__u2023_/* $VF was: spr░‣ */(byte[] abyte) {
      return abyte.length <= this.spr_u2031_ ? abyte : sprzra.spr_u2023__u201D_/* $VF was: spr‣” */(abyte, this.spr_u2031_);
   }

   public byte[] spr_u2585__u2023_/* $VF was: spr▅‣ */() {
      return this.spr_u2018_;
   }

   public byte[] spr_u2449__u2023_/* $VF was: spr⑉‣ */(long i, short j, byte[] abyte, int k, int l) {
      sprpxc sprpxc;
      boolean flag;
      byte[] abyte4 = new byte[(flag = (sprpxc = this.spr_u201D_.spr_u252D_/* $VF was: spr┭ */()).spr_u2154__uFE34_/* $VF was: spr⅔︴ */()) ? 11 : 13];
      boolean flag1 = true;
      byte[] abyte1 = abyte4;
      sprzsc.spr_u3027__u2022_/* $VF was: spr〧• */(i, abyte1, 0);
      sprzsc.spr_u2102__u2023_/* $VF was: sprℂ‣ */((short)j, abyte1, 8);
      if (!flag) {
         sprzsc.spr_uFEFF__u2014__u2023_/* $VF was: spr﻿—‣ */(sprpxc, abyte1, 9);
      }

      sprzsc.spr_u2545__u2023_/* $VF was: spr╅‣ */(l, abyte1, abyte1.length - 2);
      this.spr_u2020_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2020_.spr_u2449_/* $VF was: spr⑉ */(abyte, k, l);
      byte[] abyte3 = new byte[this.spr_u2020_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag2 = true;
      byte[] abyte2 = abyte3;
      this.spr_u2020_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return this.spr_u2591__u2023_/* $VF was: spr░‣ */(abyte2);
   }

   public byte[] spr_u2019__u2023_/* $VF was: spr’‣ */(long i, short j, byte[] abyte, int k, int l, int i1, byte[] abyte1) {
      byte[] abyte2 = this.spr_u2449__u2023_/* $VF was: spr⑉‣ */(i, (short)j, abyte, k, l);
      int j1 = sprzsc.spr_u25A9__u2023_/* $VF was: spr▩‣ */(this.spr_u201D_) ? 11 : 13;
      int k1 = this.spr_u2122__uFE34_/* $VF was: spr™︴ */(j1 + i1) - this.spr_u2122__uFE34_/* $VF was: spr™︴ */(j1 + l);

      while (--k1 >= 0) {
         this.spr_u2020_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, this.spr_u203C_);
      }

      this.spr_u2020_.spr_u244A_/* $VF was: spr⑊ */(abyte1[0]);
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
      return abyte2;
   }


   public sprvsc(com.spire.presentation.packages.sprsc arg0, com.spire.presentation.packages.sprlc arg1, byte[] arg2, int arg3, int arg4) {
      super();
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.sprnld recoveredValue1 = new com.spire.presentation.packages.sprnld((byte[])(arg2), (int)(arg3), (int)(arg4));
      com.spire.presentation.packages.sprnld recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprnld)(recoveredValue1)).spr_u2447_();
      byte[] recoveredValue4 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(recoveredValue3));
      this.spr_u2018_ = recoveredValue4;
      boolean recoveredValue5 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprekd);
      if ((recoveredValue5 ? 1 : 0) == 0) {
         this.spr_u203C_ = 64;
         this.spr_u2026_ = 8;
         boolean recoveredValue6 = com.spire.presentation.packages.sprzsc.spr_u25A9__u2023_((com.spire.presentation.packages.sprsc)(arg0));
         if ((recoveredValue6 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprced recoveredValue8 = new com.spire.presentation.packages.sprced((com.spire.presentation.packages.sprlc)(arg1));
            this.spr_u2020_ = recoveredValue8;
            com.spire.presentation.packages.spruc recoveredValue9 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
            ((com.spire.presentation.packages.spruc)(recoveredValue9)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue2));
            com.spire.presentation.packages.spruc recoveredValue10 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
            int recoveredValue11 = ((com.spire.presentation.packages.spruc)(recoveredValue10)).spr_u2542__uFEFF__u2014_();
            this.spr_u2031_ = recoveredValue11;
            com.spire.presentation.packages.sprgbd recoveredValue12 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u21C7__uFEFF__u2014_();
            boolean recoveredValue13 = ((com.spire.presentation.packages.sprgbd)(recoveredValue12)).spr_u2020_;
            if ((recoveredValue13 ? 1 : 0) == 0) {
               return;
            } else {
               int recoveredValue14 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2031_;
               int recoveredValue15 = java.lang.Math.min((int)(recoveredValue14), (int)(10));
               this.spr_u2031_ = recoveredValue15;
               return;
            }
         } else {
            com.spire.presentation.packages.sprfuc recoveredValue17 = new com.spire.presentation.packages.sprfuc((com.spire.presentation.packages.sprlc)(arg1));
            this.spr_u2020_ = recoveredValue17;
            int recoveredValue18 = ((com.spire.presentation.packages.sprlc)(arg1)).spr_u2522__uFEFF__u2014_();
            if (recoveredValue18 != 20) {
               com.spire.presentation.packages.spruc recoveredValue19 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.spruc)(recoveredValue19)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue2));
               com.spire.presentation.packages.spruc recoveredValue20 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
               int recoveredValue21 = ((com.spire.presentation.packages.spruc)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
               this.spr_u2031_ = recoveredValue21;
               com.spire.presentation.packages.sprgbd recoveredValue22 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u21C7__uFEFF__u2014_();
               boolean recoveredValue23 = ((com.spire.presentation.packages.sprgbd)(recoveredValue22)).spr_u2020_;
               if ((recoveredValue23 ? 1 : 0) == 0) {
                  return;
               } else {
                  int recoveredValue24 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2031_;
                  int recoveredValue25 = java.lang.Math.min((int)(recoveredValue24), (int)(10));
                  this.spr_u2031_ = recoveredValue25;
                  return;
               }
            } else {
               this.spr_u2026_ = 4;
               com.spire.presentation.packages.spruc recoveredValue26 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.spruc)(recoveredValue26)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue2));
               com.spire.presentation.packages.spruc recoveredValue27 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
               int recoveredValue28 = ((com.spire.presentation.packages.spruc)(recoveredValue27)).spr_u2542__uFEFF__u2014_();
               this.spr_u2031_ = recoveredValue28;
               com.spire.presentation.packages.sprgbd recoveredValue29 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u21C7__uFEFF__u2014_();
               boolean recoveredValue30 = ((com.spire.presentation.packages.sprgbd)(recoveredValue29)).spr_u2020_;
               if ((recoveredValue30 ? 1 : 0) == 0) {
                  return;
               } else {
                  int recoveredValue31 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2031_;
                  int recoveredValue32 = java.lang.Math.min((int)(recoveredValue31), (int)(10));
                  this.spr_u2031_ = recoveredValue32;
                  return;
               }
            }
         }
      } else {
         this.spr_u203C_ = 128;
         this.spr_u2026_ = 16;
         boolean recoveredValue33 = com.spire.presentation.packages.sprzsc.spr_u25A9__u2023_((com.spire.presentation.packages.sprsc)(arg0));
         if ((recoveredValue33 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprced recoveredValue35 = new com.spire.presentation.packages.sprced((com.spire.presentation.packages.sprlc)(arg1));
            this.spr_u2020_ = recoveredValue35;
            com.spire.presentation.packages.spruc recoveredValue36 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
            ((com.spire.presentation.packages.spruc)(recoveredValue36)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue2));
            com.spire.presentation.packages.spruc recoveredValue37 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
            int recoveredValue38 = ((com.spire.presentation.packages.spruc)(recoveredValue37)).spr_u2542__uFEFF__u2014_();
            this.spr_u2031_ = recoveredValue38;
            com.spire.presentation.packages.sprgbd recoveredValue39 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u21C7__uFEFF__u2014_();
            boolean recoveredValue40 = ((com.spire.presentation.packages.sprgbd)(recoveredValue39)).spr_u2020_;
            if ((recoveredValue40 ? 1 : 0) == 0) {
               return;
            } else {
               int recoveredValue41 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2031_;
               int recoveredValue42 = java.lang.Math.min((int)(recoveredValue41), (int)(10));
               this.spr_u2031_ = recoveredValue42;
               return;
            }
         } else {
            com.spire.presentation.packages.sprfuc recoveredValue44 = new com.spire.presentation.packages.sprfuc((com.spire.presentation.packages.sprlc)(arg1));
            this.spr_u2020_ = recoveredValue44;
            int recoveredValue45 = ((com.spire.presentation.packages.sprlc)(arg1)).spr_u2522__uFEFF__u2014_();
            if (recoveredValue45 != 20) {
               com.spire.presentation.packages.spruc recoveredValue46 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.spruc)(recoveredValue46)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue2));
               com.spire.presentation.packages.spruc recoveredValue47 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
               int recoveredValue48 = ((com.spire.presentation.packages.spruc)(recoveredValue47)).spr_u2542__uFEFF__u2014_();
               this.spr_u2031_ = recoveredValue48;
               com.spire.presentation.packages.sprgbd recoveredValue49 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u21C7__uFEFF__u2014_();
               boolean recoveredValue50 = ((com.spire.presentation.packages.sprgbd)(recoveredValue49)).spr_u2020_;
               if ((recoveredValue50 ? 1 : 0) == 0) {
                  return;
               } else {
                  int recoveredValue51 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2031_;
                  int recoveredValue52 = java.lang.Math.min((int)(recoveredValue51), (int)(10));
                  this.spr_u2031_ = recoveredValue52;
                  return;
               }
            } else {
               this.spr_u2026_ = 4;
               com.spire.presentation.packages.spruc recoveredValue53 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.spruc)(recoveredValue53)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue2));
               com.spire.presentation.packages.spruc recoveredValue54 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2020_;
               int recoveredValue55 = ((com.spire.presentation.packages.spruc)(recoveredValue54)).spr_u2542__uFEFF__u2014_();
               this.spr_u2031_ = recoveredValue55;
               com.spire.presentation.packages.sprgbd recoveredValue56 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u21C7__uFEFF__u2014_();
               boolean recoveredValue57 = ((com.spire.presentation.packages.sprgbd)(recoveredValue56)).spr_u2020_;
               if ((recoveredValue57 ? 1 : 0) == 0) {
                  return;
               } else {
                  int recoveredValue58 = ((com.spire.presentation.packages.sprvsc)(this)).spr_u2031_;
                  int recoveredValue59 = java.lang.Math.min((int)(recoveredValue58), (int)(10));
                  this.spr_u2031_ = recoveredValue59;
                  return;
               }
            }
         }
      }
   }
}
