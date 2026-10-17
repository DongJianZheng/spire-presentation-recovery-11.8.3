package com.spire.presentation.packages;

@sprtea
public class sprlfn extends spreen {
   private long spr_u203C_;
   private spreen spr_u201D_;
   private long spr_u2031_;

   public void spr_u2018__u2505_/* $VF was: spr‘┅ */(long i) {
      this.spr_u203C_ -= i;
      if (this.spr_u203C_ < 0L) {
         throw new IllegalStateException();
      }

      if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u201D_, sprlfn.class) != null) {
         ((sprlfn)this.spr_u201D_).spr_u2018__u2505_/* $VF was: spr‘┅ */(i);
      }
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u201D_.spr_u251D__u2502_/* $VF was: spr┝│ */();
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      this.spr_u201D_.spr_u215C__u2501_/* $VF was: spr⅜━ */(i);
   }

   public sprlfn(spreen spreen) {
      this.spr_u201D_ = spreen;
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return this.spr_u201D_.spr_u2046__u2502_/* $VF was: spr⁆│ */();
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      int k = this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
      this.spr_u2031_ += k;
      return k;
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      this.spr_u201D_.spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u201D_.spr_u201D__u2502_/* $VF was: spr”│ */();
   }

   public long spr_u2021__u2505_/* $VF was: spr‡┅ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u201D_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
      this.spr_u203C_ += j;
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u201D_.spr_u25A6_/* $VF was: spr▦ */();
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      return this.spr_u201D_.spr_u2509__u2502_/* $VF was: spr┉│ */(i, j);
   }
}
