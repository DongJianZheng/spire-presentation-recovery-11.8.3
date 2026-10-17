package com.spire.presentation.packages;

public class sprobl implements sprpl {
   private long spr_uFE3B_;
   private byte[] spr_u203B_;
   private int spr_u00A7_;
   private int spr_u2046_;
   private int spr_u2122_ = 0;
   private byte[] spr_u2021_;
   private final int spr_u2022_;
   private final int spr_u00AE_;
   private final int spr_u00A9_;
   private int spr_u2019_ = 0;
   private final int spr_u00B6_;
   private sprzil[] spr_u201C_;
   private byte[] spr_u2018_;
   private sprzil spr_u2020_;
   private final byte[] spr_u2026_;
   private int spr_u203C_ = 0;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int k = this.spr_u2122_ = 0;
      this.spr_u00A7_ = 64;
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();

      for (int i = 0; k < 4; k = i) {
         this.spr_u201C_[i++].spr_u2504_/* $VF was: spr┄ */();
      }

      this.spr_u2020_.spr_u2546__u246B_/* $VF was: spr╆⑫ */();
      this.spr_u201C_[3].spr_u2546__u246B_/* $VF was: spr╆⑫ */();
      if (this.spr_u2021_ != null) {
         byte[] abyte1 = new byte[128];
         boolean flag = true;
         byte[] abyte = abyte1;
         k = 0;
         System.arraycopy(this.spr_u2021_, 0, abyte, 0, this.spr_u2019_);

         for (int j = 0; k < 4; k = j) {
            sprzil sprzil = this.spr_u201C_[j];
            j++;
            sprzil.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, 128);
         }
      }
   }

   public sprobl(byte[] abyte) {
      sprzil[] asprzil = new sprzil[4];
      boolean flag2 = true;
      this.spr_u201C_ = asprzil;
      this.spr_u201D_ = null;
      this.spr_u203B_ = null;
      this.spr_u2018_ = null;
      this.spr_u2021_ = null;
      this.spr_u00A9_ = 128;
      this.spr_u00AE_ = 64;
      this.spr_u2022_ = 64;
      this.spr_u00B6_ = 4;
      byte[] abyte3 = new byte[1];
      boolean flag3 = true;
      this.spr_u2026_ = abyte3;
      byte[] abyte2 = new byte[64];
      boolean flag1 = true;
      this.spr_u2018_ = abyte2;
      byte[] abyte1 = new byte[512];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      this.spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(abyte);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u00A7_;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[][] abyte1 = new byte[4][64];
      int j = 0;

      int k;
      for (int i1 = k = 0; i1 < 4; i1 = k) {
         if (this.spr_u2122_ > k * 128) {
            if ((j = this.spr_u2122_ - k * 128) > 128) {
               j = 128;
            }

            this.spr_u201C_[k].spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, k * 128, j);
         }

         this.spr_u201C_[k].spr_u257E_/* $VF was: spr╾ */(abyte1[k++], 0);
      }

      for (int l = k = 0; l < 4; l = k) {
         byte[] abyte2 = abyte1[k];
         k++;
         this.spr_u2020_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, 64);
      }

      k = this.spr_u2020_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("g^dY` Gb");
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      int k = this.spr_u2122_;
      int l = 1024 - k;
      if (k != 0 && j >= l) {
         int l2 = 0;
         System.arraycopy(abyte, i, this.spr_u201D_, k, l);

         for (int i1 = 0; l2 < 4; l2 = i1) {
            this.spr_u201C_[i1].spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, i1++ * 128, 128);
         }

         i += l;
         j -= l;
         k = 0;
      }

      int l1;
      for (int i2 = l1 = 0; i2 < 4; i2 = ++l1) {
         int j1 = j;
         int k1 = i + l1 * 128;

         for (int j2 = j1; j2 >= 512; j2 = j1) {
            sprzil sprzil = this.spr_u201C_[l1];
            int k2 = k1;
            k1 += 512;
            sprzil.spr_u2449_/* $VF was: spr⑉ */(abyte, k2, 128);
            j1 -= 512;
         }
      }

      i += j - j % 512;
      if ((j = j % 512) > 0) {
         System.arraycopy(abyte, i, this.spr_u201D_, k, j);
      }

      this.spr_u2122_ = k + j;
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 0;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2026_[0] = (byte)i;
      this.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_, 0, 1);
   }

   private void spr_u252F__uFEFF__u2014_(byte[] arg0) {
      if (arg0 == null) {
         ((com.spire.presentation.packages.sprobl)(this)).spr_u2122_ = 0;
         ((com.spire.presentation.packages.sprobl)(this)).spr_u00A7_ = 64;
         ((com.spire.presentation.packages.sprobl)(this)).spr_u2031_ = 4;
         ((com.spire.presentation.packages.sprobl)(this)).spr_u2046_ = 2;
         ((com.spire.presentation.packages.sprobl)(this)).spr_uFE3B_ = 64L;
         byte[] recoveredValue0 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
         int recoveredValue1 = ((com.spire.presentation.packages.sprobl)(this)).spr_u00A7_;
         byte recoveredValue2 = (byte)(recoveredValue1);
         recoveredValue0[0] = recoveredValue2;
         byte[] recoveredValue3 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_;
         byte recoveredValue5 = (byte)(recoveredValue4);
         recoveredValue3[1] = recoveredValue5;
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2031_;
         byte recoveredValue8 = (byte)(recoveredValue7);
         recoveredValue6[2] = recoveredValue8;
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2046_;
         byte recoveredValue11 = (byte)(recoveredValue10);
         recoveredValue9[3] = recoveredValue11;
         byte[] recoveredValue12 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
         recoveredValue12[16] = (byte)(1);
         byte[] recoveredValue13 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
         long recoveredValue14 = ((com.spire.presentation.packages.sprobl)(this)).spr_uFE3B_;
         int recoveredValue15 = (int)(recoveredValue14);
         byte recoveredValue16 = (byte)(recoveredValue15);
         recoveredValue13[17] = recoveredValue16;
         com.spire.presentation.packages.sprzil recoveredValue19 = new com.spire.presentation.packages.sprzil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprobl)(this)).spr_u2018_)));
         ((com.spire.presentation.packages.sprobl)(this)).spr_u2020_ = recoveredValue19;
         int recoveredValue20 = ((com.spire.presentation.packages.sprobl)(this)).spr_u203C_;
         byte[] recoveredValue21 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
         com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue20), (byte[])(recoveredValue21), (int)(8));
         byte[] recoveredValue22 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
         recoveredValue22[16] = (byte)(0);
         int recoveredValue23 = 0;
         int recoveredValue24 = (int)(recoveredValue23);
         int recoveredValue25 = (int)(0);
         looprecoveredValue26: while (true) {
            if (recoveredValue25 >= 4) {
               com.spire.presentation.packages.sprzil recoveredValue27 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprzil)(recoveredValue27)).spr_u2546__u246B_();
               com.spire.presentation.packages.sprzil[] recoveredValue28 = ((com.spire.presentation.packages.sprobl)(this)).spr_u201C_;
               com.spire.presentation.packages.sprzil recoveredValue29 = recoveredValue28[3];
               ((com.spire.presentation.packages.sprzil)(recoveredValue29)).spr_u2546__u246B_();
               if (arg0 == null) {
                  return;
               } else {
                  int recoveredValue30 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_;
                  if (recoveredValue30 <= 0) {
                     return;
                  } else {
                     byte[] recoveredValue31 = new byte[128];
                     byte[] recoveredValue32 = recoveredValue31;
                     int recoveredValue33 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_;
                     java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue32), (int)(0), (int)(recoveredValue33));
                     int recoveredValue34 = 0;
                     int recoveredValue35 = (int)(recoveredValue34);
                     int recoveredValue36 = (int)(0);
                     looprecoveredValue37: while (true) {
                        if (recoveredValue36 >= 4) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprzil[] recoveredValue38 = ((com.spire.presentation.packages.sprobl)(this)).spr_u201C_;
                           com.spire.presentation.packages.sprzil recoveredValue39 = recoveredValue38[recoveredValue35];
                           int recoveredValue40 = recoveredValue35 + (1);
                           ((com.spire.presentation.packages.sprzil)(recoveredValue39)).spr_u2449_((byte[])(recoveredValue32), (int)(0), (int)(128));
                           int recoveredValue41 = (int)(recoveredValue40);
                           int recoveredValue42 = (int)(recoveredValue40);
                           recoveredValue35 = recoveredValue41;
                           recoveredValue36 = recoveredValue42;
                           continue looprecoveredValue37;
                        }
                     }
                  }
               }
            } else {
               byte[] recoveredValue43 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
               com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue24), (byte[])(recoveredValue43), (int)(8));
               com.spire.presentation.packages.sprzil[] recoveredValue44 = ((com.spire.presentation.packages.sprobl)(this)).spr_u201C_;
               com.spire.presentation.packages.sprzil recoveredValue47 = new com.spire.presentation.packages.sprzil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprobl)(this)).spr_u2018_)));
               int recoveredValue48 = recoveredValue24 + (1);
               ((java.lang.Object[])(recoveredValue44))[recoveredValue24] = recoveredValue47;
               int recoveredValue49 = (int)(recoveredValue48);
               int recoveredValue50 = (int)(recoveredValue48);
               recoveredValue24 = recoveredValue49;
               recoveredValue25 = recoveredValue50;
               continue looprecoveredValue26;
            }
         }
      } else {
         int recoveredValue51 = arg0.length;
         if (recoveredValue51 <= 0) {
            ((com.spire.presentation.packages.sprobl)(this)).spr_u2122_ = 0;
            ((com.spire.presentation.packages.sprobl)(this)).spr_u00A7_ = 64;
            ((com.spire.presentation.packages.sprobl)(this)).spr_u2031_ = 4;
            ((com.spire.presentation.packages.sprobl)(this)).spr_u2046_ = 2;
            ((com.spire.presentation.packages.sprobl)(this)).spr_uFE3B_ = 64L;
            byte[] recoveredValue52 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            int recoveredValue53 = ((com.spire.presentation.packages.sprobl)(this)).spr_u00A7_;
            byte recoveredValue54 = (byte)(recoveredValue53);
            recoveredValue52[0] = recoveredValue54;
            byte[] recoveredValue55 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            int recoveredValue56 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_;
            byte recoveredValue57 = (byte)(recoveredValue56);
            recoveredValue55[1] = recoveredValue57;
            byte[] recoveredValue58 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            int recoveredValue59 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2031_;
            byte recoveredValue60 = (byte)(recoveredValue59);
            recoveredValue58[2] = recoveredValue60;
            byte[] recoveredValue61 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            int recoveredValue62 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2046_;
            byte recoveredValue63 = (byte)(recoveredValue62);
            recoveredValue61[3] = recoveredValue63;
            byte[] recoveredValue64 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            recoveredValue64[16] = (byte)(1);
            byte[] recoveredValue65 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            long recoveredValue66 = ((com.spire.presentation.packages.sprobl)(this)).spr_uFE3B_;
            int recoveredValue67 = (int)(recoveredValue66);
            byte recoveredValue68 = (byte)(recoveredValue67);
            recoveredValue65[17] = recoveredValue68;
            com.spire.presentation.packages.sprzil recoveredValue71 = new com.spire.presentation.packages.sprzil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprobl)(this)).spr_u2018_)));
            ((com.spire.presentation.packages.sprobl)(this)).spr_u2020_ = recoveredValue71;
            int recoveredValue72 = ((com.spire.presentation.packages.sprobl)(this)).spr_u203C_;
            byte[] recoveredValue73 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue72), (byte[])(recoveredValue73), (int)(8));
            byte[] recoveredValue74 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            recoveredValue74[16] = (byte)(0);
            int recoveredValue75 = 0;
            int recoveredValue76 = (int)(recoveredValue75);
            int recoveredValue77 = (int)(0);
            looprecoveredValue78: while (true) {
               if (recoveredValue77 >= 4) {
                  com.spire.presentation.packages.sprzil recoveredValue79 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2020_;
                  ((com.spire.presentation.packages.sprzil)(recoveredValue79)).spr_u2546__u246B_();
                  com.spire.presentation.packages.sprzil[] recoveredValue80 = ((com.spire.presentation.packages.sprobl)(this)).spr_u201C_;
                  com.spire.presentation.packages.sprzil recoveredValue81 = recoveredValue80[3];
                  ((com.spire.presentation.packages.sprzil)(recoveredValue81)).spr_u2546__u246B_();
                  if (arg0 == null) {
                     return;
                  } else {
                     int recoveredValue82 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_;
                     if (recoveredValue82 <= 0) {
                        return;
                     } else {
                        byte[] recoveredValue83 = new byte[128];
                        byte[] recoveredValue84 = recoveredValue83;
                        int recoveredValue85 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_;
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue84), (int)(0), (int)(recoveredValue85));
                        int recoveredValue86 = 0;
                        int recoveredValue87 = (int)(recoveredValue86);
                        int recoveredValue88 = (int)(0);
                        looprecoveredValue89: while (true) {
                           if (recoveredValue88 >= 4) {
                              return;
                           } else {
                              com.spire.presentation.packages.sprzil[] recoveredValue90 = ((com.spire.presentation.packages.sprobl)(this)).spr_u201C_;
                              com.spire.presentation.packages.sprzil recoveredValue91 = recoveredValue90[recoveredValue87];
                              int recoveredValue92 = recoveredValue87 + (1);
                              ((com.spire.presentation.packages.sprzil)(recoveredValue91)).spr_u2449_((byte[])(recoveredValue84), (int)(0), (int)(128));
                              int recoveredValue93 = (int)(recoveredValue92);
                              int recoveredValue94 = (int)(recoveredValue92);
                              recoveredValue87 = recoveredValue93;
                              recoveredValue88 = recoveredValue94;
                              continue looprecoveredValue89;
                           }
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue95 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue76), (byte[])(recoveredValue95), (int)(8));
                  com.spire.presentation.packages.sprzil[] recoveredValue96 = ((com.spire.presentation.packages.sprobl)(this)).spr_u201C_;
                  com.spire.presentation.packages.sprzil recoveredValue99 = new com.spire.presentation.packages.sprzil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprobl)(this)).spr_u2018_)));
                  int recoveredValue100 = recoveredValue76 + (1);
                  ((java.lang.Object[])(recoveredValue96))[recoveredValue76] = recoveredValue99;
                  int recoveredValue101 = (int)(recoveredValue100);
                  int recoveredValue102 = (int)(recoveredValue100);
                  recoveredValue76 = recoveredValue101;
                  recoveredValue77 = recoveredValue102;
                  continue looprecoveredValue78;
               }
            }
         } else {
            int recoveredValue103 = arg0.length;
            ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_ = recoveredValue103;
            int recoveredValue104 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_;
            if (!(recoveredValue104 <= 64)) {
               java.lang.IllegalArgumentException recoveredValue108 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvof.spr_u2156__u201C_((java.lang.String)(("M\u0014\u007f\u0002&O&G2Qd\br\u0014uQg\u0003cQh\u001erQu\u0004v\u0001i\u0003r\u0014b"))))));
               throw recoveredValue108;
            }
            byte[] recoveredValue109 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0));
            ((com.spire.presentation.packages.sprobl)(this)).spr_u2021_ = recoveredValue109;
            ((com.spire.presentation.packages.sprobl)(this)).spr_u2122_ = 0;
            ((com.spire.presentation.packages.sprobl)(this)).spr_u00A7_ = 64;
            ((com.spire.presentation.packages.sprobl)(this)).spr_u2031_ = 4;
            ((com.spire.presentation.packages.sprobl)(this)).spr_u2046_ = 2;
            ((com.spire.presentation.packages.sprobl)(this)).spr_uFE3B_ = 64L;
            byte[] recoveredValue110 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            int recoveredValue111 = ((com.spire.presentation.packages.sprobl)(this)).spr_u00A7_;
            byte recoveredValue112 = (byte)(recoveredValue111);
            recoveredValue110[0] = recoveredValue112;
            byte[] recoveredValue113 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            int recoveredValue114 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_;
            byte recoveredValue115 = (byte)(recoveredValue114);
            recoveredValue113[1] = recoveredValue115;
            byte[] recoveredValue116 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            int recoveredValue117 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2031_;
            byte recoveredValue118 = (byte)(recoveredValue117);
            recoveredValue116[2] = recoveredValue118;
            byte[] recoveredValue119 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            int recoveredValue120 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2046_;
            byte recoveredValue121 = (byte)(recoveredValue120);
            recoveredValue119[3] = recoveredValue121;
            byte[] recoveredValue122 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            recoveredValue122[16] = (byte)(1);
            byte[] recoveredValue123 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            long recoveredValue124 = ((com.spire.presentation.packages.sprobl)(this)).spr_uFE3B_;
            int recoveredValue125 = (int)(recoveredValue124);
            byte recoveredValue126 = (byte)(recoveredValue125);
            recoveredValue123[17] = recoveredValue126;
            com.spire.presentation.packages.sprzil recoveredValue129 = new com.spire.presentation.packages.sprzil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprobl)(this)).spr_u2018_)));
            ((com.spire.presentation.packages.sprobl)(this)).spr_u2020_ = recoveredValue129;
            int recoveredValue130 = ((com.spire.presentation.packages.sprobl)(this)).spr_u203C_;
            byte[] recoveredValue131 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue130), (byte[])(recoveredValue131), (int)(8));
            byte[] recoveredValue132 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
            recoveredValue132[16] = (byte)(0);
            int recoveredValue133 = 0;
            int recoveredValue134 = (int)(recoveredValue133);
            int recoveredValue135 = (int)(0);
            looprecoveredValue136: while (true) {
               if (recoveredValue135 >= 4) {
                  com.spire.presentation.packages.sprzil recoveredValue137 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2020_;
                  ((com.spire.presentation.packages.sprzil)(recoveredValue137)).spr_u2546__u246B_();
                  com.spire.presentation.packages.sprzil[] recoveredValue138 = ((com.spire.presentation.packages.sprobl)(this)).spr_u201C_;
                  com.spire.presentation.packages.sprzil recoveredValue139 = recoveredValue138[3];
                  ((com.spire.presentation.packages.sprzil)(recoveredValue139)).spr_u2546__u246B_();
                  if (arg0 == null) {
                     return;
                  } else {
                     int recoveredValue140 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_;
                     if (recoveredValue140 <= 0) {
                        return;
                     } else {
                        byte[] recoveredValue141 = new byte[128];
                        byte[] recoveredValue142 = recoveredValue141;
                        int recoveredValue143 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2019_;
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue142), (int)(0), (int)(recoveredValue143));
                        int recoveredValue144 = 0;
                        int recoveredValue145 = (int)(recoveredValue144);
                        int recoveredValue146 = (int)(0);
                        looprecoveredValue147: while (true) {
                           if (recoveredValue146 >= 4) {
                              return;
                           } else {
                              com.spire.presentation.packages.sprzil[] recoveredValue148 = ((com.spire.presentation.packages.sprobl)(this)).spr_u201C_;
                              com.spire.presentation.packages.sprzil recoveredValue149 = recoveredValue148[recoveredValue145];
                              int recoveredValue150 = recoveredValue145 + (1);
                              ((com.spire.presentation.packages.sprzil)(recoveredValue149)).spr_u2449_((byte[])(recoveredValue142), (int)(0), (int)(128));
                              int recoveredValue151 = (int)(recoveredValue150);
                              int recoveredValue152 = (int)(recoveredValue150);
                              recoveredValue145 = recoveredValue151;
                              recoveredValue146 = recoveredValue152;
                              continue looprecoveredValue147;
                           }
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue153 = ((com.spire.presentation.packages.sprobl)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue134), (byte[])(recoveredValue153), (int)(8));
                  com.spire.presentation.packages.sprzil[] recoveredValue154 = ((com.spire.presentation.packages.sprobl)(this)).spr_u201C_;
                  com.spire.presentation.packages.sprzil recoveredValue157 = new com.spire.presentation.packages.sprzil((byte[])(null), (byte[])((((com.spire.presentation.packages.sprobl)(this)).spr_u2018_)));
                  int recoveredValue158 = recoveredValue134 + (1);
                  ((java.lang.Object[])(recoveredValue154))[recoveredValue134] = recoveredValue157;
                  int recoveredValue159 = (int)(recoveredValue158);
                  int recoveredValue160 = (int)(recoveredValue158);
                  recoveredValue134 = recoveredValue159;
                  recoveredValue135 = recoveredValue160;
                  continue looprecoveredValue136;
               }
            }
         }
      }
   }
}
