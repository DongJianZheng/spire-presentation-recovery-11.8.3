package com.spire.presentation.packages;

import java.util.Arrays;
import java.util.Iterator;

@sprrsa
public class sprjeka implements sprww, sproq, sprkq {
   private Object[] spr_u2018_;
   private int spr_u2020_;
   private static final int spr_u2026_ = 16;
   private int spr_u203C_;
   private int spr_u201D_ = -1;
   private int spr_u2031_;

   @Override
   public int size() {
      return this.spr_u2020_;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprjeka sprjeka = new sprjeka(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_));
      sprjeka.spr_u201D_ = this.spr_u201D_;
      sprjeka.spr_u2020_ = this.spr_u2020_;
      return sprjeka;
   }

   public void spr_u252A__u2522_/* $VF was: spr┪┢ */(Object object) {
      this.spr_u2031_++;
      if (this.spr_u203C_ == this.spr_u2020_) {
         this.spr_u2526__u252B_/* $VF was: spr┦┫ */(this.spr_u203C_ * 2);
      }

      this.spr_u2020_++;
      this.spr_u201D_++;
      this.spr_u2018_[this.spr_u201D_] = object;
   }

   @Override
   public sprtca iterator() {
      return new sprcgka(this);
   }

   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(Object object) {
      if (this.spr_u2020_ == 0) {
         return false;
      }

      int i;
      if (object == null) {
         for (int k = i = 0; k < this.spr_u2020_; k = ++i) {
            if (this.spr_u2018_[i] == null) {
               return true;
            }
         }
      } else {
         for (int j = i = 0; j < this.spr_u2020_; j = ++i) {
            if (object.equals(this.spr_u2018_[i])) {
               return true;
            }
         }
      }

      return false;
   }

   public Object spr_u2153__u2506_/* $VF was: spr⅓┆ */() {
      if (this.spr_u201D_ == -1) {
         throw new spreica();
      }

      this.spr_u2031_++;
      Object object = this.spr_u2018_[this.spr_u201D_];
      this.spr_u2018_[this.spr_u201D_] = null;
      this.spr_u2020_--;
      this.spr_u201D_--;
      if (this.spr_u2020_ <= this.spr_u203C_ / 4 && this.spr_u2020_ > 16) {
         this.spr_u2526__u252B_/* $VF was: spr┦┫ */(this.spr_u203C_ / 2);
      }

      return object;
   }

   public sprjeka() {
      Object[] aobject = new Object[16];
      boolean flag = true;
      this.spr_u2018_ = aobject;
      this.spr_u203C_ = 16;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      int j = 0;
      this.spr_u2031_++;

      for (int i = 0; j < this.spr_u2020_; j = i) {
         this.spr_u2018_[i++] = null;
      }

      this.spr_u2020_ = 0;
      this.spr_u201D_ = -1;
   }

   public static sprjeka spr_u2122__u2444__uFEFF__u2014_/* $VF was: spr™⑄﻿— */(sprjeka sprjeka) {
      if (sprjeka == null) {
         throw new sprkyja(sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eV\u001cA\u0016"));
      } else {
         return new sprnbka(sprjeka);
      }
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (i < 0) {
         throw new sprawja("index");
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() <= 1
         && (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() <= 0 || i < sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */())
         && this.spr_u2020_ <= sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i) {
         int j;
         for (int k = j = this.spr_u201D_; k != -1; k = j) {
            Object object = this.spr_u2018_[j];
            int l = this.spr_u2020_ - (j + 1);
            j--;
            sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(object, l + i);
         }
      } else {
         throw new sprquha();
      }
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public sprjeka(sprww sprww) {
      this(sprww == null ? 16 : sprww.size());
      if (sprww == null) {
         throw new sprkyja("col");
      }

      Iterator iterator;
      Iterator iterator1 = iterator = sprww.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.spr_u252A__u2522_/* $VF was: spr┪┢ */(object);
      }
   }

   public sprjeka(int i) {
      if (i < 0) {
         throw new sprawja(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("`8`\"`7e\u0015h&h5`\"p"));
      }

      this.spr_u203C_ = i;
      Object[] aobject = new Object[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2018_ = aobject;
   }

   public Object spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      if (this.spr_u201D_ == -1) {
         throw new spreica();
      } else {
         return this.spr_u2018_[this.spr_u201D_];
      }
   }

   public <T> T[] spr_u215B__u2109_/* $VF was: spr⅛℉ */(T[] aobject) {
      if (aobject.length < this.spr_u2020_) {
         Object[] aobject1 = Arrays.copyOf(this.spr_u2018_, this.spr_u2020_, (Class<? extends Object[]>)aobject.getClass());
         sprjgga.spr_u2476__u203B__uFEFF__u2014_/* $VF was: spr⑶※﻿— */(aobject1);
         return (T[])aobject1;
      }

      System.arraycopy(this.spr_u2018_, 0, aobject, 0, this.spr_u2020_);
      if (aobject.length > this.spr_u2020_) {
         aobject[this.spr_u2020_] = null;
      }

      sprjgga.spr_u2476__u203B__uFEFF__u2014_/* $VF was: spr⑶※﻿— */(aobject);
      return (T[])aobject;
   }

   public static int spr_u00AE__u2446__uFEFF__u2014_(sprjeka arg0) {
      return arg0.spr_u2031_;
   }

   private void spr_u2526__u252B_(int arg0) {
      int var3;
      Object[] var10000 = new Object[var3 = Math.max(arg0, 16)];
      boolean var10002 = true;
      Object[] var2 = var10000;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(this.spr_u2018_), 0, sprvvja.spr_u2243__u2158_(var2), 0, this.spr_u2020_);
      this.spr_u203C_ = var3;
      this.spr_u2018_ = var10000;
   }

   public static java.lang.Object[] spr_u2585__u2444__uFEFF__u2014_(com.spire.presentation.packages.sprjeka arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u2018_;
      return recoveredValue0;
   }

   public static int spr_u232B__u2446__uFEFF__u2014_(com.spire.presentation.packages.sprjeka arg0) {
      int recoveredValue0 = arg0.spr_u2020_;
      return recoveredValue0;
   }

   public static int spr_u2023__u2446__uFEFF__u2014_(com.spire.presentation.packages.sprjeka arg0) {
      int recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
