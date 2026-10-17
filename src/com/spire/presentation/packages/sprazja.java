package com.spire.presentation.packages;

import java.util.Comparator;

@sprrsa
public final class sprazja extends sprsgka {
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public boolean contains(Object object) {
      return super.spr_u2031_.spr_u2513__u2510_/* $VF was: spr┓┐ */(object, this.spr_u203C_, this.spr_u201D_);
   }

   @Override
   public int spr_u3028__u00AC_/* $VF was: spr〨¬ */(Object object) {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      super.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(this.spr_u203C_ + this.spr_u201D_, object);
      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
      return ++this.spr_u201D_;
   }

   @Override
   public int lastIndexOf(Object object) {
      return this.spr_u224B__u250D_/* $VF was: spr≋┍ */(object, this.spr_u201D_ - 1);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2023__u2510_/* $VF was: spr‣┐ */(0, sprvvja, i, this.spr_u201D_);
   }

   @Override
   public void spr_u215A__u250C_/* $VF was: spr⅚┌ */(int i, int j, Comparator comparator) {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u201D_);
      super.spr_u2031_.spr_u215A__u250C_/* $VF was: spr⅚┌ */(this.spr_u203C_ + i, j, comparator);
      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public int spr_u233C__u250D_/* $VF was: spr⌼┍ */(Object object, Comparator comparator) {
      return this.spr_u2586__u2510_/* $VF was: spr▆┐ */(0, this.spr_u201D_, object, comparator);
   }

   @Override
   public void clear() {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      super.spr_u2031_.spr_u2523__u2510_/* $VF was: spr┣┐ */(this.spr_u203C_, this.spr_u201D_);
      this.spr_u201D_ = 0;
      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public int indexOf(Object object) {
      return this.spr_u21A1__u2510_/* $VF was: spr↡┐ */(object, 0);
   }

   @Override
   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      this.sort(sprhzja.spr_u203C_);
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, Object object) {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      if (i < 0 || i > this.spr_u201D_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(
            "index", i, sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001cx\u0017dRq\u0007o\u0006<\u0010yR\"O<B<\u0013r\u0016<N!R_\u001di\u001ch\\")
         );
      }

      super.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(this.spr_u203C_ + i, object);
      this.spr_u201D_++;
      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprazja((sprwvn)super.spr_u2031_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), this.spr_u203C_, this.spr_u201D_);
   }

   @Override
   public void spr_u00A7__u250D_/* $VF was: spr§┍ */() {
      throw new sprmmia();
   }

   @Override
   public sprwvn spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u201D_);
      return new sprazja(this, i, j);
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, Object object) {
      if (i >= 0 && i <= this.spr_u201D_) {
         super.spr_u2031_.spr_u2500__u00AC_/* $VF was: spr─¬ */(this.spr_u203C_ + i, object);
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public void spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      int i;
      if ((i = this.indexOf(object)) > -1) {
         this.removeAt(i);
      }

      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public int spr_u21A1__u2510_/* $VF was: spr↡┐ */(Object object, int i) {
      return this.spr_u233B__u2510_/* $VF was: spr⌻┐ */(object, i, this.spr_u201D_ - i);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2121__u2510_/* $VF was: spr℡┐ */(0, this.spr_u201D_);
   }

   @Override
   public sprvvja spr_u2527__u2510_/* $VF was: spr┧┐ */(sprvfia sprvfia) {
      sprvvja copiedArray = sprvvja.spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(sprvfia, this.spr_u201D_);
      super.spr_u2031_.spr_u2023__u2510_/* $VF was: spr‣┐ */(this.spr_u203C_, copiedArray, 0, this.spr_u201D_);
      return copiedArray;
   }

   @Override
   public void spr_u2023__u2510_/* $VF was: spr‣┐ */(int i, sprvvja sprvvja, int j, int k) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, k, this.spr_u201D_);
      super.spr_u2031_.spr_u2023__u2510_/* $VF was: spr‣┐ */(this.spr_u203C_ + i, sprvvja, j, k);
   }

   @Override
   public int spr_u233B__u2510_/* $VF was: spr⌻┐ */(Object object, int i, int j) {
      if (i < 0 || i > this.spr_u201D_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(
            sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */(",?>9+\u00021/:3"),
            i,
            sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("6s\u0017oRr\u001dhRo\u0002y\u0011u\u0014eRj\u0013p\u001bxRu\u001cx\u0017d\\")
         );
      }

      if (j < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("count", j, sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b>%x?\u007f):k3.,8\u007f?7*1koe"));
      }

      if (i > this.spr_u201D_ - j) {
         throw new sprawja(
            "count",
            sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "!h\u0013n\u0006<\u001br\u0016y\n<\u0013r\u0016<\u0011s\u0007r\u0006<\u0016sRr\u001dhRo\u0002y\u0011u\u0014eR}Rj\u0013p\u001bxRn\u0013r\u0015y\\"
            )
         );
      }

      int k;
      return (k = super.spr_u2031_.spr_u233B__u2510_/* $VF was: spr⌻┐ */(object, this.spr_u203C_ + i, j)) == -1 ? -1 : k - this.spr_u203C_;
   }

   @Override
   public Object spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      if (i >= 0 && i <= this.spr_u201D_) {
         return super.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u203C_ + i);
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u201D_);
   }

   @Override
   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i < this.spr_u201D_) {
         throw new sprawja();
      }
   }

   @Override
   public int spr_u25A0__u2510_/* $VF was: spr■┐ */(Object object, int i, int j) {
      if (i < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */(",?>9+\u00021/:3"), i, sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("N<B"));
      }

      if (j < 0) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("count", j, sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("<$*%+k68\u007f%:,>?6=:e"));
      }

      int k;
      return (k = super.spr_u2031_.spr_u25A0__u2510_/* $VF was: spr■┐ */(object, this.spr_u203C_ + i, j)) == -1 ? -1 : k - this.spr_u203C_;
   }

   @Override
   public int spr_u233A__u250D_/* $VF was: spr⌺┍ */(Object object) {
      return this.spr_u2586__u2510_/* $VF was: spr▆┐ */(0, this.spr_u201D_, object, sprhzja.spr_u203C_);
   }

   @Override
   public sprtca spr_u2121__u2510_/* $VF was: spr℡┐ */(int i, int j) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u201D_);
      return super.spr_u2031_.spr_u2121__u2510_/* $VF was: spr℡┐ */(this.spr_u203C_ + i, j);
   }

   @Override
   public int size() {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      return this.spr_u201D_;
   }

   @Override
   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return super.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   @Override
   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u201D_);
      super.spr_u2031_.spr_u2523__u2510_/* $VF was: spr┣┐ */(this.spr_u203C_ + i, j);
      this.spr_u201D_ -= j;
      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public int spr_u224B__u250D_/* $VF was: spr≋┍ */(Object object, int i) {
      return this.spr_u25A0__u2510_/* $VF was: spr■┐ */(object, i, i + 1);
   }

   @Override
   public void sort(Comparator comparator) {
      this.spr_u215A__u250C_/* $VF was: spr⅚┌ */(0, this.spr_u201D_, comparator);
   }

   public sprazja(sprwvn sprwvn, int i, int j) {
      super(sprwvn);
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
      this.spr_u2031_ = sprwvn.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public void spr_u2509__u2510_/* $VF was: spr┉┐ */(sprvvja sprvvja) {
      this.copyTo(sprvvja, 0);
   }

   @Override
   public void removeAt(int i) {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      if (i < 0 || i > this.spr_u201D_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(
            "index", i, sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001cx\u0017dRq\u0007o\u0006<\u0010yR\"O<B<\u0013r\u0016<N!R_\u001di\u001ch\\")
         );
      }

      super.spr_u2031_.removeAt(this.spr_u203C_ + i);
      this.spr_u201D_--;
      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public void spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprww sprww) {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      super.spr_u2031_.spr_u2122__u250D_/* $VF was: spr™┍ */(this.spr_u201D_, sprww);
      this.spr_u201D_ = this.spr_u201D_ + sprww.size();
      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public void spr_u2122__u250D_/* $VF was: spr™┍ */(int i, sprww sprww) {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      if (i < 0 || i > this.spr_u201D_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */("index", i, sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016%;.'k2>,?\u007f):kav\u007f{\u007f*1/\u007fwbk\u001c$*%+e"));
      }

      super.spr_u2031_.spr_u2122__u250D_/* $VF was: spr™┍ */(this.spr_u203C_ + i, sprww);
      this.spr_u201D_ = this.spr_u201D_ + sprww.size();
      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public int spr_u2586__u2510_/* $VF was: spr▆┐ */(int i, int j, Object object, Comparator comparator) {
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u201D_);
      return super.spr_u2031_.spr_u2586__u2510_/* $VF was: spr▆┐ */(this.spr_u203C_ + i, j, object, comparator);
   }

   @Override
   public Object[] toArray() {
      Object[] aobject1 = new Object[this.spr_u201D_];
      boolean flag = true;
      Object[] aobject = aobject1;
      super.spr_u2031_.spr_u2023__u2510_/* $VF was: spr‣┐ */(this.spr_u203C_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0, this.spr_u201D_);
      return aobject;
   }

   @Override
   public void spr_u252F__u2510_/* $VF was: spr┯┐ */(int i, sprww sprww) {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      if (i < 0 || i > this.spr_u201D_) {
         spr_u2026__u2510_/* $VF was: spr…┐ */(
            "index", i, sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001cx\u0017dRq\u0007o\u0006<\u0010yR\"O<B<\u0013r\u0016<N!R_\u001di\u001ch\\")
         );
      }

      super.spr_u2031_.spr_u252F__u2510_/* $VF was: spr┯┐ */(this.spr_u203C_ + i, sprww);
      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u2525__u2447__uFEFF__u2014_/* $VF was: spr┥⑇﻿— */();
      spr_u2030__u250D_/* $VF was: spr‰┍ */(i, j, this.spr_u201D_);
      super.spr_u2031_.spr_u258D__u2510_/* $VF was: spr▍┐ */(this.spr_u203C_ + i, j);
      this.spr_u2031_ = super.spr_u2031_.spr_u201D_/* $VF was: spr” */();
   }
   private void spr_u2525__u2447__uFEFF__u2014_() {
      if (this.spr_u2031_ != super.spr_u2031_.spr_u201D_()) {
         throw new IllegalStateException(sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e9-*&\u000768+k)\":<\u007f\",k6%)*3\";k=.<**8:k+#:k*%;.-'&\"1,\u007f\n-9>2\u0013\",?\u007f<>8\u007f&0/6-6.;e"));
      }
   }

}
