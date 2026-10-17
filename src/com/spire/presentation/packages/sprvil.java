package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcgl;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprpl;
import com.spire.presentation.packages.sprrel;
import com.spire.presentation.packages.spruip;
import com.spire.presentation.packages.spruua;
import com.spire.presentation.packages.sprwjl;
import java.io.ByteArrayOutputStream;

public class sprvil implements sprpl {
   public sprcgl spr_u00A9_;
   private final ByteArrayOutputStream spr_u2019_ = new ByteArrayOutputStream();
   private long spr_u00B6_;
   private long spr_u201C_;
   private final int spr_u2018_ = 32;
   private long spr_u2020_;
   private long spr_u2026_;
   private final int spr_u203C_;
   private long spr_u201D_;
   private final String spr_u2031_;

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2019_.write(i);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2031_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2019_.reset();
      switch (sprrel.spr_u2031_[this.spr_u00A9_.ordinal()]) {
         case 1:

            this.spr_u2020_ = -1255492011513352131L;
            this.spr_u2026_ = -8380609354527731710L;
            this.spr_u201D_ = -5437372128236807582L;
            this.spr_u00B6_ = 4834782570098516968L;
            this.spr_u201C_ = 3787428097924915520L;
         default:
            return;
         case 2:
            this.spr_u2020_ = 92044056785660070L;
            this.spr_u2026_ = 8326807761760157607L;
            this.spr_u201D_ = 3371194088139667532L;
            this.spr_u00B6_ = -2956994353054992515L;
            this.spr_u201C_ = -6828509670848688761L;
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (i + j > abyte.length) {
         throw new sprddl(spruua.spr_u2156__u201C_/* $VF was: spr⅖“ */(" }9f=3+f/u,aig&|i`!|;g"));
      }

      this.spr_u2019_.write(abyte, i, j);
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 8;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprvil(sprcgl sprcgl) {
      this.spr_u00A9_ = sprcgl;
      sprvil sprvil;
      switch (sprrel.spr_u2031_[sprcgl.ordinal()]) {
         case 1:
            sprvil = this;


            this.spr_u203C_ = 12;
            this.spr_u2031_ = "Ascon-Hash";
            break;
         case 2:
            sprvil = this;
            this.spr_u203C_ = 8;
            this.spr_u2031_ = "Ascon-HashA";
            break;
         default:
            throw new IllegalArgumentException(spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("LPs_iWa\u001eu_w_h[q[w\u001ev[qJlPbM%XjL%\u007fv]jP%vdMm"));
      }

      sprvil.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      if (32 + i > abyte.length) {
         throw new sprwjl(spruua.spr_u2156__u201C_/* $VF was: spr⅖“ */("&f=c<giq<u/v;3 `ig&|i`!|;g"));
      }

      byte[] abyte1 = this.spr_u2019_.toByteArray();
      int j = this.spr_u2019_.size();
      byte b0 = 0;
      byte b1 = 8;

      for (int k = j; k >= b1; k = j -= b1) {
         this.spr_u2020_ = this.spr_u2020_ ^ this.spr_u2109__u246B_/* $VF was: spr℉⑫ */(abyte1, b0, 8);
         this.spr_u2521__u2449_/* $VF was: spr┡⑉ */(this.spr_u203C_);
         b0 += b1;
      }

      this.spr_u2020_ = this.spr_u2020_ ^ this.spr_u2109__u246B_/* $VF was: spr℉⑫ */(abyte1, b0, j);
      this.spr_u2020_ = this.spr_u2020_ ^ this.spr_u215E__u2449_/* $VF was: spr⅞⑉ */(j);
      this.spr_u2521__u2449_/* $VF was: spr┡⑉ */(12);

      int b2;
      for (int b3 = b2 = 32; b3 > b1; b3 = b2 -= b1) {
         this.spr_u2042__u246B_/* $VF was: spr⁂⑫ */(abyte, i, this.spr_u2020_, 8);
         this.spr_u2521__u2449_/* $VF was: spr┡⑉ */(this.spr_u203C_);
         i += b1;
      }

      this.spr_u2042__u246B_/* $VF was: spr⁂⑫ */(abyte, i, this.spr_u2020_, b2);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 32;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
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
      long var3 = this.spr_u2020_ ^ this.spr_u2026_ ^ this.spr_u201D_ ^ this.spr_u00B6_ ^ arg0 ^ this.spr_u2026_ & (this.spr_u2020_ ^ this.spr_u201D_ ^ this.spr_u201C_ ^ arg0);
      long var5 = this.spr_u2020_ ^ this.spr_u201D_ ^ this.spr_u00B6_ ^ this.spr_u201C_ ^ arg0 ^ (this.spr_u2026_ ^ this.spr_u201D_ ^ arg0) & (this.spr_u2026_ ^ this.spr_u00B6_);
      long var7 = this.spr_u2026_ ^ this.spr_u201D_ ^ this.spr_u201C_ ^ arg0 ^ this.spr_u00B6_ & this.spr_u201C_;
      long var9 = this.spr_u2020_ ^ this.spr_u2026_ ^ this.spr_u201D_ ^ arg0 ^ ~this.spr_u2020_ & (this.spr_u00B6_ ^ this.spr_u201C_);
      long var11 = this.spr_u2026_ ^ this.spr_u00B6_ ^ this.spr_u201C_ ^ (this.spr_u2020_ ^ this.spr_u201C_) & this.spr_u2026_;
      this.spr_u2020_ = var3 ^ this.spr_u3028__u246B_(var3, 19) ^ this.spr_u3028__u246B_(var3, 28);
      this.spr_u2026_ = var5 ^ this.spr_u3028__u246B_(var5, 39) ^ this.spr_u3028__u246B_(var5, 61);
      this.spr_u201D_ = ~(var7 ^ this.spr_u3028__u246B_(var7, 1) ^ this.spr_u3028__u246B_(var7, 6));
      this.spr_u00B6_ = var9 ^ this.spr_u3028__u246B_(var9, 10) ^ this.spr_u3028__u246B_(var9, 17);
      this.spr_u201C_ = var11 ^ this.spr_u3028__u246B_(var11, 7) ^ this.spr_u3028__u246B_(var11, 41);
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
