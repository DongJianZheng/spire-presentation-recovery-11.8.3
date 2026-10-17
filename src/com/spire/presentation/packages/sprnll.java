package com.spire.presentation.packages;


import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.spresy;
import com.spire.presentation.packages.sprgjl;
import com.spire.presentation.packages.sprhrc;
import com.spire.presentation.packages.sprnjl;
import com.spire.presentation.packages.sprud;
import com.spire.presentation.packages.sprwjl;
import java.io.ByteArrayOutputStream;

public class sprnll implements sprud {
   private long spr_u00A9_;
   private final int spr_u2019_;
   public sprnjl spr_u00B6_;
   private long spr_u201C_;
   private final ByteArrayOutputStream spr_u2018_ = new ByteArrayOutputStream();
   private long spr_u2020_;
   private final int spr_u2026_;
   private long spr_u203C_;
   private final String spr_u201D_;
   private long spr_u2031_;

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u2511__u2013_/* $VF was: spr┑– */(byte[] abyte, int i, int j) {
      if (32 + i > abyte.length) {
         throw new sprwjl(sprhrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("c x%y!,7y3j0~ue&,!c:,&d:~!"));
      }

      byte[] abyte1 = this.spr_u2018_.toByteArray();
      int k = this.spr_u2018_.size();
      byte b0 = 0;
      byte b1 = 8;

      for (int l = k; l >= b1; l = k -= b1) {
         this.spr_u2031_ = this.spr_u2031_ ^ this.spr_u2109__u246B_/* $VF was: spr℉⑫ */(abyte1, b0, 8);
         this.spr_u2521__u2449_/* $VF was: spr┡⑉ */(this.spr_u2026_);
         b0 += b1;
      }

      this.spr_u2031_ = this.spr_u2031_ ^ this.spr_u2109__u246B_/* $VF was: spr℉⑫ */(abyte1, b0, k);
      this.spr_u2031_ = this.spr_u2031_ ^ this.spr_u215E__u2449_/* $VF was: spr⅞⑉ */(k);
      this.spr_u2521__u2449_/* $VF was: spr┡⑉ */(12);

      int b2;
      for (int b3 = b2 = 32; b3 > b1; b3 = b2 -= b1) {
         this.spr_u2042__u246B_/* $VF was: spr⁂⑫ */(abyte, i, this.spr_u2031_, 8);
         this.spr_u2521__u2449_/* $VF was: spr┡⑉ */(this.spr_u2026_);
         i += b1;
      }

      this.spr_u2042__u246B_/* $VF was: spr⁂⑫ */(abyte, i, this.spr_u2031_, b2);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 32;
   }

   @Override
   public int spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      return this.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (i + j > abyte.length) {
         throw new sprddl(spresy.spr_u2156__u201C_/* $VF was: spr⅖“ */("QOHTL\u0001ZT^G]S\u0018UWN\u0018RPNJU"));
      }

      this.spr_u2018_.write(abyte, i, j);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2018_.write(i);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2018_.reset();
      switch (sprgjl.spr_u2031_[this.spr_u00B6_.ordinal()]) {
         case 1:

            this.spr_u2031_ = -5368810569253202922L;
            this.spr_u201C_ = 3121280575360345120L;
            this.spr_u203C_ = 7395939140700676632L;
            this.spr_u00A9_ = 6533890155656471820L;
            this.spr_u2020_ = 5710016986865767350L;
            return;
         case 2:
            this.spr_u2031_ = 4940560291654768690L;
            this.spr_u201C_ = -3635129828240960206L;
            this.spr_u203C_ = -597534922722107095L;
            this.spr_u00A9_ = 2623493988082852443L;
            this.spr_u2020_ = -6283826724160825537L;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprnll(sprnjl sprnjl) {
      this.spr_u2019_ = 32;
      this.spr_u00B6_ = sprnjl;
      sprnll sprnll;
      switch (sprgjl.spr_u2031_[sprnjl.ordinal()]) {
         case 1:
            sprnll = this;


            this.spr_u2026_ = 12;
            this.spr_u201D_ = "Ascon-Xof";
            break;
         case 2:
            sprnll = this;
            this.spr_u2026_ = 8;
            this.spr_u201D_ = "Ascon-XofA";
            break;
         default:
            throw new IllegalArgumentException(sprhrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cb#m9e1,%m'm8i!i',&i!x<b2\u007fuj:~uM&o:buD4\u007f="));
      }

      sprnll.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 8;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
   }

   private void spr_u2521__u2449_(int arg0) {
      if (arg0 == 12) {
         this.spr_u2517__u2449_(240L);
         this.spr_u2517__u2449_(225L);
         this.spr_u2517__u2449_(210L);
         this.spr_u2517__u2449_(195L);
      }

      if (arg0 >= 8) {
         this.spr_u2517__u2449_(180L);
         this.spr_u2517__u2449_(165L);
      }

      this.spr_u2517__u2449_(150L);
      this.spr_u2517__u2449_(135L);
      this.spr_u2517__u2449_(120L);
      this.spr_u2517__u2449_(105L);
      this.spr_u2517__u2449_(90L);
      this.spr_u2517__u2449_(75L);
   }

   private void spr_u2517__u2449_(long arg0) {
      long var3 = this.spr_u2031_ ^ this.spr_u201C_ ^ this.spr_u203C_ ^ this.spr_u00A9_ ^ arg0 ^ this.spr_u201C_ & (this.spr_u2031_ ^ this.spr_u203C_ ^ this.spr_u2020_ ^ arg0);
      long var5 = this.spr_u2031_ ^ this.spr_u203C_ ^ this.spr_u00A9_ ^ this.spr_u2020_ ^ arg0 ^ (this.spr_u201C_ ^ this.spr_u203C_ ^ arg0) & (this.spr_u201C_ ^ this.spr_u00A9_);
      long var7 = this.spr_u201C_ ^ this.spr_u203C_ ^ this.spr_u2020_ ^ arg0 ^ this.spr_u00A9_ & this.spr_u2020_;
      long var9 = this.spr_u2031_ ^ this.spr_u201C_ ^ this.spr_u203C_ ^ arg0 ^ ~this.spr_u2031_ & (this.spr_u00A9_ ^ this.spr_u2020_);
      long var11 = this.spr_u201C_ ^ this.spr_u00A9_ ^ this.spr_u2020_ ^ (this.spr_u2031_ ^ this.spr_u2020_) & this.spr_u201C_;
      this.spr_u2031_ = var3 ^ this.spr_u3028__u246B_(var3, 19) ^ this.spr_u3028__u246B_(var3, 28);
      this.spr_u201C_ = var5 ^ this.spr_u3028__u246B_(var5, 39) ^ this.spr_u3028__u246B_(var5, 61);
      this.spr_u203C_ = ~(var7 ^ this.spr_u3028__u246B_(var7, 1) ^ this.spr_u3028__u246B_(var7, 6));
      this.spr_u00A9_ = var9 ^ this.spr_u3028__u246B_(var9, 10) ^ this.spr_u3028__u246B_(var9, 17);
      this.spr_u2020_ = var11 ^ this.spr_u3028__u246B_(var11, 7) ^ this.spr_u3028__u246B_(var11, 41);
   }

   private long spr_u3028__u246B_(long arg0, int arg1) {
      return arg0 >>> arg1 | arg0 << 64 - arg1;
   }

   private /* synthetic */ long spr_u2109__u246B_(byte[] arg0, int arg1, int arg2) {
        int n;
        long l = 0L;
        int n2 = n = 0;
        while (n2 < arg2) {
            long l2 = (long)arg0[n + arg1] & 0xFFL;
            int n3 = 7 - n << 3;
            l |= l2 << n3;
            n2 = ++n;
        }
        return l;
    }

   private long spr_u215E__u2449_(int arg0) {
      int recoveredValue0 = (arg0 << 3);
      int recoveredValue1 = (56 - recoveredValue0);
      long recoveredValue2 = (128L << recoveredValue1);
      return (long)(recoveredValue2);
   }

   private void spr_u2042__u246B_(byte[] arg0, int arg1, long arg2, int arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg3) {
            return;
         } else {
            int recoveredValue4 = (recoveredValue1 + arg1);
            int recoveredValue5 = (7 - recoveredValue1);
            int recoveredValue6 = (recoveredValue5 << 3);
            long recoveredValue7 = (arg2 >>> recoveredValue6);
            int recoveredValue8 = (int)(recoveredValue7);
            byte recoveredValue9 = (byte)(recoveredValue8);
            int recoveredValue10 = recoveredValue1 + (1);
            arg0[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue1 = recoveredValue11;
            recoveredValue2 = recoveredValue12;
            continue looprecoveredValue3;
         }
      }
   }
}
