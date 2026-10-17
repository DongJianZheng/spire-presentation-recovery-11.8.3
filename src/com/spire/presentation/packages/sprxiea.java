package com.spire.presentation.packages;

public class sprxiea {
   private final int spr_uFE3B_;
   private int spr_u203B_;
   private int spr_u00A7_ = -1;
   private int spr_u2046_ = -1;
   private int spr_u2122_;
   private short[][] spr_u2021_;
   private final int spr_u2022_;
   private int spr_u00AE_;
   private int[][] spr_u00A9_;
   private byte[][] spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private final sprndea spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private final int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2557__u00AC__uFEFF__u2014_/* $VF was: spr╗¬﻿— */(int[] aint, int[] aint1, boolean i) {
      if (this.spr_u2018_.spr_u2022_ && i) {
         this.spr_u252F__u2013__uFEFF__u2014_/* $VF was: spr┯–﻿— */(aint, aint1);
      } else {
         int j = 0;
         int k = this.spr_u00AE_;

         for (int j1 = j; j1 < this.spr_u2031_ * this.spr_u2018_.spr_u2019_; j1 = j) {
            int l;
            for (int i1 = l = 0; i1 < this.spr_u2018_.spr_u2019_; i1 = l) {
               int k1 = k + l;
               int l1 = aint[j + l];
               l++;
               aint1[k1] = l1;
            }

            j += this.spr_u2018_.spr_u2019_;
            k += this.spr_u00B6_;
         }
      }
   }

   public void spr_u06E9__u00AC__uFEFF__u2014_/* $VF was: spr۩¬﻿— */(byte[][] abyte) {
      this.spr_u2019_ = abyte;
   }

   public void spr_u2031__u00AC__uFEFF__u2014_/* $VF was: spr‱¬﻿— */(byte[] abyte, byte[] abyte1, boolean i) {
      if (this.spr_u2018_.spr_u2022_ && i) {
         this.spr_u246B__u2013__uFEFF__u2014_/* $VF was: spr⑫–﻿— */(abyte, abyte1);
      } else {
         int j = 0;
         int k = this.spr_u00AE_;

         for (int j1 = j; j1 < this.spr_u2031_ * this.spr_u2018_.spr_u2019_; j1 = j) {
            int l;
            for (int i1 = l = 0; i1 < this.spr_u2018_.spr_u2019_; i1 = l) {
               int k1 = k + l;
               byte b0 = abyte[j + l];
               l++;
               abyte1[k1] = b0;
            }

            j += this.spr_u2018_.spr_u2019_;
            k += this.spr_u00B6_;
         }
      }
   }

   public void spr_u2524__u00A9__uFEFF__u2014_/* $VF was: spr┤©﻿— */(int i) {
      this.spr_u00A7_ = i;
      this.spr_u2046_ = i * this.spr_u201C_ + this.spr_u2020_;
      if (this.spr_u2046_ < 0 || this.spr_u2046_ >= this.spr_u2018_.spr_u2020_) {
         throw new sprmnea(
            sprcjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000B\u0006\u0003\u0010L\u0015\u0003O\u0003\u0016K\u000bPBP\nL\u0017O\u0006\u0003\fL\u0016\u0003\nB\u0012S\u0007M"
            )
         );
      }
   }

   public short[][] spr_u2326__u00A9__uFEFF__u2014_/* $VF was: spr⌦©﻿— */() {
      return this.spr_u2021_;
   }

   public int spr_u2526__u00AC__uFEFF__u2014_/* $VF was: spr┦¬﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u2022__u00A9__uFEFF__u2014_/* $VF was: spr•©﻿— */(short[][] ashort) {
      this.spr_u2021_ = ashort;
   }

   public sprxiea(sprndea sprndea) {
      this.spr_u2018_ = sprndea;
      this.spr_u203C_ = 0;
      sprxiea sprxiea;
      if (this.spr_u2018_.spr_u2022_) {
         this.spr_u201D_ = 8 / this.spr_u2018_.spr_u00AE_;
         this.spr_uFE3B_ = this.spr_u2018_.spr_u00AE_;
         if (this.spr_u2018_.spr_u00AE_ == 1) {
            sprxiea = this;
            this.spr_u2022_ = 128;
         } else if (this.spr_u2018_.spr_u00AE_ == 2) {
            sprxiea = this;
            this.spr_u2022_ = 192;
         } else {
            sprxiea = this;
            this.spr_u2022_ = 240;
         }
      } else {
         this.spr_u2022_ = this.spr_uFE3B_ = this.spr_u201D_ = 1;
         sprxiea = this;
      }

      sprxiea.spr_u2506__u2013__uFEFF__u2014_/* $VF was: spr┆–﻿— */(1);
      this.spr_u2524__u00A9__uFEFF__u2014_/* $VF was: spr┤©﻿— */(0);
   }

   public byte[][] spr_u257A__u2013__uFEFF__u2014_/* $VF was: spr╺–﻿— */() {
      return this.spr_u2019_;
   }

   public int spr_u215F__u2013__uFEFF__u2014_/* $VF was: spr⅟–﻿— */() {
      return this.spr_u215F__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅟﻿—﻿— */();
   }

   public void spr_u250B__u2013__uFEFF__u2014_/* $VF was: spr┋–﻿— */(int[][] aint) {
      this.spr_u00A9_ = aint;
   }

   public int spr_u215F__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅟﻿—﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2506__u2013__uFEFF__u2014_/* $VF was: spr┆–﻿— */(int i) {
      if (this.spr_u203C_ != i) {
         this.spr_u203C_ = i;
         sprxiea sprxiea;
         switch (this.spr_u203C_) {
            case 1:

               this.spr_u201C_ = this.spr_u203B_ = 8;
               this.spr_u2026_ = this.spr_u2020_ = 0;
               sprxiea = this;
               break;
            case 2:
               this.spr_u201C_ = this.spr_u203B_ = 8;
               sprxiea = this;
               this.spr_u2026_ = 4;
               this.spr_u2020_ = 0;
               break;
            case 3:
               sprxiea = this;
               this.spr_u203B_ = 4;
               this.spr_u201C_ = 8;
               this.spr_u2026_ = 0;
               this.spr_u2020_ = 4;
               break;
            case 4:
               this.spr_u203B_ = this.spr_u201C_ = 4;
               sprxiea = this;
               this.spr_u2026_ = 2;
               this.spr_u2020_ = 0;
               break;
            case 5:
               sprxiea = this;
               this.spr_u203B_ = 2;
               this.spr_u201C_ = 4;
               this.spr_u2026_ = 0;
               this.spr_u2020_ = 2;
               break;
            case 6:
               this.spr_u203B_ = this.spr_u201C_ = 2;
               sprxiea = this;
               this.spr_u2026_ = 1;
               this.spr_u2020_ = 0;
               break;
            case 7:
               sprxiea = this;
               this.spr_u203B_ = 1;
               this.spr_u201C_ = 2;
               this.spr_u2026_ = 0;
               this.spr_u2020_ = 1;
               break;
            default:
               throw new sprmnea(
                  new StringBuilder()
                     .insert(0, sprmon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000+\u0006j\u000b$\u0016/\u0010&\u0003)\u0007j\u0012+\u00119"))
                     .append(this.spr_u203C_)
                     .toString()
               );
         }

         sprxiea.spr_u2122_ = (this.spr_u2018_.spr_u2020_ - this.spr_u2020_) / this.spr_u201C_ + 1;
         if ((this.spr_u2122_ - 1) * this.spr_u201C_ + this.spr_u2020_ >= this.spr_u2018_.spr_u2020_) {
            this.spr_u2122_--;
         }

         this.spr_u2031_ = (this.spr_u2018_.spr_u2021_ - this.spr_u2026_) / this.spr_u203B_ + 1;
         if ((this.spr_u2031_ - 1) * this.spr_u203B_ + this.spr_u2026_ >= this.spr_u2018_.spr_u2021_) {
            this.spr_u2031_--;
         }

         if (this.spr_u2031_ == 0) {
            this.spr_u2122_ = 0;
         }

         this.spr_u00B6_ = this.spr_u203B_ * this.spr_u2018_.spr_u2019_;
         this.spr_u00AE_ = this.spr_u2026_ * this.spr_u2018_.spr_u2019_;
      }
   }

   public int spr_u251C__u2013__uFEFF__u2014_/* $VF was: spr├–﻿— */() {
      return this.spr_u00A7_;
   }

   public int[][] spr_u222E__u2013__uFEFF__u2014_/* $VF was: spr∮–﻿— */() {
      return this.spr_u00A9_;
   }

   public int spr_u21A1__u224B_/* $VF was: spr↡≋ */() {
      return this.spr_u2122_;
   }

   public int spr_u2520__u2013__uFEFF__u2014_/* $VF was: spr┠–﻿— */() {
      return this.spr_u2046_;
   }

   public boolean spr_u25A4__u2013__uFEFF__u2014_/* $VF was: spr▤–﻿— */() {
      return this.spr_u203C_ == 7 && this.spr_u00A7_ == this.spr_u2122_ - 1;
   }

   private void spr_u252F__u2013__uFEFF__u2014_(int[] arg0, int[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u2022_;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = -1;
      int recoveredValue4 = 0;
      int recoveredValue5 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u2026_;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue0);
      int recoveredValue8 = (int)(recoveredValue3);
      int recoveredValue9 = (int)(recoveredValue2);
      int recoveredValue10 = (int)(recoveredValue4);
      int recoveredValue11 = (int)(recoveredValue6);
      int recoveredValue12 = (int)(recoveredValue4);
      looprecoveredValue13: while (true) {
         int recoveredValue14 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u2031_;
         if (recoveredValue12 >= recoveredValue14) {
            return;
         } else {
            int recoveredValue15 = recoveredValue8 + (1);
            int recoveredValue16 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
            int recoveredValue17 = (recoveredValue10 / recoveredValue16);
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
            if (recoveredValue15 < recoveredValue19) {
               int recoveredValue20 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
               int recoveredValue21 = (recoveredValue9 >> recoveredValue20);
               int recoveredValue22 = recoveredValue21;
               if (recoveredValue15 != 0) {
                  int recoveredValue23 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue24 = (recoveredValue11 / recoveredValue23);
                  int recoveredValue25 = recoveredValue24;
                  int recoveredValue26 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue27 = (recoveredValue11 % recoveredValue26);
                  int recoveredValue28 = recoveredValue27;
                  int recoveredValue29 = arg0[recoveredValue18];
                  int recoveredValue30 = (recoveredValue29 & recoveredValue22);
                  int recoveredValue31 = recoveredValue30;
                  int recoveredValue32 = (recoveredValue28 - recoveredValue15);
                  int recoveredValue33 = recoveredValue32;
                  if (recoveredValue32 <= 0) {
                     if (recoveredValue33 >= 0) {
                        int recoveredValue34 = arg1[recoveredValue25];
                        int recoveredValue35 = (recoveredValue34 | recoveredValue31);
                        int recoveredValue36 = recoveredValue10 + (1);
                        arg1[recoveredValue25] = recoveredValue35;
                        int recoveredValue37 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue38 = (recoveredValue11 + recoveredValue37);
                        int recoveredValue39 = recoveredValue38;
                        int recoveredValue40 = (int)(recoveredValue18);
                        int recoveredValue41 = (int)(recoveredValue15);
                        int recoveredValue42 = (int)(recoveredValue22);
                        int recoveredValue43 = (int)(recoveredValue36);
                        int recoveredValue44 = (int)(recoveredValue39);
                        int recoveredValue45 = (int)(recoveredValue36);
                        recoveredValue7 = recoveredValue40;
                        recoveredValue8 = recoveredValue41;
                        recoveredValue9 = recoveredValue42;
                        recoveredValue10 = recoveredValue43;
                        recoveredValue11 = recoveredValue44;
                        recoveredValue12 = recoveredValue45;
                        continue looprecoveredValue13;
                     } else {
                        int recoveredValue46 = -(recoveredValue33);
                        int recoveredValue47 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                        int recoveredValue48 = (recoveredValue46 * recoveredValue47);
                        int recoveredValue49 = (recoveredValue31 << recoveredValue48);
                        int recoveredValue50 = recoveredValue49;
                        int recoveredValue51 = arg1[recoveredValue25];
                        int recoveredValue52 = (recoveredValue51 | recoveredValue50);
                        int recoveredValue53 = recoveredValue10 + (1);
                        arg1[recoveredValue25] = recoveredValue52;
                        int recoveredValue54 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue55 = (recoveredValue11 + recoveredValue54);
                        int recoveredValue56 = recoveredValue55;
                        int recoveredValue57 = (int)(recoveredValue18);
                        int recoveredValue58 = (int)(recoveredValue15);
                        int recoveredValue59 = (int)(recoveredValue22);
                        int recoveredValue60 = (int)(recoveredValue53);
                        int recoveredValue61 = (int)(recoveredValue56);
                        int recoveredValue62 = (int)(recoveredValue53);
                        recoveredValue7 = recoveredValue57;
                        recoveredValue8 = recoveredValue58;
                        recoveredValue9 = recoveredValue59;
                        recoveredValue10 = recoveredValue60;
                        recoveredValue11 = recoveredValue61;
                        recoveredValue12 = recoveredValue62;
                        continue looprecoveredValue13;
                     }
                  } else {
                     int recoveredValue63 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                     int recoveredValue64 = (recoveredValue33 * recoveredValue63);
                     int recoveredValue65 = (recoveredValue31 >> recoveredValue64);
                     int recoveredValue66 = recoveredValue65;
                     int recoveredValue67 = arg1[recoveredValue25];
                     int recoveredValue68 = (recoveredValue67 | recoveredValue66);
                     int recoveredValue69 = recoveredValue10 + (1);
                     arg1[recoveredValue25] = recoveredValue68;
                     int recoveredValue70 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                     int recoveredValue71 = (recoveredValue11 + recoveredValue70);
                     int recoveredValue72 = recoveredValue71;
                     int recoveredValue73 = (int)(recoveredValue18);
                     int recoveredValue74 = (int)(recoveredValue15);
                     int recoveredValue75 = (int)(recoveredValue22);
                     int recoveredValue76 = (int)(recoveredValue69);
                     int recoveredValue77 = (int)(recoveredValue72);
                     int recoveredValue78 = (int)(recoveredValue69);
                     recoveredValue7 = recoveredValue73;
                     recoveredValue8 = recoveredValue74;
                     recoveredValue9 = recoveredValue75;
                     recoveredValue10 = recoveredValue76;
                     recoveredValue11 = recoveredValue77;
                     recoveredValue12 = recoveredValue78;
                     continue looprecoveredValue13;
                  }
               } else {
                  int recoveredValue79 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u2022_;
                  int recoveredValue80 = recoveredValue79;
                  int recoveredValue81 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue82 = (recoveredValue11 / recoveredValue81);
                  int recoveredValue83 = recoveredValue82;
                  int recoveredValue84 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue85 = (recoveredValue11 % recoveredValue84);
                  int recoveredValue86 = recoveredValue85;
                  int recoveredValue87 = arg0[recoveredValue18];
                  int recoveredValue88 = (recoveredValue87 & recoveredValue80);
                  int recoveredValue89 = recoveredValue88;
                  int recoveredValue90 = (recoveredValue86 - recoveredValue15);
                  int recoveredValue91 = recoveredValue90;
                  if (recoveredValue90 <= 0) {
                     if (recoveredValue91 >= 0) {
                        int recoveredValue92 = arg1[recoveredValue83];
                        int recoveredValue93 = (recoveredValue92 | recoveredValue89);
                        int recoveredValue94 = recoveredValue10 + (1);
                        arg1[recoveredValue83] = recoveredValue93;
                        int recoveredValue95 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue96 = (recoveredValue11 + recoveredValue95);
                        int recoveredValue97 = recoveredValue96;
                        int recoveredValue98 = (int)(recoveredValue18);
                        int recoveredValue99 = (int)(recoveredValue15);
                        int recoveredValue100 = (int)(recoveredValue80);
                        int recoveredValue101 = (int)(recoveredValue94);
                        int recoveredValue102 = (int)(recoveredValue97);
                        int recoveredValue103 = (int)(recoveredValue94);
                        recoveredValue7 = recoveredValue98;
                        recoveredValue8 = recoveredValue99;
                        recoveredValue9 = recoveredValue100;
                        recoveredValue10 = recoveredValue101;
                        recoveredValue11 = recoveredValue102;
                        recoveredValue12 = recoveredValue103;
                        continue looprecoveredValue13;
                     } else {
                        int recoveredValue104 = -(recoveredValue91);
                        int recoveredValue105 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                        int recoveredValue106 = (recoveredValue104 * recoveredValue105);
                        int recoveredValue107 = (recoveredValue89 << recoveredValue106);
                        int recoveredValue108 = recoveredValue107;
                        int recoveredValue109 = arg1[recoveredValue83];
                        int recoveredValue110 = (recoveredValue109 | recoveredValue108);
                        int recoveredValue111 = recoveredValue10 + (1);
                        arg1[recoveredValue83] = recoveredValue110;
                        int recoveredValue112 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue113 = (recoveredValue11 + recoveredValue112);
                        int recoveredValue114 = recoveredValue113;
                        int recoveredValue115 = (int)(recoveredValue18);
                        int recoveredValue116 = (int)(recoveredValue15);
                        int recoveredValue117 = (int)(recoveredValue80);
                        int recoveredValue118 = (int)(recoveredValue111);
                        int recoveredValue119 = (int)(recoveredValue114);
                        int recoveredValue120 = (int)(recoveredValue111);
                        recoveredValue7 = recoveredValue115;
                        recoveredValue8 = recoveredValue116;
                        recoveredValue9 = recoveredValue117;
                        recoveredValue10 = recoveredValue118;
                        recoveredValue11 = recoveredValue119;
                        recoveredValue12 = recoveredValue120;
                        continue looprecoveredValue13;
                     }
                  } else {
                     int recoveredValue121 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                     int recoveredValue122 = (recoveredValue91 * recoveredValue121);
                     int recoveredValue123 = (recoveredValue89 >> recoveredValue122);
                     int recoveredValue124 = recoveredValue123;
                     int recoveredValue125 = arg1[recoveredValue83];
                     int recoveredValue126 = (recoveredValue125 | recoveredValue124);
                     int recoveredValue127 = recoveredValue10 + (1);
                     arg1[recoveredValue83] = recoveredValue126;
                     int recoveredValue128 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                     int recoveredValue129 = (recoveredValue11 + recoveredValue128);
                     int recoveredValue130 = recoveredValue129;
                     int recoveredValue131 = (int)(recoveredValue18);
                     int recoveredValue132 = (int)(recoveredValue15);
                     int recoveredValue133 = (int)(recoveredValue80);
                     int recoveredValue134 = (int)(recoveredValue127);
                     int recoveredValue135 = (int)(recoveredValue130);
                     int recoveredValue136 = (int)(recoveredValue127);
                     recoveredValue7 = recoveredValue131;
                     recoveredValue8 = recoveredValue132;
                     recoveredValue9 = recoveredValue133;
                     recoveredValue10 = recoveredValue134;
                     recoveredValue11 = recoveredValue135;
                     recoveredValue12 = recoveredValue136;
                     continue looprecoveredValue13;
                  }
               }
            } else {
               int recoveredValue137 = 0;
               int recoveredValue138 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
               int recoveredValue139 = (recoveredValue9 >> recoveredValue138);
               int recoveredValue140 = recoveredValue139;
               if (recoveredValue137 != 0) {
                  int recoveredValue141 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue142 = (recoveredValue11 / recoveredValue141);
                  int recoveredValue143 = recoveredValue142;
                  int recoveredValue144 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue145 = (recoveredValue11 % recoveredValue144);
                  int recoveredValue146 = recoveredValue145;
                  int recoveredValue147 = arg0[recoveredValue18];
                  int recoveredValue148 = (recoveredValue147 & recoveredValue140);
                  int recoveredValue149 = recoveredValue148;
                  int recoveredValue150 = (recoveredValue146 - recoveredValue137);
                  int recoveredValue151 = recoveredValue150;
                  if (recoveredValue150 <= 0) {
                     if (recoveredValue151 >= 0) {
                        int recoveredValue152 = arg1[recoveredValue143];
                        int recoveredValue153 = (recoveredValue152 | recoveredValue149);
                        int recoveredValue154 = recoveredValue10 + (1);
                        arg1[recoveredValue143] = recoveredValue153;
                        int recoveredValue155 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue156 = (recoveredValue11 + recoveredValue155);
                        int recoveredValue157 = recoveredValue156;
                        int recoveredValue158 = (int)(recoveredValue18);
                        int recoveredValue159 = (int)(recoveredValue137);
                        int recoveredValue160 = (int)(recoveredValue140);
                        int recoveredValue161 = (int)(recoveredValue154);
                        int recoveredValue162 = (int)(recoveredValue157);
                        int recoveredValue163 = (int)(recoveredValue154);
                        recoveredValue7 = recoveredValue158;
                        recoveredValue8 = recoveredValue159;
                        recoveredValue9 = recoveredValue160;
                        recoveredValue10 = recoveredValue161;
                        recoveredValue11 = recoveredValue162;
                        recoveredValue12 = recoveredValue163;
                        continue looprecoveredValue13;
                     } else {
                        int recoveredValue164 = -(recoveredValue151);
                        int recoveredValue165 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                        int recoveredValue166 = (recoveredValue164 * recoveredValue165);
                        int recoveredValue167 = (recoveredValue149 << recoveredValue166);
                        int recoveredValue168 = recoveredValue167;
                        int recoveredValue169 = arg1[recoveredValue143];
                        int recoveredValue170 = (recoveredValue169 | recoveredValue168);
                        int recoveredValue171 = recoveredValue10 + (1);
                        arg1[recoveredValue143] = recoveredValue170;
                        int recoveredValue172 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue173 = (recoveredValue11 + recoveredValue172);
                        int recoveredValue174 = recoveredValue173;
                        int recoveredValue175 = (int)(recoveredValue18);
                        int recoveredValue176 = (int)(recoveredValue137);
                        int recoveredValue177 = (int)(recoveredValue140);
                        int recoveredValue178 = (int)(recoveredValue171);
                        int recoveredValue179 = (int)(recoveredValue174);
                        int recoveredValue180 = (int)(recoveredValue171);
                        recoveredValue7 = recoveredValue175;
                        recoveredValue8 = recoveredValue176;
                        recoveredValue9 = recoveredValue177;
                        recoveredValue10 = recoveredValue178;
                        recoveredValue11 = recoveredValue179;
                        recoveredValue12 = recoveredValue180;
                        continue looprecoveredValue13;
                     }
                  } else {
                     int recoveredValue181 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                     int recoveredValue182 = (recoveredValue151 * recoveredValue181);
                     int recoveredValue183 = (recoveredValue149 >> recoveredValue182);
                     int recoveredValue184 = recoveredValue183;
                     int recoveredValue185 = arg1[recoveredValue143];
                     int recoveredValue186 = (recoveredValue185 | recoveredValue184);
                     int recoveredValue187 = recoveredValue10 + (1);
                     arg1[recoveredValue143] = recoveredValue186;
                     int recoveredValue188 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                     int recoveredValue189 = (recoveredValue11 + recoveredValue188);
                     int recoveredValue190 = recoveredValue189;
                     int recoveredValue191 = (int)(recoveredValue18);
                     int recoveredValue192 = (int)(recoveredValue137);
                     int recoveredValue193 = (int)(recoveredValue140);
                     int recoveredValue194 = (int)(recoveredValue187);
                     int recoveredValue195 = (int)(recoveredValue190);
                     int recoveredValue196 = (int)(recoveredValue187);
                     recoveredValue7 = recoveredValue191;
                     recoveredValue8 = recoveredValue192;
                     recoveredValue9 = recoveredValue193;
                     recoveredValue10 = recoveredValue194;
                     recoveredValue11 = recoveredValue195;
                     recoveredValue12 = recoveredValue196;
                     continue looprecoveredValue13;
                  }
               } else {
                  int recoveredValue197 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u2022_;
                  int recoveredValue198 = recoveredValue197;
                  int recoveredValue199 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue200 = (recoveredValue11 / recoveredValue199);
                  int recoveredValue201 = recoveredValue200;
                  int recoveredValue202 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue203 = (recoveredValue11 % recoveredValue202);
                  int recoveredValue204 = recoveredValue203;
                  int recoveredValue205 = arg0[recoveredValue18];
                  int recoveredValue206 = (recoveredValue205 & recoveredValue198);
                  int recoveredValue207 = recoveredValue206;
                  int recoveredValue208 = (recoveredValue204 - recoveredValue137);
                  int recoveredValue209 = recoveredValue208;
                  if (recoveredValue208 <= 0) {
                     if (recoveredValue209 >= 0) {
                        int recoveredValue210 = arg1[recoveredValue201];
                        int recoveredValue211 = (recoveredValue210 | recoveredValue207);
                        int recoveredValue212 = recoveredValue10 + (1);
                        arg1[recoveredValue201] = recoveredValue211;
                        int recoveredValue213 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue214 = (recoveredValue11 + recoveredValue213);
                        int recoveredValue215 = recoveredValue214;
                        int recoveredValue216 = (int)(recoveredValue18);
                        int recoveredValue217 = (int)(recoveredValue137);
                        int recoveredValue218 = (int)(recoveredValue198);
                        int recoveredValue219 = (int)(recoveredValue212);
                        int recoveredValue220 = (int)(recoveredValue215);
                        int recoveredValue221 = (int)(recoveredValue212);
                        recoveredValue7 = recoveredValue216;
                        recoveredValue8 = recoveredValue217;
                        recoveredValue9 = recoveredValue218;
                        recoveredValue10 = recoveredValue219;
                        recoveredValue11 = recoveredValue220;
                        recoveredValue12 = recoveredValue221;
                        continue looprecoveredValue13;
                     } else {
                        int recoveredValue222 = -(recoveredValue209);
                        int recoveredValue223 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                        int recoveredValue224 = (recoveredValue222 * recoveredValue223);
                        int recoveredValue225 = (recoveredValue207 << recoveredValue224);
                        int recoveredValue226 = recoveredValue225;
                        int recoveredValue227 = arg1[recoveredValue201];
                        int recoveredValue228 = (recoveredValue227 | recoveredValue226);
                        int recoveredValue229 = recoveredValue10 + (1);
                        arg1[recoveredValue201] = recoveredValue228;
                        int recoveredValue230 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue231 = (recoveredValue11 + recoveredValue230);
                        int recoveredValue232 = recoveredValue231;
                        int recoveredValue233 = (int)(recoveredValue18);
                        int recoveredValue234 = (int)(recoveredValue137);
                        int recoveredValue235 = (int)(recoveredValue198);
                        int recoveredValue236 = (int)(recoveredValue229);
                        int recoveredValue237 = (int)(recoveredValue232);
                        int recoveredValue238 = (int)(recoveredValue229);
                        recoveredValue7 = recoveredValue233;
                        recoveredValue8 = recoveredValue234;
                        recoveredValue9 = recoveredValue235;
                        recoveredValue10 = recoveredValue236;
                        recoveredValue11 = recoveredValue237;
                        recoveredValue12 = recoveredValue238;
                        continue looprecoveredValue13;
                     }
                  } else {
                     int recoveredValue239 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                     int recoveredValue240 = (recoveredValue209 * recoveredValue239);
                     int recoveredValue241 = (recoveredValue207 >> recoveredValue240);
                     int recoveredValue242 = recoveredValue241;
                     int recoveredValue243 = arg1[recoveredValue201];
                     int recoveredValue244 = (recoveredValue243 | recoveredValue242);
                     int recoveredValue245 = recoveredValue10 + (1);
                     arg1[recoveredValue201] = recoveredValue244;
                     int recoveredValue246 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                     int recoveredValue247 = (recoveredValue11 + recoveredValue246);
                     int recoveredValue248 = recoveredValue247;
                     int recoveredValue249 = (int)(recoveredValue18);
                     int recoveredValue250 = (int)(recoveredValue137);
                     int recoveredValue251 = (int)(recoveredValue198);
                     int recoveredValue252 = (int)(recoveredValue245);
                     int recoveredValue253 = (int)(recoveredValue248);
                     int recoveredValue254 = (int)(recoveredValue245);
                     recoveredValue7 = recoveredValue249;
                     recoveredValue8 = recoveredValue250;
                     recoveredValue9 = recoveredValue251;
                     recoveredValue10 = recoveredValue252;
                     recoveredValue11 = recoveredValue253;
                     recoveredValue12 = recoveredValue254;
                     continue looprecoveredValue13;
                  }
               }
            }
         }
      }
   }

   private void spr_u246B__u2013__uFEFF__u2014_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u2022_;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = -1;
      int recoveredValue4 = 0;
      int recoveredValue5 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u2026_;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue0);
      int recoveredValue8 = (int)(recoveredValue3);
      int recoveredValue9 = (int)(recoveredValue2);
      int recoveredValue10 = (int)(recoveredValue4);
      int recoveredValue11 = (int)(recoveredValue6);
      int recoveredValue12 = (int)(recoveredValue4);
      looprecoveredValue13: while (true) {
         int recoveredValue14 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u2031_;
         if (recoveredValue12 >= recoveredValue14) {
            return;
         } else {
            int recoveredValue15 = recoveredValue8 + (1);
            int recoveredValue16 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
            int recoveredValue17 = (recoveredValue10 / recoveredValue16);
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
            if (recoveredValue15 < recoveredValue19) {
               int recoveredValue20 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
               int recoveredValue21 = (recoveredValue9 >> recoveredValue20);
               int recoveredValue22 = recoveredValue21;
               if (recoveredValue15 != 0) {
                  int recoveredValue23 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue24 = (recoveredValue11 / recoveredValue23);
                  int recoveredValue25 = recoveredValue24;
                  int recoveredValue26 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue27 = (recoveredValue11 % recoveredValue26);
                  int recoveredValue28 = recoveredValue27;
                  byte recoveredValue29 = arg0[recoveredValue18];
                  int recoveredValue30 = (recoveredValue29 & recoveredValue22);
                  int recoveredValue31 = recoveredValue30;
                  int recoveredValue32 = (recoveredValue28 - recoveredValue15);
                  int recoveredValue33 = recoveredValue32;
                  if (recoveredValue32 <= 0) {
                     if (recoveredValue33 >= 0) {
                        byte recoveredValue34 = arg1[recoveredValue25];
                        int recoveredValue35 = (recoveredValue34 | recoveredValue31);
                        byte recoveredValue36 = (byte)(recoveredValue35);
                        int recoveredValue37 = recoveredValue10 + (1);
                        arg1[recoveredValue25] = recoveredValue36;
                        int recoveredValue38 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue39 = (recoveredValue11 + recoveredValue38);
                        int recoveredValue40 = recoveredValue39;
                        int recoveredValue41 = (int)(recoveredValue18);
                        int recoveredValue42 = (int)(recoveredValue15);
                        int recoveredValue43 = (int)(recoveredValue22);
                        int recoveredValue44 = (int)(recoveredValue37);
                        int recoveredValue45 = (int)(recoveredValue40);
                        int recoveredValue46 = (int)(recoveredValue37);
                        recoveredValue7 = recoveredValue41;
                        recoveredValue8 = recoveredValue42;
                        recoveredValue9 = recoveredValue43;
                        recoveredValue10 = recoveredValue44;
                        recoveredValue11 = recoveredValue45;
                        recoveredValue12 = recoveredValue46;
                        continue looprecoveredValue13;
                     } else {
                        int recoveredValue47 = -(recoveredValue33);
                        int recoveredValue48 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                        int recoveredValue49 = (recoveredValue47 * recoveredValue48);
                        int recoveredValue50 = (recoveredValue31 << recoveredValue49);
                        int recoveredValue51 = recoveredValue50;
                        byte recoveredValue52 = arg1[recoveredValue25];
                        int recoveredValue53 = (recoveredValue52 | recoveredValue51);
                        byte recoveredValue54 = (byte)(recoveredValue53);
                        int recoveredValue55 = recoveredValue10 + (1);
                        arg1[recoveredValue25] = recoveredValue54;
                        int recoveredValue56 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue57 = (recoveredValue11 + recoveredValue56);
                        int recoveredValue58 = recoveredValue57;
                        int recoveredValue59 = (int)(recoveredValue18);
                        int recoveredValue60 = (int)(recoveredValue15);
                        int recoveredValue61 = (int)(recoveredValue22);
                        int recoveredValue62 = (int)(recoveredValue55);
                        int recoveredValue63 = (int)(recoveredValue58);
                        int recoveredValue64 = (int)(recoveredValue55);
                        recoveredValue7 = recoveredValue59;
                        recoveredValue8 = recoveredValue60;
                        recoveredValue9 = recoveredValue61;
                        recoveredValue10 = recoveredValue62;
                        recoveredValue11 = recoveredValue63;
                        recoveredValue12 = recoveredValue64;
                        continue looprecoveredValue13;
                     }
                  } else {
                     int recoveredValue65 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                     int recoveredValue66 = (recoveredValue33 * recoveredValue65);
                     int recoveredValue67 = (recoveredValue31 >> recoveredValue66);
                     int recoveredValue68 = recoveredValue67;
                     byte recoveredValue69 = arg1[recoveredValue25];
                     int recoveredValue70 = (recoveredValue69 | recoveredValue68);
                     byte recoveredValue71 = (byte)(recoveredValue70);
                     int recoveredValue72 = recoveredValue10 + (1);
                     arg1[recoveredValue25] = recoveredValue71;
                     int recoveredValue73 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                     int recoveredValue74 = (recoveredValue11 + recoveredValue73);
                     int recoveredValue75 = recoveredValue74;
                     int recoveredValue76 = (int)(recoveredValue18);
                     int recoveredValue77 = (int)(recoveredValue15);
                     int recoveredValue78 = (int)(recoveredValue22);
                     int recoveredValue79 = (int)(recoveredValue72);
                     int recoveredValue80 = (int)(recoveredValue75);
                     int recoveredValue81 = (int)(recoveredValue72);
                     recoveredValue7 = recoveredValue76;
                     recoveredValue8 = recoveredValue77;
                     recoveredValue9 = recoveredValue78;
                     recoveredValue10 = recoveredValue79;
                     recoveredValue11 = recoveredValue80;
                     recoveredValue12 = recoveredValue81;
                     continue looprecoveredValue13;
                  }
               } else {
                  int recoveredValue82 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u2022_;
                  int recoveredValue83 = recoveredValue82;
                  int recoveredValue84 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue85 = (recoveredValue11 / recoveredValue84);
                  int recoveredValue86 = recoveredValue85;
                  int recoveredValue87 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue88 = (recoveredValue11 % recoveredValue87);
                  int recoveredValue89 = recoveredValue88;
                  byte recoveredValue90 = arg0[recoveredValue18];
                  int recoveredValue91 = (recoveredValue90 & recoveredValue83);
                  int recoveredValue92 = recoveredValue91;
                  int recoveredValue93 = (recoveredValue89 - recoveredValue15);
                  int recoveredValue94 = recoveredValue93;
                  if (recoveredValue93 <= 0) {
                     if (recoveredValue94 >= 0) {
                        byte recoveredValue95 = arg1[recoveredValue86];
                        int recoveredValue96 = (recoveredValue95 | recoveredValue92);
                        byte recoveredValue97 = (byte)(recoveredValue96);
                        int recoveredValue98 = recoveredValue10 + (1);
                        arg1[recoveredValue86] = recoveredValue97;
                        int recoveredValue99 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue100 = (recoveredValue11 + recoveredValue99);
                        int recoveredValue101 = recoveredValue100;
                        int recoveredValue102 = (int)(recoveredValue18);
                        int recoveredValue103 = (int)(recoveredValue15);
                        int recoveredValue104 = (int)(recoveredValue83);
                        int recoveredValue105 = (int)(recoveredValue98);
                        int recoveredValue106 = (int)(recoveredValue101);
                        int recoveredValue107 = (int)(recoveredValue98);
                        recoveredValue7 = recoveredValue102;
                        recoveredValue8 = recoveredValue103;
                        recoveredValue9 = recoveredValue104;
                        recoveredValue10 = recoveredValue105;
                        recoveredValue11 = recoveredValue106;
                        recoveredValue12 = recoveredValue107;
                        continue looprecoveredValue13;
                     } else {
                        int recoveredValue108 = -(recoveredValue94);
                        int recoveredValue109 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                        int recoveredValue110 = (recoveredValue108 * recoveredValue109);
                        int recoveredValue111 = (recoveredValue92 << recoveredValue110);
                        int recoveredValue112 = recoveredValue111;
                        byte recoveredValue113 = arg1[recoveredValue86];
                        int recoveredValue114 = (recoveredValue113 | recoveredValue112);
                        byte recoveredValue115 = (byte)(recoveredValue114);
                        int recoveredValue116 = recoveredValue10 + (1);
                        arg1[recoveredValue86] = recoveredValue115;
                        int recoveredValue117 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue118 = (recoveredValue11 + recoveredValue117);
                        int recoveredValue119 = recoveredValue118;
                        int recoveredValue120 = (int)(recoveredValue18);
                        int recoveredValue121 = (int)(recoveredValue15);
                        int recoveredValue122 = (int)(recoveredValue83);
                        int recoveredValue123 = (int)(recoveredValue116);
                        int recoveredValue124 = (int)(recoveredValue119);
                        int recoveredValue125 = (int)(recoveredValue116);
                        recoveredValue7 = recoveredValue120;
                        recoveredValue8 = recoveredValue121;
                        recoveredValue9 = recoveredValue122;
                        recoveredValue10 = recoveredValue123;
                        recoveredValue11 = recoveredValue124;
                        recoveredValue12 = recoveredValue125;
                        continue looprecoveredValue13;
                     }
                  } else {
                     int recoveredValue126 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                     int recoveredValue127 = (recoveredValue94 * recoveredValue126);
                     int recoveredValue128 = (recoveredValue92 >> recoveredValue127);
                     int recoveredValue129 = recoveredValue128;
                     byte recoveredValue130 = arg1[recoveredValue86];
                     int recoveredValue131 = (recoveredValue130 | recoveredValue129);
                     byte recoveredValue132 = (byte)(recoveredValue131);
                     int recoveredValue133 = recoveredValue10 + (1);
                     arg1[recoveredValue86] = recoveredValue132;
                     int recoveredValue134 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                     int recoveredValue135 = (recoveredValue11 + recoveredValue134);
                     int recoveredValue136 = recoveredValue135;
                     int recoveredValue137 = (int)(recoveredValue18);
                     int recoveredValue138 = (int)(recoveredValue15);
                     int recoveredValue139 = (int)(recoveredValue83);
                     int recoveredValue140 = (int)(recoveredValue133);
                     int recoveredValue141 = (int)(recoveredValue136);
                     int recoveredValue142 = (int)(recoveredValue133);
                     recoveredValue7 = recoveredValue137;
                     recoveredValue8 = recoveredValue138;
                     recoveredValue9 = recoveredValue139;
                     recoveredValue10 = recoveredValue140;
                     recoveredValue11 = recoveredValue141;
                     recoveredValue12 = recoveredValue142;
                     continue looprecoveredValue13;
                  }
               }
            } else {
               int recoveredValue143 = 0;
               int recoveredValue144 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
               int recoveredValue145 = (recoveredValue9 >> recoveredValue144);
               int recoveredValue146 = recoveredValue145;
               if (recoveredValue143 != 0) {
                  int recoveredValue147 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue148 = (recoveredValue11 / recoveredValue147);
                  int recoveredValue149 = recoveredValue148;
                  int recoveredValue150 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue151 = (recoveredValue11 % recoveredValue150);
                  int recoveredValue152 = recoveredValue151;
                  byte recoveredValue153 = arg0[recoveredValue18];
                  int recoveredValue154 = (recoveredValue153 & recoveredValue146);
                  int recoveredValue155 = recoveredValue154;
                  int recoveredValue156 = (recoveredValue152 - recoveredValue143);
                  int recoveredValue157 = recoveredValue156;
                  if (recoveredValue156 <= 0) {
                     if (recoveredValue157 >= 0) {
                        byte recoveredValue158 = arg1[recoveredValue149];
                        int recoveredValue159 = (recoveredValue158 | recoveredValue155);
                        byte recoveredValue160 = (byte)(recoveredValue159);
                        int recoveredValue161 = recoveredValue10 + (1);
                        arg1[recoveredValue149] = recoveredValue160;
                        int recoveredValue162 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue163 = (recoveredValue11 + recoveredValue162);
                        int recoveredValue164 = recoveredValue163;
                        int recoveredValue165 = (int)(recoveredValue18);
                        int recoveredValue166 = (int)(recoveredValue143);
                        int recoveredValue167 = (int)(recoveredValue146);
                        int recoveredValue168 = (int)(recoveredValue161);
                        int recoveredValue169 = (int)(recoveredValue164);
                        int recoveredValue170 = (int)(recoveredValue161);
                        recoveredValue7 = recoveredValue165;
                        recoveredValue8 = recoveredValue166;
                        recoveredValue9 = recoveredValue167;
                        recoveredValue10 = recoveredValue168;
                        recoveredValue11 = recoveredValue169;
                        recoveredValue12 = recoveredValue170;
                        continue looprecoveredValue13;
                     } else {
                        int recoveredValue171 = -(recoveredValue157);
                        int recoveredValue172 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                        int recoveredValue173 = (recoveredValue171 * recoveredValue172);
                        int recoveredValue174 = (recoveredValue155 << recoveredValue173);
                        int recoveredValue175 = recoveredValue174;
                        byte recoveredValue176 = arg1[recoveredValue149];
                        int recoveredValue177 = (recoveredValue176 | recoveredValue175);
                        byte recoveredValue178 = (byte)(recoveredValue177);
                        int recoveredValue179 = recoveredValue10 + (1);
                        arg1[recoveredValue149] = recoveredValue178;
                        int recoveredValue180 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue181 = (recoveredValue11 + recoveredValue180);
                        int recoveredValue182 = recoveredValue181;
                        int recoveredValue183 = (int)(recoveredValue18);
                        int recoveredValue184 = (int)(recoveredValue143);
                        int recoveredValue185 = (int)(recoveredValue146);
                        int recoveredValue186 = (int)(recoveredValue179);
                        int recoveredValue187 = (int)(recoveredValue182);
                        int recoveredValue188 = (int)(recoveredValue179);
                        recoveredValue7 = recoveredValue183;
                        recoveredValue8 = recoveredValue184;
                        recoveredValue9 = recoveredValue185;
                        recoveredValue10 = recoveredValue186;
                        recoveredValue11 = recoveredValue187;
                        recoveredValue12 = recoveredValue188;
                        continue looprecoveredValue13;
                     }
                  } else {
                     int recoveredValue189 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                     int recoveredValue190 = (recoveredValue157 * recoveredValue189);
                     int recoveredValue191 = (recoveredValue155 >> recoveredValue190);
                     int recoveredValue192 = recoveredValue191;
                     byte recoveredValue193 = arg1[recoveredValue149];
                     int recoveredValue194 = (recoveredValue193 | recoveredValue192);
                     byte recoveredValue195 = (byte)(recoveredValue194);
                     int recoveredValue196 = recoveredValue10 + (1);
                     arg1[recoveredValue149] = recoveredValue195;
                     int recoveredValue197 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                     int recoveredValue198 = (recoveredValue11 + recoveredValue197);
                     int recoveredValue199 = recoveredValue198;
                     int recoveredValue200 = (int)(recoveredValue18);
                     int recoveredValue201 = (int)(recoveredValue143);
                     int recoveredValue202 = (int)(recoveredValue146);
                     int recoveredValue203 = (int)(recoveredValue196);
                     int recoveredValue204 = (int)(recoveredValue199);
                     int recoveredValue205 = (int)(recoveredValue196);
                     recoveredValue7 = recoveredValue200;
                     recoveredValue8 = recoveredValue201;
                     recoveredValue9 = recoveredValue202;
                     recoveredValue10 = recoveredValue203;
                     recoveredValue11 = recoveredValue204;
                     recoveredValue12 = recoveredValue205;
                     continue looprecoveredValue13;
                  }
               } else {
                  int recoveredValue206 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u2022_;
                  int recoveredValue207 = recoveredValue206;
                  int recoveredValue208 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue209 = (recoveredValue11 / recoveredValue208);
                  int recoveredValue210 = recoveredValue209;
                  int recoveredValue211 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u201D_;
                  int recoveredValue212 = (recoveredValue11 % recoveredValue211);
                  int recoveredValue213 = recoveredValue212;
                  byte recoveredValue214 = arg0[recoveredValue18];
                  int recoveredValue215 = (recoveredValue214 & recoveredValue207);
                  int recoveredValue216 = recoveredValue215;
                  int recoveredValue217 = (recoveredValue213 - recoveredValue143);
                  int recoveredValue218 = recoveredValue217;
                  if (recoveredValue217 <= 0) {
                     if (recoveredValue218 >= 0) {
                        byte recoveredValue219 = arg1[recoveredValue210];
                        int recoveredValue220 = (recoveredValue219 | recoveredValue216);
                        byte recoveredValue221 = (byte)(recoveredValue220);
                        int recoveredValue222 = recoveredValue10 + (1);
                        arg1[recoveredValue210] = recoveredValue221;
                        int recoveredValue223 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue224 = (recoveredValue11 + recoveredValue223);
                        int recoveredValue225 = recoveredValue224;
                        int recoveredValue226 = (int)(recoveredValue18);
                        int recoveredValue227 = (int)(recoveredValue143);
                        int recoveredValue228 = (int)(recoveredValue207);
                        int recoveredValue229 = (int)(recoveredValue222);
                        int recoveredValue230 = (int)(recoveredValue225);
                        int recoveredValue231 = (int)(recoveredValue222);
                        recoveredValue7 = recoveredValue226;
                        recoveredValue8 = recoveredValue227;
                        recoveredValue9 = recoveredValue228;
                        recoveredValue10 = recoveredValue229;
                        recoveredValue11 = recoveredValue230;
                        recoveredValue12 = recoveredValue231;
                        continue looprecoveredValue13;
                     } else {
                        int recoveredValue232 = -(recoveredValue218);
                        int recoveredValue233 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                        int recoveredValue234 = (recoveredValue232 * recoveredValue233);
                        int recoveredValue235 = (recoveredValue216 << recoveredValue234);
                        int recoveredValue236 = recoveredValue235;
                        byte recoveredValue237 = arg1[recoveredValue210];
                        int recoveredValue238 = (recoveredValue237 | recoveredValue236);
                        byte recoveredValue239 = (byte)(recoveredValue238);
                        int recoveredValue240 = recoveredValue10 + (1);
                        arg1[recoveredValue210] = recoveredValue239;
                        int recoveredValue241 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                        int recoveredValue242 = (recoveredValue11 + recoveredValue241);
                        int recoveredValue243 = recoveredValue242;
                        int recoveredValue244 = (int)(recoveredValue18);
                        int recoveredValue245 = (int)(recoveredValue143);
                        int recoveredValue246 = (int)(recoveredValue207);
                        int recoveredValue247 = (int)(recoveredValue240);
                        int recoveredValue248 = (int)(recoveredValue243);
                        int recoveredValue249 = (int)(recoveredValue240);
                        recoveredValue7 = recoveredValue244;
                        recoveredValue8 = recoveredValue245;
                        recoveredValue9 = recoveredValue246;
                        recoveredValue10 = recoveredValue247;
                        recoveredValue11 = recoveredValue248;
                        recoveredValue12 = recoveredValue249;
                        continue looprecoveredValue13;
                     }
                  } else {
                     int recoveredValue250 = ((com.spire.presentation.packages.sprxiea)(this)).spr_uFE3B_;
                     int recoveredValue251 = (recoveredValue218 * recoveredValue250);
                     int recoveredValue252 = (recoveredValue216 >> recoveredValue251);
                     int recoveredValue253 = recoveredValue252;
                     byte recoveredValue254 = arg1[recoveredValue210];
                     int recoveredValue255 = (recoveredValue254 | recoveredValue253);
                     byte recoveredValue256 = (byte)(recoveredValue255);
                     int recoveredValue257 = recoveredValue10 + (1);
                     arg1[recoveredValue210] = recoveredValue256;
                     int recoveredValue258 = ((com.spire.presentation.packages.sprxiea)(this)).spr_u203B_;
                     int recoveredValue259 = (recoveredValue11 + recoveredValue258);
                     int recoveredValue260 = recoveredValue259;
                     int recoveredValue261 = (int)(recoveredValue18);
                     int recoveredValue262 = (int)(recoveredValue143);
                     int recoveredValue263 = (int)(recoveredValue207);
                     int recoveredValue264 = (int)(recoveredValue257);
                     int recoveredValue265 = (int)(recoveredValue260);
                     int recoveredValue266 = (int)(recoveredValue257);
                     recoveredValue7 = recoveredValue261;
                     recoveredValue8 = recoveredValue262;
                     recoveredValue9 = recoveredValue263;
                     recoveredValue10 = recoveredValue264;
                     recoveredValue11 = recoveredValue265;
                     recoveredValue12 = recoveredValue266;
                     continue looprecoveredValue13;
                  }
               }
            }
         }
      }
   }
}
