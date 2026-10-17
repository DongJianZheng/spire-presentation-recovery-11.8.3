package com.spire.presentation.packages;

@sprtea
public class sprdsp implements Cloneable {
   private Object[] spr_u2026_;
   private int spr_u203C_;
   private int[] spr_u201D_;
   private static final int spr_u2031_ = 16;

   public void spr_u253A__u2529_/* $VF was: spr┺┩ */(int i, Object object) {
      if (this.spr_u203C_ > 0 && i <= this.spr_u201D_[this.spr_u203C_ - 1]) {
         throw new IllegalStateException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001%3`<!&5/`9(%5&$j\"/`-2/!>%8`>(+.j-+8j+/9j6+,?%j)$`&)94d"));
      }

      this.spr_u25A5__u2529_/* $VF was: spr▥┩ */(this.spr_u203C_, i, object);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_;
   }

   public int spr_u3020__u2526_/* $VF was: spr〠┦ */(Object object) {
      return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u2026_, object, 0, this.spr_u203C_);
   }

   public sprdsp(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a!8!'%>%8`$!'%p`#.#4#!&\u0003+0+##43"));
      }

      int[] aint = new int[i];
      boolean flag1 = true;
      this.spr_u201D_ = aint;
      Object[] aobject = new Object[i];
      boolean flag = true;
      this.spr_u2026_ = aobject;
   }

   public void spr_u00A7__u250D_/* $VF was: spr§┍ */() {
      this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u203C_);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u201D_.length;
   }

   public int spr_u3181__u2522_/* $VF was: sprㆁ┢ */(int i) {
      int j;
      return (j = sprkpp.spr_u257A__u252B_/* $VF was: spr╺┫ */(this.spr_u201D_, 0, this.spr_u203C_, i)) >= 0 ? j : -1;
   }

   public sprdsp() {
      int[] aint = new int[16];
      boolean flag1 = true;
      this.spr_u201D_ = aint;
      Object[] aobject = new Object[16];
      boolean flag = true;
      this.spr_u2026_ = aobject;
   }

   public void spr_u222B__u2514_/* $VF was: spr∫└ */(int i, Object object) {
      int j;
      if ((j = sprkpp.spr_u257A__u252B_/* $VF was: spr╺┫ */(this.spr_u201D_, 0, this.spr_u203C_, i)) >= 0) {
         throw new IllegalArgumentException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */(".5:,##+4/"));
      }

      this.spr_u25A5__u2529_/* $VF was: spr▥┩ */(~j, i, object);
   }

   public boolean spr_u2534__u2522_/* $VF was: spr┴┢ */(int i) {
      return this.spr_u3181__u2522_/* $VF was: sprㆁ┢ */(i) >= 0;
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(Object object) {
      return this.spr_u3020__u2526_/* $VF was: spr〠┦ */(object) >= 0;
   }

   public com.spire.presentation.packages.sprdsp spr_u2590__u2529_() {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprdsp)(this)).spr_u201C__u2503_();
      com.spire.presentation.packages.sprdsp recoveredValue1 = (com.spire.presentation.packages.sprdsp)(recoveredValue0);
      com.spire.presentation.packages.sprdsp recoveredValue2 = recoveredValue1;
      recoveredValue2.spr_u203C_ = 0;
      int[] recoveredValue3 = this.spr_u201D_;
      int recoveredValue4 = recoveredValue3.length;
      int[] recoveredValue5 = new int[recoveredValue4];
      recoveredValue2.spr_u201D_ = recoveredValue5;
      java.lang.Object[] recoveredValue6 = this.spr_u2026_;
      int recoveredValue7 = recoveredValue6.length;
      java.lang.Object[] recoveredValue8 = new java.lang.Object[recoveredValue7];
      recoveredValue2.spr_u2026_ = recoveredValue8;
      return (com.spire.presentation.packages.sprdsp)(recoveredValue2);
   }

   public void spr_u2557__u251F_/* $VF was: spr╗┟ */(int i, Object object) {
      if (i >= 0 && i < this.spr_u203C_) {
         this.spr_u2026_[i] = object;
      } else {
         throw new IllegalArgumentException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a!8!'%>%8`$!'%p`#..%2"));
      }
   }

   public void spr_u258B__u2514_/* $VF was: spr▋└ */(int i) {
      int j;
      if ((j = this.spr_u3181__u2522_/* $VF was: sprㆁ┢ */(i)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(j);
      }
   }

   public Object spr_u2534_/* $VF was: spr┴ */(int i) {
      int j;
      return (j = this.spr_u3181__u2522_/* $VF was: sprㆁ┢ */(i)) >= 0 ? this.spr_u2026_[j] : null;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u203C_ = 0;
      int[] aint = new int[16];
      boolean flag1 = true;
      this.spr_u201D_ = aint;
      Object[] aobject = new Object[16];
      boolean flag = true;
      this.spr_u2026_ = aobject;
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      if (i >= 0 && i < this.spr_u203C_) {
         this.spr_u203C_--;
         if (i < this.spr_u203C_) {
            System.arraycopy(this.spr_u201D_, i + 1, this.spr_u201D_, i, this.spr_u203C_ - i);
            System.arraycopy(this.spr_u2026_, i + 1, this.spr_u2026_, i, this.spr_u203C_ - i);
         }

         this.spr_u201D_[this.spr_u203C_] = 0;
         this.spr_u2026_[this.spr_u203C_] = null;
      } else {
         throw new IllegalArgumentException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a!8!'%>%8`$!'%p`#..%2"));
      }
   }

   public Object[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u252B__u2529_/* $VF was: spr┫┩ */(int i) {
      return this.spr_u3181__u2522_/* $VF was: sprㆁ┢ */(i) >= 0;
   }

   public Object spr_u253C__u250D_/* $VF was: spr┼┍ */(int i) {
      if (i >= 0 && i < this.spr_u203C_) {
         return this.spr_u2026_[i];
      } else {
         throw new IllegalArgumentException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a!8!'%>%8`$!'%p`#..%2"));
      }
   }

   public int[] spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      return this.spr_u201D_;
   }

   public void spr_u222F__u2506_/* $VF was: spr∯┆ */(int i, Object object) {
      int j;
      if ((j = sprkpp.spr_u257A__u252B_/* $VF was: spr╺┫ */(this.spr_u201D_, 0, this.spr_u203C_, i)) >= 0) {
         this.spr_u2026_[j] = object;
      } else {
         this.spr_u25A5__u2529_/* $VF was: spr▥┩ */(~j, i, object);
      }
   }

   public int spr_u2153__u2326_/* $VF was: spr⅓⌦ */(int i) {
      if (i >= 0 && i < this.spr_u203C_) {
         return this.spr_u201D_[i];
      } else {
         throw new IllegalArgumentException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a!8!'%>%8`$!'%p`#..%2"));
      }
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }
   private void spr_u2031__u2510_(int minimumCapacity) {
      int newCapacity = this.spr_u201D_.length == 0 ? 16 : this.spr_u201D_.length * 2;
      if (newCapacity < minimumCapacity) {
         newCapacity = minimumCapacity;
      }
      this.spr_u233E__u2507_(newCapacity);
   }


   public void spr_u233E__u2507_(int arg0) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprdsp)(this)).spr_u201D_;
      int recoveredValue1 = recoveredValue0.length;
      if (arg0 == recoveredValue1) {
         return;
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.sprdsp)(this)).spr_u203C_;
         if (!(arg0 >= recoveredValue2)) {
            java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkpl.spr_u2156__u201C_((java.lang.String)(("\u001a!8!'%>%8`$!'%p`<!&5/"))))));
            throw recoveredValue6;
         }
         if (!(arg0 <= 0)) {
            int[] recoveredValue7 = new int[arg0];
            int[] recoveredValue8 = recoveredValue7;
            java.lang.Object[] recoveredValue9 = new java.lang.Object[arg0];
            java.lang.Object[] recoveredValue10 = recoveredValue9;
            int recoveredValue11 = ((com.spire.presentation.packages.sprdsp)(this)).spr_u203C_;
            if (recoveredValue11 <= 0) {
               ((com.spire.presentation.packages.sprdsp)(this)).spr_u201D_ = recoveredValue8;
               ((com.spire.presentation.packages.sprdsp)(this)).spr_u2026_ = recoveredValue10;
               return;
            } else {
               int[] recoveredValue12 = ((com.spire.presentation.packages.sprdsp)(this)).spr_u201D_;
               int recoveredValue13 = ((com.spire.presentation.packages.sprdsp)(this)).spr_u203C_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue8), (int)(0), (int)(recoveredValue13));
               java.lang.Object[] recoveredValue14 = ((com.spire.presentation.packages.sprdsp)(this)).spr_u2026_;
               int recoveredValue15 = ((com.spire.presentation.packages.sprdsp)(this)).spr_u203C_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(0), (java.lang.Object)(recoveredValue10), (int)(0), (int)(recoveredValue15));
               ((com.spire.presentation.packages.sprdsp)(this)).spr_u201D_ = recoveredValue8;
               ((com.spire.presentation.packages.sprdsp)(this)).spr_u2026_ = recoveredValue10;
               return;
            }
         }
         int[] recoveredValue16 = new int[16];
         ((com.spire.presentation.packages.sprdsp)(this)).spr_u201D_ = recoveredValue16;
         java.lang.Object[] recoveredValue17 = new java.lang.Object[16];
         ((com.spire.presentation.packages.sprdsp)(this)).spr_u2026_ = recoveredValue17;
         return;
      }
   }

   private void spr_u25A5__u2529_(int arg0, int arg1, Object arg2) {
      if (this.spr_u203C_ == this.spr_u201D_.length) {
         this.spr_u2031__u2510_(this.spr_u203C_ + 1);
      }

      if (arg0 < this.spr_u203C_) {
         System.arraycopy(this.spr_u201D_, arg0, this.spr_u201D_, arg0 + 1, this.spr_u203C_ - arg0);
         System.arraycopy(this.spr_u2026_, arg0, this.spr_u2026_, arg0 + 1, this.spr_u203C_ - arg0);
      }

      this.spr_u201D_[arg0] = arg1;
      this.spr_u2026_[arg0] = arg2;
      ++this.spr_u203C_;
   }
}
