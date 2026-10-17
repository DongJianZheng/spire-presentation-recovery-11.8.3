package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;

@sprrsa
public class spralq implements sprmy, sprww, sproq, spruga, sprpha, sprkq, Map {
   private sprsgia spr_u2021_;
   private Object spr_u2022_ = new Object();
   private sprebka[] spr_u00AE_;
   private int spr_u00A9_;
   private static final sprusca spr_u2019_;
   private float spr_u00B6_;
   private volatile int spr_u201C_;
   private int spr_u2018_;
   private sprww spr_u2020_;
   private int spr_u2026_;
   private sprhwa spr_u203C_;
   private volatile boolean spr_u201D_;
   private sprww spr_u2031_;

   public spralq(int i, sprhwa sprhwa) {
      this(i, 1.0F, sprhwa);
   }

   public spralq(sprmy sprmy, float f) {
      this(sprmy, f, (sprhwa)null);
   }

   @Deprecated
   public spralq(sprmy sprmy, float f, sprrla sprrla, Comparator comparator) {
      this(sprmy != null ? sprmy.size() : 0, f, sprrla, comparator);
      if (sprmy == null) {
         throw new sprkyja("d", sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q8v%|>{0g(52t?{>aqw45?`=y"));
      }

      spryra spryrax = sprmy.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (spryrax.hasNext()) {
         Object object = spryrax.spr_u2447_/* $VF was: spr⑇ */();
         spryrax = spryrax;
         this.spr_u2545__u00AC_/* $VF was: spr╅¬ */(object, spryrax.spr_u2540_/* $VF was: spr╀ */());
      }
   }

   @Override
   public boolean containsValue(Object object) {
      if (object == null) {
         int i = this.spr_u00AE_.length;

         while (--i >= 0) {
            if (this.spr_u00AE_[i].spr_u2026_ != null && this.spr_u00AE_[i].spr_u2026_ != this.spr_u00AE_ && this.spr_u00AE_[i].spr_u201D_ == null) {
               return true;
            }
         }
      } else {
         int j = this.spr_u00AE_.length;

         while (--j >= 0) {
            Object object1 = this.spr_u00AE_[j].spr_u201D_;
            if (this.spr_u00AE_[j].spr_u201D_ != null && object1.equals(object)) {
               return true;
            }
         }
      }

      return false;
   }

   public spralq() {
      this(0, 1.0F);
   }

   public void spr_u2538__u252F_/* $VF was: spr┸┯ */(sprvvja sprvvja, int i) {
      sprebka[] asprebka = this.spr_u00AE_;
      int j = this.spr_u00AE_.length;

      while (--j >= 0) {
         Object object = asprebka[j].spr_u2026_;
         if (asprebka[j].spr_u2026_ != null && object != this.spr_u00AE_) {
            sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(object, i);
            i++;
         }
      }
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array", sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("5[\u0006H\r\t\u0017H\u001aG\u001b]TK\u0011\t\u001a\\\u0018E"));
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1) {
         throw new sprquha(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z?y(5\"|?r=pqq8x4{\"|>{0yqt#g0l\"50g45\"`!e>g%p557z#5%}45#p `4f%p550v%|>{"));
      }

      if (i < 0) {
         throw new sprawja(
            sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015[\u0006H\r`\u001aM\u0011Q"), sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fz?8?p6t%|'pq{$x3p#5#p `8g4q")
         );
      }

      if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < this.spr_u2026_) {
         throw new sprquha(
            sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0L\u0007]\u001dG\u0015]\u001dF\u001a\t\u0015[\u0006H\r\t\u001dZTG\u001b]TE\u001bG\u0013\t\u0011G\u001b\\\u0013AT]\u001b\t\u0017F\u0004PTH\u0018ET]\u001cLT@\u0000L\u0019ZT@\u001a\t\u0000A\u0011\t\u0017F\u0018E\u0011J\u0000@\u001bGZ\t7A\u0011J\u001f\t\u0015[\u0006H\r\t\u001dG\u0010L\f\t\u0015G\u0010\t\u0018L\u001aN\u0000A"
            )
         );
      }

      this.spr_u2514__u252F_/* $VF was: spr└┯ */(sprvvja, i);
   }

   @Override
   public void spr_u257E__u00A9_/* $VF was: spr╾© */(Object object) {
      if (this.spr_u00AE_ == null) {
         if (this.spr_u2021_ == null) {
            throw new sprnmia(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e{\u0015p\"p#|0y8o0a8z?5<p%}>qqb0fqv0y=p55&}8y45%}45>w;p2aqb0fq{>aqw4|?rqq4f4g8t=|+p5;"));
         }

         int i = 0;
         Comparator comparator = null;
         sprrla sprrla = null;
         Object[] aobject = null;
         Object[] aobject1 = null;
         sprwfia sprwfia = this.spr_u2021_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

         while (sprwfia.hasNext()) {
            switch (spr_u2019_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprwfia.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 0:

                  this.spr_u00B6_ = this.spr_u2021_.spr_u2578__u222D__uFEFF__u2014_/* $VF was: spr╸∭﻿— */(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("8F\u0015M2H\u0017]\u001b["));
                  break;
               case 1:
                  i = this.spr_u2021_.spr_u257C__u222D__uFEFF__u2014_/* $VF was: spr╼∭﻿— */(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019t\"}\u0002|+p"));
                  break;
               case 2:
                  this.spr_u203C_ = (sprhwa)this.spr_u2021_
                     .spr_u25A8__u222D__uFEFF__u2014_/* $VF was: spr▨∭﻿— */(
                        sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0011P7F\u0019Y\u0015[\u0011["), spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprhwa.class)
                     );
                  break;
               case 3:
                  comparator = (Comparator)this.spr_u2021_
                     .spr_u25A8__u222D__uFEFF__u2014_/* $VF was: spr▨∭﻿— */(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012z<e0g4g"), spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Comparator.class));
                  break;
               case 4:
                  sprrla = (sprrla)this.spr_u2021_
                     .spr_u25A8__u222D__uFEFF__u2014_/* $VF was: spr▨∭﻿— */(
                        sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("<H\u0007A7F\u0010L$[\u001b_\u001dM\u0011["), spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprrla.class)
                     );
                  break;
               case 5:
                  aobject = (Object[])this.spr_u2021_
                     .spr_u25A8__u222D__uFEFF__u2014_/* $VF was: spr▨∭﻿— */(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ap(f"), spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Object[].class));
                  break;
               case 6:
                  aobject1 = (Object[])this.spr_u2021_
                     .spr_u25A8__u222D__uFEFF__u2014_/* $VF was: spr▨∭﻿— */(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"H\u0018\\\u0011Z"), spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Object[].class));
            }
         }

         this.spr_u2018_ = (int)(this.spr_u00B6_ * i);
         if (this.spr_u203C_ == null && (comparator != null || sprrla != null)) {
            this.spr_u203C_ = new sprzcka(comparator, sprrla);
         }

         this.spr_u00AE_ = this.spr_u2153__u252F_/* $VF was: spr⅓┯ */(i);
         if (aobject == null) {
            throw new sprnmia(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005}45\u001ap(fqs>gqa9|\"55|2a8z?t#lqt#pqx8f\"|?r"));
         }

         if (aobject1 == null) {
            throw new sprnmia(
               sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  " A\u0011\t\"H\u0018\\\u0011ZTO\u001b[T]\u001c@\u0007\t\u0010@\u0017]\u001dF\u001aH\u0006PTH\u0006LTD\u001dZ\u0007@\u001aN"
               )
            );
         }

         if (aobject.length != aobject1.length) {
            throw new sprnmia(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("A9pq~4l\"50{55't=`4fqt#g0l\"59t'pqq8s7p#p?aqf8o4f"));
         }

         int j;
         for (int k = j = 0; k < aobject.length; k = j) {
            if (aobject[j] == null) {
               throw new sprnmia(
                  sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(";G\u0011\t\u001bOT]\u001cLTZ\u0011[\u001dH\u0018@\u000eL\u0010\t\u001fL\rZT@\u0007\t\u001a\\\u0018E")
               );
            }

            this.spr_u2513__u2529_/* $VF was: spr┓┩ */(aobject[j], aobject1[j++], true);
         }

         this.spr_u201C_ = this.spr_u2021_.spr_u257C__u222D__uFEFF__u2014_/* $VF was: spr╼∭﻿— */("Version");
         this.spr_u2021_ = null;
      }
   }

   public static spralq spr_u233C__u252F_/* $VF was: spr⌼┯ */(spralq spralq) {
      if (spralq == null) {
         throw new sprkyja("table");
      } else {
         return new sprcyja(spralq);
      }
   }

   @Override
   public Object remove(Object object) {
      Object object1 = this.spr_u2447__u00A9_/* $VF was: spr⑇© */(object);
      this.spr_u2527__u00AC_/* $VF was: spr┧¬ */(object);
      return object1;
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2022_;
   }

   @Override
   public Object put(Object object, Object object1) {
      Object object2 = this.spr_u2447__u00A9_/* $VF was: spr⑇© */(object);
      this.spr_u257A__u00AC_/* $VF was: spr╺¬ */(object, object1);
      return object2;
   }

   public spralq(sprhwa sprhwa) {
      this(0, 1.0F, sprhwa);
   }

   @Override
   public void spr_u257A__u00AC_/* $VF was: spr╺¬ */(Object object, Object object1) {
      this.spr_u2513__u2529_/* $VF was: spr┓┩ */(object, object1, false);
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public Set keySet() {
      Object[] aobject = new Object[this.size()];
      boolean flag = true;
      sprvvja sprvvja = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject);
      this.spr_u257C__u00AC_/* $VF was: spr╼¬ */().copyTo(sprvvja, 0);
      return new sprubka(this, sprvvja);
   }

   @Deprecated
   public spralq(int i, sprrla sprrla, Comparator comparator) {
      this(i, 1.0F, sprrla, comparator);
   }

   @Override
   public void spr_u2545__u00AC_/* $VF was: spr╅¬ */(Object object, Object object1) {
      this.spr_u2513__u2529_/* $VF was: spr┓┩ */(object, object1, true);
   }

   public spralq(boolean i) {
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   @Override
   public Object spr_u2447__u00A9_/* $VF was: spr⑇© */(Object object) {
      synchronized (this) {
         long i = 0L;
         long j = 0L;
         sprebka sprebka = new sprebka();
         if (object == null) {
            throw new sprkyja("key", sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("?L\r\t\u0017H\u001aG\u001b]TK\u0011\t\u001a\\\u0018E"));
         }

         sprebka[] asprebka = this.spr_u00AE_;
         long[] along2 = new long[1];
         boolean flag = true;
         along2[0] = i;
         long[] along = along2;
         along2 = new long[1];
         flag = true;
         along2[0] = j;
         long[] along1 = along2;
         long i1 = this.spr_u2545__u252F_/* $VF was: spr╅┯ */(object, this.spr_u00AE_.length, along, along1);
         i = along[0];
         j = along1[0];
         int j1 = 0;
         int k1 = (int)((i & 4294967295L) % this.spr_u00AE_.length);

         do {
            int l = 0;

            int k;
            do {
               k = this.spr_u201C_;
               l++;
               asprebka[k1].spr_u2544__u2446__uFEFF__u2014_/* $VF was: spr╄⑆﻿— */(sprebka);
               if (l % 8 == 0) {
                  sprziha.spr_u2109__u21C7__uFEFF__u2014_/* $VF was: spr℉⇇﻿— */(1);
               }
            } while (this.spr_u201D_ || k != this.spr_u201C_);

            if (sprebka.spr_u2026_ == null) {
               break;
            }

            if ((sprebka.spr_u203C_ & 2147483647) == (i1 & 4294967295L) && this.spr_u2593__u252F_/* $VF was: spr▓┯ */(sprebka.spr_u2026_, object)) {
               return sprebka.spr_u201D_;
            }

            k1 = (int)((k1 + (j & 4294967295L)) % this.spr_u00AE_.length);
         } while (sprebka.spr_u203C_ < 0 && ++j1 < this.spr_u00AE_.length);

         return null;
      }
   }

   public spralq(int i, float f) {
      if (i < 0) {
         throw new sprawja(
            sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("2t!t2|%l"),
            sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(":F\u001a\u0004\u001aL\u0013H\u0000@\u0002LTG\u0001D\u0016L\u0006\t\u0006L\u0005\\\u001d[\u0011M")
         );
      }

      if (!(f < 0.1F) && !(f > 1.0F) && !Float.isNaN(f)) {
         this.spr_u00B6_ = 0.72F * f;
         double d0;
         if ((d0 = i / this.spr_u00B6_) > 2.147483647E9) {
            throw new sprquha(
               sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0019t\"}%t3y42\"52t!t2|%lqz'p#s=z&p550{55&p?aq{4r0a8c4;qV9p2~qy>t557t2a>g}52t!t2|%lqt?qqa9pqv$g#p?aqf8o45>sqa9pqa0w=p"
               )
            );
         }

         int j = d0 > 11.0 ? spryega.spr_u250F__u2042__uFEFF__u2014_/* $VF was: spr┏⁂﻿— */((int)d0) : 11;
         this.spr_u00AE_ = this.spr_u2153__u252F_/* $VF was: spr⅓┯ */(j);
         this.spr_u2018_ = (int)(this.spr_u00B6_ * j);
         this.spr_u201D_ = false;
      } else {
         String s = sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("=z0q\u0017t2a>g");
         String s1 = sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "e\u001bH\u0010\t\u0012H\u0017]\u001b[TG\u0011L\u0010ZT]\u001b\t\u0016LTK\u0011]\u0003L\u0011GTRDTTH\u001aMTRET"
         );
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = 0.1;
         aobject[1] = 1.0;
         throw new sprawja(s, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
      }
   }

   @Override
   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(Object object) {
      return this.containsKey(object);
   }

   public spralq(sprmy sprmy, sprhwa sprhwa) {
      this(sprmy, 1.0F, sprhwa);
   }

   public void spr_u2121__u252F_/* $VF was: spr℡┯ */(sprvvja sprvvja, int i) {
      sprebka[] asprebka = this.spr_u00AE_;
      int j = this.spr_u00AE_.length;

      while (--j >= 0) {
         Object object = asprebka[j].spr_u2026_;
         if (asprebka[j].spr_u2026_ != null && object != this.spr_u00AE_) {
            sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(asprebka[j].spr_u201D_, i);
            i++;
         }
      }
   }

   @Override
   public boolean isEmpty() {
      return this.spr_u2026_ == 0;
   }

   public spralq(sprsgia sprsgia, sprpjia sprpjia) {
      this.spr_u2021_ = sprsgia;
   }

   @Override
   public sprww spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprozja(this);
      }

      return this.spr_u2020_;
   }

   @Override
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return false;
   }

   public sprzwja[] spr_uFEFF__u2014__u252E_/* $VF was: spr﻿—┮ */() {
      sprzwja[] asprzwja1 = new sprzwja[this.spr_u2026_];
      boolean flag = true;
      sprzwja[] asprzwja = asprzwja1;
      int i = 0;
      sprebka[] asprebka = this.spr_u00AE_;
      int j = this.spr_u00AE_.length;

      while (--j >= 0) {
         Object object = asprebka[j].spr_u2026_;
         if (asprebka[j].spr_u2026_ != null && object != this.spr_u00AE_) {
            asprzwja[i++] = new sprzwja(object, asprebka[j].spr_u201D_);
         }
      }

      return asprzwja;
   }

   @Override
   public void putAll(Map map) {
      Iterator iterator;
      Iterator iterator1 = iterator = map.keySet().iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         Object object1 = map.get(object);
         this.put(object, object1);
      }
   }

   public spralq(int i) {
      this(i, 1.0F);
   }

   public int spr_u2580__u2530_/* $VF was: spr▀┰ */(Object object) {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u252B__u2018_/* $VF was: spr┫‘ */(object) : object.hashCode();
   }

   @Override
   public spryra spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprkfka(this, 3);
   }

   @Deprecated
   public spralq(sprmy sprmy, sprrla sprrla, Comparator comparator) {
      this(sprmy, 1.0F, sprrla, comparator);
   }

   @Deprecated
   public spralq(int i, float f, sprrla sprrla, Comparator comparator) {
      this(i, f);
      if (sprrla == null && comparator == null) {
         this.spr_u203C_ = null;
      } else {
         this.spr_u203C_ = new sprzcka(comparator, sprrla);
      }
   }

   static {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("8F\u0015M2H\u0017]\u001b[");
      astring[1] = sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019t\"}\u0002|+p");
      astring[2] = sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0011P7F\u0019Y\u0015[\u0011[");
      astring[3] = sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012z<e0g4g");
      astring[4] = sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("<H\u0007A7F\u0010L$[\u001b_\u001dM\u0011[");
      astring[5] = sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ap(f");
      astring[6] = sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"H\u0018\\\u0011Z");
      spr_u2019_ = new sprusca(astring);
   }

   @Override
   public void spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      long i = 0L;
      long j = 0L;
      sprebka sprebkax = new sprebka();
      if (object == null) {
         throw new sprkyja("key", sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ap(52t?{>aqw45?`=y"));
      }

      long[] along2 = new long[1];
      boolean flag = true;
      along2[0] = i;
      long[] along = along2;
      along2 = new long[1];
      flag = true;
      along2[0] = j;
      long[] along1 = along2;
      long k = this.spr_u2545__u252F_/* $VF was: spr╅┯ */(object, this.spr_u00AE_.length, along, along1);
      i = along[0];
      j = along1[0];
      int l = 0;
      int i1 = (int)((i & 4294967295L) % this.spr_u00AE_.length);
      spralq spralqx = this;

      while (true) {
         spralqx.spr_u00AE_[i1].spr_u2544__u2446__uFEFF__u2014_/* $VF was: spr╄⑆﻿— */(sprebkax);
         if ((sprebkax.spr_u203C_ & 2147483647) == (k & 4294967295L) && this.spr_u2593__u252F_/* $VF was: spr▓┯ */(sprebkax.spr_u2026_, object)) {
            this.spr_u201D_ = true;
            this.spr_u00AE_[i1].spr_u203C_ = (int)(this.spr_u00AE_[i1].spr_u203C_ & -2147483648L);
            if (this.spr_u00AE_[i1].spr_u203C_ != 0) {
               sprebka entry = this.spr_u00AE_[i1];
               spralqx = this;
               entry.spr_u2026_ = this.spr_u00AE_;
            } else {
               spralqx = this;
               this.spr_u00AE_[i1].spr_u2026_ = null;
            }

            spralqx.spr_u00AE_[i1].spr_u201D_ = null;
            this.spr_u2026_--;
            this.spr_u203B__u252F_/* $VF was: spr※┯ */();
            this.spr_u201D_ = false;
            return;
         }

         i1 = (int)((i1 + (j & 4294967295L)) % this.spr_u00AE_.length);
         if (sprebkax.spr_u203C_ >= 0 || ++l >= this.spr_u00AE_.length) {
            return;
         }

         spralqx = this;
      }
   }

   @Override
   public int size() {
      return this.spr_u2026_;
   }

   @Override
   public Collection values() {
      Object[] aobject = new Object[this.size()];
      boolean flag = true;
      sprvvja sprvvja = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject);
      this.spr_u2551__u00AC_/* $VF was: spr║¬ */().copyTo(sprvvja, 0);
      return new sprubka(this, sprvvja);
   }

   public spralq(sprmy sprmy, float f, sprhwa sprhwa) {
      this(sprmy != null ? sprmy.size() : 0, f, sprhwa);
      if (sprmy == null) {
         throw new sprkyja("d", sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u001dJ\u0000@\u001bG\u0015[\r\t\u0017H\u001aG\u001b]TK\u0011\t\u001a\\\u0018E"));
      }

      spryra spryrax = sprmy.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (spryrax.hasNext()) {
         Object object = spryrax.spr_u2447_/* $VF was: spr⑇ */();
         spryrax = spryrax;
         this.spr_u2545__u00AC_/* $VF was: spr╅¬ */(object, spryrax.spr_u2540_/* $VF was: spr╀ */());
      }
   }

   @Override
   public sprww spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprvyja(this);
      }

      return this.spr_u2031_;
   }

   public static Map spr_u3020__u252F_/* $VF was: spr〠┯ */(spralq spralq) {
      return spralq;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201C_;
   }

   @Override
   public boolean containsKey(Object object) {
      synchronized (this) {
         long i = 0L;
         long j = 0L;
         sprebka sprebka = new sprebka();
         if (object == null) {
            throw new sprkyja("key", sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ap(52t?{>aqw45?`=y"));
         }

         sprebka[] asprebka = this.spr_u00AE_;
         long[] along2 = new long[1];
         boolean flag = true;
         along2[0] = i;
         long[] along = along2;
         along2 = new long[1];
         flag = true;
         along2[0] = j;
         long[] along1 = along2;
         long k = this.spr_u2545__u252F_/* $VF was: spr╅┯ */(object, this.spr_u00AE_.length, along, along1);
         i = along[0];
         j = along1[0];
         int l = 0;
         int i1 = (int)((i & 4294967295L) % this.spr_u00AE_.length);

         while (true) {
            asprebka[i1].spr_u2544__u2446__uFEFF__u2014_/* $VF was: spr╄⑆﻿— */(sprebka);
            if (sprebka.spr_u2026_ == null) {
               return false;
            }

            if ((sprebka.spr_u203C_ & 2147483647) == (k & 4294967295L) && this.spr_u2593__u252F_/* $VF was: spr▓┯ */(sprebka.spr_u2026_, object)) {
               return true;
            }

            i1 = (int)((i1 + (j & 4294967295L)) % this.spr_u00AE_.length);
            if (sprebka.spr_u203C_ < 0) {
               if (++l < this.spr_u00AE_.length) {
                  continue;
               }
            }

            return false;
         }
      }
   }

   public spralq(sprmy sprmy) {
      this(sprmy, 1.0F);
   }

   public sprhwa spr_u3004__u252F_/* $VF was: spr〄┯ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2593__u252F_/* $VF was: spr▓┯ */(Object object, Object object1) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this.spr_u00AE_, object)) {
         return false;
      } else {
         return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2533__u2019_/* $VF was: spr┳’ */(object, object1) : object != null && object.equals(object1);
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprebka[] asprebka = this.spr_u00AE_;
      spralq spralq = new spralq(this.spr_u2026_, this.spr_u203C_);
      spralq.spr_u201C_ = this.spr_u201C_;
      spralq.spr_u00B6_ = this.spr_u00B6_;
      spralq.spr_u2026_ = 0;
      int i = this.spr_u00AE_.length;

      while (i > 0) {
         Object object = asprebka[--i].spr_u2026_;
         if (asprebka[i].spr_u2026_ != null && object != asprebka) {
            spralq.spr_u257A__u00AC_/* $VF was: spr╺¬ */(object, asprebka[i].spr_u201D_);
         }
      }

      return spralq;
   }

   @Override
   public Object get(Object object) {
      return this.spr_u2447__u00A9_/* $VF was: spr⑇© */(object);
   }

   @Deprecated
   public spralq(sprrla sprrla, Comparator comparator) {
      this(0, 1.0F, sprrla, comparator);
   }

   public static spralq spr_u2530__u252F_/* $VF was: spr┰┯ */(Map map) {
      return map == null ? null : new sprvdga(map);
   }

   @Override
   public Set entrySet() {
      sprzwja[] asprzwja;
      Entry[] aentry1 = new Entry[(asprzwja = this.spr_uFEFF__u2014__u252E_/* $VF was: spr﻿—┮ */()).length];
      boolean flag = true;
      Entry[] aentry = aentry1;

      int i;
      for (int j = i = 0; j < aentry.length; j = i) {
         int k = i;
         SimpleEntry simpleentry = new SimpleEntry<>(asprzwja[i].spr_u2447_/* $VF was: spr⑇ */(), asprzwja[i].spr_u2540_/* $VF was: spr╀ */());
         i++;
         aentry[k] = simpleentry;
      }

      return new sprubka(this, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aentry));
   }

   public spralq(int i, float f, sprhwa sprhwa) {
      this(i, f);
      this.spr_u203C_ = sprhwa;
   }

   @Override
   public void spr_u252F__u00AE_/* $VF was: spr┯® */(sprsgia sprsgia, sprpjia sprpjia) {
      if (sprsgia == null) {
         throw new sprkyja(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dG\u0012F"));
      }

      sprsgia.spr_u2535__u222E__uFEFF__u2014_/* $VF was: spr┵∮﻿— */(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dz0q\u0017t2a>g"), this.spr_u00B6_);
      sprsgia.spr_u2535__u222D__uFEFF__u2014_/* $VF was: spr┵∭﻿— */("Version", this.spr_u201C_);
      sprsgia sprsgiax;
      if (this.spr_u203C_ == null) {
         sprsgiax = sprsgia;
         sprsgia.spr_u2507__u222D__uFEFF__u2014_/* $VF was: spr┇∭﻿— */(
            sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7F\u0019Y\u0015[\u0011["), null, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Comparator.class)
         );
         sprsgia.spr_u2507__u222D__uFEFF__u2014_/* $VF was: spr┇∭﻿— */(
            sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019t\"}\u0012z5p\u0001g>c8q4g"), null, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprrla.class)
         );
      } else if (this.spr_u203C_ instanceof sprzcka) {
         sprzcka sprzcka = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u203C_, sprzcka.class);
         sprsgiax = sprsgia;
         sprsgia.spr_u2507__u222D__uFEFF__u2014_/* $VF was: spr┇∭﻿— */(
            sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7F\u0019Y\u0015[\u0011["),
            sprzcka.spr_u2109__u2525_/* $VF was: spr℉┥ */(),
            spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Comparator.class)
         );
         sprsgia.spr_u2507__u222D__uFEFF__u2014_/* $VF was: spr┇∭﻿— */(
            sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019t\"}\u0012z5p\u0001g>c8q4g"),
            sprzcka.spr_u252C__u2242__uFEFF__u2014_/* $VF was: spr┬≂﻿— */(),
            spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprrla.class)
         );
      } else {
         sprsgiax = sprsgia;
         sprsgia.spr_u2507__u222D__uFEFF__u2014_/* $VF was: spr┇∭﻿— */(
            sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0011P7F\u0019Y\u0015[\u0011["), this.spr_u203C_, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprhwa.class)
         );
      }

      sprsgiax.spr_u2535__u222D__uFEFF__u2014_/* $VF was: spr┵∭﻿— */(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019t\"}\u0002|+p"), this.spr_u00AE_.length);
      Object[] aobject2 = new Object[this.spr_u2026_];
      boolean flag = true;
      Object[] aobject1 = aobject2;
      Object[] aobject3 = new Object[this.spr_u2026_];
      flag = true;
      Object[] aobject = aobject3;
      this.spr_u2538__u252F_/* $VF was: spr┸┯ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject1), 0);
      this.spr_u2121__u252F_/* $VF was: spr℡┯ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0);
      sprsgia.spr_u2507__u222D__uFEFF__u2014_/* $VF was: spr┇∭﻿— */(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("?L\rZ"), aobject1, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Object[].class));
      sprsgia.spr_u2507__u222D__uFEFF__u2014_/* $VF was: spr┇∭﻿— */(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007t=`4f"), aobject, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Object[].class));
   }

   @Override
   public void clear() {
      if (this.spr_u2026_ != 0) {
         int j = 0;
         this.spr_u201D_ = true;

         for (int i = 0; j < this.spr_u00AE_.length; j = i) {
            this.spr_u00AE_[i].spr_u203C_ = 0;
            this.spr_u00AE_[i].spr_u2026_ = null;
            this.spr_u00AE_[i++].spr_u201D_ = null;
         }

         this.spr_u2026_ = 0;
         this.spr_u00A9_ = 0;
         this.spr_u203B__u252F_/* $VF was: spr※┯ */();
         this.spr_u201D_ = false;
      }
   }

// REVIEW-ONLY method additions for spralq; paste into a fresh candidate only after review.
// The long spr_u2513__u2529_ synchronized method is CFR-derived and has a MonitorExit warning.
// Original JAR was used only for decompilation/bytecode evidence, never as compile/runtime patch.

private /* synthetic */ void spr_u203B__u252F_() {
        ++this.spr_u201C_;
    }

private /* synthetic */ void spr_u2514__u252F_(sprvvja arg0, int arg1) {
        spralq spralq2 = this;
        sprebka[] sprebkaArray = spralq2.spr_u00AE_;
        int n = spralq2.spr_u00AE_.length;
        while (--n >= 0) {
            Object object = sprebkaArray[n].spr_u2026_;
            if (object == null || object == this.spr_u00AE_) continue;
            sprnyja sprnyja2 = new sprnyja(object, sprebkaArray[n].spr_u201D_);
            arg0.spr_u2521__u2449__uFEFF__u2014_(sprnyja2.spr_u215C__u2530_(), arg1);
            ++arg1;
        }
    }

private /* synthetic */ sprebka[] spr_u2153__u252F_(int arg0) {
        int n;
        sprebka[] sprebkaArray = new sprebka[arg0];
        int n2 = n = 0;
        while (n2 < sprebkaArray.length) {
            sprebkaArray[n++] = new sprebka();
            n2 = n;
        }
        return sprebkaArray;
    }

private /* synthetic */ void spr_u2513__u2529_(Object arg0, Object arg1, boolean arg2) {
        spralq spralq2 = this;
        synchronized (spralq2) {
            block16: {
                spralq spralq3;
                long l = 0L;
                long l2 = 0L;
                if (arg0 == null) {
                    throw new sprkyja("key", sprogb.spr_u2156__u201C_("\u001ap(52t?{>aqw45?`=y"));
                }
                spralq spralq4 = this;
                if (spralq4.spr_u2026_ >= spralq4.spr_u2018_) {
                    this.spr_u2580__u252F_();
                } else {
                    spralq spralq5 = this;
                    if (spralq5.spr_u00A9_ > spralq5.spr_u2018_ && this.spr_u2026_ > 100) {
                        this.spr_u2120__u252F_();
                    }
                }
                long[] lArray = new long[1];
                lArray[0] = l;
                long[] lArray2 = lArray;
                long[] lArray3 = new long[1];
                lArray3[0] = l2;
                long[] lArray4 = lArray3;
                spralq spralq6 = this;
                long l3 = spralq6.spr_u2545__u252F_(arg0, spralq6.spr_u00AE_.length, lArray2, lArray4);
                l = lArray2[0];
                l2 = lArray4[0];
                int n = 0;
                int n2 = -1;
                int n3 = (int)((l & 0xFFFFFFFFL) % (long)this.spr_u00AE_.length);
                int n4 = n2;
                while (true) {
                    if (n4 == -1 && this.spr_u00AE_[n3].spr_u2026_ == this.spr_u00AE_ && this.spr_u00AE_[n3].spr_u203C_ < 0) {
                        n2 = n3;
                    }
                    if (this.spr_u00AE_[n3].spr_u2026_ == null || this.spr_u00AE_[n3].spr_u2026_ == this.spr_u00AE_ && ((long)this.spr_u00AE_[n3].spr_u203C_ & 0x80000000L) == 0L) {
                        if (n2 != -1) {
                            n3 = n2;
                        }
                        spralq spralq7 = this;
                        spralq7.spr_u201D_ = true;
                        spralq7.spr_u00AE_[n3].spr_u201D_ = arg1;
                        spralq7.spr_u00AE_[n3].spr_u2026_ = arg0;
                        spralq7.spr_u00AE_[n3].spr_u203C_ |= (int)(l3 & 0xFFFFFFFFL);
                        ++spralq7.spr_u2026_;
                        spralq7.spr_u203B__u252F_();
                        this.spr_u201D_ = false;
                        spralq3 = spralq2;
                        break block16;
                    }
                    if ((long)(this.spr_u00AE_[n3].spr_u203C_ & Integer.MAX_VALUE) == (l3 & 0xFFFFFFFFL)) {
                        spralq spralq8 = this;
                        if (spralq8.spr_u2593__u252F_(spralq8.spr_u00AE_[n3].spr_u2026_, arg0)) {
                            if (arg2) {
                                Object[] objectArray = new Object[2];
                                objectArray[0] = this.spr_u00AE_[n3].spr_u2026_;
                                objectArray[1] = arg0;
                                throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_(sprupn.spr_u2156__u201C_("`\u0000L\u0019\t\u001cH\u0007\t\u0015E\u0006L\u0015M\r\t\u0016L\u0011GTH\u0010M\u0011MZ\t?L\r\t\u001dGTM\u001dJ\u0000@\u001bG\u0015[\r\u0013T\u000e\u000f\u0019\t\u000eT\t?L\r\t\u0016L\u001dG\u0013\t\u0015M\u0010L\u0010\u0013T\u000e\u000f\u0018\t\u000e"), objectArray));
                            }
                            this.spr_u201D_ = true;
                            this.spr_u00AE_[n3].spr_u201D_ = arg1;
                            this.spr_u203B__u252F_();
                            this.spr_u201D_ = false;
                            spralq3 = spralq2;
                            break block16;
                        }
                    }
                    if (n2 == -1 && this.spr_u00AE_[n3].spr_u203C_ >= 0) {
                        spralq spralq9 = this;
                        spralq9.spr_u00AE_[n3].spr_u203C_ = (int)((long)spralq9.spr_u00AE_[n3].spr_u203C_ | Integer.MIN_VALUE);
                        ++spralq9.spr_u00A9_;
                    }
                    n3 = (int)(((long)n3 + (l2 & 0xFFFFFFFFL)) % (long)this.spr_u00AE_.length);
                    if (++n >= this.spr_u00AE_.length) break;
                    n4 = n2;
                }
                if (n2 == -1) {
                    throw new spreica(sprogb.spr_u2156__u201C_("\u0019t\"}%t3y458{\"p#aqs0|=p5;qY>t557t2a>gqa>zq}8r9;"));
                }
                spralq spralq10 = this;
                spralq10.spr_u201D_ = true;
                spralq10.spr_u00AE_[n2].spr_u201D_ = arg1;
                spralq10.spr_u00AE_[n2].spr_u2026_ = arg0;
                spralq10.spr_u00AE_[n2].spr_u203C_ |= (int)(l3 & 0xFFFFFFFFL);
                ++spralq10.spr_u2026_;
                spralq10.spr_u203B__u252F_();
                this.spr_u201D_ = false;
                spralq3 = spralq2;
            }
            // ** MonitorExit[v7] (shouldn't be in output)
            return;
        }
    }

    // Reconstructed directly from original Code offsets 0..40; CFR emitted invalid void locals.
    private long spr_u2545__u252F_(Object object, int capacity, long[] primaryHashOut, long[] probeStepOut) {
        long hash = (long)(this.spr_u2580__u2530_(object) & Integer.MAX_VALUE);
        primaryHashOut[0] = hash;
        probeStepOut[0] = 1L + ((((primaryHashOut[0] & 0xFFFFFFFFL) >> 5) + 1L) % (long)(capacity - 1));
        return hash;
    }

    // Original ACC_BRIDGE iterator():sprtca delegates to spr∭¬; javac may synthesize
    // the Iterator-returning bridge when compiling this covariant method.
    public sprtca iterator() {
        return this.spr_u222D__u00AC_();
    }


// REVIEW-ONLY; no shared source modified.

// spr℠┯ ()V
    private /* synthetic */ void spr_u2120__u252F_() {
        spralq spralq2 = this;
        spralq2.spr_u222B__u252F_(spralq2.spr_u00AE_.length);
    }

// spr∫┯ (I)V
    private /* synthetic */ void spr_u222B__u252F_(int n) {
        int n2;
        this.spr_u00A9_ = 0;
        sprebka[] sprebkaArray = this.spr_u2153__u252F_(n);
        int n3 = n2 = 0;
        while (n3 < this.spr_u00AE_.length) {
            sprebka sprebka2 = this.spr_u00AE_[n2].spr_u215C__u2530_();
            if (sprebka2.spr_u2026_ != null && sprebka2.spr_u2026_ != this.spr_u00AE_) {
                sprebka sprebka3 = sprebka2;
                this.spr_u2581__u2530_(sprebkaArray, sprebka3.spr_u2026_, sprebka3.spr_u201D_, sprebka2.spr_u203C_ & Integer.MAX_VALUE);
            }
            n3 = ++n2;
        }
        this.spr_u201D_ = true;
        this.spr_u00AE_ = sprebkaArray;
        this.spr_u2018_ = (int)(this.spr_u00B6_ * (float)n);
        this.spr_u203B__u252F_();
        this.spr_u201D_ = false;
    }

// spr▀┯ ()V
    private /* synthetic */ void spr_u2580__u252F_() {
        int n = spryega.spr_u250F__u2042__uFEFF__u2014_(this.spr_u00AE_.length * 2);
        this.spr_u222B__u252F_(n);
    }

// spr▁┰ ([Lcom/spire/presentation/packages/sprebka;Ljava/lang/Object;Ljava/lang/Object;I)V
    private /* synthetic */ void spr_u2581__u2530_(sprebka[] arg0, Object arg1, Object arg2, int arg3) {
        long l = arg3;
        long l2 = 1L + (((l & 0xFFFFFFFFL) >> 5) + 1L) % (long)(arg0.length - 1);
        int n = (int)((l & 0xFFFFFFFFL) % (long)arg0.length);
        sprebka[] sprebkaArray = arg0;
        while (true) {
            if (sprebkaArray[n].spr_u2026_ == null || arg0[n].spr_u2026_ == this.spr_u00AE_) {
                arg0[n].spr_u201D_ = arg2;
                arg0[n].spr_u2026_ = arg1;
                arg0[n].spr_u203C_ |= arg3;
                return;
            }
            if (arg0[n].spr_u203C_ >= 0) {
                arg0[n].spr_u203C_ = (int)((long)arg0[n].spr_u203C_ | Integer.MIN_VALUE);
                ++this.spr_u00A9_;
            }
            n = (int)(((long)n + (l2 & 0xFFFFFFFFL)) % (long)arg0.length);
            sprebkaArray = arg0;
        }
    }


    // Original public static synthetic accessors used by sprkfka.
    public static int spr_u252F__u252F_(spralq owner) {
        return owner.spr_u201C_;
    }
    public static sprebka[] spr_u2523__u252F_(spralq owner) {
        return owner.spr_u00AE_;
    }
}
