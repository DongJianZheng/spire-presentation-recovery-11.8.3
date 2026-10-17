package com.spire.presentation.packages;

import java.util.Vector;

public class sprbcf extends sprxef {
   private byte[][] spr_u224C_;
   private int[] spr_u232D_;
   private sprkff[][] spr_u222E_;
   private Vector[][] spr_u232C_;
   private sprgze[] spr_u224B_;
   private int[] spr_uFE34_;
   private byte[][] spr_u2042_;
   private byte[][][] spr_u2030_;
   private Vector[] spr_uFE3C_;
   private byte[][] spr_u2023_;
   private sprrhf[] spr_u2013_;
   private int spr_uFEFF__u2014_;
   private sprrhf[] spr_u00AC_;
   private byte[][] spr_uFE3B_;
   private sprnye spr_u203B_;
   private int[] spr_u00A7_;
   private sprrhf[] spr_u2046_;
   private boolean spr_u2122_ = false;
   private spraze spr_u2021_;
   private int spr_u2022_;
   private sprogf[] spr_u00AE_;
   private int[] spr_u00A9_;
   private byte[][][] spr_u2019_;
   private int[] spr_u00B6_;
   private int[] spr_u201C_;
   private Vector[][] spr_u2018_;
   private Vector[] spr_u2020_;
   private sprkff[][] spr_u2026_;
   private byte[][][] spr_u203C_;
   private sprgf spr_u201D_;
   private spryf spr_u2031_;

   public sprbcf(
      byte[][] abyte,
      byte[][] abyte1,
      byte[][][] abyte2,
      byte[][][] abyte3,
      sprkff[][] asprkff,
      sprkff[][] asprkff1,
      Vector[] avector,
      Vector[] avector1,
      Vector[][] avector2,
      Vector[][] avector3,
      byte[][] abyte4,
      byte[][] abyte5,
      sprnye sprnye,
      spryf spryf
   ) {
      this(
         null,
         abyte,
         abyte1,
         abyte2,
         abyte3,
         (byte[][][])null,
         asprkff,
         asprkff1,
         avector,
         avector1,
         avector2,
         avector3,
         null,
         null,
         null,
         null,
         abyte4,
         null,
         abyte5,
         null,
         sprnye,
         spryf
      );
   }

   public void spr_u2524__u2042_/* $VF was: spr┤⁂ */() {
      this.spr_u2122_ = true;
   }

   public sprbcf(
      int[] aint,
      byte[][] abyte,
      byte[][] abyte1,
      byte[][][] abyte2,
      byte[][][] abyte3,
      byte[][][] abyte4,
      sprkff[][] asprkff,
      sprkff[][] asprkff1,
      Vector[] avector,
      Vector[] avector1,
      Vector[][] avector2,
      Vector[][] avector3,
      sprrhf[] asprrhf,
      sprrhf[] asprrhf1,
      sprrhf[] asprrhf2,
      int[] aint1,
      byte[][] abyte5,
      sprgze[] asprgze,
      byte[][] abyte6,
      sprogf[] asprogf,
      sprnye sprnye,
      spryf spryf
   ) {
      super(true, sprnye);
      this.spr_u201D_ = spryf.spr_u2500_/* $VF was: spr─ */();
      this.spr_uFEFF__u2014_ = this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u203B_ = sprnye;
      this.spr_u201C_ = sprnye.spr_u3027__u2042_/* $VF was: spr〧⁂ */();
      this.spr_uFE34_ = sprnye.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
      this.spr_u00A9_ = sprnye.spr_u250F__u2042_/* $VF was: spr┏⁂ */();
      this.spr_u2022_ = this.spr_u203B_.spr_u2020__u2042_/* $VF was: spr†⁂ */();
      if (aint == null) {
         int l6 = 0;
         int[] aint4 = new int[this.spr_u2022_];
         boolean flag7 = true;
         this.spr_u00B6_ = aint4;

         for (int i = 0; l6 < this.spr_u2022_; l6 = i) {
            this.spr_u00B6_[i++] = 0;
         }
      } else {
         this.spr_u00B6_ = aint;
      }

      this.spr_u2023_ = abyte;
      this.spr_uFE3B_ = abyte1;
      this.spr_u203C_ = sproze.spr_u2440__u2021_/* $VF was: spr⑀‡ */(abyte2);
      this.spr_u2019_ = abyte3;
      if (abyte4 == null) {
         byte[][][] abyte11 = new byte[this.spr_u2022_][][];
         boolean flag6 = true;
         this.spr_u2030_ = abyte11;

         int k;
         for (int i2 = k = 0; i2 < this.spr_u2022_; i2 = k) {
            byte[][][] abyte9 = this.spr_u2030_;
            int k4 = k;
            byte[][] abyte13 = new byte[(int)Math.floor(this.spr_u00A9_[k] / 2)][this.spr_uFEFF__u2014_];
            k++;
            abyte9[k4] = abyte13;
         }
      } else {
         this.spr_u2030_ = abyte4;
      }

      if (avector == null) {
         Vector[] avector6 = new Vector[this.spr_u2022_];
         boolean flag1 = true;
         this.spr_uFE3C_ = avector6;

         int l;
         for (int j2 = l = 0; j2 < this.spr_u2022_; j2 = l) {
            Vector[] avector4 = this.spr_uFE3C_;
            int l4 = l;
            Vector vector = new Vector();
            l++;
            avector4[l4] = vector;
         }
      } else {
         this.spr_uFE3C_ = avector;
      }

      if (avector1 == null) {
         Vector[] avector7 = new Vector[this.spr_u2022_ - 1];
         boolean flag2 = true;
         this.spr_u2020_ = avector7;

         int i1;
         for (int k2 = i1 = 0; k2 < this.spr_u2022_ - 1; k2 = i1) {
            Vector[] avector5 = this.spr_u2020_;
            int i5 = i1;
            Vector vector1 = new Vector();
            i1++;
            avector5[i5] = vector1;
         }
      } else {
         this.spr_u2020_ = avector1;
      }

      this.spr_u222E_ = asprkff;
      this.spr_u2026_ = asprkff1;
      this.spr_u232C_ = avector2;
      this.spr_u2018_ = avector3;
      this.spr_u224C_ = abyte5;
      this.spr_u2031_ = spryf;
      if (asprgze == null) {
         sprgze[] asprgze2 = new sprgze[this.spr_u2022_ - 1];
         boolean flag3 = true;
         this.spr_u224B_ = asprgze2;

         int j1;
         for (int l2 = j1 = 0; l2 < this.spr_u2022_ - 1; l2 = j1) {
            sprgze[] asprgze1 = this.spr_u224B_;
            int j5 = j1;
            sprgze sprgze = new sprgze(this.spr_u00A9_[j1 + 1], this.spr_uFE34_[j1 + 1], this.spr_u2031_);
            j1++;
            asprgze1[j5] = sprgze;
         }
      } else {
         this.spr_u224B_ = asprgze;
      }

      this.spr_u2042_ = abyte6;
      int[] aint2 = new int[this.spr_u2022_];
      boolean flag4 = true;
      this.spr_u232D_ = aint2;

      int k1;
      for (int i3 = k1 = 0; i3 < this.spr_u2022_; i3 = k1) {
         int k5 = k1;
         int k6 = 1 << this.spr_u00A9_[k1];
         k1++;
         this.spr_u232D_[k5] = k6;
      }

      sprrhf[] asprrhf3;
      label109: {
         this.spr_u2021_ = new spraze(this.spr_u201D_);
         if (this.spr_u2022_ > 1) {
            if (asprrhf != null) {
               this.spr_u2046_ = asprrhf;
               asprrhf3 = asprrhf1;
               break label109;
            }

            sprrhf[] asprrhf4 = new sprrhf[this.spr_u2022_ - 2];
            flag4 = true;
            this.spr_u2046_ = asprrhf4;

            for (int j3 = k1 = 0; j3 < this.spr_u2022_ - 2; j3 = k1) {
               asprrhf3 = this.spr_u2046_;
               int l5 = k1;
               sprrhf sprrhfx = new sprrhf(spryf.spr_u2500_/* $VF was: spr─ */(), this.spr_u201C_[k1 + 1], this.spr_u232D_[k1 + 2], this.spr_uFE3B_[k1]);
               k1++;
               asprrhf3[l5] = sprrhfx;
            }
         } else {
            sprrhf[] asprrhf5 = new sprrhf[0];
            flag4 = true;
            this.spr_u2046_ = asprrhf5;
         }

         asprrhf3 = asprrhf1;
      }

      if (asprrhf3 == null) {
         sprrhf[] asprrhf6 = new sprrhf[this.spr_u2022_ - 1];
         flag4 = true;
         this.spr_u00AC_ = asprrhf6;

         for (int k3 = k1 = 0; k3 < this.spr_u2022_ - 1; k3 = k1) {
            asprrhf3 = this.spr_u00AC_;
            int i6 = k1;
            sprrhf sprrhfxx = new sprrhf(spryf.spr_u2500_/* $VF was: spr─ */(), this.spr_u201C_[k1], this.spr_u232D_[k1 + 1], this.spr_u2023_[k1]);
            k1++;
            asprrhf3[i6] = sprrhfxx;
         }
      } else {
         this.spr_u00AC_ = asprrhf1;
      }

      if (asprrhf2 == null) {
         sprrhf[] asprrhf7 = new sprrhf[this.spr_u2022_ - 1];
         flag4 = true;
         this.spr_u2013_ = asprrhf7;

         for (int l3 = k1 = 0; l3 < this.spr_u2022_ - 1; l3 = k1) {
            asprrhf3 = this.spr_u2013_;
            int j6 = k1;
            sprrhf sprrhf = new sprrhf(spryf.spr_u2500_/* $VF was: spr─ */(), this.spr_u201C_[k1], this.spr_u232D_[k1 + 1]);
            k1++;
            asprrhf3[j6] = sprrhf;
         }
      } else {
         this.spr_u2013_ = asprrhf2;
      }

      if (aint1 == null) {
         int i4 = 0;
         int[] aint3 = new int[this.spr_u2022_ - 1];
         boolean flag5 = true;
         this.spr_u00A7_ = aint3;

         for (int l1 = 0; i4 < this.spr_u2022_ - 1; i4 = l1) {
            this.spr_u00A7_[l1++] = -1;
         }
      } else {
         this.spr_u00A7_ = aint1;
      }

      byte[] abyte12 = new byte[this.spr_uFEFF__u2014_];
      flag4 = true;
      byte[] abyte8 = abyte12;
      byte[] abyte10 = new byte[this.spr_uFEFF__u2014_];
      boolean flag = true;
      if (asprogf == null) {
         sprogf[] asprogf1 = new sprogf[this.spr_u2022_ - 1];
         flag4 = true;
         this.spr_u00AE_ = asprogf1;

         int j;
         for (int j4 = j = 0; j4 < this.spr_u2022_ - 1; j4 = j) {
            System.arraycopy(abyte[j], 0, abyte8, 0, this.spr_uFEFF__u2014_);
            this.spr_u2021_.spr_u250A__u203B_/* $VF was: spr┊※ */(abyte8);
            byte[] abyte7 = this.spr_u2021_.spr_u250A__u203B_/* $VF was: spr┊※ */(abyte8);
            this.spr_u00AE_[j] = new sprogf(spryf.spr_u2500_/* $VF was: spr─ */(), this.spr_u201C_[j], this.spr_u00A9_[j + 1]);
            this.spr_u00AE_[j].spr_u252B__u2042_/* $VF was: spr┫⁂ */(abyte7, abyte5[j++]);
         }
      } else {
         this.spr_u00AE_ = asprogf;
      }
   }

   public byte[] spr_u2507__u203B_/* $VF was: spr┇※ */(int i) {
      return this.spr_u2042_[i];
   }

   public int spr_u2533__u203B_/* $VF was: spr┳※ */(int i) {
      return this.spr_u00B6_[i];
   }

   public byte[][][] spr_u2513__u203B_/* $VF was: spr┓※ */() {
      return sproze.spr_u2440__u2021_/* $VF was: spr⑀‡ */(this.spr_u203C_);
   }

   public int[] spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u00B6_;
   }

   public boolean spr_u224C__u203B_/* $VF was: spr≌※ */() {
      return this.spr_u2122_;
   }

   public spryf spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public byte[][] spr_u2243__u203B_/* $VF was: spr≃※ */() {
      return sproze.spr_u2522__u201D_/* $VF was: spr┢” */(this.spr_u2023_);
   }

   public int spr_u21C7__u203B_/* $VF was: spr⇇※ */(int i) {
      return this.spr_u232D_[i];
   }

   public com.spire.presentation.packages.sprbcf spr_u2527__u203B_() {
      com.spire.presentation.packages.sprbcf recoveredValue1 = new com.spire.presentation.packages.sprbcf((com.spire.presentation.packages.sprbcf)(this));
      com.spire.presentation.packages.sprnye recoveredValue2 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u203B_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprnye)(recoveredValue2)).spr_u2020__u2042_();
      int recoveredValue4 = (recoveredValue3 - 1);
      recoveredValue1.spr_uFE34__u203B_((int)(recoveredValue4));
      return (com.spire.presentation.packages.sprbcf)(recoveredValue1);
   }

   private void spr_uFE34__u203B_(int arg0) {
      int recoveredValue0 = this.spr_u2022_;
      int recoveredValue1 = (recoveredValue0 - 1);
      if (arg0 != recoveredValue1) {
         int[] recoveredValue2 = this.spr_u00B6_;
         int recoveredValue3 = recoveredValue2[arg0];
         int[] recoveredValue4 = this.spr_u232D_;
         int recoveredValue5 = recoveredValue4[arg0];
         if (recoveredValue3 != recoveredValue5) {
            this.spr_u233A__u203B_((int)(arg0));
            return;
         } else {
            int recoveredValue6 = this.spr_u2022_;
            if (recoveredValue6 == 1) {
               return;
            } else {
               this.spr_u258E__u2042_((int)(arg0));
               int[] recoveredValue7 = this.spr_u00B6_;
               recoveredValue7[arg0] = 0;
               return;
            }
         }
      } else {
         int[] recoveredValue8 = this.spr_u00B6_;
         int recoveredValue9 = recoveredValue8[arg0];
         int recoveredValue10 = (recoveredValue9 + 1);
         recoveredValue8[arg0] = recoveredValue10;
         int[] recoveredValue11 = this.spr_u00B6_;
         int recoveredValue12 = recoveredValue11[arg0];
         int[] recoveredValue13 = this.spr_u232D_;
         int recoveredValue14 = recoveredValue13[arg0];
         if (recoveredValue12 != recoveredValue14) {
            this.spr_u233A__u203B_((int)(arg0));
            return;
         } else {
            int recoveredValue15 = this.spr_u2022_;
            if (recoveredValue15 == 1) {
               return;
            } else {
               this.spr_u258E__u2042_((int)(arg0));
               int[] recoveredValue16 = this.spr_u00B6_;
               recoveredValue16[arg0] = 0;
               return;
            }
         }
      }
   }

   private void spr_u258E__u2042_(int arg0) {
      if (arg0 <= 0) {
         return;
      } else {
         int[] recoveredValue0 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00B6_;
         int recoveredValue1 = (arg0 - 1);
         int recoveredValue2 = recoveredValue0[recoveredValue1];
         int recoveredValue3 = (recoveredValue2 + 1);
         recoveredValue0[recoveredValue1] = recoveredValue3;
         int recoveredValue4 = 1;
         int recoveredValue5 = arg0;
         int recoveredValue6 = (int)(recoveredValue4);
         int recoveredValue7 = (int)(recoveredValue5);
         looprecoveredValue8: while (true) {
            int recoveredValue9 = recoveredValue7 + (-1);
            int[] recoveredValue10 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00B6_;
            int recoveredValue11 = recoveredValue10[recoveredValue9];
            int[] recoveredValue12 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u232D_;
            int recoveredValue13 = recoveredValue12[recoveredValue9];
            int recoveredValue18;
            joinrecoveredValue14: {
      if (recoveredValue11 >= recoveredValue13) {
               recoveredValue18 = (int)(recoveredValue6);
               break joinrecoveredValue14;
            } else {
               int recoveredValue16 = 0;
               recoveredValue18 = (int)(recoveredValue16);
               break joinrecoveredValue14;
            }
            }
            if (recoveredValue18 == 0) {
               if (recoveredValue18 != 0) {
                  return;
               } else {
                  com.spire.presentation.packages.spraze recoveredValue19 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                  byte[][] recoveredValue20 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2023_;
                  byte[] recoveredValue21 = recoveredValue20[arg0];
                  byte[] recoveredValue22 = ((com.spire.presentation.packages.spraze)(recoveredValue19)).spr_u250A__u203B_((byte[])(recoveredValue21));
                  com.spire.presentation.packages.sprogf[] recoveredValue23 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AE_;
                  int recoveredValue24 = (arg0 - 1);
                  com.spire.presentation.packages.sprogf recoveredValue25 = recoveredValue23[recoveredValue24];
                  boolean recoveredValue26 = ((com.spire.presentation.packages.sprogf)(recoveredValue25)).spr_u215D__u2042_();
                  joinrecoveredValue27: {
            if (arg0 <= 1) {
                     
                     break joinrecoveredValue27;
                  } else {
                     com.spire.presentation.packages.sprrhf[] recoveredValue29 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2046_;
                     int recoveredValue30 = (arg0 - 1);
                     int recoveredValue31 = (recoveredValue30 - 1);
                     com.spire.presentation.packages.sprrhf[] recoveredValue32 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2046_;
                     int recoveredValue33 = (arg0 - 1);
                     int recoveredValue34 = (recoveredValue33 - 1);
                     com.spire.presentation.packages.sprrhf recoveredValue35 = recoveredValue32[recoveredValue34];
                     com.spire.presentation.packages.sprrhf recoveredValue36 = ((com.spire.presentation.packages.sprrhf)(recoveredValue35)).spr_u2553__u2042_();
                     ((java.lang.Object[])(recoveredValue29))[recoveredValue31] = recoveredValue36;
                     
                     break joinrecoveredValue27;
                  }
                  }
                  com.spire.presentation.packages.sprrhf[] recoveredValue38 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AC_;
                  int recoveredValue39 = (arg0 - 1);
                  com.spire.presentation.packages.sprrhf[] recoveredValue40 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AC_;
                  int recoveredValue41 = (arg0 - 1);
                  com.spire.presentation.packages.sprrhf recoveredValue42 = recoveredValue40[recoveredValue41];
                  com.spire.presentation.packages.sprrhf recoveredValue43 = ((com.spire.presentation.packages.sprrhf)(recoveredValue42)).spr_u2553__u2042_();
                  ((java.lang.Object[])(recoveredValue38))[recoveredValue39] = recoveredValue43;
                  int[] recoveredValue44 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
                  int recoveredValue45 = (arg0 - 1);
                  int recoveredValue46 = recoveredValue44[recoveredValue45];
                  joinrecoveredValue47: {
            if (recoveredValue46 < 0) {
                     
                     break joinrecoveredValue47;
                  } else {
                     com.spire.presentation.packages.sprrhf[] recoveredValue49 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
                     int recoveredValue50 = (arg0 - 1);
                     com.spire.presentation.packages.sprrhf[] recoveredValue51 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
                     int recoveredValue52 = (arg0 - 1);
                     com.spire.presentation.packages.sprrhf recoveredValue53 = recoveredValue51[recoveredValue52];
                     com.spire.presentation.packages.sprrhf recoveredValue54 = ((com.spire.presentation.packages.sprrhf)(recoveredValue53)).spr_u2553__u2042_();
                     ((java.lang.Object[])(recoveredValue49))[recoveredValue50] = recoveredValue54;
                     com.spire.presentation.packages.sprrhf[] recoveredValue55 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
                     int recoveredValue56 = (arg0 - 1);
                     com.spire.presentation.packages.sprrhf recoveredValue57 = recoveredValue55[recoveredValue56];
                     byte[] recoveredValue58 = ((com.spire.presentation.packages.sprrhf)(recoveredValue57)).spr_u25A4__u2042_();
                     byte[] recoveredValue59 = recoveredValue58;
                     tryExitrecoveredValue60: {
               tryExitrecoveredValue61: {
               try {
                        com.spire.presentation.packages.sprkff[][] recoveredValue62 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                        int recoveredValue63 = (arg0 - 1);
                        com.spire.presentation.packages.sprkff[] recoveredValue64 = recoveredValue62[recoveredValue63];
                        int[] recoveredValue65 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
                        int recoveredValue66 = (arg0 - 1);
                        int recoveredValue67 = recoveredValue65[recoveredValue66];
                        com.spire.presentation.packages.sprkff recoveredValue68 = recoveredValue64[recoveredValue67];
                        com.spire.presentation.packages.spraze recoveredValue69 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                        ((com.spire.presentation.packages.sprkff)(recoveredValue68)).spr_u2551__u222D_((com.spire.presentation.packages.spraze)(recoveredValue69), (byte[])(recoveredValue59));
                        com.spire.presentation.packages.sprkff[][] recoveredValue70 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                        int recoveredValue71 = (arg0 - 1);
                        com.spire.presentation.packages.sprkff[] recoveredValue72 = recoveredValue70[recoveredValue71];
                        int[] recoveredValue73 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
                        int recoveredValue74 = (arg0 - 1);
                        int recoveredValue75 = recoveredValue73[recoveredValue74];
                        com.spire.presentation.packages.sprkff recoveredValue76 = recoveredValue72[recoveredValue75];
                        boolean recoveredValue77 = ((com.spire.presentation.packages.sprkff)(recoveredValue76)).spr_u2500__u203B_();
                        if ((recoveredValue77 ? 1 : 0) == 0) {
                           
                           break tryExitrecoveredValue61;
                        } else {
                           
                           break tryExitrecoveredValue60;
                        }
                     } catch (java.lang.Exception recoveredValue80) {
                        java.io.PrintStream recoveredValue81 = java.lang.System.out;
                        ((java.io.PrintStream)(recoveredValue81)).println((java.lang.Object)(recoveredValue80));
                        
                        break tryExitrecoveredValue61;
                     }
                     }
                     
                     break joinrecoveredValue47;
               
                     }
                     
                     break joinrecoveredValue47;
                  }
                  }
                  this.spr_u258F__u2042_((int)(arg0));
                  byte[][] recoveredValue85 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2042_;
                  int recoveredValue86 = (arg0 - 1);
                  com.spire.presentation.packages.sprogf[] recoveredValue87 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AE_;
                  int recoveredValue88 = (arg0 - 1);
                  com.spire.presentation.packages.sprogf recoveredValue89 = recoveredValue87[recoveredValue88];
                  byte[] recoveredValue90 = ((com.spire.presentation.packages.sprogf)(recoveredValue89)).spr_u257E__u2042_();
                  ((java.lang.Object[])(recoveredValue85))[recoveredValue86] = recoveredValue90;
                  int recoveredValue91 = 0;
                  int recoveredValue92 = (int)(recoveredValue91);
                  int recoveredValue93 = (int)(0);
                  looprecoveredValue94: while (true) {
                     int[] recoveredValue95 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A9_;
                     int recoveredValue96 = recoveredValue95[arg0];
                     int[] recoveredValue97 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE34_;
                     int recoveredValue98 = recoveredValue97[arg0];
                     int recoveredValue99 = (recoveredValue96 - recoveredValue98);
                     if (recoveredValue93 >= recoveredValue99) {
                        int recoveredValue100 = 0;
                        int recoveredValue101 = (int)(recoveredValue100);
                        int recoveredValue102 = (int)(0);
                        looprecoveredValue103: while (true) {
                           int[] recoveredValue104 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A9_;
                           int recoveredValue105 = recoveredValue104[arg0];
                           if (recoveredValue102 >= recoveredValue105) {
                              int recoveredValue106 = 0;
                              int recoveredValue107 = (int)(recoveredValue106);
                              int recoveredValue108 = (int)(0);
                              looprecoveredValue109: while (true) {
                                 int[] recoveredValue110 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE34_;
                                 int recoveredValue111 = recoveredValue110[arg0];
                                 int recoveredValue112 = (recoveredValue111 - 1);
                                 if (recoveredValue108 >= recoveredValue112) {
                                    java.util.Vector[] recoveredValue113 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE3C_;
                                    java.util.Vector[] recoveredValue114 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2020_;
                                    int recoveredValue115 = (arg0 - 1);
                                    java.util.Vector recoveredValue116 = recoveredValue114[recoveredValue115];
                                    ((java.lang.Object[])(recoveredValue113))[arg0] = recoveredValue116;
                                    java.util.Vector[] recoveredValue117 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2020_;
                                    int recoveredValue118 = (arg0 - 1);
                                    com.spire.presentation.packages.sprgze[] recoveredValue119 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
                                    int recoveredValue120 = (arg0 - 1);
                                    com.spire.presentation.packages.sprgze recoveredValue121 = recoveredValue119[recoveredValue120];
                                    java.util.Vector recoveredValue122 = ((com.spire.presentation.packages.sprgze)(recoveredValue121)).spr_u2550__u2042_();
                                    ((java.lang.Object[])(recoveredValue117))[recoveredValue118] = recoveredValue122;
                                    byte[][] recoveredValue123 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224C_;
                                    int recoveredValue124 = (arg0 - 1);
                                    com.spire.presentation.packages.sprgze[] recoveredValue125 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
                                    int recoveredValue126 = (arg0 - 1);
                                    com.spire.presentation.packages.sprgze recoveredValue127 = recoveredValue125[recoveredValue126];
                                    byte[] recoveredValue128 = ((com.spire.presentation.packages.sprgze)(recoveredValue127)).spr_u2531__u2042_();
                                    ((java.lang.Object[])(recoveredValue123))[recoveredValue124] = recoveredValue128;
                                    int recoveredValue129 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                                    byte[] recoveredValue130 = new byte[recoveredValue129];
                                    byte[] recoveredValue131 = recoveredValue130;
                                    int recoveredValue132 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                                    byte[] recoveredValue133 = new byte[recoveredValue132];
                                    byte[] recoveredValue134 = recoveredValue133;
                                    byte[][] recoveredValue135 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2023_;
                                    int recoveredValue136 = (arg0 - 1);
                                    byte[] recoveredValue137 = recoveredValue135[recoveredValue136];
                                    int recoveredValue138 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                                    java.lang.System.arraycopy((java.lang.Object)(recoveredValue137), (int)(0), (java.lang.Object)(recoveredValue134), (int)(0), (int)(recoveredValue138));
                                    com.spire.presentation.packages.spraze recoveredValue139 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                                    byte[] recoveredValue140 = ((com.spire.presentation.packages.spraze)(recoveredValue139)).spr_u250A__u203B_((byte[])(recoveredValue134));
                                    byte[] recoveredValue141 = recoveredValue140;
                                    com.spire.presentation.packages.spraze recoveredValue142 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                                    byte[] recoveredValue143 = ((com.spire.presentation.packages.spraze)(recoveredValue142)).spr_u250A__u203B_((byte[])(recoveredValue134));
                                    byte[] recoveredValue144 = recoveredValue143;
                                    com.spire.presentation.packages.spraze recoveredValue145 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                                    byte[] recoveredValue146 = ((com.spire.presentation.packages.spraze)(recoveredValue145)).spr_u250A__u203B_((byte[])(recoveredValue134));
                                    byte[] recoveredValue147 = recoveredValue146;
                                    com.spire.presentation.packages.sprogf[] recoveredValue148 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AE_;
                                    int recoveredValue149 = (arg0 - 1);
                                    com.spire.presentation.packages.sprogf recoveredValue150 = recoveredValue148[recoveredValue149];
                                    byte[][] recoveredValue151 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224C_;
                                    int recoveredValue152 = (arg0 - 1);
                                    byte[] recoveredValue153 = recoveredValue151[recoveredValue152];
                                    ((com.spire.presentation.packages.sprogf)(recoveredValue150)).spr_u252B__u2042_((byte[])(recoveredValue147), (byte[])(recoveredValue153));
                                    int recoveredValue154 = (arg0 - 1);
                                    this.spr_uFE34__u203B_((int)(recoveredValue154));
                                    return;
                                 } else {
                                    java.util.Vector[][] recoveredValue155 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u232C_;
                                    java.util.Vector[] recoveredValue156 = recoveredValue155[arg0];
                                    java.util.Vector[][] recoveredValue157 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2018_;
                                    int recoveredValue158 = (arg0 - 1);
                                    java.util.Vector[] recoveredValue159 = recoveredValue157[recoveredValue158];
                                    java.util.Vector recoveredValue160 = recoveredValue159[recoveredValue107];
                                    ((java.lang.Object[])(recoveredValue156))[recoveredValue107] = recoveredValue160;
                                    java.util.Vector[][] recoveredValue161 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2018_;
                                    int recoveredValue162 = (arg0 - 1);
                                    java.util.Vector[] recoveredValue163 = recoveredValue161[recoveredValue162];
                                    com.spire.presentation.packages.sprgze[] recoveredValue164 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
                                    int recoveredValue165 = (arg0 - 1);
                                    com.spire.presentation.packages.sprgze recoveredValue166 = recoveredValue164[recoveredValue165];
                                    java.util.Vector[] recoveredValue167 = ((com.spire.presentation.packages.sprgze)(recoveredValue166)).spr_u25A8__u2042_();
                                    java.util.Vector recoveredValue168 = recoveredValue167[recoveredValue107];
                                    int recoveredValue169 = recoveredValue107 + (1);
                                    ((java.lang.Object[])(recoveredValue163))[recoveredValue107] = recoveredValue168;
                                    int recoveredValue170 = (int)(recoveredValue169);
                                    int recoveredValue171 = (int)(recoveredValue169);
                                    recoveredValue107 = recoveredValue170;
                                    recoveredValue108 = recoveredValue171;
                                    continue looprecoveredValue109;
                                 }
                              }
                           } else {
                              byte[][][] recoveredValue172 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2019_;
                              int recoveredValue173 = (arg0 - 1);
                              byte[][] recoveredValue174 = recoveredValue172[recoveredValue173];
                              byte[] recoveredValue175 = recoveredValue174[recoveredValue101];
                              byte[][][] recoveredValue176 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u203C_;
                              byte[][] recoveredValue177 = recoveredValue176[arg0];
                              byte[] recoveredValue178 = recoveredValue177[recoveredValue101];
                              int recoveredValue179 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue175), (int)(0), (java.lang.Object)(recoveredValue178), (int)(0), (int)(recoveredValue179));
                              com.spire.presentation.packages.sprgze[] recoveredValue180 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
                              int recoveredValue181 = (arg0 - 1);
                              com.spire.presentation.packages.sprgze recoveredValue182 = recoveredValue180[recoveredValue181];
                              byte[][] recoveredValue183 = ((com.spire.presentation.packages.sprgze)(recoveredValue182)).spr_u2526__u203B_();
                              byte[] recoveredValue184 = recoveredValue183[recoveredValue101];
                              byte[][][] recoveredValue185 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2019_;
                              int recoveredValue186 = (arg0 - 1);
                              byte[][] recoveredValue187 = recoveredValue185[recoveredValue186];
                              byte[] recoveredValue188 = recoveredValue187[recoveredValue101];
                              int recoveredValue189 = recoveredValue101 + (1);
                              int recoveredValue190 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue184), (int)(0), (java.lang.Object)(recoveredValue188), (int)(0), (int)(recoveredValue190));
                              int recoveredValue191 = (int)(recoveredValue189);
                              int recoveredValue192 = (int)(recoveredValue189);
                              recoveredValue101 = recoveredValue191;
                              recoveredValue102 = recoveredValue192;
                              continue looprecoveredValue103;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprkff[][] recoveredValue193 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                        com.spire.presentation.packages.sprkff[] recoveredValue194 = recoveredValue193[arg0];
                        com.spire.presentation.packages.sprkff[][] recoveredValue195 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2026_;
                        int recoveredValue196 = (arg0 - 1);
                        com.spire.presentation.packages.sprkff[] recoveredValue197 = recoveredValue195[recoveredValue196];
                        com.spire.presentation.packages.sprkff recoveredValue198 = recoveredValue197[recoveredValue92];
                        ((java.lang.Object[])(recoveredValue194))[recoveredValue92] = recoveredValue198;
                        com.spire.presentation.packages.sprkff[][] recoveredValue199 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2026_;
                        int recoveredValue200 = (arg0 - 1);
                        com.spire.presentation.packages.sprkff[] recoveredValue201 = recoveredValue199[recoveredValue200];
                        com.spire.presentation.packages.sprgze[] recoveredValue202 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
                        int recoveredValue203 = (arg0 - 1);
                        com.spire.presentation.packages.sprgze recoveredValue204 = recoveredValue202[recoveredValue203];
                        com.spire.presentation.packages.sprkff[] recoveredValue205 = ((com.spire.presentation.packages.sprgze)(recoveredValue204)).spr_u2520__u203B_();
                        com.spire.presentation.packages.sprkff recoveredValue206 = recoveredValue205[recoveredValue92];
                        int recoveredValue207 = recoveredValue92 + (1);
                        ((java.lang.Object[])(recoveredValue201))[recoveredValue92] = recoveredValue206;
                        int recoveredValue208 = (int)(recoveredValue207);
                        int recoveredValue209 = (int)(recoveredValue207);
                        recoveredValue92 = recoveredValue208;
                        recoveredValue93 = recoveredValue209;
                        continue looprecoveredValue94;
                     }
                  }
               }
            } else {
               if (recoveredValue9 > 0) {
                  int recoveredValue210 = (int)(recoveredValue18);
                  int recoveredValue211 = (int)(recoveredValue9);
                  recoveredValue6 = recoveredValue210;
                  recoveredValue7 = recoveredValue211;
                  continue looprecoveredValue8;
               } else {
                  if (recoveredValue18 != 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.spraze recoveredValue212 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                     byte[][] recoveredValue213 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2023_;
                     byte[] recoveredValue214 = recoveredValue213[arg0];
                     byte[] recoveredValue215 = ((com.spire.presentation.packages.spraze)(recoveredValue212)).spr_u250A__u203B_((byte[])(recoveredValue214));
                     com.spire.presentation.packages.sprogf[] recoveredValue216 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AE_;
                     int recoveredValue217 = (arg0 - 1);
                     com.spire.presentation.packages.sprogf recoveredValue218 = recoveredValue216[recoveredValue217];
                     boolean recoveredValue219 = ((com.spire.presentation.packages.sprogf)(recoveredValue218)).spr_u215D__u2042_();
                     joinrecoveredValue220: {
               if (arg0 <= 1) {
                        
                        break joinrecoveredValue220;
                     } else {
                        com.spire.presentation.packages.sprrhf[] recoveredValue222 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2046_;
                        int recoveredValue223 = (arg0 - 1);
                        int recoveredValue224 = (recoveredValue223 - 1);
                        com.spire.presentation.packages.sprrhf[] recoveredValue225 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2046_;
                        int recoveredValue226 = (arg0 - 1);
                        int recoveredValue227 = (recoveredValue226 - 1);
                        com.spire.presentation.packages.sprrhf recoveredValue228 = recoveredValue225[recoveredValue227];
                        com.spire.presentation.packages.sprrhf recoveredValue229 = ((com.spire.presentation.packages.sprrhf)(recoveredValue228)).spr_u2553__u2042_();
                        ((java.lang.Object[])(recoveredValue222))[recoveredValue224] = recoveredValue229;
                        
                        break joinrecoveredValue220;
                     }
                     }
                     com.spire.presentation.packages.sprrhf[] recoveredValue231 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AC_;
                     int recoveredValue232 = (arg0 - 1);
                     com.spire.presentation.packages.sprrhf[] recoveredValue233 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AC_;
                     int recoveredValue234 = (arg0 - 1);
                     com.spire.presentation.packages.sprrhf recoveredValue235 = recoveredValue233[recoveredValue234];
                     com.spire.presentation.packages.sprrhf recoveredValue236 = ((com.spire.presentation.packages.sprrhf)(recoveredValue235)).spr_u2553__u2042_();
                     ((java.lang.Object[])(recoveredValue231))[recoveredValue232] = recoveredValue236;
                     int[] recoveredValue237 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
                     int recoveredValue238 = (arg0 - 1);
                     int recoveredValue239 = recoveredValue237[recoveredValue238];
                     joinrecoveredValue240: {
               if (recoveredValue239 < 0) {
                        
                        break joinrecoveredValue240;
                     } else {
                        com.spire.presentation.packages.sprrhf[] recoveredValue242 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
                        int recoveredValue243 = (arg0 - 1);
                        com.spire.presentation.packages.sprrhf[] recoveredValue244 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
                        int recoveredValue245 = (arg0 - 1);
                        com.spire.presentation.packages.sprrhf recoveredValue246 = recoveredValue244[recoveredValue245];
                        com.spire.presentation.packages.sprrhf recoveredValue247 = ((com.spire.presentation.packages.sprrhf)(recoveredValue246)).spr_u2553__u2042_();
                        ((java.lang.Object[])(recoveredValue242))[recoveredValue243] = recoveredValue247;
                        com.spire.presentation.packages.sprrhf[] recoveredValue248 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
                        int recoveredValue249 = (arg0 - 1);
                        com.spire.presentation.packages.sprrhf recoveredValue250 = recoveredValue248[recoveredValue249];
                        byte[] recoveredValue251 = ((com.spire.presentation.packages.sprrhf)(recoveredValue250)).spr_u25A4__u2042_();
                        byte[] recoveredValue252 = recoveredValue251;
                        tryExitrecoveredValue253: {
                  tryExitrecoveredValue254: {
                  try {
                           com.spire.presentation.packages.sprkff[][] recoveredValue255 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                           int recoveredValue256 = (arg0 - 1);
                           com.spire.presentation.packages.sprkff[] recoveredValue257 = recoveredValue255[recoveredValue256];
                           int[] recoveredValue258 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
                           int recoveredValue259 = (arg0 - 1);
                           int recoveredValue260 = recoveredValue258[recoveredValue259];
                           com.spire.presentation.packages.sprkff recoveredValue261 = recoveredValue257[recoveredValue260];
                           com.spire.presentation.packages.spraze recoveredValue262 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                           ((com.spire.presentation.packages.sprkff)(recoveredValue261)).spr_u2551__u222D_((com.spire.presentation.packages.spraze)(recoveredValue262), (byte[])(recoveredValue252));
                           com.spire.presentation.packages.sprkff[][] recoveredValue263 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                           int recoveredValue264 = (arg0 - 1);
                           com.spire.presentation.packages.sprkff[] recoveredValue265 = recoveredValue263[recoveredValue264];
                           int[] recoveredValue266 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
                           int recoveredValue267 = (arg0 - 1);
                           int recoveredValue268 = recoveredValue266[recoveredValue267];
                           com.spire.presentation.packages.sprkff recoveredValue269 = recoveredValue265[recoveredValue268];
                           boolean recoveredValue270 = ((com.spire.presentation.packages.sprkff)(recoveredValue269)).spr_u2500__u203B_();
                           if ((recoveredValue270 ? 1 : 0) == 0) {
                              
                              break tryExitrecoveredValue254;
                           } else {
                              
                              break tryExitrecoveredValue253;
                           }
                        } catch (java.lang.Exception recoveredValue273) {
                           java.io.PrintStream recoveredValue274 = java.lang.System.out;
                           ((java.io.PrintStream)(recoveredValue274)).println((java.lang.Object)(recoveredValue273));
                           
                           break tryExitrecoveredValue254;
                        }
                        }
                        
                        break joinrecoveredValue240;
                  
                        }
                        
                        break joinrecoveredValue240;
                     }
                     }
                     this.spr_u258F__u2042_((int)(arg0));
                     byte[][] recoveredValue278 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2042_;
                     int recoveredValue279 = (arg0 - 1);
                     com.spire.presentation.packages.sprogf[] recoveredValue280 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AE_;
                     int recoveredValue281 = (arg0 - 1);
                     com.spire.presentation.packages.sprogf recoveredValue282 = recoveredValue280[recoveredValue281];
                     byte[] recoveredValue283 = ((com.spire.presentation.packages.sprogf)(recoveredValue282)).spr_u257E__u2042_();
                     ((java.lang.Object[])(recoveredValue278))[recoveredValue279] = recoveredValue283;
                     int recoveredValue284 = 0;
                     int recoveredValue285 = (int)(recoveredValue284);
                     int recoveredValue286 = (int)(0);
                     looprecoveredValue287: while (true) {
                        int[] recoveredValue288 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A9_;
                        int recoveredValue289 = recoveredValue288[arg0];
                        int[] recoveredValue290 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE34_;
                        int recoveredValue291 = recoveredValue290[arg0];
                        int recoveredValue292 = (recoveredValue289 - recoveredValue291);
                        if (recoveredValue286 >= recoveredValue292) {
                           int recoveredValue293 = 0;
                           int recoveredValue294 = (int)(recoveredValue293);
                           int recoveredValue295 = (int)(0);
                           looprecoveredValue296: while (true) {
                              int[] recoveredValue297 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A9_;
                              int recoveredValue298 = recoveredValue297[arg0];
                              if (recoveredValue295 >= recoveredValue298) {
                                 int recoveredValue299 = 0;
                                 int recoveredValue300 = (int)(recoveredValue299);
                                 int recoveredValue301 = (int)(0);
                                 looprecoveredValue302: while (true) {
                                    int[] recoveredValue303 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE34_;
                                    int recoveredValue304 = recoveredValue303[arg0];
                                    int recoveredValue305 = (recoveredValue304 - 1);
                                    if (recoveredValue301 >= recoveredValue305) {
                                       java.util.Vector[] recoveredValue306 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE3C_;
                                       java.util.Vector[] recoveredValue307 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2020_;
                                       int recoveredValue308 = (arg0 - 1);
                                       java.util.Vector recoveredValue309 = recoveredValue307[recoveredValue308];
                                       ((java.lang.Object[])(recoveredValue306))[arg0] = recoveredValue309;
                                       java.util.Vector[] recoveredValue310 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2020_;
                                       int recoveredValue311 = (arg0 - 1);
                                       com.spire.presentation.packages.sprgze[] recoveredValue312 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
                                       int recoveredValue313 = (arg0 - 1);
                                       com.spire.presentation.packages.sprgze recoveredValue314 = recoveredValue312[recoveredValue313];
                                       java.util.Vector recoveredValue315 = ((com.spire.presentation.packages.sprgze)(recoveredValue314)).spr_u2550__u2042_();
                                       ((java.lang.Object[])(recoveredValue310))[recoveredValue311] = recoveredValue315;
                                       byte[][] recoveredValue316 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224C_;
                                       int recoveredValue317 = (arg0 - 1);
                                       com.spire.presentation.packages.sprgze[] recoveredValue318 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
                                       int recoveredValue319 = (arg0 - 1);
                                       com.spire.presentation.packages.sprgze recoveredValue320 = recoveredValue318[recoveredValue319];
                                       byte[] recoveredValue321 = ((com.spire.presentation.packages.sprgze)(recoveredValue320)).spr_u2531__u2042_();
                                       ((java.lang.Object[])(recoveredValue316))[recoveredValue317] = recoveredValue321;
                                       int recoveredValue322 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                                       byte[] recoveredValue323 = new byte[recoveredValue322];
                                       byte[] recoveredValue324 = recoveredValue323;
                                       int recoveredValue325 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                                       byte[] recoveredValue326 = new byte[recoveredValue325];
                                       byte[] recoveredValue327 = recoveredValue326;
                                       byte[][] recoveredValue328 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2023_;
                                       int recoveredValue329 = (arg0 - 1);
                                       byte[] recoveredValue330 = recoveredValue328[recoveredValue329];
                                       int recoveredValue331 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                                       java.lang.System.arraycopy((java.lang.Object)(recoveredValue330), (int)(0), (java.lang.Object)(recoveredValue327), (int)(0), (int)(recoveredValue331));
                                       com.spire.presentation.packages.spraze recoveredValue332 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                                       byte[] recoveredValue333 = ((com.spire.presentation.packages.spraze)(recoveredValue332)).spr_u250A__u203B_((byte[])(recoveredValue327));
                                       byte[] recoveredValue334 = recoveredValue333;
                                       com.spire.presentation.packages.spraze recoveredValue335 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                                       byte[] recoveredValue336 = ((com.spire.presentation.packages.spraze)(recoveredValue335)).spr_u250A__u203B_((byte[])(recoveredValue327));
                                       byte[] recoveredValue337 = recoveredValue336;
                                       com.spire.presentation.packages.spraze recoveredValue338 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                                       byte[] recoveredValue339 = ((com.spire.presentation.packages.spraze)(recoveredValue338)).spr_u250A__u203B_((byte[])(recoveredValue327));
                                       byte[] recoveredValue340 = recoveredValue339;
                                       com.spire.presentation.packages.sprogf[] recoveredValue341 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AE_;
                                       int recoveredValue342 = (arg0 - 1);
                                       com.spire.presentation.packages.sprogf recoveredValue343 = recoveredValue341[recoveredValue342];
                                       byte[][] recoveredValue344 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224C_;
                                       int recoveredValue345 = (arg0 - 1);
                                       byte[] recoveredValue346 = recoveredValue344[recoveredValue345];
                                       ((com.spire.presentation.packages.sprogf)(recoveredValue343)).spr_u252B__u2042_((byte[])(recoveredValue340), (byte[])(recoveredValue346));
                                       int recoveredValue347 = (arg0 - 1);
                                       this.spr_uFE34__u203B_((int)(recoveredValue347));
                                       return;
                                    } else {
                                       java.util.Vector[][] recoveredValue348 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u232C_;
                                       java.util.Vector[] recoveredValue349 = recoveredValue348[arg0];
                                       java.util.Vector[][] recoveredValue350 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2018_;
                                       int recoveredValue351 = (arg0 - 1);
                                       java.util.Vector[] recoveredValue352 = recoveredValue350[recoveredValue351];
                                       java.util.Vector recoveredValue353 = recoveredValue352[recoveredValue300];
                                       ((java.lang.Object[])(recoveredValue349))[recoveredValue300] = recoveredValue353;
                                       java.util.Vector[][] recoveredValue354 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2018_;
                                       int recoveredValue355 = (arg0 - 1);
                                       java.util.Vector[] recoveredValue356 = recoveredValue354[recoveredValue355];
                                       com.spire.presentation.packages.sprgze[] recoveredValue357 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
                                       int recoveredValue358 = (arg0 - 1);
                                       com.spire.presentation.packages.sprgze recoveredValue359 = recoveredValue357[recoveredValue358];
                                       java.util.Vector[] recoveredValue360 = ((com.spire.presentation.packages.sprgze)(recoveredValue359)).spr_u25A8__u2042_();
                                       java.util.Vector recoveredValue361 = recoveredValue360[recoveredValue300];
                                       int recoveredValue362 = recoveredValue300 + (1);
                                       ((java.lang.Object[])(recoveredValue356))[recoveredValue300] = recoveredValue361;
                                       int recoveredValue363 = (int)(recoveredValue362);
                                       int recoveredValue364 = (int)(recoveredValue362);
                                       recoveredValue300 = recoveredValue363;
                                       recoveredValue301 = recoveredValue364;
                                       continue looprecoveredValue302;
                                    }
                                 }
                              } else {
                                 byte[][][] recoveredValue365 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2019_;
                                 int recoveredValue366 = (arg0 - 1);
                                 byte[][] recoveredValue367 = recoveredValue365[recoveredValue366];
                                 byte[] recoveredValue368 = recoveredValue367[recoveredValue294];
                                 byte[][][] recoveredValue369 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u203C_;
                                 byte[][] recoveredValue370 = recoveredValue369[arg0];
                                 byte[] recoveredValue371 = recoveredValue370[recoveredValue294];
                                 int recoveredValue372 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue368), (int)(0), (java.lang.Object)(recoveredValue371), (int)(0), (int)(recoveredValue372));
                                 com.spire.presentation.packages.sprgze[] recoveredValue373 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
                                 int recoveredValue374 = (arg0 - 1);
                                 com.spire.presentation.packages.sprgze recoveredValue375 = recoveredValue373[recoveredValue374];
                                 byte[][] recoveredValue376 = ((com.spire.presentation.packages.sprgze)(recoveredValue375)).spr_u2526__u203B_();
                                 byte[] recoveredValue377 = recoveredValue376[recoveredValue294];
                                 byte[][][] recoveredValue378 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2019_;
                                 int recoveredValue379 = (arg0 - 1);
                                 byte[][] recoveredValue380 = recoveredValue378[recoveredValue379];
                                 byte[] recoveredValue381 = recoveredValue380[recoveredValue294];
                                 int recoveredValue382 = recoveredValue294 + (1);
                                 int recoveredValue383 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue377), (int)(0), (java.lang.Object)(recoveredValue381), (int)(0), (int)(recoveredValue383));
                                 int recoveredValue384 = (int)(recoveredValue382);
                                 int recoveredValue385 = (int)(recoveredValue382);
                                 recoveredValue294 = recoveredValue384;
                                 recoveredValue295 = recoveredValue385;
                                 continue looprecoveredValue296;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprkff[][] recoveredValue386 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                           com.spire.presentation.packages.sprkff[] recoveredValue387 = recoveredValue386[arg0];
                           com.spire.presentation.packages.sprkff[][] recoveredValue388 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2026_;
                           int recoveredValue389 = (arg0 - 1);
                           com.spire.presentation.packages.sprkff[] recoveredValue390 = recoveredValue388[recoveredValue389];
                           com.spire.presentation.packages.sprkff recoveredValue391 = recoveredValue390[recoveredValue285];
                           ((java.lang.Object[])(recoveredValue387))[recoveredValue285] = recoveredValue391;
                           com.spire.presentation.packages.sprkff[][] recoveredValue392 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2026_;
                           int recoveredValue393 = (arg0 - 1);
                           com.spire.presentation.packages.sprkff[] recoveredValue394 = recoveredValue392[recoveredValue393];
                           com.spire.presentation.packages.sprgze[] recoveredValue395 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
                           int recoveredValue396 = (arg0 - 1);
                           com.spire.presentation.packages.sprgze recoveredValue397 = recoveredValue395[recoveredValue396];
                           com.spire.presentation.packages.sprkff[] recoveredValue398 = ((com.spire.presentation.packages.sprgze)(recoveredValue397)).spr_u2520__u203B_();
                           com.spire.presentation.packages.sprkff recoveredValue399 = recoveredValue398[recoveredValue285];
                           int recoveredValue400 = recoveredValue285 + (1);
                           ((java.lang.Object[])(recoveredValue394))[recoveredValue285] = recoveredValue399;
                           int recoveredValue401 = (int)(recoveredValue400);
                           int recoveredValue402 = (int)(recoveredValue400);
                           recoveredValue285 = recoveredValue401;
                           recoveredValue286 = recoveredValue402;
                           continue looprecoveredValue287;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u233A__u203B_(int arg0) {
      this.spr_u2542__u203B_((int)(arg0));
      joinrecoveredValue0: {
if (arg0 <= 0) {
         
         break joinrecoveredValue0;
      } else {
         joinrecoveredValue2: {
   if (arg0 <= 1) {
            
            break joinrecoveredValue2;
         } else {
            com.spire.presentation.packages.sprrhf[] recoveredValue4 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2046_;
            int recoveredValue5 = (arg0 - 1);
            int recoveredValue6 = (recoveredValue5 - 1);
            com.spire.presentation.packages.sprrhf[] recoveredValue7 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2046_;
            int recoveredValue8 = (arg0 - 1);
            int recoveredValue9 = (recoveredValue8 - 1);
            com.spire.presentation.packages.sprrhf recoveredValue10 = recoveredValue7[recoveredValue9];
            com.spire.presentation.packages.sprrhf recoveredValue11 = ((com.spire.presentation.packages.sprrhf)(recoveredValue10)).spr_u2553__u2042_();
            ((java.lang.Object[])(recoveredValue4))[recoveredValue6] = recoveredValue11;
            
            break joinrecoveredValue2;
         }
         }
         com.spire.presentation.packages.sprrhf[] recoveredValue13 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AC_;
         int recoveredValue14 = (arg0 - 1);
         com.spire.presentation.packages.sprrhf[] recoveredValue15 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AC_;
         int recoveredValue16 = (arg0 - 1);
         com.spire.presentation.packages.sprrhf recoveredValue17 = recoveredValue15[recoveredValue16];
         com.spire.presentation.packages.sprrhf recoveredValue18 = ((com.spire.presentation.packages.sprrhf)(recoveredValue17)).spr_u2553__u2042_();
         ((java.lang.Object[])(recoveredValue13))[recoveredValue14] = recoveredValue18;
         int recoveredValue19 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u21C7__u203B_((int)(arg0));
         int recoveredValue20 = (recoveredValue19 * 2);
         double recoveredValue21 = (double)(recoveredValue20);
         int[] recoveredValue22 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A9_;
         int recoveredValue23 = (arg0 - 1);
         int recoveredValue24 = recoveredValue22[recoveredValue23];
         int[] recoveredValue25 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE34_;
         int recoveredValue26 = (arg0 - 1);
         int recoveredValue27 = recoveredValue25[recoveredValue26];
         int recoveredValue28 = (recoveredValue24 - recoveredValue27);
         double recoveredValue29 = (double)(recoveredValue28);
         double recoveredValue30 = (recoveredValue21 / recoveredValue29);
         double recoveredValue31 = java.lang.Math.floor((double)(recoveredValue30));
         int recoveredValue32 = (int)(recoveredValue31);
         int recoveredValue33 = recoveredValue32;
         int[] recoveredValue34 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00B6_;
         int recoveredValue35 = recoveredValue34[arg0];
         int recoveredValue36 = (recoveredValue35 % recoveredValue33);
         joinrecoveredValue37: {
   if (recoveredValue36 != 1) {
            int[] recoveredValue38 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
            int recoveredValue39 = (arg0 - 1);
            int recoveredValue40 = recoveredValue38[recoveredValue39];
            joinrecoveredValue41: {
      if (recoveredValue40 < 0) {
               
               break joinrecoveredValue41;
            } else {
               com.spire.presentation.packages.sprrhf[] recoveredValue43 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
               int recoveredValue44 = (arg0 - 1);
               com.spire.presentation.packages.sprrhf[] recoveredValue45 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
               int recoveredValue46 = (arg0 - 1);
               com.spire.presentation.packages.sprrhf recoveredValue47 = recoveredValue45[recoveredValue46];
               com.spire.presentation.packages.sprrhf recoveredValue48 = ((com.spire.presentation.packages.sprrhf)(recoveredValue47)).spr_u2553__u2042_();
               ((java.lang.Object[])(recoveredValue43))[recoveredValue44] = recoveredValue48;
               
               break joinrecoveredValue41;
            }
            }
            
            break joinrecoveredValue37;
         } else {
            int[] recoveredValue51 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00B6_;
            int recoveredValue52 = recoveredValue51[arg0];
            joinrecoveredValue53: {
      if (recoveredValue52 <= 1) {
               
               break joinrecoveredValue53;
            } else {
               int[] recoveredValue55 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
               int recoveredValue56 = (arg0 - 1);
               int recoveredValue57 = recoveredValue55[recoveredValue56];
               if (recoveredValue57 < 0) {
                  
                  break joinrecoveredValue53;
               } else {
                  com.spire.presentation.packages.sprrhf[] recoveredValue59 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
                  int recoveredValue60 = (arg0 - 1);
                  com.spire.presentation.packages.sprrhf recoveredValue61 = recoveredValue59[recoveredValue60];
                  byte[] recoveredValue62 = ((com.spire.presentation.packages.sprrhf)(recoveredValue61)).spr_u25A4__u2042_();
                  byte[] recoveredValue63 = recoveredValue62;
                  tryExitrecoveredValue64: {
            tryExitrecoveredValue65: {
            try {
                     com.spire.presentation.packages.sprkff[][] recoveredValue66 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                     int recoveredValue67 = (arg0 - 1);
                     com.spire.presentation.packages.sprkff[] recoveredValue68 = recoveredValue66[recoveredValue67];
                     int[] recoveredValue69 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
                     int recoveredValue70 = (arg0 - 1);
                     int recoveredValue71 = recoveredValue69[recoveredValue70];
                     com.spire.presentation.packages.sprkff recoveredValue72 = recoveredValue68[recoveredValue71];
                     com.spire.presentation.packages.spraze recoveredValue73 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                     ((com.spire.presentation.packages.sprkff)(recoveredValue72)).spr_u2551__u222D_((com.spire.presentation.packages.spraze)(recoveredValue73), (byte[])(recoveredValue63));
                     com.spire.presentation.packages.sprkff[][] recoveredValue74 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                     int recoveredValue75 = (arg0 - 1);
                     com.spire.presentation.packages.sprkff[] recoveredValue76 = recoveredValue74[recoveredValue75];
                     int[] recoveredValue77 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
                     int recoveredValue78 = (arg0 - 1);
                     int recoveredValue79 = recoveredValue77[recoveredValue78];
                     com.spire.presentation.packages.sprkff recoveredValue80 = recoveredValue76[recoveredValue79];
                     boolean recoveredValue81 = ((com.spire.presentation.packages.sprkff)(recoveredValue80)).spr_u2500__u203B_();
                     if ((recoveredValue81 ? 1 : 0) == 0) {
                        
                        break tryExitrecoveredValue65;
                     } else {
                        
                        break tryExitrecoveredValue64;
                     }
                  } catch (java.lang.Exception recoveredValue84) {
                     java.io.PrintStream recoveredValue85 = java.lang.System.out;
                     ((java.io.PrintStream)(recoveredValue85)).println((java.lang.Object)(recoveredValue84));
                     
                     break tryExitrecoveredValue65;
                  }
                  }
                  
                  break joinrecoveredValue53;
            
                  }
                  
                  break joinrecoveredValue53;
               }
            }
            }
            int[] recoveredValue89 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
            int recoveredValue90 = (arg0 - 1);
            int recoveredValue91 = (arg0 - 1);
            int recoveredValue92 = this.spr_u2440__u203B_((int)(recoveredValue91));
            recoveredValue89[recoveredValue90] = recoveredValue92;
            int[] recoveredValue93 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
            int recoveredValue94 = (arg0 - 1);
            int recoveredValue95 = recoveredValue93[recoveredValue94];
            if (recoveredValue95 < 0) {
               
               break joinrecoveredValue37;
            } else {
               com.spire.presentation.packages.sprkff[][] recoveredValue97 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
               int recoveredValue98 = (arg0 - 1);
               com.spire.presentation.packages.sprkff[] recoveredValue99 = recoveredValue97[recoveredValue98];
               int[] recoveredValue100 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
               int recoveredValue101 = (arg0 - 1);
               int recoveredValue102 = recoveredValue100[recoveredValue101];
               com.spire.presentation.packages.sprkff recoveredValue103 = recoveredValue99[recoveredValue102];
               byte[] recoveredValue104 = ((com.spire.presentation.packages.sprkff)(recoveredValue103)).spr_u2536__u2042_();
               byte[] recoveredValue105 = recoveredValue104;
               com.spire.presentation.packages.sprrhf[] recoveredValue106 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
               int recoveredValue107 = (arg0 - 1);
               com.spire.presentation.packages.sprrhf recoveredValue114 = new com.spire.presentation.packages.sprrhf((com.spire.presentation.packages.sprgf)((((com.spire.presentation.packages.spryf)((((com.spire.presentation.packages.sprbcf)(this)).spr_u2031_))).spr_u2500_())), (int)(((((com.spire.presentation.packages.sprbcf)(this)).spr_u201C_)[((arg0 - 1))])), (int)(recoveredValue33), (byte[])(recoveredValue105));
               ((java.lang.Object[])(recoveredValue106))[recoveredValue107] = recoveredValue114;
               com.spire.presentation.packages.sprrhf[] recoveredValue115 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
               int recoveredValue116 = (arg0 - 1);
               com.spire.presentation.packages.sprrhf[] recoveredValue117 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2013_;
               int recoveredValue118 = (arg0 - 1);
               com.spire.presentation.packages.sprrhf recoveredValue119 = recoveredValue117[recoveredValue118];
               com.spire.presentation.packages.sprrhf recoveredValue120 = ((com.spire.presentation.packages.sprrhf)(recoveredValue119)).spr_u2553__u2042_();
               ((java.lang.Object[])(recoveredValue115))[recoveredValue116] = recoveredValue120;
               
               break joinrecoveredValue37;
            }
         }
         }
         com.spire.presentation.packages.sprogf[] recoveredValue122 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AE_;
         int recoveredValue123 = (arg0 - 1);
         com.spire.presentation.packages.sprogf recoveredValue124 = recoveredValue122[recoveredValue123];
         boolean recoveredValue125 = ((com.spire.presentation.packages.sprogf)(recoveredValue124)).spr_u215D__u2042_();
         int[] recoveredValue126 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00B6_;
         int recoveredValue127 = recoveredValue126[arg0];
         joinrecoveredValue128: {
   if (recoveredValue127 != 1) {
            
            break joinrecoveredValue128;
         } else {
            com.spire.presentation.packages.sprgze[] recoveredValue130 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
            int recoveredValue131 = (arg0 - 1);
            com.spire.presentation.packages.sprgze recoveredValue132 = recoveredValue130[recoveredValue131];
            java.util.Vector recoveredValue134 = new java.util.Vector();
            ((com.spire.presentation.packages.sprgze)(recoveredValue132)).spr_u232E__u203B_((java.util.Vector)(recoveredValue134));
            
            break joinrecoveredValue128;
         }
         }
         this.spr_u258F__u2042_((int)(arg0));
         
         break joinrecoveredValue0;
      }
      }
      return;
   }

   private void spr_u258F__u2042_(int arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spraze recoveredValue3 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
      byte[][] recoveredValue4 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE3B_;
      int recoveredValue5 = (arg0 - 1);
      byte[] recoveredValue6 = recoveredValue4[recoveredValue5];
      byte[] recoveredValue7 = ((com.spire.presentation.packages.spraze)(recoveredValue3)).spr_u250A__u203B_((byte[])(recoveredValue6));
      byte[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2022_;
      int recoveredValue10 = (recoveredValue9 - 1);
      if (!(arg0 != recoveredValue10)) {
         com.spire.presentation.packages.sprixe recoveredValue16 = new com.spire.presentation.packages.sprixe((byte[])(recoveredValue8), (com.spire.presentation.packages.sprgf)((((com.spire.presentation.packages.spryf)((((com.spire.presentation.packages.sprbcf)(this)).spr_u2031_))).spr_u2500_())), (int)(((((com.spire.presentation.packages.sprbcf)(this)).spr_u201C_)[arg0])));
         com.spire.presentation.packages.sprixe recoveredValue17 = recoveredValue16;
         com.spire.presentation.packages.sprgze[] recoveredValue18 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
         int recoveredValue19 = (arg0 - 1);
         com.spire.presentation.packages.sprgze recoveredValue20 = recoveredValue18[recoveredValue19];
         byte[][] recoveredValue21 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE3B_;
         int recoveredValue22 = (arg0 - 1);
         byte[] recoveredValue23 = recoveredValue21[recoveredValue22];
         byte[] recoveredValue24 = ((com.spire.presentation.packages.sprixe)(recoveredValue17)).spr_u2157_();
         ((com.spire.presentation.packages.sprgze)(recoveredValue20)).spr_u322F__u20E0__u2042_((byte[])(recoveredValue23), (byte[])(recoveredValue24));
         return;
      }
      com.spire.presentation.packages.sprgze[] recoveredValue25 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u224B_;
      int recoveredValue26 = (arg0 - 1);
      com.spire.presentation.packages.sprgze recoveredValue27 = recoveredValue25[recoveredValue26];
      byte[][] recoveredValue28 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE3B_;
      int recoveredValue29 = (arg0 - 1);
      byte[] recoveredValue30 = recoveredValue28[recoveredValue29];
      com.spire.presentation.packages.sprrhf[] recoveredValue31 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2046_;
      int recoveredValue32 = (arg0 - 1);
      com.spire.presentation.packages.sprrhf recoveredValue33 = recoveredValue31[recoveredValue32];
      byte[] recoveredValue34 = ((com.spire.presentation.packages.sprrhf)(recoveredValue33)).spr_u25A4__u2042_();
      ((com.spire.presentation.packages.sprgze)(recoveredValue27)).spr_u322F__u20E0__u2042_((byte[])(recoveredValue30), (byte[])(recoveredValue34));
      com.spire.presentation.packages.sprrhf[] recoveredValue35 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2046_;
      int recoveredValue36 = (arg0 - 1);
      com.spire.presentation.packages.sprrhf recoveredValue37 = recoveredValue35[recoveredValue36];
      byte[][] recoveredValue38 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE3B_;
      int recoveredValue39 = (arg0 - 1);
      byte[] recoveredValue40 = recoveredValue38[recoveredValue39];
      ((com.spire.presentation.packages.sprrhf)(recoveredValue37)).spr_u2546__u203B_((byte[])(recoveredValue40));
      return;
   }

   private int spr_u2440__u203B_(int arg0) {
      int recoveredValue0 = -1;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int[] recoveredValue6 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A9_;
         int recoveredValue7 = recoveredValue6[arg0];
         int[] recoveredValue8 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE34_;
         int recoveredValue9 = recoveredValue8[arg0];
         int recoveredValue10 = (recoveredValue7 - recoveredValue9);
         if (recoveredValue4 >= recoveredValue10) {
            return (int)(recoveredValue2);
         } else {
            com.spire.presentation.packages.sprkff[][] recoveredValue11 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
            com.spire.presentation.packages.sprkff[] recoveredValue12 = recoveredValue11[arg0];
            com.spire.presentation.packages.sprkff recoveredValue13 = recoveredValue12[recoveredValue3];
            boolean recoveredValue14 = ((com.spire.presentation.packages.sprkff)(recoveredValue13)).spr_u222F__u203B_();
            int recoveredValue35;
            joinrecoveredValue15: {
      if ((recoveredValue14 ? 1 : 0) == 0) {
               recoveredValue35 = (int)(recoveredValue2);
               break joinrecoveredValue15;
            } else {
               com.spire.presentation.packages.sprkff[][] recoveredValue17 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
               com.spire.presentation.packages.sprkff[] recoveredValue18 = recoveredValue17[arg0];
               com.spire.presentation.packages.sprkff recoveredValue19 = recoveredValue18[recoveredValue3];
               boolean recoveredValue20 = ((com.spire.presentation.packages.sprkff)(recoveredValue19)).spr_u2500__u203B_();
               if ((recoveredValue20 ? 1 : 0) != 0) {
                  recoveredValue35 = (int)(recoveredValue2);
                  break joinrecoveredValue15;
               } else {
                  if (recoveredValue2 != -1) {
                     com.spire.presentation.packages.sprkff[][] recoveredValue22 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                     com.spire.presentation.packages.sprkff[] recoveredValue23 = recoveredValue22[arg0];
                     com.spire.presentation.packages.sprkff recoveredValue24 = recoveredValue23[recoveredValue3];
                     int recoveredValue25 = ((com.spire.presentation.packages.sprkff)(recoveredValue24)).spr_u2525__u2042_();
                     com.spire.presentation.packages.sprkff[][] recoveredValue26 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                     com.spire.presentation.packages.sprkff[] recoveredValue27 = recoveredValue26[arg0];
                     com.spire.presentation.packages.sprkff recoveredValue28 = recoveredValue27[recoveredValue2];
                     int recoveredValue29 = ((com.spire.presentation.packages.sprkff)(recoveredValue28)).spr_u2525__u2042_();
                     if (recoveredValue25 >= recoveredValue29) {
                        recoveredValue35 = (int)(recoveredValue2);
                        break joinrecoveredValue15;
                     } else {
                        int recoveredValue31 = recoveredValue3;
                        recoveredValue35 = (int)(recoveredValue31);
                        break joinrecoveredValue15;
                     }
                  } else {
                     int recoveredValue33 = recoveredValue3;
                     recoveredValue35 = (int)(recoveredValue33);
                     break joinrecoveredValue15;
                  }
               }
            }
            }
            int recoveredValue36 = recoveredValue3 + (1);
            int recoveredValue37 = (int)(recoveredValue35);
            int recoveredValue38 = (int)(recoveredValue36);
            int recoveredValue39 = (int)(recoveredValue36);
            recoveredValue2 = recoveredValue37;
            recoveredValue3 = recoveredValue38;
            recoveredValue4 = recoveredValue39;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u2542__u203B_(int arg0) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00B6_;
      int recoveredValue1 = recoveredValue0[arg0];
      int recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A9_;
      int recoveredValue4 = recoveredValue3[arg0];
      int recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFE34_;
      int recoveredValue7 = recoveredValue6[arg0];
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         int recoveredValue13 = (recoveredValue5 - recoveredValue8);
         if (recoveredValue11 >= recoveredValue13) {
            int recoveredValue14 = this.spr_u2502__u2042_((int)(recoveredValue2));
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
            byte[] recoveredValue17 = new byte[recoveredValue16];
            byte[] recoveredValue18 = recoveredValue17;
            com.spire.presentation.packages.spraze recoveredValue19 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
            byte[][] recoveredValue20 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2023_;
            byte[] recoveredValue21 = recoveredValue20[arg0];
            byte[] recoveredValue22 = ((com.spire.presentation.packages.spraze)(recoveredValue19)).spr_u250A__u203B_((byte[])(recoveredValue21));
            byte[] recoveredValue23 = recoveredValue22;
            int recoveredValue24 = (recoveredValue15 + 1);
            int recoveredValue25 = (recoveredValue2 >>> recoveredValue24);
            int recoveredValue26 = (recoveredValue25 & 1);
            int recoveredValue27 = recoveredValue26;
            int recoveredValue28 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
            byte[] recoveredValue29 = new byte[recoveredValue28];
            byte[] recoveredValue30 = recoveredValue29;
            int recoveredValue31 = (recoveredValue5 - 1);
            joinrecoveredValue32: {
      if (recoveredValue15 >= recoveredValue31) {
               
               break joinrecoveredValue32;
            } else {
               if (recoveredValue27 != 0) {
                  
                  break joinrecoveredValue32;
               } else {
                  byte[][][] recoveredValue35 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u203C_;
                  byte[][] recoveredValue36 = recoveredValue35[arg0];
                  byte[] recoveredValue37 = recoveredValue36[recoveredValue15];
                  int recoveredValue38 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue37), (int)(0), (java.lang.Object)(recoveredValue30), (int)(0), (int)(recoveredValue38));
                  
                  break joinrecoveredValue32;
               }
            }
            }
            int recoveredValue40 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
            byte[] recoveredValue41 = new byte[recoveredValue40];
            byte[] recoveredValue42 = recoveredValue41;
            if (recoveredValue15 != 0) {
               int recoveredValue43 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
               int recoveredValue44 = (recoveredValue43 << 1);
               byte[] recoveredValue45 = new byte[recoveredValue44];
               byte[] recoveredValue46 = recoveredValue45;
               byte[][][] recoveredValue47 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u203C_;
               byte[][] recoveredValue48 = recoveredValue47[arg0];
               int recoveredValue49 = (recoveredValue15 - 1);
               byte[] recoveredValue50 = recoveredValue48[recoveredValue49];
               int recoveredValue51 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue50), (int)(0), (java.lang.Object)(recoveredValue46), (int)(0), (int)(recoveredValue51));
               byte[][][] recoveredValue52 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2030_;
               byte[][] recoveredValue53 = recoveredValue52[arg0];
               int recoveredValue54 = (recoveredValue15 - 1);
               int recoveredValue55 = (recoveredValue54 / 2);
               double recoveredValue56 = (double)(recoveredValue55);
               double recoveredValue57 = java.lang.Math.floor((double)(recoveredValue56));
               int recoveredValue58 = (int)(recoveredValue57);
               byte[] recoveredValue59 = recoveredValue53[recoveredValue58];
               int recoveredValue60 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
               int recoveredValue61 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue59), (int)(0), (java.lang.Object)(recoveredValue46), (int)(recoveredValue60), (int)(recoveredValue61));
               com.spire.presentation.packages.sprgf recoveredValue62 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u201D_;
               int recoveredValue63 = recoveredValue46.length;
               ((com.spire.presentation.packages.sprgf)(recoveredValue62)).spr_u2449_((byte[])(recoveredValue46), (int)(0), (int)(recoveredValue63));
               byte[][][] recoveredValue64 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u203C_;
               byte[][] recoveredValue65 = recoveredValue64[arg0];
               com.spire.presentation.packages.sprgf recoveredValue66 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u201D_;
               int recoveredValue67 = ((com.spire.presentation.packages.sprgf)(recoveredValue66)).spr_u2522__uFEFF__u2014_();
               byte[] recoveredValue68 = new byte[recoveredValue67];
               ((java.lang.Object[])(recoveredValue65))[recoveredValue15] = recoveredValue68;
               com.spire.presentation.packages.sprgf recoveredValue69 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u201D_;
               byte[][][] recoveredValue70 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u203C_;
               byte[][] recoveredValue71 = recoveredValue70[arg0];
               byte[] recoveredValue72 = recoveredValue71[recoveredValue15];
               int recoveredValue73 = ((com.spire.presentation.packages.sprgf)(recoveredValue69)).spr_u257E_((byte[])(recoveredValue72), (int)(0));
               int recoveredValue74 = 0;
               int recoveredValue75 = (int)(recoveredValue74);
               int recoveredValue76 = (int)(recoveredValue74);
               looprecoveredValue77: while (true) {
                  if (recoveredValue76 >= recoveredValue15) {
                     int recoveredValue78 = (recoveredValue5 - 1);
                     joinrecoveredValue79: {
               if (recoveredValue15 >= recoveredValue78) {
                        
                        break joinrecoveredValue79;
                     } else {
                        if (recoveredValue27 != 0) {
                           
                           break joinrecoveredValue79;
                        } else {
                           byte[][][] recoveredValue82 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2030_;
                           byte[][] recoveredValue83 = recoveredValue82[arg0];
                           int recoveredValue84 = (recoveredValue15 / 2);
                           double recoveredValue85 = (double)(recoveredValue84);
                           double recoveredValue86 = java.lang.Math.floor((double)(recoveredValue85));
                           int recoveredValue87 = (int)(recoveredValue86);
                           byte[] recoveredValue88 = recoveredValue83[recoveredValue87];
                           int recoveredValue89 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue30), (int)(0), (java.lang.Object)(recoveredValue88), (int)(0), (int)(recoveredValue89));
                           
                           break joinrecoveredValue79;
                        }
                     }
                     }
                     int recoveredValue91 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2022_;
                     int recoveredValue92 = (recoveredValue91 - 1);
                     if (arg0 != recoveredValue92) {
                        int[] recoveredValue93 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
                        int recoveredValue94 = this.spr_u2440__u203B_((int)(arg0));
                        recoveredValue93[arg0] = recoveredValue94;
                        return;
                     } else {
                        int recoveredValue95 = 1;
                        int recoveredValue96 = (int)(recoveredValue95);
                        int recoveredValue97 = (int)(1);
                        looprecoveredValue98: while (true) {
                           int recoveredValue99 = (recoveredValue5 - recoveredValue8);
                           int recoveredValue100 = (recoveredValue99 / 2);
                           if (recoveredValue97 > recoveredValue100) {
                              return;
                           } else {
                              int recoveredValue101 = this.spr_u2440__u203B_((int)(arg0));
                              int recoveredValue102 = recoveredValue101;
                              joinrecoveredValue103: {
                        if (recoveredValue101 < 0) {
                                 
                                 break joinrecoveredValue103;
                              } else {
                                 tryExitrecoveredValue105: {
                           try {
                                    int recoveredValue106 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                                    byte[] recoveredValue107 = new byte[recoveredValue106];
                                    byte[] recoveredValue108 = recoveredValue107;
                                    com.spire.presentation.packages.sprkff[][] recoveredValue109 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                                    com.spire.presentation.packages.sprkff[] recoveredValue110 = recoveredValue109[arg0];
                                    com.spire.presentation.packages.sprkff recoveredValue111 = recoveredValue110[recoveredValue102];
                                    byte[] recoveredValue112 = ((com.spire.presentation.packages.sprkff)(recoveredValue111)).spr_u2536__u2042_();
                                    int recoveredValue113 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                                    java.lang.System.arraycopy((java.lang.Object)(recoveredValue112), (int)(0), (java.lang.Object)(recoveredValue108), (int)(0), (int)(recoveredValue113));
                                    com.spire.presentation.packages.spraze recoveredValue114 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                                    byte[] recoveredValue115 = ((com.spire.presentation.packages.spraze)(recoveredValue114)).spr_u250A__u203B_((byte[])(recoveredValue108));
                                    byte[] recoveredValue116 = recoveredValue115;
                                    com.spire.presentation.packages.sprixe recoveredValue122 = new com.spire.presentation.packages.sprixe((byte[])(recoveredValue116), (com.spire.presentation.packages.sprgf)((((com.spire.presentation.packages.spryf)((((com.spire.presentation.packages.sprbcf)(this)).spr_u2031_))).spr_u2500_())), (int)(((((com.spire.presentation.packages.sprbcf)(this)).spr_u201C_)[arg0])));
                                    byte[] recoveredValue123 = ((com.spire.presentation.packages.sprixe)(recoveredValue122)).spr_u2157_();
                                    byte[] recoveredValue124 = recoveredValue123;
                                    com.spire.presentation.packages.sprkff[][] recoveredValue125 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                                    com.spire.presentation.packages.sprkff[] recoveredValue126 = recoveredValue125[arg0];
                                    com.spire.presentation.packages.sprkff recoveredValue127 = recoveredValue126[recoveredValue102];
                                    com.spire.presentation.packages.spraze recoveredValue128 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                                    ((com.spire.presentation.packages.sprkff)(recoveredValue127)).spr_u2551__u222D_((com.spire.presentation.packages.spraze)(recoveredValue128), (byte[])(recoveredValue124));
                                    
                                    break tryExitrecoveredValue105;
                                 } catch (java.lang.Exception recoveredValue130) {
                                    java.io.PrintStream recoveredValue131 = java.lang.System.out;
                                    ((java.io.PrintStream)(recoveredValue131)).println((java.lang.Object)(recoveredValue130));
                                    
                                    break tryExitrecoveredValue105;
                                 }
                                 }
                                 
                                 break joinrecoveredValue103;
                              }
                              }
                              int recoveredValue134 = recoveredValue96 + (1);
                              int recoveredValue135 = (int)(recoveredValue134);
                              int recoveredValue136 = (int)(recoveredValue134);
                              recoveredValue96 = recoveredValue135;
                              recoveredValue97 = recoveredValue136;
                              continue looprecoveredValue98;
                           }
                        }
                     }
                  } else {
                     int recoveredValue137 = (recoveredValue5 - recoveredValue8);
                     joinrecoveredValue138: {
               if (recoveredValue75 >= recoveredValue137) {
                        
                        break joinrecoveredValue138;
                     } else {
                        com.spire.presentation.packages.sprkff[][] recoveredValue140 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                        com.spire.presentation.packages.sprkff[] recoveredValue141 = recoveredValue140[arg0];
                        com.spire.presentation.packages.sprkff recoveredValue142 = recoveredValue141[recoveredValue75];
                        boolean recoveredValue143 = ((com.spire.presentation.packages.sprkff)(recoveredValue142)).spr_u2500__u203B_();
                        if ((recoveredValue143 ? 1 : 0) == 0) {
                           java.io.PrintStream recoveredValue144 = java.lang.System.err;
                           java.lang.StringBuilder recoveredValue146 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue147 = "\u001dX,O!K:Bi\u0002";
                           java.lang.String recoveredValue148 = com.spire.presentation.packages.spridc.spr_u2156__u201C_((java.lang.String)(recoveredValue147));
                           java.lang.StringBuilder recoveredValue149 = ((java.lang.StringBuilder)(recoveredValue146)).insert((int)(0), (java.lang.String)(recoveredValue148));
                           java.lang.StringBuilder recoveredValue150 = ((java.lang.StringBuilder)(recoveredValue149)).append((int)(arg0));
                           java.lang.String recoveredValue151 = ",";
                           java.lang.StringBuilder recoveredValue152 = ((java.lang.StringBuilder)(recoveredValue150)).append((java.lang.String)(recoveredValue151));
                           java.lang.StringBuilder recoveredValue153 = ((java.lang.StringBuilder)(recoveredValue152)).append((int)(recoveredValue75));
                           java.lang.String recoveredValue154 = "o3(|23 z(z5{#wfd.v(3(v#w#wfz(3\u0007f2{\u0016r2{\u0005|+c3g'g/|(";
                           java.lang.String recoveredValue155 = com.spire.presentation.packages.spryno.spr_u2156__u201C_((java.lang.String)(recoveredValue154));
                           java.lang.StringBuilder recoveredValue156 = ((java.lang.StringBuilder)(recoveredValue153)).append((java.lang.String)(recoveredValue155));
                           java.lang.String recoveredValue157 = ((java.lang.StringBuilder)(recoveredValue156)).toString();
                           ((java.io.PrintStream)(recoveredValue144)).println((java.lang.String)(recoveredValue157));
                           
                           break joinrecoveredValue138;
                        } else {
                           com.spire.presentation.packages.sprkff[][] recoveredValue159 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                           com.spire.presentation.packages.sprkff[] recoveredValue160 = recoveredValue159[arg0];
                           com.spire.presentation.packages.sprkff recoveredValue161 = recoveredValue160[recoveredValue75];
                           byte[] recoveredValue162 = ((com.spire.presentation.packages.sprkff)(recoveredValue161)).spr_u215C__u2042_();
                           byte[][][] recoveredValue163 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u203C_;
                           byte[][] recoveredValue164 = recoveredValue163[arg0];
                           byte[] recoveredValue165 = recoveredValue164[recoveredValue75];
                           int recoveredValue166 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue162), (int)(0), (java.lang.Object)(recoveredValue165), (int)(0), (int)(recoveredValue166));
                           com.spire.presentation.packages.sprkff[][] recoveredValue167 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                           com.spire.presentation.packages.sprkff[] recoveredValue168 = recoveredValue167[arg0];
                           com.spire.presentation.packages.sprkff recoveredValue169 = recoveredValue168[recoveredValue75];
                           ((com.spire.presentation.packages.sprkff)(recoveredValue169)).spr_u2122__u203B_();
                           
                           break joinrecoveredValue138;
                        }
                     }
                     }
                     int recoveredValue171 = (recoveredValue5 - 1);
                     joinrecoveredValue172: {
               if (recoveredValue75 >= recoveredValue171) {
                        
                        break joinrecoveredValue172;
                     } else {
                        int recoveredValue174 = (recoveredValue5 - recoveredValue8);
                        if (recoveredValue75 < recoveredValue174) {
                           
                           break joinrecoveredValue172;
                        } else {
                           java.util.Vector[][] recoveredValue176 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u232C_;
                           java.util.Vector[] recoveredValue177 = recoveredValue176[arg0];
                           int recoveredValue178 = (recoveredValue5 - recoveredValue8);
                           int recoveredValue179 = (recoveredValue75 - recoveredValue178);
                           java.util.Vector recoveredValue180 = recoveredValue177[recoveredValue179];
                           int recoveredValue181 = ((java.util.Vector)(recoveredValue180)).size();
                           if (recoveredValue181 <= 0) {
                              
                              break joinrecoveredValue172;
                           } else {
                              java.util.Vector[][] recoveredValue183 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u232C_;
                              java.util.Vector[] recoveredValue184 = recoveredValue183[arg0];
                              int recoveredValue185 = (recoveredValue5 - recoveredValue8);
                              int recoveredValue186 = (recoveredValue75 - recoveredValue185);
                              java.util.Vector recoveredValue187 = recoveredValue184[recoveredValue186];
                              java.lang.Object recoveredValue188 = ((java.util.Vector)(recoveredValue187)).lastElement();
                              byte[][][] recoveredValue189 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u203C_;
                              byte[][] recoveredValue190 = recoveredValue189[arg0];
                              byte[] recoveredValue191 = recoveredValue190[recoveredValue75];
                              int recoveredValue192 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue188), (int)(0), (java.lang.Object)(recoveredValue191), (int)(0), (int)(recoveredValue192));
                              java.util.Vector[][] recoveredValue193 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u232C_;
                              java.util.Vector[] recoveredValue194 = recoveredValue193[arg0];
                              int recoveredValue195 = (recoveredValue5 - recoveredValue8);
                              int recoveredValue196 = (recoveredValue75 - recoveredValue195);
                              java.util.Vector recoveredValue197 = recoveredValue194[recoveredValue196];
                              java.util.Vector[][] recoveredValue198 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u232C_;
                              java.util.Vector[] recoveredValue199 = recoveredValue198[arg0];
                              int recoveredValue200 = (recoveredValue5 - recoveredValue8);
                              int recoveredValue201 = (recoveredValue75 - recoveredValue200);
                              java.util.Vector recoveredValue202 = recoveredValue199[recoveredValue201];
                              int recoveredValue203 = ((java.util.Vector)(recoveredValue202)).size();
                              int recoveredValue204 = (recoveredValue203 - 1);
                              ((java.util.Vector)(recoveredValue197)).removeElementAt((int)(recoveredValue204));
                              
                              break joinrecoveredValue172;
                           }
                        }
                     }
                     }
                     int recoveredValue206 = (recoveredValue5 - recoveredValue8);
                     joinrecoveredValue207: {
               if (recoveredValue75 >= recoveredValue206) {
                        
                        break joinrecoveredValue207;
                     } else {
                        int recoveredValue209 = (1 << recoveredValue75);
                        int recoveredValue210 = (3 * recoveredValue209);
                        int recoveredValue211 = (recoveredValue2 + recoveredValue210);
                        int recoveredValue212 = recoveredValue211;
                        int[] recoveredValue213 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u232D_;
                        int recoveredValue214 = recoveredValue213[arg0];
                        if (recoveredValue211 >= recoveredValue214) {
                           
                           break joinrecoveredValue207;
                        } else {
                           com.spire.presentation.packages.sprkff[][] recoveredValue216 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                           com.spire.presentation.packages.sprkff[] recoveredValue217 = recoveredValue216[arg0];
                           com.spire.presentation.packages.sprkff recoveredValue218 = recoveredValue217[recoveredValue75];
                           ((com.spire.presentation.packages.sprkff)(recoveredValue218)).spr_u250A__u2018_();
                           
                           break joinrecoveredValue207;
                        }
                     }
                     }
                     int recoveredValue220 = recoveredValue75 + (1);
                     int recoveredValue221 = (int)(recoveredValue220);
                     int recoveredValue222 = (int)(recoveredValue220);
                     recoveredValue75 = recoveredValue221;
                     recoveredValue76 = recoveredValue222;
                     continue looprecoveredValue77;
                  }
               }
            } else {
               int recoveredValue223 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2022_;
               int recoveredValue224 = (recoveredValue223 - 1);
               byte[] recoveredValue251;
               java.lang.Object recoveredValue252;
               byte[] recoveredValue253;
               joinrecoveredValue225: {
         if (arg0 != recoveredValue224) {
                  int recoveredValue226 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                  byte[] recoveredValue227 = new byte[recoveredValue226];
                  byte[] recoveredValue228 = recoveredValue227;
                  byte[][] recoveredValue229 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2023_;
                  byte[] recoveredValue230 = recoveredValue229[arg0];
                  int recoveredValue231 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue230), (int)(0), (java.lang.Object)(recoveredValue228), (int)(0), (int)(recoveredValue231));
                  com.spire.presentation.packages.spraze recoveredValue232 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                  byte[] recoveredValue233 = ((com.spire.presentation.packages.spraze)(recoveredValue232)).spr_u250A__u203B_((byte[])(recoveredValue228));
                  com.spire.presentation.packages.sprrhf[] recoveredValue234 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AC_;
                  com.spire.presentation.packages.sprrhf recoveredValue235 = recoveredValue234[arg0];
                  byte[] recoveredValue236 = ((com.spire.presentation.packages.sprrhf)(recoveredValue235)).spr_u25A4__u2042_();
                  byte[] recoveredValue237 = recoveredValue236;
                  com.spire.presentation.packages.sprrhf[] recoveredValue238 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00AC_;
                  com.spire.presentation.packages.sprrhf recoveredValue239 = recoveredValue238[arg0];
                  ((com.spire.presentation.packages.sprrhf)(recoveredValue239)).spr_u2546__u203B_((byte[])(recoveredValue228));
                  recoveredValue251 = (byte[])(recoveredValue237);
         recoveredValue252 = (java.lang.Object)(recoveredValue228);
         recoveredValue253 = (byte[])(recoveredValue237);
                  break joinrecoveredValue225;
               } else {
                  com.spire.presentation.packages.sprixe recoveredValue246 = new com.spire.presentation.packages.sprixe((byte[])(recoveredValue23), (com.spire.presentation.packages.sprgf)((((com.spire.presentation.packages.spryf)((((com.spire.presentation.packages.sprbcf)(this)).spr_u2031_))).spr_u2500_())), (int)(((((com.spire.presentation.packages.sprbcf)(this)).spr_u201C_)[arg0])));
                  com.spire.presentation.packages.sprixe recoveredValue247 = recoveredValue246;
                  byte[] recoveredValue248 = ((com.spire.presentation.packages.sprixe)(recoveredValue246)).spr_u2157_();
                  byte[] recoveredValue249 = recoveredValue248;
                  recoveredValue251 = (byte[])(recoveredValue249);
         recoveredValue252 = (java.lang.Object)(recoveredValue247);
         recoveredValue253 = (byte[])(recoveredValue248);
                  break joinrecoveredValue225;
               }
               }
               byte[][][] recoveredValue254 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u203C_;
               byte[][] recoveredValue255 = recoveredValue254[arg0];
               byte[] recoveredValue256 = recoveredValue255[0];
               int recoveredValue257 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue253), (int)(0), (java.lang.Object)(recoveredValue256), (int)(0), (int)(recoveredValue257));
               int recoveredValue258 = (recoveredValue5 - 1);
               joinrecoveredValue259: {
         if (recoveredValue15 >= recoveredValue258) {
                  
                  break joinrecoveredValue259;
               } else {
                  if (recoveredValue27 != 0) {
                     
                     break joinrecoveredValue259;
                  } else {
                     byte[][][] recoveredValue262 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2030_;
                     byte[][] recoveredValue263 = recoveredValue262[arg0];
                     int recoveredValue264 = (recoveredValue15 / 2);
                     double recoveredValue265 = (double)(recoveredValue264);
                     double recoveredValue266 = java.lang.Math.floor((double)(recoveredValue265));
                     int recoveredValue267 = (int)(recoveredValue266);
                     byte[] recoveredValue268 = recoveredValue263[recoveredValue267];
                     int recoveredValue269 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue30), (int)(0), (java.lang.Object)(recoveredValue268), (int)(0), (int)(recoveredValue269));
                     
                     break joinrecoveredValue259;
                  }
               }
               }
               int recoveredValue271 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2022_;
               int recoveredValue272 = (recoveredValue271 - 1);
               if (arg0 != recoveredValue272) {
                  int[] recoveredValue273 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u00A7_;
                  int recoveredValue274 = this.spr_u2440__u203B_((int)(arg0));
                  recoveredValue273[arg0] = recoveredValue274;
                  return;
               } else {
                  int recoveredValue275 = 1;
                  int recoveredValue276 = (int)(recoveredValue275);
                  int recoveredValue277 = (int)(1);
                  looprecoveredValue278: while (true) {
                     int recoveredValue279 = (recoveredValue5 - recoveredValue8);
                     int recoveredValue280 = (recoveredValue279 / 2);
                     if (recoveredValue277 > recoveredValue280) {
                        return;
                     } else {
                        int recoveredValue281 = this.spr_u2440__u203B_((int)(arg0));
                        int recoveredValue282 = recoveredValue281;
                        joinrecoveredValue283: {
                  if (recoveredValue281 < 0) {
                           
                           break joinrecoveredValue283;
                        } else {
                           tryExitrecoveredValue285: {
                     try {
                              int recoveredValue286 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                              byte[] recoveredValue287 = new byte[recoveredValue286];
                              byte[] recoveredValue288 = recoveredValue287;
                              com.spire.presentation.packages.sprkff[][] recoveredValue289 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                              com.spire.presentation.packages.sprkff[] recoveredValue290 = recoveredValue289[arg0];
                              com.spire.presentation.packages.sprkff recoveredValue291 = recoveredValue290[recoveredValue282];
                              byte[] recoveredValue292 = ((com.spire.presentation.packages.sprkff)(recoveredValue291)).spr_u2536__u2042_();
                              int recoveredValue293 = ((com.spire.presentation.packages.sprbcf)(this)).spr_uFEFF__u2014_;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue292), (int)(0), (java.lang.Object)(recoveredValue288), (int)(0), (int)(recoveredValue293));
                              com.spire.presentation.packages.spraze recoveredValue294 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                              byte[] recoveredValue295 = ((com.spire.presentation.packages.spraze)(recoveredValue294)).spr_u250A__u203B_((byte[])(recoveredValue288));
                              byte[] recoveredValue296 = recoveredValue295;
                              com.spire.presentation.packages.sprixe recoveredValue302 = new com.spire.presentation.packages.sprixe((byte[])(recoveredValue296), (com.spire.presentation.packages.sprgf)((((com.spire.presentation.packages.spryf)((((com.spire.presentation.packages.sprbcf)(this)).spr_u2031_))).spr_u2500_())), (int)(((((com.spire.presentation.packages.sprbcf)(this)).spr_u201C_)[arg0])));
                              byte[] recoveredValue303 = ((com.spire.presentation.packages.sprixe)(recoveredValue302)).spr_u2157_();
                              byte[] recoveredValue304 = recoveredValue303;
                              com.spire.presentation.packages.sprkff[][] recoveredValue305 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
                              com.spire.presentation.packages.sprkff[] recoveredValue306 = recoveredValue305[arg0];
                              com.spire.presentation.packages.sprkff recoveredValue307 = recoveredValue306[recoveredValue282];
                              com.spire.presentation.packages.spraze recoveredValue308 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
                              ((com.spire.presentation.packages.sprkff)(recoveredValue307)).spr_u2551__u222D_((com.spire.presentation.packages.spraze)(recoveredValue308), (byte[])(recoveredValue304));
                              
                              break tryExitrecoveredValue285;
                           } catch (java.lang.Exception recoveredValue310) {
                              java.io.PrintStream recoveredValue311 = java.lang.System.out;
                              ((java.io.PrintStream)(recoveredValue311)).println((java.lang.Object)(recoveredValue310));
                              
                              break tryExitrecoveredValue285;
                           }
                           }
                           
                           break joinrecoveredValue283;
                        }
                        }
                        int recoveredValue314 = recoveredValue276 + (1);
                        int recoveredValue315 = (int)(recoveredValue314);
                        int recoveredValue316 = (int)(recoveredValue314);
                        recoveredValue276 = recoveredValue315;
                        recoveredValue277 = recoveredValue316;
                        continue looprecoveredValue278;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprkff[][] recoveredValue317 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u222E_;
            com.spire.presentation.packages.sprkff[] recoveredValue318 = recoveredValue317[arg0];
            com.spire.presentation.packages.sprkff recoveredValue319 = recoveredValue318[recoveredValue10];
            int recoveredValue320 = recoveredValue10 + (1);
            com.spire.presentation.packages.spraze recoveredValue321 = ((com.spire.presentation.packages.sprbcf)(this)).spr_u2021_;
            ((com.spire.presentation.packages.sprkff)(recoveredValue319)).spr_u2582__u222E_((com.spire.presentation.packages.spraze)(recoveredValue321));
            int recoveredValue322 = (int)(recoveredValue320);
            int recoveredValue323 = (int)(recoveredValue320);
            recoveredValue10 = recoveredValue322;
            recoveredValue11 = recoveredValue323;
            continue looprecoveredValue12;
         }
      }
   }

   private int spr_u2502__u2042_(int arg0) {
      if (!(arg0 != 0)) {
         return (int)(-1);
      }
      int recoveredValue0 = 0;
      int recoveredValue1 = 1;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(arg0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = (recoveredValue4 % recoveredValue3);
         if (recoveredValue6 != 0) {
            int recoveredValue7 = (recoveredValue2 - 1);
            return (int)(recoveredValue7);
         } else {
            int recoveredValue8 = recoveredValue2 + (1);
            int recoveredValue9 = (recoveredValue3 * 2);
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue8);
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(arg0);
            recoveredValue2 = recoveredValue11;
            recoveredValue3 = recoveredValue12;
            recoveredValue4 = recoveredValue13;
            continue looprecoveredValue5;
         }
      }
   }

   private sprbcf(com.spire.presentation.packages.sprbcf arg0) {
      com.spire.presentation.packages.sprnye recoveredValue0 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u25D1_();
      super((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprnye)(recoveredValue0));
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u00B6_;
      int[] recoveredValue2 = com.spire.presentation.packages.sproze.spr_u2247__u2021_((int[])(recoveredValue1));
      this.spr_u00B6_ = recoveredValue2;
      byte[][] recoveredValue3 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2023_;
      byte[][] recoveredValue4 = com.spire.presentation.packages.sproze.spr_u2522__u201D_((byte[][])(recoveredValue3));
      this.spr_u2023_ = recoveredValue4;
      byte[][] recoveredValue5 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_uFE3B_;
      byte[][] recoveredValue6 = com.spire.presentation.packages.sproze.spr_u2522__u201D_((byte[][])(recoveredValue5));
      this.spr_uFE3B_ = recoveredValue6;
      byte[][][] recoveredValue7 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u203C_;
      byte[][][] recoveredValue8 = com.spire.presentation.packages.sproze.spr_u2440__u2021_((byte[][][])(recoveredValue7));
      this.spr_u203C_ = recoveredValue8;
      byte[][][] recoveredValue9 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2019_;
      byte[][][] recoveredValue10 = com.spire.presentation.packages.sproze.spr_u2440__u2021_((byte[][][])(recoveredValue9));
      this.spr_u2019_ = recoveredValue10;
      com.spire.presentation.packages.sprkff[][] recoveredValue11 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u222E_;
      this.spr_u222E_ = recoveredValue11;
      com.spire.presentation.packages.sprkff[][] recoveredValue12 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2026_;
      this.spr_u2026_ = recoveredValue12;
      java.util.Vector[] recoveredValue13 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_uFE3C_;
      this.spr_uFE3C_ = recoveredValue13;
      java.util.Vector[] recoveredValue14 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2020_;
      this.spr_u2020_ = recoveredValue14;
      java.util.Vector[][] recoveredValue15 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u232C_;
      this.spr_u232C_ = recoveredValue15;
      java.util.Vector[][] recoveredValue16 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2018_;
      this.spr_u2018_ = recoveredValue16;
      byte[][][] recoveredValue17 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2030_;
      byte[][][] recoveredValue18 = com.spire.presentation.packages.sproze.spr_u2440__u2021_((byte[][][])(recoveredValue17));
      this.spr_u2030_ = recoveredValue18;
      com.spire.presentation.packages.sprrhf[] recoveredValue19 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2046_;
      this.spr_u2046_ = recoveredValue19;
      com.spire.presentation.packages.sprrhf[] recoveredValue20 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u00AC_;
      this.spr_u00AC_ = recoveredValue20;
      com.spire.presentation.packages.sprrhf[] recoveredValue21 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2013_;
      this.spr_u2013_ = recoveredValue21;
      int[] recoveredValue22 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u00A7_;
      this.spr_u00A7_ = recoveredValue22;
      com.spire.presentation.packages.sprnye recoveredValue23 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u203B_;
      this.spr_u203B_ = recoveredValue23;
      byte[][] recoveredValue24 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u224C_;
      byte[][] recoveredValue25 = com.spire.presentation.packages.sproze.spr_u2522__u201D_((byte[][])(recoveredValue24));
      this.spr_u224C_ = recoveredValue25;
      com.spire.presentation.packages.sprgze[] recoveredValue26 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u224B_;
      this.spr_u224B_ = recoveredValue26;
      byte[][] recoveredValue27 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2042_;
      this.spr_u2042_ = recoveredValue27;
      com.spire.presentation.packages.sprogf[] recoveredValue28 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u00AE_;
      this.spr_u00AE_ = recoveredValue28;
      com.spire.presentation.packages.spryf recoveredValue29 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue29;
      int[] recoveredValue30 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u00A9_;
      this.spr_u00A9_ = recoveredValue30;
      int[] recoveredValue31 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u201C_;
      this.spr_u201C_ = recoveredValue31;
      int[] recoveredValue32 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_uFE34_;
      this.spr_uFE34_ = recoveredValue32;
      int recoveredValue33 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2022_;
      this.spr_u2022_ = recoveredValue33;
      com.spire.presentation.packages.sprgf recoveredValue34 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u201D_;
      this.spr_u201D_ = recoveredValue34;
      int recoveredValue35 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_uFEFF__u2014_;
      this.spr_uFEFF__u2014_ = recoveredValue35;
      com.spire.presentation.packages.spraze recoveredValue36 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u2021_;
      this.spr_u2021_ = recoveredValue36;
      int[] recoveredValue37 = ((com.spire.presentation.packages.sprbcf)(arg0)).spr_u232D_;
      this.spr_u232D_ = recoveredValue37;
      return;
   }
}
