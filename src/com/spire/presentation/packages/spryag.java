package com.spire.presentation.packages;

public class spryag {
   private final int spr_u201C_;
   private final boolean spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final int spr_u2031_;

   public void spr_u251B__u2243_/* $VF was: spr┛≃ */(byte[] abyte, short[][] ashort) {
      byte b0;
      for (byte b1 = b0 = 0; b1 < this.spr_u2026_; b1 = ++b0) {
         this.spr_u322F__u20E0__u2242_/* $VF was: spr㈯⃠≂ */(abyte, b0 * (this.spr_u203C_ * this.spr_u2031_ / 8), ashort[b0]);
      }
   }

   public void spr_u2533__u2242_/* $VF was: spr┳≂ */(byte[] abyte, int i, short[] ashort) {
      short short1;
      if (this.spr_u2020_ == 3) {
         for (short short10 = short1 = 0; short10 < this.spr_u2031_ / 8; short10 = ++short1) {
            short short2 = (short)(3 * short1);
            short short3 = (short)(8 * short1);
            abyte[i + short2 + 0] = (byte)(ashort[short3 + 0] & 7 | (ashort[short3 + 1] & 7) << 3 | (ashort[short3 + 2] & 3) << 6);
            abyte[i + short2 + 1] = (byte)(
               ashort[short3 + 2] >> 2 & 1 | (ashort[short3 + 3] & 7) << 1 | (ashort[short3 + 4] & 7) << 4 | (ashort[short3 + 5] & 1) << 7
            );
            abyte[i + short2 + 2] = (byte)(ashort[short3 + 5] >> 1 & 3 | (ashort[short3 + 6] & 7) << 2 | (ashort[short3 + 7] & 7) << 5);
         }
      } else if (this.spr_u2020_ == 4) {
         for (short short8 = short1 = 0; short8 < this.spr_u2031_ / 2; short8 = ++short1) {
            short short4 = short1;
            short short6 = (short)(2 * short1);
            abyte[i + short4] = (byte)(ashort[short6] & 15 | (ashort[short6 + 1] & 15) << 4);
         }
      } else if (this.spr_u2020_ == 6) {
         for (short short9 = short1 = 0; short9 < this.spr_u2031_ / 4; short9 = ++short1) {
            short short5 = (short)(3 * short1);
            short short7 = (short)(4 * short1);
            abyte[i + short5 + 0] = (byte)(ashort[short7 + 0] & 63 | (ashort[short7 + 1] & 3) << 6);
            abyte[i + short5 + 1] = (byte)(ashort[short7 + 1] >> 2 & 15 | (ashort[short7 + 2] & 15) << 4);
            abyte[i + short5 + 2] = (byte)(ashort[short7 + 2] >> 4 & 3 | (ashort[short7 + 3] & 63) << 2);
         }
      }
   }

   public void spr_u2156__u2242_/* $VF was: spr⅖≂ */(byte[] abyte, short[] ashort) {
      byte b0;
      byte b1;
      for (byte b3 = b1 = 0; b3 < this.spr_u201C_; b3 = ++b1) {
         for (byte b2 = b0 = 0; b2 < 8; b2 = ++b0) {
            abyte[b1] = (byte)(abyte[b1] | (ashort[b1 * 8 + b0] & 1) << b0);
         }
      }
   }

   public void spr_u2503__u2243_/* $VF was: spr┃≃ */(byte[] abyte, int i, short[] ashort) {
      short short1;
      for (short short4 = short1 = 0; short4 < this.spr_u2031_ / 4; short4 = ++short1) {
         short short2 = (short)(5 * short1);
         short short3 = (short)(4 * short1);
         ashort[short3 + 0] = (short)(abyte[i + short2 + 0] & 0xFF | (abyte[i + short2 + 1] & 3) << 8);
         ashort[short3 + 1] = (short)(abyte[i + short2 + 1] >> 2 & 63 | (abyte[i + short2 + 2] & 15) << 6);
         ashort[short3 + 2] = (short)(abyte[i + short2 + 2] >> 4 & 15 | (abyte[i + short2 + 3] & 63) << 4);
         ashort[short3 + 3] = (short)(abyte[i + short2 + 3] >> 6 & 3 | (abyte[i + short2 + 4] & 255) << 2);
      }
   }

   public spryag(sprfyf sprfyf) {
      this.spr_u2031_ = sprfyf.spr_u3020__u2242_/* $VF was: spr〠≂ */();
      this.spr_u2026_ = sprfyf.spr_u2522__u2243_/* $VF was: spr┢≃ */();
      this.spr_u2020_ = sprfyf.spr_u2533__u2243_/* $VF was: spr┳≃ */();
      this.spr_u201D_ = sprfyf.spr_u2518__u2243_/* $VF was: spr┘≃ */();
      this.spr_u203C_ = sprfyf.spr_u232D__u2242_/* $VF was: spr⌭≂ */();
      this.spr_u201C_ = sprfyf.spr_u224C__u2243_/* $VF was: spr≌≃ */();
      this.spr_u2018_ = sprfyf.spr_uFE3B_;
   }

   public void spr_u2447__u2242_/* $VF was: spr⑇≂ */(byte[] abyte, short[] ashort) {
      byte b0;
      byte b1;
      for (byte b3 = b1 = 0; b3 < this.spr_u201C_; b3 = ++b1) {
         for (byte b2 = b0 = 0; b2 < 8; b2 = ++b0) {
            ashort[b1 * 8 + b0] = (short)(abyte[b1] >> b0 & 1);
         }
      }
   }

   public void spr_u251A__u2243_/* $VF was: spr┚≃ */(byte[] abyte, int i, short[][] ashort) {
      byte b0;
      for (byte b1 = b0 = 0; b1 < this.spr_u2026_; b1 = ++b0) {
         this.spr_u252A__u2243_/* $VF was: spr┪≃ */(abyte, i + b0 * this.spr_u201D_, ashort[b0]);
      }
   }

   public void spr_u257C__u2242_/* $VF was: spr╼≂ */(byte[] abyte, short[][] ashort) {
      byte b0;
      for (byte b1 = b0 = 0; b1 < this.spr_u2026_; b1 = ++b0) {
         this.spr_u2503__u2243_/* $VF was: spr┃≃ */(abyte, b0 * (this.spr_u203C_ * this.spr_u2031_ / 8), ashort[b0]);
      }
   }

   public void spr_u258F__u2242_/* $VF was: spr▏≂ */(byte[] abyte, int i, short[] ashort) {
      short short1;
      if (this.spr_u2020_ == 3) {
         for (short short10 = short1 = 0; short10 < this.spr_u2031_ / 8; short10 = ++short1) {
            short short2 = (short)(3 * short1);
            short short3 = (short)(8 * short1);
            ashort[short3 + 0] = (short)(abyte[i + short2 + 0] & 7);
            ashort[short3 + 1] = (short)(abyte[i + short2 + 0] >> 3 & 7);
            ashort[short3 + 2] = (short)(abyte[i + short2 + 0] >> 6 & 3 | (abyte[i + short2 + 1] & 1) << 2);
            ashort[short3 + 3] = (short)(abyte[i + short2 + 1] >> 1 & 7);
            ashort[short3 + 4] = (short)(abyte[i + short2 + 1] >> 4 & 7);
            ashort[short3 + 5] = (short)(abyte[i + short2 + 1] >> 7 & 1 | (abyte[i + short2 + 2] & 3) << 1);
            ashort[short3 + 6] = (short)(abyte[i + short2 + 2] >> 2 & 7);
            ashort[short3 + 7] = (short)(abyte[i + short2 + 2] >> 5 & 7);
         }
      } else if (this.spr_u2020_ == 4) {
         for (short short8 = short1 = 0; short8 < this.spr_u2031_ / 2; short8 = ++short1) {
            short short4 = short1;
            short short6 = (short)(2 * short1);
            ashort[short6] = (short)(abyte[i + short4] & 15);
            ashort[short6 + 1] = (short)(abyte[i + short4] >> 4 & 15);
         }
      } else if (this.spr_u2020_ == 6) {
         for (short short9 = short1 = 0; short9 < this.spr_u2031_ / 4; short9 = ++short1) {
            short short5 = (short)(3 * short1);
            short short7 = (short)(4 * short1);
            ashort[short7 + 0] = (short)(abyte[i + short5 + 0] & 63);
            ashort[short7 + 1] = (short)(abyte[i + short5 + 0] >> 6 & 3 | (abyte[i + short5 + 1] & 15) << 2);
            ashort[short7 + 2] = (short)((abyte[i + short5 + 1] & 255) >> 4 | (abyte[i + short5 + 2] & 3) << 4);
            ashort[short7 + 3] = (short)((abyte[i + short5 + 2] & 255) >> 2);
         }
      }
   }

   public void spr_u2517__u2242_/* $VF was: spr┗≂ */(byte[] abyte, short[][] ashort) {
      byte b0;
      for (byte b1 = b0 = 0; b1 < this.spr_u2026_; b1 = ++b0) {
         this.spr_u21C7__u2243_/* $VF was: spr⇇≃ */(abyte, b0 * this.spr_u201D_, ashort[b0]);
      }
   }

   private void spr_u322F__u20E0__u2242_(byte[] arg0, int arg1, short[] arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.spryag)(this)).spr_u2031_;
         int recoveredValue5 = (recoveredValue4 / 4);
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            int recoveredValue6 = (5 * recoveredValue1);
            short recoveredValue7 = (short)(recoveredValue6);
            short recoveredValue8 = recoveredValue7;
            int recoveredValue9 = (4 * recoveredValue1);
            short recoveredValue10 = (short)(recoveredValue9);
            short recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (arg1 + recoveredValue8);
            int recoveredValue13 = (recoveredValue12 + 0);
            int recoveredValue14 = (recoveredValue11 + 0);
            short recoveredValue15 = arg2[recoveredValue14];
            int recoveredValue16 = (recoveredValue15 & 255);
            byte recoveredValue17 = (byte)(recoveredValue16);
            arg0[recoveredValue13] = recoveredValue17;
            int recoveredValue18 = (arg1 + recoveredValue8);
            int recoveredValue19 = (recoveredValue18 + 1);
            int recoveredValue20 = (recoveredValue11 + 0);
            short recoveredValue21 = arg2[recoveredValue20];
            int recoveredValue22 = (recoveredValue21 >> 8);
            int recoveredValue23 = (recoveredValue22 & 3);
            int recoveredValue24 = (recoveredValue11 + 1);
            short recoveredValue25 = arg2[recoveredValue24];
            int recoveredValue26 = (recoveredValue25 & 63);
            int recoveredValue27 = (recoveredValue26 << 2);
            int recoveredValue28 = (recoveredValue23 | recoveredValue27);
            byte recoveredValue29 = (byte)(recoveredValue28);
            arg0[recoveredValue19] = recoveredValue29;
            int recoveredValue30 = (arg1 + recoveredValue8);
            int recoveredValue31 = (recoveredValue30 + 2);
            int recoveredValue32 = (recoveredValue11 + 1);
            short recoveredValue33 = arg2[recoveredValue32];
            int recoveredValue34 = (recoveredValue33 >> 6);
            int recoveredValue35 = (recoveredValue34 & 15);
            int recoveredValue36 = (recoveredValue11 + 2);
            short recoveredValue37 = arg2[recoveredValue36];
            int recoveredValue38 = (recoveredValue37 & 15);
            int recoveredValue39 = (recoveredValue38 << 4);
            int recoveredValue40 = (recoveredValue35 | recoveredValue39);
            byte recoveredValue41 = (byte)(recoveredValue40);
            arg0[recoveredValue31] = recoveredValue41;
            int recoveredValue42 = (arg1 + recoveredValue8);
            int recoveredValue43 = (recoveredValue42 + 3);
            int recoveredValue44 = (recoveredValue11 + 2);
            short recoveredValue45 = arg2[recoveredValue44];
            int recoveredValue46 = (recoveredValue45 >> 4);
            int recoveredValue47 = (recoveredValue46 & 63);
            int recoveredValue48 = (recoveredValue11 + 3);
            short recoveredValue49 = arg2[recoveredValue48];
            int recoveredValue50 = (recoveredValue49 & 3);
            int recoveredValue51 = (recoveredValue50 << 6);
            int recoveredValue52 = (recoveredValue47 | recoveredValue51);
            byte recoveredValue53 = (byte)(recoveredValue52);
            arg0[recoveredValue43] = recoveredValue53;
            int recoveredValue54 = (arg1 + recoveredValue8);
            int recoveredValue55 = (recoveredValue54 + 4);
            int recoveredValue56 = (recoveredValue11 + 3);
            short recoveredValue57 = arg2[recoveredValue56];
            int recoveredValue58 = (recoveredValue57 >> 2);
            int recoveredValue59 = (recoveredValue58 & 255);
            byte recoveredValue60 = (byte)(recoveredValue59);
            arg0[recoveredValue55] = recoveredValue60;
            int recoveredValue61 = (recoveredValue1 + 1);
            short recoveredValue62 = (short)(recoveredValue61);
            short recoveredValue63 = recoveredValue62;
            int recoveredValue64 = (int)(recoveredValue63);
            int recoveredValue65 = (int)(recoveredValue62);
            recoveredValue1 = recoveredValue64;
            recoveredValue2 = recoveredValue65;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u252A__u2243_(byte[] arg0, int arg1, short[] arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spryag)(this)).spr_u2018_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue1);
         int recoveredValue3 = (int)(0);
         looprecoveredValue4: while (true) {
            int recoveredValue5 = ((com.spire.presentation.packages.spryag)(this)).spr_u2031_;
            int recoveredValue6 = (recoveredValue5 / 2);
            if (recoveredValue3 >= recoveredValue6) {
               return;
            } else {
               int recoveredValue7 = (3 * recoveredValue2);
               short recoveredValue8 = (short)(recoveredValue7);
               short recoveredValue9 = recoveredValue8;
               int recoveredValue10 = (2 * recoveredValue2);
               short recoveredValue11 = (short)(recoveredValue10);
               short recoveredValue12 = recoveredValue11;
               int recoveredValue13 = (recoveredValue12 + 0);
               int recoveredValue14 = (arg1 + recoveredValue9);
               int recoveredValue15 = (recoveredValue14 + 0);
               byte recoveredValue16 = arg0[recoveredValue15];
               int recoveredValue17 = (recoveredValue16 & 255);
               int recoveredValue18 = (arg1 + recoveredValue9);
               int recoveredValue19 = (recoveredValue18 + 1);
               byte recoveredValue20 = arg0[recoveredValue19];
               int recoveredValue21 = (recoveredValue20 & 15);
               int recoveredValue22 = (recoveredValue21 << 8);
               int recoveredValue23 = (recoveredValue17 | recoveredValue22);
               short recoveredValue24 = (short)(recoveredValue23);
               arg2[recoveredValue13] = recoveredValue24;
               int recoveredValue25 = (recoveredValue12 + 1);
               int recoveredValue26 = (arg1 + recoveredValue9);
               int recoveredValue27 = (recoveredValue26 + 1);
               byte recoveredValue28 = arg0[recoveredValue27];
               int recoveredValue29 = (recoveredValue28 >> 4);
               int recoveredValue30 = (recoveredValue29 & 15);
               int recoveredValue31 = (arg1 + recoveredValue9);
               int recoveredValue32 = (recoveredValue31 + 2);
               byte recoveredValue33 = arg0[recoveredValue32];
               int recoveredValue34 = (recoveredValue33 & 255);
               int recoveredValue35 = (recoveredValue34 << 4);
               int recoveredValue36 = (recoveredValue30 | recoveredValue35);
               short recoveredValue37 = (short)(recoveredValue36);
               arg2[recoveredValue25] = recoveredValue37;
               int recoveredValue38 = (recoveredValue2 + 1);
               short recoveredValue39 = (short)(recoveredValue38);
               short recoveredValue40 = recoveredValue39;
               int recoveredValue41 = (int)(recoveredValue40);
               int recoveredValue42 = (int)(recoveredValue39);
               recoveredValue2 = recoveredValue41;
               recoveredValue3 = recoveredValue42;
               continue looprecoveredValue4;
            }
         }
      } else {
         int recoveredValue43 = 0;
         int recoveredValue44 = (int)(recoveredValue43);
         int recoveredValue45 = (int)(0);
         looprecoveredValue46: while (true) {
            int recoveredValue47 = ((com.spire.presentation.packages.spryag)(this)).spr_u2031_;
            int recoveredValue48 = (recoveredValue47 / 8);
            if (recoveredValue45 >= recoveredValue48) {
               return;
            } else {
               int recoveredValue49 = (13 * recoveredValue44);
               short recoveredValue50 = (short)(recoveredValue49);
               short recoveredValue51 = recoveredValue50;
               int recoveredValue52 = (8 * recoveredValue44);
               short recoveredValue53 = (short)(recoveredValue52);
               short recoveredValue54 = recoveredValue53;
               int recoveredValue55 = (recoveredValue54 + 0);
               int recoveredValue56 = (arg1 + recoveredValue51);
               int recoveredValue57 = (recoveredValue56 + 0);
               byte recoveredValue58 = arg0[recoveredValue57];
               int recoveredValue59 = (recoveredValue58 & 255);
               int recoveredValue60 = (arg1 + recoveredValue51);
               int recoveredValue61 = (recoveredValue60 + 1);
               byte recoveredValue62 = arg0[recoveredValue61];
               int recoveredValue63 = (recoveredValue62 & 31);
               int recoveredValue64 = (recoveredValue63 << 8);
               int recoveredValue65 = (recoveredValue59 | recoveredValue64);
               short recoveredValue66 = (short)(recoveredValue65);
               arg2[recoveredValue55] = recoveredValue66;
               int recoveredValue67 = (recoveredValue54 + 1);
               int recoveredValue68 = (arg1 + recoveredValue51);
               int recoveredValue69 = (recoveredValue68 + 1);
               byte recoveredValue70 = arg0[recoveredValue69];
               int recoveredValue71 = (recoveredValue70 >> 5);
               int recoveredValue72 = (recoveredValue71 & 7);
               int recoveredValue73 = (arg1 + recoveredValue51);
               int recoveredValue74 = (recoveredValue73 + 2);
               byte recoveredValue75 = arg0[recoveredValue74];
               int recoveredValue76 = (recoveredValue75 & 255);
               int recoveredValue77 = (recoveredValue76 << 3);
               int recoveredValue78 = (recoveredValue72 | recoveredValue77);
               int recoveredValue79 = (arg1 + recoveredValue51);
               int recoveredValue80 = (recoveredValue79 + 3);
               byte recoveredValue81 = arg0[recoveredValue80];
               int recoveredValue82 = (recoveredValue81 & 3);
               int recoveredValue83 = (recoveredValue82 << 11);
               int recoveredValue84 = (recoveredValue78 | recoveredValue83);
               short recoveredValue85 = (short)(recoveredValue84);
               arg2[recoveredValue67] = recoveredValue85;
               int recoveredValue86 = (recoveredValue54 + 2);
               int recoveredValue87 = (arg1 + recoveredValue51);
               int recoveredValue88 = (recoveredValue87 + 3);
               byte recoveredValue89 = arg0[recoveredValue88];
               int recoveredValue90 = (recoveredValue89 >> 2);
               int recoveredValue91 = (recoveredValue90 & 63);
               int recoveredValue92 = (arg1 + recoveredValue51);
               int recoveredValue93 = (recoveredValue92 + 4);
               byte recoveredValue94 = arg0[recoveredValue93];
               int recoveredValue95 = (recoveredValue94 & 127);
               int recoveredValue96 = (recoveredValue95 << 6);
               int recoveredValue97 = (recoveredValue91 | recoveredValue96);
               short recoveredValue98 = (short)(recoveredValue97);
               arg2[recoveredValue86] = recoveredValue98;
               int recoveredValue99 = (recoveredValue54 + 3);
               int recoveredValue100 = (arg1 + recoveredValue51);
               int recoveredValue101 = (recoveredValue100 + 4);
               byte recoveredValue102 = arg0[recoveredValue101];
               int recoveredValue103 = (recoveredValue102 >> 7);
               int recoveredValue104 = (recoveredValue103 & 1);
               int recoveredValue105 = (arg1 + recoveredValue51);
               int recoveredValue106 = (recoveredValue105 + 5);
               byte recoveredValue107 = arg0[recoveredValue106];
               int recoveredValue108 = (recoveredValue107 & 255);
               int recoveredValue109 = (recoveredValue108 << 1);
               int recoveredValue110 = (recoveredValue104 | recoveredValue109);
               int recoveredValue111 = (arg1 + recoveredValue51);
               int recoveredValue112 = (recoveredValue111 + 6);
               byte recoveredValue113 = arg0[recoveredValue112];
               int recoveredValue114 = (recoveredValue113 & 15);
               int recoveredValue115 = (recoveredValue114 << 9);
               int recoveredValue116 = (recoveredValue110 | recoveredValue115);
               short recoveredValue117 = (short)(recoveredValue116);
               arg2[recoveredValue99] = recoveredValue117;
               int recoveredValue118 = (recoveredValue54 + 4);
               int recoveredValue119 = (arg1 + recoveredValue51);
               int recoveredValue120 = (recoveredValue119 + 6);
               byte recoveredValue121 = arg0[recoveredValue120];
               int recoveredValue122 = (recoveredValue121 >> 4);
               int recoveredValue123 = (recoveredValue122 & 15);
               int recoveredValue124 = (arg1 + recoveredValue51);
               int recoveredValue125 = (recoveredValue124 + 7);
               byte recoveredValue126 = arg0[recoveredValue125];
               int recoveredValue127 = (recoveredValue126 & 255);
               int recoveredValue128 = (recoveredValue127 << 4);
               int recoveredValue129 = (recoveredValue123 | recoveredValue128);
               int recoveredValue130 = (arg1 + recoveredValue51);
               int recoveredValue131 = (recoveredValue130 + 8);
               byte recoveredValue132 = arg0[recoveredValue131];
               int recoveredValue133 = (recoveredValue132 & 1);
               int recoveredValue134 = (recoveredValue133 << 12);
               int recoveredValue135 = (recoveredValue129 | recoveredValue134);
               short recoveredValue136 = (short)(recoveredValue135);
               arg2[recoveredValue118] = recoveredValue136;
               int recoveredValue137 = (recoveredValue54 + 5);
               int recoveredValue138 = (arg1 + recoveredValue51);
               int recoveredValue139 = (recoveredValue138 + 8);
               byte recoveredValue140 = arg0[recoveredValue139];
               int recoveredValue141 = (recoveredValue140 >> 1);
               int recoveredValue142 = (recoveredValue141 & 127);
               int recoveredValue143 = (arg1 + recoveredValue51);
               int recoveredValue144 = (recoveredValue143 + 9);
               byte recoveredValue145 = arg0[recoveredValue144];
               int recoveredValue146 = (recoveredValue145 & 63);
               int recoveredValue147 = (recoveredValue146 << 7);
               int recoveredValue148 = (recoveredValue142 | recoveredValue147);
               short recoveredValue149 = (short)(recoveredValue148);
               arg2[recoveredValue137] = recoveredValue149;
               int recoveredValue150 = (recoveredValue54 + 6);
               int recoveredValue151 = (arg1 + recoveredValue51);
               int recoveredValue152 = (recoveredValue151 + 9);
               byte recoveredValue153 = arg0[recoveredValue152];
               int recoveredValue154 = (recoveredValue153 >> 6);
               int recoveredValue155 = (recoveredValue154 & 3);
               int recoveredValue156 = (arg1 + recoveredValue51);
               int recoveredValue157 = (recoveredValue156 + 10);
               byte recoveredValue158 = arg0[recoveredValue157];
               int recoveredValue159 = (recoveredValue158 & 255);
               int recoveredValue160 = (recoveredValue159 << 2);
               int recoveredValue161 = (recoveredValue155 | recoveredValue160);
               int recoveredValue162 = (arg1 + recoveredValue51);
               int recoveredValue163 = (recoveredValue162 + 11);
               byte recoveredValue164 = arg0[recoveredValue163];
               int recoveredValue165 = (recoveredValue164 & 7);
               int recoveredValue166 = (recoveredValue165 << 10);
               int recoveredValue167 = (recoveredValue161 | recoveredValue166);
               short recoveredValue168 = (short)(recoveredValue167);
               arg2[recoveredValue150] = recoveredValue168;
               int recoveredValue169 = (recoveredValue54 + 7);
               int recoveredValue170 = (arg1 + recoveredValue51);
               int recoveredValue171 = (recoveredValue170 + 11);
               byte recoveredValue172 = arg0[recoveredValue171];
               int recoveredValue173 = (recoveredValue172 >> 3);
               int recoveredValue174 = (recoveredValue173 & 31);
               int recoveredValue175 = (arg1 + recoveredValue51);
               int recoveredValue176 = (recoveredValue175 + 12);
               byte recoveredValue177 = arg0[recoveredValue176];
               int recoveredValue178 = (recoveredValue177 & 255);
               int recoveredValue179 = (recoveredValue178 << 5);
               int recoveredValue180 = (recoveredValue174 | recoveredValue179);
               short recoveredValue181 = (short)(recoveredValue180);
               arg2[recoveredValue169] = recoveredValue181;
               int recoveredValue182 = (recoveredValue44 + 1);
               short recoveredValue183 = (short)(recoveredValue182);
               short recoveredValue184 = recoveredValue183;
               int recoveredValue185 = (int)(recoveredValue184);
               int recoveredValue186 = (int)(recoveredValue183);
               recoveredValue44 = recoveredValue185;
               recoveredValue45 = recoveredValue186;
               continue looprecoveredValue46;
            }
         }
      }
   }

   private void spr_u21C7__u2243_(byte[] arg0, int arg1, short[] arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spryag)(this)).spr_u2018_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue1);
         int recoveredValue3 = (int)(0);
         looprecoveredValue4: while (true) {
            int recoveredValue5 = ((com.spire.presentation.packages.spryag)(this)).spr_u2031_;
            int recoveredValue6 = (recoveredValue5 / 2);
            if (recoveredValue3 >= recoveredValue6) {
               return;
            } else {
               int recoveredValue7 = (3 * recoveredValue2);
               short recoveredValue8 = (short)(recoveredValue7);
               short recoveredValue9 = recoveredValue8;
               int recoveredValue10 = (2 * recoveredValue2);
               short recoveredValue11 = (short)(recoveredValue10);
               short recoveredValue12 = recoveredValue11;
               int recoveredValue13 = (arg1 + recoveredValue9);
               int recoveredValue14 = (recoveredValue13 + 0);
               int recoveredValue15 = (recoveredValue12 + 0);
               short recoveredValue16 = arg2[recoveredValue15];
               int recoveredValue17 = (recoveredValue16 & 255);
               byte recoveredValue18 = (byte)(recoveredValue17);
               arg0[recoveredValue14] = recoveredValue18;
               int recoveredValue19 = (arg1 + recoveredValue9);
               int recoveredValue20 = (recoveredValue19 + 1);
               int recoveredValue21 = (recoveredValue12 + 0);
               short recoveredValue22 = arg2[recoveredValue21];
               int recoveredValue23 = (recoveredValue22 >> 8);
               int recoveredValue24 = (recoveredValue23 & 15);
               int recoveredValue25 = (recoveredValue12 + 1);
               short recoveredValue26 = arg2[recoveredValue25];
               int recoveredValue27 = (recoveredValue26 & 15);
               int recoveredValue28 = (recoveredValue27 << 4);
               int recoveredValue29 = (recoveredValue24 | recoveredValue28);
               byte recoveredValue30 = (byte)(recoveredValue29);
               arg0[recoveredValue20] = recoveredValue30;
               int recoveredValue31 = (arg1 + recoveredValue9);
               int recoveredValue32 = (recoveredValue31 + 2);
               int recoveredValue33 = (recoveredValue12 + 1);
               short recoveredValue34 = arg2[recoveredValue33];
               int recoveredValue35 = (recoveredValue34 >> 4);
               int recoveredValue36 = (recoveredValue35 & 255);
               byte recoveredValue37 = (byte)(recoveredValue36);
               arg0[recoveredValue32] = recoveredValue37;
               int recoveredValue38 = (recoveredValue2 + 1);
               short recoveredValue39 = (short)(recoveredValue38);
               short recoveredValue40 = recoveredValue39;
               int recoveredValue41 = (int)(recoveredValue40);
               int recoveredValue42 = (int)(recoveredValue39);
               recoveredValue2 = recoveredValue41;
               recoveredValue3 = recoveredValue42;
               continue looprecoveredValue4;
            }
         }
      } else {
         int recoveredValue43 = 0;
         int recoveredValue44 = (int)(recoveredValue43);
         int recoveredValue45 = (int)(0);
         looprecoveredValue46: while (true) {
            int recoveredValue47 = ((com.spire.presentation.packages.spryag)(this)).spr_u2031_;
            int recoveredValue48 = (recoveredValue47 / 8);
            if (recoveredValue45 >= recoveredValue48) {
               return;
            } else {
               int recoveredValue49 = (13 * recoveredValue44);
               short recoveredValue50 = (short)(recoveredValue49);
               short recoveredValue51 = recoveredValue50;
               int recoveredValue52 = (8 * recoveredValue44);
               short recoveredValue53 = (short)(recoveredValue52);
               short recoveredValue54 = recoveredValue53;
               int recoveredValue55 = (arg1 + recoveredValue51);
               int recoveredValue56 = (recoveredValue55 + 0);
               int recoveredValue57 = (recoveredValue54 + 0);
               short recoveredValue58 = arg2[recoveredValue57];
               int recoveredValue59 = (recoveredValue58 & 255);
               byte recoveredValue60 = (byte)(recoveredValue59);
               arg0[recoveredValue56] = recoveredValue60;
               int recoveredValue61 = (arg1 + recoveredValue51);
               int recoveredValue62 = (recoveredValue61 + 1);
               int recoveredValue63 = (recoveredValue54 + 0);
               short recoveredValue64 = arg2[recoveredValue63];
               int recoveredValue65 = (recoveredValue64 >> 8);
               int recoveredValue66 = (recoveredValue65 & 31);
               int recoveredValue67 = (recoveredValue54 + 1);
               short recoveredValue68 = arg2[recoveredValue67];
               int recoveredValue69 = (recoveredValue68 & 7);
               int recoveredValue70 = (recoveredValue69 << 5);
               int recoveredValue71 = (recoveredValue66 | recoveredValue70);
               byte recoveredValue72 = (byte)(recoveredValue71);
               arg0[recoveredValue62] = recoveredValue72;
               int recoveredValue73 = (arg1 + recoveredValue51);
               int recoveredValue74 = (recoveredValue73 + 2);
               int recoveredValue75 = (recoveredValue54 + 1);
               short recoveredValue76 = arg2[recoveredValue75];
               int recoveredValue77 = (recoveredValue76 >> 3);
               int recoveredValue78 = (recoveredValue77 & 255);
               byte recoveredValue79 = (byte)(recoveredValue78);
               arg0[recoveredValue74] = recoveredValue79;
               int recoveredValue80 = (arg1 + recoveredValue51);
               int recoveredValue81 = (recoveredValue80 + 3);
               int recoveredValue82 = (recoveredValue54 + 1);
               short recoveredValue83 = arg2[recoveredValue82];
               int recoveredValue84 = (recoveredValue83 >> 11);
               int recoveredValue85 = (recoveredValue84 & 3);
               int recoveredValue86 = (recoveredValue54 + 2);
               short recoveredValue87 = arg2[recoveredValue86];
               int recoveredValue88 = (recoveredValue87 & 63);
               int recoveredValue89 = (recoveredValue88 << 2);
               int recoveredValue90 = (recoveredValue85 | recoveredValue89);
               byte recoveredValue91 = (byte)(recoveredValue90);
               arg0[recoveredValue81] = recoveredValue91;
               int recoveredValue92 = (arg1 + recoveredValue51);
               int recoveredValue93 = (recoveredValue92 + 4);
               int recoveredValue94 = (recoveredValue54 + 2);
               short recoveredValue95 = arg2[recoveredValue94];
               int recoveredValue96 = (recoveredValue95 >> 6);
               int recoveredValue97 = (recoveredValue96 & 127);
               int recoveredValue98 = (recoveredValue54 + 3);
               short recoveredValue99 = arg2[recoveredValue98];
               int recoveredValue100 = (recoveredValue99 & 1);
               int recoveredValue101 = (recoveredValue100 << 7);
               int recoveredValue102 = (recoveredValue97 | recoveredValue101);
               byte recoveredValue103 = (byte)(recoveredValue102);
               arg0[recoveredValue93] = recoveredValue103;
               int recoveredValue104 = (arg1 + recoveredValue51);
               int recoveredValue105 = (recoveredValue104 + 5);
               int recoveredValue106 = (recoveredValue54 + 3);
               short recoveredValue107 = arg2[recoveredValue106];
               int recoveredValue108 = (recoveredValue107 >> 1);
               int recoveredValue109 = (recoveredValue108 & 255);
               byte recoveredValue110 = (byte)(recoveredValue109);
               arg0[recoveredValue105] = recoveredValue110;
               int recoveredValue111 = (arg1 + recoveredValue51);
               int recoveredValue112 = (recoveredValue111 + 6);
               int recoveredValue113 = (recoveredValue54 + 3);
               short recoveredValue114 = arg2[recoveredValue113];
               int recoveredValue115 = (recoveredValue114 >> 9);
               int recoveredValue116 = (recoveredValue115 & 15);
               int recoveredValue117 = (recoveredValue54 + 4);
               short recoveredValue118 = arg2[recoveredValue117];
               int recoveredValue119 = (recoveredValue118 & 15);
               int recoveredValue120 = (recoveredValue119 << 4);
               int recoveredValue121 = (recoveredValue116 | recoveredValue120);
               byte recoveredValue122 = (byte)(recoveredValue121);
               arg0[recoveredValue112] = recoveredValue122;
               int recoveredValue123 = (arg1 + recoveredValue51);
               int recoveredValue124 = (recoveredValue123 + 7);
               int recoveredValue125 = (recoveredValue54 + 4);
               short recoveredValue126 = arg2[recoveredValue125];
               int recoveredValue127 = (recoveredValue126 >> 4);
               int recoveredValue128 = (recoveredValue127 & 255);
               byte recoveredValue129 = (byte)(recoveredValue128);
               arg0[recoveredValue124] = recoveredValue129;
               int recoveredValue130 = (arg1 + recoveredValue51);
               int recoveredValue131 = (recoveredValue130 + 8);
               int recoveredValue132 = (recoveredValue54 + 4);
               short recoveredValue133 = arg2[recoveredValue132];
               int recoveredValue134 = (recoveredValue133 >> 12);
               int recoveredValue135 = (recoveredValue134 & 1);
               int recoveredValue136 = (recoveredValue54 + 5);
               short recoveredValue137 = arg2[recoveredValue136];
               int recoveredValue138 = (recoveredValue137 & 127);
               int recoveredValue139 = (recoveredValue138 << 1);
               int recoveredValue140 = (recoveredValue135 | recoveredValue139);
               byte recoveredValue141 = (byte)(recoveredValue140);
               arg0[recoveredValue131] = recoveredValue141;
               int recoveredValue142 = (arg1 + recoveredValue51);
               int recoveredValue143 = (recoveredValue142 + 9);
               int recoveredValue144 = (recoveredValue54 + 5);
               short recoveredValue145 = arg2[recoveredValue144];
               int recoveredValue146 = (recoveredValue145 >> 7);
               int recoveredValue147 = (recoveredValue146 & 63);
               int recoveredValue148 = (recoveredValue54 + 6);
               short recoveredValue149 = arg2[recoveredValue148];
               int recoveredValue150 = (recoveredValue149 & 3);
               int recoveredValue151 = (recoveredValue150 << 6);
               int recoveredValue152 = (recoveredValue147 | recoveredValue151);
               byte recoveredValue153 = (byte)(recoveredValue152);
               arg0[recoveredValue143] = recoveredValue153;
               int recoveredValue154 = (arg1 + recoveredValue51);
               int recoveredValue155 = (recoveredValue154 + 10);
               int recoveredValue156 = (recoveredValue54 + 6);
               short recoveredValue157 = arg2[recoveredValue156];
               int recoveredValue158 = (recoveredValue157 >> 2);
               int recoveredValue159 = (recoveredValue158 & 255);
               byte recoveredValue160 = (byte)(recoveredValue159);
               arg0[recoveredValue155] = recoveredValue160;
               int recoveredValue161 = (arg1 + recoveredValue51);
               int recoveredValue162 = (recoveredValue161 + 11);
               int recoveredValue163 = (recoveredValue54 + 6);
               short recoveredValue164 = arg2[recoveredValue163];
               int recoveredValue165 = (recoveredValue164 >> 10);
               int recoveredValue166 = (recoveredValue165 & 7);
               int recoveredValue167 = (recoveredValue54 + 7);
               short recoveredValue168 = arg2[recoveredValue167];
               int recoveredValue169 = (recoveredValue168 & 31);
               int recoveredValue170 = (recoveredValue169 << 3);
               int recoveredValue171 = (recoveredValue166 | recoveredValue170);
               byte recoveredValue172 = (byte)(recoveredValue171);
               arg0[recoveredValue162] = recoveredValue172;
               int recoveredValue173 = (arg1 + recoveredValue51);
               int recoveredValue174 = (recoveredValue173 + 12);
               int recoveredValue175 = (recoveredValue54 + 7);
               short recoveredValue176 = arg2[recoveredValue175];
               int recoveredValue177 = (recoveredValue176 >> 5);
               int recoveredValue178 = (recoveredValue177 & 255);
               byte recoveredValue179 = (byte)(recoveredValue178);
               arg0[recoveredValue174] = recoveredValue179;
               int recoveredValue180 = (recoveredValue44 + 1);
               short recoveredValue181 = (short)(recoveredValue180);
               short recoveredValue182 = recoveredValue181;
               int recoveredValue183 = (int)(recoveredValue182);
               int recoveredValue184 = (int)(recoveredValue181);
               recoveredValue44 = recoveredValue183;
               recoveredValue45 = recoveredValue184;
               continue looprecoveredValue46;
            }
         }
      }
   }
}
