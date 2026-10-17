package com.spire.presentation.packages;

@sprtea
public class spragn extends spreen {
   private spreen spr_u2018_;
   private boolean spr_u2026_;
   private sprven spr_u203C_;
   private long spr_u201D_ = -99L;
   private static long spr_u2031_ = -99L;

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (j > 0) {
         this.spr_u203C_.spr_u2242__u2505_/* $VF was: spr≂┅ */(abyte, i, j);
      }

      this.spr_u2018_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
   }

   @Override
   public void dispose() {
      this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public void spr_u2545__u2504_/* $VF was: spr╅┄ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public spragn(spreen spreen, long i, boolean j) {
      this(j, i, spreen);
      if (i < 0L) {
         throw new IllegalArgumentException("length");
      }
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return this.spr_u2018_.spr_u2046__u2502_/* $VF was: spr⁆│ */();
   }

   public int spr_u21A1__u2505_/* $VF was: spr↡┅ */() {
      return this.spr_u203C_.spr_u2531__u2505_/* $VF was: spr┱┅ */();
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new UnsupportedOperationException();
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new UnsupportedOperationException();
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_ == spr_u2031_ ? this.spr_u2018_.spr_u2031__u2013_/* $VF was: spr‱– */() : this.spr_u201D_;
   }

   public boolean spr_u2013__u2505_/* $VF was: spr–┅ */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u2018_.spr_u251D__u2502_/* $VF was: spr┝│ */();
   }

   public spragn(spreen spreen) {
      this(true, spr_u2031_, spreen);
   }

   private spragn(boolean enabled, long length, spreen source) {
      super();
      this.spr_u2018_ = source;
      this.spr_u203C_ = new sprven();
      this.spr_u201D_ = length;
      this.spr_u2026_ = enabled;
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u2018_.spr_u201D__u2502_/* $VF was: spr”│ */();
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      super.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      if (!this.spr_u2026_) {
         this.spr_u2018_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      int k = j;
      if (this.spr_u201D_ != spr_u2031_) {
         if (this.spr_u203C_.spr_u2594__u2504_/* $VF was: spr▔┄ */() >= this.spr_u201D_) {
            return 0;
         }

         long l;
         if ((l = this.spr_u201D_ - this.spr_u203C_.spr_u2594__u2504_/* $VF was: spr▔┄ */()) < j) {
            k = (int)l;
         }
      }

      int i1;
      if ((i1 = this.spr_u2018_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, k)) > 0) {
         this.spr_u203C_.spr_u2242__u2505_/* $VF was: spr≂┅ */(abyte, i, i1);
      }

      return i1;
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u2018_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public long spr_u257C__u2505_/* $VF was: spr╼┅ */() {
      return this.spr_u203C_.spr_u2594__u2504_/* $VF was: spr▔┄ */();
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u203C_.spr_u2594__u2504_/* $VF was: spr▔┄ */();
   }

   public spragn(spreen spreen, long i) {
      this(true, i, spreen);
      if (i < 0L) {
         throw new IllegalArgumentException("length");
      }
   }

   public spragn(spreen spreen, boolean i) {
      this(i, spr_u2031_, spreen);
   }
}
