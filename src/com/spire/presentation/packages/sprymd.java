package com.spire.presentation.packages;


import com.spire.presentation.packages.spregm;
import com.spire.presentation.packages.sprhsh;
import com.spire.presentation.packages.sprko;
import com.spire.presentation.packages.sprzra;
public class sprymd implements sprko {
   private int spr_u2122_;
   public long[] spr_u2021_;
   private int spr_u2022_;
   private static int[] spr_u00AE_ = spr_u2243__u06E9_/* $VF was: spr≃۩ */();
   private byte[] spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   public long[] spr_u201C_;
   private boolean spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private static long[] spr_u203C_ = spr_u2020__u06E9_/* $VF was: spr†۩ */();
   public long[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int spr_u257E_(byte[] arg0, int arg1) {
      int recoveredValue0 = this.spr_u00B6_;
      long recoveredValue1 = (long)(recoveredValue0);
      this.spr_u2328__u06E9_((byte[])(arg0), (int)(arg1), (long)(recoveredValue1));
      ((com.spire.presentation.packages.sprymd)(this)).spr_u2504_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2522__uFEFF__u2014_();
      return (int)(recoveredValue2);
   }

   public sprymd(int i) {
      byte[] abyte1 = new byte[200];
      boolean flag4 = true;
      this.spr_u2020_ = abyte1;
      byte[] abyte = new byte[192];
      boolean flag3 = true;
      this.spr_u2031_ = abyte;
      long[] along2 = new long[5];
      boolean flag2 = true;
      this.spr_u201D_ = along2;
      long[] along1 = new long[25];
      boolean flag1 = true;
      this.spr_u201C_ = along1;
      long[] along = new long[5];
      boolean flag = true;
      this.spr_u2021_ = along;
      this.spr_u2122__u06E9_/* $VF was: spr™۩ */(i);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2122__u06E9_/* $VF was: spr™۩ */(this.spr_u00B6_);
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return this.spr_u2019_ / 8;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2026_[0] = (byte)i;
      this.spr_u2327__u06E9_/* $VF was: spr⌧۩ */(this.spr_u2026_, 0, 8L);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u001a\u0016az")).append(this.spr_u00B6_).toString();
   }

   public sprymd(sprymd sprymd) {
      byte[] abyte1 = new byte[200];
      boolean flag4 = true;
      this.spr_u2020_ = abyte1;
      byte[] abyte = new byte[192];
      boolean flag3 = true;
      this.spr_u2031_ = abyte;
      long[] along2 = new long[5];
      boolean flag2 = true;
      this.spr_u201D_ = along2;
      long[] along1 = new long[25];
      boolean flag1 = true;
      this.spr_u201C_ = along1;
      long[] along = new long[5];
      boolean flag = true;
      this.spr_u2021_ = along;
      System.arraycopy(sprymd.spr_u2020_, 0, this.spr_u2020_, 0, sprymd.spr_u2020_.length);
      System.arraycopy(sprymd.spr_u2031_, 0, this.spr_u2031_, 0, sprymd.spr_u2031_.length);
      this.spr_u2019_ = sprymd.spr_u2019_;
      this.spr_u2022_ = sprymd.spr_u2022_;
      this.spr_u00B6_ = sprymd.spr_u00B6_;
      this.spr_u2018_ = sprymd.spr_u2018_;
      this.spr_u2122_ = sprymd.spr_u2122_;
      this.spr_u00A9_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(sprymd.spr_u00A9_);
      this.spr_u2026_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(sprymd.spr_u2026_);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2327__u06E9_/* $VF was: spr⌧۩ */(abyte, i, j * 8L);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u00B6_ / 8;
   }

   public sprymd() {
      byte[] abyte1 = new byte[200];
      boolean flag4 = true;
      this.spr_u2020_ = abyte1;
      byte[] abyte = new byte[192];
      boolean flag3 = true;
      this.spr_u2031_ = abyte;
      long[] along2 = new long[5];
      boolean flag2 = true;
      this.spr_u201D_ = along2;
      long[] along1 = new long[25];
      boolean flag1 = true;
      this.spr_u201C_ = along1;
      long[] along = new long[5];
      boolean flag = true;
      this.spr_u2021_ = along;
      this.spr_u2122__u06E9_/* $VF was: spr™۩ */(0);
   }

   private void spr_u2122__u06E9_(int arg0) {
      switch (arg0) {
         case 0:
         case 288:

            this.spr_u252D__u06E9_(1024, 576);
            return;
         case 224:
            this.spr_u252D__u06E9_(1152, 448);
            return;
         case 256:
            this.spr_u252D__u06E9_(1088, 512);
            return;
         case 384:
            this.spr_u252D__u06E9_(832, 768);
            return;
         case 512:
            this.spr_u252D__u06E9_(576, 1024);
            return;
         default:
            throw new IllegalArgumentException(spregm.spr_u2156__u201C_("5;#\u001e2<0&?r:'$&w02r8<2r84w`ef{rega~waof{r8 wgf`y"));
      }
   }

   private void spr_u252D__u06E9_(int arg0, int arg1) {
      if (arg0 + arg1 != 1600) {
         throw new IllegalStateException(spregm.spr_u2156__u201C_("%3#7wyw16\"61>&.rvowcabg"));
      } else if (arg0 > 0 && arg0 < 1600 && arg0 % 64 == 0) {
         int var10003 = this.spr_u2019_ = arg0;
         this.spr_u00B6_ = 0;
         sprzra.spr_u21C7__u2021_(this.spr_u2020_, (byte)0);
         sprzra.spr_u21C7__u2021_(this.spr_u2031_, (byte)0);
         this.spr_u2022_ = 0;
         this.spr_u2018_ = false;
         this.spr_u2122_ = 0;
         this.spr_u00B6_ = arg1 / 2;
         byte[] var3 = new byte[var10003 / 8];
         boolean var10005 = true;
         this.spr_u00A9_ = var3;
         byte[] var10001 = new byte[1];
         boolean var4 = true;
         this.spr_u2026_ = var10001;
      } else {
         throw new IllegalStateException(sprhsh.spr_u2156__u201C_("(=72-:%s3256a% ?46"));
      }
   }

   private /* synthetic */ void spr_u2327__u06E9_(byte[] arg0, int arg1, long arg2) {
        if (arg2 % 8L == 0L) {
            this.spr_u2545__u06E9_(arg0, arg1, arg2);
            return;
        }
        long l = arg2;
        this.spr_u2545__u06E9_(arg0, arg1, l - l % 8L);
        byte[] byArray = new byte[]{(byte)(arg0[arg1 + (int)(arg2 / 8L)] >> (int)(8L - arg2 % 8L))};
        this.spr_u2545__u06E9_(byArray, arg1, arg2 % 8L);
    }

   private /* synthetic */ void spr_u2545__u06E9_(byte[] arg0, int arg1, long arg2) {
        if (this.spr_u2022_ % 8 != 0) {
            throw new IllegalStateException(sprhsh.spr_u2156__u201C_((String)" '56,#5s5<a2# .!#s6:5;a<%7a?$=&')s0&$&$}"));
        }
        if (this.spr_u2018_) {
            throw new IllegalStateException(spregm.spr_u2156__u201C_((String)"3#&2?'&w&8r60$=%0w%?;;7w!&'27-;95y"));
        }
        long l = 0L;
        block0: while (true) {
            long l2 = l;
            while (l2 < arg2) {
                if (this.spr_u2022_ == 0 && arg2 >= (long)this.spr_u2019_ && l <= arg2 - (long)this.spr_u2019_) {
                    long l3;
                    long l4 = (arg2 - l) / (long)this.spr_u2019_;
                    long l5 = l3 = 0L;
                    while (l5 < l4) {
                        System.arraycopy(arg0, (int)((long)arg1 + l / 8L + l3 * (long)this.spr_u00A9_.length), this.spr_u00A9_, 0, this.spr_u00A9_.length);
                        sprymd sprymd2 = this;
                        sprymd sprymd3 = this;
                        sprymd3.spr_u257C__u06E9_(sprymd2.spr_u2020_, sprymd2.spr_u00A9_, sprymd3.spr_u00A9_.length);
                        l5 = l3 + 1L;
                    }
                    l2 = l + l4 * (long)this.spr_u2019_;
                    continue;
                }
                int n = (int)(arg2 - l);
                if (n + this.spr_u2022_ > this.spr_u2019_) {
                    sprymd sprymd4 = this;
                    n = sprymd4.spr_u2019_ - sprymd4.spr_u2022_;
                }
                int n2 = n % 8;
                sprymd sprymd5 = this;
                System.arraycopy(arg0, arg1 + (int)(l / 8L), sprymd5.spr_u2031_, this.spr_u2022_ / 8, (n -= n2) / 8);
                sprymd5.spr_u2022_ += n;
                l += (long)n;
                if (sprymd5.spr_u2022_ == this.spr_u2019_) {
                    this.spr_u21AE__u21A1_();
                }
                if (n2 <= 0) continue block0;
                int n3 = (1 << n2) - 1;
                sprymd sprymd6 = this;
                this.spr_u2031_[sprymd6.spr_u2022_ / 8] = (byte)(arg0[arg1 + (int)(l / 8L)] & n3);
                sprymd6.spr_u2022_ += n2;
                l += (long)n2;
                continue block0;
            }
            break;
        }
    }

   private void spr_u257C__u06E9_(byte[] arg0, byte[] arg1, int arg2) {
      this.spr_u2339__u21A1_((byte[])(arg0), (byte[])(arg1), (int)(arg2));
      return;
   }

   private void spr_u21AE__u21A1_() {
      byte[] recoveredValue0 = this.spr_u2020_;
      byte[] recoveredValue1 = this.spr_u2031_;
      int recoveredValue2 = this.spr_u2019_;
      int recoveredValue3 = (recoveredValue2 / 8);
      this.spr_u257C__u06E9_((byte[])(recoveredValue0), (byte[])(recoveredValue1), (int)(recoveredValue3));
      this.spr_u2022_ = 0;
      return;
   }

   private void spr_u2339__u21A1_(byte[] arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            this.spr_u215E__u06E9_((byte[])(arg0));
            return;
         } else {
            byte recoveredValue4 = arg0[recoveredValue1];
            byte recoveredValue5 = arg1[recoveredValue1];
            int recoveredValue6 = (recoveredValue4 ^ recoveredValue5);
            byte recoveredValue7 = (byte)(recoveredValue6);
            int recoveredValue8 = recoveredValue1 + (1);
            arg0[recoveredValue1] = recoveredValue7;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(recoveredValue8);
            recoveredValue1 = recoveredValue9;
            recoveredValue2 = recoveredValue10;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2328__u06E9_(byte[] arg0, int arg1, long arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2018_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         long recoveredValue1 = (arg2 % 8L);
         int recoveredValue2 = (recoveredValue1 > 0L ? 1 : recoveredValue1 == 0L ? 0 : -1);
         if (!(recoveredValue2 == 0)) {
            java.lang.IllegalStateException recoveredValue6 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhsh.spr_u2156__u201C_((java.lang.String)((".&5#4'\r6/45;a=.'a2a>4?5:1?$s.5ak"))))));
            throw recoveredValue6;
         }
         long recoveredValue7 = 0L;
         long recoveredValue8 = (long)(recoveredValue7);
         long recoveredValue9 = (long)(0L);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = (recoveredValue9 > arg2 ? 1 : recoveredValue9 == arg2 ? 0 : -1);
            if (recoveredValue11 >= 0) {
               return;
            } else {
               int recoveredValue12 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
               if (recoveredValue12 != 0) {
                  int recoveredValue13 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                  int recoveredValue14 = recoveredValue13;
                  long recoveredValue15 = (long)(recoveredValue13);
                  long recoveredValue16 = (arg2 - recoveredValue8);
                  int recoveredValue17 = (recoveredValue15 > recoveredValue16 ? 1 : recoveredValue15 == recoveredValue16 ? 0 : -1);
                  if (recoveredValue17 <= 0) {
                     byte[] recoveredValue18 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                     int recoveredValue19 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                     int recoveredValue20 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue21 = (recoveredValue19 - recoveredValue20);
                     int recoveredValue22 = (recoveredValue21 / 8);
                     long recoveredValue23 = (recoveredValue8 / 8L);
                     int recoveredValue24 = (int)(recoveredValue23);
                     int recoveredValue25 = (arg1 + recoveredValue24);
                     int recoveredValue26 = (recoveredValue14 / 8);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue18), (int)(recoveredValue22), (java.lang.Object)(arg0), (int)(recoveredValue25), (int)(recoveredValue26));
                     int recoveredValue27 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue28 = (recoveredValue27 - recoveredValue14);
                     ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue28;
                     long recoveredValue29 = (long)(recoveredValue14);
                     long recoveredValue30 = (recoveredValue8 + recoveredValue29);
                     long recoveredValue31 = recoveredValue30;
                     long recoveredValue32 = (long)(recoveredValue31);
                     long recoveredValue33 = (long)(recoveredValue30);
                     recoveredValue8 = recoveredValue32;
                     recoveredValue9 = recoveredValue33;
                     continue looprecoveredValue10;
                  } else {
                     long recoveredValue34 = (arg2 - recoveredValue8);
                     int recoveredValue35 = (int)(recoveredValue34);
                     int recoveredValue36 = recoveredValue35;
                     byte[] recoveredValue37 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                     int recoveredValue38 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                     int recoveredValue39 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue40 = (recoveredValue38 - recoveredValue39);
                     int recoveredValue41 = (recoveredValue40 / 8);
                     long recoveredValue42 = (recoveredValue8 / 8L);
                     int recoveredValue43 = (int)(recoveredValue42);
                     int recoveredValue44 = (arg1 + recoveredValue43);
                     int recoveredValue45 = (recoveredValue36 / 8);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue37), (int)(recoveredValue41), (java.lang.Object)(arg0), (int)(recoveredValue44), (int)(recoveredValue45));
                     int recoveredValue46 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue47 = (recoveredValue46 - recoveredValue36);
                     ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue47;
                     long recoveredValue48 = (long)(recoveredValue36);
                     long recoveredValue49 = (recoveredValue8 + recoveredValue48);
                     long recoveredValue50 = recoveredValue49;
                     long recoveredValue51 = (long)(recoveredValue50);
                     long recoveredValue52 = (long)(recoveredValue49);
                     recoveredValue8 = recoveredValue51;
                     recoveredValue9 = recoveredValue52;
                     continue looprecoveredValue10;
                  }
               } else {
                  byte[] recoveredValue53 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2020_;
                  this.spr_u215E__u06E9_((byte[])(recoveredValue53));
                  int recoveredValue54 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                  if (recoveredValue54 != 1024) {
                     byte[] recoveredValue55 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2020_;
                     byte[] recoveredValue56 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                     int recoveredValue57 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                     int recoveredValue58 = (recoveredValue57 / 64);
                     this.spr_uFE3C__u06E9_((byte[])(recoveredValue55), (byte[])(recoveredValue56), (int)(recoveredValue58));
                     int recoveredValue59 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                     ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue59;
                     int recoveredValue60 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue61 = recoveredValue60;
                     long recoveredValue62 = (long)(recoveredValue60);
                     long recoveredValue63 = (arg2 - recoveredValue8);
                     int recoveredValue64 = (recoveredValue62 > recoveredValue63 ? 1 : recoveredValue62 == recoveredValue63 ? 0 : -1);
                     if (recoveredValue64 <= 0) {
                        byte[] recoveredValue65 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                        int recoveredValue66 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                        int recoveredValue67 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue68 = (recoveredValue66 - recoveredValue67);
                        int recoveredValue69 = (recoveredValue68 / 8);
                        long recoveredValue70 = (recoveredValue8 / 8L);
                        int recoveredValue71 = (int)(recoveredValue70);
                        int recoveredValue72 = (arg1 + recoveredValue71);
                        int recoveredValue73 = (recoveredValue61 / 8);
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue65), (int)(recoveredValue69), (java.lang.Object)(arg0), (int)(recoveredValue72), (int)(recoveredValue73));
                        int recoveredValue74 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue75 = (recoveredValue74 - recoveredValue61);
                        ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue75;
                        long recoveredValue76 = (long)(recoveredValue61);
                        long recoveredValue77 = (recoveredValue8 + recoveredValue76);
                        long recoveredValue78 = recoveredValue77;
                        long recoveredValue79 = (long)(recoveredValue78);
                        long recoveredValue80 = (long)(recoveredValue77);
                        recoveredValue8 = recoveredValue79;
                        recoveredValue9 = recoveredValue80;
                        continue looprecoveredValue10;
                     } else {
                        long recoveredValue81 = (arg2 - recoveredValue8);
                        int recoveredValue82 = (int)(recoveredValue81);
                        int recoveredValue83 = recoveredValue82;
                        byte[] recoveredValue84 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                        int recoveredValue85 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                        int recoveredValue86 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue87 = (recoveredValue85 - recoveredValue86);
                        int recoveredValue88 = (recoveredValue87 / 8);
                        long recoveredValue89 = (recoveredValue8 / 8L);
                        int recoveredValue90 = (int)(recoveredValue89);
                        int recoveredValue91 = (arg1 + recoveredValue90);
                        int recoveredValue92 = (recoveredValue83 / 8);
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue84), (int)(recoveredValue88), (java.lang.Object)(arg0), (int)(recoveredValue91), (int)(recoveredValue92));
                        int recoveredValue93 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue94 = (recoveredValue93 - recoveredValue83);
                        ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue94;
                        long recoveredValue95 = (long)(recoveredValue83);
                        long recoveredValue96 = (recoveredValue8 + recoveredValue95);
                        long recoveredValue97 = recoveredValue96;
                        long recoveredValue98 = (long)(recoveredValue97);
                        long recoveredValue99 = (long)(recoveredValue96);
                        recoveredValue8 = recoveredValue98;
                        recoveredValue9 = recoveredValue99;
                        continue looprecoveredValue10;
                     }
                  } else {
                     byte[] recoveredValue100 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2020_;
                     byte[] recoveredValue101 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                     this.spr_u203C__u21A1_((byte[])(recoveredValue100), (byte[])(recoveredValue101));
                     ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = 1024;
                     int recoveredValue102 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue103 = recoveredValue102;
                     long recoveredValue104 = (long)(recoveredValue102);
                     long recoveredValue105 = (arg2 - recoveredValue8);
                     int recoveredValue106 = (recoveredValue104 > recoveredValue105 ? 1 : recoveredValue104 == recoveredValue105 ? 0 : -1);
                     if (recoveredValue106 <= 0) {
                        byte[] recoveredValue107 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                        int recoveredValue108 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                        int recoveredValue109 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue110 = (recoveredValue108 - recoveredValue109);
                        int recoveredValue111 = (recoveredValue110 / 8);
                        long recoveredValue112 = (recoveredValue8 / 8L);
                        int recoveredValue113 = (int)(recoveredValue112);
                        int recoveredValue114 = (arg1 + recoveredValue113);
                        int recoveredValue115 = (recoveredValue103 / 8);
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue107), (int)(recoveredValue111), (java.lang.Object)(arg0), (int)(recoveredValue114), (int)(recoveredValue115));
                        int recoveredValue116 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue117 = (recoveredValue116 - recoveredValue103);
                        ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue117;
                        long recoveredValue118 = (long)(recoveredValue103);
                        long recoveredValue119 = (recoveredValue8 + recoveredValue118);
                        long recoveredValue120 = recoveredValue119;
                        long recoveredValue121 = (long)(recoveredValue120);
                        long recoveredValue122 = (long)(recoveredValue119);
                        recoveredValue8 = recoveredValue121;
                        recoveredValue9 = recoveredValue122;
                        continue looprecoveredValue10;
                     } else {
                        long recoveredValue123 = (arg2 - recoveredValue8);
                        int recoveredValue124 = (int)(recoveredValue123);
                        int recoveredValue125 = recoveredValue124;
                        byte[] recoveredValue126 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                        int recoveredValue127 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                        int recoveredValue128 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue129 = (recoveredValue127 - recoveredValue128);
                        int recoveredValue130 = (recoveredValue129 / 8);
                        long recoveredValue131 = (recoveredValue8 / 8L);
                        int recoveredValue132 = (int)(recoveredValue131);
                        int recoveredValue133 = (arg1 + recoveredValue132);
                        int recoveredValue134 = (recoveredValue125 / 8);
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue126), (int)(recoveredValue130), (java.lang.Object)(arg0), (int)(recoveredValue133), (int)(recoveredValue134));
                        int recoveredValue135 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue136 = (recoveredValue135 - recoveredValue125);
                        ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue136;
                        long recoveredValue137 = (long)(recoveredValue125);
                        long recoveredValue138 = (recoveredValue8 + recoveredValue137);
                        long recoveredValue139 = recoveredValue138;
                        long recoveredValue140 = (long)(recoveredValue139);
                        long recoveredValue141 = (long)(recoveredValue138);
                        recoveredValue8 = recoveredValue140;
                        recoveredValue9 = recoveredValue141;
                        continue looprecoveredValue10;
                     }
                  }
               }
            }
         }
      } else {
         this.spr_u215D__u06E9_();
         long recoveredValue142 = (arg2 % 8L);
         int recoveredValue143 = (recoveredValue142 > 0L ? 1 : recoveredValue142 == 0L ? 0 : -1);
         if (!(recoveredValue143 == 0)) {
            java.lang.IllegalStateException recoveredValue147 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhsh.spr_u2156__u201C_((java.lang.String)((".&5#4'\r6/45;a=.'a2a>4?5:1?$s.5ak"))))));
            throw recoveredValue147;
         }
         long recoveredValue148 = 0L;
         long recoveredValue149 = (long)(recoveredValue148);
         long recoveredValue150 = (long)(0L);
         looprecoveredValue151: while (true) {
            int recoveredValue152 = (recoveredValue150 > arg2 ? 1 : recoveredValue150 == arg2 ? 0 : -1);
            if (recoveredValue152 >= 0) {
               return;
            } else {
               int recoveredValue153 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
               if (recoveredValue153 != 0) {
                  int recoveredValue154 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                  int recoveredValue155 = recoveredValue154;
                  long recoveredValue156 = (long)(recoveredValue154);
                  long recoveredValue157 = (arg2 - recoveredValue149);
                  int recoveredValue158 = (recoveredValue156 > recoveredValue157 ? 1 : recoveredValue156 == recoveredValue157 ? 0 : -1);
                  if (recoveredValue158 <= 0) {
                     byte[] recoveredValue159 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                     int recoveredValue160 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                     int recoveredValue161 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue162 = (recoveredValue160 - recoveredValue161);
                     int recoveredValue163 = (recoveredValue162 / 8);
                     long recoveredValue164 = (recoveredValue149 / 8L);
                     int recoveredValue165 = (int)(recoveredValue164);
                     int recoveredValue166 = (arg1 + recoveredValue165);
                     int recoveredValue167 = (recoveredValue155 / 8);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue159), (int)(recoveredValue163), (java.lang.Object)(arg0), (int)(recoveredValue166), (int)(recoveredValue167));
                     int recoveredValue168 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue169 = (recoveredValue168 - recoveredValue155);
                     ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue169;
                     long recoveredValue170 = (long)(recoveredValue155);
                     long recoveredValue171 = (recoveredValue149 + recoveredValue170);
                     long recoveredValue172 = recoveredValue171;
                     long recoveredValue173 = (long)(recoveredValue172);
                     long recoveredValue174 = (long)(recoveredValue171);
                     recoveredValue149 = recoveredValue173;
                     recoveredValue150 = recoveredValue174;
                     continue looprecoveredValue151;
                  } else {
                     long recoveredValue175 = (arg2 - recoveredValue149);
                     int recoveredValue176 = (int)(recoveredValue175);
                     int recoveredValue177 = recoveredValue176;
                     byte[] recoveredValue178 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                     int recoveredValue179 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                     int recoveredValue180 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue181 = (recoveredValue179 - recoveredValue180);
                     int recoveredValue182 = (recoveredValue181 / 8);
                     long recoveredValue183 = (recoveredValue149 / 8L);
                     int recoveredValue184 = (int)(recoveredValue183);
                     int recoveredValue185 = (arg1 + recoveredValue184);
                     int recoveredValue186 = (recoveredValue177 / 8);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue178), (int)(recoveredValue182), (java.lang.Object)(arg0), (int)(recoveredValue185), (int)(recoveredValue186));
                     int recoveredValue187 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue188 = (recoveredValue187 - recoveredValue177);
                     ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue188;
                     long recoveredValue189 = (long)(recoveredValue177);
                     long recoveredValue190 = (recoveredValue149 + recoveredValue189);
                     long recoveredValue191 = recoveredValue190;
                     long recoveredValue192 = (long)(recoveredValue191);
                     long recoveredValue193 = (long)(recoveredValue190);
                     recoveredValue149 = recoveredValue192;
                     recoveredValue150 = recoveredValue193;
                     continue looprecoveredValue151;
                  }
               } else {
                  byte[] recoveredValue194 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2020_;
                  this.spr_u215E__u06E9_((byte[])(recoveredValue194));
                  int recoveredValue195 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                  if (recoveredValue195 != 1024) {
                     byte[] recoveredValue196 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2020_;
                     byte[] recoveredValue197 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                     int recoveredValue198 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                     int recoveredValue199 = (recoveredValue198 / 64);
                     this.spr_uFE3C__u06E9_((byte[])(recoveredValue196), (byte[])(recoveredValue197), (int)(recoveredValue199));
                     int recoveredValue200 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                     ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue200;
                     int recoveredValue201 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue202 = recoveredValue201;
                     long recoveredValue203 = (long)(recoveredValue201);
                     long recoveredValue204 = (arg2 - recoveredValue149);
                     int recoveredValue205 = (recoveredValue203 > recoveredValue204 ? 1 : recoveredValue203 == recoveredValue204 ? 0 : -1);
                     if (recoveredValue205 <= 0) {
                        byte[] recoveredValue206 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                        int recoveredValue207 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                        int recoveredValue208 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue209 = (recoveredValue207 - recoveredValue208);
                        int recoveredValue210 = (recoveredValue209 / 8);
                        long recoveredValue211 = (recoveredValue149 / 8L);
                        int recoveredValue212 = (int)(recoveredValue211);
                        int recoveredValue213 = (arg1 + recoveredValue212);
                        int recoveredValue214 = (recoveredValue202 / 8);
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue206), (int)(recoveredValue210), (java.lang.Object)(arg0), (int)(recoveredValue213), (int)(recoveredValue214));
                        int recoveredValue215 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue216 = (recoveredValue215 - recoveredValue202);
                        ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue216;
                        long recoveredValue217 = (long)(recoveredValue202);
                        long recoveredValue218 = (recoveredValue149 + recoveredValue217);
                        long recoveredValue219 = recoveredValue218;
                        long recoveredValue220 = (long)(recoveredValue219);
                        long recoveredValue221 = (long)(recoveredValue218);
                        recoveredValue149 = recoveredValue220;
                        recoveredValue150 = recoveredValue221;
                        continue looprecoveredValue151;
                     } else {
                        long recoveredValue222 = (arg2 - recoveredValue149);
                        int recoveredValue223 = (int)(recoveredValue222);
                        int recoveredValue224 = recoveredValue223;
                        byte[] recoveredValue225 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                        int recoveredValue226 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                        int recoveredValue227 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue228 = (recoveredValue226 - recoveredValue227);
                        int recoveredValue229 = (recoveredValue228 / 8);
                        long recoveredValue230 = (recoveredValue149 / 8L);
                        int recoveredValue231 = (int)(recoveredValue230);
                        int recoveredValue232 = (arg1 + recoveredValue231);
                        int recoveredValue233 = (recoveredValue224 / 8);
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue225), (int)(recoveredValue229), (java.lang.Object)(arg0), (int)(recoveredValue232), (int)(recoveredValue233));
                        int recoveredValue234 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue235 = (recoveredValue234 - recoveredValue224);
                        ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue235;
                        long recoveredValue236 = (long)(recoveredValue224);
                        long recoveredValue237 = (recoveredValue149 + recoveredValue236);
                        long recoveredValue238 = recoveredValue237;
                        long recoveredValue239 = (long)(recoveredValue238);
                        long recoveredValue240 = (long)(recoveredValue237);
                        recoveredValue149 = recoveredValue239;
                        recoveredValue150 = recoveredValue240;
                        continue looprecoveredValue151;
                     }
                  } else {
                     byte[] recoveredValue241 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2020_;
                     byte[] recoveredValue242 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                     this.spr_u203C__u21A1_((byte[])(recoveredValue241), (byte[])(recoveredValue242));
                     ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = 1024;
                     int recoveredValue243 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                     int recoveredValue244 = recoveredValue243;
                     long recoveredValue245 = (long)(recoveredValue243);
                     long recoveredValue246 = (arg2 - recoveredValue149);
                     int recoveredValue247 = (recoveredValue245 > recoveredValue246 ? 1 : recoveredValue245 == recoveredValue246 ? 0 : -1);
                     if (recoveredValue247 <= 0) {
                        byte[] recoveredValue248 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                        int recoveredValue249 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                        int recoveredValue250 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue251 = (recoveredValue249 - recoveredValue250);
                        int recoveredValue252 = (recoveredValue251 / 8);
                        long recoveredValue253 = (recoveredValue149 / 8L);
                        int recoveredValue254 = (int)(recoveredValue253);
                        int recoveredValue255 = (arg1 + recoveredValue254);
                        int recoveredValue256 = (recoveredValue244 / 8);
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue248), (int)(recoveredValue252), (java.lang.Object)(arg0), (int)(recoveredValue255), (int)(recoveredValue256));
                        int recoveredValue257 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue258 = (recoveredValue257 - recoveredValue244);
                        ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue258;
                        long recoveredValue259 = (long)(recoveredValue244);
                        long recoveredValue260 = (recoveredValue149 + recoveredValue259);
                        long recoveredValue261 = recoveredValue260;
                        long recoveredValue262 = (long)(recoveredValue261);
                        long recoveredValue263 = (long)(recoveredValue260);
                        recoveredValue149 = recoveredValue262;
                        recoveredValue150 = recoveredValue263;
                        continue looprecoveredValue151;
                     } else {
                        long recoveredValue264 = (arg2 - recoveredValue149);
                        int recoveredValue265 = (int)(recoveredValue264);
                        int recoveredValue266 = recoveredValue265;
                        byte[] recoveredValue267 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
                        int recoveredValue268 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
                        int recoveredValue269 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue270 = (recoveredValue268 - recoveredValue269);
                        int recoveredValue271 = (recoveredValue270 / 8);
                        long recoveredValue272 = (recoveredValue149 / 8L);
                        int recoveredValue273 = (int)(recoveredValue272);
                        int recoveredValue274 = (arg1 + recoveredValue273);
                        int recoveredValue275 = (recoveredValue266 / 8);
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue267), (int)(recoveredValue271), (java.lang.Object)(arg0), (int)(recoveredValue274), (int)(recoveredValue275));
                        int recoveredValue276 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_;
                        int recoveredValue277 = (recoveredValue276 - recoveredValue266);
                        ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue277;
                        long recoveredValue278 = (long)(recoveredValue266);
                        long recoveredValue279 = (recoveredValue149 + recoveredValue278);
                        long recoveredValue280 = recoveredValue279;
                        long recoveredValue281 = (long)(recoveredValue280);
                        long recoveredValue282 = (long)(recoveredValue279);
                        recoveredValue149 = recoveredValue281;
                        recoveredValue150 = recoveredValue282;
                        continue looprecoveredValue151;
                     }
                  }
               }
            }
         }
      }
   }

   private static int[] spr_u2243__u06E9_() {
      int[] recoveredValue0 = new int[25];
      int[] recoveredValue1 = recoveredValue0;
      recoveredValue1[0] = 0;
      int recoveredValue2 = 1;
      int recoveredValue3 = 0;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(recoveredValue3);
      int recoveredValue7 = (int)(recoveredValue4);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= 24) {
            return (int[])(recoveredValue1);
         } else {
            int recoveredValue10 = (recoveredValue5 % 5);
            int recoveredValue11 = (recoveredValue6 % 5);
            int recoveredValue12 = (5 * recoveredValue11);
            int recoveredValue13 = (recoveredValue10 + recoveredValue12);
            int recoveredValue14 = (recoveredValue7 + 1);
            int recoveredValue15 = (recoveredValue7 + 2);
            int recoveredValue16 = (recoveredValue14 * recoveredValue15);
            int recoveredValue17 = (recoveredValue16 / 2);
            int recoveredValue18 = (recoveredValue17 % 64);
            recoveredValue1[recoveredValue13] = recoveredValue18;
            int recoveredValue19 = (0 * recoveredValue5);
            int recoveredValue20 = (1 * recoveredValue6);
            int recoveredValue21 = (recoveredValue19 + recoveredValue20);
            int recoveredValue22 = (recoveredValue21 % 5);
            int recoveredValue23 = recoveredValue22;
            int recoveredValue24 = (2 * recoveredValue5);
            int recoveredValue25 = (3 * recoveredValue6);
            int recoveredValue26 = (recoveredValue24 + recoveredValue25);
            int recoveredValue27 = (recoveredValue26 % 5);
            int recoveredValue28 = recoveredValue27;
            int recoveredValue29 = recoveredValue7 + (1);
            int recoveredValue30 = recoveredValue23;
            int recoveredValue31 = recoveredValue28;
            int recoveredValue32 = (int)(recoveredValue30);
            int recoveredValue33 = (int)(recoveredValue31);
            int recoveredValue34 = (int)(recoveredValue29);
            int recoveredValue35 = (int)(recoveredValue29);
            recoveredValue5 = recoveredValue32;
            recoveredValue6 = recoveredValue33;
            recoveredValue7 = recoveredValue34;
            recoveredValue8 = recoveredValue35;
            continue looprecoveredValue9;
         }
      }
   }

   private static long[] spr_u2020__u06E9_() {
      long[] recoveredValue0 = new long[24];
      long[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[1];
      byte[] recoveredValue3 = recoveredValue2;
      recoveredValue2[0] = (byte)(1);
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= 24) {
            return (long[])(recoveredValue1);
         } else {
            recoveredValue1[recoveredValue5] = 0L;
            int recoveredValue8 = 0;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(0);
            looprecoveredValue11: while (true) {
               if (recoveredValue10 >= 7) {
                  int recoveredValue12 = recoveredValue5 + (1);
                  int recoveredValue13 = (int)(recoveredValue12);
                  int recoveredValue14 = (int)(recoveredValue12);
                  recoveredValue5 = recoveredValue13;
                  recoveredValue6 = recoveredValue14;
                  continue looprecoveredValue7;
               } else {
                  int recoveredValue15 = (1 << recoveredValue9);
                  int recoveredValue16 = (recoveredValue15 - 1);
                  int recoveredValue17 = recoveredValue16;
                  boolean recoveredValue18 = com.spire.presentation.packages.sprymd.spr_u2159__u06E9_((byte[])(recoveredValue3));
                  if ((recoveredValue18 ? 1 : 0) == 0) {
                     int recoveredValue19 = recoveredValue9 + (1);
                     int recoveredValue20 = (int)(recoveredValue19);
                     int recoveredValue21 = (int)(recoveredValue19);
                     recoveredValue9 = recoveredValue20;
                     recoveredValue10 = recoveredValue21;
                     continue looprecoveredValue11;
                  } else {
                     long recoveredValue22 = recoveredValue1[recoveredValue5];
                     long recoveredValue23 = (1L << recoveredValue17);
                     long recoveredValue24 = (recoveredValue22 ^ recoveredValue23);
                     recoveredValue1[recoveredValue5] = recoveredValue24;
                     int recoveredValue25 = recoveredValue9 + (1);
                     int recoveredValue26 = (int)(recoveredValue25);
                     int recoveredValue27 = (int)(recoveredValue25);
                     recoveredValue9 = recoveredValue26;
                     recoveredValue10 = recoveredValue27;
                     continue looprecoveredValue11;
                  }
               }
            }
         }
      }
   }

   private void spr_u215E__u06E9_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 / 8);
      long[] recoveredValue2 = new long[recoveredValue1];
      long[] recoveredValue3 = recoveredValue2;
      this.spr_uFE34__u21A1_((long[])(recoveredValue3), (byte[])(arg0));
      this.spr_u224C__u21A1_((long[])(recoveredValue3));
      this.spr_u21A1__u06E9_((byte[])(arg0), (long[])(recoveredValue3));
      return;
   }

   private static boolean spr_u2159__u06E9_(byte[] arg0) {
      byte recoveredValue0 = arg0[0];
      int recoveredValue1 = (recoveredValue0 & 1);
      if (recoveredValue1 == 0) {
         int recoveredValue2 = 0;
         byte recoveredValue3 = arg0[0];
         int recoveredValue4 = (recoveredValue3 & 128);
         if (recoveredValue4 == 0) {
            byte recoveredValue5 = arg0[0];
            int recoveredValue6 = (recoveredValue5 << 1);
            byte recoveredValue7 = (byte)(recoveredValue6);
            arg0[0] = recoveredValue7;
            return ((recoveredValue2 & 1) != 0);
         } else {
            byte recoveredValue8 = arg0[0];
            int recoveredValue9 = (recoveredValue8 << 1);
            int recoveredValue10 = (recoveredValue9 ^ 113);
            byte recoveredValue11 = (byte)(recoveredValue10);
            arg0[0] = recoveredValue11;
            return ((recoveredValue2 & 1) != 0);
         }
      } else {
         int recoveredValue12 = 1;
         byte recoveredValue13 = arg0[0];
         int recoveredValue14 = (recoveredValue13 & 128);
         if (recoveredValue14 == 0) {
            byte recoveredValue15 = arg0[0];
            int recoveredValue16 = (recoveredValue15 << 1);
            byte recoveredValue17 = (byte)(recoveredValue16);
            arg0[0] = recoveredValue17;
            return ((recoveredValue12 & 1) != 0);
         } else {
            byte recoveredValue18 = arg0[0];
            int recoveredValue19 = (recoveredValue18 << 1);
            int recoveredValue20 = (recoveredValue19 ^ 113);
            byte recoveredValue21 = (byte)(recoveredValue20);
            arg0[0] = recoveredValue21;
            return ((recoveredValue12 & 1) != 0);
         }
      }
   }

   private void spr_u215D__u06E9_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2022_;
      int recoveredValue1 = (recoveredValue0 + 1);
      int recoveredValue2 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
      if (recoveredValue1 != recoveredValue2) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2022_;
         int recoveredValue4 = (recoveredValue3 + 7);
         int recoveredValue5 = (recoveredValue4 / 8);
         int recoveredValue6 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
         int recoveredValue7 = (recoveredValue6 / 8);
         int recoveredValue8 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2022_;
         int recoveredValue9 = (recoveredValue8 + 7);
         int recoveredValue10 = (recoveredValue9 / 8);
         int recoveredValue11 = (recoveredValue7 - recoveredValue10);
         this.spr_u2018__u06E9_((int)(recoveredValue5), (int)(recoveredValue11));
         byte[] recoveredValue12 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
         int recoveredValue13 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2022_;
         int recoveredValue14 = (recoveredValue13 / 8);
         byte recoveredValue15 = recoveredValue12[recoveredValue14];
         int recoveredValue16 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2022_;
         int recoveredValue17 = (recoveredValue16 % 8);
         int recoveredValue18 = (1 << recoveredValue17);
         int recoveredValue19 = (recoveredValue15 | recoveredValue18);
         byte recoveredValue20 = (byte)(recoveredValue19);
         recoveredValue12[recoveredValue14] = recoveredValue20;
         byte[] recoveredValue21 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
         int recoveredValue22 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
         int recoveredValue23 = (recoveredValue22 - 1);
         int recoveredValue24 = (recoveredValue23 / 8);
         byte recoveredValue25 = recoveredValue21[recoveredValue24];
         int recoveredValue26 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
         int recoveredValue27 = (recoveredValue26 - 1);
         int recoveredValue28 = (recoveredValue27 % 8);
         int recoveredValue29 = (1 << recoveredValue28);
         int recoveredValue30 = (recoveredValue25 | recoveredValue29);
         byte recoveredValue31 = (byte)(recoveredValue30);
         recoveredValue21[recoveredValue24] = recoveredValue31;
         this.spr_u21AE__u21A1_();
         int recoveredValue32 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
         if (recoveredValue32 != 1024) {
            byte[] recoveredValue33 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2020_;
            byte[] recoveredValue34 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
            int recoveredValue35 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
            int recoveredValue36 = (recoveredValue35 / 64);
            this.spr_uFE3C__u06E9_((byte[])(recoveredValue33), (byte[])(recoveredValue34), (int)(recoveredValue36));
            int recoveredValue37 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
            ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue37;
            ((com.spire.presentation.packages.sprymd)(this)).spr_u2018_ = ((1 & 1) != 0);
            return;
         } else {
            byte[] recoveredValue38 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2020_;
            byte[] recoveredValue39 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
            this.spr_u203C__u21A1_((byte[])(recoveredValue38), (byte[])(recoveredValue39));
            ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = 1024;
            ((com.spire.presentation.packages.sprymd)(this)).spr_u2018_ = ((1 & 1) != 0);
            return;
         }
      } else {
         byte[] recoveredValue40 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
         int recoveredValue41 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2022_;
         int recoveredValue42 = (recoveredValue41 / 8);
         byte recoveredValue43 = recoveredValue40[recoveredValue42];
         int recoveredValue44 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2022_;
         int recoveredValue45 = (recoveredValue44 % 8);
         int recoveredValue46 = (1 << recoveredValue45);
         int recoveredValue47 = (recoveredValue43 | recoveredValue46);
         byte recoveredValue48 = (byte)(recoveredValue47);
         recoveredValue40[recoveredValue42] = recoveredValue48;
         this.spr_u21AE__u21A1_();
         int recoveredValue49 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
         int recoveredValue50 = (recoveredValue49 / 8);
         this.spr_u2018__u06E9_((int)(0), (int)(recoveredValue50));
         byte[] recoveredValue51 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
         int recoveredValue52 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
         int recoveredValue53 = (recoveredValue52 - 1);
         int recoveredValue54 = (recoveredValue53 / 8);
         byte recoveredValue55 = recoveredValue51[recoveredValue54];
         int recoveredValue56 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
         int recoveredValue57 = (recoveredValue56 - 1);
         int recoveredValue58 = (recoveredValue57 % 8);
         int recoveredValue59 = (1 << recoveredValue58);
         int recoveredValue60 = (recoveredValue55 | recoveredValue59);
         byte recoveredValue61 = (byte)(recoveredValue60);
         recoveredValue51[recoveredValue54] = recoveredValue61;
         this.spr_u21AE__u21A1_();
         int recoveredValue62 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
         if (recoveredValue62 != 1024) {
            byte[] recoveredValue63 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2020_;
            byte[] recoveredValue64 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
            int recoveredValue65 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
            int recoveredValue66 = (recoveredValue65 / 64);
            this.spr_uFE3C__u06E9_((byte[])(recoveredValue63), (byte[])(recoveredValue64), (int)(recoveredValue66));
            int recoveredValue67 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2019_;
            ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = recoveredValue67;
            ((com.spire.presentation.packages.sprymd)(this)).spr_u2018_ = ((1 & 1) != 0);
            return;
         } else {
            byte[] recoveredValue68 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2020_;
            byte[] recoveredValue69 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
            this.spr_u203C__u21A1_((byte[])(recoveredValue68), (byte[])(recoveredValue69));
            ((com.spire.presentation.packages.sprymd)(this)).spr_u2122_ = 1024;
            ((com.spire.presentation.packages.sprymd)(this)).spr_u2018_ = ((1 & 1) != 0);
            return;
         }
      }
   }

   private void spr_u203C__u21A1_(byte[] arg0, byte[] arg1) {
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(arg1), (int)(0), (int)(128));
      return;
   }

   private void spr_uFE3C__u06E9_(byte[] arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = (arg2 * 8);
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(arg1), (int)(0), (int)(recoveredValue0));
      return;
   }

   private void spr_u2018__u06E9_(int arg0, int arg1) {
      int recoveredValue0 = arg0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(arg0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = (arg0 + arg1);
         if (recoveredValue2 == recoveredValue4) {
            return;
         } else {
            byte[] recoveredValue5 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2031_;
            int recoveredValue6 = recoveredValue1 + (1);
            recoveredValue5[recoveredValue1] = (byte)(0);
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(recoveredValue6);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_uFE34__u21A1_(long[] arg0, byte[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 25) {
            return;
         } else {
            arg0[recoveredValue1] = 0L;
            int recoveredValue4 = (recoveredValue1 * 8);
            int recoveredValue5 = recoveredValue4;
            int recoveredValue6 = 0;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(0);
            looprecoveredValue9: while (true) {
               if (recoveredValue8 >= 8) {
                  int recoveredValue10 = recoveredValue1 + (1);
                  int recoveredValue11 = (int)(recoveredValue10);
                  int recoveredValue12 = (int)(recoveredValue10);
                  recoveredValue1 = recoveredValue11;
                  recoveredValue2 = recoveredValue12;
                  continue looprecoveredValue3;
               } else {
                  long recoveredValue13 = arg0[recoveredValue1];
                  int recoveredValue14 = (recoveredValue5 + recoveredValue7);
                  byte recoveredValue15 = arg1[recoveredValue14];
                  long recoveredValue16 = (long)(recoveredValue15);
                  long recoveredValue17 = (recoveredValue16 & 255L);
                  int recoveredValue18 = (8 * recoveredValue7);
                  long recoveredValue19 = (recoveredValue17 << recoveredValue18);
                  long recoveredValue20 = (recoveredValue13 | recoveredValue19);
                  int recoveredValue21 = recoveredValue7 + (1);
                  arg0[recoveredValue1] = recoveredValue20;
                  int recoveredValue22 = (int)(recoveredValue21);
                  int recoveredValue23 = (int)(recoveredValue21);
                  recoveredValue7 = recoveredValue22;
                  recoveredValue8 = recoveredValue23;
                  continue looprecoveredValue9;
               }
            }
         }
      }
   }

   private void spr_u21A1__u06E9_(byte[] arg0, long[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 25) {
            return;
         } else {
            int recoveredValue4 = (recoveredValue1 * 8);
            int recoveredValue5 = recoveredValue4;
            int recoveredValue6 = 0;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(0);
            looprecoveredValue9: while (true) {
               if (recoveredValue8 >= 8) {
                  int recoveredValue10 = recoveredValue1 + (1);
                  int recoveredValue11 = (int)(recoveredValue10);
                  int recoveredValue12 = (int)(recoveredValue10);
                  recoveredValue1 = recoveredValue11;
                  recoveredValue2 = recoveredValue12;
                  continue looprecoveredValue3;
               } else {
                  int recoveredValue13 = (recoveredValue5 + recoveredValue7);
                  long recoveredValue14 = arg1[recoveredValue1];
                  int recoveredValue15 = (8 * recoveredValue7);
                  long recoveredValue16 = (recoveredValue14 >>> recoveredValue15);
                  long recoveredValue17 = (recoveredValue16 & 255L);
                  int recoveredValue18 = (int)(recoveredValue17);
                  byte recoveredValue19 = (byte)(recoveredValue18);
                  int recoveredValue20 = recoveredValue7 + (1);
                  arg0[recoveredValue13] = recoveredValue19;
                  int recoveredValue21 = (int)(recoveredValue20);
                  int recoveredValue22 = (int)(recoveredValue20);
                  recoveredValue7 = recoveredValue21;
                  recoveredValue8 = recoveredValue22;
                  continue looprecoveredValue9;
               }
            }
         }
      }
   }

   private void spr_u224C__u21A1_(long[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 24) {
            return;
         } else {
            this.spr_u00AE__u21A1_((long[])(arg0));
            this.spr_u2546__u06E9_((long[])(arg0));
            int recoveredValue4 = recoveredValue1 + (1);
            this.spr_u2444__u06E9_((long[])(arg0));
            this.spr_u224B__u06E9_((long[])(arg0));
            this.spr_u2522__u06E9_((long[])(arg0), (int)(recoveredValue1));
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(recoveredValue4);
            recoveredValue1 = recoveredValue5;
            recoveredValue2 = recoveredValue6;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2522__u06E9_(long[] arg0, int arg1) {
      long recoveredValue0 = arg0[0];
      long[] recoveredValue1 = com.spire.presentation.packages.sprymd.spr_u203C_;
      long recoveredValue2 = recoveredValue1[arg1];
      long recoveredValue3 = (recoveredValue0 ^ recoveredValue2);
      arg0[0] = recoveredValue3;
      return;
   }

   private void spr_u2546__u06E9_(long[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 5) {
            return;
         } else {
            int recoveredValue4 = 0;
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(0);
            looprecoveredValue7: while (true) {
               if (recoveredValue6 >= 5) {
                  int recoveredValue8 = recoveredValue1 + (1);
                  int recoveredValue9 = (int)(recoveredValue8);
                  int recoveredValue10 = (int)(recoveredValue8);
                  recoveredValue1 = recoveredValue9;
                  recoveredValue2 = recoveredValue10;
                  continue looprecoveredValue3;
               } else {
                  int recoveredValue11 = (5 * recoveredValue5);
                  int recoveredValue12 = (recoveredValue1 + recoveredValue11);
                  int recoveredValue13 = recoveredValue12;
                  int[] recoveredValue14 = com.spire.presentation.packages.sprymd.spr_u00AE_;
                  int recoveredValue15 = recoveredValue14[recoveredValue13];
                  if (recoveredValue15 == 0) {
                     long recoveredValue16 = arg0[recoveredValue13];
                     arg0[recoveredValue13] = recoveredValue16;
                     int recoveredValue17 = recoveredValue5 + (1);
                     int recoveredValue18 = (int)(recoveredValue17);
                     int recoveredValue19 = (int)(recoveredValue17);
                     recoveredValue5 = recoveredValue18;
                     recoveredValue6 = recoveredValue19;
                     continue looprecoveredValue7;
                  } else {
                     long recoveredValue20 = arg0[recoveredValue13];
                     int[] recoveredValue21 = com.spire.presentation.packages.sprymd.spr_u00AE_;
                     int recoveredValue22 = recoveredValue21[recoveredValue13];
                     long recoveredValue23 = (recoveredValue20 << recoveredValue22);
                     long recoveredValue24 = arg0[recoveredValue13];
                     int[] recoveredValue25 = com.spire.presentation.packages.sprymd.spr_u00AE_;
                     int recoveredValue26 = recoveredValue25[recoveredValue13];
                     int recoveredValue27 = (64 - recoveredValue26);
                     long recoveredValue28 = (recoveredValue24 >>> recoveredValue27);
                     long recoveredValue29 = (recoveredValue23 ^ recoveredValue28);
                     arg0[recoveredValue13] = recoveredValue29;
                     int recoveredValue30 = recoveredValue5 + (1);
                     int recoveredValue31 = (int)(recoveredValue30);
                     int recoveredValue32 = (int)(recoveredValue30);
                     recoveredValue5 = recoveredValue31;
                     recoveredValue6 = recoveredValue32;
                     continue looprecoveredValue7;
                  }
               }
            }
         }
      }
   }

   private void spr_u2444__u06E9_(long[] arg0) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.sprymd)(this)).spr_u201C_;
      long[] recoveredValue1 = ((com.spire.presentation.packages.sprymd)(this)).spr_u201C_;
      int recoveredValue2 = recoveredValue1.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue0), (int)(0), (int)(recoveredValue2));
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= 5) {
            return;
         } else {
            int recoveredValue7 = 0;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 >= 5) {
                  int recoveredValue11 = recoveredValue4 + (1);
                  int recoveredValue12 = (int)(recoveredValue11);
                  int recoveredValue13 = (int)(recoveredValue11);
                  recoveredValue4 = recoveredValue12;
                  recoveredValue5 = recoveredValue13;
                  continue looprecoveredValue6;
               } else {
                  int recoveredValue14 = (2 * recoveredValue4);
                  int recoveredValue15 = (3 * recoveredValue8);
                  int recoveredValue16 = (recoveredValue14 + recoveredValue15);
                  int recoveredValue17 = (recoveredValue16 % 5);
                  int recoveredValue18 = (5 * recoveredValue17);
                  int recoveredValue19 = (recoveredValue8 + recoveredValue18);
                  long[] recoveredValue20 = ((com.spire.presentation.packages.sprymd)(this)).spr_u201C_;
                  int recoveredValue21 = (5 * recoveredValue8);
                  int recoveredValue22 = (recoveredValue4 + recoveredValue21);
                  long recoveredValue23 = recoveredValue20[recoveredValue22];
                  int recoveredValue24 = recoveredValue8 + (1);
                  arg0[recoveredValue19] = recoveredValue23;
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue8 = recoveredValue25;
                  recoveredValue9 = recoveredValue26;
                  continue looprecoveredValue10;
               }
            }
         }
      }
   }

   private void spr_u224B__u06E9_(long[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 5) {
            return;
         } else {
            int recoveredValue4 = 0;
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(0);
            looprecoveredValue7: while (true) {
               if (recoveredValue6 >= 5) {
                  int recoveredValue8 = 0;
                  int recoveredValue9 = (int)(recoveredValue8);
                  int recoveredValue10 = (int)(0);
                  looprecoveredValue11: while (true) {
                     if (recoveredValue10 >= 5) {
                        int recoveredValue12 = recoveredValue1 + (1);
                        int recoveredValue13 = (int)(recoveredValue12);
                        int recoveredValue14 = (int)(recoveredValue12);
                        recoveredValue1 = recoveredValue13;
                        recoveredValue2 = recoveredValue14;
                        continue looprecoveredValue3;
                     } else {
                        int recoveredValue15 = (5 * recoveredValue1);
                        int recoveredValue16 = (recoveredValue9 + recoveredValue15);
                        long[] recoveredValue17 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2021_;
                        long recoveredValue18 = recoveredValue17[recoveredValue9];
                        int recoveredValue19 = recoveredValue9 + (1);
                        arg0[recoveredValue16] = recoveredValue18;
                        int recoveredValue20 = (int)(recoveredValue19);
                        int recoveredValue21 = (int)(recoveredValue19);
                        recoveredValue9 = recoveredValue20;
                        recoveredValue10 = recoveredValue21;
                        continue looprecoveredValue11;
                     }
                  }
               } else {
                  long[] recoveredValue22 = ((com.spire.presentation.packages.sprymd)(this)).spr_u2021_;
                  int recoveredValue23 = (5 * recoveredValue1);
                  int recoveredValue24 = (recoveredValue5 + recoveredValue23);
                  long recoveredValue25 = arg0[recoveredValue24];
                  int recoveredValue26 = (recoveredValue5 + 1);
                  int recoveredValue27 = (recoveredValue26 % 5);
                  int recoveredValue28 = (5 * recoveredValue1);
                  int recoveredValue29 = (recoveredValue27 + recoveredValue28);
                  long recoveredValue30 = arg0[recoveredValue29];
                  long recoveredValue31 = (recoveredValue30 ^ -1L);
                  int recoveredValue32 = (recoveredValue5 + 2);
                  int recoveredValue33 = (recoveredValue32 % 5);
                  int recoveredValue34 = (5 * recoveredValue1);
                  int recoveredValue35 = (recoveredValue33 + recoveredValue34);
                  long recoveredValue36 = arg0[recoveredValue35];
                  long recoveredValue37 = (recoveredValue31 & recoveredValue36);
                  long recoveredValue38 = (recoveredValue25 ^ recoveredValue37);
                  int recoveredValue39 = recoveredValue5 + (1);
                  recoveredValue22[recoveredValue5] = recoveredValue38;
                  int recoveredValue40 = (int)(recoveredValue39);
                  int recoveredValue41 = (int)(recoveredValue39);
                  recoveredValue5 = recoveredValue40;
                  recoveredValue6 = recoveredValue41;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }

   private void spr_u00AE__u21A1_(long[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 5) {
            int recoveredValue4 = 0;
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(0);
            looprecoveredValue7: while (true) {
               if (recoveredValue6 >= 5) {
                  return;
               } else {
                  long[] recoveredValue8 = ((com.spire.presentation.packages.sprymd)(this)).spr_u201D_;
                  int recoveredValue9 = (recoveredValue5 + 1);
                  int recoveredValue10 = (recoveredValue9 % 5);
                  long recoveredValue11 = recoveredValue8[recoveredValue10];
                  long recoveredValue12 = (recoveredValue11 << 1);
                  long[] recoveredValue13 = ((com.spire.presentation.packages.sprymd)(this)).spr_u201D_;
                  int recoveredValue14 = (recoveredValue5 + 1);
                  int recoveredValue15 = (recoveredValue14 % 5);
                  long recoveredValue16 = recoveredValue13[recoveredValue15];
                  long recoveredValue17 = (recoveredValue16 >>> 63);
                  long recoveredValue18 = (recoveredValue12 ^ recoveredValue17);
                  long[] recoveredValue19 = ((com.spire.presentation.packages.sprymd)(this)).spr_u201D_;
                  int recoveredValue20 = (recoveredValue5 + 4);
                  int recoveredValue21 = (recoveredValue20 % 5);
                  long recoveredValue22 = recoveredValue19[recoveredValue21];
                  long recoveredValue23 = (recoveredValue18 ^ recoveredValue22);
                  long recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = 0;
                  int recoveredValue26 = (int)(recoveredValue25);
                  int recoveredValue27 = (int)(0);
                  looprecoveredValue28: while (true) {
                     if (recoveredValue27 >= 5) {
                        int recoveredValue29 = recoveredValue5 + (1);
                        int recoveredValue30 = (int)(recoveredValue29);
                        int recoveredValue31 = (int)(recoveredValue29);
                        recoveredValue5 = recoveredValue30;
                        recoveredValue6 = recoveredValue31;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue32 = (5 * recoveredValue26);
                        int recoveredValue33 = (recoveredValue5 + recoveredValue32);
                        long recoveredValue34 = arg0[recoveredValue33];
                        long recoveredValue35 = (recoveredValue34 ^ recoveredValue24);
                        int recoveredValue36 = recoveredValue26 + (1);
                        arg0[recoveredValue33] = recoveredValue35;
                        int recoveredValue37 = (int)(recoveredValue36);
                        int recoveredValue38 = (int)(recoveredValue36);
                        recoveredValue26 = recoveredValue37;
                        recoveredValue27 = recoveredValue38;
                        continue looprecoveredValue28;
                     }
                  }
               }
            }
         } else {
            long[] recoveredValue39 = ((com.spire.presentation.packages.sprymd)(this)).spr_u201D_;
            recoveredValue39[recoveredValue1] = 0L;
            int recoveredValue40 = 0;
            int recoveredValue41 = (int)(recoveredValue40);
            int recoveredValue42 = (int)(0);
            looprecoveredValue43: while (true) {
               if (recoveredValue42 >= 5) {
                  int recoveredValue44 = recoveredValue1 + (1);
                  int recoveredValue45 = (int)(recoveredValue44);
                  int recoveredValue46 = (int)(recoveredValue44);
                  recoveredValue1 = recoveredValue45;
                  recoveredValue2 = recoveredValue46;
                  continue looprecoveredValue3;
               } else {
                  long[] recoveredValue47 = ((com.spire.presentation.packages.sprymd)(this)).spr_u201D_;
                  long recoveredValue48 = recoveredValue47[recoveredValue1];
                  int recoveredValue49 = (5 * recoveredValue41);
                  int recoveredValue50 = (recoveredValue1 + recoveredValue49);
                  long recoveredValue51 = arg0[recoveredValue50];
                  long recoveredValue52 = (recoveredValue48 ^ recoveredValue51);
                  int recoveredValue53 = recoveredValue41 + (1);
                  recoveredValue47[recoveredValue1] = recoveredValue52;
                  int recoveredValue54 = (int)(recoveredValue53);
                  int recoveredValue55 = (int)(recoveredValue53);
                  recoveredValue41 = recoveredValue54;
                  recoveredValue42 = recoveredValue55;
                  continue looprecoveredValue43;
               }
            }
         }
      }
   }
}
