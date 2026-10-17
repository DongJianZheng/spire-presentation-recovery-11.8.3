package com.spire.presentation.packages;

public abstract class sprloea implements sprxpa {
   private final int spr_u2046_;
   private int spr_u2122_;
   private sprcrfa spr_u2021_ = new sprcrfa();
   private final long spr_u2022_;
   private int spr_u00AE_;
   private int spr_u00A9_;
   private long spr_u2019_;
   private final int spr_u00B6_;
   private int spr_u201C_;
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private long spr_u2026_;
   private final int spr_u203C_;
   private final long spr_u201D_;
   private long spr_u2031_;

   public int spr_u250F__u00A7__uFEFF__u2014_/* $VF was: spr┏§﻿— */() {
      return this.spr_u2046_;
   }

   @Override
   public void spr_u25CF__u2018_(int[] arg0, int[] arg1) {
      byte[] recoveredValue0 = this.spr_u2018_;
      if (recoveredValue0 == null) {
         return;
      } else {
         long recoveredValue1 = this.spr_u2019_;
         int recoveredValue2 = this.spr_u2046_;
         long recoveredValue3 = (long)(recoveredValue2);
         int recoveredValue4 = (recoveredValue1 > recoveredValue3 ? 1 : recoveredValue1 == recoveredValue3 ? 0 : -1);
         if (recoveredValue4 < 0) {
            return;
         } else {
            byte[] recoveredValue5 = this.spr_u2018_;
            int recoveredValue6 = this.spr_u201C_;
            int recoveredValue7 = this.spr_u2122_;
            this.spr_u25D1__u00A7__uFEFF__u2014_((int[])(arg0), (int[])(arg1), (byte[])(recoveredValue5), (int)(recoveredValue6), (int)(recoveredValue7));
            return;
         }
      }
   }

   public sprloea(int i, int j, int k, sprcrfa sprcrfa) {
      this.spr_u203C_ = j;
      this.spr_u00B6_ = k;
      this.spr_u201D_ = (8 - this.spr_u203C_ * i % 8) % 8;
      this.spr_u2022_ = (this.spr_u203C_ * i + 7) / 8 * 8;
      this.spr_u2046_ = i;
      sprcrfa.spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u2021_);
      this.spr_u00A9_ = (int)(this.spr_u2021_.spr_u250E__u250A_/* $VF was: spr┎┊ */() * this.spr_u2022_ / 8L);
   }

   public void spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(byte[] abyte, int i, int j, int k) {
   }

   @Override
   public int spr_u2440__u2019_/* $VF was: spr⑀’ */() {
      return this.spr_u00AE_;
   }

   @Override
   public sprkrfa spr_u2545__u2019_/* $VF was: spr╅’ */() {
      int i = (int)(this.spr_u2026_ / this.spr_u2022_);
      int j = (int)(this.spr_u2026_ % this.spr_u2022_ / this.spr_u2046_);
      return new sprkrfa(j, i);
   }

   @Override
   public void spr_u2507__u2019_/* $VF was: spr┇’ */(int i) {
      this.spr_u2026_ = i * this.spr_u2022_;
      this.spr_u00A9_ = (int)(((long)this.spr_u2021_.spr_u250E__u250A_/* $VF was: spr┎┊ */() - i) * this.spr_u2022_ / 8L);
   }

   @Override
   public void spr_u2023__u2019_/* $VF was: spr‣’ */(int i, int j) {
      this.spr_u2026_ = j * this.spr_u2022_ + (long)i * this.spr_u2046_;
      this.spr_u00A9_ = 0;
   }

   public abstract void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k);

   public void spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */() {
   }

   @Override
   public void spr_u232E__u2019_/* $VF was: spr⌮’ */(byte[] abyte, int i, int[] aint, int[] aint1) {
      if (aint == null) {
         throw new sprkyja("colors");
      }

      if (aint.length - aint1[0] <= 0) {
         throw new sprawja("colors", sprxuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("__rPsJ<XuRp\u001e\u007fQpQnM2\u001e_Vy]w\u001ehVy\u001euP\u007fQqWrY<_nL}G2"));
      }

      if (i < 0) {
         throw new sprawja(sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\\a}cTvWq"), sprxuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("{dNy]h[x\u001elQoWhWj[<WrJyYyL2"));
      }

      int j = 0;
      int k3;
      if (this.spr_u00A9_ > 0) {
         int k = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(i, this.spr_u00A9_);
         k3 = j += k;
         this.spr_u2026_ += k * 8;
         this.spr_u00A9_ -= k;
      } else {
         if (this.spr_u2018_ != null) {
            if (this.spr_u2019_ >= this.spr_u2046_) {
               throw new spreica(
                  sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "fmW%_`Fm]a\u0012F]kD`@q\u0012rSv\u0012fSi^`V%[kQj@wWfFiK+\u0012HWqZjV%tl^i~`Tqdd^pWv\u0012vZjGiV%P`\u0012fSi^`V%Tl@vF%Sv\u0012qZ`@`\u0012lA%Aj_`\u0012aSqS%B`\\a[kU%Fj\u0012c[i^+"
                  )
               );
            }

            long k2 = (this.spr_u2046_ - this.spr_u2019_ + 7L) / 8L;
            long l = sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(i - j, k2);
            long i1;
            byte[] abyte2 = new byte[(int)(i1 = this.spr_u2122_ + l)];
            byte b0 = 1;
            byte[] abyte1 = abyte2;

            int j1;
            for (int l2 = j1 = 0; l2 < this.spr_u2122_; l2 = j1) {
               int l3 = j1;
               b0 = this.spr_u2018_[j1];
               j1++;
               abyte1[l3] = b0;
            }

            for (int i3 = j1; i3 < i1; i3 = j1) {
               byte b1 = abyte[j];
               j++;
               abyte1[j1] = b1;
               j1++;
               this.spr_u2122_++;
            }

            this.spr_u2018_ = abyte1;
            this.spr_u2019_ += l * 8L;
            if (l == k2) {
               int k1 = (int)(this.spr_u2026_ / this.spr_u2022_);
               int l1 = (int)(this.spr_u2026_ % this.spr_u2022_ / this.spr_u2046_);
               int i2 = (int)(this.spr_u2019_ / this.spr_u2046_);
               if (this.spr_u2021_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
                  i2 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u203C_ - l1, i2);
                  k3 = l1;
               } else {
                  i2 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2021_.spr_u2109__u2513_/* $VF was: spr℉┓ */() - l1, i2);
                  k3 = l1;
               }

               if (k3 == 0) {
                  this.spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */();
               }

               sprloea sprloea;
               if (l1 < this.spr_u2021_.spr_u2580__u2509_/* $VF was: spr▀┉ */()) {
                  sprloea = this;
                  int j2 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2021_.spr_u2580__u2509_/* $VF was: spr▀┉ */() - l1, i2);
                  this.spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(abyte1, this.spr_u201C_, this.spr_u2020_, j2);
                  this.spr_u2026_ = this.spr_u2026_ + j2 * this.spr_u2046_;
               } else {
                  i2 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(i2, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint).spr_u2031__u2013_/* $VF was: spr‱– */() - aint1[0]);
                  this.spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(aint, aint1, abyte1, this.spr_u201C_, this.spr_u2020_, i2);
                  if ((l1 = l1 + i2) == this.spr_u203C_) {
                     long j3 = ++k1;
                     sprloea = this;
                     this.spr_u2026_ = j3 * this.spr_u2022_;
                  } else {
                     sprloea = this;
                     this.spr_u2026_ = this.spr_u2026_ + i2 * this.spr_u2046_;
                  }
               }

               if (sprloea.spr_u2026_ % 8L > 0L) {
                  j--;
               }

               this.spr_u2018_ = null;
               this.spr_u201C_ = 0;
               this.spr_u2122_ = 0;
               this.spr_u2020_ = 0;
               this.spr_u2019_ = 0L;
            }
         }

         k3 = j;
      }

      if (k3 < i) {
         this.spr_u25D1__u00A7__uFEFF__u2014_/* $VF was: spr◑§﻿— */(aint, aint1, abyte, j, i);
      }

      this.spr_u00AE_ += i;
   }

   @Override
   public boolean spr_u25A6__u2018_/* $VF was: spr▦‘ */() {
      return this.spr_u2018_ != null;
   }

   private void spr_u25D1__u00A7__uFEFF__u2014_(int[] arg0, int[] arg1, byte[] arg2, int arg3, int arg4) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
      long recoveredValue1 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
      long recoveredValue2 = (recoveredValue0 / recoveredValue1);
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      long recoveredValue5 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
      long recoveredValue6 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
      long recoveredValue7 = (recoveredValue5 % recoveredValue6);
      int recoveredValue8 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
      long recoveredValue9 = (long)(recoveredValue8);
      long recoveredValue10 = (recoveredValue7 / recoveredValue9);
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.sprloea)(this)).spr_u00B6_;
      if (recoveredValue4 >= recoveredValue13) {
         return;
      } else {
         int recoveredValue14 = ((com.spire.presentation.packages.sprloea)(this)).spr_u203C_;
         if (recoveredValue12 >= recoveredValue14) {
            return;
         } else {
            long recoveredValue15 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
            long recoveredValue16 = (recoveredValue15 % 8L);
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = recoveredValue17;
            long recoveredValue19 = (long)(arg4);
            long recoveredValue20 = (long)(arg3);
            long recoveredValue21 = (recoveredValue19 - recoveredValue20);
            long recoveredValue22 = (recoveredValue21 * 8L);
            long recoveredValue23 = (long)(recoveredValue18);
            long recoveredValue24 = (recoveredValue22 - recoveredValue23);
            long recoveredValue25 = recoveredValue24;
            int recoveredValue26 = (int)(arg3);
            int recoveredValue27 = (int)(recoveredValue4);
            int recoveredValue28 = (int)(recoveredValue12);
            int recoveredValue29 = (int)(recoveredValue18);
            long recoveredValue30 = (long)(recoveredValue25);
            long recoveredValue31 = (long)(recoveredValue24);
            looprecoveredValue32: while (true) {
               int recoveredValue33 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
               long recoveredValue34 = (long)(recoveredValue33);
               int recoveredValue35 = (recoveredValue31 > recoveredValue34 ? 1 : recoveredValue31 == recoveredValue34 ? 0 : -1);
               if (recoveredValue35 < 0) {
                  this.spr_u2521__u00A7__uFEFF__u2014_((byte[])(arg2), (int)(recoveredValue26), (int)(arg4), (int)(recoveredValue29), (long)(recoveredValue30), (int)(recoveredValue28), (int)(recoveredValue27));
                  return;
               } else {
                  int recoveredValue36 = arg1[0];
                  int recoveredValue37 = arg0.length;
                  if (recoveredValue36 >= recoveredValue37) {
                     this.spr_u2521__u00A7__uFEFF__u2014_((byte[])(arg2), (int)(recoveredValue26), (int)(arg4), (int)(recoveredValue29), (long)(recoveredValue30), (int)(recoveredValue28), (int)(recoveredValue27));
                     return;
                  } else {
                     int recoveredValue38 = 0;
                     com.spire.presentation.packages.sprcrfa recoveredValue39 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
                     boolean recoveredValue40 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue39)).spr_u250A__u2013_();
                     int recoveredValue81;
                     int recoveredValue82;
                     int recoveredValue83;
                     int recoveredValue84;
                     int recoveredValue85;
                     int recoveredValue86;
                     joinrecoveredValue41: {
               if ((recoveredValue40 ? 1 : 0) == 0) {
                        int[] recoveredValue42 = new int[1];
                        recoveredValue42[0] = recoveredValue26;
                        int[] recoveredValue43 = recoveredValue42;
                        int[] recoveredValue44 = new int[1];
                        recoveredValue44[0] = recoveredValue28;
                        int[] recoveredValue45 = recoveredValue44;
                        int[] recoveredValue46 = new int[1];
                        recoveredValue46[0] = recoveredValue27;
                        int[] recoveredValue47 = recoveredValue46;
                        this.spr_u233A__u00B6__uFEFF__u2014_((byte[])(arg2), (int[])(recoveredValue43), (long)(recoveredValue30), (int[])(recoveredValue45), (int[])(recoveredValue47));
                        int recoveredValue48 = recoveredValue43[0];
                        int recoveredValue49 = recoveredValue48;
                        int recoveredValue50 = recoveredValue45[0];
                        int recoveredValue51 = recoveredValue50;
                        int recoveredValue52 = recoveredValue47[0];
                        int recoveredValue53 = recoveredValue52;
                        long recoveredValue54 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                        long recoveredValue55 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_;
                        int recoveredValue56 = (recoveredValue54 > recoveredValue55 ? 1 : recoveredValue54 == recoveredValue55 ? 0 : -1);
                        int recoveredValue69;
                        int recoveredValue70;
                        joinrecoveredValue57: {
                  if (recoveredValue56 != 0) {
                           recoveredValue69 = (int)(recoveredValue29);
                  recoveredValue70 = (int)(recoveredValue38);
                           break joinrecoveredValue57;
                        } else {
                           long recoveredValue59 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                           long recoveredValue60 = (recoveredValue59 % 8L);
                           int recoveredValue61 = (int)(recoveredValue60);
                           int recoveredValue62 = recoveredValue61;
                           long recoveredValue63 = (long)(recoveredValue49);
                           long recoveredValue64 = (long)(arg4);
                           long recoveredValue65 = (long)(recoveredValue62);
                           int recoveredValue66 = this.spr_u2500__u00A7__uFEFF__u2014_((long)(recoveredValue63), (long)(recoveredValue64), (long)(recoveredValue65), (int)(recoveredValue51));
                           int recoveredValue67 = recoveredValue66;
                           recoveredValue69 = (int)(recoveredValue62);
                  recoveredValue70 = (int)(recoveredValue67);
                           break joinrecoveredValue57;
                        }
                        }
                        recoveredValue81 = (int)(recoveredValue49);
               recoveredValue82 = (int)(recoveredValue53);
               recoveredValue83 = (int)(recoveredValue51);
               recoveredValue84 = (int)(recoveredValue69);
               recoveredValue85 = (int)(recoveredValue70);
               recoveredValue86 = (int)(recoveredValue70);
                        break joinrecoveredValue41;
                     } else {
                        int recoveredValue72 = ((com.spire.presentation.packages.sprloea)(this)).spr_u203C_;
                        int recoveredValue73 = (recoveredValue72 - recoveredValue28);
                        int recoveredValue74 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
                        long recoveredValue75 = (long)(recoveredValue74);
                        long recoveredValue76 = (recoveredValue30 / recoveredValue75);
                        int recoveredValue77 = (int)(recoveredValue76);
                        int recoveredValue78 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue73), (int)(recoveredValue77));
                        int recoveredValue79 = recoveredValue78;
                        recoveredValue81 = (int)(recoveredValue26);
               recoveredValue82 = (int)(recoveredValue27);
               recoveredValue83 = (int)(recoveredValue28);
               recoveredValue84 = (int)(recoveredValue29);
               recoveredValue85 = (int)(recoveredValue79);
               recoveredValue86 = (int)(recoveredValue78);
                        break joinrecoveredValue41;
                     }
                     }
                     int recoveredValue87 = arg0.length;
                     int recoveredValue88 = arg1[0];
                     int recoveredValue89 = (recoveredValue87 - recoveredValue88);
                     int recoveredValue90 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue86), (int)(recoveredValue89));
                     int recoveredValue91 = recoveredValue90;
                     int recoveredValue123;
                     int recoveredValue124;
                     int recoveredValue125;
                     joinrecoveredValue92: {
               if (recoveredValue90 <= 0) {
                        recoveredValue123 = (int)(recoveredValue81);
               recoveredValue124 = (int)(recoveredValue82);
               recoveredValue125 = (int)(recoveredValue83);
                        break joinrecoveredValue92;
                     } else {
                        joinrecoveredValue94: {
                  if (recoveredValue83 != 0) {
                           
                           break joinrecoveredValue94;
                        } else {
                           ((com.spire.presentation.packages.sprloea)(this)).spr_u2556__u00B6__uFEFF__u2014_();
                           
                           break joinrecoveredValue94;
                        }
                        }
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u00B6__u00B6__uFEFF__u2014_((int[])(arg0), (int[])(arg1), (byte[])(arg2), (int)(recoveredValue81), (int)(recoveredValue84), (int)(recoveredValue91));
                        int recoveredValue97 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
                        int recoveredValue98 = (recoveredValue91 * recoveredValue97);
                        int recoveredValue99 = (recoveredValue98 + recoveredValue84);
                        int recoveredValue100 = (recoveredValue99 / 8);
                        int recoveredValue101 = recoveredValue100;
                        int recoveredValue102 = (recoveredValue81 + recoveredValue101);
                        int recoveredValue103 = recoveredValue102;
                        int recoveredValue104 = (recoveredValue83 + recoveredValue91);
                        int recoveredValue105 = recoveredValue104;
                        long recoveredValue106 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                        int recoveredValue107 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
                        int recoveredValue108 = (recoveredValue91 * recoveredValue107);
                        long recoveredValue109 = (long)(recoveredValue108);
                        long recoveredValue110 = (recoveredValue106 + recoveredValue109);
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_ = recoveredValue110;
                        int recoveredValue111 = ((com.spire.presentation.packages.sprloea)(this)).spr_u203C_;
                        if (recoveredValue105 != recoveredValue111) {
                           recoveredValue123 = (int)(recoveredValue103);
               recoveredValue124 = (int)(recoveredValue82);
               recoveredValue125 = (int)(recoveredValue105);
                           break joinrecoveredValue92;
                        } else {
                           int recoveredValue113 = 0;
                           long recoveredValue114 = ((com.spire.presentation.packages.sprloea)(this)).spr_u201D_;
                           int recoveredValue115 = recoveredValue82 + (1);
                           int recoveredValue116 = (recoveredValue114 > 0L ? 1 : recoveredValue114 == 0L ? 0 : -1);
                           if (recoveredValue116 <= 0) {
                              recoveredValue123 = (int)(recoveredValue103);
               recoveredValue124 = (int)(recoveredValue115);
               recoveredValue125 = (int)(recoveredValue113);
                              break joinrecoveredValue92;
                           } else {
                              long recoveredValue118 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                              int recoveredValue119 = recoveredValue103 + (1);
                              long recoveredValue120 = ((com.spire.presentation.packages.sprloea)(this)).spr_u201D_;
                              long recoveredValue121 = (recoveredValue118 + recoveredValue120);
                              ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_ = recoveredValue121;
                              recoveredValue123 = (int)(recoveredValue119);
               recoveredValue124 = (int)(recoveredValue115);
               recoveredValue125 = (int)(recoveredValue113);
                              break joinrecoveredValue92;
                           }
                        }
                     }
                     }
                     long recoveredValue126 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                     long recoveredValue127 = (recoveredValue126 % 8L);
                     int recoveredValue128 = (int)(recoveredValue127);
                     int recoveredValue129 = recoveredValue128;
                     int recoveredValue130 = (arg4 - recoveredValue123);
                     int recoveredValue131 = (recoveredValue130 * 8);
                     int recoveredValue132 = (recoveredValue131 - recoveredValue129);
                     long recoveredValue133 = (long)(recoveredValue132);
                     long recoveredValue134 = recoveredValue133;
                     int recoveredValue135 = (int)(recoveredValue123);
                     int recoveredValue136 = (int)(recoveredValue124);
                     int recoveredValue137 = (int)(recoveredValue125);
                     int recoveredValue138 = (int)(recoveredValue129);
                     long recoveredValue139 = (long)(recoveredValue134);
                     long recoveredValue140 = (long)(recoveredValue133);
                     recoveredValue26 = recoveredValue135;
                     recoveredValue27 = recoveredValue136;
                     recoveredValue28 = recoveredValue137;
                     recoveredValue29 = recoveredValue138;
                     recoveredValue30 = recoveredValue139;
                     recoveredValue31 = recoveredValue140;
                     continue looprecoveredValue32;
                  }
               }
            }
         }
      }
   }

   private int spr_u2500__u00A7__uFEFF__u2014_(long arg0, long arg1, long arg2, int arg3) {
      long recoveredValue0 = (arg1 - arg0);
      long recoveredValue1 = (recoveredValue0 * 8L);
      long recoveredValue2 = (recoveredValue1 - arg2);
      int recoveredValue3 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
      long recoveredValue4 = (long)(recoveredValue3);
      long recoveredValue5 = (recoveredValue2 / recoveredValue4);
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprcrfa recoveredValue8 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue8)).spr_u2109__u2513_();
      int recoveredValue10 = (recoveredValue9 - arg3);
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue7), (int)(recoveredValue11));
      return (int)(recoveredValue12);
   }

   private void spr_u2521__u00A7__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6) {
      if (!(arg2 != arg1)) {
         ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_ = null;
         ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_ = 0;
         ((com.spire.presentation.packages.sprloea)(this)).spr_u201C_ = 0;
         ((com.spire.presentation.packages.sprloea)(this)).spr_u2020_ = 0;
         ((com.spire.presentation.packages.sprloea)(this)).spr_u2019_ = 0L;
         return;
      }
      int recoveredValue0 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
      long recoveredValue1 = (long)(recoveredValue0);
      int recoveredValue2 = (arg4 > recoveredValue1 ? 1 : arg4 == recoveredValue1 ? 0 : -1);
      if (recoveredValue2 >= 0) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
         long recoveredValue4 = (long)(recoveredValue3);
         int recoveredValue5 = (arg4 > recoveredValue4 ? 1 : arg4 == recoveredValue4 ? 0 : -1);
         joinrecoveredValue6: {
   if (recoveredValue5 < 0) {
            
            break joinrecoveredValue6;
         } else {
            ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_ = arg2;
            ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_ = arg0;
            ((com.spire.presentation.packages.sprloea)(this)).spr_u201C_ = arg1;
            ((com.spire.presentation.packages.sprloea)(this)).spr_u2020_ = arg3;
            ((com.spire.presentation.packages.sprloea)(this)).spr_u2019_ = arg4;
            
            break joinrecoveredValue6;
         }
         }
         return;
      } else {
         com.spire.presentation.packages.sprcrfa recoveredValue9 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
         boolean recoveredValue10 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue9)).spr_u250A__u2013_();
         if ((recoveredValue10 ? 1 : 0) != 0) {
            long recoveredValue11 = (long)(arg2);
            long recoveredValue12 = (long)(arg1);
            long recoveredValue13 = (recoveredValue11 - recoveredValue12);
            int recoveredValue14 = (int)(recoveredValue13);
            ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_ = recoveredValue14;
            int recoveredValue15 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_;
            byte[] recoveredValue16 = new byte[recoveredValue15];
            ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_ = recoveredValue16;
            int recoveredValue17 = 0;
            int recoveredValue18 = (int)(arg1);
            int recoveredValue19 = (int)(recoveredValue17);
            int recoveredValue20 = (int)(0);
            looprecoveredValue21: while (true) {
               int recoveredValue22 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_;
               if (recoveredValue20 >= recoveredValue22) {
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u201C_ = 0;
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u2020_ = arg3;
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u2019_ = arg4;
                  return;
               } else {
                  byte[] recoveredValue23 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_;
                  byte recoveredValue24 = arg0[recoveredValue18];
                  int recoveredValue25 = recoveredValue18 + (1);
                  int recoveredValue26 = recoveredValue19 + (1);
                  recoveredValue23[recoveredValue19] = recoveredValue24;
                  int recoveredValue27 = (int)(recoveredValue25);
                  int recoveredValue28 = (int)(recoveredValue26);
                  int recoveredValue29 = (int)(recoveredValue26);
                  recoveredValue18 = recoveredValue27;
                  recoveredValue19 = recoveredValue28;
                  recoveredValue20 = recoveredValue29;
                  continue looprecoveredValue21;
               }
            }
         } else {
            com.spire.presentation.packages.sprcrfa recoveredValue30 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
            boolean recoveredValue31 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue30)).spr_u2545__u2019__uFEFF__u2014_((int)(arg5), (int)(arg6));
            if ((recoveredValue31 ? 1 : 0) != 0) {
               long recoveredValue32 = (long)(arg2);
               long recoveredValue33 = (long)(arg1);
               long recoveredValue34 = (recoveredValue32 - recoveredValue33);
               int recoveredValue35 = (int)(recoveredValue34);
               ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_ = recoveredValue35;
               int recoveredValue36 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_;
               byte[] recoveredValue37 = new byte[recoveredValue36];
               ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_ = recoveredValue37;
               int recoveredValue38 = 0;
               int recoveredValue39 = (int)(arg1);
               int recoveredValue40 = (int)(recoveredValue38);
               int recoveredValue41 = (int)(0);
               looprecoveredValue42: while (true) {
                  int recoveredValue43 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_;
                  if (recoveredValue41 >= recoveredValue43) {
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u201C_ = 0;
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u2020_ = arg3;
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u2019_ = arg4;
                     return;
                  } else {
                     byte[] recoveredValue44 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_;
                     byte recoveredValue45 = arg0[recoveredValue39];
                     int recoveredValue46 = recoveredValue39 + (1);
                     int recoveredValue47 = recoveredValue40 + (1);
                     recoveredValue44[recoveredValue40] = recoveredValue45;
                     int recoveredValue48 = (int)(recoveredValue46);
                     int recoveredValue49 = (int)(recoveredValue47);
                     int recoveredValue50 = (int)(recoveredValue47);
                     recoveredValue39 = recoveredValue48;
                     recoveredValue40 = recoveredValue49;
                     recoveredValue41 = recoveredValue50;
                     continue looprecoveredValue42;
                  }
               }
            } else {
               com.spire.presentation.packages.sprcrfa recoveredValue51 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
               int recoveredValue52 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue51)).spr_u250E__u250A_();
               if (arg6 < recoveredValue52) {
                  long recoveredValue53 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                  long recoveredValue54 = (recoveredValue53 + arg4);
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_ = recoveredValue54;
                  long recoveredValue55 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
                  long recoveredValue56 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                  long recoveredValue57 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
                  long recoveredValue58 = (recoveredValue56 % recoveredValue57);
                  long recoveredValue59 = (recoveredValue55 - recoveredValue58);
                  long recoveredValue60 = (recoveredValue59 / 8L);
                  int recoveredValue61 = (int)(recoveredValue60);
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u00A9_ = recoveredValue61;
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_ = null;
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_ = 0;
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u201C_ = 0;
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u2020_ = 0;
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u2019_ = 0L;
                  return;
               } else {
                  com.spire.presentation.packages.sprcrfa recoveredValue62 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
                  int recoveredValue63 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue62)).spr_u2518__u250A_();
                  if (arg6 >= recoveredValue63) {
                     long recoveredValue64 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                     long recoveredValue65 = (recoveredValue64 + arg4);
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_ = recoveredValue65;
                     long recoveredValue66 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
                     long recoveredValue67 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                     long recoveredValue68 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
                     long recoveredValue69 = (recoveredValue67 % recoveredValue68);
                     long recoveredValue70 = (recoveredValue66 - recoveredValue69);
                     long recoveredValue71 = (recoveredValue70 / 8L);
                     int recoveredValue72 = (int)(recoveredValue71);
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u00A9_ = recoveredValue72;
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_ = null;
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_ = 0;
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u201C_ = 0;
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u2020_ = 0;
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u2019_ = 0L;
                     return;
                  } else {
                     com.spire.presentation.packages.sprcrfa recoveredValue73 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
                     int recoveredValue74 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue73)).spr_u2109__u2513_();
                     if (arg5 >= recoveredValue74) {
                        long recoveredValue75 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                        long recoveredValue76 = (recoveredValue75 + arg4);
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_ = recoveredValue76;
                        long recoveredValue77 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
                        long recoveredValue78 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                        long recoveredValue79 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
                        long recoveredValue80 = (recoveredValue78 % recoveredValue79);
                        long recoveredValue81 = (recoveredValue77 - recoveredValue80);
                        long recoveredValue82 = (recoveredValue81 / 8L);
                        int recoveredValue83 = (int)(recoveredValue82);
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u00A9_ = recoveredValue83;
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_ = null;
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_ = 0;
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u201C_ = 0;
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u2020_ = 0;
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u2019_ = 0L;
                        return;
                     } else {
                        long recoveredValue84 = (long)(arg2);
                        long recoveredValue85 = (long)(arg1);
                        long recoveredValue86 = (recoveredValue84 - recoveredValue85);
                        int recoveredValue87 = (int)(recoveredValue86);
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_ = recoveredValue87;
                        int recoveredValue88 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_;
                        byte[] recoveredValue89 = new byte[recoveredValue88];
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_ = recoveredValue89;
                        int recoveredValue90 = 0;
                        int recoveredValue91 = (int)(arg1);
                        int recoveredValue92 = (int)(recoveredValue90);
                        int recoveredValue93 = (int)(0);
                        looprecoveredValue94: while (true) {
                           int recoveredValue95 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2122_;
                           if (recoveredValue93 >= recoveredValue95) {
                              ((com.spire.presentation.packages.sprloea)(this)).spr_u201C_ = 0;
                              ((com.spire.presentation.packages.sprloea)(this)).spr_u2020_ = arg3;
                              ((com.spire.presentation.packages.sprloea)(this)).spr_u2019_ = arg4;
                              return;
                           } else {
                              byte[] recoveredValue96 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2018_;
                              byte recoveredValue97 = arg0[recoveredValue91];
                              int recoveredValue98 = recoveredValue91 + (1);
                              int recoveredValue99 = recoveredValue92 + (1);
                              recoveredValue96[recoveredValue92] = recoveredValue97;
                              int recoveredValue100 = (int)(recoveredValue98);
                              int recoveredValue101 = (int)(recoveredValue99);
                              int recoveredValue102 = (int)(recoveredValue99);
                              recoveredValue91 = recoveredValue100;
                              recoveredValue92 = recoveredValue101;
                              recoveredValue93 = recoveredValue102;
                              continue looprecoveredValue94;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u233A__u00B6__uFEFF__u2014_(byte[] arg0, int[] arg1, long arg2, int[] arg3, int[] arg4) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
      int recoveredValue1 = arg3[0];
      int recoveredValue2 = arg4[0];
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue0)).spr_u2545__u2019__uFEFF__u2014_((int)(recoveredValue1), (int)(recoveredValue2));
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         long recoveredValue4 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_ = recoveredValue4;
         return;
      }
      long recoveredValue5 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
      long recoveredValue6 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_;
      int recoveredValue7 = (recoveredValue5 > recoveredValue6 ? 1 : recoveredValue5 == recoveredValue6 ? 0 : -1);
      joinrecoveredValue8: {
if (recoveredValue7 < 0) {
         
         break joinrecoveredValue8;
      } else {
         int recoveredValue10 = arg4[0];
         com.spire.presentation.packages.sprcrfa recoveredValue11 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
         int recoveredValue12 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue11)).spr_u250E__u250A_();
         if (recoveredValue10 >= recoveredValue12) {
            int recoveredValue13 = arg4[0];
            com.spire.presentation.packages.sprcrfa recoveredValue14 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
            int recoveredValue15 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue14)).spr_u2518__u250A_();
            if (recoveredValue13 < recoveredValue15) {
               int recoveredValue16 = arg3[0];
               com.spire.presentation.packages.sprcrfa recoveredValue17 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
               int recoveredValue18 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue17)).spr_u2580__u2509_();
               if (recoveredValue16 >= recoveredValue18) {
                  int recoveredValue19 = arg4[0];
                  int recoveredValue20 = (recoveredValue19 + 1);
                  com.spire.presentation.packages.sprcrfa recoveredValue21 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
                  int recoveredValue22 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue21)).spr_u2518__u250A_();
                  if (recoveredValue20 != recoveredValue22) {
                     int recoveredValue23 = arg4[0];
                     int recoveredValue24 = (recoveredValue23 + 1);
                     long recoveredValue25 = (long)(recoveredValue24);
                     long recoveredValue26 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
                     long recoveredValue27 = (recoveredValue25 * recoveredValue26);
                     com.spire.presentation.packages.sprcrfa recoveredValue28 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
                     int recoveredValue29 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue28)).spr_u2580__u2509_();
                     int recoveredValue30 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
                     int recoveredValue31 = (recoveredValue29 * recoveredValue30);
                     long recoveredValue32 = (long)(recoveredValue31);
                     long recoveredValue33 = (recoveredValue27 + recoveredValue32);
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_ = recoveredValue33;
                     
                     break joinrecoveredValue8;
                  } else {
                     int recoveredValue35 = ((com.spire.presentation.packages.sprloea)(this)).spr_u00B6_;
                     long recoveredValue36 = (long)(recoveredValue35);
                     long recoveredValue37 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
                     long recoveredValue38 = (recoveredValue36 * recoveredValue37);
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_ = recoveredValue38;
                     
                     break joinrecoveredValue8;
                  }
               } else {
                  int recoveredValue40 = arg4[0];
                  long recoveredValue41 = (long)(recoveredValue40);
                  long recoveredValue42 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
                  long recoveredValue43 = (recoveredValue41 * recoveredValue42);
                  com.spire.presentation.packages.sprcrfa recoveredValue44 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
                  int recoveredValue45 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue44)).spr_u2580__u2509_();
                  int recoveredValue46 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
                  int recoveredValue47 = (recoveredValue45 * recoveredValue46);
                  long recoveredValue48 = (long)(recoveredValue47);
                  long recoveredValue49 = (recoveredValue43 + recoveredValue48);
                  ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_ = recoveredValue49;
                  
                  break joinrecoveredValue8;
               }
            } else {
               int recoveredValue51 = ((com.spire.presentation.packages.sprloea)(this)).spr_u00B6_;
               long recoveredValue52 = (long)(recoveredValue51);
               long recoveredValue53 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
               long recoveredValue54 = (recoveredValue52 * recoveredValue53);
               ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_ = recoveredValue54;
               
               break joinrecoveredValue8;
            }
         } else {
            com.spire.presentation.packages.sprcrfa recoveredValue56 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
            int recoveredValue57 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue56)).spr_u250E__u250A_();
            long recoveredValue58 = (long)(recoveredValue57);
            long recoveredValue59 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
            long recoveredValue60 = (recoveredValue58 * recoveredValue59);
            com.spire.presentation.packages.sprcrfa recoveredValue61 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
            int recoveredValue62 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue61)).spr_u2580__u2509_();
            int recoveredValue63 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
            int recoveredValue64 = (recoveredValue62 * recoveredValue63);
            long recoveredValue65 = (long)(recoveredValue64);
            long recoveredValue66 = (recoveredValue60 + recoveredValue65);
            ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_ = recoveredValue66;
            
            break joinrecoveredValue8;
         }
      }
      }
      long recoveredValue68 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
      long recoveredValue69 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
      long recoveredValue70 = (arg2 / recoveredValue69);
      long recoveredValue71 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
      long recoveredValue72 = (recoveredValue70 * recoveredValue71);
      long recoveredValue73 = (recoveredValue68 + recoveredValue72);
      long recoveredValue74 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_;
      long recoveredValue75 = com.spire.presentation.packages.sprrgga.spr_u25A6__u2042__uFEFF__u2014_((long)(recoveredValue73), (long)(recoveredValue74));
      long recoveredValue76 = recoveredValue75;
      long recoveredValue77 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
      long recoveredValue78 = (recoveredValue76 - recoveredValue77);
      long recoveredValue79 = (arg2 - recoveredValue78);
      long recoveredValue80 = recoveredValue79;
      long recoveredValue81 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
      long recoveredValue82 = (recoveredValue76 % recoveredValue81);
      long recoveredValue83 = (recoveredValue82 + recoveredValue80);
      long recoveredValue84 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
      int recoveredValue85 = (recoveredValue83 > recoveredValue84 ? 1 : recoveredValue83 == recoveredValue84 ? 0 : -1);
      long recoveredValue102;
      long recoveredValue103;
      joinrecoveredValue86: {
if (recoveredValue85 < 0) {
         recoveredValue102 = (long)(recoveredValue80);
recoveredValue103 = (long)(recoveredValue76);
         break joinrecoveredValue86;
      } else {
         long recoveredValue88 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
         long recoveredValue89 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
         long recoveredValue90 = (recoveredValue76 % recoveredValue89);
         long recoveredValue91 = (recoveredValue88 - recoveredValue90);
         long recoveredValue92 = recoveredValue91;
         long recoveredValue93 = (recoveredValue76 + recoveredValue92);
         long recoveredValue94 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_;
         long recoveredValue95 = com.spire.presentation.packages.sprrgga.spr_u25A6__u2042__uFEFF__u2014_((long)(recoveredValue93), (long)(recoveredValue94));
         long recoveredValue96 = recoveredValue95;
         long recoveredValue97 = (recoveredValue96 - recoveredValue76);
         long recoveredValue98 = (recoveredValue80 - recoveredValue97);
         long recoveredValue99 = recoveredValue98;
         long recoveredValue100 = recoveredValue96;
         recoveredValue102 = (long)(recoveredValue99);
recoveredValue103 = (long)(recoveredValue100);
         break joinrecoveredValue86;
      }
      }
      int recoveredValue104 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
      long recoveredValue105 = (long)(recoveredValue104);
      long recoveredValue106 = (recoveredValue102 / recoveredValue105);
      int recoveredValue107 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
      long recoveredValue108 = (long)(recoveredValue107);
      long recoveredValue109 = (recoveredValue106 * recoveredValue108);
      long recoveredValue110 = (recoveredValue103 + recoveredValue109);
      long recoveredValue111 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2031_;
      long recoveredValue112 = com.spire.presentation.packages.sprrgga.spr_u25A6__u2042__uFEFF__u2014_((long)(recoveredValue110), (long)(recoveredValue111));
      long recoveredValue113 = recoveredValue112;
      long recoveredValue114 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
      long recoveredValue115 = (recoveredValue112 / recoveredValue114);
      int recoveredValue116 = (int)(recoveredValue115);
      int recoveredValue117 = recoveredValue116;
      long recoveredValue118 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
      long recoveredValue119 = (recoveredValue113 % recoveredValue118);
      int recoveredValue120 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2046_;
      long recoveredValue121 = (long)(recoveredValue120);
      long recoveredValue122 = (recoveredValue119 / recoveredValue121);
      int recoveredValue123 = (int)(recoveredValue122);
      int recoveredValue124 = recoveredValue123;
      long recoveredValue125 = (recoveredValue113 / 8L);
      long recoveredValue126 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
      long recoveredValue127 = (recoveredValue126 / 8L);
      long recoveredValue128 = (recoveredValue125 - recoveredValue127);
      int recoveredValue129 = (int)(recoveredValue128);
      int recoveredValue130 = recoveredValue129;
      int recoveredValue131 = arg1[0];
      int recoveredValue132 = (recoveredValue131 + recoveredValue130);
      arg1[0] = recoveredValue132;
      com.spire.presentation.packages.sprcrfa recoveredValue133 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
      int recoveredValue134 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue133)).spr_u250E__u250A_();
      joinrecoveredValue135: {
if (recoveredValue117 < recoveredValue134) {
         
         break joinrecoveredValue135;
      } else {
         com.spire.presentation.packages.sprcrfa recoveredValue137 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
         int recoveredValue138 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue137)).spr_u2518__u250A_();
         if (recoveredValue117 >= recoveredValue138) {
            
            break joinrecoveredValue135;
         } else {
            com.spire.presentation.packages.sprcrfa recoveredValue140 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2021_;
            int recoveredValue141 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue140)).spr_u2109__u2513_();
            if (recoveredValue124 >= recoveredValue141) {
               
               break joinrecoveredValue135;
            } else {
               if (recoveredValue124 <= 0) {
                  
                  break joinrecoveredValue135;
               } else {
                  int recoveredValue144 = arg4[0];
                  if (recoveredValue144 >= recoveredValue117) {
                     int recoveredValue145 = arg3[0];
                     joinrecoveredValue146: {
               if (recoveredValue145 != 0) {
                        
                        break joinrecoveredValue146;
                     } else {
                        ((com.spire.presentation.packages.sprloea)(this)).spr_u2556__u00B6__uFEFF__u2014_();
                        
                        break joinrecoveredValue146;
                     }
                     }
                     int recoveredValue149 = arg1[0];
                     int recoveredValue150 = (recoveredValue149 - recoveredValue130);
                     long recoveredValue151 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_;
                     long recoveredValue152 = (recoveredValue151 % 8L);
                     int recoveredValue153 = (int)(recoveredValue152);
                     int recoveredValue154 = arg3[0];
                     int recoveredValue155 = (recoveredValue124 - recoveredValue154);
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u25A0__u00A7__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue150), (int)(recoveredValue153), (int)(recoveredValue155));
                     
                     break joinrecoveredValue135;
                  } else {
                     long recoveredValue157 = (long)(recoveredValue117);
                     long recoveredValue158 = ((com.spire.presentation.packages.sprloea)(this)).spr_u2022_;
                     long recoveredValue159 = (recoveredValue157 * recoveredValue158);
                     long recoveredValue160 = (recoveredValue113 - recoveredValue159);
                     long recoveredValue161 = (recoveredValue160 / 8L);
                     int recoveredValue162 = (int)(recoveredValue161);
                     int recoveredValue163 = recoveredValue162;
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u2556__u00B6__uFEFF__u2014_();
                     int recoveredValue164 = arg1[0];
                     int recoveredValue165 = (recoveredValue164 - recoveredValue163);
                     ((com.spire.presentation.packages.sprloea)(this)).spr_u25A0__u00A7__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue165), (int)(0), (int)(recoveredValue124));
                     
                     break joinrecoveredValue135;
                  }
               }
            }
         }
      }
      }
      arg3[0] = recoveredValue124;
      arg4[0] = recoveredValue117;
      ((com.spire.presentation.packages.sprloea)(this)).spr_u2026_ = recoveredValue113;
      return;
   }
}
