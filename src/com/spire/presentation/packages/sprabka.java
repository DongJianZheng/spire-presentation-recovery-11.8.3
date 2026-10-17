package com.spire.presentation.packages;

import java.util.Arrays;
import java.util.Iterator;

@sprrsa
public class sprabka<T> implements sprqq<T>, sprww<T> {
   private int spr_u2018_;
   private int spr_u2020_;
   private Object[] spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private Object spr_u2031_;

   public T[] spr_u215B__u2109_/* $VF was: spr⅛℉ */(T[] aobject) {
      if (aobject.length < this.spr_u2018_) {
         return (T[])Arrays.copyOf(this.spr_u2026_, this.spr_u2018_, (Class<? extends T[]>)aobject.getClass());
      }

      System.arraycopy(this.spr_u2026_, 0, aobject, 0, this.spr_u2018_);
      if (aobject.length > this.spr_u2018_) {
         aobject[this.spr_u2018_] = null;
      }

      return (T[])aobject;
   }

   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(T object) {
      if (object == null) {
         Iterator iterator = ((Iterable<T>)this).iterator();

         while (iterator.hasNext()) {
            if (iterator.next() == null) {
               return true;
            }
         }
      } else {
         for (Object object1 : (Iterable<T>)this) {
            if (object.equals(object1)) {
               return true;
            }
         }
      }

      return false;
   }

   public T spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      if (this.spr_u2018_ == 0) {
         throw new spreica();
      } else {
         return (T)this.spr_u2026_[this.spr_u203C_];
      }
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      if (this.spr_u2018_ < this.spr_u2026_.length * 0.9) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u2018_);
      }
   }

   public sprabka() {
      Object[] aobject = new Object[0];
      boolean flag = true;
      this.spr_u2026_ = aobject;
      this.spr_u2031_ = this;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_;
   }

   public T spr_u224C__u2546_/* $VF was: spr≌╆ */() {
      Object object = this.spr_u2579__u2506_/* $VF was: spr╹┆ */();
      this.spr_u2026_[this.spr_u203C_] = null;
      if (++this.spr_u203C_ == this.spr_u2026_.length) {
         this.spr_u203C_ = 0;
      }

      this.spr_u2018_--;
      this.spr_u2020_++;
      return (T)object;
   }

   public sprugka spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprugka<>(this);
   }

   public sprabka(sprqq<T> sprqq) {
      if (sprqq == null) {
         throw new sprkyja(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("b[mXdWu]nZ"));
      }

      sprgy sprgy = sprqq instanceof sprgy ? (sprgy)sprqq : null;
      int i = sprgy != null ? sprgy.size() : 0;
      Object[] aobject = new Object[i];
      boolean flag = true;
      this.spr_u2026_ = aobject;
      Iterator iterator;
      Iterator iterator1 = iterator = sprqq.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.spr_u232B__u2447__uFEFF__u2014_/* $VF was: spr⌫⑇﻿— */((T)object);
      }

      this.spr_u2031_ = this;
   }

   @Override
   public int size() {
      return this.spr_u2018_;
   }

   public sprabka(int i) {
      if (i < 0) {
         throw new sprawja(sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e1\u001d1\u000e9\u0019)"));
      }

      Object[] aobject = new Object[i];
      boolean flag = true;
      this.spr_u2026_ = aobject;
      this.spr_u2031_ = this;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, 0, this.spr_u2026_.length);
      this.spr_u203C_ = this.spr_u201D_ = this.spr_u2018_ = 0;
      this.spr_u2020_++;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja();
      }

      if ((i & 4294967295L) > (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() & 4294967295L)) {
         throw new sprawja();
      }

      if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < this.spr_u2018_) {
         throw new sprquha();
      }

      if (this.spr_u2018_ != 0) {
         try {
            int j;
            int k = (j = this.spr_u2026_.length) - this.spr_u203C_;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), this.spr_u203C_, sprvvja, i, sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2018_, k)
            );
            if (this.spr_u2018_ > k) {
               sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, sprvvja, i + k, this.spr_u2018_ - k);
            }
         } catch (sprzzja sprzzja) {
            throw new sprquha();
         }
      }
   }

   public void spr_u232B__u2447__uFEFF__u2014_/* $VF was: spr⌫⑇﻿— */(T object) {
      if (this.spr_u2018_ == this.spr_u2026_.length || this.spr_u201D_ == this.spr_u2026_.length) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(this.spr_u2018_, this.spr_u201D_) * 2, 4));
      }

      this.spr_u2026_[this.spr_u201D_] = object;
      if (++this.spr_u201D_ == this.spr_u2026_.length) {
         this.spr_u201D_ = 0;
      }

      this.spr_u2018_++;
      this.spr_u2020_++;
   }

   @Override
   public sprugka<T> iterator() {
      return this.spr_u222D__u00AC_();
   }

   private void spr_u233E__u2507_(int capacity) {
      if (capacity == this.spr_u2026_.length) return;
      if (capacity < this.spr_u2018_) {
         throw new spreica(sprxqr.spr_u2156__u201C_("#\005?\030<\t>\031p\0051\035 \b>"));
      }
      Object[] replacement = new Object[capacity];
      if (this.spr_u2018_ > 0) {
         this.copyTo(sprvvja.spr_u2243__u2158_(replacement), 0);
      }
      this.spr_u2026_ = replacement;
      this.spr_u201D_ = this.spr_u2018_;
      this.spr_u203C_ = 0;
      this.spr_u2020_++;
   }

   public static int spr_u2326__u2447__uFEFF__u2014_(sprabka value) { return value.spr_u2018_; }
   public static Object[] spr_u06E9__u2447__uFEFF__u2014_(sprabka value) { return value.spr_u2026_; }
   public static int spr_u2022__u2447__uFEFF__u2014_(sprabka value) { return value.spr_u2020_; }
   public static int spr_u2155__u2447__uFEFF__u2014_(sprabka value) { return value.spr_u203C_; }

   public com.spire.presentation.packages.sprtca recoveryBridge$0c5be8d1fb2b() {
      com.spire.presentation.packages.sprugka recoveredValue0 = ((com.spire.presentation.packages.sprabka)(this)).spr_u222D__u00AC_();
      return (com.spire.presentation.packages.sprtca)(recoveredValue0);
   }


   public java.util.Iterator recoveryBridge$c05f04ef118d() {
      com.spire.presentation.packages.sprugka recoveredValue0 = ((com.spire.presentation.packages.sprabka)(this)).spr_u222D__u00AC_();
      return (java.util.Iterator)(recoveredValue0);
   }

}
