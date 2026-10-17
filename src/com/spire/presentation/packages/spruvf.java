package com.spire.presentation.packages;

public class spruvf {
   public sprjuf[] spr_u2026_;
   private sprhfg spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprjuf spr_u215A__u2247_/* $VF was: spr⅚≇ */(int i) {
      return this.spr_u2026_[i];
   }

   public void spr_u25A5__u2247_/* $VF was: spr▥≇ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i++).spr_u25A5__u2247_/* $VF was: spr▥≇ */();
      }
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append("[");
      int i = 0;

      for (int j = i; j < this.spr_u2031_; j = ++i) {
         stringbuffer.append(this.spr_u2026_[i].toString());
         if (i != this.spr_u2031_ - 1) {
            stringbuffer.append(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~u"));
         }
      }

      stringbuffer.append("]");
      return stringbuffer.toString();
   }

   public spruvf(sprhfg sprhfg) {
      this.spr_u203C_ = sprhfg;
      this.spr_u2031_ = sprhfg.spr_u2528__u2247_/* $VF was: spr┨≇ */();
      this.spr_u201D_ = sprhfg.spr_u244A__u2328_/* $VF was: spr⑊⌨ */();
      sprjuf[] asprjuf1 = new sprjuf[this.spr_u2031_];
      boolean flag = true;
      this.spr_u2026_ = asprjuf1;

      int i;
      for (int k = i = 0; k < this.spr_u2031_; k = i) {
         sprjuf[] asprjuf = this.spr_u2026_;
         int j = i;
         sprjuf sprjuf = new sprjuf(sprhfg);
         i++;
         asprjuf[j] = sprjuf;
      }
   }

   public void spr_u253D__u2247_/* $VF was: spr┽≇ */(spruvf spruvf) {
      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).spr_u251E__u2247_/* $VF was: spr┞≇ */(spruvf.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i++));
      }
   }

   public byte[] spr_u2539__u2247_/* $VF was: spr┹≇ */() {
      this.spr_u25A5__u2247_/* $VF was: spr▥≇ */();
      byte[] abyte1 = new byte[this.spr_u203C_.spr_u2585__u2328_/* $VF was: spr▅⌨ */()];
      int i4 = 1;
      byte[] abyte = abyte1;
      byte b0 = 0;
      if (this.spr_u203C_.spr_u2585__u2328_/* $VF was: spr▅⌨ */() == this.spr_u2031_ * 320) {
         short[] ashort3 = new short[4];
         short short2 = 1;
         short[] ashort = ashort3;

         int i;
         int j;
         for (int k1 = i = 0; k1 < this.spr_u2031_; k1 = ++i) {
            for (int l1 = j = 0; l1 < 64; l1 = ++j) {
               int k;
               for (int i2 = k = 0; i2 < 4; i2 = k) {
                  sprjuf sprjufx = this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i);
                  i4 = 4 * j;
                  int i3 = k;
                  short2 = (short)(((sprjufx.spr_u2514__u2328_/* $VF was: spr└⌨ */(i4 + k) << 10) + 1664) / 3329 & 1023);
                  k++;
                  ashort[i3] = short2;
               }

               abyte[b0 + 0] = (byte)(ashort[0] >> 0);
               abyte[b0 + 1] = (byte)(ashort[0] >> 8 | ashort[1] << 2);
               abyte[b0 + 2] = (byte)(ashort[1] >> 6 | ashort[2] << 4);
               abyte[b0 + 3] = (byte)(ashort[2] >> 4 | ashort[3] << 6);
               int j3 = b0 + 4;
               byte b1 = (byte)(ashort[3] >> 2);
               b0 += 5;
               abyte[j3] = b1;
            }
         }
      } else {
         if (this.spr_u203C_.spr_u2585__u2328_/* $VF was: spr▅⌨ */() != this.spr_u2031_ * 352) {
            throw new RuntimeException(
               sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "{\tR\u0015BP`\u001f\\\tf\u0015S3_\u001d@\u0002U\u0003C\u0015T2I\u0004U\u0003\u0010\u001eU\u0019D\u0018U\u0002\u0010C\u0002@\u0010Z\u0010;I\u0012U\u0002{P_\u0002\u0010C\u0005B\u0010Z\u0010;I\u0012U\u0002{Q"
               )
            );
         }

         short[] ashort2 = new short[8];
         short short1 = 1;
         short[] ashort1 = ashort2;

         int l;
         int i1;
         for (int j2 = l = 0; j2 < this.spr_u2031_; j2 = ++l) {
            for (int k2 = i1 = 0; k2 < 32; k2 = ++i1) {
               int j1;
               for (int l2 = j1 = 0; l2 < 8; l2 = j1) {
                  sprjuf sprjuf = this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(l);
                  i4 = 8 * i1;
                  int k3 = j1;
                  short1 = (short)(((sprjuf.spr_u2514__u2328_/* $VF was: spr└⌨ */(i4 + j1) << 11) + 1664) / 3329 & 2047);
                  j1++;
                  ashort1[k3] = short1;
               }

               abyte[b0 + 0] = (byte)(ashort1[0] >> 0);
               abyte[b0 + 1] = (byte)(ashort1[0] >> 8 | ashort1[1] << 3);
               abyte[b0 + 2] = (byte)(ashort1[1] >> 5 | ashort1[2] << 6);
               abyte[b0 + 3] = (byte)(ashort1[2] >> 2);
               abyte[b0 + 4] = (byte)(ashort1[2] >> 10 | ashort1[3] << 1);
               abyte[b0 + 5] = (byte)(ashort1[3] >> 7 | ashort1[4] << 4);
               abyte[b0 + 6] = (byte)(ashort1[4] >> 4 | ashort1[5] << 7);
               abyte[b0 + 7] = (byte)(ashort1[5] >> 1);
               abyte[b0 + 8] = (byte)(ashort1[5] >> 9 | ashort1[6] << 2);
               abyte[b0 + 9] = (byte)(ashort1[6] >> 6 | ashort1[7] << 5);
               int l3 = b0 + 10;
               byte b2 = (byte)(ashort1[7] >> 3);
               b0 += 11;
               abyte[l3] = b2;
            }
         }
      }

      return abyte;
   }

   public void spr_u2520__u2247_/* $VF was: spr┠≇ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i++).spr_u253C__u2328_/* $VF was: spr┼⌨ */();
      }
   }

   public void spr_u2339__u2328_(byte[] arg0) {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprhfg recoveredValue1 = ((com.spire.presentation.packages.spruvf)(this)).spr_u203C_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprhfg)(recoveredValue1)).spr_u2585__u2328_();
      int recoveredValue3 = ((com.spire.presentation.packages.spruvf)(this)).spr_u2031_;
      int recoveredValue4 = (recoveredValue3 * 320);
      if (recoveredValue2 != recoveredValue4) {
         com.spire.presentation.packages.sprhfg recoveredValue5 = ((com.spire.presentation.packages.spruvf)(this)).spr_u203C_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprhfg)(recoveredValue5)).spr_u2585__u2328_();
         int recoveredValue7 = ((com.spire.presentation.packages.spruvf)(this)).spr_u2031_;
         int recoveredValue8 = (recoveredValue7 * 352);
         if (recoveredValue6 != recoveredValue8) {
            java.lang.RuntimeException recoveredValue12 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprseo.spr_u2156__u201C_((java.lang.String)(("\u0019,00 u\u0002:>,\u000401\u0016=8\"'7&!06\u0017+!7&r;7<&=7'rf`er\u007fr\u001e+77'\u0019u='rfggr\u007fr\u001e+77'\u0019t"))))));
            throw recoveredValue12;
         } else {
            short[] recoveredValue13 = new short[8];
            short[] recoveredValue14 = recoveredValue13;
            int recoveredValue15 = 0;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(recoveredValue0);
            int recoveredValue18 = (int)(0);
            looprecoveredValue19: while (true) {
               int recoveredValue20 = ((com.spire.presentation.packages.spruvf)(this)).spr_u2031_;
               if (recoveredValue18 >= recoveredValue20) {
                  return;
               } else {
                  int recoveredValue21 = 0;
                  int recoveredValue22 = (int)(recoveredValue21);
                  int recoveredValue23 = (int)(recoveredValue17);
                  int recoveredValue24 = (int)(0);
                  looprecoveredValue25: while (true) {
                     if (recoveredValue24 >= 32) {
                        int recoveredValue26 = recoveredValue16 + (1);
                        int recoveredValue27 = (int)(recoveredValue26);
                        int recoveredValue28 = (int)(recoveredValue23);
                        int recoveredValue29 = (int)(recoveredValue26);
                        recoveredValue16 = recoveredValue27;
                        recoveredValue17 = recoveredValue28;
                        recoveredValue18 = recoveredValue29;
                        continue looprecoveredValue19;
                     } else {
                        byte recoveredValue30 = arg0[recoveredValue23];
                        int recoveredValue31 = (recoveredValue30 & 255);
                        int recoveredValue32 = (recoveredValue31 >> 0);
                        int recoveredValue33 = (recoveredValue23 + 1);
                        byte recoveredValue34 = arg0[recoveredValue33];
                        int recoveredValue35 = (recoveredValue34 & 255);
                        short recoveredValue36 = (short)(recoveredValue35);
                        int recoveredValue37 = (recoveredValue36 << 8);
                        int recoveredValue38 = (recoveredValue32 | recoveredValue37);
                        short recoveredValue39 = (short)(recoveredValue38);
                        recoveredValue14[0] = recoveredValue39;
                        int recoveredValue40 = (recoveredValue23 + 1);
                        byte recoveredValue41 = arg0[recoveredValue40];
                        int recoveredValue42 = (recoveredValue41 & 255);
                        int recoveredValue43 = (recoveredValue42 >> 3);
                        int recoveredValue44 = (recoveredValue23 + 2);
                        byte recoveredValue45 = arg0[recoveredValue44];
                        int recoveredValue46 = (recoveredValue45 & 255);
                        short recoveredValue47 = (short)(recoveredValue46);
                        int recoveredValue48 = (recoveredValue47 << 5);
                        int recoveredValue49 = (recoveredValue43 | recoveredValue48);
                        short recoveredValue50 = (short)(recoveredValue49);
                        recoveredValue14[1] = recoveredValue50;
                        int recoveredValue51 = (recoveredValue23 + 2);
                        byte recoveredValue52 = arg0[recoveredValue51];
                        int recoveredValue53 = (recoveredValue52 & 255);
                        int recoveredValue54 = (recoveredValue53 >> 6);
                        int recoveredValue55 = (recoveredValue23 + 3);
                        byte recoveredValue56 = arg0[recoveredValue55];
                        int recoveredValue57 = (recoveredValue56 & 255);
                        short recoveredValue58 = (short)(recoveredValue57);
                        int recoveredValue59 = (recoveredValue58 << 2);
                        int recoveredValue60 = (recoveredValue54 | recoveredValue59);
                        int recoveredValue61 = (recoveredValue23 + 4);
                        byte recoveredValue62 = arg0[recoveredValue61];
                        int recoveredValue63 = (recoveredValue62 & 255);
                        int recoveredValue64 = (recoveredValue63 << 10);
                        short recoveredValue65 = (short)(recoveredValue64);
                        int recoveredValue66 = (recoveredValue60 | recoveredValue65);
                        short recoveredValue67 = (short)(recoveredValue66);
                        recoveredValue14[2] = recoveredValue67;
                        int recoveredValue68 = (recoveredValue23 + 4);
                        byte recoveredValue69 = arg0[recoveredValue68];
                        int recoveredValue70 = (recoveredValue69 & 255);
                        int recoveredValue71 = (recoveredValue70 >> 1);
                        int recoveredValue72 = (recoveredValue23 + 5);
                        byte recoveredValue73 = arg0[recoveredValue72];
                        int recoveredValue74 = (recoveredValue73 & 255);
                        short recoveredValue75 = (short)(recoveredValue74);
                        int recoveredValue76 = (recoveredValue75 << 7);
                        int recoveredValue77 = (recoveredValue71 | recoveredValue76);
                        short recoveredValue78 = (short)(recoveredValue77);
                        recoveredValue14[3] = recoveredValue78;
                        int recoveredValue79 = (recoveredValue23 + 5);
                        byte recoveredValue80 = arg0[recoveredValue79];
                        int recoveredValue81 = (recoveredValue80 & 255);
                        int recoveredValue82 = (recoveredValue81 >> 4);
                        int recoveredValue83 = (recoveredValue23 + 6);
                        byte recoveredValue84 = arg0[recoveredValue83];
                        int recoveredValue85 = (recoveredValue84 & 255);
                        short recoveredValue86 = (short)(recoveredValue85);
                        int recoveredValue87 = (recoveredValue86 << 4);
                        int recoveredValue88 = (recoveredValue82 | recoveredValue87);
                        short recoveredValue89 = (short)(recoveredValue88);
                        recoveredValue14[4] = recoveredValue89;
                        int recoveredValue90 = (recoveredValue23 + 6);
                        byte recoveredValue91 = arg0[recoveredValue90];
                        int recoveredValue92 = (recoveredValue91 & 255);
                        int recoveredValue93 = (recoveredValue92 >> 7);
                        int recoveredValue94 = (recoveredValue23 + 7);
                        byte recoveredValue95 = arg0[recoveredValue94];
                        int recoveredValue96 = (recoveredValue95 & 255);
                        short recoveredValue97 = (short)(recoveredValue96);
                        int recoveredValue98 = (recoveredValue97 << 1);
                        int recoveredValue99 = (recoveredValue93 | recoveredValue98);
                        int recoveredValue100 = (recoveredValue23 + 8);
                        byte recoveredValue101 = arg0[recoveredValue100];
                        int recoveredValue102 = (recoveredValue101 & 255);
                        int recoveredValue103 = (recoveredValue102 << 9);
                        short recoveredValue104 = (short)(recoveredValue103);
                        int recoveredValue105 = (recoveredValue99 | recoveredValue104);
                        short recoveredValue106 = (short)(recoveredValue105);
                        recoveredValue14[5] = recoveredValue106;
                        int recoveredValue107 = (recoveredValue23 + 8);
                        byte recoveredValue108 = arg0[recoveredValue107];
                        int recoveredValue109 = (recoveredValue108 & 255);
                        int recoveredValue110 = (recoveredValue109 >> 2);
                        int recoveredValue111 = (recoveredValue23 + 9);
                        byte recoveredValue112 = arg0[recoveredValue111];
                        int recoveredValue113 = (recoveredValue112 & 255);
                        short recoveredValue114 = (short)(recoveredValue113);
                        int recoveredValue115 = (recoveredValue114 << 6);
                        int recoveredValue116 = (recoveredValue110 | recoveredValue115);
                        short recoveredValue117 = (short)(recoveredValue116);
                        recoveredValue14[6] = recoveredValue117;
                        int recoveredValue118 = (recoveredValue23 + 9);
                        byte recoveredValue119 = arg0[recoveredValue118];
                        int recoveredValue120 = (recoveredValue119 & 255);
                        int recoveredValue121 = (recoveredValue120 >> 5);
                        int recoveredValue122 = (recoveredValue23 + 10);
                        byte recoveredValue123 = arg0[recoveredValue122];
                        int recoveredValue124 = (recoveredValue123 & 255);
                        short recoveredValue125 = (short)(recoveredValue124);
                        int recoveredValue126 = (recoveredValue125 << 3);
                        int recoveredValue127 = (recoveredValue121 | recoveredValue126);
                        short recoveredValue128 = (short)(recoveredValue127);
                        int recoveredValue129 = recoveredValue23 + (11);
                        recoveredValue14[7] = recoveredValue128;
                        int recoveredValue130 = 0;
                        int recoveredValue131 = (int)(recoveredValue130);
                        int recoveredValue132 = (int)(0);
                        looprecoveredValue133: while (true) {
                           if (recoveredValue132 >= 8) {
                              int recoveredValue134 = recoveredValue22 + (1);
                              int recoveredValue135 = (int)(recoveredValue134);
                              int recoveredValue136 = (int)(recoveredValue129);
                              int recoveredValue137 = (int)(recoveredValue134);
                              recoveredValue22 = recoveredValue135;
                              recoveredValue23 = recoveredValue136;
                              recoveredValue24 = recoveredValue137;
                              continue looprecoveredValue25;
                           } else {
                              com.spire.presentation.packages.sprjuf[] recoveredValue138 = ((com.spire.presentation.packages.spruvf)(this)).spr_u2026_;
                              com.spire.presentation.packages.sprjuf recoveredValue139 = recoveredValue138[recoveredValue16];
                              int recoveredValue140 = (8 * recoveredValue22);
                              int recoveredValue141 = (recoveredValue140 + recoveredValue131);
                              short recoveredValue142 = recoveredValue14[recoveredValue131];
                              int recoveredValue143 = (recoveredValue142 & 2047);
                              int recoveredValue144 = (recoveredValue143 * 3329);
                              int recoveredValue145 = (recoveredValue144 + 1024);
                              int recoveredValue146 = recoveredValue131 + (1);
                              int recoveredValue147 = (recoveredValue145 >> 11);
                              short recoveredValue148 = (short)(recoveredValue147);
                              ((com.spire.presentation.packages.sprjuf)(recoveredValue139)).spr_u2584__u2328_((int)(recoveredValue141), (short)(recoveredValue148));
                              int recoveredValue149 = (int)(recoveredValue146);
                              int recoveredValue150 = (int)(recoveredValue146);
                              recoveredValue131 = recoveredValue149;
                              recoveredValue132 = recoveredValue150;
                              continue looprecoveredValue133;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         short[] recoveredValue151 = new short[4];
         short[] recoveredValue152 = recoveredValue151;
         int recoveredValue153 = 0;
         int recoveredValue154 = (int)(recoveredValue153);
         int recoveredValue155 = (int)(recoveredValue0);
         int recoveredValue156 = (int)(0);
         looprecoveredValue157: while (true) {
            int recoveredValue158 = ((com.spire.presentation.packages.spruvf)(this)).spr_u2031_;
            if (recoveredValue156 >= recoveredValue158) {
               return;
            } else {
               int recoveredValue159 = 0;
               int recoveredValue160 = (int)(recoveredValue159);
               int recoveredValue161 = (int)(recoveredValue155);
               int recoveredValue162 = (int)(0);
               looprecoveredValue163: while (true) {
                  if (recoveredValue162 >= 64) {
                     int recoveredValue164 = recoveredValue154 + (1);
                     int recoveredValue165 = (int)(recoveredValue164);
                     int recoveredValue166 = (int)(recoveredValue161);
                     int recoveredValue167 = (int)(recoveredValue164);
                     recoveredValue154 = recoveredValue165;
                     recoveredValue155 = recoveredValue166;
                     recoveredValue156 = recoveredValue167;
                     continue looprecoveredValue157;
                  } else {
                     byte recoveredValue168 = arg0[recoveredValue161];
                     int recoveredValue169 = (recoveredValue168 & 255);
                     int recoveredValue170 = (recoveredValue169 >> 0);
                     int recoveredValue171 = (recoveredValue161 + 1);
                     byte recoveredValue172 = arg0[recoveredValue171];
                     int recoveredValue173 = (recoveredValue172 & 255);
                     int recoveredValue174 = (recoveredValue173 << 8);
                     short recoveredValue175 = (short)(recoveredValue174);
                     int recoveredValue176 = (recoveredValue170 | recoveredValue175);
                     short recoveredValue177 = (short)(recoveredValue176);
                     recoveredValue152[0] = recoveredValue177;
                     int recoveredValue178 = (recoveredValue161 + 1);
                     byte recoveredValue179 = arg0[recoveredValue178];
                     int recoveredValue180 = (recoveredValue179 & 255);
                     int recoveredValue181 = (recoveredValue180 >> 2);
                     int recoveredValue182 = (recoveredValue161 + 2);
                     byte recoveredValue183 = arg0[recoveredValue182];
                     int recoveredValue184 = (recoveredValue183 & 255);
                     int recoveredValue185 = (recoveredValue184 << 6);
                     short recoveredValue186 = (short)(recoveredValue185);
                     int recoveredValue187 = (recoveredValue181 | recoveredValue186);
                     short recoveredValue188 = (short)(recoveredValue187);
                     recoveredValue152[1] = recoveredValue188;
                     int recoveredValue189 = (recoveredValue161 + 2);
                     byte recoveredValue190 = arg0[recoveredValue189];
                     int recoveredValue191 = (recoveredValue190 & 255);
                     int recoveredValue192 = (recoveredValue191 >> 4);
                     int recoveredValue193 = (recoveredValue161 + 3);
                     byte recoveredValue194 = arg0[recoveredValue193];
                     int recoveredValue195 = (recoveredValue194 & 255);
                     int recoveredValue196 = (recoveredValue195 << 4);
                     short recoveredValue197 = (short)(recoveredValue196);
                     int recoveredValue198 = (recoveredValue192 | recoveredValue197);
                     short recoveredValue199 = (short)(recoveredValue198);
                     recoveredValue152[2] = recoveredValue199;
                     int recoveredValue200 = (recoveredValue161 + 3);
                     byte recoveredValue201 = arg0[recoveredValue200];
                     int recoveredValue202 = (recoveredValue201 & 255);
                     int recoveredValue203 = (recoveredValue202 >> 6);
                     int recoveredValue204 = (recoveredValue161 + 4);
                     byte recoveredValue205 = arg0[recoveredValue204];
                     int recoveredValue206 = (recoveredValue205 & 255);
                     int recoveredValue207 = (recoveredValue206 << 2);
                     short recoveredValue208 = (short)(recoveredValue207);
                     int recoveredValue209 = (recoveredValue203 | recoveredValue208);
                     short recoveredValue210 = (short)(recoveredValue209);
                     int recoveredValue211 = recoveredValue161 + (5);
                     recoveredValue152[3] = recoveredValue210;
                     int recoveredValue212 = 0;
                     int recoveredValue213 = (int)(recoveredValue212);
                     int recoveredValue214 = (int)(0);
                     looprecoveredValue215: while (true) {
                        if (recoveredValue214 >= 4) {
                           int recoveredValue216 = recoveredValue160 + (1);
                           int recoveredValue217 = (int)(recoveredValue216);
                           int recoveredValue218 = (int)(recoveredValue211);
                           int recoveredValue219 = (int)(recoveredValue216);
                           recoveredValue160 = recoveredValue217;
                           recoveredValue161 = recoveredValue218;
                           recoveredValue162 = recoveredValue219;
                           continue looprecoveredValue163;
                        } else {
                           com.spire.presentation.packages.sprjuf[] recoveredValue220 = ((com.spire.presentation.packages.spruvf)(this)).spr_u2026_;
                           com.spire.presentation.packages.sprjuf recoveredValue221 = recoveredValue220[recoveredValue154];
                           int recoveredValue222 = (4 * recoveredValue160);
                           int recoveredValue223 = (recoveredValue222 + recoveredValue213);
                           short recoveredValue224 = recoveredValue152[recoveredValue213];
                           int recoveredValue225 = (recoveredValue224 & 1023);
                           int recoveredValue226 = (recoveredValue225 * 3329);
                           int recoveredValue227 = (recoveredValue226 + 512);
                           int recoveredValue228 = recoveredValue213 + (1);
                           int recoveredValue229 = (recoveredValue227 >> 10);
                           short recoveredValue230 = (short)(recoveredValue229);
                           ((com.spire.presentation.packages.sprjuf)(recoveredValue221)).spr_u2584__u2328_((int)(recoveredValue223), (short)(recoveredValue230));
                           int recoveredValue231 = (int)(recoveredValue228);
                           int recoveredValue232 = (int)(recoveredValue228);
                           recoveredValue213 = recoveredValue231;
                           recoveredValue214 = recoveredValue232;
                           continue looprecoveredValue215;
                        }
                     }
                  }
               }
            }
         }
      }
   }

      public static void spr_u21A0__u2328_(com.spire.presentation.packages.sprjuf arg0, com.spire.presentation.packages.spruvf arg1, com.spire.presentation.packages.spruvf arg2, com.spire.presentation.packages.sprhfg arg3) {
      com.spire.presentation.packages.sprjuf recoveredValue1 = new com.spire.presentation.packages.sprjuf((com.spire.presentation.packages.sprhfg)(arg3));
      com.spire.presentation.packages.sprjuf recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprjuf recoveredValue3 = ((com.spire.presentation.packages.spruvf)(arg1)).spr_u215A__u2247_((int)(0));
      com.spire.presentation.packages.sprjuf recoveredValue4 = ((com.spire.presentation.packages.spruvf)(arg2)).spr_u215A__u2247_((int)(0));
      com.spire.presentation.packages.sprjuf.spr_u2543__u2328_((com.spire.presentation.packages.sprjuf)(arg0), (com.spire.presentation.packages.sprjuf)(recoveredValue3), (com.spire.presentation.packages.sprjuf)(recoveredValue4));
      int recoveredValue5 = 1;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(1);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((com.spire.presentation.packages.sprhfg)(arg3)).spr_u2528__u2247_();
         if (recoveredValue7 >= recoveredValue9) {
            ((com.spire.presentation.packages.sprjuf)(arg0)).spr_u253C__u2328_();
            return;
         } else {
            com.spire.presentation.packages.sprjuf recoveredValue10 = ((com.spire.presentation.packages.spruvf)(arg1)).spr_u215A__u2247_((int)(recoveredValue6));
            int recoveredValue11 = recoveredValue6 + (1);
            com.spire.presentation.packages.sprjuf recoveredValue12 = ((com.spire.presentation.packages.spruvf)(arg2)).spr_u215A__u2247_((int)(recoveredValue6));
            com.spire.presentation.packages.sprjuf.spr_u2543__u2328_((com.spire.presentation.packages.sprjuf)(recoveredValue2), (com.spire.presentation.packages.sprjuf)(recoveredValue10), (com.spire.presentation.packages.sprjuf)(recoveredValue12));
            ((com.spire.presentation.packages.sprjuf)(arg0)).spr_u251E__u2247_((com.spire.presentation.packages.sprjuf)(recoveredValue2));
            int recoveredValue13 = (int)(recoveredValue11);
            int recoveredValue14 = (int)(recoveredValue11);
            recoveredValue6 = recoveredValue13;
            recoveredValue7 = recoveredValue14;
            continue looprecoveredValue8;
         }
      }
   }


   public void spr_u258B__u2328_/* $VF was: spr▋⌨ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i++).spr_u253C__u2247_/* $VF was: spr┼≇ */();
      }
   }

   public byte[] spr_u2512__u2328_/* $VF was: spr┒⌨ */() {
      byte[] abyte1 = new byte[this.spr_u201D_];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         System.arraycopy(this.spr_u2026_[i].spr_u2512__u2328_/* $VF was: spr┒⌨ */(), 0, abyte, i++ * 384, 384);
      }

      return abyte;
   }

   public void spr_u2524__u2328_/* $VF was: spr┤⌨ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         sprjuf sprjuf = this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i);
         int k = i * 384;
         int l = i + 1;
         i++;
         sprjuf.spr_u2524__u2328_/* $VF was: spr┤⌨ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, k, l * 384));
      }
   }

   public void spr_u2587__u2328_/* $VF was: spr▇⌨ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i++).spr_u252A__u2247_/* $VF was: spr┪≇ */();
      }
   }

   public spruvf() throws Exception {
      throw new Exception(sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0015A\u0005Y\u0002U\u0003\u0010 Q\u0002Q\u001dU\u0004U\u0002"));
   }
}
