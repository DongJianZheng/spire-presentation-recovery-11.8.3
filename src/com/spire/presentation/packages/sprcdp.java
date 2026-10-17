package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdjy;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvoy;
@sprtea
public class sprcdp<T> {
   private static Object spr_u2020_;
   private Object[] spr_u2026_;
   private static Object[] spr_u203C_;
   private static final int spr_u201D_ = 4;
   private int spr_u2031_;

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u2031_);
   }

   public void spr_u2449__u2521_/* $VF was: spr⑉┡ */(int i, sprcdp sprcdp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprcdp, "list");
      this.spr_u250D__u2529_/* $VF was: spr┍┩ */(i, (T[])sprcdp.spr_u2026_, sprcdp.spr_u2031_);
   }

   public void spr_u2501__u2521_/* $VF was: spr━┡ */(int i, T[] aobject, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u2026_, i, aobject, j, k);
   }

   public sprcdp(T[] aobject) {
      this((T[])aobject, true);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2026_.length;
   }

   public void spr_u2506__u2529_/* $VF was: spr┆┩ */(sprcdp sprcdp) {
      this.spr_u2449__u2521_/* $VF was: spr⑉┡ */(this.spr_u2031_, sprcdp);
   }

   public T[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      Object[] aobject1 = new Object[this.spr_u2031_];
      boolean flag = true;
      Object[] aobject = aobject1;
      System.arraycopy(this.spr_u2026_, 0, aobject, 0, this.spr_u2031_);
      return (T[])aobject;
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         if (i != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }

         sprghha.spr_u201C__u21C6__uFEFF__u2014_/* $VF was: spr“⇆﻿— */(stringbuilder, this.spr_u2026_[i++]);
      }

      return stringbuilder.toString();
   }

   public sprcdp(T[] aobject, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(aobject, "array");
      this.spr_u2031_ = aobject.length;
      if (i) {
         Object[] aobject1 = new Object[this.spr_u2031_];
         boolean flag = true;
         this.spr_u2026_ = aobject1;
         System.arraycopy(aobject, 0, this.spr_u2026_, 0, aobject.length);
      } else {
         this.spr_u2026_ = aobject;
      }
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(this.spr_u2026_, i, j);
   }

   public boolean spr_u253F__u00A9_/* $VF was: spr┿© */(T object) {
      int i;
      if ((i = this.spr_u2328__u2506_/* $VF was: spr⌨┆ */((T)object)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         return true;
      } else {
         return false;
      }
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(T[] aobject, int i) {
      System.arraycopy(this.spr_u2026_, 0, aobject, i, this.spr_u2031_);
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u2026_.length * 0.9);
      if (this.spr_u2031_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u2031_);
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, 0, this.spr_u2031_);
      this.spr_u2031_ = 0;
   }

   public void spr_u2534__u2521_/* $VF was: spr┴┡ */(T[] aobject) {
      this.spr_u215C__u2505_/* $VF was: spr⅜┅ */((T[])aobject, 0);
   }

   public void spr_u2512__u2510_/* $VF was: spr┒┐ */(T[] aobject) {
      this.spr_u2020__u2510_/* $VF was: spr†┐ */(this.spr_u2031_, (T[])aobject);
   }

   public void spr_u2103__u2506_/* $VF was: spr℃┆ */(int i, T object) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2031_ + 1);
      if (i < this.spr_u2031_) {
         System.arraycopy(this.spr_u2026_, i, this.spr_u2026_, i + 1, this.spr_u2031_ - i);
      }

      this.spr_u2026_[i] = object;
      this.spr_u2031_++;
   }

   public static sprcdp spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprcdp(16);
   }

   public int spr_u2328__u2506_/* $VF was: spr⌨┆ */(T object) {
      return this.spr_u21A1__u2510_/* $VF was: spr↡┐ */((T)object, 0);
   }

   public int spr_u21A1__u2510_/* $VF was: spr↡┐ */(T object, int i) {
      return this.spr_u233B__u2510_/* $VF was: spr⌻┐ */((T)object, i, this.spr_u2031_ - i);
   }

   public int spr_u233B__u2510_/* $VF was: spr⌻┐ */(T object, int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u2026_, object, i, j);
   }

   public void spr_u2122__u00AC_/* $VF was: spr™¬ */(T object) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2031_ + 1);
      this.spr_u2026_[this.spr_u2031_++] = object;
   }

   public int spr_u25A0__u2510_/* $VF was: spr■┐ */(T object, int i, int j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u2031_ - 1 - i, j);
      return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u2026_, object, i, j);
   }

   static {
      Object[] aobject = new Object[0];
      boolean flag = true;
      spr_u203C_ = aobject;
   }

   public T spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return (T)this.spr_u2026_[i];
   }

   public sprcdp(sprcdp sprcdp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprcdp, "list");
      this.spr_u2026_ = sprcdp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u2031_ = sprcdp.spr_u2031_;
   }

   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(T object) {
      return this.spr_u2031_ == 0 ? false : this.spr_u2328__u2506_/* $VF was: spr⌨┆ */((T)object) >= 0;
   }

   public void spr_u2020__u2510_/* $VF was: spr†┐ */(int i, T[] aobject) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(aobject, "array");
      this.spr_u250D__u2529_/* $VF was: spr┍┩ */(i, (T[])aobject, aobject.length);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2031_--;
      if (i < this.spr_u2031_) {
         System.arraycopy(this.spr_u2026_, i + 1, this.spr_u2026_, i, this.spr_u2031_ - i);
      }

      this.spr_u2026_[this.spr_u2031_] = spr_u2020_;
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u2031_ -= j;
         if (i < this.spr_u2031_) {
            System.arraycopy(this.spr_u2026_, i + j, this.spr_u2026_, i, this.spr_u2031_ - i);
         }

         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, this.spr_u2031_, j);
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_;
   }

   public sprcdp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("9<*<94.$"));
      Object[] aobject = new Object[i];
      boolean flag = true;
      this.spr_u2026_ = aobject;
   }

   public void spr_u222F__u2506_/* $VF was: spr∯┆ */(int i, T object) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2026_[i] = object;
   }

   public int spr_u00A9__u2529_/* $VF was: spr©┩ */(T object) {
      return this.spr_u224B__u250D_/* $VF was: spr≋┍ */((T)object, this.spr_u2031_ - 1);
   }
   private void spr_u2031__u2510_(int minimumCapacity) {
      if (this.spr_u2026_.length >= minimumCapacity) {
         return;
      }
      int newCapacity = this.spr_u2026_.length == 0 ? 4 : this.spr_u2026_.length * 2;
      if (newCapacity < minimumCapacity) {
         newCapacity = minimumCapacity;
      }
      this.spr_u233E__u2507_(newCapacity);
   }


   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i != this.spr_u2026_.length) {
         sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, "value");
         if (i < this.spr_u2031_) {
            throw new IllegalArgumentException(
               sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tD8\f.\\8O4J4I9\f>M-M>E)U}E.\f1I._}X5M3\f)D8\f>Y/^8B)\f.E'Is!W|<^<A8X8^}B<A8\u0016}Z<@(I")
            );
         }

         if (i > 0) {
            Object[] aobject1 = new Object[i];
            boolean flag = true;
            Object[] aobject = aobject1;
            if (this.spr_u2031_ > 0) {
               System.arraycopy(this.spr_u2026_, 0, aobject, 0, this.spr_u2031_);
            }

            this.spr_u2026_ = aobject;
         } else {
            this.spr_u2026_ = spr_u203C_;
         }
      }
   }

   public sprcdp spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprcdp sprcdp = new sprcdp(j);
      System.arraycopy(this.spr_u2026_, i, sprcdp.spr_u2026_, 0, j);
      sprcdp.spr_u2031_ = j;
      return sprcdp;
   }

   public int spr_u224B__u250D_/* $VF was: spr≋┍ */(T object, int i) {
      return this.spr_u25A0__u2510_/* $VF was: spr■┐ */((T)object, i, i + 1);
   }

   public sprcdp() {
      this.spr_u2026_ = spr_u203C_;
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u2031_) {
               throw new IllegalArgumentException(sprvoy.spr_u2156__u201C_((String)"\u000e5?}=4,84}33>8\"}5/u<49z>5(4)z.*894<$z<4}33,<64>}5;<.?)z1?3=)2s"));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u2031_ - 1, "index"); }



   private /* synthetic */ void spr_u25A0__u2521_(int arg0) {
           sprpop.spr_u232B__u252B_((int)arg0, (int)0, (int)this.spr_u2031_, (String)"index");
       }

   private void spr_u250D__u2529_(int arg0, T[] arg1, int arg2) {
      this.spr_u25A0__u2521_((int)(arg0));
      if (arg2 != 0) {
         int recoveredValue0 = this.spr_u2031_;
         int recoveredValue1 = (recoveredValue0 + arg2);
         this.spr_u2031__u2510_((int)(recoveredValue1));
         int recoveredValue2 = this.spr_u2031_;
         if (arg0 >= recoveredValue2) {
            java.lang.Object[] recoveredValue3 = this.spr_u2026_;
            if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(arg1))) {
               java.lang.Object[] recoveredValue4 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue4), (int)(arg0), (int)(arg2));
               int recoveredValue5 = this.spr_u2031_;
               int recoveredValue6 = (recoveredValue5 + arg2);
               this.spr_u2031_ = recoveredValue6;
               return;
            } else {
               java.lang.Object[] recoveredValue7 = this.spr_u2026_;
               java.lang.Object[] recoveredValue8 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue8), (int)(arg0), (int)(arg0));
               java.lang.Object[] recoveredValue9 = this.spr_u2026_;
               int recoveredValue10 = (arg0 + arg2);
               java.lang.Object[] recoveredValue11 = this.spr_u2026_;
               int recoveredValue12 = (arg0 * 2);
               int recoveredValue13 = this.spr_u2031_;
               int recoveredValue14 = (recoveredValue13 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(recoveredValue10), (java.lang.Object)(recoveredValue11), (int)(recoveredValue12), (int)(recoveredValue14));
               int recoveredValue15 = this.spr_u2031_;
               int recoveredValue16 = (recoveredValue15 + arg2);
               this.spr_u2031_ = recoveredValue16;
               return;
            }
         } else {
            java.lang.Object[] recoveredValue17 = this.spr_u2026_;
            java.lang.Object[] recoveredValue18 = this.spr_u2026_;
            int recoveredValue19 = (arg0 + arg2);
            int recoveredValue20 = this.spr_u2031_;
            int recoveredValue21 = (recoveredValue20 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(arg0), (java.lang.Object)(recoveredValue18), (int)(recoveredValue19), (int)(recoveredValue21));
            java.lang.Object[] recoveredValue22 = this.spr_u2026_;
            if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(arg1))) {
               java.lang.Object[] recoveredValue23 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue23), (int)(arg0), (int)(arg2));
               int recoveredValue24 = this.spr_u2031_;
               int recoveredValue25 = (recoveredValue24 + arg2);
               this.spr_u2031_ = recoveredValue25;
               return;
            } else {
               java.lang.Object[] recoveredValue26 = this.spr_u2026_;
               java.lang.Object[] recoveredValue27 = this.spr_u2026_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue27), (int)(arg0), (int)(arg0));
               java.lang.Object[] recoveredValue28 = this.spr_u2026_;
               int recoveredValue29 = (arg0 + arg2);
               java.lang.Object[] recoveredValue30 = this.spr_u2026_;
               int recoveredValue31 = (arg0 * 2);
               int recoveredValue32 = this.spr_u2031_;
               int recoveredValue33 = (recoveredValue32 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue28), (int)(recoveredValue29), (java.lang.Object)(recoveredValue30), (int)(recoveredValue31), (int)(recoveredValue33));
               int recoveredValue34 = this.spr_u2031_;
               int recoveredValue35 = (recoveredValue34 + arg2);
               this.spr_u2031_ = recoveredValue35;
               return;
            }
         }
      } else {
         return;
      }
   }
}
