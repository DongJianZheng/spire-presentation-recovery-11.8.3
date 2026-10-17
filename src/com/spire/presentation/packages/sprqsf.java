package com.spire.presentation.packages;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;

public final class sprqsf implements Serializable {
   private List<sprknf> spr_u2021_;
   private final List<sprrof> spr_u2022_;
   private Map<Integer, sprknf> spr_u00AE_;
   private transient spraof spr_u00A9_;
   private static final long spr_u2019_ = 1L;
   private sprknf spr_u00B6_;
   private Stack<sprknf> spr_u201C_;
   private transient int spr_u2018_;
   private int spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private final int spr_u201D_;
   private Map<Integer, LinkedList<sprknf>> spr_u2031_;

   private sprqsf(spraof alphabet, int depth, int leafCount, int flags) {
      this.spr_u00A9_ = alphabet;
      this.spr_u201D_ = depth;
      this.spr_u2018_ = flags;
      this.spr_u2020_ = leafCount;
      if (leafCount > depth || depth < 2 || (depth - leafCount) % 2 != 0) {
         throw new IllegalArgumentException(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("O8J1A5JtP5J!Ct@;Ttd\u0010utV5T5K1R1TtM"));
      }

      this.spr_u2021_ = new ArrayList<>();
      this.spr_u2031_ = new TreeMap<>();
      this.spr_u201C_ = new Stack<>();
      this.spr_u2022_ = new ArrayList<>();
      for (int index = 0; index < depth - leafCount; index++) {
         this.spr_u2022_.add(new sprrof(index));
      }

      this.spr_u00AE_ = new TreeMap<>();
      this.spr_u203C_ = 0;
      this.spr_u2026_ = false;
   }

   public int spr_u258F__u222F_/* $VF was: spr▏∯ */() {
      return this.spr_u201D_;
   }

   public sprqsf spr_u25CF__u222E_/* $VF was: spr●∮ */(sprlem sprlem) {
      return new sprqsf(this, sprlem);
   }

   public sprqsf(sprlpf sprlpf, byte[] abyte, byte[] abyte1, sprrqf sprrqf) {
      this(
         sprlpf.spr_u21AE__u2242_/* $VF was: spr↮≂ */(),
         sprlpf.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         sprlpf.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
         (1 << sprlpf.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) - 1
      );
      this.spr_u2501__u222F_/* $VF was: spr━∯ */(abyte, abyte1, sprrqf);
   }

   public boolean spr_u224C__u203B_/* $VF was: spr≌※ */() {
      return this.spr_u2026_;
   }

   public sprknf spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return this.spr_u00B6_;
   }

   public sprqsf spr_u257E__u222F_/* $VF was: spr╾∯ */(int i, sprlem sprlem) {
      return new sprqsf(this, i, sprlem);
   }

   public sprqsf(sprlpf sprlpf, int i, int j) {
      this(sprlpf.spr_u21AE__u2242_/* $VF was: spr↮≂ */(), sprlpf.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), sprlpf.spr_u2522__u2046_/* $VF was: spr┢⁆ */(), j);
      this.spr_u2018_ = i;
      this.spr_u203C_ = j;
      this.spr_u2026_ = true;
   }

   public int spr_u2109__u222E_/* $VF was: spr℉∮ */() {
      return this.spr_u2018_;
   }

   public void spr_u2524__u2042_/* $VF was: spr┤⁂ */() {
      this.spr_u2026_ = true;
   }

   public sprqsf spr_u2019__u222F_/* $VF was: spr’∯ */(byte[] abyte, byte[] abyte1, sprrqf sprrqf) {
      return new sprqsf(this, abyte, abyte1, sprrqf);
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u203C_;
   }

   public sprqsf(sprlpf sprlpf, byte[] abyte, byte[] abyte1, sprrqf sprrqf, int i) {
      this(
         sprlpf.spr_u21AE__u2242_/* $VF was: spr↮≂ */(),
         sprlpf.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         sprlpf.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
         (1 << sprlpf.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) - 1
      );
      this.spr_u2501__u222F_/* $VF was: spr━∯ */(abyte, abyte1, sprrqf);

      while (this.spr_u203C_ < i) {
         this.spr_u2501__u222F_/* $VF was: spr━∯ */(abyte, abyte1, sprrqf);
         this.spr_u2026_ = false;
      }
   }

   public sprqsf(sprqsf sprqsf) {
      this.spr_u00A9_ = new spraof(sprqsf.spr_u00A9_.spr_u253E__u2013_/* $VF was: spr┾– */());
      this.spr_u201D_ = sprqsf.spr_u201D_;
      this.spr_u2020_ = sprqsf.spr_u2020_;
      this.spr_u00B6_ = sprqsf.spr_u00B6_;
      this.spr_u2021_ = new ArrayList<>();
      this.spr_u2021_.addAll(sprqsf.spr_u2021_);
      this.spr_u2031_ = new TreeMap<>();
      Iterator iterator = sprqsf.spr_u2031_.keySet().iterator();

      for (Iterator iterator2 = iterator; iterator2.hasNext(); iterator2 = iterator) {
         Integer integer = (Integer)iterator.next();
         this.spr_u2031_.put(integer, (LinkedList<sprknf>)sprqsf.spr_u2031_.get(integer).clone());
      }

      this.spr_u201C_ = new Stack<>();
      this.spr_u201C_.addAll(sprqsf.spr_u201C_);
      this.spr_u2022_ = new ArrayList<>();
      iterator = sprqsf.spr_u2022_.iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         this.spr_u2022_.add(((sprrof)iterator.next()).spr_u2122__u2042_/* $VF was: spr™⁂ */());
      }

      this.spr_u00AE_ = new TreeMap<>(sprqsf.spr_u00AE_);
      this.spr_u203C_ = sprqsf.spr_u203C_;
      this.spr_u2018_ = sprqsf.spr_u2018_;
      this.spr_u2026_ = sprqsf.spr_u2026_;
   }

   private sprqsf(sprqsf source, sprlem state) {
      this.spr_u00A9_ = new spraof(new sprirf(state));
      this.spr_u201D_ = source.spr_u201D_;
      this.spr_u2020_ = source.spr_u2020_;
      this.spr_u00B6_ = source.spr_u00B6_;
      this.spr_u2021_ = new ArrayList<>(source.spr_u2021_);
      this.spr_u2031_ = new TreeMap<>();
      for (Integer key : source.spr_u2031_.keySet()) {
         this.spr_u2031_.put(key, (LinkedList<sprknf>)source.spr_u2031_.get(key).clone());
      }
      this.spr_u201C_ = new Stack<>();
      this.spr_u201C_.addAll(source.spr_u201C_);
      this.spr_u2022_ = new ArrayList<>();
      for (sprrof node : source.spr_u2022_) {
         this.spr_u2022_.add(node.spr_u2122__u2042_/* $VF was: spr™⁂ */());
      }
      this.spr_u00AE_ = new TreeMap<>(source.spr_u00AE_);
      this.spr_u203C_ = source.spr_u203C_;
      this.spr_u2018_ = source.spr_u2018_;
      this.spr_u2026_ = source.spr_u2026_;
      this.spr_u203C__u2242_();
   }

   private sprqsf(sprqsf source, byte[] first, byte[] second, sprrqf record) {
      this(source);
      this.spr_u2026_ = false;
      this.spr_u2501__u222F_(first, second, record);
   }

   private sprqsf(sprqsf source, int index, sprlem state) {
      this.spr_u00A9_ = new spraof(new sprirf(state));
      this.spr_u201D_ = source.spr_u201D_;
      this.spr_u2020_ = source.spr_u2020_;
      this.spr_u00B6_ = source.spr_u00B6_;
      this.spr_u2021_ = new ArrayList<>(source.spr_u2021_);
      this.spr_u2031_ = new TreeMap<>();
      for (Integer key : source.spr_u2031_.keySet()) {
         this.spr_u2031_.put(key, (LinkedList<sprknf>)source.spr_u2031_.get(key).clone());
      }
      this.spr_u201C_ = new Stack<>();
      this.spr_u201C_.addAll(source.spr_u201C_);
      this.spr_u2022_ = new ArrayList<>();
      for (sprrof node : source.spr_u2022_) {
         this.spr_u2022_.add(node.spr_u2122__u2042_/* $VF was: spr™⁂ */());
      }
      this.spr_u00AE_ = new TreeMap<>(source.spr_u00AE_);
      this.spr_u203C_ = source.spr_u203C_;
      this.spr_u2018_ = index;
      this.spr_u2026_ = source.spr_u2026_;
      this.spr_u203C__u2242_();
   }

   private void spr_u203C__u2242_() {
      if (this.spr_u2021_ == null) {
         throw new IllegalStateException(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5S N1H O7G O;H\u0004G Nt\u001bi\u0006:S8J"));
      }
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("J*L.Q!\u0018r\u0005oV:T#"));
      }
      if (this.spr_u201C_ == null) {
         throw new IllegalStateException(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("U G7Mt\u001bi\u0006:S8J"));
      }
      if (this.spr_u2022_ == null) {
         throw new IllegalStateException(sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(";J*]\u0007Y<P\u0006V<L.V,]<\u0018r\u0005oV:T#"));
      }
      if (this.spr_u00AE_ == null) {
         throw new IllegalStateException(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("?C1Vt\u001bi\u0006:S8J"));
      }
      if (!sprvof.spr_u2023__u2242_(this.spr_u201D_, this.spr_u203C_)) {
         throw new IllegalStateException(sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q!\\*@oQ!\u0018\r|\u001c\u0018<L.L*\u0018 M;\u0018 ^oZ M!\\<"));
      }
   }

   public List<sprknf> spr_u25A7__u222F_/* $VF was: spr▧∯ */() {
      ArrayList arraylist = new ArrayList();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2021_.iterator();

      while (iterator1.hasNext()) {
         sprknf sprknf = (sprknf)iterator.next();
         iterator1 = iterator;
         arraylist.add(sprknf);
      }

      return arraylist;
   }

   private void spr_u2501__u222F_/* $VF was: spr━∯ */(byte[] arg0, byte[] arg1, sprrqf arg2) {
      if (arg2 == null) {
         throw new NullPointerException(sprepy.spr_u2156__u201C_(";R'n5U<g0B&C'Ut\u001bi\u0006:S8J"));
      } else {
         sprdjf var4 = (sprdjf)((sprhnf)((sprhnf)(new sprhnf()).spr_u2103__u222E_(arg2.spr_u2592__u222F_())).spr_u251C__u222F_(arg2.spr_u25D0__u222E_())).spr_u2535__u2013_();
         sprjqf var5 = (sprjqf)((sprxjf)((sprxjf)(new sprxjf()).spr_u2103__u222E_(arg2.spr_u2592__u222F_())).spr_u251C__u222F_(arg2.spr_u25D0__u222E_())).spr_u2535__u2013_();

         int var6;
         for(int var10000 = var6 = 0; var10000 < 1 << this.spr_u201D_; var10000 = var6) {
            arg2 = (sprrqf)((sprtsf)((sprtsf)((sprtsf)(new sprtsf()).spr_u2103__u222E_(arg2.spr_u2592__u222F_())).spr_u251C__u222F_(arg2.spr_u25D0__u222E_())).spr_u2449__u222F_(var6).spr_u215B__u222F_(arg2.spr_u253C__u222F_()).spr_u2156__u222E_(arg2.spr_u2242__u222F_()).spr_u2582__u222F_(arg2.spr_u258C__u222F_())).spr_u2535__u2013_();
            this.spr_u00A9_.spr_u2158__u222E_(this.spr_u00A9_.spr_u2102__u222F_(arg1, arg2), arg0);
            sprojf var7 = this.spr_u00A9_.spr_u250A__u222F_(arg2);
            var4 = (sprdjf)((sprhnf)((sprhnf)((sprhnf)(new sprhnf()).spr_u2103__u222E_(var4.spr_u2592__u222F_())).spr_u251C__u222F_(var4.spr_u25D0__u222E_())).spr_u2026__u2242_(var6).spr_u2109__u222F_(var4.spr_u258F__u222F_()).spr_u3180__u222F_(var4.spr_u2327__u222F_()).spr_u2582__u222F_(var4.spr_u258C__u222F_())).spr_u2535__u2013_();
            sprknf var8 = sprvkf.spr_u257C__u222F_(this.spr_u00A9_, var7, var4);
            var5 = (sprjqf)((sprxjf)((sprxjf)((sprxjf)(new sprxjf()).spr_u2103__u222E_(var5.spr_u2592__u222F_())).spr_u251C__u222F_(var5.spr_u25D0__u222E_())).spr_u3180__u222F_(var6).spr_u2582__u222F_(var5.spr_u258C__u222F_())).spr_u2535__u2013_();

            for(sprqsf var13 = this; !var13.spr_u201C_.isEmpty() && ((sprknf)this.spr_u201C_.peek()).spr_u2525__uFEFF__u2014_() == var8.spr_u2525__uFEFF__u2014_(); var13 = this) {
               int var9;
               if ((var9 = var6 / (1 << var8.spr_u2525__uFEFF__u2014_())) == 1) {
                  this.spr_u2021_.add(var8);
               }

               if (var9 == 3 && var8.spr_u2525__uFEFF__u2014_() < this.spr_u201D_ - this.spr_u2020_) {
                  ((sprrof)this.spr_u2022_.get(var8.spr_u2525__uFEFF__u2014_())).spr_u2326__u2242_(var8);
               }

               if (var9 >= 3 && (var9 & 1) == 1 && var8.spr_u2525__uFEFF__u2014_() >= this.spr_u201D_ - this.spr_u2020_ && var8.spr_u2525__uFEFF__u2014_() <= this.spr_u201D_ - 2) {
                  if (this.spr_u2031_.get(var8.spr_u2525__uFEFF__u2014_()) == null) {
                     LinkedList var10;
                     (var10 = new LinkedList()).add(var8);
                     this.spr_u2031_.put(var8.spr_u2525__uFEFF__u2014_(), var10);
                  } else {
                     ((LinkedList)this.spr_u2031_.get(var8.spr_u2525__uFEFF__u2014_())).add(var8);
                  }
               }

               var5 = (sprjqf)((sprxjf)((sprxjf)((sprxjf)(new sprxjf()).spr_u2103__u222E_(var5.spr_u2592__u222F_())).spr_u251C__u222F_(var5.spr_u25D0__u222E_())).spr_u2109__u222F_(var5.spr_u258F__u222F_()).spr_u3180__u222F_((var5.spr_u2327__u222F_() - 1) / 2).spr_u2582__u222F_(var5.spr_u258C__u222F_())).spr_u2535__u2013_();
               var8 = sprvkf.spr_u25A5__u222F_(this.spr_u00A9_, (sprknf)this.spr_u201C_.pop(), var8, var5);
               var8 = new sprknf(var8.spr_u2525__uFEFF__u2014_() + 1, var8.spr_u2540_());
               var5 = (sprjqf)((sprxjf)((sprxjf)((sprxjf)(new sprxjf()).spr_u2103__u222E_(var5.spr_u2592__u222F_())).spr_u251C__u222F_(var5.spr_u25D0__u222E_())).spr_u2109__u222F_(var5.spr_u258F__u222F_() + 1).spr_u3180__u222F_(var5.spr_u2327__u222F_()).spr_u2582__u222F_(var5.spr_u258C__u222F_())).spr_u2535__u2013_();
            }

            ++var6;
            this.spr_u201C_.push(var8);
         }

         this.spr_u00B6_ = (sprknf)this.spr_u201C_.pop();
      }
   }
}
