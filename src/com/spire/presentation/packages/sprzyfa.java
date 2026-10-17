package com.spire.presentation.packages;

import java.awt.Font;
import java.util.Arrays;

public class sprzyfa {
   public byte spr_u00A7_;
   public byte spr_u2046_;
   public byte spr_u2122_;
   public int spr_u2021_;
   public String spr_u2022_;
   public byte spr_u00AE_;
   public int spr_u00A9_;
   public int spr_u2019_;
   public int spr_u00B6_;
   public byte[] spr_u201C_;
   public byte spr_u2018_;
   public byte spr_u2020_;
   public int spr_u2026_;
   public byte spr_u203C_;
   public static final int spr_u201D_ = 32;
   public byte spr_u2031_;

   public int spr_u2526__u2021__uFEFF__u2014_/* $VF was: spr┦‡﻿— */(byte[] abyte, int i) {
      int l = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2019_);
      i = l + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l, this.spr_u2021_);
      int i1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u00A9_);
      i = i1 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i1, this.spr_u00B6_);
      int j1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2026_);
      abyte[j1++] = this.spr_u00A7_;
      abyte[j1++] = this.spr_u2046_;
      abyte[j1++] = this.spr_u203C_;
      abyte[j1++] = this.spr_u2031_;
      abyte[j1++] = this.spr_u2020_;
      abyte[j1++] = this.spr_u2122_;
      abyte[j1++] = this.spr_u2018_;
      abyte[j1++] = this.spr_u00AE_;
      int j = this.spr_u2022_.length() < 32 ? this.spr_u2022_.length() : 32;

      int k;
      for (int k1 = k = 0; k1 < j; k1 = k) {
         sprjsfa.spr_u2544__u2021__uFEFF__u2014_/* $VF was: spr╄‡﻿— */(abyte, j1, this.spr_u2022_.charAt(k++));
         j1 += 2;
      }

      if (j < 32) {
         Arrays.fill(abyte, j1, j1 + (32 - j) * 2, (byte)0);
      }

      return i = j1 + (32 - j) * 2;
   }

   public int spr_u2502__u2020__uFEFF__u2014_/* $VF was: spr│†﻿— */() {
      return 50;
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprzyfa) {
         sprzyfa sprzyfa = (sprzyfa)object;
         if (this.spr_u2019_ == sprzyfa.spr_u2019_
            && this.spr_u2021_ == sprzyfa.spr_u2021_
            && this.spr_u00A9_ == sprzyfa.spr_u00A9_
            && this.spr_u00B6_ == sprzyfa.spr_u00B6_
            && this.spr_u2026_ == sprzyfa.spr_u2026_
            && this.spr_u00A7_ == sprzyfa.spr_u00A7_
            && this.spr_u2046_ == sprzyfa.spr_u2046_
            && this.spr_u203C_ == sprzyfa.spr_u203C_
            && this.spr_u2031_ == sprzyfa.spr_u2031_
            && this.spr_u2020_ == sprzyfa.spr_u2020_
            && this.spr_u2122_ == sprzyfa.spr_u2122_
            && this.spr_u2018_ == sprzyfa.spr_u2018_
            && this.spr_u00AE_ == sprzyfa.spr_u00AE_) {
            if (this.spr_u2022_ == sprzyfa.spr_u2022_ || this.spr_u2022_ != null && sprzyfa.spr_u2022_ != null && this.spr_u2022_.equals(sprzyfa.spr_u2022_)) {
               if (this.spr_u201C_ != sprzyfa.spr_u201C_) {
                  if (this.spr_u201C_ == null || sprzyfa.spr_u201C_ == null || this.spr_u201C_.length != sprzyfa.spr_u201C_.length) {
                     return false;
                  }

                  int i;
                  for (int j = i = 0; j < this.spr_u201C_.length; j = ++i) {
                     if (this.spr_u201C_[i] != sprzyfa.spr_u201C_[i]) {
                        return false;
                     }
                  }
               }

               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public int spr_u2505__u2021__uFEFF__u2014_/* $VF was: spr┅‡﻿— */(byte[] abyte, int i) {
      int j = i;
      int i1 = i + 4;
      this.spr_u2019_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = i1 + 4;
      this.spr_u2021_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i1);
      int j1 = i + 4;
      this.spr_u00A9_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = j1 + 4;
      this.spr_u00B6_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j1);
      int k1 = i + 4;
      this.spr_u2026_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      this.spr_u00A7_ = abyte[k1];
      this.spr_u2046_ = abyte[++k1];
      this.spr_u203C_ = abyte[++k1];
      this.spr_u2031_ = abyte[++k1];
      this.spr_u2020_ = abyte[++k1];
      this.spr_u2122_ = abyte[++k1];
      this.spr_u2018_ = abyte[++k1];
      this.spr_u00AE_ = abyte[++k1];
      k1++;
      char[] achar2 = new char[32];
      char c1 = '\u0001';
      char[] achar = achar2;

      int k;
      for (int l1 = k = 0; l1 < 32; l1 = k) {
         int l2 = k;
         c1 = sprjsfa.spr_u250A__u2020__uFEFF__u2014_/* $VF was: spr┊†﻿— */(abyte, k1);
         k++;
         achar[l2] = c1;
         k1 += 2;
      }

      int i2 = k = 0;

      while (i2 < 32 && achar[k] != 0) {
         i2 = ++k;
      }

      if (k < 32) {
         achar2 = new char[k];
         char c0 = '\u0001';
         char[] achar1 = achar2;

         int l;
         for (int j2 = l = 0; j2 < k; j2 = l) {
            int k2 = l;
            c0 = achar[l];
            l++;
            achar1[k2] = c0;
         }

         achar = achar1;
      }

      this.spr_u2022_ = new String(achar);
      return k1 - j;
   }

   public int spr_u2523__u2021__uFEFF__u2014_/* $VF was: spr┣‡﻿— */() {
      return 92;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int k1 = 5 << 4 ^ 3 << 2 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2019_;
      i = (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     ((((this.spr_u2019_ * 11 + this.spr_u2021_) * 13 + this.spr_u00A9_) * 17 + this.spr_u00B6_) * 19 + this.spr_u2026_) * 23
                                                                        + this.spr_u00A7_
                                                                  )
                                                                  * 29
                                                               + this.spr_u2046_
                                                         )
                                                         * 31
                                                      + this.spr_u203C_
                                                )
                                                * 39
                                             + this.spr_u2031_
                                       )
                                       * 41
                                    + this.spr_u2020_
                              )
                              * 43
                           + this.spr_u2122_
                     )
                     * 53
                  + this.spr_u2018_
            )
            * 11
         + this.spr_u00AE_;
      if (this.spr_u2022_ != null) {
         i = i * 11 + this.spr_u2022_.hashCode();
      }

      int j;
      if (this.spr_u201C_ != null) {
         for (int k = j = 0; k < this.spr_u201C_.length; k = j) {
            i = i * 31 + this.spr_u201C_[j++];
         }
      }

      return i;
   }

   public int spr_u2509__u2020__uFEFF__u2014_(byte[] arg0, int arg1) {
      int recoveredValue0 = arg1;
      int recoveredValue1 = arg1 + (2);
      short recoveredValue2 = com.spire.presentation.packages.sprjsfa.spr_u2531__u2020__uFEFF__u2014_((byte[])(arg0), (int)(arg1));
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2019_ = recoveredValue2;
      int recoveredValue3 = recoveredValue1 + (2);
      short recoveredValue4 = com.spire.presentation.packages.sprjsfa.spr_u2531__u2020__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue1));
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2021_ = recoveredValue4;
      short recoveredValue5 = com.spire.presentation.packages.sprjsfa.spr_u2531__u2020__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue3));
      int recoveredValue6 = recoveredValue3 + (4);
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u00B6_ = recoveredValue5;
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u00A9_ = recoveredValue5;
      int recoveredValue7 = recoveredValue6 + (2);
      short recoveredValue8 = com.spire.presentation.packages.sprjsfa.spr_u2531__u2020__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue6));
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2026_ = recoveredValue8;
      byte recoveredValue9 = arg0[recoveredValue7];
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u00A7_ = recoveredValue9;
      int recoveredValue10 = recoveredValue7 + (1);
      byte recoveredValue11 = arg0[recoveredValue10];
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2046_ = recoveredValue11;
      int recoveredValue12 = recoveredValue10 + (1);
      byte recoveredValue13 = arg0[recoveredValue12];
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u203C_ = recoveredValue13;
      int recoveredValue14 = recoveredValue12 + (1);
      byte recoveredValue15 = arg0[recoveredValue14];
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2031_ = recoveredValue15;
      int recoveredValue16 = recoveredValue14 + (1);
      byte recoveredValue17 = arg0[recoveredValue16];
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2020_ = recoveredValue17;
      int recoveredValue18 = recoveredValue16 + (1);
      byte recoveredValue19 = arg0[recoveredValue18];
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2122_ = recoveredValue19;
      int recoveredValue20 = recoveredValue18 + (1);
      byte recoveredValue21 = arg0[recoveredValue20];
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2018_ = recoveredValue21;
      int recoveredValue22 = recoveredValue20 + (1);
      byte recoveredValue23 = arg0[recoveredValue22];
      ((com.spire.presentation.packages.sprzyfa)(this)).spr_u00AE_ = recoveredValue23;
      int recoveredValue24 = recoveredValue22 + (1);
      char[] recoveredValue25 = new char[32];
      char[] recoveredValue26 = recoveredValue25;
      int recoveredValue27 = recoveredValue24;
      int recoveredValue28 = 0;
      int recoveredValue29 = (int)(recoveredValue24);
      char[] recoveredValue30 = (char[])(recoveredValue26);
      int recoveredValue31 = (int)(recoveredValue28);
      int recoveredValue32 = (int)(0);
      looprecoveredValue33: while (true) {
         if (recoveredValue32 >= 32) {
            if (recoveredValue30 == null) {
               int recoveredValue34 = 0;
               int recoveredValue35 = (int)(recoveredValue34);
               int recoveredValue36 = (int)(0);
               looprecoveredValue37: while (true) {
                  if (recoveredValue36 >= 32) {
                     byte[] recoveredValue38 = new byte[recoveredValue35];
                     ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_ = recoveredValue38;
                     int recoveredValue39 = 0;
                     int recoveredValue40 = (int)(recoveredValue39);
                     int recoveredValue41 = (int)(0);
                     looprecoveredValue42: while (true) {
                        byte[] recoveredValue43 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                        int recoveredValue44 = recoveredValue43.length;
                        if (recoveredValue41 >= recoveredValue44) {
                           int recoveredValue45 = (recoveredValue29 - recoveredValue0);
                           return (int)(recoveredValue45);
                        } else {
                           byte[] recoveredValue46 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                           int recoveredValue47 = (recoveredValue27 + recoveredValue40);
                           byte recoveredValue48 = arg0[recoveredValue47];
                           int recoveredValue49 = recoveredValue40 + (1);
                           recoveredValue46[recoveredValue40] = recoveredValue48;
                           int recoveredValue50 = (int)(recoveredValue49);
                           int recoveredValue51 = (int)(recoveredValue49);
                           recoveredValue40 = recoveredValue50;
                           recoveredValue41 = recoveredValue51;
                           continue looprecoveredValue42;
                        }
                     }
                  } else {
                     int recoveredValue52 = (recoveredValue27 + recoveredValue35);
                     byte recoveredValue53 = arg0[recoveredValue52];
                     if (recoveredValue53 == 0) {
                        byte[] recoveredValue54 = new byte[recoveredValue35];
                        ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_ = recoveredValue54;
                        int recoveredValue55 = 0;
                        int recoveredValue56 = (int)(recoveredValue55);
                        int recoveredValue57 = (int)(0);
                        looprecoveredValue58: while (true) {
                           byte[] recoveredValue59 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                           int recoveredValue60 = recoveredValue59.length;
                           if (recoveredValue57 >= recoveredValue60) {
                              int recoveredValue61 = (recoveredValue29 - recoveredValue0);
                              return (int)(recoveredValue61);
                           } else {
                              byte[] recoveredValue62 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                              int recoveredValue63 = (recoveredValue27 + recoveredValue56);
                              byte recoveredValue64 = arg0[recoveredValue63];
                              int recoveredValue65 = recoveredValue56 + (1);
                              recoveredValue62[recoveredValue56] = recoveredValue64;
                              int recoveredValue66 = (int)(recoveredValue65);
                              int recoveredValue67 = (int)(recoveredValue65);
                              recoveredValue56 = recoveredValue66;
                              recoveredValue57 = recoveredValue67;
                              continue looprecoveredValue58;
                           }
                        }
                     } else {
                        int recoveredValue68 = recoveredValue35 + (1);
                        int recoveredValue69 = (int)(recoveredValue68);
                        int recoveredValue70 = (int)(recoveredValue68);
                        recoveredValue35 = recoveredValue69;
                        recoveredValue36 = recoveredValue70;
                        continue looprecoveredValue37;
                     }
                  }
               }
            } else {
               int recoveredValue71 = 0;
               int recoveredValue72 = (int)(recoveredValue71);
               int recoveredValue73 = (int)(0);
               looprecoveredValue74: while (true) {
                  if (recoveredValue73 >= 32) {
                     if (recoveredValue72 >= 32) {
                        java.lang.String recoveredValue76 = new java.lang.String((char[])(recoveredValue30));
                        ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue76;
                        int recoveredValue77 = (recoveredValue29 - recoveredValue0);
                        return (int)(recoveredValue77);
                     } else {
                        char[] recoveredValue78 = new char[recoveredValue72];
                        char[] recoveredValue79 = recoveredValue78;
                        int recoveredValue80 = 0;
                        int recoveredValue81 = (int)(recoveredValue80);
                        int recoveredValue82 = (int)(0);
                        looprecoveredValue83: while (true) {
                           if (recoveredValue82 >= recoveredValue72) {
                              char[] recoveredValue84 = recoveredValue79;
                              java.lang.String recoveredValue86 = new java.lang.String((char[])(recoveredValue84));
                              ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue86;
                              int recoveredValue87 = (recoveredValue29 - recoveredValue0);
                              return (int)(recoveredValue87);
                           } else {
                              char recoveredValue88 = recoveredValue30[recoveredValue81];
                              int recoveredValue89 = recoveredValue81 + (1);
                              recoveredValue79[recoveredValue81] = recoveredValue88;
                              int recoveredValue90 = (int)(recoveredValue89);
                              int recoveredValue91 = (int)(recoveredValue89);
                              recoveredValue81 = recoveredValue90;
                              recoveredValue82 = recoveredValue91;
                              continue looprecoveredValue83;
                           }
                        }
                     }
                  } else {
                     char recoveredValue92 = recoveredValue30[recoveredValue72];
                     if (recoveredValue92 == 0) {
                        if (recoveredValue72 >= 32) {
                           java.lang.String recoveredValue94 = new java.lang.String((char[])(recoveredValue30));
                           ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue94;
                           int recoveredValue95 = (recoveredValue29 - recoveredValue0);
                           return (int)(recoveredValue95);
                        } else {
                           char[] recoveredValue96 = new char[recoveredValue72];
                           char[] recoveredValue97 = recoveredValue96;
                           int recoveredValue98 = 0;
                           int recoveredValue99 = (int)(recoveredValue98);
                           int recoveredValue100 = (int)(0);
                           looprecoveredValue101: while (true) {
                              if (recoveredValue100 >= recoveredValue72) {
                                 char[] recoveredValue102 = recoveredValue97;
                                 java.lang.String recoveredValue104 = new java.lang.String((char[])(recoveredValue102));
                                 ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue104;
                                 int recoveredValue105 = (recoveredValue29 - recoveredValue0);
                                 return (int)(recoveredValue105);
                              } else {
                                 char recoveredValue106 = recoveredValue30[recoveredValue99];
                                 int recoveredValue107 = recoveredValue99 + (1);
                                 recoveredValue97[recoveredValue99] = recoveredValue106;
                                 int recoveredValue108 = (int)(recoveredValue107);
                                 int recoveredValue109 = (int)(recoveredValue107);
                                 recoveredValue99 = recoveredValue108;
                                 recoveredValue100 = recoveredValue109;
                                 continue looprecoveredValue101;
                              }
                           }
                        }
                     } else {
                        int recoveredValue110 = recoveredValue72 + (1);
                        int recoveredValue111 = (int)(recoveredValue110);
                        int recoveredValue112 = (int)(recoveredValue110);
                        recoveredValue72 = recoveredValue111;
                        recoveredValue73 = recoveredValue112;
                        continue looprecoveredValue74;
                     }
                  }
               }
            }
         } else {
            byte recoveredValue113 = arg0[recoveredValue29];
            if (recoveredValue113 >= 0) {
               byte recoveredValue114 = arg0[recoveredValue29];
               char recoveredValue115 = (char)(recoveredValue114);
               int recoveredValue116 = recoveredValue29 + (1);
               recoveredValue30[recoveredValue31] = recoveredValue115;
               char recoveredValue117 = recoveredValue30[recoveredValue31];
               if (recoveredValue117 != 0) {
                  int recoveredValue118 = recoveredValue31 + (1);
                  int recoveredValue119 = (int)(recoveredValue116);
                  char[] recoveredValue120 = (char[])(recoveredValue30);
                  int recoveredValue121 = (int)(recoveredValue118);
                  int recoveredValue122 = (int)(recoveredValue118);
                  recoveredValue29 = recoveredValue119;
                  recoveredValue30 = recoveredValue120;
                  recoveredValue31 = recoveredValue121;
                  recoveredValue32 = recoveredValue122;
                  continue looprecoveredValue33;
               } else {
                  if (recoveredValue30 == null) {
                     int recoveredValue123 = 0;
                     int recoveredValue124 = (int)(recoveredValue123);
                     int recoveredValue125 = (int)(0);
                     looprecoveredValue126: while (true) {
                        if (recoveredValue125 >= 32) {
                           byte[] recoveredValue127 = new byte[recoveredValue124];
                           ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_ = recoveredValue127;
                           int recoveredValue128 = 0;
                           int recoveredValue129 = (int)(recoveredValue128);
                           int recoveredValue130 = (int)(0);
                           looprecoveredValue131: while (true) {
                              byte[] recoveredValue132 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                              int recoveredValue133 = recoveredValue132.length;
                              if (recoveredValue130 >= recoveredValue133) {
                                 int recoveredValue134 = (recoveredValue116 - recoveredValue0);
                                 return (int)(recoveredValue134);
                              } else {
                                 byte[] recoveredValue135 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                                 int recoveredValue136 = (recoveredValue27 + recoveredValue129);
                                 byte recoveredValue137 = arg0[recoveredValue136];
                                 int recoveredValue138 = recoveredValue129 + (1);
                                 recoveredValue135[recoveredValue129] = recoveredValue137;
                                 int recoveredValue139 = (int)(recoveredValue138);
                                 int recoveredValue140 = (int)(recoveredValue138);
                                 recoveredValue129 = recoveredValue139;
                                 recoveredValue130 = recoveredValue140;
                                 continue looprecoveredValue131;
                              }
                           }
                        } else {
                           int recoveredValue141 = (recoveredValue27 + recoveredValue124);
                           byte recoveredValue142 = arg0[recoveredValue141];
                           if (recoveredValue142 == 0) {
                              byte[] recoveredValue143 = new byte[recoveredValue124];
                              ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_ = recoveredValue143;
                              int recoveredValue144 = 0;
                              int recoveredValue145 = (int)(recoveredValue144);
                              int recoveredValue146 = (int)(0);
                              looprecoveredValue147: while (true) {
                                 byte[] recoveredValue148 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                                 int recoveredValue149 = recoveredValue148.length;
                                 if (recoveredValue146 >= recoveredValue149) {
                                    int recoveredValue150 = (recoveredValue116 - recoveredValue0);
                                    return (int)(recoveredValue150);
                                 } else {
                                    byte[] recoveredValue151 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                                    int recoveredValue152 = (recoveredValue27 + recoveredValue145);
                                    byte recoveredValue153 = arg0[recoveredValue152];
                                    int recoveredValue154 = recoveredValue145 + (1);
                                    recoveredValue151[recoveredValue145] = recoveredValue153;
                                    int recoveredValue155 = (int)(recoveredValue154);
                                    int recoveredValue156 = (int)(recoveredValue154);
                                    recoveredValue145 = recoveredValue155;
                                    recoveredValue146 = recoveredValue156;
                                    continue looprecoveredValue147;
                                 }
                              }
                           } else {
                              int recoveredValue157 = recoveredValue124 + (1);
                              int recoveredValue158 = (int)(recoveredValue157);
                              int recoveredValue159 = (int)(recoveredValue157);
                              recoveredValue124 = recoveredValue158;
                              recoveredValue125 = recoveredValue159;
                              continue looprecoveredValue126;
                           }
                        }
                     }
                  } else {
                     int recoveredValue160 = 0;
                     int recoveredValue161 = (int)(recoveredValue160);
                     int recoveredValue162 = (int)(0);
                     looprecoveredValue163: while (true) {
                        if (recoveredValue162 >= 32) {
                           if (recoveredValue161 >= 32) {
                              java.lang.String recoveredValue165 = new java.lang.String((char[])(recoveredValue30));
                              ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue165;
                              int recoveredValue166 = (recoveredValue116 - recoveredValue0);
                              return (int)(recoveredValue166);
                           } else {
                              char[] recoveredValue167 = new char[recoveredValue161];
                              char[] recoveredValue168 = recoveredValue167;
                              int recoveredValue169 = 0;
                              int recoveredValue170 = (int)(recoveredValue169);
                              int recoveredValue171 = (int)(0);
                              looprecoveredValue172: while (true) {
                                 if (recoveredValue171 >= recoveredValue161) {
                                    char[] recoveredValue173 = recoveredValue168;
                                    java.lang.String recoveredValue175 = new java.lang.String((char[])(recoveredValue173));
                                    ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue175;
                                    int recoveredValue176 = (recoveredValue116 - recoveredValue0);
                                    return (int)(recoveredValue176);
                                 } else {
                                    char recoveredValue177 = recoveredValue30[recoveredValue170];
                                    int recoveredValue178 = recoveredValue170 + (1);
                                    recoveredValue168[recoveredValue170] = recoveredValue177;
                                    int recoveredValue179 = (int)(recoveredValue178);
                                    int recoveredValue180 = (int)(recoveredValue178);
                                    recoveredValue170 = recoveredValue179;
                                    recoveredValue171 = recoveredValue180;
                                    continue looprecoveredValue172;
                                 }
                              }
                           }
                        } else {
                           char recoveredValue181 = recoveredValue30[recoveredValue161];
                           if (recoveredValue181 == 0) {
                              if (recoveredValue161 >= 32) {
                                 java.lang.String recoveredValue183 = new java.lang.String((char[])(recoveredValue30));
                                 ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue183;
                                 int recoveredValue184 = (recoveredValue116 - recoveredValue0);
                                 return (int)(recoveredValue184);
                              } else {
                                 char[] recoveredValue185 = new char[recoveredValue161];
                                 char[] recoveredValue186 = recoveredValue185;
                                 int recoveredValue187 = 0;
                                 int recoveredValue188 = (int)(recoveredValue187);
                                 int recoveredValue189 = (int)(0);
                                 looprecoveredValue190: while (true) {
                                    if (recoveredValue189 >= recoveredValue161) {
                                       char[] recoveredValue191 = recoveredValue186;
                                       java.lang.String recoveredValue193 = new java.lang.String((char[])(recoveredValue191));
                                       ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue193;
                                       int recoveredValue194 = (recoveredValue116 - recoveredValue0);
                                       return (int)(recoveredValue194);
                                    } else {
                                       char recoveredValue195 = recoveredValue30[recoveredValue188];
                                       int recoveredValue196 = recoveredValue188 + (1);
                                       recoveredValue186[recoveredValue188] = recoveredValue195;
                                       int recoveredValue197 = (int)(recoveredValue196);
                                       int recoveredValue198 = (int)(recoveredValue196);
                                       recoveredValue188 = recoveredValue197;
                                       recoveredValue189 = recoveredValue198;
                                       continue looprecoveredValue190;
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue199 = recoveredValue161 + (1);
                              int recoveredValue200 = (int)(recoveredValue199);
                              int recoveredValue201 = (int)(recoveredValue199);
                              recoveredValue161 = recoveredValue200;
                              recoveredValue162 = recoveredValue201;
                              continue looprecoveredValue163;
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue202 = null;
               if (null == null) {
                  int recoveredValue203 = 0;
                  int recoveredValue204 = (int)(recoveredValue203);
                  int recoveredValue205 = (int)(0);
                  looprecoveredValue206: while (true) {
                     if (recoveredValue205 >= 32) {
                        byte[] recoveredValue207 = new byte[recoveredValue204];
                        ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_ = recoveredValue207;
                        int recoveredValue208 = 0;
                        int recoveredValue209 = (int)(recoveredValue208);
                        int recoveredValue210 = (int)(0);
                        looprecoveredValue211: while (true) {
                           byte[] recoveredValue212 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                           int recoveredValue213 = recoveredValue212.length;
                           if (recoveredValue210 >= recoveredValue213) {
                              int recoveredValue214 = (recoveredValue29 - recoveredValue0);
                              return (int)(recoveredValue214);
                           } else {
                              byte[] recoveredValue215 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                              int recoveredValue216 = (recoveredValue27 + recoveredValue209);
                              byte recoveredValue217 = arg0[recoveredValue216];
                              int recoveredValue218 = recoveredValue209 + (1);
                              recoveredValue215[recoveredValue209] = recoveredValue217;
                              int recoveredValue219 = (int)(recoveredValue218);
                              int recoveredValue220 = (int)(recoveredValue218);
                              recoveredValue209 = recoveredValue219;
                              recoveredValue210 = recoveredValue220;
                              continue looprecoveredValue211;
                           }
                        }
                     } else {
                        int recoveredValue221 = (recoveredValue27 + recoveredValue204);
                        byte recoveredValue222 = arg0[recoveredValue221];
                        if (recoveredValue222 == 0) {
                           byte[] recoveredValue223 = new byte[recoveredValue204];
                           ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_ = recoveredValue223;
                           int recoveredValue224 = 0;
                           int recoveredValue225 = (int)(recoveredValue224);
                           int recoveredValue226 = (int)(0);
                           looprecoveredValue227: while (true) {
                              byte[] recoveredValue228 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                              int recoveredValue229 = recoveredValue228.length;
                              if (recoveredValue226 >= recoveredValue229) {
                                 int recoveredValue230 = (recoveredValue29 - recoveredValue0);
                                 return (int)(recoveredValue230);
                              } else {
                                 byte[] recoveredValue231 = ((com.spire.presentation.packages.sprzyfa)(this)).spr_u201C_;
                                 int recoveredValue232 = (recoveredValue27 + recoveredValue225);
                                 byte recoveredValue233 = arg0[recoveredValue232];
                                 int recoveredValue234 = recoveredValue225 + (1);
                                 recoveredValue231[recoveredValue225] = recoveredValue233;
                                 int recoveredValue235 = (int)(recoveredValue234);
                                 int recoveredValue236 = (int)(recoveredValue234);
                                 recoveredValue225 = recoveredValue235;
                                 recoveredValue226 = recoveredValue236;
                                 continue looprecoveredValue227;
                              }
                           }
                        } else {
                           int recoveredValue237 = recoveredValue204 + (1);
                           int recoveredValue238 = (int)(recoveredValue237);
                           int recoveredValue239 = (int)(recoveredValue237);
                           recoveredValue204 = recoveredValue238;
                           recoveredValue205 = recoveredValue239;
                           continue looprecoveredValue206;
                        }
                     }
                  }
               } else {
                  int recoveredValue240 = 0;
                  int recoveredValue241 = (int)(recoveredValue240);
                  int recoveredValue242 = (int)(0);
                  looprecoveredValue243: while (true) {
                     if (recoveredValue242 >= 32) {
                        if (recoveredValue241 >= 32) {
                           java.lang.String recoveredValue245 = new java.lang.String((char[])((char[])(recoveredValue202)));
                           ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue245;
                           int recoveredValue246 = (recoveredValue29 - recoveredValue0);
                           return (int)(recoveredValue246);
                        } else {
                           char[] recoveredValue247 = new char[recoveredValue241];
                           char[] recoveredValue248 = recoveredValue247;
                           int recoveredValue249 = 0;
                           int recoveredValue250 = (int)(recoveredValue249);
                           int recoveredValue251 = (int)(0);
                           looprecoveredValue252: while (true) {
                              if (recoveredValue251 >= recoveredValue241) {
                                 char[] recoveredValue253 = recoveredValue248;
                                 java.lang.String recoveredValue255 = new java.lang.String((char[])(recoveredValue253));
                                 ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue255;
                                 int recoveredValue256 = (recoveredValue29 - recoveredValue0);
                                 return (int)(recoveredValue256);
                              } else {
                                 char recoveredValue257 = ((char[])(recoveredValue202))[recoveredValue250];
                                 int recoveredValue258 = recoveredValue250 + (1);
                                 recoveredValue248[recoveredValue250] = recoveredValue257;
                                 int recoveredValue259 = (int)(recoveredValue258);
                                 int recoveredValue260 = (int)(recoveredValue258);
                                 recoveredValue250 = recoveredValue259;
                                 recoveredValue251 = recoveredValue260;
                                 continue looprecoveredValue252;
                              }
                           }
                        }
                     } else {
                        char recoveredValue261 = ((char[])(recoveredValue202))[recoveredValue241];
                        if (recoveredValue261 == 0) {
                           if (recoveredValue241 >= 32) {
                              java.lang.String recoveredValue263 = new java.lang.String((char[])((char[])(recoveredValue202)));
                              ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue263;
                              int recoveredValue264 = (recoveredValue29 - recoveredValue0);
                              return (int)(recoveredValue264);
                           } else {
                              char[] recoveredValue265 = new char[recoveredValue241];
                              char[] recoveredValue266 = recoveredValue265;
                              int recoveredValue267 = 0;
                              int recoveredValue268 = (int)(recoveredValue267);
                              int recoveredValue269 = (int)(0);
                              looprecoveredValue270: while (true) {
                                 if (recoveredValue269 >= recoveredValue241) {
                                    char[] recoveredValue271 = recoveredValue266;
                                    java.lang.String recoveredValue273 = new java.lang.String((char[])(recoveredValue271));
                                    ((com.spire.presentation.packages.sprzyfa)(this)).spr_u2022_ = recoveredValue273;
                                    int recoveredValue274 = (recoveredValue29 - recoveredValue0);
                                    return (int)(recoveredValue274);
                                 } else {
                                    char recoveredValue275 = ((char[])(recoveredValue202))[recoveredValue268];
                                    int recoveredValue276 = recoveredValue268 + (1);
                                    recoveredValue266[recoveredValue268] = recoveredValue275;
                                    int recoveredValue277 = (int)(recoveredValue276);
                                    int recoveredValue278 = (int)(recoveredValue276);
                                    recoveredValue268 = recoveredValue277;
                                    recoveredValue269 = recoveredValue278;
                                    continue looprecoveredValue270;
                                 }
                              }
                           }
                        } else {
                           int recoveredValue279 = recoveredValue241 + (1);
                           int recoveredValue280 = (int)(recoveredValue279);
                           int recoveredValue281 = (int)(recoveredValue279);
                           recoveredValue241 = recoveredValue280;
                           recoveredValue242 = recoveredValue281;
                           continue looprecoveredValue243;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public sprzyfa(sprzyfa sprzyfa) {
      this.spr_u2019_ = sprzyfa.spr_u2019_;
      this.spr_u2021_ = sprzyfa.spr_u2021_;
      this.spr_u00A9_ = sprzyfa.spr_u00A9_;
      this.spr_u00B6_ = sprzyfa.spr_u00B6_;
      this.spr_u2026_ = sprzyfa.spr_u2026_;
      this.spr_u00A7_ = sprzyfa.spr_u00A7_;
      this.spr_u2046_ = sprzyfa.spr_u2046_;
      this.spr_u203C_ = sprzyfa.spr_u203C_;
      this.spr_u2031_ = sprzyfa.spr_u2031_;
      this.spr_u2020_ = sprzyfa.spr_u2020_;
      this.spr_u2122_ = sprzyfa.spr_u2122_;
      this.spr_u2018_ = sprzyfa.spr_u2018_;
      this.spr_u00AE_ = sprzyfa.spr_u00AE_;
      this.spr_u2022_ = sprzyfa.spr_u2022_;
      this.spr_u201C_ = sprzyfa.spr_u201C_;
   }

   public sprzyfa() {
   }

   public sprzyfa(Font font) {
      this.spr_u2019_ = -font.getSize();
      this.spr_u2021_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u2026_ = (font.getStyle() & 1) != 0 ? 700 : 0;
      this.spr_u00A7_ = (byte)((font.getStyle() & 2) != 0 ? 1 : 0);
      this.spr_u203C_ = this.spr_u2046_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u2122_ = 0;
      this.spr_u2018_ = 0;
      this.spr_u00AE_ = 0;
      this.spr_u2022_ = font.getFamily();
      this.spr_u201C_ = null;
   }

   public int spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(byte[] abyte, int i) {
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2019_);
      i = k + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, (short)this.spr_u2021_);
      int l = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u00A9_);
      i = l + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, l, (short)this.spr_u00B6_);
      int i1 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2026_);
      abyte[i1++] = this.spr_u00A7_;
      abyte[i1++] = this.spr_u2046_;
      abyte[i1++] = this.spr_u203C_;
      abyte[i1++] = this.spr_u2031_;
      abyte[i1++] = this.spr_u2020_;
      abyte[i1++] = this.spr_u2122_;
      abyte[i1++] = this.spr_u2018_;
      abyte[i1++] = this.spr_u00AE_;
      int l1;
      if (this.spr_u201C_ != null) {
         System.arraycopy(this.spr_u201C_, 0, abyte, i1, this.spr_u201C_.length);
         l1 = i1;
      } else {
         int j;
         for (int j1 = j = 0; j1 < this.spr_u2022_.length(); j1 = j) {
            int i2 = i1 + j;
            byte b0 = (byte)this.spr_u2022_.charAt(j);
            j++;
            abyte[i2] = b0;
         }

         if (j < 32) {
            int k1 = i1 + j;
            j++;
            abyte[k1] = 0;
         }

         l1 = i1;
      }

      return l1 + 32;
   }
}
