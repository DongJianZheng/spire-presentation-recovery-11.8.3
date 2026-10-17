package com.spire.presentation.packages;

public class sprcmd extends sprcnd implements sprwd {
   private int spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private final int spr_u203C_;
   private byte[] spr_u201D_;
   private final sprff spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */()).append(sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\nR\u001a")).toString();
   }

   public sprcmd(sprff sprff) {
      super(sprff);
      this.spr_u2031_ = sprff;
      this.spr_u203C_ = this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte2 = new byte[this.spr_u203C_];
      boolean flag2 = true;
      this.spr_u201D_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u203C_];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u2018_ = 0;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u203C_, abyte1, j);
      return this.spr_u203C_;
   }

   @Override
   public long spr_u2156_/* $VF was: spr⅖ */(long i) {
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(i);
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public byte spr_u00A7__u06E9_(byte arg0) throws com.spire.presentation.packages.sprjkd, java.lang.IllegalStateException {
      int recoveredValue0 = this.spr_u2018_;
      if (recoveredValue0 != 0) {
         byte[] recoveredValue1 = this.spr_u2020_;
         int recoveredValue2 = this.spr_u2018_;
         int recoveredValue3 = (recoveredValue2 + 1);
         this.spr_u2018_ = recoveredValue3;
         byte recoveredValue4 = recoveredValue1[recoveredValue2];
         int recoveredValue5 = (recoveredValue4 ^ arg0);
         byte recoveredValue6 = (byte)(recoveredValue5);
         byte recoveredValue7 = recoveredValue6;
         int recoveredValue8 = this.spr_u2018_;
         byte[] recoveredValue9 = this.spr_u2026_;
         int recoveredValue10 = recoveredValue9.length;
         if (recoveredValue8 != recoveredValue10) {
            return (byte)(recoveredValue7);
         } else {
            this.spr_u2018_ = 0;
            this.spr_u2444__uFE3C_();
            return (byte)(recoveredValue7);
         }
      } else {
         com.spire.presentation.packages.sprff recoveredValue11 = this.spr_u2031_;
         byte[] recoveredValue12 = this.spr_u2026_;
         byte[] recoveredValue13 = this.spr_u2020_;
         int recoveredValue14 = ((com.spire.presentation.packages.sprff)(recoveredValue11)).spr_u2543_((byte[])(recoveredValue12), (int)(0), (byte[])(recoveredValue13), (int)(0));
         byte[] recoveredValue15 = this.spr_u2020_;
         int recoveredValue16 = this.spr_u2018_;
         int recoveredValue17 = (recoveredValue16 + 1);
         this.spr_u2018_ = recoveredValue17;
         byte recoveredValue18 = recoveredValue15[recoveredValue16];
         int recoveredValue19 = (recoveredValue18 ^ arg0);
         byte recoveredValue20 = (byte)(recoveredValue19);
         return (byte)(recoveredValue20);
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      if (sprt instanceof sprnjd) {
         sprnjd sprnjd;
         System.arraycopy((sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */(), 0, this.spr_u201D_, 0, this.spr_u201D_.length);
         if (sprnjd.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, sprnjd.spr_u25D1_/* $VF was: spr◑ */());
         }

         this.spr_u2504_/* $VF was: spr┄ */();
      } else {
         throw new IllegalArgumentException(sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0010Xyv6\u007f<;+~(n0i<hyK8i8v<o<i*L0o1R\u000f"));
      }
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      byte[] abyte1 = new byte[this.spr_u201D_.length];
      byte b0 = 1;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2026_, 0, abyte, 0, abyte.length);

      int i;
      for (int k = i = abyte.length - 1; k >= 1; k = i) {
         int j;
         if ((j = abyte[i] - this.spr_u201D_[i]) < 0) {
            int i1 = i - 1;
            b0 = (byte)(abyte[i - 1] - 1);
            j += 256;
            abyte[i1] = b0;
         }

         int l = i;
         b0 = (byte)j;
         i--;
         abyte[l] = b0;
      }

      return sprtsa.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte, abyte.length - 8) * this.spr_u203C_ + this.spr_u2018_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      System.arraycopy(this.spr_u201D_, 0, this.spr_u2026_, 0, this.spr_u2026_.length);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2018_ = 0;
   }

   @Override
   public long spr_u21A1__uFEFF__u2014_(long arg0) {
      this.spr_u2512__uFE3C_((long)(arg0));
      com.spire.presentation.packages.sprff recoveredValue0 = this.spr_u2031_;
      byte[] recoveredValue1 = this.spr_u2026_;
      byte[] recoveredValue2 = this.spr_u2020_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprff)(recoveredValue0)).spr_u2543_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue2), (int)(0));
      return (long)(arg0);
   }

   private void spr_u2512__uFE3C_(long arg0) {
      int recoveredValue0 = (arg0 > 0L ? 1 : arg0 == 0L ? 0 : -1);
      if (recoveredValue0 < 0) {
         long recoveredValue1 = -(arg0);
         int recoveredValue2 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2018_;
         long recoveredValue3 = (long)(recoveredValue2);
         long recoveredValue4 = (recoveredValue1 - recoveredValue3);
         int recoveredValue5 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u203C_;
         long recoveredValue6 = (long)(recoveredValue5);
         long recoveredValue7 = (recoveredValue4 / recoveredValue6);
         long recoveredValue8 = recoveredValue7;
         long recoveredValue9 = 0L;
         long recoveredValue10 = (long)(recoveredValue9);
         long recoveredValue11 = (long)(0L);
         looprecoveredValue12: while (true) {
            int recoveredValue13 = (recoveredValue11 > recoveredValue8 ? 1 : recoveredValue11 == recoveredValue8 ? 0 : -1);
            if (recoveredValue13 == 0) {
               int recoveredValue14 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2018_;
               long recoveredValue15 = (long)(recoveredValue14);
               long recoveredValue16 = (recoveredValue15 + arg0);
               int recoveredValue17 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u203C_;
               long recoveredValue18 = (long)(recoveredValue17);
               long recoveredValue19 = (recoveredValue18 * recoveredValue8);
               long recoveredValue20 = (recoveredValue16 + recoveredValue19);
               int recoveredValue21 = (int)(recoveredValue20);
               int recoveredValue22 = recoveredValue21;
               if (recoveredValue21 < 0) {
                  this.spr_u2013__u06E9_();
                  int recoveredValue23 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u203C_;
                  int recoveredValue24 = (recoveredValue23 + recoveredValue22);
                  ((com.spire.presentation.packages.sprcmd)(this)).spr_u2018_ = recoveredValue24;
                  return;
               } else {
                  ((com.spire.presentation.packages.sprcmd)(this)).spr_u2018_ = 0;
                  return;
               }
            } else {
               this.spr_u2013__u06E9_();
               long recoveredValue25 = (recoveredValue10 + 1L);
               long recoveredValue26 = recoveredValue25;
               long recoveredValue27 = (long)(recoveredValue26);
               long recoveredValue28 = (long)(recoveredValue25);
               recoveredValue10 = recoveredValue27;
               recoveredValue11 = recoveredValue28;
               continue looprecoveredValue12;
            }
         }
      } else {
         int recoveredValue29 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2018_;
         long recoveredValue30 = (long)(recoveredValue29);
         long recoveredValue31 = (arg0 + recoveredValue30);
         int recoveredValue32 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u203C_;
         long recoveredValue33 = (long)(recoveredValue32);
         long recoveredValue34 = (recoveredValue31 / recoveredValue33);
         long recoveredValue35 = recoveredValue34;
         long recoveredValue36 = 0L;
         long recoveredValue37 = (long)(recoveredValue36);
         long recoveredValue38 = (long)(0L);
         looprecoveredValue39: while (true) {
            int recoveredValue40 = (recoveredValue38 > recoveredValue35 ? 1 : recoveredValue38 == recoveredValue35 ? 0 : -1);
            if (recoveredValue40 == 0) {
               int recoveredValue41 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2018_;
               long recoveredValue42 = (long)(recoveredValue41);
               long recoveredValue43 = (arg0 + recoveredValue42);
               int recoveredValue44 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u203C_;
               long recoveredValue45 = (long)(recoveredValue44);
               long recoveredValue46 = (recoveredValue45 * recoveredValue35);
               long recoveredValue47 = (recoveredValue43 - recoveredValue46);
               int recoveredValue48 = (int)(recoveredValue47);
               ((com.spire.presentation.packages.sprcmd)(this)).spr_u2018_ = recoveredValue48;
               return;
            } else {
               this.spr_u2444__uFE3C_();
               long recoveredValue49 = (recoveredValue37 + 1L);
               long recoveredValue50 = recoveredValue49;
               long recoveredValue51 = (long)(recoveredValue50);
               long recoveredValue52 = (long)(recoveredValue49);
               recoveredValue37 = recoveredValue51;
               recoveredValue38 = recoveredValue52;
               continue looprecoveredValue39;
            }
         }
      }
   }

   private void spr_u2444__uFE3C_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2026_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(recoveredValue2);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 < 0) {
            return;
         } else {
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2026_;
            byte recoveredValue8 = recoveredValue7[recoveredValue4];
            int recoveredValue9 = (recoveredValue8 + 1);
            byte recoveredValue10 = (byte)(recoveredValue9);
            recoveredValue7[recoveredValue4] = recoveredValue10;
            if (recoveredValue10 != 0) {
               return;
            } else {
               int recoveredValue11 = recoveredValue4 + (-1);
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue4 = recoveredValue12;
               recoveredValue5 = recoveredValue13;
               continue looprecoveredValue6;
            }
         }
      }
   }

   private void spr_u2013__u06E9_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2026_;
      byte recoveredValue1 = recoveredValue0[0];
      if (recoveredValue1 != 0) {
         byte[] recoveredValue2 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2026_;
         int recoveredValue3 = recoveredValue2.length;
         int recoveredValue4 = (recoveredValue3 - 1);
         int recoveredValue5 = recoveredValue4;
         int recoveredValue6 = (int)(recoveredValue5);
         int recoveredValue7 = (int)(recoveredValue4);
         looprecoveredValue8: while (true) {
            if (recoveredValue7 < 0) {
               return;
            } else {
               byte[] recoveredValue9 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2026_;
               byte recoveredValue10 = recoveredValue9[recoveredValue6];
               int recoveredValue11 = (recoveredValue10 - 1);
               byte recoveredValue12 = (byte)(recoveredValue11);
               recoveredValue9[recoveredValue6] = recoveredValue12;
               if (recoveredValue12 != -1) {
                  return;
               } else {
                  int recoveredValue13 = recoveredValue6 + (-1);
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(recoveredValue13);
                  recoveredValue6 = recoveredValue14;
                  recoveredValue7 = recoveredValue15;
                  continue looprecoveredValue8;
               }
            }
         }
      } else {
         int recoveredValue16 = 0;
         byte[] recoveredValue17 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2026_;
         int recoveredValue18 = recoveredValue17.length;
         int recoveredValue19 = (recoveredValue18 - 1);
         int recoveredValue20 = recoveredValue19;
         int recoveredValue21 = (int)(recoveredValue16);
         int recoveredValue22 = (int)(recoveredValue20);
         int recoveredValue23 = (int)(recoveredValue19);
         looprecoveredValue24: while (true) {
            if (recoveredValue23 <= 0) {
               if (!(recoveredValue21 != 0)) {
                  java.lang.IllegalStateException recoveredValue28 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("=\t(\u00181\r(](\u0012|\u000f9\u0019)\u001e9]?\u0012)\u0013(\u0018.],\u001c/\t|\u00079\u000f3S"))))));
                  throw recoveredValue28;
               }
               byte[] recoveredValue29 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2026_;
               int recoveredValue30 = recoveredValue29.length;
               int recoveredValue31 = (recoveredValue30 - 1);
               int recoveredValue32 = recoveredValue31;
               int recoveredValue33 = (int)(recoveredValue32);
               int recoveredValue34 = (int)(recoveredValue31);
               looprecoveredValue35: while (true) {
                  if (recoveredValue34 < 0) {
                     return;
                  } else {
                     byte[] recoveredValue36 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2026_;
                     byte recoveredValue37 = recoveredValue36[recoveredValue33];
                     int recoveredValue38 = (recoveredValue37 - 1);
                     byte recoveredValue39 = (byte)(recoveredValue38);
                     recoveredValue36[recoveredValue33] = recoveredValue39;
                     if (recoveredValue39 != -1) {
                        return;
                     } else {
                        int recoveredValue40 = recoveredValue33 + (-1);
                        int recoveredValue41 = (int)(recoveredValue40);
                        int recoveredValue42 = (int)(recoveredValue40);
                        recoveredValue33 = recoveredValue41;
                        recoveredValue34 = recoveredValue42;
                        continue looprecoveredValue35;
                     }
                  }
               }
            } else {
               byte[] recoveredValue43 = ((com.spire.presentation.packages.sprcmd)(this)).spr_u2026_;
               byte recoveredValue44 = recoveredValue43[recoveredValue22];
               if (recoveredValue44 == 0) {
                  int recoveredValue45 = recoveredValue22 + (-1);
                  int recoveredValue46 = (int)(recoveredValue21);
                  int recoveredValue47 = (int)(recoveredValue45);
                  int recoveredValue48 = (int)(recoveredValue45);
                  recoveredValue21 = recoveredValue46;
                  recoveredValue22 = recoveredValue47;
                  recoveredValue23 = recoveredValue48;
                  continue looprecoveredValue24;
               } else {
                  int recoveredValue49 = 1;
                  int recoveredValue50 = recoveredValue22 + (-1);
                  int recoveredValue51 = (int)(recoveredValue49);
                  int recoveredValue52 = (int)(recoveredValue50);
                  int recoveredValue53 = (int)(recoveredValue50);
                  recoveredValue21 = recoveredValue51;
                  recoveredValue22 = recoveredValue52;
                  recoveredValue23 = recoveredValue53;
                  continue looprecoveredValue24;
               }
            }
         }
      }
   }
}
