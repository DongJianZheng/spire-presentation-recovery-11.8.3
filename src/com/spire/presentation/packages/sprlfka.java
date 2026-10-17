package com.spire.presentation.packages;

import java.util.Comparator;
import java.util.Iterator;

@sprrsa
public final class sprlfka extends sprwvn {
   private sprvz spr_u2031_;

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return this.spr_u2031_.spr_u232B__u00A9_/* $VF was: spr⌫© */();
   }

   @Override
   public Object spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public int spr_u233A__u250D_/* $VF was: spr⌺┍ */(Object object) {
      return this.spr_u233C__u250D_/* $VF was: spr⌼┍ */(object, null);
   }

   @Override
   public void spr_u00A7__u250D_/* $VF was: spr§┍ */() {
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, Object object) {
      this.spr_u2031_.spr_u2500__u00AC_/* $VF was: spr─¬ */(i, object);
   }

   @Override
   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2031_.size());

      int k;
      for (int l = k = 0; l < j; l = k) {
         k++;
         this.spr_u2031_.removeAt(i);
      }
   }

   @Override
   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2031_.size());

      int k;
      for (int l = k = 0; l < j / 2; l = k) {
         Object object = this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k + i);
         this.spr_u2031_.spr_u2500__u00AC_/* $VF was: spr─¬ */(k + i, this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i + j - k + i - 1));
         int i1 = i + j - k + i;
         k++;
         this.spr_u2031_.spr_u2500__u00AC_/* $VF was: spr─¬ */(i1 - 1, object);
      }
   }

   @Override
   public void clear() {
      this.spr_u2031_.clear();
   }

   @Override
   public void spr_u215A__u250C_/* $VF was: spr⅚┌ */(int i, int j, Comparator comparator) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2031_.size());
      if (comparator == null) {
         comparator = sprhzja.spr_u203C_;
      }

      spr_u3004__u2447__uFEFF__u2014_/* $VF was: spr〄⑇﻿— */(this.spr_u2031_, i, i + j - 1, comparator);
   }

   @Override
   public int spr_u233C__u250D_/* $VF was: spr⌼┍ */(Object object, Comparator comparator) {
      return this.spr_u2586__u2510_/* $VF was: spr▆┐ */(0, this.spr_u2031_.size(), object, comparator);
   }

   @Override
   public int lastIndexOf(Object object) {
      return this.spr_u224B__u250D_/* $VF was: spr≋┍ */(object, this.spr_u2031_.size() - 1);
   }

   @Override
   public void removeAt(int i) {
      this.spr_u2031_.removeAt(i);
   }

   @Override
   public sprtca spr_u2121__u2510_/* $VF was: spr℡┐ */(int i, int j) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2031_.size());
      return new spruwja(this.spr_u2031_.iterator(), i, j);
   }

   @Override
   public boolean contains(Object object) {
      return this.spr_u2031_.contains(object);
   }

   public sprlfka(sprvz sprvz) {
      super(0, true, null);
      this.spr_u2031_ = sprvz;
   }

   @Override
   public sprvvja spr_u2527__u2510_/* $VF was: spr┧┐ */(sprvfia sprvfia) {
      sprvvja copiedArray = sprvvja.spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(sprvfia, this.spr_u2031_.size());
      this.spr_u2031_.copyTo(copiedArray, 0);
      return copiedArray;
   }

   @Override
   public void spr_u2122__u250D_/* $VF was: spr™┍ */(int i, sprww sprww) {
      if (sprww == null) {
         throw new sprkyja("c");
      }

      if (i > this.spr_u2031_.size()) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("index", i, sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d:01,t9!' t61tjitdt5:0thit\u0017;!: z"));
      }

      Iterator iterator;
      for (Iterator iterator1 = iterator = sprww.iterator(); iterator1.hasNext(); i++) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, object);
      }
   }

   @Override
   public int spr_u233B__u2510_/* $VF was: spr⌻┐ */(Object object, int i, int j) {
      if (i < 0 || i > this.spr_u2031_.size()) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(
            sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\t]\u000fH4R\u0019Y\u0005"), i, sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010;1't:; t'$17=2-t\"58=0t=:01,z")
         );
      }

      if (j < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("count", j, sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */(">]\u0013\u001b\t\u001c\u001fY]P\u0018O\u000e\u001c\tT\u001cR]\fS"));
      }

      if (i > this.spr_u2031_.size() - j) {
         throw new sprawja("count", sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007 5& t=:01,t5:0t7;!: t0;t:; t'$17=2-t5t\"58=0t&5:31z"));
      }

      int k;
      if (object == null) {
         for (int i1 = k = i; i1 < i + j; i1 = ++k) {
            if (this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k) == null) {
               return k;
            }
         }
      } else {
         for (int l = k = i; l < i + j; l = ++k) {
            if (object.equals(this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k))) {
               return k;
            }
         }
      }

      return -1;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprlfka(this.spr_u2031_);
   }

   @Override
   public void spr_u2509__u2510_/* $VF was: spr┉┐ */(sprvvja sprvvja) {
      this.spr_u2031_.copyTo(sprvvja, 0);
   }

   private static void spr_u2557__u2446__uFEFF__u2014_(sprvz values, int left, int right) {
      Object value = values.spr_u232C__u00A9_(left);
      values.spr_u2500__u00AC_(left, values.spr_u232C__u00A9_(right));
      values.spr_u2500__u00AC_(right, value);
   }

   public static void spr_u3004__u2447__uFEFF__u2014_/* $VF was: spr〄⑇﻿— */(sprvz sprvz, int i, int j, Comparator comparator) {
      if (i < j) {
         int i1 = i + (j - i) / 2;
         if (comparator.compare(sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(i1), sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)) < 0) {
            spr_u2557__u2446__uFEFF__u2014_/* $VF was: spr╗⑆﻿— */(sprvz, i1, i);
         }

         if (comparator.compare(sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(j), sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)) < 0) {
            spr_u2557__u2446__uFEFF__u2014_/* $VF was: spr╗⑆﻿— */(sprvz, j, i);
         }

         if (comparator.compare(sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(j), sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(i1)) < 0) {
            spr_u2557__u2446__uFEFF__u2014_/* $VF was: spr╗⑆﻿— */(sprvz, j, i1);
         }

         if (j - i + 1 > 3) {
            spr_u2557__u2446__uFEFF__u2014_/* $VF was: spr╗⑆﻿— */(sprvz, j - 1, i1);
            Object object = sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(j - 1);
            int k = i;
            int l = j - 1;
            Comparator comparator1 = comparator;

            while (true) {
               while (comparator1.compare(sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(++k), object) >= 0) {
                  comparator1 = comparator;

                  while (comparator1.compare(sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(--l), object) > 0) {
                     comparator1 = comparator;
                  }

                  if (k >= l) {
                     spr_u2557__u2446__uFEFF__u2014_/* $VF was: spr╗⑆﻿— */(sprvz, j - 1, k);
                     spr_u3004__u2447__uFEFF__u2014_/* $VF was: spr〄⑇﻿— */(sprvz, i, k - 1, comparator);
                     spr_u3004__u2447__uFEFF__u2014_/* $VF was: spr〄⑇﻿— */(sprvz, k + 1, j, comparator);
                     return;
                  }

                  comparator1 = comparator;
                  spr_u2557__u2446__uFEFF__u2014_/* $VF was: spr╗⑆﻿— */(sprvz, k, l);
               }

               comparator1 = comparator;
            }
         }
      }
   }

   @Override
   public void spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprww sprww) {
      Iterator iterator;
      Iterator iterator1 = iterator = sprww.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }
   }

   @Override
   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      this.sort(sprhzja.spr_u203C_);
   }

   @Override
   public void spr_u252F__u2510_/* $VF was: spr┯┐ */(int i, sprww sprww) {
      if (sprww == null) {
         throw new sprkyja("c");
      }

      if (i >= 0 && i + sprww.size() <= this.spr_u2031_.size()) {
         int j = i;

         Iterator iterator;
         for (Iterator iterator1 = iterator = sprww.iterator(); iterator1.hasNext(); j++) {
            iterator1 = iterator;
            Object object = iterator.next();
            this.spr_u2031_.spr_u2500__u00AC_/* $VF was: spr─¬ */(j, object);
         }
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i < this.spr_u2031_.size()) {
         throw new sprquha(sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001cL\u001c_\u0014H\u0004"));
      }
   }

   @Override
   public int spr_u25A0__u2510_/* $VF was: spr■┐ */(Object object, int i, int j) {
      if (i < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("' 5& \u001d:01,"), i, sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u001cM"));
      }

      if (j < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("count", j, sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("7;!: t='t:135 =\"1z"));
      }

      if (i - j + 1 < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("count", j, sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eS\bR\t\u001c\u0014O]H\u0012S]P\u001cN\u001aYS"));
      }

      int k;
      if (object == null) {
         for (int i1 = k = i; i1 > i - j; i1 = --k) {
            if (this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k) == null) {
               return k;
            }
         }
      } else {
         for (int l = k = i; l > i - j; l = --k) {
            if (object.equals(this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k))) {
               return k;
            }
         }
      }

      return -1;
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_.getSyncRoot();
   }

   @Override
   public Object[] toArray() {
      Object[] aobject1 = new Object[this.spr_u2031_.size()];
      boolean flag = true;
      Object[] aobject = aobject1;
      this.spr_u2031_.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0);
      return aobject;
   }

   @Override
   public int spr_u224B__u250D_/* $VF was: spr≋┍ */(Object object, int i) {
      return this.spr_u25A0__u2510_/* $VF was: spr■┐ */(object, i, i + 1);
   }

   @Override
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return this.spr_u2031_.spr_u233E__u00A9_/* $VF was: spr⌾© */();
   }

   @Override
   public int spr_u21A1__u2510_/* $VF was: spr↡┐ */(Object object, int i) {
      return this.spr_u233B__u2510_/* $VF was: spr⌻┐ */(object, i, this.spr_u2031_.size() - i);
   }

   @Override
   public boolean isSynchronized() {
      return this.spr_u2031_.isSynchronized();
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, Object object) {
      this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, object);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2031_.copyTo(sprvvja, i);
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public void sort(Comparator comparator) {
      this.spr_u215A__u250C_/* $VF was: spr⅚┌ */(0, this.spr_u2031_.size(), comparator);
   }

   @Override
   public int spr_u3028__u00AC_/* $VF was: spr〨¬ */(Object object) {
      return this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
   }

   @Override
   public int spr_u2586__u2510_/* $VF was: spr▆┐ */(int i, int j, Object object, Comparator comparator) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2031_.size());
      if (comparator == null) {
         comparator = sprhzja.spr_u203C_;
      }

      int l = i;
      int i1 = i + j - 1;
      int k1 = l;

      while (k1 <= i1) {
         int j1 = l + (i1 - l) / 2;

         int k;
         try {
            k = comparator.compare(object, this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j1));
         } catch (Exception exception) {
            throw new spreica(sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"58!1t='t:; t;2t <1t'591t -$1"), exception);
         }

         if (k < 0) {
            i1 = j1 - 1;
            k1 = l;
         } else {
            if (k <= 0) {
               return j1;
            }

            k1 = l = j1 + 1;
         }
      }

      return ~l;
   }

   @Override
   public void spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(object);
   }

   @Override
   public sprwvn spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u2031_.size());
      return new sprazja(this, i, j);
   }

   @Override
   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u2031_.size());
   }

   @Override
   public int indexOf(Object object) {
      return this.spr_u2031_.indexOf(object);
   }

   @Override
   public void spr_u2023__u2510_/* $VF was: spr‣┐ */(int i, sprvvja sprvvja, int j, int k) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (i < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(
            "index", i, sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001cRZH]^\u0018\u001c\u0011Y\u000eO]H\u0015]\u0013\u001c\u0007Y\u000fSS")
         );
      }

      if (j < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(
            sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("5&&5-\u001d:01,"),
            j,
            sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001cRZH]^\u0018\u001c\u0011Y\u000eO]H\u0015]\u0013\u001c\u0007Y\u000fSS")
         );
      }

      if (k < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("index", i, sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00175:s t61t81''t <5:t.1&;z"));
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprquha(
            sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001cRZH]_\u0012L\u0004\u001c\u0014R\tS]Q\bP\tUPX\u0014Q\u0018R\u000eU\u0012R\u001cP]]\u000fN\u001cES")
         );
      }

      if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - j < k) {
         throw new sprquha(sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00101' =:5 =;:t5&&5-t='t ;;t'9588z"));
      }

      if (i > this.spr_u2031_.size() - k) {
         throw new sprquha(
            sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "u\u0013X\u0018D]]\u0013X]_\u0012I\u0013H]X\u0012\u001c\u0013S\t\u001c\u0019Y\u0013S\tY]]]J\u001cP\u0014X]N\u001cR\u001aY]S\u001b\u001c\u0018P\u0018Q\u0018R\tOS"
            ),
            "index"
         );
      }

      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i + l), j + l++);
      }
   }
}
