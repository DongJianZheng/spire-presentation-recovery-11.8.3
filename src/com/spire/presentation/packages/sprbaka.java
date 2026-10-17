package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class sprbaka<T> extends sprvrx<T> {
   private List<T> spr_u201D_;
   private int spr_u2031_;

   @Override
   public boolean spr_u251A__u00AC_(java.lang.Object bridgeArgument0) {
      T object = (T) bridgeArgument0;

      if (object == null) {
         int j;
         for (int k = j = 0; k < this.spr_u201D_.size(); k = ++j) {
            if (this.spr_u201D_.get(j) == null) {
               return true;
            }
         }

         return false;
      } else {
         int i;
         for (int l = i = 0; l < this.spr_u201D_.size(); l = ++i) {
            if (this.spr_u201D_.get(i).equals(object)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean add(T object) {
      this.spr_u2031_++;
      return this.spr_u201D_.add((T)object);
   }

   @Override
   public int spr_u233C__u250D_/* $VF was: spr⌼┍ */(T object, Comparator<T> comparator) {
      return sprjgga.spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(this.spr_u201D_.toArray(), 0, this.spr_u201D_.size(), object, comparator);
   }

   @Override
   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      Collections.sort(this.spr_u201D_, null);
      this.spr_u2031_++;
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, T object) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      if (i == this.spr_u201D_.size()) {
         throw new sprawja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("KEiEvAoAi\u0004uEvA!\u0004rJ\u007fAc"));
      }

      this.spr_u201D_.set(i, (T)object);
      this.spr_u2031_++;
   }

   @Override
   public T set(int i, T object) {
      this.spr_u2031_++;
      return this.spr_u201D_.set(i, (T)object);
   }

   public static <T> void spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx<T> sprdnx) {
      if (sprdnx == null) {
         throw new sprkyja(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("vgoes"));
      }
   }

   @Override
   public void spr_u2523__u2584_/* $VF was: spr┣▄ */(sprucha<T> sprucha) {
      if (sprucha == null) {
         throw new sprkyja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("GtIkEiMhKu"));
      }

      Collections.sort(this.spr_u201D_, new sprrbka(this, sprucha));
      this.spr_u2031_++;
   }

   @Override
   public int size() {
      return this.spr_u201D_.size();
   }

   @Override
   public boolean addAll(Collection<? extends T> collection) {
      this.spr_u2031_++;
      return this.spr_u201D_.addAll(collection);
   }

   @Override
   public void sort(Comparator<? super T> comparator) {
      Collections.sort(this.spr_u201D_, comparator);
      this.spr_u2031_++;
   }

   @Override
   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      if (j > 0) {
         int k;
         for (int l = k = 0; l < j; l = k) {
            k++;
            this.spr_u201D_.remove(i);
         }

         this.spr_u2031_++;
      }
   }

   @Override
   public int spr_u2557__u00A9_/* $VF was: spr╗© */(T object) {
      return this.spr_u201D_.indexOf(object);
   }

   @Override
   public int spr_u224B__u250D_/* $VF was: spr≋┍ */(T object, int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u201D_.toArray(), object, i, i + 1);
   }

   @Override
   public boolean containsAll(Collection<?> collection) {
      return this.spr_u201D_.containsAll(collection);
   }

   @Override
   public sprfaka<T> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprfaka<>(this);
   }

   @Override
   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      int k = i;
      int l = i + j - 1;

      for (int i1 = k; i1 < l; i1 = k) {
         Object object = this.spr_u201D_.get(k);
         this.spr_u201D_.set(k, this.spr_u201D_.get(l));
         k++;
         this.spr_u201D_.set(l, (T)object);
         l--;
      }

      this.spr_u2031_++;
   }

   @Override
   public int spr_u2586__u2510_/* $VF was: spr▆┐ */(int i, int j, T object, Comparator<T> comparator) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      return sprjgga.spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(this.spr_u201D_.toArray(), i, j, object, comparator);
   }

   public sprbaka(int i) {
      if (i < 0) {
         throw new sprawja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("tzVzI~P~V;JzI~\u001e;GzTzGrPb"));
      }

      this.spr_u201D_ = new ArrayList<>(i);
   }

   @Override
   public boolean retainAll(Collection<?> collection) {
      this.spr_u2031_++;
      return this.spr_u201D_.retainAll(collection);
   }

   @Override
   public ListIterator listIterator() {
      return this.spr_u201D_.listIterator();
   }

   @Override
   public List<T> subList(int i, int j) {
      return this.spr_u201D_.subList(i, j);
   }

   @Override
   public ListIterator listIterator(int i) {
      return this.spr_u201D_.listIterator(i);
   }

   @Override
   public boolean spr_u21AE__u2585_/* $VF was: spr↮▅ */(sprdnx<T> sprdnx) {
      int j = 0;
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);

      for (int i = 0; j < this.spr_u201D_.size(); j = ++i) {
         if (!sprdnx.spr_u203B__u2585_/* $VF was: spr※▅ */(this.spr_u201D_.get(i))) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return false;
   }

   @Override
   public <T1> T1[] toArray(T1[] aobject) {
      return (T1[])this.spr_u201D_.toArray(aobject);
   }

   @Override
   public void spr_u2513__u2584_/* $VF was: spr┓▄ */(int i, sprqq<T> sprqq) {
      if (sprqq == null) {
         throw new sprkyja(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("etjwcxrriu"));
      }

      if (i >= 0 && (i & 4294967295L) <= (this.spr_u201D_.size() & 4294967295L)) {
         int j = i;
         if (sprqq == this) {
            Object[] aobject2 = new Object[this.size()];
            boolean flag = true;
            Object[] aobject = aobject2;
            this.spr_u2534__u2521_/* $VF was: spr┴┡ */((T[])aobject);
            Object[] aobject1 = aobject;
            int k = aobject.length;

            int l;
            for (int i1 = l = 0; i1 < k; i1 = l) {
               Object object = aobject1[l];
               this.spr_u201D_.add(j, (T)object);
               l++;
               j++;
            }
         } else {
            Iterator iterator;
            for (Iterator iterator1 = iterator = sprqq.iterator(); iterator1.hasNext(); j++) {
               iterator1 = iterator;
               Object object1 = iterator.next();
               this.spr_u201D_.add(j, (T)object1);
            }
         }

         this.spr_u2031_++;
      } else {
         throw new sprawja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("KEiEvAoAi\u0004uEvA!\u0004rJ\u007fAc"));
      }
   }

   @Override
   public Object[] toArray() {
      return this.spr_u201D_.toArray();
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   @Override
   public int spr_u253C__u2584_/* $VF was: spr┼▄ */(int i, int j, sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      int k;
      int l = k = i - j + 1;
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(k, j);
      return this.spr_u2446__u2585_/* $VF was: spr⑆▅ */(l, j, sprdnx);
   }

   @Override
   public int spr_u233B__u2510_/* $VF was: spr⌻┐ */(T object, int i, int j) {
      if (i < 0) {
         throw new sprawja(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kgigvcoci&ugvc!&rh\u007fcc"));
      } else if (j < 0) {
         throw new sprawja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("KEiEvAoAi\u0004uEvA!\u0004xKnJo"));
      } else if ((i & 4294967295L) + (j & 4294967295L) > (this.spr_u201D_.size() & 4294967295L)) {
         throw new sprawja(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kgigvcoci&ugvc!&rh\u007fcc&zh\u007f&xinho&~~xc~b;j~h|rs&t`;jruo"));
      } else {
         return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u201D_.toArray(), object, i, j);
      }
   }

   @Override
   public void spr_u2534__u2521_/* $VF was: spr┴┡ */(T[] aobject) {
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_.toArray()), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0, this.spr_u201D_.size()
      );
   }

   @Override
   public int spr_u251E__u2585_/* $VF was: spr┞▅ */(int i, int j, sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      return this.spr_u2122__u2584_/* $VF was: spr™▄ */(i, j, sprdnx);
   }

   @Override
   public int indexOf(Object object) {
      return this.spr_u201D_.indexOf(object);
   }

   @Override
   public void spr_u3028__u00AC_(java.lang.Object bridgeArgument0) {
      T object = (T) bridgeArgument0;

      this.spr_u201D_.add((T)object);
      this.spr_u2031_++;
   }

   @Override
   public void clear() {
      this.spr_u201D_.clear();
      this.spr_u2031_++;
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, T object) {
      this.spr_u201D_.add(i, (T)object);
      this.spr_u2031_++;
   }

   @Override
   public boolean spr_u2555__u2525_/* $VF was: spr╕┥ */() {
      return false;
   }

   @Override
   public int spr_u2507__u2585_/* $VF was: spr┇▅ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      int i = 0;
      int j = 0;
      int k1 = i = 0;

      while (true) {
         if (k1 >= this.spr_u201D_.size()) {
            k1 = i;
            break;
         }

         if (sprdnx.spr_u203B__u2585_/* $VF was: spr※▅ */(this.spr_u201D_.get(i))) {
            k1 = i;
            break;
         }

         k1 = ++i;
      }

      if (k1 == this.spr_u201D_.size()) {
         return 0;
      }

      this.spr_u2031_++;

      for (int l = j = i + 1; l < this.spr_u201D_.size(); l = ++j) {
         if (!sprdnx.spr_u203B__u2585_/* $VF was: spr※▅ */(this.spr_u201D_.get(j))) {
            this.spr_u201D_.set(i++, this.spr_u201D_.get(j));
         }
      }

      int k;
      if (j - i > 0) {
         for (int i1 = k = 0; i1 < j - i; i1 = k) {
            List list = this.spr_u201D_;
            int j1 = this.spr_u201D_.size();
            k++;
            list.remove(j1 - 1);
         }
      }

      return j - i;
   }

   public sprbaka() {
      this.spr_u201D_ = new ArrayList<>();
   }

   @Override
   public int spr_u21A1__u2510_/* $VF was: spr↡┐ */(T object, int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return sprvvja.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u201D_.toArray(), object, i, this.spr_u201D_.size() - i);
   }

   @Override
   public com.spire.presentation.packages.sprvrx<T> spr_u2516__u2584_(com.spire.presentation.packages.sprdnx<T> arg0) {
      com.spire.presentation.packages.sprbaka.spr_u2512__u2585_((com.spire.presentation.packages.sprdnx)(arg0));
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u232D__u2585_((com.spire.presentation.packages.sprdnx<T>)(arg0));
      return (com.spire.presentation.packages.sprvrx<T>)((com.spire.presentation.packages.sprvrx)(recoveredValue0));
   }

   @Override
   public void spr_u2500__u2584_(com.spire.presentation.packages.sprqq<T> arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprged.spr_u2156__u201C_((java.lang.String)(("etjwcxrriu"))))));
         throw recoveredValue3;
      }
      this.spr_u2155__u2584_((com.spire.presentation.packages.sprqq<T>)(arg0));
      int recoveredValue4 = ((com.spire.presentation.packages.sprbaka)(this)).spr_u2031_;
      int recoveredValue5 = (recoveredValue4 + 1);
      ((com.spire.presentation.packages.sprbaka)(this)).spr_u2031_ = recoveredValue5;
      return;
   }

   @Override
   public T remove(int i) {
      this.spr_u2031_++;
      return this.spr_u201D_.remove(i);
   }

   @Override
   public boolean spr_u2503__u2584_/* $VF was: spr┃▄ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      return this.spr_u2122__u2584_/* $VF was: spr™▄ */(0, this.spr_u201D_.size(), sprdnx) != -1;
   }

   @Override
   public T get(int i) {
      return this.spr_u201D_.get(i);
   }

   @Override
   public int spr_u2508__u2584_/* $VF was: spr┈▄ */(int i, sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2122__u2584_/* $VF was: spr™▄ */(i, this.spr_u201D_.size() - i, sprdnx);
   }

   public sprbaka(sprqq<T> sprqq) {
      if (sprqq == null) {
         throw new sprkyja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("GtHwAxPrKu"));
      }

      this.spr_u201D_ = new ArrayList<>();
      this.spr_u2155__u2584_/* $VF was: spr⅕▄ */(sprqq);
   }

   @Override
   public int spr_u233A__u250D_/* $VF was: spr⌺┍ */(T object) {
      return sprjgga.spr_u222D__u203B__uFEFF__u2014_/* $VF was: spr∭※﻿— */(this.spr_u201D_.toArray(), 0, this.spr_u201D_.size(), object);
   }

   @Override
   public Object spr_u2557__u2525_/* $VF was: spr╗┥ */() {
      return this;
   }

   @Override
   public boolean spr_u2527__u00AC_(java.lang.Object bridgeArgument0) {
      T object = (T) bridgeArgument0;

      int i;
      if ((i = this.spr_u2557__u00A9_/* $VF was: spr╗© */((T)object)) != -1) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
      }

      return i != -1;
   }

   @Override
   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if ((i & 4294967295L) < (this.spr_u201D_.size() & 4294967295L)) {
         throw new sprawja();
      }

      int j;
      for (int k = j = 0; k < i - this.spr_u201D_.size(); k = j) {
         j++;
         this.spr_u201D_.add(null);
      }
   }

   @Override
   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u201D_.size();
   }

   @Override
   public void spr_u215A__u250C_/* $VF was: spr⅚┌ */(int i, int j, Comparator<T> comparator) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      List list = this.spr_u201D_.subList(i, j);
      int l = 0;
      Collections.sort(list, comparator);

      for (int k = 0; l < j; l = k) {
         this.spr_u201D_.set(i + k, (T)list.get(k++));
      }

      this.spr_u2031_++;
   }

   @Override
   public int spr_u25A0__u2510_/* $VF was: spr■┐ */(T object, int i, int j) {
      if (i < 0) {
         throw new sprawja("index", i, sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("rh\u007fcc&ru;h~azrrp~"));
      } else if (j < 0) {
         throw new sprawja("count", j, sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("xKnJo\u0004rW;J~CzPrR~"));
      } else if (i - j + 1 < 0) {
         throw new sprawja(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("xinh\u007f"), j, sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("GtQuP;Mh\u0004oKt\u0004wEiC~"));
      } else {
         return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u201D_.toArray(), object, i, j);
      }
   }

   @Override
   public int spr_u2530__u2585_/* $VF was: spr┰▅ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      return this.spr_u2122__u2584_/* $VF was: spr™▄ */(0, this.spr_u201D_.size(), sprdnx);
   }

   @Override
   public void spr_u2512__u2510_/* $VF was: spr┒┐ */(T[] aobject) {
      if (aobject == null) {
         throw new sprkyja(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("etjwcxrriu"));
      }

      Object[] aobject1 = aobject;
      int i = aobject.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         Object object = aobject1[j];
         j++;
         this.spr_u3028__u00AC_/* $VF was: spr〨¬ */((T)object);
      }

      this.spr_u2031_++;
   }

   @Override
   public int spr_u2328__u2584_/* $VF was: spr⌨▄ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      return this.spr_u2446__u2585_/* $VF was: spr⑆▅ */(0, this.spr_u201D_.size(), sprdnx);
   }

   @Override
   public boolean removeAll(Collection<?> collection) {
      this.spr_u2031_++;
      return this.spr_u201D_.removeAll(collection);
   }

   @Override
   public void spr_u2501__u2521_/* $VF was: spr━┡ */(int i, T[] aobject, int j, int k) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, k);
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_.toArray()), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), j, k);
   }

   @Override
   public <TOutput> sprvrx<TOutput> spr_u2102__u2584_/* $VF was: sprℂ▄ */(sprcvja<T, TOutput> sprcvja) {
      if (sprcvja == null) {
         throw new sprkyja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("xKuR~VoAi"));
      }

      sprvrx sprvrx = new sprvrx(this.spr_u201D_.size());

      int i;
      for (int j = i = 0; j < this.spr_u201D_.size(); j = i) {
         Object[] aobject = sprvrx.spr_u2550__u2584_/* $VF was: spr═▄ */(sprvrx);
         int k = i;
         Object object = sprcvja.spr_u203B__u2585_/* $VF was: spr※▅ */(this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i));
         i++;
         aobject[k] = object;
      }

      sprvrx.spr_uFEFF__u2014__u2585_/* $VF was: spr﻿—▅ */(sprvrx, this.spr_u201D_.size());
      return sprvrx;
   }

   @Override
   public boolean remove(Object object) {
      this.spr_u2031_++;
      return this.spr_u201D_.remove(object);
   }

   @Override
   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() <= 1 && sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) == 0) {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_.toArray()), 0, sprvvja, i, this.spr_u201D_.size());
      } else {
         throw new sprquha(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gitz\u007f;knuo&yc;|~tt&yghc\u007f&zh\u007f&houawc;brk~hoothzj\u0016\fKgigvcoci&ugvc!&ztigb"));
      }
   }

   @Override
   public int lastIndexOf(Object object) {
      return this.spr_u201D_.size() == 0 ? -1 : sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u201D_.toArray(), object, this.spr_u201D_.size() - 1, this.spr_u201D_.size());
   }

   public sprbaka(List<T> list) {
      super(list.size());
      Iterator iterator;
      Iterator iterator1 = iterator = list.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         super.spr_u3028__u00AC_/* $VF was: spr〨¬ */((T)object);
      }

      this.spr_u201D_ = list;
   }

   @Override
   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u201D_.size());
   }

   @Override
   public void spr_u2521__u00AC_(java.lang.Object[] bridgeArgument0, int i) {
      T[] aobject = (T[]) bridgeArgument0;

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_.toArray()), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), i, this.spr_u201D_.size()
      );
   }

   @Override
   public int spr_u322D__u20DF__u2584_/* $VF was: spr㈭⃟▄ */(int i, sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2446__u2585_/* $VF was: spr⑆▅ */(0, i + 1, sprdnx);
   }

   @Override
   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.size());
   }

   @Override
   public T spr_u2514__u2584_/* $VF was: spr└▄ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      int i;
      return (i = this.spr_u2122__u2584_/* $VF was: spr™▄ */(0, this.spr_u201D_.size(), sprdnx)) != -1 ? this.spr_u201D_.get(i) : null;
   }

   @Override
   public com.spire.presentation.packages.sprvrx<T> spr_u2327__u2510_(int arg0, int arg1) {
      this.spr_u254B__u2584_((int)(arg0), (int)(arg1));
      java.lang.Object[] recoveredValue0 = new java.lang.Object[arg1];
      java.lang.Object[] recoveredValue1 = recoveredValue0;
      java.util.List recoveredValue2 = this.spr_u201D_;
      java.lang.Object[] recoveredValue3 = ((java.util.List)(recoveredValue2)).toArray();
      com.spire.presentation.packages.sprvvja recoveredValue4 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue3));
      com.spire.presentation.packages.sprvvja recoveredValue5 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue4), (int)(arg0), (com.spire.presentation.packages.sprvvja)(recoveredValue5), (int)(0), (int)(arg1));
      com.spire.presentation.packages.sprvrx recoveredValue8 = new com.spire.presentation.packages.sprvrx((java.lang.Object[])(((java.lang.Object[])(recoveredValue1))), (int)(arg1), (com.spire.presentation.packages.sprjfka)(null));
      return (com.spire.presentation.packages.sprvrx<T>)((com.spire.presentation.packages.sprvrx)(recoveredValue8));
   }

   @Override
   public boolean contains(Object object) {
      if (object == null) {
         int j;
         for (int k = j = 0; k < this.spr_u201D_.size(); k = ++j) {
            if (this.get(j) == null) {
               return true;
            }
         }

         return false;
      } else {
         int i;
         for (int l = i = 0; l < this.spr_u201D_.size(); l = ++i) {
            if (this.get(i).equals(object)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      if (i >= 0 && (i & 4294967295L) < (this.spr_u201D_.size() & 4294967295L)) {
         this.spr_u201D_.remove(i);
         this.spr_u2031_++;
      } else {
         throw new sprawja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("KEiEvAoAi\u0004uEvA!\u0004rJ\u007fAc"));
      }
   }

   @Override
   public sprsvja<T> spr_u3027__u2584_/* $VF was: spr〧▄ */() {
      return new sprsvja<>(this);
   }

   @Override
   public boolean addAll(int i, Collection<? extends T> collection) {
      this.spr_u2031_++;
      return this.spr_u201D_.addAll(i, collection);
   }

   @Override
   public boolean isEmpty() {
      return this.size() != 0;
   }

   @Override
   public void spr_u3028__u2584_/* $VF was: spr〨▄ */(sprpaka<T> sprpaka) {
      if (sprpaka == null) {
         throw new sprkyja("action");
      }

      int i;
      for (int j = i = 0; j < this.spr_u201D_.size(); j = i) {
         sprpaka.spr_u203B__u2585_/* $VF was: spr※▅ */(this.spr_u201D_.get(i++));
      }
   }

   @Override
   public T spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u201D_.get(i);
   }

   @Override
   public void add(int i, T object) {
      this.spr_u2031_++;
      this.spr_u201D_.add(i, (T)object);
   }

   @Override
   public T spr_u257C__u2584_/* $VF was: spr╼▄ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      int i;
      return (i = this.spr_u2446__u2585_/* $VF was: spr⑆▅ */(0, this.spr_u201D_.size(), sprdnx)) == -1 ? null : this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   
       private /* synthetic */ void spr_u2515__u2521_(int arg0) {
           if (arg0 < 0 || ((long)arg0 & 0xFFFFFFFFL) > ((long)this.spr_u201D_.size() & 0xFFFFFFFFL)) {
               throw new sprawja(sprskea.spr_u2156__u201C_((String)"KEiEvAoAi\u0004uEvA!\u0004rJ\u007fAc"));
           }
       }

   private void spr_u254B__u2584_(int arg0, int arg1) {
      if (arg0 < 0) {
         throw new sprawja(sprged.spr_u2156__u201C_("Kgigvcoci&ugvc!&rh\u007fcc"));
      } else if (arg1 < 0) {
         throw new sprawja(sprskea.spr_u2156__u201C_("KEiEvAoAi\u0004uEvA!\u0004xKnJo"));
      } else if (((long)arg0 & 4294967295L) + ((long)arg1 & 4294967295L) > ((long)this.spr_u201D_.size() & 4294967295L)) {
         throw new sprquha(sprged.spr_u2156__u201C_("rh\u007fcc&zh\u007f&xinho&~~xc~b;j~h|rs&t`;jruo"));
      }
   }

   private int spr_u2122__u2584_(int arg0, int arg1, sprdnx<T> arg2) {
      int var4 = arg0 + arg1;

      int var5;
      for(int var10000 = var5 = arg0; var10000 < var4; var10000 = var5) {
         if (arg2.spr_u203B__u2585_(this.spr_u201D_.get(var5))) {
            return var5;
         }

         ++var5;
      }

      return -1;
   }

   private int spr_u2446__u2585_(int arg0, int arg1, sprdnx<T> arg2) {
      int var4 = arg0 + arg1;

      while(var4 != arg0) {
         --var4;
         if (arg2.spr_u203B__u2585_(this.spr_u201D_.get(var4))) {
            return var4;
         }
      }

      return -1;
   }

   private void spr_u2155__u2584_(com.spire.presentation.packages.sprqq<T> arg0) {
      java.util.Iterator recoveredValue0 = ((java.lang.Iterable)(arg0)).iterator();
      java.util.Iterator recoveredValue1 = recoveredValue0;
      java.util.Iterator recoveredValue2 = (java.util.Iterator)(recoveredValue0);
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue1)).next();
            java.lang.Object recoveredValue6 = recoveredValue5;
            ((com.spire.presentation.packages.sprbaka)(this)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue6));
            java.util.Iterator recoveredValue7 = (java.util.Iterator)(recoveredValue1);
            recoveredValue2 = recoveredValue7;
            continue looprecoveredValue3;
         }
      }
   }

   private com.spire.presentation.packages.sprvrx<T> spr_u232D__u2585_(com.spire.presentation.packages.sprdnx<T> arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = ((com.spire.presentation.packages.sprbaka)(this)).size();
         if (recoveredValue5 >= recoveredValue7) {
            return (com.spire.presentation.packages.sprvrx<T>)((com.spire.presentation.packages.sprvrx)(recoveredValue2));
         } else {
            java.util.List recoveredValue8 = ((com.spire.presentation.packages.sprbaka)(this)).spr_u201D_;
            java.lang.Object recoveredValue9 = ((java.util.List)(recoveredValue8)).get((int)(recoveredValue4));
            boolean recoveredValue10 = ((com.spire.presentation.packages.sprdnx)(arg0)).spr_u203B__u2585_((java.lang.Object)(recoveredValue9));
            if ((recoveredValue10 ? 1 : 0) == 0) {
               int recoveredValue11 = recoveredValue4 + (1);
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue4 = recoveredValue12;
               recoveredValue5 = recoveredValue13;
               continue looprecoveredValue6;
            } else {
               java.util.List recoveredValue14 = ((com.spire.presentation.packages.sprbaka)(this)).spr_u201D_;
               java.lang.Object recoveredValue15 = ((java.util.List)(recoveredValue14)).get((int)(recoveredValue4));
               ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue15));
               int recoveredValue16 = recoveredValue4 + (1);
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(recoveredValue16);
               recoveredValue4 = recoveredValue17;
               recoveredValue5 = recoveredValue18;
               continue looprecoveredValue6;
            }
         }
      }
   }

   public java.util.Iterator recoveryBridge$c05f04ef118d() {
      com.spire.presentation.packages.sprfaka recoveredValue0 = ((com.spire.presentation.packages.sprbaka)(this)).spr_u222D__u00AC_();
      return (java.util.Iterator)(recoveredValue0);
   }

   public com.spire.presentation.packages.sprtca recoveryBridge$0c5be8d1fb2b() {
      com.spire.presentation.packages.sprfaka recoveredValue0 = ((com.spire.presentation.packages.sprbaka)(this)).spr_u222D__u00AC_();
      return (com.spire.presentation.packages.sprtca)(recoveredValue0);
   }

   public com.spire.presentation.packages.sprtca iterator() { return (com.spire.presentation.packages.sprtca) recoveryBridge$0c5be8d1fb2b(); }

}
