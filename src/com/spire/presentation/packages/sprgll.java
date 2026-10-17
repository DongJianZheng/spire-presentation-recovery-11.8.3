package com.spire.presentation.packages;

public class sprgll implements sprpl {
   private final byte[] spr_uFE3B_;
   private byte[] spr_u203B_;
   private sprtil spr_u00A7_;
   private int spr_u2046_;
   private int spr_u2122_;
   private final int spr_u2021_;
   private int spr_u2022_;
   private long spr_u00AE_;
   private int spr_u00A9_;
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private final int spr_u201C_;
   private byte[] spr_u2018_;
   private final int spr_u2020_;
   private int spr_u2026_ = 0;
   private int spr_u203C_;
   private sprtil[] spr_u201D_;
   private final int spr_u2031_;

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 64;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("J`IgM\u001e{\\");
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      int k = this.spr_u2026_;
      int l = 512 - k;
      if (k != 0 && j >= l) {
         int l2 = 0;
         System.arraycopy(abyte, i, this.spr_u00B6_, k, l);

         for (int i1 = 0; l2 < 8; l2 = i1) {
            this.spr_u201D_[i1].spr_u2449_/* $VF was: spr⑉ */(this.spr_u00B6_, i1++ * 64, 64);
         }

         i += l;
         j -= l;
         k = 0;
      }

      int l1;
      for (int i2 = l1 = 0; i2 < 8; i2 = ++l1) {
         int j1 = j;
         int k1 = i + l1 * 64;

         for (int j2 = j1; j2 >= 512; j2 = j1) {
            sprtil sprtil = this.spr_u201D_[l1];
            int k2 = k1;
            k1 += 512;
            sprtil.spr_u2449_/* $VF was: spr⑉ */(abyte, k2, 64);
            j1 -= 512;
         }
      }

      i += j - j % 512;
      if ((j = j % 512) > 0) {
         System.arraycopy(abyte, i, this.spr_u00B6_, k, j);
      }

      this.spr_u2026_ = k + j;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[][] abyte1 = new byte[8][32];
      int j = 0;

      int k;
      for (int i1 = k = 0; i1 < 8; i1 = k) {
         if (this.spr_u2026_ > k * 64) {
            if ((j = this.spr_u2026_ - k * 64) > 64) {
               j = 64;
            }

            this.spr_u201D_[k].spr_u2449_/* $VF was: spr⑉ */(this.spr_u00B6_, k * 64, j);
         }

         this.spr_u201D_[k].spr_u257E_/* $VF was: spr╾ */(abyte1[k++], 0);
      }

      for (int l = k = 0; l < 8; l = k) {
         byte[] abyte2 = abyte1[k];
         k++;
         this.spr_u00A7_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, 32);
      }

      k = this.spr_u00A7_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int k = this.spr_u2026_ = 0;
      this.spr_u203C_ = 32;
      this.spr_u00A7_.spr_u2504_/* $VF was: spr┄ */();

      for (int i = 0; k < 8; k = i) {
         this.spr_u201D_[i++].spr_u2504_/* $VF was: spr┄ */();
      }

      this.spr_u00A7_.spr_u2546__u246B_/* $VF was: spr╆⑫ */();
      this.spr_u201D_[7].spr_u2546__u246B_/* $VF was: spr╆⑫ */();
      if (this.spr_u203B_ != null) {
         byte[] abyte1 = new byte[64];
         boolean flag = true;
         byte[] abyte = abyte1;
         k = 0;
         System.arraycopy(this.spr_u203B_, 0, abyte, 0, this.spr_u2046_);

         for (int j = 0; k < 8; k = j) {
            sprtil sprtil = this.spr_u201D_[j];
            j++;
            sprtil.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, 64);
         }
      }
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u203C_;
   }

   public sprgll(byte[] abyte) {
      this.spr_u2046_ = 0;
      this.spr_u2022_ = 0;
      sprtil[] asprtil = new sprtil[8];
      boolean flag2 = true;
      this.spr_u201D_ = asprtil;
      this.spr_u00B6_ = null;
      this.spr_u2018_ = null;
      this.spr_u2019_ = null;
      this.spr_u203B_ = null;
      this.spr_u201C_ = 64;
      this.spr_u2020_ = 32;
      this.spr_u2031_ = 32;
      this.spr_u2021_ = 8;
      byte[] abyte3 = new byte[1];
      boolean flag3 = true;
      this.spr_uFE3B_ = abyte3;
      byte[] abyte2 = new byte[32];
      boolean flag1 = true;
      this.spr_u2019_ = abyte2;
      byte[] abyte1 = new byte[512];
      boolean flag = true;
      this.spr_u00B6_ = abyte1;
      this.spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(abyte);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_uFE3B_[0] = (byte)i;
      this.spr_u2449_/* $VF was: spr⑉ */(this.spr_uFE3B_, 0, 1);
   }

   private void spr_u252F__uFEFF__u2014_(byte[] arg0) {
      if (arg0 == null) {
         ((com.spire.presentation.packages.sprgll)(this)).spr_u2026_ = 0;
         ((com.spire.presentation.packages.sprgll)(this)).spr_u203C_ = 32;
         ((com.spire.presentation.packages.sprgll)(this)).spr_u2122_ = 8;
         ((com.spire.presentation.packages.sprgll)(this)).spr_u00A9_ = 2;
         ((com.spire.presentation.packages.sprgll)(this)).spr_u00AE_ = 32L;
         byte[] recoveredValue0 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
         int recoveredValue1 = ((com.spire.presentation.packages.sprgll)(this)).spr_u203C_;
         byte recoveredValue2 = (byte)(recoveredValue1);
         recoveredValue0[0] = recoveredValue2;
         byte[] recoveredValue3 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_;
         byte recoveredValue5 = (byte)(recoveredValue4);
         recoveredValue3[1] = recoveredValue5;
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2122_;
         byte recoveredValue8 = (byte)(recoveredValue7);
         recoveredValue6[2] = recoveredValue8;
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprgll)(this)).spr_u00A9_;
         byte recoveredValue11 = (byte)(recoveredValue10);
         recoveredValue9[3] = recoveredValue11;
         byte[] recoveredValue12 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
         com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(0), (byte[])(recoveredValue12), (int)(8));
         byte[] recoveredValue13 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
         recoveredValue13[14] = (byte)(1);
         byte[] recoveredValue14 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
         long recoveredValue15 = ((com.spire.presentation.packages.sprgll)(this)).spr_u00AE_;
         int recoveredValue16 = (int)(recoveredValue15);
         byte recoveredValue17 = (byte)(recoveredValue16);
         recoveredValue14[15] = recoveredValue17;
         com.spire.presentation.packages.sprtil recoveredValue20 = new com.spire.presentation.packages.sprtil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprgll)(this)).spr_u2019_)));
         ((com.spire.presentation.packages.sprgll)(this)).spr_u00A7_ = recoveredValue20;
         int recoveredValue21 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2022_;
         byte[] recoveredValue22 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
         com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue21), (byte[])(recoveredValue22), (int)(8));
         byte[] recoveredValue23 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
         recoveredValue23[14] = (byte)(0);
         int recoveredValue24 = 0;
         int recoveredValue25 = (int)(recoveredValue24);
         int recoveredValue26 = (int)(0);
         looprecoveredValue27: while (true) {
            if (recoveredValue26 >= 8) {
               com.spire.presentation.packages.sprtil recoveredValue28 = ((com.spire.presentation.packages.sprgll)(this)).spr_u00A7_;
               ((com.spire.presentation.packages.sprtil)(recoveredValue28)).spr_u2546__u246B_();
               com.spire.presentation.packages.sprtil[] recoveredValue29 = ((com.spire.presentation.packages.sprgll)(this)).spr_u201D_;
               com.spire.presentation.packages.sprtil recoveredValue30 = recoveredValue29[7];
               ((com.spire.presentation.packages.sprtil)(recoveredValue30)).spr_u2546__u246B_();
               if (arg0 == null) {
                  return;
               } else {
                  int recoveredValue31 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_;
                  if (recoveredValue31 <= 0) {
                     return;
                  } else {
                     byte[] recoveredValue32 = new byte[64];
                     byte[] recoveredValue33 = recoveredValue32;
                     int recoveredValue34 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_;
                     java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue33), (int)(0), (int)(recoveredValue34));
                     int recoveredValue35 = 0;
                     int recoveredValue36 = (int)(recoveredValue35);
                     int recoveredValue37 = (int)(0);
                     looprecoveredValue38: while (true) {
                        if (recoveredValue37 >= 8) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprtil[] recoveredValue39 = ((com.spire.presentation.packages.sprgll)(this)).spr_u201D_;
                           com.spire.presentation.packages.sprtil recoveredValue40 = recoveredValue39[recoveredValue36];
                           int recoveredValue41 = recoveredValue36 + (1);
                           ((com.spire.presentation.packages.sprtil)(recoveredValue40)).spr_u2449_((byte[])(recoveredValue33), (int)(0), (int)(64));
                           int recoveredValue42 = (int)(recoveredValue41);
                           int recoveredValue43 = (int)(recoveredValue41);
                           recoveredValue36 = recoveredValue42;
                           recoveredValue37 = recoveredValue43;
                           continue looprecoveredValue38;
                        }
                     }
                  }
               }
            } else {
               byte[] recoveredValue44 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
               com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue25), (byte[])(recoveredValue44), (int)(8));
               com.spire.presentation.packages.sprtil[] recoveredValue45 = ((com.spire.presentation.packages.sprgll)(this)).spr_u201D_;
               com.spire.presentation.packages.sprtil recoveredValue48 = new com.spire.presentation.packages.sprtil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprgll)(this)).spr_u2019_)));
               int recoveredValue49 = recoveredValue25 + (1);
               ((java.lang.Object[])(recoveredValue45))[recoveredValue25] = recoveredValue48;
               int recoveredValue50 = (int)(recoveredValue49);
               int recoveredValue51 = (int)(recoveredValue49);
               recoveredValue25 = recoveredValue50;
               recoveredValue26 = recoveredValue51;
               continue looprecoveredValue27;
            }
         }
      } else {
         int recoveredValue52 = arg0.length;
         if (recoveredValue52 <= 0) {
            ((com.spire.presentation.packages.sprgll)(this)).spr_u2026_ = 0;
            ((com.spire.presentation.packages.sprgll)(this)).spr_u203C_ = 32;
            ((com.spire.presentation.packages.sprgll)(this)).spr_u2122_ = 8;
            ((com.spire.presentation.packages.sprgll)(this)).spr_u00A9_ = 2;
            ((com.spire.presentation.packages.sprgll)(this)).spr_u00AE_ = 32L;
            byte[] recoveredValue53 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            int recoveredValue54 = ((com.spire.presentation.packages.sprgll)(this)).spr_u203C_;
            byte recoveredValue55 = (byte)(recoveredValue54);
            recoveredValue53[0] = recoveredValue55;
            byte[] recoveredValue56 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            int recoveredValue57 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_;
            byte recoveredValue58 = (byte)(recoveredValue57);
            recoveredValue56[1] = recoveredValue58;
            byte[] recoveredValue59 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            int recoveredValue60 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2122_;
            byte recoveredValue61 = (byte)(recoveredValue60);
            recoveredValue59[2] = recoveredValue61;
            byte[] recoveredValue62 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            int recoveredValue63 = ((com.spire.presentation.packages.sprgll)(this)).spr_u00A9_;
            byte recoveredValue64 = (byte)(recoveredValue63);
            recoveredValue62[3] = recoveredValue64;
            byte[] recoveredValue65 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(0), (byte[])(recoveredValue65), (int)(8));
            byte[] recoveredValue66 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            recoveredValue66[14] = (byte)(1);
            byte[] recoveredValue67 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            long recoveredValue68 = ((com.spire.presentation.packages.sprgll)(this)).spr_u00AE_;
            int recoveredValue69 = (int)(recoveredValue68);
            byte recoveredValue70 = (byte)(recoveredValue69);
            recoveredValue67[15] = recoveredValue70;
            com.spire.presentation.packages.sprtil recoveredValue73 = new com.spire.presentation.packages.sprtil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprgll)(this)).spr_u2019_)));
            ((com.spire.presentation.packages.sprgll)(this)).spr_u00A7_ = recoveredValue73;
            int recoveredValue74 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2022_;
            byte[] recoveredValue75 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue74), (byte[])(recoveredValue75), (int)(8));
            byte[] recoveredValue76 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            recoveredValue76[14] = (byte)(0);
            int recoveredValue77 = 0;
            int recoveredValue78 = (int)(recoveredValue77);
            int recoveredValue79 = (int)(0);
            looprecoveredValue80: while (true) {
               if (recoveredValue79 >= 8) {
                  com.spire.presentation.packages.sprtil recoveredValue81 = ((com.spire.presentation.packages.sprgll)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprtil)(recoveredValue81)).spr_u2546__u246B_();
                  com.spire.presentation.packages.sprtil[] recoveredValue82 = ((com.spire.presentation.packages.sprgll)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprtil recoveredValue83 = recoveredValue82[7];
                  ((com.spire.presentation.packages.sprtil)(recoveredValue83)).spr_u2546__u246B_();
                  if (arg0 == null) {
                     return;
                  } else {
                     int recoveredValue84 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_;
                     if (recoveredValue84 <= 0) {
                        return;
                     } else {
                        byte[] recoveredValue85 = new byte[64];
                        byte[] recoveredValue86 = recoveredValue85;
                        int recoveredValue87 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_;
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue86), (int)(0), (int)(recoveredValue87));
                        int recoveredValue88 = 0;
                        int recoveredValue89 = (int)(recoveredValue88);
                        int recoveredValue90 = (int)(0);
                        looprecoveredValue91: while (true) {
                           if (recoveredValue90 >= 8) {
                              return;
                           } else {
                              com.spire.presentation.packages.sprtil[] recoveredValue92 = ((com.spire.presentation.packages.sprgll)(this)).spr_u201D_;
                              com.spire.presentation.packages.sprtil recoveredValue93 = recoveredValue92[recoveredValue89];
                              int recoveredValue94 = recoveredValue89 + (1);
                              ((com.spire.presentation.packages.sprtil)(recoveredValue93)).spr_u2449_((byte[])(recoveredValue86), (int)(0), (int)(64));
                              int recoveredValue95 = (int)(recoveredValue94);
                              int recoveredValue96 = (int)(recoveredValue94);
                              recoveredValue89 = recoveredValue95;
                              recoveredValue90 = recoveredValue96;
                              continue looprecoveredValue91;
                           }
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue97 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
                  com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue78), (byte[])(recoveredValue97), (int)(8));
                  com.spire.presentation.packages.sprtil[] recoveredValue98 = ((com.spire.presentation.packages.sprgll)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprtil recoveredValue101 = new com.spire.presentation.packages.sprtil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprgll)(this)).spr_u2019_)));
                  int recoveredValue102 = recoveredValue78 + (1);
                  ((java.lang.Object[])(recoveredValue98))[recoveredValue78] = recoveredValue101;
                  int recoveredValue103 = (int)(recoveredValue102);
                  int recoveredValue104 = (int)(recoveredValue102);
                  recoveredValue78 = recoveredValue103;
                  recoveredValue79 = recoveredValue104;
                  continue looprecoveredValue80;
               }
            }
         } else {
            int recoveredValue105 = arg0.length;
            ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_ = recoveredValue105;
            int recoveredValue106 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_;
            if (!(recoveredValue106 <= 32)) {
               java.lang.IllegalArgumentException recoveredValue110 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprhlaa.spr_u2156__u201C_((java.lang.String)(("\r3?%fhfetv$/235v'$#v(92v5#6&)$23\""))))));
               throw recoveredValue110;
            }
            byte[] recoveredValue111 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0));
            ((com.spire.presentation.packages.sprgll)(this)).spr_u203B_ = recoveredValue111;
            ((com.spire.presentation.packages.sprgll)(this)).spr_u2026_ = 0;
            ((com.spire.presentation.packages.sprgll)(this)).spr_u203C_ = 32;
            ((com.spire.presentation.packages.sprgll)(this)).spr_u2122_ = 8;
            ((com.spire.presentation.packages.sprgll)(this)).spr_u00A9_ = 2;
            ((com.spire.presentation.packages.sprgll)(this)).spr_u00AE_ = 32L;
            byte[] recoveredValue112 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            int recoveredValue113 = ((com.spire.presentation.packages.sprgll)(this)).spr_u203C_;
            byte recoveredValue114 = (byte)(recoveredValue113);
            recoveredValue112[0] = recoveredValue114;
            byte[] recoveredValue115 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            int recoveredValue116 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_;
            byte recoveredValue117 = (byte)(recoveredValue116);
            recoveredValue115[1] = recoveredValue117;
            byte[] recoveredValue118 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            int recoveredValue119 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2122_;
            byte recoveredValue120 = (byte)(recoveredValue119);
            recoveredValue118[2] = recoveredValue120;
            byte[] recoveredValue121 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            int recoveredValue122 = ((com.spire.presentation.packages.sprgll)(this)).spr_u00A9_;
            byte recoveredValue123 = (byte)(recoveredValue122);
            recoveredValue121[3] = recoveredValue123;
            byte[] recoveredValue124 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(0), (byte[])(recoveredValue124), (int)(8));
            byte[] recoveredValue125 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            recoveredValue125[14] = (byte)(1);
            byte[] recoveredValue126 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            long recoveredValue127 = ((com.spire.presentation.packages.sprgll)(this)).spr_u00AE_;
            int recoveredValue128 = (int)(recoveredValue127);
            byte recoveredValue129 = (byte)(recoveredValue128);
            recoveredValue126[15] = recoveredValue129;
            com.spire.presentation.packages.sprtil recoveredValue132 = new com.spire.presentation.packages.sprtil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprgll)(this)).spr_u2019_)));
            ((com.spire.presentation.packages.sprgll)(this)).spr_u00A7_ = recoveredValue132;
            int recoveredValue133 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2022_;
            byte[] recoveredValue134 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue133), (byte[])(recoveredValue134), (int)(8));
            byte[] recoveredValue135 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
            recoveredValue135[14] = (byte)(0);
            int recoveredValue136 = 0;
            int recoveredValue137 = (int)(recoveredValue136);
            int recoveredValue138 = (int)(0);
            looprecoveredValue139: while (true) {
               if (recoveredValue138 >= 8) {
                  com.spire.presentation.packages.sprtil recoveredValue140 = ((com.spire.presentation.packages.sprgll)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprtil)(recoveredValue140)).spr_u2546__u246B_();
                  com.spire.presentation.packages.sprtil[] recoveredValue141 = ((com.spire.presentation.packages.sprgll)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprtil recoveredValue142 = recoveredValue141[7];
                  ((com.spire.presentation.packages.sprtil)(recoveredValue142)).spr_u2546__u246B_();
                  if (arg0 == null) {
                     return;
                  } else {
                     int recoveredValue143 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_;
                     if (recoveredValue143 <= 0) {
                        return;
                     } else {
                        byte[] recoveredValue144 = new byte[64];
                        byte[] recoveredValue145 = recoveredValue144;
                        int recoveredValue146 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2046_;
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue145), (int)(0), (int)(recoveredValue146));
                        int recoveredValue147 = 0;
                        int recoveredValue148 = (int)(recoveredValue147);
                        int recoveredValue149 = (int)(0);
                        looprecoveredValue150: while (true) {
                           if (recoveredValue149 >= 8) {
                              return;
                           } else {
                              com.spire.presentation.packages.sprtil[] recoveredValue151 = ((com.spire.presentation.packages.sprgll)(this)).spr_u201D_;
                              com.spire.presentation.packages.sprtil recoveredValue152 = recoveredValue151[recoveredValue148];
                              int recoveredValue153 = recoveredValue148 + (1);
                              ((com.spire.presentation.packages.sprtil)(recoveredValue152)).spr_u2449_((byte[])(recoveredValue145), (int)(0), (int)(64));
                              int recoveredValue154 = (int)(recoveredValue153);
                              int recoveredValue155 = (int)(recoveredValue153);
                              recoveredValue148 = recoveredValue154;
                              recoveredValue149 = recoveredValue155;
                              continue looprecoveredValue150;
                           }
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue156 = ((com.spire.presentation.packages.sprgll)(this)).spr_u2019_;
                  com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue137), (byte[])(recoveredValue156), (int)(8));
                  com.spire.presentation.packages.sprtil[] recoveredValue157 = ((com.spire.presentation.packages.sprgll)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprtil recoveredValue160 = new com.spire.presentation.packages.sprtil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprgll)(this)).spr_u2019_)));
                  int recoveredValue161 = recoveredValue137 + (1);
                  ((java.lang.Object[])(recoveredValue157))[recoveredValue137] = recoveredValue160;
                  int recoveredValue162 = (int)(recoveredValue161);
                  int recoveredValue163 = (int)(recoveredValue161);
                  recoveredValue137 = recoveredValue162;
                  recoveredValue138 = recoveredValue163;
                  continue looprecoveredValue139;
               }
            }
         }
      }
   }
}
