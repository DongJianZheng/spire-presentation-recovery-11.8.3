package com.spire.presentation.packages;

public class sprjuf {
   private short[] spr_u2018_;
   private int spr_u2020_;
   private sprlag spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private sprhfg spr_u2031_;

   public void spr_u253C__u2247_/* $VF was: spr┼≇ */() {
      this.spr_u21A1__u2328_/* $VF was: spr↡⌨ */(sprtag.spr_u322D__u20DF__u2247_/* $VF was: spr㈭⃟≇ */(this.spr_u2516__u2020_/* $VF was: spr┖† */()));
      this.spr_u253C__u2328_/* $VF was: spr┼⌨ */();
   }

   public void spr_u252A__u2247_/* $VF was: spr┪≇ */() {
      this.spr_u21A1__u2328_/* $VF was: spr↡⌨ */(sprtag.spr_u2449__u2328_/* $VF was: spr⑉⌨ */(this.spr_u2516__u2020_/* $VF was: spr┖† */()));
   }

   public void spr_u251E__u2247_/* $VF was: spr┞≇ */(sprjuf sprjuf) {
      int i;
      for (int j = i = 0; j < 256; j = i) {
         int k = i;
         short short1 = this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i);
         short short2 = sprjuf.spr_u2514__u2328_/* $VF was: spr└⌨ */(i);
         i++;
         this.spr_u2584__u2328_/* $VF was: spr▄⌨ */(k, (short)(short1 + short2));
      }
   }

   public short[] spr_u2516__u2020_/* $VF was: spr┖† */() {
      return this.spr_u2018_;
   }

   public void spr_u25A4__u2247_/* $VF was: spr▤≇ */(sprjuf sprjuf) {
      int i;
      for (int j = i = 0; j < 256; j = i) {
         short short1 = sprjuf.spr_u2514__u2328_/* $VF was: spr└⌨ */(i);
         int k = i;
         short short2 = this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i);
         i++;
         this.spr_u2584__u2328_/* $VF was: spr▄⌨ */(k, (short)(short1 - short2));
      }
   }

   public void spr_u2588__u2328_/* $VF was: spr█⌨ */(byte[] abyte, byte i) {
      byte[] abyte2 = new byte[256 * this.spr_u203C_ / 4];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2026_.spr_u2122__u2247_/* $VF was: spr™≇ */(abyte1, abyte, (byte)i);
      sprffg.spr_u253B__u2247_/* $VF was: spr┻≇ */(this, abyte2, this.spr_u203C_);
   }

   public void spr_u2582__u2247_(byte[] arg0) {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprhfg recoveredValue1 = ((com.spire.presentation.packages.sprjuf)(this)).spr_u2031_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprhfg)(recoveredValue1)).spr_u25A0__u2247_();
      if (recoveredValue2 != 128) {
         com.spire.presentation.packages.sprhfg recoveredValue3 = ((com.spire.presentation.packages.sprjuf)(this)).spr_u2031_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprhfg)(recoveredValue3)).spr_u25A0__u2247_();
         if (recoveredValue4 != 160) {
            java.lang.RuntimeException recoveredValue8 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprfwe.spr_u2156__u201C_((java.lang.String)(("{aGwhaF~YkX}Njiw_kX.B}\u000b`Ng_fN|\u000b?\u00196\u000baY.\u001a8\u001b/"))))));
            throw recoveredValue8;
         } else {
            byte[] recoveredValue9 = new byte[8];
            byte[] recoveredValue10 = recoveredValue9;
            int recoveredValue11 = 0;
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (int)(recoveredValue0);
            int recoveredValue14 = (int)(0);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 >= 32) {
                  return;
               } else {
                  int recoveredValue16 = (recoveredValue13 + 0);
                  byte recoveredValue17 = arg0[recoveredValue16];
                  int recoveredValue18 = (recoveredValue17 & 255);
                  int recoveredValue19 = (recoveredValue18 >> 0);
                  byte recoveredValue20 = (byte)(recoveredValue19);
                  recoveredValue10[0] = recoveredValue20;
                  int recoveredValue21 = (recoveredValue13 + 0);
                  byte recoveredValue22 = arg0[recoveredValue21];
                  int recoveredValue23 = (recoveredValue22 & 255);
                  int recoveredValue24 = (recoveredValue23 >> 5);
                  int recoveredValue25 = (recoveredValue13 + 1);
                  byte recoveredValue26 = arg0[recoveredValue25];
                  int recoveredValue27 = (recoveredValue26 & 255);
                  int recoveredValue28 = (recoveredValue27 << 3);
                  int recoveredValue29 = (recoveredValue24 | recoveredValue28);
                  byte recoveredValue30 = (byte)(recoveredValue29);
                  recoveredValue10[1] = recoveredValue30;
                  int recoveredValue31 = (recoveredValue13 + 1);
                  byte recoveredValue32 = arg0[recoveredValue31];
                  int recoveredValue33 = (recoveredValue32 & 255);
                  int recoveredValue34 = (recoveredValue33 >> 2);
                  byte recoveredValue35 = (byte)(recoveredValue34);
                  recoveredValue10[2] = recoveredValue35;
                  int recoveredValue36 = (recoveredValue13 + 1);
                  byte recoveredValue37 = arg0[recoveredValue36];
                  int recoveredValue38 = (recoveredValue37 & 255);
                  int recoveredValue39 = (recoveredValue38 >> 7);
                  int recoveredValue40 = (recoveredValue13 + 2);
                  byte recoveredValue41 = arg0[recoveredValue40];
                  int recoveredValue42 = (recoveredValue41 & 255);
                  int recoveredValue43 = (recoveredValue42 << 1);
                  int recoveredValue44 = (recoveredValue39 | recoveredValue43);
                  byte recoveredValue45 = (byte)(recoveredValue44);
                  recoveredValue10[3] = recoveredValue45;
                  int recoveredValue46 = (recoveredValue13 + 2);
                  byte recoveredValue47 = arg0[recoveredValue46];
                  int recoveredValue48 = (recoveredValue47 & 255);
                  int recoveredValue49 = (recoveredValue48 >> 4);
                  int recoveredValue50 = (recoveredValue13 + 3);
                  byte recoveredValue51 = arg0[recoveredValue50];
                  int recoveredValue52 = (recoveredValue51 & 255);
                  int recoveredValue53 = (recoveredValue52 << 4);
                  int recoveredValue54 = (recoveredValue49 | recoveredValue53);
                  byte recoveredValue55 = (byte)(recoveredValue54);
                  recoveredValue10[4] = recoveredValue55;
                  int recoveredValue56 = (recoveredValue13 + 3);
                  byte recoveredValue57 = arg0[recoveredValue56];
                  int recoveredValue58 = (recoveredValue57 & 255);
                  int recoveredValue59 = (recoveredValue58 >> 1);
                  byte recoveredValue60 = (byte)(recoveredValue59);
                  recoveredValue10[5] = recoveredValue60;
                  int recoveredValue61 = (recoveredValue13 + 3);
                  byte recoveredValue62 = arg0[recoveredValue61];
                  int recoveredValue63 = (recoveredValue62 & 255);
                  int recoveredValue64 = (recoveredValue63 >> 6);
                  int recoveredValue65 = (recoveredValue13 + 4);
                  byte recoveredValue66 = arg0[recoveredValue65];
                  int recoveredValue67 = (recoveredValue66 & 255);
                  int recoveredValue68 = (recoveredValue67 << 2);
                  int recoveredValue69 = (recoveredValue64 | recoveredValue68);
                  byte recoveredValue70 = (byte)(recoveredValue69);
                  recoveredValue10[6] = recoveredValue70;
                  int recoveredValue71 = (recoveredValue13 + 4);
                  byte recoveredValue72 = arg0[recoveredValue71];
                  int recoveredValue73 = (recoveredValue72 & 255);
                  int recoveredValue74 = (recoveredValue73 >> 3);
                  byte recoveredValue75 = (byte)(recoveredValue74);
                  int recoveredValue76 = recoveredValue13 + (5);
                  recoveredValue10[7] = recoveredValue75;
                  int recoveredValue77 = 0;
                  int recoveredValue78 = (int)(recoveredValue77);
                  int recoveredValue79 = (int)(0);
                  looprecoveredValue80: while (true) {
                     if (recoveredValue79 >= 8) {
                        int recoveredValue81 = recoveredValue12 + (1);
                        int recoveredValue82 = (int)(recoveredValue81);
                        int recoveredValue83 = (int)(recoveredValue76);
                        int recoveredValue84 = (int)(recoveredValue81);
                        recoveredValue12 = recoveredValue82;
                        recoveredValue13 = recoveredValue83;
                        recoveredValue14 = recoveredValue84;
                        continue looprecoveredValue15;
                     } else {
                        int recoveredValue85 = (8 * recoveredValue12);
                        int recoveredValue86 = (recoveredValue85 + recoveredValue78);
                        byte recoveredValue87 = recoveredValue10[recoveredValue78];
                        int recoveredValue88 = (recoveredValue87 & 31);
                        int recoveredValue89 = (recoveredValue88 * 3329);
                        int recoveredValue90 = (recoveredValue89 + 16);
                        int recoveredValue91 = recoveredValue78 + (1);
                        int recoveredValue92 = (recoveredValue90 >> 5);
                        short recoveredValue93 = (short)(recoveredValue92);
                        ((com.spire.presentation.packages.sprjuf)(this)).spr_u2584__u2328_((int)(recoveredValue86), (short)(recoveredValue93));
                        int recoveredValue94 = (int)(recoveredValue91);
                        int recoveredValue95 = (int)(recoveredValue91);
                        recoveredValue78 = recoveredValue94;
                        recoveredValue79 = recoveredValue95;
                        continue looprecoveredValue80;
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue96 = 0;
         int recoveredValue97 = (int)(recoveredValue96);
         int recoveredValue98 = (int)(recoveredValue0);
         int recoveredValue99 = (int)(0);
         looprecoveredValue100: while (true) {
            if (recoveredValue99 >= 128) {
               return;
            } else {
               int recoveredValue101 = (2 * recoveredValue97);
               int recoveredValue102 = (recoveredValue101 + 0);
               byte recoveredValue103 = arg0[recoveredValue98];
               int recoveredValue104 = (recoveredValue103 & 255);
               int recoveredValue105 = (recoveredValue104 & 15);
               short recoveredValue106 = (short)(recoveredValue105);
               int recoveredValue107 = (recoveredValue106 * 3329);
               int recoveredValue108 = (recoveredValue107 + 8);
               int recoveredValue109 = (recoveredValue108 >> 4);
               short recoveredValue110 = (short)(recoveredValue109);
               ((com.spire.presentation.packages.sprjuf)(this)).spr_u2584__u2328_((int)(recoveredValue102), (short)(recoveredValue110));
               int recoveredValue111 = (2 * recoveredValue97);
               int recoveredValue112 = (recoveredValue111 + 1);
               byte recoveredValue113 = arg0[recoveredValue98];
               int recoveredValue114 = (recoveredValue113 & 255);
               int recoveredValue115 = (recoveredValue114 >> 4);
               short recoveredValue116 = (short)(recoveredValue115);
               int recoveredValue117 = (recoveredValue116 * 3329);
               int recoveredValue118 = (recoveredValue117 + 8);
               int recoveredValue119 = recoveredValue98 + (1);
               int recoveredValue120 = (recoveredValue118 >> 4);
               short recoveredValue121 = (short)(recoveredValue120);
               ((com.spire.presentation.packages.sprjuf)(this)).spr_u2584__u2328_((int)(recoveredValue112), (short)(recoveredValue121));
               int recoveredValue122 = recoveredValue97 + (1);
               int recoveredValue123 = (int)(recoveredValue122);
               int recoveredValue124 = (int)(recoveredValue119);
               int recoveredValue125 = (int)(recoveredValue122);
               recoveredValue97 = recoveredValue123;
               recoveredValue98 = recoveredValue124;
               recoveredValue99 = recoveredValue125;
               continue looprecoveredValue100;
            }
         }
      }
   }

   public byte[] spr_u322B__u20E1__u2247_/* $VF was: spr㈫⃡≇ */() {
      byte[] abyte1 = new byte[sprhfg.spr_u2557__u2247_/* $VF was: spr╗≇ */()];
      byte b0 = 1;
      byte[] abyte = abyte1;
      int k = 0;
      this.spr_u25A5__u2247_/* $VF was: spr▥≇ */();

      int j;
      for (int i = 0; k < 32; k = ++i) {
         for (int l = j = abyte[i] = 0; l < 8; l = j) {
            short short1 = (short)(((short)(this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * i + j) << 1) + 1664) / 3329 & 1);
            b0 = (byte)(abyte[i] | (byte)(short1 << j));
            j++;
            abyte[i] = b0;
         }
      }

      return abyte;
   }

   public void spr_u25A5__u2247_/* $VF was: spr▥≇ */() {
      int i;
      for (int j = i = 0; j < 256; j = i) {
         this.spr_u2584__u2328_/* $VF was: spr▄⌨ */(i, sprrdg.spr_u21AE__u2328_/* $VF was: spr↮⌨ */(this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i++)));
      }
   }

   public void spr_u2584__u2328_/* $VF was: spr▄⌨ */(int i, short j) {
      this.spr_u2018_[i] = (short)j;
   }

   public short spr_u2514__u2328_/* $VF was: spr└⌨ */(int i) {
      return this.spr_u2018_[i];
   }

   public void spr_u253C__u2328_/* $VF was: spr┼⌨ */() {
      int i;
      for (int j = i = 0; j < 256; j = i) {
         this.spr_u2584__u2328_/* $VF was: spr▄⌨ */(i, sprrdg.spr_u2522__u2247_/* $VF was: spr┢≇ */(this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i++)));
      }
   }

   public void spr_u2524__u2328_/* $VF was: spr┤⌨ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < 128; j = i) {
         this.spr_u2584__u2328_/* $VF was: spr▄⌨ */(2 * i, (short)(((abyte[3 * i + 0] & 255) >> 0 | (abyte[3 * i + 1] & 255) << 8) & 4095));
         int k = 2 * i + 1;
         long l = ((abyte[3 * i + 1] & 255) >> 4 | (abyte[3 * i + 2] & 255) << 4) & 4095L;
         i++;
         this.spr_u2584__u2328_/* $VF was: spr▄⌨ */(k, (short)l);
      }
   }

   public void spr_u2541__u2328_/* $VF was: spr╁⌨ */(byte[] abyte) {
      if (abyte.length != 32) {
         throw new RuntimeException(
            sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ":\u001f3\u0003#\u00198\b5\u0005!\u0007.\u000b\"\u00013\u001f%\u0003\"f\u001c3\u00022Q$\u0014f\u00147\u0004'\u001df\u0005)Q\r(\u00044\u0014.\b^~Q$\b2\u00145P"
            )
         );
      }

      int i;
      int j;
      for (int l = i = 0; l < 32; l = ++i) {
         for (int k = j = 0; k < 8; k = j) {
            short short1 = (short)(-1 * (short)((abyte[i] & 255) >> j & 1));
            int i1 = 8 * i + j;
            j++;
            this.spr_u2584__u2328_/* $VF was: spr▄⌨ */(i1, (short)(short1 & 1665));
         }
      }
   }

   public void spr_u21A1__u2328_/* $VF was: spr↡⌨ */(short[] ashort) {
      this.spr_u2018_ = ashort;
   }

   public void spr_u2578__u2328_/* $VF was: spr╸⌨ */(byte[] abyte, byte i) {
      byte[] abyte2 = new byte[256 * this.spr_u201D_ / 4];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2026_.spr_u2122__u2247_/* $VF was: spr™≇ */(abyte1, abyte, (byte)i);
      sprffg.spr_u253B__u2247_/* $VF was: spr┻≇ */(this, abyte2, this.spr_u201D_);
   }

      public static void spr_u2543__u2328_(com.spire.presentation.packages.sprjuf arg0, com.spire.presentation.packages.sprjuf arg1, com.spire.presentation.packages.sprjuf arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 64) {
            return;
         } else {
            int recoveredValue4 = (4 * recoveredValue1);
            int recoveredValue5 = (4 * recoveredValue1);
            short recoveredValue6 = ((com.spire.presentation.packages.sprjuf)(arg1)).spr_u2514__u2328_((int)(recoveredValue5));
            int recoveredValue7 = (4 * recoveredValue1);
            int recoveredValue8 = (recoveredValue7 + 1);
            short recoveredValue9 = ((com.spire.presentation.packages.sprjuf)(arg1)).spr_u2514__u2328_((int)(recoveredValue8));
            int recoveredValue10 = (4 * recoveredValue1);
            short recoveredValue11 = ((com.spire.presentation.packages.sprjuf)(arg2)).spr_u2514__u2328_((int)(recoveredValue10));
            int recoveredValue12 = (4 * recoveredValue1);
            int recoveredValue13 = (recoveredValue12 + 1);
            short recoveredValue14 = ((com.spire.presentation.packages.sprjuf)(arg2)).spr_u2514__u2328_((int)(recoveredValue13));
            short[] recoveredValue15 = com.spire.presentation.packages.sprtag.spr_u201D_;
            int recoveredValue16 = (64 + recoveredValue1);
            short recoveredValue17 = recoveredValue15[recoveredValue16];
            com.spire.presentation.packages.sprtag.spr_u2523__u2247_((com.spire.presentation.packages.sprjuf)(arg0), (int)(recoveredValue4), (short)(recoveredValue6), (short)(recoveredValue9), (short)(recoveredValue11), (short)(recoveredValue14), (short)(recoveredValue17));
            int recoveredValue18 = (4 * recoveredValue1);
            int recoveredValue19 = (recoveredValue18 + 2);
            int recoveredValue20 = (4 * recoveredValue1);
            int recoveredValue21 = (recoveredValue20 + 2);
            short recoveredValue22 = ((com.spire.presentation.packages.sprjuf)(arg1)).spr_u2514__u2328_((int)(recoveredValue21));
            int recoveredValue23 = (4 * recoveredValue1);
            int recoveredValue24 = (recoveredValue23 + 3);
            short recoveredValue25 = ((com.spire.presentation.packages.sprjuf)(arg1)).spr_u2514__u2328_((int)(recoveredValue24));
            int recoveredValue26 = (4 * recoveredValue1);
            int recoveredValue27 = (recoveredValue26 + 2);
            short recoveredValue28 = ((com.spire.presentation.packages.sprjuf)(arg2)).spr_u2514__u2328_((int)(recoveredValue27));
            int recoveredValue29 = (4 * recoveredValue1);
            int recoveredValue30 = (recoveredValue29 + 3);
            short recoveredValue31 = ((com.spire.presentation.packages.sprjuf)(arg2)).spr_u2514__u2328_((int)(recoveredValue30));
            short[] recoveredValue32 = com.spire.presentation.packages.sprtag.spr_u201D_;
            int recoveredValue33 = (64 + recoveredValue1);
            short recoveredValue34 = recoveredValue32[recoveredValue33];
            int recoveredValue35 = recoveredValue1 + (1);
            int recoveredValue36 = (-1 * recoveredValue34);
            short recoveredValue37 = (short)(recoveredValue36);
            com.spire.presentation.packages.sprtag.spr_u2523__u2247_((com.spire.presentation.packages.sprjuf)(arg0), (int)(recoveredValue19), (short)(recoveredValue22), (short)(recoveredValue25), (short)(recoveredValue28), (short)(recoveredValue31), (short)(recoveredValue37));
            int recoveredValue38 = (int)(recoveredValue35);
            int recoveredValue39 = (int)(recoveredValue35);
            recoveredValue1 = recoveredValue38;
            recoveredValue2 = recoveredValue39;
            continue looprecoveredValue3;
         }
      }
   }


   @Override
   public String toString() {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append("[");
      int i = 0;

      for (int j = i; j < this.spr_u2018_.length; j = ++i) {
         stringbuffer.append(this.spr_u2018_[i]);
         if (i != this.spr_u2018_.length - 1) {
            stringbuffer.append(sprfwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007."));
         }
      }

      stringbuffer.append("]");
      return stringbuffer.toString();
   }

   public byte[] spr_u2512__u2328_/* $VF was: spr┒⌨ */() {
      byte[] abyte1 = new byte[384];
      byte b0 = 1;
      byte[] abyte = abyte1;
      int j = 0;
      this.spr_u25A5__u2247_/* $VF was: spr▥≇ */();

      for (int i = 0; j < 128; j = i) {
         short short1 = this.spr_u2514__u2328_/* $VF was: spr└⌨ */(2 * i);
         short short2 = this.spr_u2514__u2328_/* $VF was: spr└⌨ */(2 * i + 1);
         abyte[3 * i] = (byte)(short1 >> 0);
         abyte[3 * i + 1] = (byte)(short1 >> 8 | short2 << 4);
         int k = 3 * i + 2;
         b0 = (byte)(short2 >> 4);
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public sprjuf(sprhfg sprhfg) {
      short[] ashort = new short[256];
      boolean flag = true;
      this.spr_u2018_ = ashort;
      this.spr_u2031_ = sprhfg;
      this.spr_u2020_ = sprhfg.spr_u25A0__u2247_/* $VF was: spr■≇ */();
      this.spr_u203C_ = sprhfg.spr_u2533__u2247_/* $VF was: spr┳≇ */();
      this.spr_u201D_ = sprhfg.spr_u2020__u2328_/* $VF was: spr†⌨ */();
      this.spr_u2026_ = sprhfg.spr_u322C__u20DD__u2247_/* $VF was: spr㈬⃝≇ */();
   }

   public byte[] spr_u252D__u2247_/* $VF was: spr┭≇ */() {
      byte[] abyte3 = new byte[8];
      byte b1 = 1;
      byte[] abyte = abyte3;
      byte[] abyte2 = new byte[this.spr_u2020_];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      byte b0 = 0;
      this.spr_u25A5__u2247_/* $VF was: spr▥≇ */();
      int i;
      if (this.spr_u2020_ == 128) {
         for (int l = i = 0; l < 32; l = ++i) {
            int j;
            for (int i1 = j = 0; i1 < 8; i1 = j) {
               int i3 = 8 * i;
               int l2 = j;
               b1 = (byte)(((this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i3 + j) << 4) + 1664) / 3329 & 15);
               j++;
               abyte[l2] = b1;
            }

            abyte1[b0 + 0] = (byte)(abyte[0] | abyte[1] << 4);
            abyte1[b0 + 1] = (byte)(abyte[2] | abyte[3] << 4);
            abyte1[b0 + 2] = (byte)(abyte[4] | abyte[5] << 4);
            int l1 = b0 + 3;
            b1 = (byte)(abyte[6] | abyte[7] << 4);
            b0 += 4;
            abyte1[l1] = b1;
         }
      } else {
         if (this.spr_u2020_ != 160) {
            throw new RuntimeException(
               sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0016\u001e*\b\u0005\u001e+\u00014\u00145\u0002#\u0015\u0004\b2\u00145Q/\u0002f\u001f#\u00182\u0019#\u0003f@tIf\u001e4QwGvP"
               )
            );
         }

         for (int j1 = i = 0; j1 < 32; j1 = ++i) {
            int k;
            for (int k1 = k = 0; k1 < 8; k1 = k) {
               int k2 = 8 * i;
               int i2 = k;
               b1 = (byte)(((this.spr_u2514__u2328_/* $VF was: spr└⌨ */(k2 + k) << 5) + 1664) / 3329 & 31);
               k++;
               abyte[i2] = b1;
            }

            abyte1[b0 + 0] = (byte)(abyte[0] >> 0 | abyte[1] << 5);
            abyte1[b0 + 1] = (byte)(abyte[1] >> 3 | abyte[2] << 2 | abyte[3] << 7);
            abyte1[b0 + 2] = (byte)(abyte[3] >> 1 | abyte[4] << 4);
            abyte1[b0 + 3] = (byte)(abyte[4] >> 4 | abyte[5] << 1 | abyte[6] << 6);
            int j2 = b0 + 4;
            b1 = (byte)(abyte[6] >> 2 | abyte[7] << 3);
            b0 += 5;
            abyte1[j2] = b1;
         }
      }

      return abyte1;
   }

   public void spr_u2327__u2328_/* $VF was: spr⌧⌨ */() {
      int i;
      for (int j = i = 0; j < 256; j = i) {
         int k = i;
         short short1 = this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i);
         i++;
         this.spr_u2584__u2328_/* $VF was: spr▄⌨ */(k, sprrdg.spr_u3181__u2247_/* $VF was: sprㆁ≇ */(short1 * 1353));
      }
   }
}
