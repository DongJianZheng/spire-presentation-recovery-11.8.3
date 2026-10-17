package com.spire.presentation.packages;

public class spryhl implements sprpl {
   private static long[] spr_u00B6_;
   public final spriil spr_u201C_;
   public byte[] spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public long[] spr_u201D_;
   public boolean spr_u2031_;

   public void spr_u250C__u244A_/* $VF was: spr┌⑊ */(int i, int j) {
      if (j < 1 || j > 7) {
         throw new IllegalArgumentException(
            sprqdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014WZA@\u0012\u0013XFFG\u0015QP\u0013\\]\u0015G]V\u0015AT]RV\u0015\u0002\u0015GZ\u0013\u0002")
         );
      }

      if (this.spr_u203C_ % 8 != 0) {
         throw new IllegalStateException(
            sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019J\f[\u0015N\f\u001e\fQX_\u001aM\u0017L\u001a\u001e\u000fW\fVXQ\u001cZXR\u001dP\u001fJ\u0010\u001e\tK\u001dK\u001d"
            )
         );
      }

      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("TGAVXCA\u0013A\\\u0015RW@ZAW\u0013B[\\_P\u0013FB@VPI\\]R"));
      }

      int k = (1 << j) - 1;
      this.spr_u2018_[this.spr_u203C_ >>> 3] = (byte)(i & k);
      this.spr_u203C_ += j;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2122__u06E9_/* $VF was: spr™۩ */(this.spr_u2026_);
   }

   static {
      long[] along = new long[24];
      boolean flag = true;
      along[0] = 1L;
      along[1] = 32898L;
      along[2] = -9223372036854742902L;
      along[3] = -9223372034707259392L;
      along[4] = 32907L;
      along[5] = 2147483649L;
      along[6] = -9223372034707259263L;
      along[7] = -9223372036854743031L;
      along[8] = 138L;
      along[9] = 136L;
      along[10] = 2147516425L;
      along[11] = 2147483658L;
      along[12] = 2147516555L;
      along[13] = -9223372036854775669L;
      along[14] = -9223372036854742903L;
      along[15] = -9223372036854743037L;
      along[16] = -9223372036854743038L;
      along[17] = -9223372036854775680L;
      along[18] = 32778L;
      along[19] = -9223372034707292150L;
      along[20] = -9223372034707259263L;
      along[21] = -9223372036854742912L;
      along[22] = 2147483649L;
      along[23] = -9223372034707259384L;
      spr_u00B6_ = along;
   }

   public void spr_u2524__u2449_/* $VF was: spr┤⑉ */(byte i) {
      if (this.spr_u203C_ % 8 != 0) {
         throw new IllegalStateException(
            sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019J\f[\u0015N\f\u001e\fQX_\u001aM\u0017L\u001a\u001e\u000fW\fVXQ\u001cZXR\u001dP\u001fJ\u0010\u001e\tK\u001dK\u001d"
            )
         );
      }

      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("TGAVXCA\u0013A\\\u0015RW@ZAW\u0013B[\\_P\u0013FB@VPI\\]R"));
      }

      this.spr_u2018_[this.spr_u203C_ >>> 3] = (byte)i;
      if ((this.spr_u203C_ += 8) == this.spr_u2020_) {
         this.spr_u252A__u244A_/* $VF was: spr┪⑊ */(this.spr_u2018_, 0);
         this.spr_u203C_ = 0;
      }
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2328__u06E9_/* $VF was: spr⌨۩ */(abyte, i, this.spr_u2026_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public sprxq spr_u2013__u244A_/* $VF was: spr–⑊ */() {
      return sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 8, this.spr_u201C_);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2524__u2449_/* $VF was: spr┤⑉ */((byte)i);
   }

   public spryhl(int i, spriil spriil) {
      long[] along = new long[25];
      boolean flag1 = true;
      this.spr_u201D_ = along;
      byte[] abyte = new byte[192];
      boolean flag = true;
      this.spr_u2018_ = abyte;
      this.spr_u201C_ = spriil;
      this.spr_u2122__u06E9_/* $VF was: spr™۩ */(i);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return this.spr_u2020_ / 8;
   }

   public spryhl(spryhl spryhl) {
      long[] along = new long[25];
      boolean flag1 = true;
      this.spr_u201D_ = along;
      byte[] abyte = new byte[192];
      boolean flag = true;
      this.spr_u2018_ = abyte;
      this.spr_u201C_ = spryhl.spr_u201C_;
      System.arraycopy(spryhl.spr_u201D_, 0, this.spr_u201D_, 0, spryhl.spr_u201D_.length);
      System.arraycopy(spryhl.spr_u2018_, 0, this.spr_u2018_, 0, spryhl.spr_u2018_.length);
      this.spr_u2020_ = spryhl.spr_u2020_;
      this.spr_u203C_ = spryhl.spr_u203C_;
      this.spr_u2026_ = spryhl.spr_u2026_;
      this.spr_u2031_ = spryhl.spr_u2031_;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3[\u001b]\u0019UU")).append(this.spr_u2026_).toString();
   }

   public int spr_u2503__u244A_/* $VF was: spr┃⑊ */(byte[] abyte, int i, byte j, int k) {
      if (k > 0) {
         this.spr_u250C__u244A_/* $VF was: spr┌⑊ */(j, k);
      }

      this.spr_u2328__u06E9_/* $VF was: spr⌨۩ */(abyte, i, this.spr_u2026_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public spryhl(spriil spriil) {
      this(288, spriil);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2026_ / 8;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2021__u244A_/* $VF was: spr‡⑊ */(abyte, i, j);
   }

   public spryhl() {
      this(288, spriil.spr_u2020_);
   }

   public void spr_u2021__u244A_/* $VF was: spr‡⑊ */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_ % 8 != 0) {
         throw new IllegalStateException(
            sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019J\f[\u0015N\f\u001e\fQX_\u001aM\u0017L\u001a\u001e\u000fW\fVXQ\u001cZXR\u001dP\u001fJ\u0010\u001e\tK\u001dK\u001d"
            )
         );
      }

      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("TGAVXCA\u0013A\\\u0015RW@ZAW\u0013B[\\_P\u0013FB@VPI\\]R"));
      }

      int k = this.spr_u203C_ >>> 3;
      int l;
      int i1 = (l = this.spr_u2020_ >>> 3) - k;
      if (j < i1) {
         System.arraycopy(abyte, i, this.spr_u2018_, k, j);
         this.spr_u203C_ += j << 3;
      } else {
         int j1 = 0;
         if (k > 0) {
            System.arraycopy(abyte, i, this.spr_u2018_, k, i1);
            j1 += i1;
            this.spr_u252A__u244A_/* $VF was: spr┪⑊ */(this.spr_u2018_, 0);
         }

         int k1;
         for (int l1 = j; (k1 = l1 - j1) >= l; l1 = j) {
            this.spr_u252A__u244A_/* $VF was: spr┪⑊ */(abyte, i + j1);
            j1 += l;
         }

         System.arraycopy(abyte, i + j1, this.spr_u2018_, 0, k1);
         this.spr_u203C_ = k1 << 3;
      }
   }

   public spryhl(int i) {
      this(i, spriil.spr_u2020_);
   }

   public void spr_u2328__u06E9_/* $VF was: spr⌨۩ */(byte[] abyte, int i, long j) {
      if (!this.spr_u2031_) {
         this.spr_u215D__u06E9_/* $VF was: spr⅝۩ */();
      }

      if (j % 8L != 0L) {
         throw new IllegalStateException(
            sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\rJ\bK\fr\u001dP\u001fJ\u0010\u001e\u0016Q\f\u001e\u0019\u001e\u0015K\u0014J\u0011N\u0014[XQ\u001e\u001e@")
         );
      }

      long k;
      long i1 = k = 0L;

      while (i1 < j) {
         if (this.spr_u203C_ == 0) {
            this.spr_u203C__u244A_/* $VF was: spr‼⑊ */();
         }

         int l = (int)Math.min(this.spr_u203C_, j - k);
         System.arraycopy(this.spr_u2018_, (this.spr_u2020_ - this.spr_u203C_) / 8, abyte, i + (int)(k / 8L), l / 8);
         this.spr_u203C_ -= l;
         i1 = k += l;
      }
   }

   private void spr_u252A__u244A_(byte[] arg0, int arg1) {
      int var3 = this.spr_u2020_ >>> 6;

      int var4;
      for(int var10000 = var4 = 0; var10000 < var3; var10000 = var4) {
         long[] var5 = this.spr_u201D_;
         long var10002 = var5[var4] ^ sprpxe.spr_u253E__u201D_(arg0, arg1);
         arg1 += 8;
         var5[var4] = var10002;
         ++var4;
      }

      this.spr_u322C__u20DD__u2449_();
   }

   private void spr_u2122__u06E9_(int arg0) {
      switch (arg0) {
         case 128:
         case 224:
         case 256:
         case 288:
         case 384:
         case 512:

            this.spr_u251F__u224B_(1600 - (arg0 << 1));
            return;
         default:
            throw new IllegalArgumentException(sprqdaa.spr_u2156__u201C_("WZA\u007fP]RG]\u0013XFFG\u0015QP\u0013Z]P\u0013ZU\u0015\u0002\u0007\u000b\u0019\u0013\u0007\u0001\u0001\u001f\u0015\u0001\u0000\u0005\u0019\u0013\u0007\u000b\r\u001f\u0015\u0000\r\u0007\u0019\u0013ZA\u0015\u0006\u0004\u0001\u001b"));
      }
   }

   private void spr_u203C__u244A_() {
      this.spr_u322C__u20DD__u2449_();
      long[] recoveredValue1 = this.spr_u201D_;
      int recoveredValue2 = this.spr_u2020_;
      int recoveredValue3 = (recoveredValue2 >>> 6);
      byte[] recoveredValue4 = this.spr_u2018_;
      com.spire.presentation.packages.sprpxe.spr_u224B__u222D_((long[])(recoveredValue1), (int)(0), (int)(recoveredValue3), (byte[])(recoveredValue4), (int)(0));
      int recoveredValue6 = this.spr_u2020_;
      this.spr_u203C_ = recoveredValue6;
      return;
   }

   private void spr_u251F__u224B_(int arg0) {
      if (arg0 <= 0) {
         java.lang.IllegalStateException recoveredValue3 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprmuaa.spr_u2156__u201C_((java.lang.String)(("W\u0016H\u0019R\u0011ZXL\u0019J\u001d\u001e\u000e_\u0014K\u001d"))))));
         throw recoveredValue3;
      } else {
         if (arg0 >= 1600) {
            java.lang.IllegalStateException recoveredValue7 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprmuaa.spr_u2156__u201C_((java.lang.String)(("W\u0016H\u0019R\u0011ZXL\u0019J\u001d\u001e\u000e_\u0014K\u001d"))))));
            throw recoveredValue7;
         } else {
            int recoveredValue8 = (arg0 % 64);
            if (!(recoveredValue8 == 0)) {
               java.lang.IllegalStateException recoveredValue12 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprmuaa.spr_u2156__u201C_((java.lang.String)(("W\u0016H\u0019R\u0011ZXL\u0019J\u001d\u001e\u000e_\u0014K\u001d"))))));
               throw recoveredValue12;
            }
            ((com.spire.presentation.packages.spryhl)(this)).spr_u2020_ = arg0;
            int recoveredValue13 = 0;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(0);
            looprecoveredValue16: while (true) {
               long[] recoveredValue17 = ((com.spire.presentation.packages.spryhl)(this)).spr_u201D_;
               int recoveredValue18 = recoveredValue17.length;
               if (recoveredValue15 >= recoveredValue18) {
                  byte[] recoveredValue19 = ((com.spire.presentation.packages.spryhl)(this)).spr_u2018_;
                  com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue19), (byte)((byte)(0)));
                  ((com.spire.presentation.packages.spryhl)(this)).spr_u203C_ = 0;
                  ((com.spire.presentation.packages.spryhl)(this)).spr_u2031_ = ((0 & 1) != 0);
                  int recoveredValue20 = (1600 - arg0);
                  int recoveredValue21 = (recoveredValue20 / 2);
                  ((com.spire.presentation.packages.spryhl)(this)).spr_u2026_ = recoveredValue21;
                  return;
               } else {
                  long[] recoveredValue22 = ((com.spire.presentation.packages.spryhl)(this)).spr_u201D_;
                  int recoveredValue23 = recoveredValue14 + (1);
                  recoveredValue22[recoveredValue14] = 0L;
                  int recoveredValue24 = (int)(recoveredValue23);
                  int recoveredValue25 = (int)(recoveredValue23);
                  recoveredValue14 = recoveredValue24;
                  recoveredValue15 = recoveredValue25;
                  continue looprecoveredValue16;
               }
            }
         }
      }
   }

   private void spr_u322C__u20DD__u2449_() {
      long[] recoveredValue0 = ((com.spire.presentation.packages.spryhl)(this)).spr_u201D_;
      long[] recoveredValue1 = recoveredValue0;
      long recoveredValue2 = recoveredValue0[0];
      long recoveredValue3 = recoveredValue2;
      long recoveredValue4 = recoveredValue0[1];
      long recoveredValue5 = recoveredValue4;
      long recoveredValue6 = recoveredValue0[2];
      long recoveredValue7 = recoveredValue6;
      long recoveredValue8 = recoveredValue0[3];
      long recoveredValue9 = recoveredValue8;
      long recoveredValue10 = recoveredValue0[4];
      long recoveredValue11 = recoveredValue10;
      long recoveredValue12 = recoveredValue0[5];
      long recoveredValue13 = recoveredValue12;
      long recoveredValue14 = recoveredValue0[6];
      long recoveredValue15 = recoveredValue14;
      long recoveredValue16 = recoveredValue0[7];
      long recoveredValue17 = recoveredValue16;
      long recoveredValue18 = recoveredValue0[8];
      long recoveredValue19 = recoveredValue18;
      long recoveredValue20 = recoveredValue0[9];
      long recoveredValue21 = recoveredValue20;
      long recoveredValue22 = recoveredValue0[10];
      long recoveredValue23 = recoveredValue22;
      long recoveredValue24 = recoveredValue0[11];
      long recoveredValue25 = recoveredValue24;
      long recoveredValue26 = recoveredValue0[12];
      long recoveredValue27 = recoveredValue26;
      long recoveredValue28 = recoveredValue0[13];
      long recoveredValue29 = recoveredValue28;
      long recoveredValue30 = recoveredValue0[14];
      long recoveredValue31 = recoveredValue30;
      long recoveredValue32 = recoveredValue0[15];
      long recoveredValue33 = recoveredValue32;
      long recoveredValue34 = recoveredValue0[16];
      long recoveredValue35 = recoveredValue34;
      long recoveredValue36 = recoveredValue0[17];
      long recoveredValue37 = recoveredValue36;
      long recoveredValue38 = recoveredValue0[18];
      long recoveredValue39 = recoveredValue38;
      long recoveredValue40 = recoveredValue0[19];
      long recoveredValue41 = recoveredValue40;
      long recoveredValue42 = recoveredValue0[20];
      long recoveredValue43 = recoveredValue42;
      long recoveredValue44 = recoveredValue0[21];
      long recoveredValue45 = recoveredValue44;
      long recoveredValue46 = recoveredValue0[22];
      long recoveredValue47 = recoveredValue46;
      long recoveredValue48 = recoveredValue0[23];
      long recoveredValue49 = recoveredValue48;
      long recoveredValue50 = recoveredValue0[24];
      long recoveredValue51 = recoveredValue50;
      int recoveredValue52 = 0;
      long recoveredValue53 = (long)(recoveredValue3);
      long recoveredValue54 = (long)(recoveredValue5);
      long recoveredValue55 = (long)(recoveredValue7);
      long recoveredValue56 = (long)(recoveredValue9);
      long recoveredValue57 = (long)(recoveredValue11);
      long recoveredValue58 = (long)(recoveredValue13);
      long recoveredValue59 = (long)(recoveredValue15);
      long recoveredValue60 = (long)(recoveredValue17);
      long recoveredValue61 = (long)(recoveredValue19);
      long recoveredValue62 = (long)(recoveredValue21);
      long recoveredValue63 = (long)(recoveredValue23);
      long recoveredValue64 = (long)(recoveredValue25);
      long recoveredValue65 = (long)(recoveredValue27);
      long recoveredValue66 = (long)(recoveredValue29);
      long recoveredValue67 = (long)(recoveredValue31);
      long recoveredValue68 = (long)(recoveredValue33);
      long recoveredValue69 = (long)(recoveredValue35);
      long recoveredValue70 = (long)(recoveredValue37);
      long recoveredValue71 = (long)(recoveredValue39);
      long recoveredValue72 = (long)(recoveredValue41);
      long recoveredValue73 = (long)(recoveredValue43);
      long recoveredValue74 = (long)(recoveredValue45);
      long recoveredValue75 = (long)(recoveredValue47);
      long recoveredValue76 = (long)(recoveredValue49);
      long recoveredValue77 = (long)(recoveredValue51);
      int recoveredValue78 = (int)(recoveredValue52);
      int recoveredValue79 = (int)(0);
      looprecoveredValue80: while (true) {
         if (recoveredValue79 >= 24) {
            recoveredValue1[0] = recoveredValue53;
            recoveredValue1[1] = recoveredValue54;
            recoveredValue1[2] = recoveredValue55;
            recoveredValue1[3] = recoveredValue56;
            recoveredValue1[4] = recoveredValue57;
            recoveredValue1[5] = recoveredValue58;
            recoveredValue1[6] = recoveredValue59;
            recoveredValue1[7] = recoveredValue60;
            recoveredValue1[8] = recoveredValue61;
            recoveredValue1[9] = recoveredValue62;
            recoveredValue1[10] = recoveredValue63;
            recoveredValue1[11] = recoveredValue64;
            recoveredValue1[12] = recoveredValue65;
            recoveredValue1[13] = recoveredValue66;
            recoveredValue1[14] = recoveredValue67;
            recoveredValue1[15] = recoveredValue68;
            recoveredValue1[16] = recoveredValue69;
            recoveredValue1[17] = recoveredValue70;
            recoveredValue1[18] = recoveredValue71;
            recoveredValue1[19] = recoveredValue72;
            recoveredValue1[20] = recoveredValue73;
            recoveredValue1[21] = recoveredValue74;
            recoveredValue1[22] = recoveredValue75;
            recoveredValue1[23] = recoveredValue76;
            recoveredValue1[24] = recoveredValue77;
            return;
         } else {
            long recoveredValue81 = (recoveredValue53 ^ recoveredValue58);
            long recoveredValue82 = (recoveredValue81 ^ recoveredValue63);
            long recoveredValue83 = (recoveredValue82 ^ recoveredValue68);
            long recoveredValue84 = (recoveredValue83 ^ recoveredValue73);
            long recoveredValue85 = recoveredValue84;
            long recoveredValue86 = (recoveredValue54 ^ recoveredValue59);
            long recoveredValue87 = (recoveredValue86 ^ recoveredValue64);
            long recoveredValue88 = (recoveredValue87 ^ recoveredValue69);
            long recoveredValue89 = (recoveredValue88 ^ recoveredValue74);
            long recoveredValue90 = recoveredValue89;
            long recoveredValue91 = (recoveredValue55 ^ recoveredValue60);
            long recoveredValue92 = (recoveredValue91 ^ recoveredValue65);
            long recoveredValue93 = (recoveredValue92 ^ recoveredValue70);
            long recoveredValue94 = (recoveredValue93 ^ recoveredValue75);
            long recoveredValue95 = recoveredValue94;
            long recoveredValue96 = (recoveredValue56 ^ recoveredValue61);
            long recoveredValue97 = (recoveredValue96 ^ recoveredValue66);
            long recoveredValue98 = (recoveredValue97 ^ recoveredValue71);
            long recoveredValue99 = (recoveredValue98 ^ recoveredValue76);
            long recoveredValue100 = recoveredValue99;
            long recoveredValue101 = (recoveredValue57 ^ recoveredValue62);
            long recoveredValue102 = (recoveredValue101 ^ recoveredValue67);
            long recoveredValue103 = (recoveredValue102 ^ recoveredValue72);
            long recoveredValue104 = (recoveredValue103 ^ recoveredValue77);
            long recoveredValue105 = recoveredValue104;
            long recoveredValue106 = (recoveredValue90 << 1);
            long recoveredValue107 = (recoveredValue90 >>> -1);
            long recoveredValue108 = (recoveredValue106 | recoveredValue107);
            long recoveredValue109 = (recoveredValue108 ^ recoveredValue105);
            long recoveredValue110 = recoveredValue109;
            long recoveredValue111 = (recoveredValue95 << 1);
            long recoveredValue112 = (recoveredValue95 >>> -1);
            long recoveredValue113 = (recoveredValue111 | recoveredValue112);
            long recoveredValue114 = (recoveredValue113 ^ recoveredValue85);
            long recoveredValue115 = recoveredValue114;
            long recoveredValue116 = (recoveredValue100 << 1);
            long recoveredValue117 = (recoveredValue100 >>> -1);
            long recoveredValue118 = (recoveredValue116 | recoveredValue117);
            long recoveredValue119 = (recoveredValue118 ^ recoveredValue90);
            long recoveredValue120 = recoveredValue119;
            long recoveredValue121 = (recoveredValue105 << 1);
            long recoveredValue122 = (recoveredValue105 >>> -1);
            long recoveredValue123 = (recoveredValue121 | recoveredValue122);
            long recoveredValue124 = (recoveredValue123 ^ recoveredValue95);
            long recoveredValue125 = recoveredValue124;
            long recoveredValue126 = (recoveredValue85 << 1);
            long recoveredValue127 = (recoveredValue85 >>> -1);
            long recoveredValue128 = (recoveredValue126 | recoveredValue127);
            long recoveredValue129 = (recoveredValue128 ^ recoveredValue100);
            long recoveredValue130 = recoveredValue129;
            long recoveredValue131 = (recoveredValue53 ^ recoveredValue110);
            long recoveredValue132 = recoveredValue131;
            long recoveredValue133 = (recoveredValue58 ^ recoveredValue110);
            long recoveredValue134 = recoveredValue133;
            long recoveredValue135 = (recoveredValue63 ^ recoveredValue110);
            long recoveredValue136 = recoveredValue135;
            long recoveredValue137 = (recoveredValue68 ^ recoveredValue110);
            long recoveredValue138 = recoveredValue137;
            long recoveredValue139 = (recoveredValue73 ^ recoveredValue110);
            long recoveredValue140 = recoveredValue139;
            long recoveredValue141 = (recoveredValue54 ^ recoveredValue115);
            long recoveredValue142 = recoveredValue141;
            long recoveredValue143 = (recoveredValue59 ^ recoveredValue115);
            long recoveredValue144 = recoveredValue143;
            long recoveredValue145 = (recoveredValue64 ^ recoveredValue115);
            long recoveredValue146 = recoveredValue145;
            long recoveredValue147 = (recoveredValue69 ^ recoveredValue115);
            long recoveredValue148 = recoveredValue147;
            long recoveredValue149 = (recoveredValue74 ^ recoveredValue115);
            long recoveredValue150 = recoveredValue149;
            long recoveredValue151 = (recoveredValue55 ^ recoveredValue120);
            long recoveredValue152 = recoveredValue151;
            long recoveredValue153 = (recoveredValue60 ^ recoveredValue120);
            long recoveredValue154 = recoveredValue153;
            long recoveredValue155 = (recoveredValue65 ^ recoveredValue120);
            long recoveredValue156 = recoveredValue155;
            long recoveredValue157 = (recoveredValue70 ^ recoveredValue120);
            long recoveredValue158 = recoveredValue157;
            long recoveredValue159 = (recoveredValue75 ^ recoveredValue120);
            long recoveredValue160 = recoveredValue159;
            long recoveredValue161 = (recoveredValue56 ^ recoveredValue125);
            long recoveredValue162 = recoveredValue161;
            long recoveredValue163 = (recoveredValue61 ^ recoveredValue125);
            long recoveredValue164 = recoveredValue163;
            long recoveredValue165 = (recoveredValue66 ^ recoveredValue125);
            long recoveredValue166 = recoveredValue165;
            long recoveredValue167 = (recoveredValue71 ^ recoveredValue125);
            long recoveredValue168 = recoveredValue167;
            long recoveredValue169 = (recoveredValue76 ^ recoveredValue125);
            long recoveredValue170 = recoveredValue169;
            long recoveredValue171 = (recoveredValue57 ^ recoveredValue130);
            long recoveredValue172 = recoveredValue171;
            long recoveredValue173 = (recoveredValue62 ^ recoveredValue130);
            long recoveredValue174 = recoveredValue173;
            long recoveredValue175 = (recoveredValue67 ^ recoveredValue130);
            long recoveredValue176 = recoveredValue175;
            long recoveredValue177 = (recoveredValue72 ^ recoveredValue130);
            long recoveredValue178 = recoveredValue177;
            long recoveredValue179 = (recoveredValue77 ^ recoveredValue130);
            long recoveredValue180 = recoveredValue179;
            long recoveredValue181 = (recoveredValue142 << 1);
            long recoveredValue182 = (recoveredValue142 >>> 63);
            long recoveredValue183 = (recoveredValue181 | recoveredValue182);
            long recoveredValue184 = recoveredValue183;
            long recoveredValue185 = (recoveredValue144 << 44);
            long recoveredValue186 = (recoveredValue144 >>> 20);
            long recoveredValue187 = (recoveredValue185 | recoveredValue186);
            long recoveredValue188 = recoveredValue187;
            long recoveredValue189 = (recoveredValue174 << 20);
            long recoveredValue190 = (recoveredValue174 >>> 44);
            long recoveredValue191 = (recoveredValue189 | recoveredValue190);
            long recoveredValue192 = recoveredValue191;
            long recoveredValue193 = (recoveredValue160 << 61);
            long recoveredValue194 = (recoveredValue160 >>> 3);
            long recoveredValue195 = (recoveredValue193 | recoveredValue194);
            long recoveredValue196 = recoveredValue195;
            long recoveredValue197 = (recoveredValue176 << 39);
            long recoveredValue198 = (recoveredValue176 >>> 25);
            long recoveredValue199 = (recoveredValue197 | recoveredValue198);
            long recoveredValue200 = recoveredValue199;
            long recoveredValue201 = (recoveredValue140 << 18);
            long recoveredValue202 = (recoveredValue140 >>> 46);
            long recoveredValue203 = (recoveredValue201 | recoveredValue202);
            long recoveredValue204 = recoveredValue203;
            long recoveredValue205 = (recoveredValue152 << 62);
            long recoveredValue206 = (recoveredValue152 >>> 2);
            long recoveredValue207 = (recoveredValue205 | recoveredValue206);
            long recoveredValue208 = recoveredValue207;
            long recoveredValue209 = (recoveredValue156 << 43);
            long recoveredValue210 = (recoveredValue156 >>> 21);
            long recoveredValue211 = (recoveredValue209 | recoveredValue210);
            long recoveredValue212 = recoveredValue211;
            long recoveredValue213 = (recoveredValue166 << 25);
            long recoveredValue214 = (recoveredValue166 >>> 39);
            long recoveredValue215 = (recoveredValue213 | recoveredValue214);
            long recoveredValue216 = recoveredValue215;
            long recoveredValue217 = (recoveredValue178 << 8);
            long recoveredValue218 = (recoveredValue178 >>> 56);
            long recoveredValue219 = (recoveredValue217 | recoveredValue218);
            long recoveredValue220 = recoveredValue219;
            long recoveredValue221 = (recoveredValue170 << 56);
            long recoveredValue222 = (recoveredValue170 >>> 8);
            long recoveredValue223 = (recoveredValue221 | recoveredValue222);
            long recoveredValue224 = recoveredValue223;
            long recoveredValue225 = (recoveredValue138 << 41);
            long recoveredValue226 = (recoveredValue138 >>> 23);
            long recoveredValue227 = (recoveredValue225 | recoveredValue226);
            long recoveredValue228 = recoveredValue227;
            long recoveredValue229 = (recoveredValue172 << 27);
            long recoveredValue230 = (recoveredValue172 >>> 37);
            long recoveredValue231 = (recoveredValue229 | recoveredValue230);
            long recoveredValue232 = recoveredValue231;
            long recoveredValue233 = (recoveredValue180 << 14);
            long recoveredValue234 = (recoveredValue180 >>> 50);
            long recoveredValue235 = (recoveredValue233 | recoveredValue234);
            long recoveredValue236 = recoveredValue235;
            long recoveredValue237 = (recoveredValue150 << 2);
            long recoveredValue238 = (recoveredValue150 >>> 62);
            long recoveredValue239 = (recoveredValue237 | recoveredValue238);
            long recoveredValue240 = recoveredValue239;
            long recoveredValue241 = (recoveredValue164 << 55);
            long recoveredValue242 = (recoveredValue164 >>> 9);
            long recoveredValue243 = (recoveredValue241 | recoveredValue242);
            long recoveredValue244 = recoveredValue243;
            long recoveredValue245 = (recoveredValue148 << 45);
            long recoveredValue246 = (recoveredValue148 >>> 19);
            long recoveredValue247 = (recoveredValue245 | recoveredValue246);
            long recoveredValue248 = recoveredValue247;
            long recoveredValue249 = (recoveredValue134 << 36);
            long recoveredValue250 = (recoveredValue134 >>> 28);
            long recoveredValue251 = (recoveredValue249 | recoveredValue250);
            long recoveredValue252 = recoveredValue251;
            long recoveredValue253 = (recoveredValue162 << 28);
            long recoveredValue254 = (recoveredValue162 >>> 36);
            long recoveredValue255 = (recoveredValue253 | recoveredValue254);
            long recoveredValue256 = recoveredValue255;
            long recoveredValue257 = (recoveredValue168 << 21);
            long recoveredValue258 = (recoveredValue168 >>> 43);
            long recoveredValue259 = (recoveredValue257 | recoveredValue258);
            long recoveredValue260 = recoveredValue259;
            long recoveredValue261 = (recoveredValue158 << 15);
            long recoveredValue262 = (recoveredValue158 >>> 49);
            long recoveredValue263 = (recoveredValue261 | recoveredValue262);
            long recoveredValue264 = recoveredValue263;
            long recoveredValue265 = (recoveredValue146 << 10);
            long recoveredValue266 = (recoveredValue146 >>> 54);
            long recoveredValue267 = (recoveredValue265 | recoveredValue266);
            long recoveredValue268 = recoveredValue267;
            long recoveredValue269 = (recoveredValue154 << 6);
            long recoveredValue270 = (recoveredValue154 >>> 58);
            long recoveredValue271 = (recoveredValue269 | recoveredValue270);
            long recoveredValue272 = recoveredValue271;
            long recoveredValue273 = (recoveredValue136 << 3);
            long recoveredValue274 = (recoveredValue136 >>> 61);
            long recoveredValue275 = (recoveredValue273 | recoveredValue274);
            long recoveredValue276 = recoveredValue275;
            long recoveredValue277 = recoveredValue184;
            long recoveredValue278 = (recoveredValue188 ^ -1L);
            long recoveredValue279 = (recoveredValue278 & recoveredValue212);
            long recoveredValue280 = (recoveredValue132 ^ recoveredValue279);
            long recoveredValue281 = recoveredValue280;
            long recoveredValue282 = (recoveredValue212 ^ -1L);
            long recoveredValue283 = (recoveredValue282 & recoveredValue260);
            long recoveredValue284 = (recoveredValue188 ^ recoveredValue283);
            long recoveredValue285 = recoveredValue284;
            long recoveredValue286 = (recoveredValue260 ^ -1L);
            long recoveredValue287 = (recoveredValue286 & recoveredValue236);
            long recoveredValue288 = (recoveredValue212 ^ recoveredValue287);
            long recoveredValue289 = recoveredValue288;
            long recoveredValue290 = (recoveredValue236 ^ -1L);
            long recoveredValue291 = (recoveredValue290 & recoveredValue132);
            long recoveredValue292 = (recoveredValue260 ^ recoveredValue291);
            long recoveredValue293 = recoveredValue292;
            long recoveredValue294 = (recoveredValue132 ^ -1L);
            long recoveredValue295 = (recoveredValue294 & recoveredValue188);
            long recoveredValue296 = (recoveredValue236 ^ recoveredValue295);
            long recoveredValue297 = recoveredValue296;
            long recoveredValue298 = recoveredValue281;
            long recoveredValue299 = recoveredValue285;
            long recoveredValue300 = (recoveredValue192 ^ -1L);
            long recoveredValue301 = (recoveredValue300 & recoveredValue276);
            long recoveredValue302 = (recoveredValue256 ^ recoveredValue301);
            long recoveredValue303 = recoveredValue302;
            long recoveredValue304 = (recoveredValue276 ^ -1L);
            long recoveredValue305 = (recoveredValue304 & recoveredValue248);
            long recoveredValue306 = (recoveredValue192 ^ recoveredValue305);
            long recoveredValue307 = recoveredValue306;
            long recoveredValue308 = (recoveredValue248 ^ -1L);
            long recoveredValue309 = (recoveredValue308 & recoveredValue196);
            long recoveredValue310 = (recoveredValue276 ^ recoveredValue309);
            long recoveredValue311 = recoveredValue310;
            long recoveredValue312 = (recoveredValue196 ^ -1L);
            long recoveredValue313 = (recoveredValue312 & recoveredValue256);
            long recoveredValue314 = (recoveredValue248 ^ recoveredValue313);
            long recoveredValue315 = recoveredValue314;
            long recoveredValue316 = (recoveredValue256 ^ -1L);
            long recoveredValue317 = (recoveredValue316 & recoveredValue192);
            long recoveredValue318 = (recoveredValue196 ^ recoveredValue317);
            long recoveredValue319 = recoveredValue318;
            long recoveredValue320 = recoveredValue303;
            long recoveredValue321 = recoveredValue307;
            long recoveredValue322 = (recoveredValue272 ^ -1L);
            long recoveredValue323 = (recoveredValue322 & recoveredValue216);
            long recoveredValue324 = (recoveredValue277 ^ recoveredValue323);
            long recoveredValue325 = recoveredValue324;
            long recoveredValue326 = (recoveredValue216 ^ -1L);
            long recoveredValue327 = (recoveredValue326 & recoveredValue220);
            long recoveredValue328 = (recoveredValue272 ^ recoveredValue327);
            long recoveredValue329 = recoveredValue328;
            long recoveredValue330 = (recoveredValue220 ^ -1L);
            long recoveredValue331 = (recoveredValue330 & recoveredValue204);
            long recoveredValue332 = (recoveredValue216 ^ recoveredValue331);
            long recoveredValue333 = recoveredValue332;
            long recoveredValue334 = (recoveredValue204 ^ -1L);
            long recoveredValue335 = (recoveredValue334 & recoveredValue277);
            long recoveredValue336 = (recoveredValue220 ^ recoveredValue335);
            long recoveredValue337 = recoveredValue336;
            long recoveredValue338 = (recoveredValue277 ^ -1L);
            long recoveredValue339 = (recoveredValue338 & recoveredValue272);
            long recoveredValue340 = (recoveredValue204 ^ recoveredValue339);
            long recoveredValue341 = recoveredValue340;
            long recoveredValue342 = recoveredValue325;
            long recoveredValue343 = recoveredValue329;
            long recoveredValue344 = (recoveredValue252 ^ -1L);
            long recoveredValue345 = (recoveredValue344 & recoveredValue268);
            long recoveredValue346 = (recoveredValue232 ^ recoveredValue345);
            long recoveredValue347 = recoveredValue346;
            long recoveredValue348 = (recoveredValue268 ^ -1L);
            long recoveredValue349 = (recoveredValue348 & recoveredValue264);
            long recoveredValue350 = (recoveredValue252 ^ recoveredValue349);
            long recoveredValue351 = recoveredValue350;
            long recoveredValue352 = (recoveredValue264 ^ -1L);
            long recoveredValue353 = (recoveredValue352 & recoveredValue224);
            long recoveredValue354 = (recoveredValue268 ^ recoveredValue353);
            long recoveredValue355 = recoveredValue354;
            long recoveredValue356 = (recoveredValue224 ^ -1L);
            long recoveredValue357 = (recoveredValue356 & recoveredValue232);
            long recoveredValue358 = (recoveredValue264 ^ recoveredValue357);
            long recoveredValue359 = recoveredValue358;
            long recoveredValue360 = (recoveredValue232 ^ -1L);
            long recoveredValue361 = (recoveredValue360 & recoveredValue252);
            long recoveredValue362 = (recoveredValue224 ^ recoveredValue361);
            long recoveredValue363 = recoveredValue362;
            long recoveredValue364 = recoveredValue347;
            long recoveredValue365 = recoveredValue351;
            long recoveredValue366 = (recoveredValue244 ^ -1L);
            long recoveredValue367 = (recoveredValue366 & recoveredValue200);
            long recoveredValue368 = (recoveredValue208 ^ recoveredValue367);
            long recoveredValue369 = recoveredValue368;
            long recoveredValue370 = (recoveredValue200 ^ -1L);
            long recoveredValue371 = (recoveredValue370 & recoveredValue228);
            long recoveredValue372 = (recoveredValue244 ^ recoveredValue371);
            long recoveredValue373 = recoveredValue372;
            long recoveredValue374 = (recoveredValue228 ^ -1L);
            long recoveredValue375 = (recoveredValue374 & recoveredValue240);
            long recoveredValue376 = (recoveredValue200 ^ recoveredValue375);
            long recoveredValue377 = recoveredValue376;
            long recoveredValue378 = (recoveredValue240 ^ -1L);
            long recoveredValue379 = (recoveredValue378 & recoveredValue208);
            long recoveredValue380 = (recoveredValue228 ^ recoveredValue379);
            long recoveredValue381 = recoveredValue380;
            long recoveredValue382 = (recoveredValue208 ^ -1L);
            long recoveredValue383 = (recoveredValue382 & recoveredValue244);
            long recoveredValue384 = (recoveredValue240 ^ recoveredValue383);
            long recoveredValue385 = recoveredValue384;
            long recoveredValue386 = recoveredValue369;
            long recoveredValue387 = recoveredValue373;
            long[] recoveredValue388 = com.spire.presentation.packages.spryhl.spr_u00B6_;
            int recoveredValue389 = recoveredValue78 + (1);
            long recoveredValue390 = recoveredValue388[recoveredValue78];
            long recoveredValue391 = (recoveredValue298 ^ recoveredValue390);
            long recoveredValue392 = recoveredValue391;
            long recoveredValue393 = (long)(recoveredValue392);
            long recoveredValue394 = (long)(recoveredValue299);
            long recoveredValue395 = (long)(recoveredValue289);
            long recoveredValue396 = (long)(recoveredValue293);
            long recoveredValue397 = (long)(recoveredValue297);
            long recoveredValue398 = (long)(recoveredValue320);
            long recoveredValue399 = (long)(recoveredValue321);
            long recoveredValue400 = (long)(recoveredValue311);
            long recoveredValue401 = (long)(recoveredValue315);
            long recoveredValue402 = (long)(recoveredValue319);
            long recoveredValue403 = (long)(recoveredValue342);
            long recoveredValue404 = (long)(recoveredValue343);
            long recoveredValue405 = (long)(recoveredValue333);
            long recoveredValue406 = (long)(recoveredValue337);
            long recoveredValue407 = (long)(recoveredValue341);
            long recoveredValue408 = (long)(recoveredValue364);
            long recoveredValue409 = (long)(recoveredValue365);
            long recoveredValue410 = (long)(recoveredValue355);
            long recoveredValue411 = (long)(recoveredValue359);
            long recoveredValue412 = (long)(recoveredValue363);
            long recoveredValue413 = (long)(recoveredValue386);
            long recoveredValue414 = (long)(recoveredValue387);
            long recoveredValue415 = (long)(recoveredValue377);
            long recoveredValue416 = (long)(recoveredValue381);
            long recoveredValue417 = (long)(recoveredValue385);
            int recoveredValue418 = (int)(recoveredValue389);
            int recoveredValue419 = (int)(recoveredValue389);
            recoveredValue53 = recoveredValue393;
            recoveredValue54 = recoveredValue394;
            recoveredValue55 = recoveredValue395;
            recoveredValue56 = recoveredValue396;
            recoveredValue57 = recoveredValue397;
            recoveredValue58 = recoveredValue398;
            recoveredValue59 = recoveredValue399;
            recoveredValue60 = recoveredValue400;
            recoveredValue61 = recoveredValue401;
            recoveredValue62 = recoveredValue402;
            recoveredValue63 = recoveredValue403;
            recoveredValue64 = recoveredValue404;
            recoveredValue65 = recoveredValue405;
            recoveredValue66 = recoveredValue406;
            recoveredValue67 = recoveredValue407;
            recoveredValue68 = recoveredValue408;
            recoveredValue69 = recoveredValue409;
            recoveredValue70 = recoveredValue410;
            recoveredValue71 = recoveredValue411;
            recoveredValue72 = recoveredValue412;
            recoveredValue73 = recoveredValue413;
            recoveredValue74 = recoveredValue414;
            recoveredValue75 = recoveredValue415;
            recoveredValue76 = recoveredValue416;
            recoveredValue77 = recoveredValue417;
            recoveredValue78 = recoveredValue418;
            recoveredValue79 = recoveredValue419;
            continue looprecoveredValue80;
         }
      }
   }

   private void spr_u215D__u06E9_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.spryhl)(this)).spr_u2018_;
      int recoveredValue1 = ((com.spire.presentation.packages.spryhl)(this)).spr_u203C_;
      int recoveredValue2 = (recoveredValue1 >>> 3);
      byte recoveredValue3 = recoveredValue0[recoveredValue2];
      int recoveredValue4 = ((com.spire.presentation.packages.spryhl)(this)).spr_u203C_;
      int recoveredValue5 = (recoveredValue4 & 7);
      int recoveredValue6 = (1 << recoveredValue5);
      byte recoveredValue7 = (byte)(recoveredValue6);
      int recoveredValue8 = (recoveredValue3 | recoveredValue7);
      byte recoveredValue9 = (byte)(recoveredValue8);
      recoveredValue0[recoveredValue2] = recoveredValue9;
      int recoveredValue10 = ((com.spire.presentation.packages.spryhl)(this)).spr_u203C_;
      int recoveredValue11 = (recoveredValue10 + 1);
      ((com.spire.presentation.packages.spryhl)(this)).spr_u203C_ = recoveredValue11;
      int recoveredValue12 = ((com.spire.presentation.packages.spryhl)(this)).spr_u2020_;
      if (recoveredValue11 != recoveredValue12) {
         int recoveredValue13 = ((com.spire.presentation.packages.spryhl)(this)).spr_u203C_;
         int recoveredValue14 = (recoveredValue13 >>> 6);
         int recoveredValue15 = recoveredValue14;
         int recoveredValue16 = ((com.spire.presentation.packages.spryhl)(this)).spr_u203C_;
         int recoveredValue17 = (recoveredValue16 & 63);
         int recoveredValue18 = recoveredValue17;
         int recoveredValue19 = 0;
         int recoveredValue20 = 0;
         int recoveredValue21 = (int)(recoveredValue19);
         int recoveredValue22 = (int)(recoveredValue20);
         int recoveredValue23 = (int)(0);
         looprecoveredValue24: while (true) {
            if (recoveredValue23 >= recoveredValue15) {
               if (recoveredValue18 <= 0) {
                  long[] recoveredValue25 = ((com.spire.presentation.packages.spryhl)(this)).spr_u201D_;
                  int recoveredValue26 = ((com.spire.presentation.packages.spryhl)(this)).spr_u2020_;
                  int recoveredValue27 = (recoveredValue26 - 1);
                  int recoveredValue28 = (recoveredValue27 >>> 6);
                  long recoveredValue29 = recoveredValue25[recoveredValue28];
                  long recoveredValue30 = (recoveredValue29 ^ -9223372036854775808L);
                  recoveredValue25[recoveredValue28] = recoveredValue30;
                  ((com.spire.presentation.packages.spryhl)(this)).spr_u203C_ = 0;
                  ((com.spire.presentation.packages.spryhl)(this)).spr_u2031_ = ((1 & 1) != 0);
                  return;
               } else {
                  long recoveredValue31 = (1L << recoveredValue18);
                  long recoveredValue32 = (recoveredValue31 - 1L);
                  long recoveredValue33 = recoveredValue32;
                  long[] recoveredValue34 = ((com.spire.presentation.packages.spryhl)(this)).spr_u201D_;
                  long recoveredValue35 = recoveredValue34[recoveredValue15];
                  byte[] recoveredValue36 = ((com.spire.presentation.packages.spryhl)(this)).spr_u2018_;
                  long recoveredValue37 = com.spire.presentation.packages.sprpxe.spr_u253E__u201D_((byte[])(recoveredValue36), (int)(recoveredValue21));
                  long recoveredValue38 = (recoveredValue37 & recoveredValue33);
                  long recoveredValue39 = (recoveredValue35 ^ recoveredValue38);
                  recoveredValue34[recoveredValue15] = recoveredValue39;
                  long[] recoveredValue40 = ((com.spire.presentation.packages.spryhl)(this)).spr_u201D_;
                  int recoveredValue41 = ((com.spire.presentation.packages.spryhl)(this)).spr_u2020_;
                  int recoveredValue42 = (recoveredValue41 - 1);
                  int recoveredValue43 = (recoveredValue42 >>> 6);
                  long recoveredValue44 = recoveredValue40[recoveredValue43];
                  long recoveredValue45 = (recoveredValue44 ^ -9223372036854775808L);
                  recoveredValue40[recoveredValue43] = recoveredValue45;
                  ((com.spire.presentation.packages.spryhl)(this)).spr_u203C_ = 0;
                  ((com.spire.presentation.packages.spryhl)(this)).spr_u2031_ = ((1 & 1) != 0);
                  return;
               }
            } else {
               long[] recoveredValue46 = ((com.spire.presentation.packages.spryhl)(this)).spr_u201D_;
               long recoveredValue47 = recoveredValue46[recoveredValue22];
               byte[] recoveredValue48 = ((com.spire.presentation.packages.spryhl)(this)).spr_u2018_;
               long recoveredValue49 = com.spire.presentation.packages.sprpxe.spr_u253E__u201D_((byte[])(recoveredValue48), (int)(recoveredValue21));
               long recoveredValue50 = (recoveredValue47 ^ recoveredValue49);
               int recoveredValue51 = recoveredValue21 + (8);
               recoveredValue46[recoveredValue22] = recoveredValue50;
               int recoveredValue52 = recoveredValue22 + (1);
               int recoveredValue53 = (int)(recoveredValue51);
               int recoveredValue54 = (int)(recoveredValue52);
               int recoveredValue55 = (int)(recoveredValue52);
               recoveredValue21 = recoveredValue53;
               recoveredValue22 = recoveredValue54;
               recoveredValue23 = recoveredValue55;
               continue looprecoveredValue24;
            }
         }
      } else {
         byte[] recoveredValue56 = ((com.spire.presentation.packages.spryhl)(this)).spr_u2018_;
         this.spr_u252A__u244A_((byte[])(recoveredValue56), (int)(0));
         long[] recoveredValue57 = ((com.spire.presentation.packages.spryhl)(this)).spr_u201D_;
         int recoveredValue58 = ((com.spire.presentation.packages.spryhl)(this)).spr_u2020_;
         int recoveredValue59 = (recoveredValue58 - 1);
         int recoveredValue60 = (recoveredValue59 >>> 6);
         long recoveredValue61 = recoveredValue57[recoveredValue60];
         long recoveredValue62 = (recoveredValue61 ^ -9223372036854775808L);
         recoveredValue57[recoveredValue60] = recoveredValue62;
         ((com.spire.presentation.packages.spryhl)(this)).spr_u203C_ = 0;
         ((com.spire.presentation.packages.spryhl)(this)).spr_u2031_ = ((1 & 1) != 0);
         return;
      }
   }
}
