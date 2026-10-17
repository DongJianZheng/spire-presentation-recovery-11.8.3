package com.spire.presentation.packages;

@sprtea
public class sprsbn {
   private int[] spr_u00B6_;
   private byte[] spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private short[] spr_u203C_;
   private sprqzm spr_u201D_;
   private short[] spr_u2031_;

   public sprsbn(sprqzm sprqzm, int i, int j, int k) {
      this.spr_u201D_ = sprqzm;
      this.spr_u2026_ = j;
      this.spr_u2018_ = k;
      short[] ashort = new short[i];
      boolean flag1 = true;
      this.spr_u2031_ = ashort;
      int[] aint = new int[k];
      boolean flag = true;
      this.spr_u00B6_ = aint;
   }

   public void spr_u2527__u2503_/* $VF was: spr┧┃ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         boolean flag = this.spr_u2031_[i] == 0;
         String s = sprqqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("%o\u000b|\u0000{\u0003:\u000eu\u0000j\u001f\u007f\u001ei\u0002hM\u007f\u001fh\u0002h");
         i++;
         spramja.spr_u233A__u233E__uFEFF__u2014_/* $VF was: spr⌺⌾﻿— */(
            flag, s, sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u000e(\u001d#\u001a [-\u0014*\u001e=[:\t+\u001en\u0012=[ \u0014:[+\u0016>\u000f7U")
         );
      }
   }

   public void spr_u251F__u2504_/* $VF was: spr┟┄ */() {
      int i;
      int[] aint3 = new int[i = this.spr_u2031_.length];
      boolean flag = true;
      int[] aint = aint3;
      int j = 0;
      int k = 0;

      int l;
      for (int i4 = l = 0; i4 < i; i4 = ++l) {
         short short1;
         if ((short1 = this.spr_u2031_[l]) != 0) {
            int i1;
            int j4 = i1 = j;
            j++;

            int j1;
            while (j4 > 0 && this.spr_u2031_[aint[j1 = (i1 - 1) / 2]] > short1) {
               j4 = j1;
               aint[i1] = aint[j1];
               i1 = j1;
            }

            aint[i1] = l;
            k = l;
         }
      }

      for (int k4 = j; k4 < 2; k4 = j) {
         aint[j++] = k < 2 ? ++k : 0;
      }

      this.spr_u2020_ = Math.max(k + 1, this.spr_u2026_);
      int j3 = j;
      aint3 = new int[4 * j - 2];
      flag = true;
      int[] aint1 = aint3;
      aint3 = new int[2 * j - 1];
      flag = true;
      int[] aint2 = aint3;

      int k1;
      for (int l4 = k1 = 0; l4 < j; l4 = k1) {
         int l1 = aint[k1];
         int i2 = 2 * k1;
         aint1[i2] = l1;
         aint1[i2 + 1] = -1;
         aint2[k1] = this.spr_u2031_[l1] << 8;
         aint[k1] = k1++;
      }

      label87:
      while (true) {
         j--;
         k1 = aint[0];
         int k3 = aint[j];
         int l3 = aint2[k3];
         int j2 = 0;

         int k2;
         for (int i5 = k2 = 1; i5 < j; i5 = k2 = k2 * 2 + 1) {
            if (k2 + 1 < j && aint2[aint[k2]] > aint2[aint[k2 + 1]]) {
               k2++;
            }

            aint[j2] = aint[k2];
            j2 = k2;
         }

         int j5 = j2;

         while (true) {
            k2 = j5;
            if (j5 <= 0 || aint2[aint[j2 = (k2 - 1) / 2]] <= l3) {
               aint[k2] = k3;
               int l2 = aint[0];
               k3 = j3++;
               aint1[2 * k3] = k1;
               aint1[2 * k3 + 1] = l2;
               int i3 = Math.min(aint2[k1] & 0xFF, aint2[l2] & 0xFF);
               aint2[k3] = l3 = aint2[k1] + aint2[l2] - i3 + 1;
               j2 = 0;

               for (int k5 = k2 = 1; k5 < j; k5 = k2 = k2 * 2 + 1) {
                  if (k2 + 1 < j && aint2[aint[k2]] > aint2[aint[k2 + 1]]) {
                     k2++;
                  }

                  aint[j2] = aint[k2];
                  j2 = k2;
               }

               int l5 = j2;

               while (true) {
                  k2 = l5;
                  if (l5 <= 0 || aint2[aint[j2 = (k2 - 1) / 2]] <= l3) {
                     aint[k2] = k3;
                     if (j <= 1) {
                        break label87;
                     }
                     continue label87;
                  }

                  l5 = j2;
                  aint[k2] = aint[j2];
               }
            }

            j5 = j2;
            aint[k2] = aint[j2];
         }
      }

      if (aint[0] != aint1.length / 2 - 1) {
         throw new IllegalStateException(sprqqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\b{\u001d:\u0004t\u001b{\u001fs\ft\u0019:\u001bs\u0002v\fn\b~"));
      }

      this.spr_u222F__u2503_/* $VF was: spr∯┃ */(aint1);
   }

   public byte[] spr_u2502__u2503_/* $VF was: spr│┃ */() {
      return this.spr_u201C_;
   }

   public void spr_u2504_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         short[] recoveredValue4 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2031_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            ((com.spire.presentation.packages.sprsbn)(this)).spr_u203C_ = null;
            ((com.spire.presentation.packages.sprsbn)(this)).spr_u201C_ = null;
            return;
         } else {
            short[] recoveredValue6 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2031_;
            int recoveredValue7 = recoveredValue1 + (1);
            recoveredValue6[recoveredValue1] = (short)(0);
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(recoveredValue7);
            recoveredValue1 = recoveredValue8;
            recoveredValue2 = recoveredValue9;
            continue looprecoveredValue3;
         }
      }
   }

   public void spr_u2447__u2503_/* $VF was: spr⑇┃ */(short[] ashort, byte[] abyte) {
      this.spr_u203C_ = (short[])ashort.clone();
      this.spr_u201C_ = (byte[])abyte.clone();
   }

   public void spr_u2531__u2504_/* $VF was: spr┱┄ */(sprsbn sprsbn) {
      int j = -1;
      int k = 0;

      while (k < this.spr_u2020_) {
         int i = 1;
         short short1;
         byte b0;
         int l;
         int i1;
         if ((l = this.spr_u201C_[k] & 255) == 0) {
            short1 = 138;
            b0 = 3;
            i1 = l;
         } else {
            short1 = 6;
            b0 = 3;
            if (j != l) {
               sprsbn.spr_u2522__u2504_/* $VF was: spr┢┄ */(l);
               i = 0;
            }

            i1 = l;
         }

         j = i1;
         k++;

         label45: {
            while (k < this.spr_u2020_ && j == (this.spr_u201C_[k] & 255)) {
               i++;
               k++;
               if (i >= short1) {
                  i1 = i;
                  break label45;
               }
            }

            i1 = i;
         }

         if (i1 < b0) {
            i1 = i;

            while (true) {
               i--;
               if (i1 <= 0) {
                  break;
               }

               i1 = i;
               sprsbn.spr_u2522__u2504_/* $VF was: spr┢┄ */(j);
            }
         } else if (j != 0) {
            sprsbn.spr_u2522__u2504_/* $VF was: spr┢┄ */(16);
            this.spr_u201D_.spr_u2581__u2503_/* $VF was: spr▁┃ */(i - 3, 2);
         } else if (i <= 10) {
            sprsbn.spr_u2522__u2504_/* $VF was: spr┢┄ */(17);
            this.spr_u201D_.spr_u2581__u2503_/* $VF was: spr▁┃ */(i - 3, 3);
         } else {
            sprsbn.spr_u2522__u2504_/* $VF was: spr┢┄ */(18);
            this.spr_u201D_.spr_u2581__u2503_/* $VF was: spr▁┃ */(i - 11, 7);
         }
      }
   }

   public int spr_u25A8__u2503_/* $VF was: spr▨┃ */() {
      return this.spr_u2020_;
   }

   public int spr_u25CD__u2503_/* $VF was: spr◍┃ */() {
      int i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u2031_.length; k = j) {
         short short1 = this.spr_u2031_[j];
         int l = this.spr_u201C_[j] & 255;
         j++;
         i += short1 * l;
      }

      return i;
   }

   public short[] spr_u201C__u2504_/* $VF was: spr“┄ */() {
      return this.spr_u2031_;
   }

   public void spr_u2579__u2503_/* $VF was: spr╹┃ */(sprsbn sprsbn) {
      int j = -1;
      int k = 0;

      while (k < this.spr_u2020_) {
         int i = 1;
         short short1;
         byte b0;
         int l;
         int i1;
         if ((l = this.spr_u201C_[k] & 255) == 0) {
            short1 = 138;
            b0 = 3;
            i1 = l;
         } else {
            short1 = 6;
            b0 = 3;
            if (j != l) {
               sprsbn.spr_u2031_[l]++;
               i = 0;
            }

            i1 = l;
         }

         j = i1;
         k++;

         label44: {
            while (k < this.spr_u2020_ && j == (this.spr_u201C_[k] & 255)) {
               i++;
               k++;
               if (i >= short1) {
                  i1 = i;
                  break label44;
               }
            }

            i1 = i;
         }

         if (i1 < b0) {
            sprsbn.spr_u2031_[j] = (short)(sprsbn.spr_u2031_[j] + (short)i);
         } else if (j != 0) {
            sprsbn.spr_u2031_[16]++;
         } else if (i <= 10) {
            sprsbn.spr_u2031_[17]++;
         } else {
            sprsbn.spr_u2031_[18]++;
         }
      }
   }

   public void spr_u232B__u2504_/* $VF was: spr⌫┄ */() {
      int[] aint1 = new int[this.spr_u2018_];
      boolean flag1 = true;
      int[] aint = aint1;
      short[] ashort = new short[this.spr_u2020_];
      boolean flag = true;
      this.spr_u203C_ = ashort;
      int i = 0;

      int j;
      for (int k1 = j = 0; k1 < this.spr_u2018_; k1 = j) {
         k1 = aint[j] = i;
         int i1 = this.spr_u00B6_[j];
         int j1 = 15 - j;
         j++;
         i = k1 + (i1 << j1);
      }

      for (int l = j = 0; l < this.spr_u2020_; l = ++j) {
         int k;
         if ((k = this.spr_u201C_[j] & 255) > 0) {
            this.spr_u203C_[j] = sprawm.spr_u2533__u2504_/* $VF was: spr┳┄ */(aint[k - 1]);
            aint[k - 1] = aint[k - 1] + (1 << 16 - k);
         }
      }
   }

   public void spr_u2522__u2504_/* $VF was: spr┢┄ */(int i) {
      this.spr_u201D_.spr_u2581__u2503_/* $VF was: spr▁┃ */(this.spr_u203C_[i] & 65535, this.spr_u201C_[i] & 255);
   }

   private void spr_u222F__u2503_(int[] arg0) {
      short[] recoveredValue0 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2031_;
      int recoveredValue1 = recoveredValue0.length;
      byte[] recoveredValue2 = new byte[recoveredValue1];
      ((com.spire.presentation.packages.sprsbn)(this)).spr_u201C_ = recoveredValue2;
      int recoveredValue3 = arg0.length;
      int recoveredValue4 = (recoveredValue3 / 2);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 + 1);
      int recoveredValue7 = (recoveredValue6 / 2);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         int recoveredValue14 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
         if (recoveredValue12 >= recoveredValue14) {
            int[] recoveredValue15 = new int[recoveredValue5];
            int[] recoveredValue16 = recoveredValue15;
            int recoveredValue17 = (recoveredValue5 - 1);
            recoveredValue15[recoveredValue17] = 0;
            int recoveredValue18 = (recoveredValue5 - 1);
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = (int)(recoveredValue9);
            int recoveredValue21 = (int)(recoveredValue19);
            int recoveredValue22 = (int)(recoveredValue18);
            looprecoveredValue23: while (true) {
               if (recoveredValue22 < 0) {
                  if (!(recoveredValue20 != 0)) {
                     return;
                  }
                  int recoveredValue24 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                  int recoveredValue25 = (recoveredValue24 - 1);
                  int recoveredValue26 = recoveredValue25;
                  int recoveredValue27 = (int)(recoveredValue20);
                  int recoveredValue28 = (int)(recoveredValue26);
                  looprecoveredValue29: while (true) {
                     int recoveredValue30 = (int)(recoveredValue28);
                     com.spire.presentation.packages.sprsbn recoveredValue31 = (com.spire.presentation.packages.sprsbn)(this);
                     looprecoveredValue32: while (true) {
                        int[] recoveredValue33 = ((com.spire.presentation.packages.sprsbn)(recoveredValue31)).spr_u00B6_;
                        int recoveredValue34 = recoveredValue30 + (-1);
                        int recoveredValue35 = recoveredValue33[recoveredValue34];
                        if (recoveredValue35 != 0) {
                           int recoveredValue36 = (int)(recoveredValue27);
                           int recoveredValue37 = (int)(recoveredValue34);
                           looprecoveredValue38: while (true) {
                              int[] recoveredValue39 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u00B6_;
                              int recoveredValue40 = recoveredValue39[recoveredValue37];
                              int recoveredValue41 = (recoveredValue40 - 1);
                              int recoveredValue42 = recoveredValue37 + (1);
                              recoveredValue39[recoveredValue37] = recoveredValue41;
                              int[] recoveredValue43 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u00B6_;
                              int recoveredValue44 = recoveredValue43[recoveredValue42];
                              int recoveredValue45 = (recoveredValue44 + 1);
                              recoveredValue43[recoveredValue42] = recoveredValue45;
                              int recoveredValue46 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                              int recoveredValue47 = (recoveredValue46 - 1);
                              int recoveredValue48 = (recoveredValue47 - recoveredValue42);
                              int recoveredValue49 = (1 << recoveredValue48);
                              int recoveredValue50 = (recoveredValue36 - recoveredValue49);
                              int recoveredValue51 = recoveredValue50;
                              if (recoveredValue50 <= 0) {
                                 if (recoveredValue51 > 0) {
                                    int recoveredValue52 = (int)(recoveredValue51);
                                    int recoveredValue53 = (int)(recoveredValue42);
                                    recoveredValue27 = recoveredValue52;
                                    recoveredValue28 = recoveredValue53;
                                    continue looprecoveredValue29;
                                 } else {
                                    int[] recoveredValue54 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u00B6_;
                                    int recoveredValue55 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                                    int recoveredValue56 = (recoveredValue55 - 1);
                                    int recoveredValue57 = recoveredValue54[recoveredValue56];
                                    int recoveredValue58 = (recoveredValue57 + recoveredValue51);
                                    recoveredValue54[recoveredValue56] = recoveredValue58;
                                    int[] recoveredValue59 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u00B6_;
                                    int recoveredValue60 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                                    int recoveredValue61 = (recoveredValue60 - 2);
                                    int recoveredValue62 = recoveredValue59[recoveredValue61];
                                    int recoveredValue63 = (recoveredValue62 - recoveredValue51);
                                    recoveredValue59[recoveredValue61] = recoveredValue63;
                                    int recoveredValue64 = (2 * recoveredValue8);
                                    int recoveredValue65 = recoveredValue64;
                                    int recoveredValue66 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                                    int recoveredValue67 = recoveredValue66;
                                    int recoveredValue68 = (int)(recoveredValue65);
                                    int recoveredValue69 = (int)(recoveredValue67);
                                    int recoveredValue70 = (int)(recoveredValue66);
                                    looprecoveredValue71: while (true) {
                                       if (recoveredValue70 == 0) {
                                          return;
                                       } else {
                                          int[] recoveredValue72 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u00B6_;
                                          int recoveredValue73 = (recoveredValue69 - 1);
                                          int recoveredValue74 = recoveredValue72[recoveredValue73];
                                          int recoveredValue75 = recoveredValue74;
                                          int recoveredValue76 = (int)(recoveredValue68);
                                          int recoveredValue77 = (int)(recoveredValue75);
                                          looprecoveredValue78: while (true) {
                                             if (recoveredValue77 <= 0) {
                                                int recoveredValue79 = recoveredValue69 + (-1);
                                                int recoveredValue80 = (int)(recoveredValue76);
                                                int recoveredValue81 = (int)(recoveredValue79);
                                                int recoveredValue82 = (int)(recoveredValue79);
                                                recoveredValue68 = recoveredValue80;
                                                recoveredValue69 = recoveredValue81;
                                                recoveredValue70 = recoveredValue82;
                                                continue looprecoveredValue71;
                                             } else {
                                                int recoveredValue83 = arg0[recoveredValue76];
                                                int recoveredValue84 = (2 * recoveredValue83);
                                                int recoveredValue85 = recoveredValue84;
                                                int recoveredValue86 = recoveredValue76 + (1);
                                                int recoveredValue87 = (recoveredValue85 + 1);
                                                int recoveredValue88 = arg0[recoveredValue87];
                                                if (recoveredValue88 != -1) {
                                                   int recoveredValue89 = (int)(recoveredValue86);
                                                   int recoveredValue90 = (int)(recoveredValue77);
                                                   recoveredValue76 = recoveredValue89;
                                                   recoveredValue77 = recoveredValue90;
                                                   continue looprecoveredValue78;
                                                } else {
                                                   byte[] recoveredValue91 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u201C_;
                                                   int recoveredValue92 = arg0[recoveredValue85];
                                                   byte recoveredValue93 = (byte)(recoveredValue69);
                                                   int recoveredValue94 = recoveredValue77 + (-1);
                                                   recoveredValue91[recoveredValue92] = recoveredValue93;
                                                   int recoveredValue95 = (int)(recoveredValue86);
                                                   int recoveredValue96 = (int)(recoveredValue94);
                                                   recoveredValue76 = recoveredValue95;
                                                   recoveredValue77 = recoveredValue96;
                                                   continue looprecoveredValue78;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue97 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                                 int recoveredValue98 = (recoveredValue97 - 1);
                                 if (recoveredValue42 < recoveredValue98) {
                                    int recoveredValue99 = (int)(recoveredValue51);
                                    int recoveredValue100 = (int)(recoveredValue42);
                                    recoveredValue36 = recoveredValue99;
                                    recoveredValue37 = recoveredValue100;
                                    continue looprecoveredValue38;
                                 } else {
                                    if (recoveredValue51 > 0) {
                                       int recoveredValue101 = (int)(recoveredValue51);
                                       int recoveredValue102 = (int)(recoveredValue42);
                                       recoveredValue27 = recoveredValue101;
                                       recoveredValue28 = recoveredValue102;
                                       continue looprecoveredValue29;
                                    } else {
                                       int[] recoveredValue103 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u00B6_;
                                       int recoveredValue104 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                                       int recoveredValue105 = (recoveredValue104 - 1);
                                       int recoveredValue106 = recoveredValue103[recoveredValue105];
                                       int recoveredValue107 = (recoveredValue106 + recoveredValue51);
                                       recoveredValue103[recoveredValue105] = recoveredValue107;
                                       int[] recoveredValue108 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u00B6_;
                                       int recoveredValue109 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                                       int recoveredValue110 = (recoveredValue109 - 2);
                                       int recoveredValue111 = recoveredValue108[recoveredValue110];
                                       int recoveredValue112 = (recoveredValue111 - recoveredValue51);
                                       recoveredValue108[recoveredValue110] = recoveredValue112;
                                       int recoveredValue113 = (2 * recoveredValue8);
                                       int recoveredValue114 = recoveredValue113;
                                       int recoveredValue115 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                                       int recoveredValue116 = recoveredValue115;
                                       int recoveredValue117 = (int)(recoveredValue114);
                                       int recoveredValue118 = (int)(recoveredValue116);
                                       int recoveredValue119 = (int)(recoveredValue115);
                                       looprecoveredValue120: while (true) {
                                          if (recoveredValue119 == 0) {
                                             return;
                                          } else {
                                             int[] recoveredValue121 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u00B6_;
                                             int recoveredValue122 = (recoveredValue118 - 1);
                                             int recoveredValue123 = recoveredValue121[recoveredValue122];
                                             int recoveredValue124 = recoveredValue123;
                                             int recoveredValue125 = (int)(recoveredValue117);
                                             int recoveredValue126 = (int)(recoveredValue124);
                                             looprecoveredValue127: while (true) {
                                                if (recoveredValue126 <= 0) {
                                                   int recoveredValue128 = recoveredValue118 + (-1);
                                                   int recoveredValue129 = (int)(recoveredValue125);
                                                   int recoveredValue130 = (int)(recoveredValue128);
                                                   int recoveredValue131 = (int)(recoveredValue128);
                                                   recoveredValue117 = recoveredValue129;
                                                   recoveredValue118 = recoveredValue130;
                                                   recoveredValue119 = recoveredValue131;
                                                   continue looprecoveredValue120;
                                                } else {
                                                   int recoveredValue132 = arg0[recoveredValue125];
                                                   int recoveredValue133 = (2 * recoveredValue132);
                                                   int recoveredValue134 = recoveredValue133;
                                                   int recoveredValue135 = recoveredValue125 + (1);
                                                   int recoveredValue136 = (recoveredValue134 + 1);
                                                   int recoveredValue137 = arg0[recoveredValue136];
                                                   if (recoveredValue137 != -1) {
                                                      int recoveredValue138 = (int)(recoveredValue135);
                                                      int recoveredValue139 = (int)(recoveredValue126);
                                                      recoveredValue125 = recoveredValue138;
                                                      recoveredValue126 = recoveredValue139;
                                                      continue looprecoveredValue127;
                                                   } else {
                                                      byte[] recoveredValue140 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u201C_;
                                                      int recoveredValue141 = arg0[recoveredValue134];
                                                      byte recoveredValue142 = (byte)(recoveredValue118);
                                                      int recoveredValue143 = recoveredValue126 + (-1);
                                                      recoveredValue140[recoveredValue141] = recoveredValue142;
                                                      int recoveredValue144 = (int)(recoveredValue135);
                                                      int recoveredValue145 = (int)(recoveredValue143);
                                                      recoveredValue125 = recoveredValue144;
                                                      recoveredValue126 = recoveredValue145;
                                                      continue looprecoveredValue127;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue146 = (int)(recoveredValue34);
                           com.spire.presentation.packages.sprsbn recoveredValue147 = (com.spire.presentation.packages.sprsbn)(this);
                           recoveredValue30 = recoveredValue146;
                           recoveredValue31 = recoveredValue147;
                           continue looprecoveredValue32;
                        }
                     }
                  }
               } else {
                  int recoveredValue148 = (2 * recoveredValue21);
                  int recoveredValue149 = (recoveredValue148 + 1);
                  int recoveredValue150 = recoveredValue149;
                  int recoveredValue151 = arg0[recoveredValue150];
                  int recoveredValue181;
                  int recoveredValue182;
                  joinrecoveredValue152: {
            if (recoveredValue151 == -1) {
                     int recoveredValue153 = recoveredValue16[recoveredValue21];
                     int recoveredValue154 = recoveredValue153;
                     int[] recoveredValue155 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u00B6_;
                     int recoveredValue156 = (recoveredValue154 - 1);
                     int recoveredValue157 = recoveredValue155[recoveredValue156];
                     int recoveredValue158 = (recoveredValue157 + 1);
                     recoveredValue155[recoveredValue156] = recoveredValue158;
                     byte[] recoveredValue159 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u201C_;
                     int recoveredValue160 = (recoveredValue150 - 1);
                     int recoveredValue161 = arg0[recoveredValue160];
                     int recoveredValue162 = recoveredValue16[recoveredValue21];
                     byte recoveredValue163 = (byte)(recoveredValue162);
                     recoveredValue159[recoveredValue161] = recoveredValue163;
                     recoveredValue181 = (int)(recoveredValue20);
            recoveredValue182 = (int)(recoveredValue154);
                     break joinrecoveredValue152;
                  } else {
                     int recoveredValue165 = recoveredValue16[recoveredValue21];
                     int recoveredValue166 = (recoveredValue165 + 1);
                     int recoveredValue167 = recoveredValue166;
                     int recoveredValue168 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                     int recoveredValue175;
                     int recoveredValue176;
                     joinrecoveredValue169: {
               if (recoveredValue166 <= recoveredValue168) {
                        recoveredValue175 = (int)(recoveredValue20);
               recoveredValue176 = (int)(recoveredValue167);
                        break joinrecoveredValue169;
                     } else {
                        int recoveredValue171 = recoveredValue20 + (1);
                        int recoveredValue172 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u2018_;
                        int recoveredValue173 = recoveredValue172;
                        recoveredValue175 = (int)(recoveredValue171);
               recoveredValue176 = (int)(recoveredValue173);
                        break joinrecoveredValue169;
                     }
                     }
                     int recoveredValue177 = (recoveredValue150 - 1);
                     int recoveredValue178 = arg0[recoveredValue177];
                     int recoveredValue179 = arg0[recoveredValue150];
                     recoveredValue16[recoveredValue179] = recoveredValue176;
                     recoveredValue16[recoveredValue178] = recoveredValue176;
                     recoveredValue181 = (int)(recoveredValue175);
            recoveredValue182 = (int)(recoveredValue176);
                     break joinrecoveredValue152;
                  }
                  }
                  int recoveredValue183 = recoveredValue21 + (-1);
                  int recoveredValue184 = (int)(recoveredValue181);
                  int recoveredValue185 = (int)(recoveredValue183);
                  int recoveredValue186 = (int)(recoveredValue183);
                  recoveredValue20 = recoveredValue184;
                  recoveredValue21 = recoveredValue185;
                  recoveredValue22 = recoveredValue186;
                  continue looprecoveredValue23;
               }
            }
         } else {
            int[] recoveredValue187 = ((com.spire.presentation.packages.sprsbn)(this)).spr_u00B6_;
            int recoveredValue188 = recoveredValue11 + (1);
            recoveredValue187[recoveredValue11] = 0;
            int recoveredValue189 = (int)(recoveredValue188);
            int recoveredValue190 = (int)(recoveredValue188);
            recoveredValue11 = recoveredValue189;
            recoveredValue12 = recoveredValue190;
            continue looprecoveredValue13;
         }
      }
   }
}
