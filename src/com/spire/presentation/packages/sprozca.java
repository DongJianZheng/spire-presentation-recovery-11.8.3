package com.spire.presentation.packages;

public class sprozca extends spreen implements sprxt {
   public spreen spr_u2018_;
   private boolean spr_u2026_;
   private static long spr_u203C_ = -99L;
   private long spr_u201D_ ;
   private sprmeda spr_u2031_;

   

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (j > 0) {
         this.spr_u2031_.spr_u2242__u2505_/* $VF was: spr≂┅ */(abyte, i, j);
      }

      this.spr_u2018_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
   }

   @Override
   public void dispose() {
      this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprmmia();
   }

   public boolean spr_u2013__u2505_/* $VF was: spr–┅ */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u2018_.spr_u201D__u2502_/* $VF was: spr”│ */();
   }

   public long spr_u257C__u2505_/* $VF was: spr╼┅ */() {
      return this.spr_u2031_.spr_u2594__u2504_/* $VF was: spr▔┄ */();
   }

   

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u2018_.spr_u251D__u2502_/* $VF was: spr┝│ */();
   }

   public void spr_u2545__u2504_/* $VF was: spr╅┄ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_ == spr_u203C_ ? this.spr_u2018_.spr_u2031__u2013_/* $VF was: spr‱– */() : this.spr_u201D_;
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      int k = j;
      if (this.spr_u201D_ != spr_u203C_) {
         if (this.spr_u2031_.spr_u2594__u2504_/* $VF was: spr▔┄ */() >= this.spr_u201D_) {
            return 0;
         }

         long l;
         if ((l = this.spr_u201D_ - this.spr_u2031_.spr_u2594__u2504_/* $VF was: spr▔┄ */()) < j) {
            k = (int)l;
         }
      }

      int i1;
      if ((i1 = this.spr_u2018_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, k)) > 0) {
         this.spr_u2031_.spr_u2242__u2505_/* $VF was: spr≂┅ */(abyte, i, i1);
      }

      return i1;
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u2031_.spr_u2594__u2504_/* $VF was: spr▔┄ */();
   }

   

   

   public int spr_u21A1__u2505_/* $VF was: spr↡┅ */() {
      return this.spr_u2031_.spr_u2531__u2505_/* $VF was: spr┱┅ */();
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      super.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      if (!this.spr_u2026_) {
         this.spr_u2018_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u2018_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }


   public sprozca(com.spire.presentation.packages.spreen arg0, long arg1, boolean arg2) {
      this((boolean)(arg2), (long)(arg1), (com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprmeda)(null));
      int recoveredValue0 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue0 >= 0)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)(("length")));
         throw recoveredValue3;
      }
      return;
   }

   public sprozca(com.spire.presentation.packages.spreen arg0, long arg1, boolean arg2, com.spire.presentation.packages.sprmeda arg3) {
      this((boolean)(arg2), (long)(arg1), (com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprmeda)(arg3));
      int recoveredValue0 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue0 >= 0)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)(("length")));
         throw recoveredValue3;
      }
      return;
   }

   private sprozca(boolean arg0, long arg1, com.spire.presentation.packages.spreen arg2, com.spire.presentation.packages.sprmeda arg3) {
      super();
      this.spr_u201D_ = -99L;
      this.spr_u2018_ = arg2;
      if (arg3 == null) {
         com.spire.presentation.packages.sprmeda recoveredValue1 = new com.spire.presentation.packages.sprmeda();
         this.spr_u2031_ = recoveredValue1;
         this.spr_u201D_ = arg1;
         this.spr_u2026_ = arg0;
         return;
      } else {
         this.spr_u2031_ = arg3;
         this.spr_u201D_ = arg1;
         this.spr_u2026_ = arg0;
         return;
      }
   }

   public sprozca(com.spire.presentation.packages.spreen arg0) {
      long recoveredValue0 = com.spire.presentation.packages.sprozca.spr_u203C_;
      this((boolean)(((1 & 1) != 0)), (long)(recoveredValue0), (com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprmeda)(null));
      return;
   }

   public sprozca(com.spire.presentation.packages.spreen arg0, long arg1) {
      this((boolean)(((1 & 1) != 0)), (long)(arg1), (com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprmeda)(null));
      int recoveredValue0 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue0 >= 0)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)(("length")));
         throw recoveredValue3;
      }
      return;
   }

   public sprozca(com.spire.presentation.packages.spreen arg0, boolean arg1) {
      long recoveredValue0 = com.spire.presentation.packages.sprozca.spr_u203C_;
      this((boolean)(arg1), (long)(recoveredValue0), (com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprmeda)(null));
      return;
   }
}
