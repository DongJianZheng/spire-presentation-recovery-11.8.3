package com.spire.presentation.packages;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

@sprrsa
public class sprvrx<T> implements sprdz<T>, List<T> {
   public static Object[] spr_u2020_;
   private Object[] spr_u2026_;
   private int spr_u203C_;
   private static final int spr_u201D_ = 4;
   private int spr_u2031_;

   public sprfaka<T> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprfaka<>(this);
   }

   @Override
   public void spr_u2521__u00AC_(java.lang.Object[] bridgeArgument0, int i) {
      T[] aobject = (T[]) bridgeArgument0;

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), i, this.spr_u2031_);
   }

   @Override
   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      if (i >= 0 && (i & 4294967295L) < (this.spr_u2031_ & 4294967295L)) {
         this.spr_u2595__u2018_/* $VF was: spr▕‘ */(i, -1);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, this.spr_u2031_, 1);
         this.spr_u203C_++;
      } else {
         throw new sprawja(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("}j_j@nYn_+Cj@n\u0017+DeInU"));
      }
   }

   public int spr_u25A0__u2510_/* $VF was: spr■┐ */(T object, int i, int j) {
      if (i < 0) {
         throw new sprawja("index", i, sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("ujxad$uw<jyc}pury"));
      } else if (j < 0) {
         throw new sprawja("count", j, sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("NdXeY+Dx\reHlL\u007fD}H"));
      } else if (i - j + 1 < 0) {
         throw new sprawja(sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fkijx"), j, sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("hB~C\u007f\rb^+YdB+Aj_lH"));
      } else {
         return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u2026_, object, i, j);
      }
   }

   public Object spr_u2557__u2525_/* $VF was: spr╗┥ */() {
      return this;
   }

   @Override
   public int lastIndexOf(Object object) {
      return this.spr_u2031_ == 0 ? -1 : sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u2026_, object, this.spr_u2031_ - 1, this.spr_u2031_);
   }

   public int spr_u233A__u250D_/* $VF was: spr⌺┍ */(T object) {
      return sprjgga.spr_u222D__u203B__uFEFF__u2014_/* $VF was: spr∭※﻿— */(this.spr_u2026_, 0, this.spr_u2031_, object);
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, T object) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      if (this.spr_u2031_ == this.spr_u2026_.length) {
         this.spr_u253F__u2584_/* $VF was: spr┿▄ */(1);
      }

      this.spr_u2595__u2018_/* $VF was: spr▕‘ */(i, 1);
      this.spr_u2026_[i] = object;
      this.spr_u203C_++;
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public static <T> List<T> spr_u257F__u2584_/* $VF was: spr╿▄ */(sprvrx<T> sprvrx) {
      return sprvrx;
   }

   public <TOutput> sprvrx<TOutput> spr_u2102__u2584_/* $VF was: sprℂ▄ */(sprcvja<T, TOutput> sprcvja) {
      if (sprcvja == null) {
         throw new sprkyja(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("NdC}HyYn_"));
      }

      sprvrx sprvrx = new sprvrx(this.spr_u2031_);

      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         Object[] aobject = sprvrx.spr_u2026_;
         int k = i;
         Object object = sprcvja.spr_u203B__u2585_/* $VF was: spr※▅ */((T)this.spr_u2026_[i]);
         i++;
         aobject[k] = object;
      }

      sprvrx.spr_u2031_ = this.spr_u2031_;
      return sprvrx;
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

   

   public void spr_u2534__u2521_/* $VF was: spr┴┡ */(T[] aobject) {
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0, this.spr_u2031_);
   }

   public static <T> sprvrx<T> spr_u2503__u2510_/* $VF was: spr┃┐ */(List<T> list) {
      return list == null ? null : new sprbaka<>(list);
   }

   public int spr_u2507__u2585_/* $VF was: spr┇▅ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      int i = 0;
      int j = 0;
      int l = i = 0;

      while (true) {
         if (l >= this.spr_u2031_) {
            l = i;
            break;
         }

         if (sprdnx.spr_u203B__u2585_/* $VF was: spr※▅ */((T)this.spr_u2026_[i])) {
            l = i;
            break;
         }

         l = ++i;
      }

      if (l == this.spr_u2031_) {
         return 0;
      }

      this.spr_u203C_++;

      for (int k = j = i + 1; k < this.spr_u2031_; k = ++j) {
         if (!sprdnx.spr_u203B__u2585_/* $VF was: spr※▅ */((T)this.spr_u2026_[j])) {
            this.spr_u2026_[i++] = this.spr_u2026_[j];
         }
      }

      if (j - i > 0) {
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, i, j - i);
      }

      this.spr_u2031_ = i;
      return j - i;
   }

   public int spr_u2586__u2510_/* $VF was: spr▆┐ */(int i, int j, T object, Comparator<T> comparator) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      return sprjgga.spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(this.spr_u2026_, i, j, object, comparator);
   }

   public void spr_u215A__u250C_/* $VF was: spr⅚┌ */(int i, int j, Comparator<T> comparator) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      Arrays.sort((T[])this.spr_u2026_, i, i + j, comparator);
      this.spr_u203C_++;
   }

   public sprsvja<T> spr_u3027__u2584_/* $VF was: spr〧▄ */() {
      return new sprsvja<>(this);
   }

   @Override
   public boolean contains(Object object) {
      if (object == null) {
         int j;
         for (int k = j = 0; k < this.spr_u2031_; k = ++j) {
            if (this.spr_u2026_[j] == null) {
               return true;
            }
         }

         return false;
      } else {
         int i;
         for (int l = i = 0; l < this.spr_u2031_; l = ++i) {
            if (this.spr_u2026_[i].equals(object)) {
               return true;
            }
         }

         return false;
      }
   }

   public int spr_u233C__u250D_/* $VF was: spr⌼┍ */(T object, Comparator<T> comparator) {
      return sprjgga.spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(this.spr_u2026_, 0, this.spr_u2031_, object, comparator);
   }

   

   public void spr_u2500__u2584_/* $VF was: spr─▄ */(sprqq<T> sprqq) {
      if (sprqq == null) {
         throw new sprkyja(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("hBgAnN\u007fDdC"));
      }

      this.spr_u2155__u2584_/* $VF was: spr⅕▄ */(sprqq);
      this.spr_u203C_++;
   }

   public void spr_u232E__u2585_/* $VF was: spr⌮▅ */(int i) {
      Object[] aobject1 = new Object[this.spr_u2031_];
      boolean flag = true;
      Object[] aobject = aobject1;
      this.spr_u2521__u00AC_/* $VF was: spr┡¬ */((T[])aobject, 0);
      this.spr_u253F__u2584_/* $VF was: spr┿▄ */(this.spr_u2031_);
      this.spr_u2595__u2018_/* $VF was: spr▕‘ */(i, aobject.length);
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), i, aobject.length);
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, T object) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      if (i == this.spr_u2031_) {
         throw new sprawja(sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("Leneqahan$reqa&$ujxad"));
      }

      this.spr_u2026_[i] = object;
      this.spr_u203C_++;
   }

   @Override
   public ListIterator listIterator(int i) {
      return new sproyja(this, i);
   }

   public static <T> void spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx<T> sprdnx) {
      if (sprdnx == null) {
         throw new sprkyja(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("@jYhE"));
      }
   }

   public T spr_u2514__u2584_/* $VF was: spr└▄ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      int i;
      return (T)((i = this.spr_u2122__u2584_/* $VF was: spr™▄ */(0, this.spr_u2031_, sprdnx)) != -1 ? this.spr_u2026_[i] : null);
   }

   @Override
   public boolean addAll(Collection<? extends T> collection) {
      int i = 0;
      int j = this.size();

      Iterator iterator;
      for (Iterator iterator1 = iterator = collection.iterator(); iterator1.hasNext(); i++) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, (T)object);
      }

      return j != this.size();
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(this.spr_u2026_, 0, this.spr_u2031_);
      this.spr_u203C_++;
   }

   public int spr_u2508__u2584_/* $VF was: spr┈▄ */(int i, sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2122__u2584_/* $VF was: spr™▄ */(i, this.spr_u2031_ - i, sprdnx);
   }

   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() <= 1 && sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) == 0) {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, sprvvja, i, this.spr_u2031_);
      } else {
         throw new sprquha(sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("Env}}<iiwh$~a<~yvs$~eoax$}jx$omrcpa<`uiyjhmsj}h\u0011\u000eLeneqahan$reqa&$}vnee"));
      }
   }

   @Override
   public void spr_u3028__u00AC_(java.lang.Object bridgeArgument0) {
      T object = (T) bridgeArgument0;

      if (this.spr_u2031_ == this.spr_u2026_.length) {
         this.spr_u253F__u2584_/* $VF was: spr┿▄ */(1);
      }

      this.spr_u2026_[this.spr_u2031_++] = object;
      this.spr_u203C_++;
   }

   public int spr_u224B__u250D_/* $VF was: spr≋┍ */(T object, int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u2026_, object, i, i + 1);
   }

   @Override
   public boolean add(T object) {
      int i = this.spr_u2031_;
      this.spr_u3028__u00AC_/* $VF was: spr〨¬ */((T)object);
      return i != this.spr_u2031_;
   }

   @Override
   public ListIterator listIterator() {
      return new sproyja(this, 0);
   }

   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return false;
   }

   

   @Override
   public boolean removeAll(Collection<?> collection) {
      int i = this.size();
      Iterator iterator;
      Iterator iterator1 = iterator = collection.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.remove(object);
      }

      return i != this.size();
   }

   @Override
   public boolean retainAll(Collection<?> collection) {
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

   public int spr_u233B__u2510_/* $VF was: spr⌻┐ */(T object, int i, int j) {
      if (i < 0) {
         throw new sprawja(sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("Leneqahan$reqa&$ujxad"));
      } else if (j < 0) {
         throw new sprawja(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("}j_j@nYn_+Cj@n\u0017+NdXeY"));
      } else if ((i & 4294967295L) + (j & 4294967295L) > (this.spr_u2031_ & 4294967295L)) {
         throw new sprawja(sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("Leneqahan$reqa&$ujxad$}jx$\u007fkijh$y|\u007fay`<hyj{pt$sb<huwh"));
      } else {
         return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u2026_, object, i, j);
      }
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if ((i & 4294967295L) < (this.spr_u2031_ & 4294967295L)) {
         throw new sprawja();
      }

      this.spr_u2026_ = Arrays.copyOf(this.spr_u2026_, i);
   }

   @Override
   public T spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      if ((i & 4294967295L) >= (this.spr_u2031_ & 4294967295L)) {
         throw new sprawja(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("}j_j@nYn_+Cj@n\u0017+DeInU"));
      } else {
         return (T)this.spr_u2026_[i];
      }
   }

   static {
      Object[] aobject = new Object[0];
      boolean flag = true;
      spr_u2020_ = aobject;
   }

   @Override
   public int indexOf(Object object) {
      if (object == null) {
         int j;
         for (int k = j = 0; k < this.spr_u2031_; k = ++j) {
            if (this.spr_u2026_[j] == null) {
               return j;
            }
         }

         return -1;
      } else {
         int i;
         for (int l = i = 0; l < this.spr_u2031_; l = ++i) {
            if (object.equals(this.spr_u2026_[i])) {
               return i;
            }
         }

         return -1;
      }
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u203C_;
   }

   @Override
   public <T> T[] toArray(T[] aobject) {
      if (aobject.length < this.spr_u2031_) {
         return (T[])Arrays.copyOf(this.spr_u2026_, this.spr_u2031_, (Class<? extends T[]>)aobject.getClass());
      }

      System.arraycopy(this.spr_u2026_, 0, aobject, 0, this.spr_u2031_);
      if (aobject.length > this.spr_u2031_) {
         aobject[this.spr_u2031_] = null;
      }

      return (T[])aobject;
   }

   @Override
   public boolean remove(Object object) {
      int i = this.spr_u2031_;
      this.spr_u2527__u00AC_/* $VF was: spr┧¬ */((T)object);
      return i != this.spr_u2031_;
   }

   public void spr_u2523__u2584_/* $VF was: spr┣▄ */(sprucha<T> sprucha) {
      if (sprucha == null) {
         throw new sprkyja(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("hBf]j_b^dC"));
      }

      Arrays.sort((T[])this.spr_u2026_, 0, this.spr_u2031_, new sprvbga<>(sprucha));
      this.spr_u203C_++;
   }

   public boolean spr_u2555__u2525_/* $VF was: spr╕┥ */() {
      return false;
   }

   @Override
   public int size() {
      return this.spr_u2031_;
   }

   public int spr_u322D__u20DF__u2584_/* $VF was: spr㈭⃟▄ */(int i, sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2446__u2585_/* $VF was: spr⑆▅ */(0, i + 1, sprdnx);
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u2031_);
   }

   @Override
   public void add(int i, T object) {
      this.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, (T)object);
   }

   @Override
   public void clear() {
      sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, 0, this.spr_u2026_.length);
      this.spr_u2031_ = 0;
      this.spr_u203C_++;
   }

   public int spr_u2328__u2584_/* $VF was: spr⌨▄ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      return this.spr_u2446__u2585_/* $VF was: spr⑆▅ */(0, this.spr_u2031_, sprdnx);
   }

   public int spr_u2530__u2585_/* $VF was: spr┰▅ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      return this.spr_u2122__u2584_/* $VF was: spr™▄ */(0, this.spr_u2031_, sprdnx);
   }

   public void spr_u2513__u2584_/* $VF was: spr┓▄ */(int i, sprqq<T> sprqq) {
      if (sprqq == null) {
         throw new sprkyja(sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("gshpa\u007fpukr"));
      }

      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      sprvrx sprvrx;
      if (sprqq == this) {
         sprvrx = this;
         this.spr_u232E__u2585_/* $VF was: spr⌮▅ */(i);
      } else {
         sprvrx = this;
         this.spr_u251F__u2585_/* $VF was: spr┟▅ */(i, sprqq);
      }

      sprvrx.spr_u203C_++;
   }

   public void spr_u3028__u2584_/* $VF was: spr〨▄ */(sprpaka<T> sprpaka) {
      if (sprpaka == null) {
         throw new sprkyja("action");
      }

      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         sprpaka.spr_u203B__u2585_/* $VF was: spr※▅ */((T)this.spr_u2026_[i++]);
      }
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2026_.length;
   }

   public void spr_u2512__u2510_/* $VF was: spr┒┐ */(T[] aobject) {
      if (aobject == null) {
         throw new sprkyja(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("hBgAnN\u007fDdC"));
      }

      Object[] aobject1 = aobject;
      int i = aobject.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         Object object = aobject1[j];
         j++;
         this.spr_u3028__u00AC_/* $VF was: spr〨¬ */((T)object);
      }

      this.spr_u203C_++;
   }

   public boolean spr_u2503__u2584_/* $VF was: spr┃▄ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      return this.spr_u2122__u2584_/* $VF was: spr™▄ */(0, this.spr_u2031_, sprdnx) != -1;
   }

   public boolean spr_u21AE__u2585_/* $VF was: spr↮▅ */(sprdnx<T> sprdnx) {
      int j = 0;
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);

      for (int i = 0; j < this.spr_u2031_; j = ++i) {
         if (!sprdnx.spr_u203B__u2585_/* $VF was: spr※▅ */((T)this.spr_u2026_[i])) {
            return false;
         }
      }

      return true;
   }

   @Override
   public void sort(Comparator<? super T> comparator) {
      Arrays.sort((T[])this.spr_u2026_, 0, this.spr_u2031_, comparator);
      this.spr_u203C_++;
   }

   @Override
   public boolean isEmpty() {
      return this.spr_u2031_ == 0;
   }

   public T spr_u257C__u2584_/* $VF was: spr╼▄ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      int i;
      return (i = this.spr_u2446__u2585_/* $VF was: spr⑆▅ */(0, this.spr_u2031_, sprdnx)) == -1 ? null : this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public int spr_u21A1__u2510_/* $VF was: spr↡┐ */(T object, int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return sprvvja.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u2026_, object, i, this.spr_u2031_ - i);
   }

   @Override
   public T get(int i) {
      return this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public int spr_u2557__u00A9_/* $VF was: spr╗© */(T object) {
      return sprvvja.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u2026_, object, 0, this.spr_u2031_);
   }

   @Override
   public boolean containsAll(Collection<?> collection) {
      for (Object object : collection) {
         if (!this.contains(object)) {
            return false;
         }
      }

      return true;
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(this.spr_u2026_, i, j);
      this.spr_u203C_++;
   }

   @Override
   public boolean addAll(int i, Collection<? extends T> collection) {
      int j = i;
      int k = this.size();

      Iterator iterator;
      for (Iterator iterator1 = iterator = collection.iterator(); iterator1.hasNext(); j++) {
         iterator1 = iterator;
         Object object = iterator.next();
         this.spr_u2328__u00A9_/* $VF was: spr⌨© */(j, (T)object);
      }

      return k != this.size();
   }

   @Override
   public T set(int i, T object) {
      Object object1 = this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      this.spr_u2500__u00AC_/* $VF was: spr─¬ */(i, (T)object);
      return (T)object1;
   }

   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      Arrays.sort(this.spr_u2026_, 0, this.spr_u2031_);
      this.spr_u203C_++;
   }

   @Override
   public Object[] toArray() {
      Object[] aobject1 = new Object[this.spr_u2031_];
      boolean flag = true;
      Object[] aobject = aobject1;
      System.arraycopy(this.spr_u2026_, 0, aobject, 0, this.spr_u2031_);
      return aobject;
   }

   public sprvrx<T> spr_u2516__u2584_/* $VF was: spr┖▄ */(sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      return this.spr_u232D__u2585_/* $VF was: spr⌭▅ */(sprdnx);
   }

   @Override
   public List<T> subList(int i, int j) {
      int k = j - i;
      return this.spr_u2327__u2510_/* $VF was: spr⌧┐ */(i, k);
   }

   public void spr_u2501__u2521_/* $VF was: spr━┡ */(int i, T[] aobject, int j, int k) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, k);
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), j, k);
   }

   @Override
   public boolean spr_u251A__u00AC_(java.lang.Object bridgeArgument0) {
      T object = (T) bridgeArgument0;

      if (object == null) {
         int j;
         for (int k = j = 0; k < this.spr_u2031_; k = ++j) {
            if (this.spr_u2026_[j] == null) {
               return true;
            }
         }

         return false;
      } else {
         int i;
         for (int l = i = 0; l < this.spr_u2031_; l = ++i) {
            if (this.spr_u2026_[i].equals(object)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public T remove(int i) {
      Object object = this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
      return (T)object;
   }

   public int spr_u251E__u2585_/* $VF was: spr┞▅ */(int i, int j, sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      return this.spr_u2122__u2584_/* $VF was: spr™▄ */(i, j, sprdnx);
   }

   public int spr_u253C__u2584_/* $VF was: spr┼▄ */(int i, int j, sprdnx<T> sprdnx) {
      spr_u2512__u2585_/* $VF was: spr┒▅ */(sprdnx);
      int k;
      int l = k = i - j + 1;
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(k, j);
      return this.spr_u2446__u2585_/* $VF was: spr⑆▅ */(l, j, sprdnx);
   }

   public sprvrx<T> spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      Object[] aobject1 = new Object[j];
      boolean flag = true;
      Object[] aobject = aobject1;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0, j);
      return new sprvrx<T>((T[])aobject, j);
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u254B__u2584_/* $VF was: spr╋▄ */(i, j);
      if (j > 0) {
         this.spr_u2595__u2018_/* $VF was: spr▕‘ */(i, -j);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, this.spr_u2031_, j);
         this.spr_u203C_++;
      }
   }

   
       private /* synthetic */ void spr_u2515__u2521_(int arg0) {
           if (arg0 < 0 || ((long)arg0 & 0xFFFFFFFFL) > ((long)this.spr_u2031_ & 0xFFFFFFFFL)) {
               throw new sprawja(sprtgka.spr_u2156__u201C_((String)"Leneqahan$reqa&$ujxad"));
           }
       }

   private void spr_u254B__u2584_(int arg0, int arg1) {
            if (arg0 < 0) {
               throw new sprawja(sprged.spr_u2156__u201C_("Kgigvcoci&ugvc!&rh\u007fcc"));
            } else if (arg1 < 0) {
               throw new sprawja(sprskea.spr_u2156__u201C_("KEiEvAoAi\u0004uEvA!\u0004xKnJo"));
            } else if (((long)arg0 & 4294967295L) + ((long)arg1 & 4294967295L) > ((long)this.spr_u2031_ & 4294967295L)) {
               throw new sprquha(sprged.spr_u2156__u201C_("rh\u007fcc&zh\u007f&xinho&~~xc~b;j~h|rs&t`;jruo"));
            }
         }

   private int spr_u2122__u2584_(int arg0, int arg1, sprdnx<T> arg2) {
            int var4 = arg0 + arg1;

            int var5;
            for(int var10000 = var5 = arg0; var10000 < var4; var10000 = var5) {
               if (arg2.spr_u203B__u2585_((T)this.spr_u2026_[var5])) {
                  return var5;
               }

               ++var5;
            }

            return -1;
         }

   private void spr_u2595__u2018_(int arg0, int arg1) {
      if (arg1 < 0) {
         arg0 -= arg1;
      }

      if (arg0 < this.spr_u2031_) {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(this.spr_u2026_), arg0, sprvvja.spr_u2243__u2158_(this.spr_u2026_), arg0 + arg1, this.spr_u2031_ - arg0);
      }

      this.spr_u2031_ += arg1;
      if (arg1 < 0) {
         sprjgga.spr_u2449__u2042__uFEFF__u2014_(this.spr_u2026_, this.spr_u2031_, -arg1);
      }

   }

   private int spr_u2446__u2585_(int arg0, int arg1, sprdnx<T> arg2) {
      int var4 = arg0 + arg1;

      while(var4 != arg0) {
         --var4;
         if (arg2.spr_u203B__u2585_((T)this.spr_u2026_[var4])) {
            return var4;
         }
      }

      return -1;
   }

   private void spr_u253F__u2584_(int arg0) {
      int var2;
      if ((var2 = this.spr_u2031_ + arg0) > this.spr_u2026_.length) {
         this.spr_u233E__u2507_(Math.max(Math.max(this.spr_u232D__u2507_() * 2, 4), var2));
      }

   }

   private void spr_u2155__u2584_(sprqq<T> arg0) {
      Iterator var2;
      Iterator var10000 = var2 = arg0.iterator();

      while(var10000.hasNext()) {
         var10000 = var2;
         Object var3 = var2.next();
         this.spr_u3028__u00AC_((T)var3);
      }

   }
   @Override
   public sprtca<T> iterator() {
      return this.spr_u222D__u00AC_();
   }



    private /* synthetic */ void spr_u251F__u2585_(int arg0, sprqq<T> arg1) {
        Iterator iterator;
        Iterator iterator2 = iterator = arg1.iterator();
        while (iterator2.hasNext()) {
            Iterator iterator3 = iterator;
            iterator2 = iterator3;
            Object t = iterator3.next();
            this.spr_u2328__u00A9_(arg0, (T)t);
            ++arg0;
        }
    }


    private /* synthetic */ sprvrx<T> spr_u232D__u2585_(sprdnx<T> arg0) {
        int n;
        sprvrx<T> sprvrx2 = new sprvrx<>();
        int n2 = n = 0;
        while (n2 < this.spr_u2031_) {
            if (arg0.spr_u203B__u2585_((T)this.spr_u2026_[n])) {
                sprvrx2.spr_u3028__u00AC_((T)this.spr_u2026_[n]);
            }
            n2 = ++n;
        }
        return sprvrx2;
    }

    

   public static java.lang.Object[] spr_u2550__u2584_(com.spire.presentation.packages.sprvrx arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static int spr_u2512__u2584_(com.spire.presentation.packages.sprvrx arg0) {
      int recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static int spr_uFEFF__u2014__u2585_(com.spire.presentation.packages.sprvrx arg0, int arg1) {
      arg0.spr_u2031_ = arg1;
      return arg1;
   }


   public sprvrx(java.lang.Object[] arg0, int arg1, com.spire.presentation.packages.sprjfka arg2) {
      this((T[])(arg0), (int)(arg1));
      return;
   }

   public sprvrx() {
      super();
      java.lang.Object[] recoveredValue0 = com.spire.presentation.packages.sprvrx.spr_u2020_;
      this.spr_u2026_ = recoveredValue0;
      return;
   }

   public sprvrx(int arg0) {
      super();
      if (!(arg0 >= 0)) {
         com.spire.presentation.packages.sprawja recoveredValue3 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprtgka.spr_u2156__u201C_((java.lang.String)(("T}v}iypyv<j}iy><g}t}gupe"))))));
         throw recoveredValue3;
      }
      java.lang.Object[] recoveredValue4 = new java.lang.Object[arg0];
      this.spr_u2026_ = recoveredValue4;
      return;
   }

   public sprvrx(com.spire.presentation.packages.sprqq<T> arg0) {
      super();
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("hBgAnN\u007fDdC"))))));
         throw recoveredValue3;
      }
      java.lang.Object[] recoveredValue4 = com.spire.presentation.packages.sprvrx.spr_u2020_;
      this.spr_u2026_ = recoveredValue4;
      this.spr_u2155__u2584_((com.spire.presentation.packages.sprqq<T>)(arg0));
      return;
   }

   private sprvrx(T[] arg0, int arg1) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
