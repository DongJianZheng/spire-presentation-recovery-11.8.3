package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.sprevy;
import com.spire.presentation.packages.sprhaka;
import com.spire.presentation.packages.sprkq;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprrzja;
import com.spire.presentation.packages.sprsva;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;
import java.util.Arrays;
import java.util.Iterator;

@sprrsa
public class sprteka implements sprww, sproq, sprkq {
   private Object[] spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_ = 0;
   private int spr_u201D_;
   private int spr_u2031_ = 0;

   @Override
   public sprtca iterator() {
      return new sprrzja(this);
   }

   public static sprteka spr_u2587__u2446__uFEFF__u2014_/* $VF was: spr▇⑆﻿— */(sprteka sprteka) {
      if (sprteka == null) {
         throw new sprkyja(sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011H\u0005H\u0005"));
      } else {
         return new sprhaka(sprteka);
      }
   }

   public sprteka(int i, float f) {
      this.spr_u201D_ = 0;
      this.spr_u2026_ = 0;
      if (i < 0) {
         throw new sprawja(
            sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u001d\u0017\u001d\u0004\u0015\u0013\u0005"),
            sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */(".X\u0005Y\u0013\u001d\u0001\u001d\u000eR\u000e\u0010\u000eX\u0007\\\u0014T\u0016X@S\u0015P\u0002X\u0012")
         );
      }

      if (f >= 1.0F && f <= 10.0F) {
         Object[] aobject = new Object[i];
         boolean flag = true;
         this.spr_u2018_ = aobject;
         this.spr_u2020_ = (int)(f * 100.0F);
      } else {
         throw new sprawja(
            sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u000e\b\u000b!\u001d\u0004\b\b\u000e"),
            sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1H\u0005H\u0005\u001d\u0007O\u000fJ\u0014U@[\u0001^\u0014R\u0012\u001d\rH\u0013I@_\u0005\u001d\u0002X\u0014J\u0005X\u000e\u001dQ\u0013P\u001d\u0001S\u0004\u001dQ\rN\rL\u001d\tS\u0003Q\u0015N\tK\u0005"
            )
         );
      }
   }

   public <T> T[] spr_u215B__u2109_/* $VF was: spr⅛℉ */(T[] aobject) {
      if (aobject.length < this.spr_u2031_) {
         return (T[])Arrays.copyOf(this.spr_u2018_, this.spr_u2031_, (Class<? extends T[]>)aobject.getClass());
      }

      System.arraycopy(this.spr_u2018_, 0, aobject, 0, this.spr_u2031_);
      if (aobject.length > this.spr_u2031_) {
         aobject[this.spr_u2031_] = null;
      }

      return (T[])aobject;
   }

   public void spr_u232B__u2447__uFEFF__u2014_/* $VF was: spr⌫⑇﻿— */(Object object) {
      this.spr_u2026_++;
      if (this.spr_u2031_ == this.spr_u2018_.length) {
         this.spr_u2595__u2447__uFEFF__u2014_/* $VF was: spr▕⑇﻿— */();
      }

      this.spr_u2018_[this.spr_u201D_] = object;
      this.spr_u201D_ = (this.spr_u201D_ + 1) % this.spr_u2018_.length;
      this.spr_u2031_++;
   }

   public Object spr_u224C__u2546_/* $VF was: spr≌╆ */() {
      this.spr_u2026_++;
      if (this.spr_u2031_ < 1) {
         throw new spreica();
      }

      Object object = this.spr_u2018_[this.spr_u203C_];
      this.spr_u2018_[this.spr_u203C_] = null;
      this.spr_u203C_ = (this.spr_u203C_ + 1) % this.spr_u2018_.length;
      this.spr_u2031_--;
      return object;
   }

   public sprteka() {
      this(32, 2.0F);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2026_++;
      this.spr_u203C_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u201D_ = 0;

      int i;
      for (int j = i = this.spr_u2018_.length - 1; j >= 0; j = i) {
         this.spr_u2018_[i--] = null;
      }
   }

   public Object spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      if (this.spr_u2031_ < 1) {
         throw new spreica();
      } else {
         return this.spr_u2018_[this.spr_u203C_];
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprteka sprteka;
      (sprteka = new sprteka(this.spr_u2018_.length)).spr_u2020_ = this.spr_u2020_;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprteka.spr_u2018_), 0, this.spr_u2018_.length
      );
      sprteka.spr_u203C_ = this.spr_u203C_;
      sprteka.spr_u2031_ = this.spr_u2031_;
      sprteka.spr_u201D_ = this.spr_u201D_;
      return sprteka;
   }

   public void spr_u00A7__u250D_/* $VF was: spr§┍ */() {
      this.spr_u2026_++;
      Object[] aobject1 = new Object[this.spr_u2031_];
      boolean flag = true;
      Object[] aobject = aobject1;
      this.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0);
      this.spr_u2018_ = aobject;
      this.spr_u203C_ = 0;
      this.spr_u201D_ = 0;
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
         && (i == 0 || i < sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */())
         && this.spr_u2031_ <= sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i) {
         int j = this.spr_u2018_.length - this.spr_u203C_;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), this.spr_u203C_, sprvvja, i, Math.min(this.spr_u2031_, j));
         if (this.spr_u2031_ > j) {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), 0, sprvvja, i + j, this.spr_u2031_ - j);
         }
      } else {
         throw new sprquha();
      }
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(Object object) {
      int i = this.spr_u203C_ + this.spr_u2031_;
      int j;
      if (object == null) {
         for (int l = j = this.spr_u203C_; l < i; l = ++j) {
            if (this.spr_u2018_[j % this.spr_u2018_.length] == null) {
               return true;
            }
         }
      } else {
         for (int k = j = this.spr_u203C_; k < i; k = ++j) {
            if (object.equals(this.spr_u2018_[j % this.spr_u2018_.length])) {
               return true;
            }
         }
      }

      return false;
   }

   public sprteka(int i) {
      this(i, 2.0F);
   }

   public sprteka(sprww sprww) {
      this(sprww == null ? 32 : sprww.size());
      if (sprww == null) {
         throw new sprkyja("col");
      }

      Iterator iterator;
      Iterator iterator1 = iterator = sprww.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.spr_u232B__u2447__uFEFF__u2014_/* $VF was: spr⌫⑇﻿— */(object);
      }
   }

   @Override
   public int size() {
      return this.spr_u2031_;
   }

   public static int spr_u2579__u2446__uFEFF__u2014_(sprteka arg0) {
      return arg0.spr_u2026_;
   }

   public static /* synthetic */ int spr_u3028__u2447__uFEFF__u2014_(sprteka arg0) {
        return arg0.spr_u2031_;
    }

   public static /* synthetic */ Object[] spr_u2555__u2446__uFEFF__u2014_(sprteka arg0) {
        return arg0.spr_u2018_;
    }

   public static int spr_u233E__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprteka arg0) {
      int recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   private void spr_u2595__u2447__uFEFF__u2014_() {
      java.lang.Object[] recoveredValue0 = this.spr_u2018_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = this.spr_u2020_;
      int recoveredValue3 = (recoveredValue1 * recoveredValue2);
      int recoveredValue4 = (recoveredValue3 / 100);
      int recoveredValue5 = recoveredValue4;
      java.lang.Object[] recoveredValue6 = this.spr_u2018_;
      int recoveredValue7 = recoveredValue6.length;
      int recoveredValue8 = (recoveredValue7 + 1);
      if (recoveredValue4 >= recoveredValue8) {
         java.lang.Object[] recoveredValue9 = new java.lang.Object[recoveredValue5];
         java.lang.Object[] recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprvvja recoveredValue11 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue10));
         ((com.spire.presentation.packages.sprteka)(this)).copyTo((com.spire.presentation.packages.sprvvja)(recoveredValue11), (int)(0));
         this.spr_u2018_ = recoveredValue10;
         this.spr_u203C_ = 0;
         int recoveredValue12 = this.spr_u203C_;
         int recoveredValue13 = this.spr_u2031_;
         int recoveredValue14 = (recoveredValue12 + recoveredValue13);
         this.spr_u201D_ = recoveredValue14;
         return;
      } else {
         java.lang.Object[] recoveredValue15 = this.spr_u2018_;
         int recoveredValue16 = recoveredValue15.length;
         int recoveredValue17 = (recoveredValue16 + 1);
         int recoveredValue18 = recoveredValue17;
         java.lang.Object[] recoveredValue19 = new java.lang.Object[recoveredValue18];
         java.lang.Object[] recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprvvja recoveredValue21 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue20));
         ((com.spire.presentation.packages.sprteka)(this)).copyTo((com.spire.presentation.packages.sprvvja)(recoveredValue21), (int)(0));
         this.spr_u2018_ = recoveredValue20;
         this.spr_u203C_ = 0;
         int recoveredValue22 = this.spr_u203C_;
         int recoveredValue23 = this.spr_u2031_;
         int recoveredValue24 = (recoveredValue22 + recoveredValue23);
         this.spr_u201D_ = recoveredValue24;
         return;
      }
   }
}
