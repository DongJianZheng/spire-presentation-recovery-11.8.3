package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class sprrgka extends sprwvn {
   private List spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u21A1__u2510_/* $VF was: spr↡┐ */(Object object, int i) {
      return this.spr_u233B__u2510_/* $VF was: spr⌻┐ */(object, i, this.spr_u201D_.size() - i);
   }

   @Override
   public int spr_u233C__u250D_/* $VF was: spr⌼┍ */(Object object, Comparator comparator) {
      try {
         return sprjgga.spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(this.spr_u201D_.toArray(), 0, this.spr_u201D_.size(), object, comparator);
      } catch (spreica spreica) {
         throw new sprquha(spreica.getMessage());
      }
   }

   @Override
   public void removeAt(int i) {
      if (i >= 0 && i <= this.spr_u201D_.size()) {
         this.spr_u201D_.remove(i);
         this.spr_u2031_++;
      } else {
         throw new sprawja(
            "index", i, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0016A\u001d]XH\rV\f\u0005\u001a@X\u001bE\u0005H\u0005\u0019K\u001c\u0005D\u0018Xf\u0017P\u0016QV")
         );
      }
   }

   @Override
   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      if (i < 0) {
         throw new sprawja("index", i, sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"0\u000fv\u0015q\u00034A=\u0004\"\u0012q\u00159\u0000?AaO"));
      }

      if (j < 0) {
         throw new sprawja("count", j, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */(";D\u0016\u0002\f\u0005\u001a@XI\u001dV\u000b\u0005\fM\u0019KX\u0015V"));
      }

      if (i > this.spr_u201D_.size() - j) {
         throw new sprquha(
            sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0018\u000f5\u0004)A0\u000f5A2\u000e$\u000f%A5\u000eq\u000f>\u0015q\u00054\u000f>\u00154A0A'\u0000=\b5A#\u0000?\u00064A>\u0007q\u0004=\u0004<\u0004?\u0015\"O"
            ),
            "index"
         );
      }

      int k = i;
      int l = i + this.spr_u201D_.size() - 1;

      for (int i1 = k; i1 < l; i1 = k) {
         Object object = this.spr_u201D_.get(k);
         this.spr_u201D_.set(k, this.spr_u201D_.get(l));
         k++;
         this.spr_u201D_.set(l, object);
         l--;
      }

      this.spr_u2031_++;
   }

   @Override
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return false;
   }

   @Override
   public boolean addAll(int i, Collection collection) {
      this.spr_u2031_++;
      return this.spr_u201D_.addAll(i, collection);
   }

   @Override
   public Object get(int i) {
      return this.spr_u201D_.get(i);
   }

   @Override
   public int lastIndexOf(Object object) {
      return this.spr_u201D_.lastIndexOf(object);
   }

   @Override
   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i < this.spr_u201D_.size()) {
         throw new sprawja(
            sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0019U\u0019F\u0011Q\u0001"),
            i,
            sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u0014\"\u0015q\u00034A<\u000e#\u0004q\u00159\u0000?A2\u000e$\u000f%O")
         );
      }

      int j;
      for (int k = j = 0; k < i - this.spr_u201D_.size(); k = j) {
         j++;
         this.spr_u201D_.add(null);
      }
   }

   @Override
   public boolean add(Object object) {
      this.spr_u2031_++;
      return this.spr_u201D_.add(object);
   }

   @Override
   public int indexOf(Object object) {
      return this.spr_u201D_.indexOf(object);
   }

   @Override
   public int spr_u224B__u250D_/* $VF was: spr≋┍ */(Object object, int i) {
      return this.spr_u25A0__u2510_/* $VF was: spr■┐ */(object, i, i + 1);
   }

   @Override
   public boolean addAll(Collection collection) {
      this.spr_u2031_++;
      return this.spr_u201D_.addAll(collection);
   }

   @Override
   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return Math.max(super.spr_u232D__u2507_/* $VF was: spr⌭┇ */(), this.spr_u201D_.size());
   }

   @Override
   public void sort(Comparator comparator) {
      Collections.sort(this.spr_u201D_, comparator);
      this.spr_u2031_++;
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, Object object) {
      if (i >= 0 && i <= this.spr_u201D_.size()) {
         this.spr_u201D_.add(i, object);
         this.spr_u2031_++;
      } else {
         throw new sprawja(
            "index", i, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0016A\u001d]XH\rV\f\u0005\u001a@X\u001bE\u0005H\u0005\u0019K\u001c\u0005D\u0018Xf\u0017P\u0016QV")
         );
      }
   }

   @Override
   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_ instanceof sprwvn ? ((sprwvn)this.spr_u201D_).spr_u201D_/* $VF was: spr” */() : this.spr_u2031_;
   }

   @Override
   public boolean contains(Object object) {
      return this.spr_u201D_.contains(object);
   }

   @Override
   public Object spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u201D_.get(i);
   }

   @Override
   public void spr_u252F__u2510_/* $VF was: spr┯┐ */(int i, sprww sprww) {
      if (sprww == null) {
         throw new sprkyja("c");
      }

      if (i >= 0 && i + sprww.size() <= this.spr_u201D_.size()) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = sprww.iterator(); iterator1.hasNext(); i++) {
            iterator1 = iterator;
            Object object = iterator.next();
            this.spr_u201D_.set(i, object);
         }

         this.spr_u2031_++;
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public void clear() {
      this.spr_u201D_.clear();
      this.spr_u2031_++;
   }

   @Override
   public Object remove(int i) {
      this.spr_u2031_++;
      return this.spr_u201D_.remove(i);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public void spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprww sprww) {
      if (sprww == null) {
         throw new sprkyja("c");
      }

      this.spr_u2122__u250D_/* $VF was: spr™┍ */(this.size(), sprww);
   }

   @Override
   public int spr_u233B__u2510_/* $VF was: spr⌻┐ */(Object object, int i, int j) {
      if (i < 0 || i > this.spr_u201D_.size()) {
         throw new sprawja(
            sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u00150\u0013%(?\u00054\u0019"),
            i,
            sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("<J\u001dVXK\u0017QXV\b@\u001bL\u001e\\XS\u0019I\u0011AXL\u0016A\u001d]V")
         );
      } else if (j < 0) {
         throw new sprawja("count", j, sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"0\u000fv\u0015q\u00034A=\u0004\"\u0012q\u00159\u0000?AaO"));
      } else if (i > this.spr_u201D_.size() - j) {
         throw new sprawja(
            "count",
            sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "+Q\u0019W\f\u0005\u0011K\u001c@\u0000\u0005\u0019K\u001c\u0005\u001bJ\rK\f\u0005\u001cJXK\u0017QXV\b@\u001bL\u001e\\XDXS\u0019I\u0011AXW\u0019K\u001f@V"
            )
         );
      } else {
         return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u201D_.toArray(), object, i, j);
      }
   }

   @Override
   public boolean remove(Object object) {
      this.spr_u2031_++;
      return this.spr_u201D_.remove(object);
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public void spr_u2512__u2510_/* $VF was: spr┒┐ */(Object[] aobject) {
      if (aobject == null) {
         throw new sprkyja("c");
      }

      this.spr_u2020__u2510_/* $VF was: spr†┐ */(this.spr_u201D_.size(), aobject);
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, Object object) {
      this.spr_u201D_.set(i, object);
      this.spr_u2031_++;
   }

   @Override
   public boolean retainAll(Collection collection) {
      this.spr_u2031_++;
      return this.spr_u201D_.retainAll(collection);
   }

   @Override
   public void spr_u2020__u2510_/* $VF was: spr†┐ */(int i, Object[] aobject) {
      if (aobject == null) {
         throw new sprkyja("c");
      }

      if (i >= 0 && i <= this.spr_u201D_.size()) {
         Object[] aobject1 = aobject;
         int j = aobject.length;

         int k;
         for (int l = k = 0; l < j; l = k) {
            Object object = aobject1[k];
            this.spr_u201D_.add(i, object);
            k++;
            i++;
         }

         this.spr_u2031_++;
      } else {
         throw new sprawja(
            "index", i, sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u000f5\u0004)A<\u0014\"\u0015q\u00034Ao\\qQq\u0000?\u0005q]lA\u0012\u000e$\u000f%O")
         );
      }
   }

   @Override
   public int spr_u25A0__u2510_/* $VF was: spr■┐ */(Object object, int i, int j) {
      return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u201D_.toArray(), object, i, j);
   }

   @Override
   public sprtca iterator() {
      return new sprocka(this);
   }

   @Override
   public void spr_u215A__u250C_/* $VF was: spr⅚┌ */(int i, int j, Comparator comparator) {
      if (i < 0) {
         throw new sprawja("index", i, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */(";D\u0016\u0002\f\u0005\u001a@XI\u001dV\u000b\u0005\fM\u0019KX\u0015V"));
      }

      if (j < 0) {
         throw new sprawja("count", j, sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"0\u000fv\u0015q\u00034A=\u0004\"\u0012q\u00159\u0000?AaO"));
      }

      if (i > this.spr_u201D_.size() - j) {
         throw new sprquha(
            sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "l\u0016A\u001d]XD\u0016AXF\u0017P\u0016QXA\u0017\u0005\u0016J\f\u0005\u001c@\u0016J\f@XDXS\u0019I\u0011AXW\u0019K\u001f@XJ\u001e\u0005\u001dI\u001dH\u001dK\fVV"
            ),
            "index"
         );
      }

      List list = this.spr_u201D_.subList(i, j);
      int i1;
      if (comparator == null) {
         i1 = i;
         Collections.sort(list);
      } else {
         Collections.sort(list, comparator);
         i1 = i;
      }

      int k = i1;

      for (int l = k; l < j; l = k) {
         int j1 = k;
         this.spr_u201D_.set(k++, list.get(j1 - i));
      }

      this.spr_u2031_++;
   }

   @Override
   public int spr_u233A__u250D_/* $VF was: spr⌺┍ */(Object object) {
      if (object == null) {
         return -1;
      }

      try {
         return sprjgga.spr_u222D__u203B__uFEFF__u2014_/* $VF was: spr∭※﻿— */(this.spr_u201D_.toArray(), 0, this.spr_u201D_.size(), object);
      } catch (spreica spreica) {
         throw new sprquha(spreica.getMessage());
      }
   }

   @Override
   public Object[] toArray(Object[] aobject) {
      return this.spr_u201D_.toArray(aobject);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      Object[] aobject2 = new Object[this.spr_u201D_.size()];
      boolean flag = true;
      Object[] aobject = aobject2;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_.toArray()), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0, this.spr_u201D_.size()
      );
      ArrayList arraylist = new ArrayList();
      Object[] aobject1 = aobject;
      int i = aobject.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         Object object = aobject1[j];
         j++;
         arraylist.add(object);
      }

      return new sprrgka(arraylist);
   }

   public sprrgka(List list) {
      this.spr_u201D_ = list;
      if (list instanceof sprwvn) {
         this.spr_u2031_ = ((sprwvn)list).spr_u201D_/* $VF was: spr” */();
      }
   }

   @Override
   public ListIterator listIterator(int i) {
      return this.spr_u201D_.listIterator(i);
   }

   @Override
   public sprwvn spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      sprwvn.spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u201D_.size());
      return this.isSynchronized() ? sprwvn.spr_u232E__u2510_/* $VF was: spr⌮┐ */(new sprazja(this, i, j)) : new sprazja(this, i, j);
   }

   @Override
   public sprvvja spr_u2527__u2510_/* $VF was: spr┧┐ */(sprvfia sprvfia) {
      sprvvja copiedArray = sprvvja.spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(sprvfia, this.spr_u201D_.size());
      this.spr_u2509__u2510_/* $VF was: spr┉┐ */(copiedArray);
      return copiedArray;
   }

   @Override
   public sprtca spr_u2121__u2510_/* $VF was: spr℡┐ */(int i, int j) {
      sprwvn.spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u201D_.size());
      return new sprcwja(this, i, j);
   }

   @Override
   public int spr_u3028__u00AC_/* $VF was: spr〨¬ */(Object object) {
      int i = this.spr_u201D_.size();
      this.spr_u201D_.add(object);
      this.spr_u2031_++;
      return i;
   }

   @Override
   public boolean removeAll(Collection collection) {
      this.spr_u2031_++;
      return this.spr_u201D_.removeAll(collection);
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   @Override
   public void spr_u2509__u2510_/* $VF was: spr┉┐ */(sprvvja sprvvja) {
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_.toArray()), 0, sprvvja, 0, this.spr_u201D_.size());
   }

   @Override
   public boolean containsAll(Collection collection) {
      return this.spr_u201D_.containsAll(collection);
   }

   @Override
   public Object[] toArray() {
      return this.spr_u201D_.toArray();
   }

   @Override
   public int spr_u2586__u2510_/* $VF was: spr▆┐ */(int i, int j, Object object, Comparator comparator) {
      try {
         return sprjgga.spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(this.spr_u201D_.toArray(), i, j, object, comparator);
      } catch (spreica spreica) {
         throw new sprquha(spreica.getMessage());
      }
   }

   @Override
   public List subList(int i, int j) {
      return this.spr_u201D_.subList(i, j);
   }

   @Override
   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      Collections.sort(this.spr_u201D_, null);
      this.spr_u2031_++;
   }

   @Override
   public Object set(int i, Object object) {
      this.spr_u2031_++;
      return this.spr_u201D_.set(i, object);
   }

   @Override
   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      if (i < 0 || i > this.spr_u201D_.size()) {
         throw new sprawja(
            "index", i, sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u000f5\u0004)A<\u0014\"\u0015q\u00034Ao\\qQq\u0000?\u0005q]lA\u0012\u000e$\u000f%O")
         );
      }

      if (j < 0) {
         throw new sprawja("count", j, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */(";D\u0016\u0002\f\u0005\u001a@XI\u001dV\u000b\u0005\fM\u0019KX\u0015V"));
      }

      if (i > this.spr_u201D_.size() - j) {
         throw new sprquha(
            sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0018\u000f5\u0004)A0\u000f5A2\u000e$\u000f%A5\u000eq\u000f>\u0015q\u00054\u000f>\u00154A0A'\u0000=\b5A#\u0000?\u00064A>\u0007q\u0004=\u0004<\u0004?\u0015\"O"
            ),
            "index"
         );
      }

      int k;
      for (int l = k = 0; l < j; l = k) {
         k++;
         this.spr_u201D_.remove(i);
      }

      this.spr_u2031_++;
   }

   @Override
   public void spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      this.spr_u201D_.remove(object);
      this.spr_u2031_++;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2023__u2510_/* $VF was: spr‣┐ */(0, sprvvja, i, this.spr_u201D_.size());
   }

   @Override
   public void add(int i, Object object) {
      this.spr_u201D_.add(i, object);
      this.spr_u2031_++;
   }

   @Override
   public boolean isEmpty() {
      return this.spr_u201D_.size() == 0;
   }

   @Override
   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u201D_.size());
   }

   @Override
   public int size() {
      return this.spr_u201D_.size();
   }

   @Override
   public ListIterator listIterator() {
      return this.spr_u201D_.listIterator();
   }

   @Override
   public void spr_u2122__u250D_/* $VF was: spr™┍ */(int i, sprww sprww) {
      if (sprww == null) {
         throw new sprkyja("c");
      }

      if (i >= 0 && i <= this.spr_u201D_.size()) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = sprww.iterator(); iterator1.hasNext(); i++) {
            iterator1 = iterator;
            Object object = iterator.next();
            this.spr_u201D_.add(i, object);
         }

         this.spr_u2031_++;
      } else {
         throw new sprawja(
            "index", i, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0016A\u001d]XH\rV\f\u0005\u001a@X\u001bE\u0005H\u0005\u0019K\u001c\u0005D\u0018Xf\u0017P\u0016QV")
         );
      }
   }

   @Override
   public void spr_u00A7__u250D_/* $VF was: spr§┍ */() {
   }

   @Override
   public void spr_u2023__u2510_/* $VF was: spr‣┐ */(int i, sprvvja sprvvja, int j, int k) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1) {
         throw new sprquha(sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u0014\"\u0015q\t0\u00174A>\u000f=\u0018qPq\u00058\f4\u000f\"\b>\u000f\"O"), "array");
      }

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_.toArray()), i, sprvvja, j, k);
   }
}
