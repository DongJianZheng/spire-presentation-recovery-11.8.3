package com.spire.presentation.packages;

import java.util.Arrays;
import java.util.Iterator;

@sprrsa
public class sprnfka<T> implements sprqq<T>, sprww<T> {
   private Object[] spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private static final int spr_u2031_ = 16;

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      if (this.spr_u2026_ != null && this.spr_u203C_ < this.spr_u2026_.length * 0.9) {
         this.spr_u2026_ = Arrays.copyOf(this.spr_u2026_, this.spr_u203C_);
      }

      this.spr_u201D_++;
   }

   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(T object) {
      return this.spr_u2026_ != null && sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u2026_, object, 0, this.spr_u203C_) != -1;
   }

   public Object[] spr_u2541__u2539_/* $VF was: spr╁┹ */() {
      return this.spr_u2026_;
   }

   public void spr_u252A__u2522_/* $VF was: spr┪┢ */(T object) {
      if (this.spr_u2026_ == null || this.spr_u203C_ == this.spr_u2026_.length) {
         if (this.spr_u2026_ == null) {
            Object[] aobject = new Object[16];
            boolean flag = true;
            this.spr_u2026_ = aobject;
         }

         this.spr_u2026_ = Arrays.copyOf(this.spr_u2026_, this.spr_u203C_ == 0 ? 16 : 2 * this.spr_u203C_);
      }

      this.spr_u201D_++;
      this.spr_u2026_[this.spr_u203C_++] = object;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2026_ != null) {
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, 0, this.spr_u2026_.length);
      }

      this.spr_u203C_ = 0;
      this.spr_u201D_++;
   }

   public sprnfka() {
   }

   public T spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      if (this.spr_u203C_ == 0) {
         throw new spreica();
      } else {
         return (T)this.spr_u2026_[this.spr_u203C_ - 1];
      }
   }

   public void spr_u2521__u00AC_(java.lang.Object[] bridgeArgument0, int i) {
      T[] aobject = (T[]) bridgeArgument0;

      if (aobject == null) {
         throw new sprkyja("array");
      }

      if (i < 0) {
         throw new sprawja("idx");
      }

      if (i >= aobject.length) {
         throw new sprawja("idx");
      }

      if (this.spr_u203C_ - i > aobject.length) {
         throw new sprquha("idx");
      }

      if (this.spr_u2026_ != null) {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), i, this.spr_u203C_);
         sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(aobject, i, this.spr_u203C_);
      }
   }

   public <T> T[] spr_u215B__u2109_/* $VF was: spr⅛℉ */(T[] aobject) {
      if (aobject.length >= this.spr_u203C_) {
         this.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0);
         return (T[])aobject;
      } else {
         sprvvja sprvvja = com.spire.presentation.packages.sprvvja.spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(aobject.getClass().getComponentType()), this.spr_u203C_);
         this.copyTo(sprvvja, 0);
         return (T[])((Object[])sprvvja.spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja));
      }
   }

   public T spr_u2153__u2506_/* $VF was: spr⅓┆ */() {
      if (this.spr_u203C_ == 0) {
         throw new spreica();
      }

      this.spr_u201D_++;
      Object object = this.spr_u2026_[--this.spr_u203C_];
      this.spr_u2026_[this.spr_u203C_] = null;
      return (T)object;
   }

   public sprnfka(sprgy<T> sprgy) {
      if (sprgy == null) {
         throw new sprkyja(sprwry.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"R-Q$^5T.S"));
      }

      if (sprgy != null) {
         this.spr_u203C_ = sprgy.size();
         Object[] aobject = new Object[this.spr_u203C_];
         boolean flag = true;
         this.spr_u2026_ = aobject;
         sprgy.spr_u2521__u00AC_/* $VF was: spr┡¬ */(this.spr_u2026_, 0);
      }
   }

   @Override
   public int size() {
      return this.spr_u203C_;
   }

   public sprhcka<T> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprhcka<>(this);
   }

   public sprnfka(sprqq<T> sprqq) {
      if (sprqq == null) {
         throw new sprkyja(sprveda.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fK\fB\u0003S\tH\u000e"));
      }

      Iterator iterator;
      Iterator iterator1 = iterator = sprqq.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.spr_u252A__u2522_/* $VF was: spr┪┢ */((T)object);
      }
   }

   public sprnfka(int i) {
      if (i < 0) {
         throw new sprawja(sprwry.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\\1\\\"T5D"));
      }

      Object[] aobject = new Object[i];
      boolean flag = true;
      this.spr_u2026_ = aobject;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      try {
         if (sprvvja == null) {
            throw new sprkyja();
         }

         if (this.spr_u2026_ != null) {
            if (i < 0) {
               throw new sprawja("idx");
            }

            if (i >= this.spr_u203C_) {
               throw new sprawja("idx");
            }

            if (this.spr_u203C_ - i > sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */()) {
               throw new sprquha("idx");
            }

            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, sprvvja, i, this.spr_u203C_);
            sprvvja.spr_u232B__u244A__uFEFF__u2014_/* $VF was: spr⌫⑊﻿— */(sprvvja, i, this.spr_u203C_);
         }
      } catch (sprzzja sprzzja) {
         throw new sprquha();
      }
   }

   public static int spr_u322C__u20DD__u2446__uFEFF__u2014_(sprnfka arg0) {
      return arg0.spr_u201D_;
   }
   @Override
   public sprtca<T> iterator() {
      return this.spr_u222D__u00AC_();
   }

   public static int spr_u25A5__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprnfka arg0) {
      int recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   public static java.lang.Object[] spr_u2030__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprnfka arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }
}
