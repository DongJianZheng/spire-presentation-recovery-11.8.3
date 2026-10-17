package com.spire.presentation.packages;

public class sprpafa extends spreen {
   private final sprkdfa spr_u2020_;
   private final spreen spr_u2026_;
   private long spr_u203C_ ;
   private boolean spr_u201D_;
   private static final long spr_u2031_ = -99L;

   

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u2026_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u2020_.spr_u2594__u2504_/* $VF was: spr▔┄ */();
   }

   public void spr_u2545__u2504_/* $VF was: spr╅┄ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u2026_.spr_u201D__u2502_/* $VF was: spr”│ */();
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u2026_.spr_u251D__u2502_/* $VF was: spr┝│ */();
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u203C_ == -99L ? this.spr_u2026_.spr_u2031__u2013_/* $VF was: spr‱– */() : this.spr_u203C_;
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      int k = j;
      if (this.spr_u203C_ != -99L) {
         if (this.spr_u2020_.spr_u2594__u2504_/* $VF was: spr▔┄ */() >= this.spr_u203C_) {
            return 0;
         }

         long l;
         if ((l = this.spr_u203C_ - this.spr_u2020_.spr_u2594__u2504_/* $VF was: spr▔┄ */()) < j) {
            k = (int)l;
         }
      }

      int i1;
      if ((i1 = this.spr_u2026_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, k)) > 0) {
         this.spr_u2020_.spr_u2242__u2505_/* $VF was: spr≂┅ */(abyte, i, i1);
      }

      return i1;
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprrdia();
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return this.spr_u2026_.spr_u2046__u2502_/* $VF was: spr⁆│ */();
   }

   public int spr_u21A1__u2505_/* $VF was: spr↡┅ */() {
      return this.spr_u2020_.spr_u2531__u2505_/* $VF was: spr┱┅ */();
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      super.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      if (!this.spr_u201D_) {
         this.spr_u2026_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprrdia();
   }

   

   public long spr_u257C__u2505_/* $VF was: spr╼┅ */() {
      return this.spr_u2020_.spr_u2594__u2504_/* $VF was: spr▔┄ */();
   }

   public boolean spr_u2013__u2505_/* $VF was: spr–┅ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprrdia();
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (j > 0) {
         this.spr_u2020_.spr_u2242__u2505_/* $VF was: spr≂┅ */(abyte, i, j);
      }

      this.spr_u2026_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
   }

   


   public sprpafa(com.spire.presentation.packages.spreen arg0, long arg1) {
      this((boolean)(((1 & 1) != 0)), (long)(arg1), (com.spire.presentation.packages.spreen)(arg0));
      int recoveredValue0 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue0 >= 0)) {
         com.spire.presentation.packages.sprquha recoveredValue3 = new com.spire.presentation.packages.sprquha((java.lang.String)(("length")));
         throw recoveredValue3;
      }
      return;
   }

   private sprpafa(boolean arg0, long arg1, com.spire.presentation.packages.spreen arg2) {
      super();
      this.spr_u203C_ = -99L;
      this.spr_u2026_ = arg2;
      com.spire.presentation.packages.sprkdfa recoveredValue1 = new com.spire.presentation.packages.sprkdfa();
      this.spr_u2020_ = recoveredValue1;
      this.spr_u203C_ = arg1;
      this.spr_u201D_ = arg0;
      return;
   }

   public sprpafa(com.spire.presentation.packages.spreen arg0) {
      this((boolean)(((1 & 1) != 0)), (long)(-99L), (com.spire.presentation.packages.spreen)(arg0));
      return;
   }

   public sprpafa(com.spire.presentation.packages.spreen arg0, long arg1, boolean arg2) {
      this((boolean)(arg2), (long)(arg1), (com.spire.presentation.packages.spreen)(arg0));
      int recoveredValue0 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue0 >= 0)) {
         com.spire.presentation.packages.sprquha recoveredValue3 = new com.spire.presentation.packages.sprquha((java.lang.String)(("length")));
         throw recoveredValue3;
      }
      return;
   }

   public sprpafa(com.spire.presentation.packages.spreen arg0, boolean arg1) {
      this((boolean)(arg1), (long)(-99L), (com.spire.presentation.packages.spreen)(arg0));
      return;
   }
}
