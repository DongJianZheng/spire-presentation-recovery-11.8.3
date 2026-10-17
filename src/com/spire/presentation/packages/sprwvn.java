package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

@sprrsa
public class sprwvn implements sprvz, List {
   private Object[] spr_u2020_;
   private int spr_u2026_;
   private static Object[] spr_u203C_;
   private static final int spr_u201D_ = 4;
   private int spr_u2031_;

   private void spr_u2031__u2510_/* $VF was: spr‱┐ */(int capacity) {
      if (capacity < 0) throw new OutOfMemoryError();
      if (this.spr_u2020_.length >= capacity) return;
      int next = this.spr_u2020_.length + this.spr_u2020_.length / 2 + 8;
      if (next < capacity) next = capacity;
      this.spr_u2020_ = Arrays.copyOf(this.spr_u2020_, next);
   }

   private void spr_u2595__u2018_/* $VF was: spr▕‘ */(int index, int count) {
      if (count > 0) {
         System.arraycopy(this.spr_u2020_, index, this.spr_u2020_, index + count, this.spr_u2026_ - index);
      } else if (count < 0) {
         int remove = -count;
         System.arraycopy(this.spr_u2020_, index + remove, this.spr_u2020_, index, this.spr_u2026_ - index - remove);
         Arrays.fill(this.spr_u2020_, this.spr_u2026_ - remove, this.spr_u2026_, null);
      }
   }

      private sprwvn(com.spire.presentation.packages.sprvvja arg0, int arg1, int arg2) {
      super();
      if (arg2 != 0) {
         java.lang.Object[] recoveredValue0 = new java.lang.Object[arg2];
         this.spr_u2020_ = recoveredValue0;
         java.lang.Object[] recoveredValue1 = ((com.spire.presentation.packages.sprwvn)(this)).spr_u2020_;
         com.spire.presentation.packages.sprvvja recoveredValue2 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
         com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue2), (int)(0), (int)(arg2));
         this.spr_u2026_ = arg2;
         return;
      } else {
         java.lang.Object[] recoveredValue3 = new java.lang.Object[4];
         this.spr_u2020_ = recoveredValue3;
         java.lang.Object[] recoveredValue4 = ((com.spire.presentation.packages.sprwvn)(this)).spr_u2020_;
         com.spire.presentation.packages.sprvvja recoveredValue5 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue4));
         com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue5), (int)(0), (int)(arg2));
         this.spr_u2026_ = arg2;
         return;
      }
   }


   public int spr_u233B__u2510_/* $VF was: spr⌻┐ */(Object object, int i, int j) {
      if (i < 0 || i > this.spr_u2026_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(
            sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("2f `5[/v$j"), i, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("y,X0\u001d-R7\u001d0M&^*[:\u001d5\\/T'\u001d*S'X;\u0013")
         );
      }

      if (j < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("count", j, sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q |ffap$2-w2aaf)s/2q<"));
      }

      if (i > this.spr_u2026_ - j) {
         throw new sprawja("count", spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("n7\\1IcT-Y&Ec\\-Yc^,H-IcY,\u001d-R7\u001d0M&^*[:\u001d\"\u001d5\\/T'\u001d1\\-Z&\u0013"));
      } else {
         return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u2020_, object, i, j);
      }
   }

   @Override
   public Object set(int i, Object object) {
      Object object1 = this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      this.spr_u2500__u00AC_/* $VF was: spr─¬ */(i, object);
      return object1;
   }

   @Override
   public boolean addAll(Collection collection) {
      return this.addAll(this.spr_u2026_, collection);
   }

   public void spr_u2509__u2510_/* $VF was: spr┉┐ */(sprvvja sprvvja) {
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, sprvvja, 0, this.spr_u2026_);
   }

   public static void spr_u2030__u250D_/* $VF was: spr‰┍ */(int i, int j, int k) {
      if (i < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("index", i, sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q |ffap$2-w2aaf)s/2q<"));
      }

      if (j < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("count", j, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\"SdIc_&\u001d/X0NcI+\\-\u001ds\u0013"));
      }

      if (i > k - j) {
         throw new sprquha(sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b|%w92 |%2\"}4|52%}a|.fav$|.f$2 27s-{%23s/u$2.taw-w,w/f2<"), "index");
      }
   }

   @Override
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return false;
   }

   @Override
   public ListIterator listIterator() {
      return new sprjaka(this, 0);
   }

   public void spr_u00A7__u250D_/* $VF was: spr§┍ */() {
      this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u2026_);
   }

   public static sprvz spr_uFE3B__u2510_/* $VF was: spr︻┐ */(sprvz sprvz) {
      if (sprvz == null) {
         throw new sprkyja("list");
      } else {
         return sprvz.isSynchronized() ? sprvz : new sprrfka(sprvz);
      }
   }

   @Override
   public sprtca iterator() {
      return new sprocka(this);
   }

   @Override
   public void add(int i, Object object) {
      this.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, object);
   }

   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      Arrays.sort(this.spr_u2020_, 0, this.spr_u2026_, sprhzja.spr_u203C_);
      this.spr_u2031_++;
   }

   @Override
   public boolean removeAll(Collection collection) {
      if (collection == null) {
         throw new sprkyja("c");
      }

      int i = this.size();
      Iterator iterator;
      Iterator iterator1 = iterator = collection.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.spr_u2527__u00AC_/* $VF was: spr┧¬ */(object);
      }

      return i != this.size();
   }

   @Override
   public boolean retainAll(Collection collection) {
      if (collection == null) {
         throw new sprkyja("c");
      }

      int i = this.size();
      Object[] aobject;
      int j = (aobject = this.toArray()).length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         Object object = aobject[k];
         if (!collection.contains(object)) {
            this.remove(object);
         }
      }

      return i != this.size();
   }

   public sprvvja spr_u2527__u2510_/* $VF was: spr┧┐ */(sprvfia sprvfia) {
      sprvvja sprvvja = com.spire.presentation.packages.sprvvja.spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(sprvfia, this.spr_u2026_);
      this.spr_u2509__u2510_/* $VF was: spr┉┐ */(sprvvja);
      return sprvvja;
   }

   public static sprvz spr_u2120__u250C_/* $VF was: spr℠┌ */(sprvz sprvz) {
      if (sprvz == null) {
         throw new sprkyja("list");
      } else {
         return sprvz.spr_u233E__u00A9_/* $VF was: spr⌾© */() ? sprvz : new sprhbka(sprvz);
      }
   }

   @Override
   public ListIterator listIterator(int i) {
      if (i >= 0 && i <= this.size()) {
         return new sprjaka(this, i);
      } else {
         throw new IndexOutOfBoundsException(new StringBuilder().insert(0, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("t-Y&Ey\u001d")).append(i).toString());
      }
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(this.spr_u2020_, 0, this.spr_u2026_);
      this.spr_u2031_++;
   }

   public sprtca spr_u2121__u2510_/* $VF was: spr℡┐ */(int i, int j) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2026_);
      return new sprcwja(this, i, j);
   }

   @Override
   public int size() {
      return this.spr_u2026_;
   }

   public static sprwvn spr_u257D__u2510_/* $VF was: spr╽┐ */(sprvz sprvz) {
      if (sprvz == null) {
         throw new sprkyja("list");
      }

      sprwvn sprwvn = sprvz instanceof sprwvn ? (sprwvn)sprvz : null;
      if (sprwvn != null) {
         return sprwvn;
      }

      sprwvn = new sprlfka(sprvz);
      return sprvz.isSynchronized() ? spr_u232E__u2510_/* $VF was: spr⌮┐ */(sprwvn) : sprwvn;
   }

   @Override
   public int spr_u3028__u00AC_/* $VF was: spr〨¬ */(Object object) {
      if (this.spr_u2020_.length <= this.spr_u2026_) {
         this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2026_ + 1);
      }

      this.spr_u2020_[this.spr_u2026_] = object;
      this.spr_u2031_++;
      return this.spr_u2026_++;
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, Object object) {
      if (i < 0 || i > this.spr_u2026_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("index", i, sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b|%w92,g2fap$2\u007f/a\"as/va.|2\u0002}4|5<"));
      }

      this.spr_u2595__u2018_/* $VF was: spr▕‘ */(i, 1);
      this.spr_u2020_[i] = object;
      this.spr_u2026_++;
      this.spr_u2031_++;
   }

   public static sprvz spr_u232B__u250D_/* $VF was: spr⌫┍ */(sprvz sprvz) {
      if (sprvz == null) {
         throw new sprkyja("list");
      } else {
         return sprvz.spr_u232B__u00A9_/* $VF was: spr⌫© */() ? sprvz : new sprgeka(sprvz);
      }
   }

   public sprwvn spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2026_);
      return this.isSynchronized() ? spr_u232E__u2510_/* $VF was: spr⌮┐ */(new sprazja(this, i, j)) : new sprazja(this, i, j);
   }

   @Override
   public void spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      int i;
      if ((i = this.indexOf(object)) > -1) {
         this.removeAt(i);
      }

      this.spr_u2031_++;
   }

   static {
      Object[] aobject = new Object[0];
      boolean flag = true;
      spr_u203C_ = aobject;
   }

   public void spr_u252F__u2510_/* $VF was: spr┯┐ */(int i, sprww sprww) {
      if (sprww == null) {
         throw new sprkyja("c");
      }

      if (i >= 0 && i + sprww.size() <= this.spr_u2026_) {
         sprww.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), i);
         this.spr_u2031_++;
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public boolean isEmpty() {
      return this.size() == 0;
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public static sprwvn spr_u2446__u250D_/* $VF was: spr⑆┍ */(Object object, int i) {
      sprwvn sprwvn = new sprwvn(i);

      int j;
      for (int k = j = 0; k < i; k = j) {
         j++;
         sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprwvn;
   }

   public static sprwvn spr_u2503__u2510_/* $VF was: spr┃┐ */(List list) {
      return list == null ? null : new sprrgka(list);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2023__u2510_/* $VF was: spr‣┐ */(0, sprvvja, i, this.spr_u2026_);
   }

   @Override
   public void clear() {
      sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2020_, 0, this.spr_u2026_);
      this.spr_u2026_ = 0;
      this.spr_u2031_++;
   }

   public void spr_u2020__u2510_/* $VF was: spr†┐ */(int i, Object[] aobject) {
      if (aobject == null) {
         throw new sprkyja("c");
      }

      if (i < 0 || i > this.spr_u2026_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("index", i, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nS'X;\u001d.H0Ic_&\u001d}\u0000c\rc\\-Yc\u0001~\u001d\u0000R6S7\u0013"));
      }

      int j;
      if ((j = aobject.length) > 0) {
         if (this.spr_u2020_.length < this.spr_u2026_ + j) {
            this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2026_ + j);
         }

         if (i < this.spr_u2026_) {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), i + j, this.spr_u2026_ - i
            );
         }

         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), i);
         this.spr_u2026_ += aobject.length;
         this.spr_u2031_++;
      }
   }

   public int spr_u224B__u250D_/* $VF was: spr≋┍ */(Object object, int i) {
      return this.spr_u25A0__u2510_/* $VF was: spr■┐ */(object, i, i + 1);
   }

   public int spr_u233A__u250D_/* $VF was: spr⌺┍ */(Object object) {
      if (object == null) {
         return -1;
      }

      try {
         return sprjgga.spr_u222D__u203B__uFEFF__u2014_/* $VF was: spr∭※﻿— */(this.spr_u2020_, 0, this.spr_u2026_, object);
      } catch (spreica spreica) {
         throw new sprquha(spreica.getMessage());
      }
   }

   @Override
   public int indexOf(Object object) {
      return this.spr_u21A1__u2510_/* $VF was: spr↡┐ */(object, 0);
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public void spr_u215A__u250C_/* $VF was: spr⅚┌ */(int i, int j, Comparator comparator) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2026_);
      Arrays.sort(this.spr_u2020_, i, i + j, comparator);
   }

   @Override
   public Object get(int i) {
      return this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public boolean spr_u2513__u2510_/* $VF was: spr┓┐ */(Object object, int i, int j) {
      return this.spr_u233B__u2510_/* $VF was: spr⌻┐ */(object, i, j) > -1;
   }

   @Override
   public boolean add(Object object) {
      int i = this.size();
      this.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      return this.size() != i;
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, Object object) {
      if (i < 0 || i >= this.spr_u2026_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("index", i, sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("[/v$ja{22-w2aaf)s/2q2.`a\u007f.`$25z |a}32$c4s-25}af)wa~(a52\"}4|5<"));
      }

      this.spr_u2020_[i] = object;
      this.spr_u2031_++;
   }

   @Override
   public Object[] toArray(Object[] aobject) {
      if (aobject.length <= this.size()) {
         Object[] aobject1 = new Object[this.size()];
         boolean flag = true;
         aobject = aobject1;
      }

      this.spr_u2509__u2510_/* $VF was: spr┉┐ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject));
      return aobject;
   }

   public static sprwvn spr_u232C__u2510_/* $VF was: spr⌬┐ */(sprwvn sprwvn) {
      if (sprwvn == null) {
         throw new sprkyja("list");
      } else {
         return sprwvn.spr_u233E__u00A9_/* $VF was: spr⌾© */() ? sprwvn : new sprxbka(sprwvn);
      }
   }

   @Override
   public boolean contains(Object object) {
      return this.spr_u233B__u2510_/* $VF was: spr⌻┐ */(object, 0, this.spr_u2026_) > -1;
   }

   public int spr_u233C__u250D_/* $VF was: spr⌼┍ */(Object object, Comparator comparator) {
      try {
         return sprjgga.spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(this.spr_u2020_, 0, this.spr_u2026_, object, comparator);
      } catch (spreica spreica) {
         throw new sprquha(spreica.getMessage());
      }
   }

   public void spr_u2023__u2510_/* $VF was: spr‣┐ */(int i, sprvvja sprvvja, int j, int k) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1) {
         throw new sprquha(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eH0IcU\"K&\u001d,S/Dc\fcY*P&S0T,S0\u0013"), "array");
      }

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), i, sprvvja, j, k);
   }

   public static sprwvn spr_u232E__u2510_/* $VF was: spr⌮┐ */(sprwvn sprwvn) {
      if (sprwvn == null) {
         throw new sprkyja("list");
      } else {
         return sprwvn.isSynchronized() ? sprwvn : new sprngka(sprwvn);
      }
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i < this.spr_u2026_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(
            sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002s1s\"{5k"), i, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eH0Ic_&\u001d.R1XcI+\\-\u001d R6S7\u0013")
         );
      }

      if (i > 0) {
         this.spr_u2020_ = Arrays.copyOf(this.spr_u2020_, i);
      } else {
         Object[] aobject = new Object[4];
         boolean flag = true;
         this.spr_u2020_ = aobject;
      }
   }

      private sprwvn(int arg0, boolean arg1) {
      super();
      if (!((arg1 ? 1 : 0) == 0)) {
         this.spr_u2020_ = null;
         return;
      }
      java.lang.IllegalStateException recoveredValue3 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprdab.spr_u2156__u201C_((java.lang.String)(("\u0014a$2\u0000`3s8^(a5:(|5;"))))));
      throw recoveredValue3;
   }


      public sprwvn(int arg0, boolean arg1, com.spire.presentation.packages.sprvdka arg2) {
      this((int)(arg0), (boolean)(arg1));
      return;
   }


      public sprwvn(int arg0) {
      super();
      if (arg0 >= 0) {
         if (arg0 != 0) {
            java.lang.Object[] recoveredValue0 = new java.lang.Object[arg0];
            this.spr_u2020_ = recoveredValue0;
            return;
         } else {
            int recoveredValue1 = 4;
            java.lang.Object[] recoveredValue2 = new java.lang.Object[recoveredValue1];
            this.spr_u2020_ = recoveredValue2;
            return;
         }
      } else {
         java.lang.String recoveredValue3 = "\"s1s\"{5k";
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprdab.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
         java.lang.Integer recoveredValue5 = java.lang.Integer.valueOf((int)(arg0));
         java.lang.String recoveredValue6 = "\u0017U&\u001d*S*I*\\/\u001d \\3\\ T7Dc^\"SdIc_&\u001d0P\"Q/X1\u001d7U\"ScG&O,\u0013";
         java.lang.String recoveredValue7 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
         com.spire.presentation.packages.sprwvn.spr_u2026__u2510_((java.lang.String)(recoveredValue4), (java.lang.Object)(recoveredValue5), (java.lang.String)(recoveredValue7));
         if (arg0 != 0) {
            java.lang.Object[] recoveredValue8 = new java.lang.Object[arg0];
            this.spr_u2020_ = recoveredValue8;
            return;
         } else {
            int recoveredValue9 = 4;
            java.lang.Object[] recoveredValue10 = new java.lang.Object[recoveredValue9];
            this.spr_u2020_ = recoveredValue10;
            return;
         }
      }
   }


   public static void spr_u2026__u2510_/* $VF was: spr…┐ */(String s, Object object, String s1) {
      throw new sprawja(s, object, s1);
   }

   @Override
   public boolean remove(Object object) {
      int i = this.size();
      this.spr_u2527__u00AC_/* $VF was: spr┧¬ */(object);
      return this.size() != i;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public Object[] toArray() {
      Object[] aobject1 = new Object[this.spr_u2026_];
      boolean flag = true;
      Object[] aobject = aobject1;
      this.spr_u2509__u2510_/* $VF was: spr┉┐ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject));
      return aobject;
   }

   @Override
   public boolean addAll(int i, Collection collection) {
      if (collection == null) {
         throw new sprkyja("c");
      }

      int j = i;
      int k = this.size();

      Iterator iterator;
      for (Iterator iterator1 = iterator = collection.iterator(); iterator1.hasNext(); j++) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.spr_u2328__u00A9_/* $VF was: spr⌨© */(j, object);
      }

      return k != this.size();
   }

   public static List spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn sprwvn) {
      ArrayList arraylist = new ArrayList();
      int i;
      if (sprwvn != null) {
         for (int j = i = 0; j < sprwvn.size(); j = i) {
            arraylist.add(sprwvn.get(i++));
         }
      }

      return arraylist;
   }

   public int spr_u2586__u2510_/* $VF was: spr▆┐ */(int i, int j, Object object, Comparator comparator) {
      try {
         return sprjgga.spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(this.spr_u2020_, i, j, object, comparator);
      } catch (spreica spreica) {
         throw new sprquha(spreica.getMessage());
      }
   }

   @Override
   public Object spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      if (i < 0 || i >= this.spr_u2026_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(
            "index",
            i,
            spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("t-Y&EcT0\u001d/X0NcI+\\-\u001ds\u001d,OcP,O&\u001d7U\"ScR1\u001d&L6\\/\u001d7RcI+XcQ*N7\u001d R6S7\u0013")
         );
      }

      return this.spr_u2020_[i];
   }

   @Override
   public boolean containsAll(Collection collection) {
      for (Object object : collection) {
         if (!this.contains(object)) {
            return false;
         }
      }

      return true;
   }

   public int spr_u25A0__u2510_/* $VF was: spr■┐ */(Object object, int i, int j) {
      return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u2020_, object, i, j);
   }

   public void spr_u2122__u250D_/* $VF was: spr™┍ */(int i, sprww sprww) {
      if (sprww == null) {
         throw new sprkyja("c");
      }

      if (i < 0 || i > this.spr_u2026_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("index", i, sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b|%w92,g2fap$2\u007f/a\"as/va.|2\u0002}4|5<"));
      }

      int j;
      if ((j = sprww.size()) > 0) {
         if (this.spr_u2020_.length < this.spr_u2026_ + j) {
            this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2026_ + j);
         }

         if (i < this.spr_u2026_) {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), i + j, this.spr_u2026_ - i
            );
         }

         sprwvn sprwvn;
         if (this == sprww.getSyncRoot()) {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), i, i);
            sprvvja sprvvja = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_);
            int k = i + j;
            sprwvn = this;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja, k, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), i << 1, this.spr_u2026_ - i);
         } else {
            sprww.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), i);
            sprwvn = this;
         }

         sprwvn.spr_u2026_ = sprwvn.spr_u2026_ + sprww.size();
         this.spr_u2031_++;
      }
   }

      public sprwvn(com.spire.presentation.packages.sprww arg0) {
      super();
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue4 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("c")), (java.lang.String)((com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)((" R/Q&^7T,ScT0\u001d-H/Q"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = ((com.spire.presentation.packages.sprww)(arg0)).size();
      java.lang.Object[] recoveredValue6 = new java.lang.Object[recoveredValue5];
      this.spr_u2020_ = recoveredValue6;
      ((com.spire.presentation.packages.sprwvn)(this)).spr_u233A__u2510_((com.spire.presentation.packages.sprww)(arg0));
      return;
   }


   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2020_.length;
   }

   @Override
   public Object remove(int i) {
      Object object = this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      this.removeAt(i);
      return object;
   }

   public int spr_u21A1__u2510_/* $VF was: spr↡┐ */(Object object, int i) {
      return this.spr_u233B__u2510_/* $VF was: spr⌻┐ */(object, i, this.spr_u2026_ - i);
   }

      public sprwvn() {
      super();
      java.lang.Object[] recoveredValue0 = new java.lang.Object[4];
      this.spr_u2020_ = recoveredValue0;
      return;
   }


   public void spr_u2512__u2510_/* $VF was: spr┒┐ */(Object[] aobject) {
      if (aobject == null) {
         throw new sprkyja("c");
      }

      this.spr_u2020__u2510_/* $VF was: spr†┐ */(this.spr_u2026_, aobject);
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2026_);
      sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(this.spr_u2020_, i, j);
      this.spr_u2031_++;
   }

   public static sprwvn spr_u2122__u2510_/* $VF was: spr™┐ */(sprwvn sprwvn) {
      if (sprwvn == null) {
         throw new sprkyja("list");
      } else {
         return sprwvn.spr_u232B__u00A9_/* $VF was: spr⌫© */() ? sprwvn : new sprszja(sprwvn);
      }
   }

   @Override
   public void removeAt(int i) {
      if (i < 0 || i >= this.spr_u2026_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("index", i, sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rw2aaf)s/2q2.`a\u007f.`$25z |a~(a52\"}4|5<"));
      }

      this.spr_u2595__u2018_/* $VF was: spr▕‘ */(i, -1);
      this.spr_u2026_--;
      this.spr_u2031_++;
   }

   @Override
   public int lastIndexOf(Object object) {
      return this.spr_u224B__u250D_/* $VF was: spr≋┍ */(object, this.spr_u2026_ - 1);
   }

   @Override
   public List subList(int i, int j) {
      int k = j - i;
      return this.spr_u2327__u2510_/* $VF was: spr⌧┐ */(i, k);
   }

   public void spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprww sprww) {
      if (sprww == null) {
         throw new sprkyja("c");
      }

      this.spr_u2122__u250D_/* $VF was: spr™┍ */(this.spr_u2026_, sprww);
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2026_);
      this.spr_u2595__u2018_/* $VF was: spr▕‘ */(i, -j);
      this.spr_u2026_ -= j;
      this.spr_u2031_++;
   }

   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprwvn(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, this.spr_u2026_);
   }

   @Override
   public void sort(Comparator comparator) {
      Arrays.sort(this.spr_u2020_, 0, this.spr_u2026_, comparator);
   }

   public static java.lang.Object[] spr_u2156__u2510_(com.spire.presentation.packages.sprwvn arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u2020_;
      return recoveredValue0;
   }
}
