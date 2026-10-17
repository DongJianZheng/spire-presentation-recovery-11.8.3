package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprbvh;
import com.spire.presentation.packages.sprggka;
import com.spire.presentation.packages.sprhwa;
import com.spire.presentation.packages.spriaka;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprnyja;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprpfka;
import com.spire.presentation.packages.sprpma;
import com.spire.presentation.packages.sprpzja;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprtq;
import com.spire.presentation.packages.sprueka;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvgp;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwyja;
import com.spire.presentation.packages.spryega;
import com.spire.presentation.packages.spryeka;
import com.spire.presentation.packages.sprzgka;
import java.util.Map;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

@sprrsa
public class sprtyo<TKey, TValue> implements sprtq<TKey, TValue> {
   private int spr_u2046_;
   private int spr_u2122_;
   private int spr_u2021_;
   private int[] spr_u2022_;
   private int spr_u00AE_;
   private Object[] spr_u00A9_;
   private static final int spr_u2019_ = -1;
   private int spr_u00B6_;
   private static final int spr_u201C_ = Integer.MIN_VALUE;
   private Object[] spr_u2018_;
   private sprpfka[] spr_u2020_;
   private static final sprusca spr_u2026_;
   private static final float spr_u203C_ = 0.9F;
   private static final int spr_u201D_ = 10;
   private sprhwa<TKey> spr_u2031_;

   public static <TKey, TValue> TKey spr_u2516__u251E_/* $VF was: spr┖┞ */(TKey object, TValue object1) {
      return (TKey)object;
   }

   @Override
   public void spr_u2545__u00AC_/* $VF was: spr╅¬ */(TKey object, TValue object1) {
      if (object == null) {
         throw new sprkyja("key");
      }

      int i;
      int j = ((i = this.spr_u2031_.spr_u252B__u2018_/* $VF was: spr┫‘ */((TKey)object) | -2147483648) & 2147483647) % this.spr_u2022_.length;

      int k;
      for (int l = k = this.spr_u2022_[j] - 1; l != -1; l = k = this.spr_u2020_[k].spr_u203C_) {
         if (this.spr_u2020_[k].spr_u2031_ == i && this.spr_u2031_.spr_u2533__u2019_/* $VF was: spr┳’ */((TKey)this.spr_u00A9_[k], (TKey)object)) {
            throw new sprquha(sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012;s0?0>0=!s\":!;u'=6u 4>0s>6,s4?'647,s0+< ! u:;s!;0s1:6'<<;2'*{"));
         }
      }

      if (++this.spr_u2122_ > this.spr_u2021_) {
         this.spr_u2021__u251E_/* $VF was: spr‡┞ */();
         j = (i & 2147483647) % this.spr_u2022_.length;
      }

      k = this.spr_u00AE_;
      sprtyo sprtyo;
      if (this.spr_u00AE_ == -1) {
         k = this.spr_u2046_++;
         sprtyo = this;
      } else {
         sprtyo = this;
         this.spr_u00AE_ = this.spr_u2020_[k].spr_u203C_;
      }

      sprtyo.spr_u2020_[k].spr_u2031_ = i;
      this.spr_u2020_[k].spr_u203C_ = this.spr_u2022_[j] - 1;
      this.spr_u2022_[j] = k + 1;
      this.spr_u00A9_[k] = object;
      this.spr_u2018_[k] = object1;
      this.spr_u00B6_++;
   }

   @Override
   public boolean spr_u215F__u00AC_/* $VF was: spr⅟¬ */(TKey object) {
      if (object == null) {
         throw new sprkyja("key");
      }

      int i = this.spr_u2031_.spr_u252B__u2018_/* $VF was: spr┫‘ */((TKey)object) | -2147483648;

      int j;
      for (int k = j = this.spr_u2022_[(i & 2147483647) % this.spr_u2022_.length] - 1; k != -1; k = j = this.spr_u2020_[j].spr_u203C_) {
         if (this.spr_u2020_[j].spr_u2031_ == i && this.spr_u2031_.spr_u2533__u2019_/* $VF was: spr┳’ */((TKey)this.spr_u00A9_[j], (TKey)object)) {
            return true;
         }
      }

      return false;
   }

   public sprtyo(sprtq<TKey, TValue> sprtq) {
      this(sprtq, null);
   }

   public static <K, V> sprtyo<K, V> spr_u322D__u20DF__u2525_/* $VF was: spr㈭⃟┥ */(HashMap<K, V> hashmap) {
      sprtyo sprtyo = new sprtyo();
      Iterator iterator;
      Iterator iterator1 = iterator = hashmap.entrySet().iterator();

      while (iterator1.hasNext()) {
         Entry entry = (Entry)iterator.next();
         iterator1 = iterator;
         sprtyo.spr_u2545__u00AC_/* $VF was: spr╅¬ */(entry.getKey(), entry.getValue());
      }

      return sprtyo;
   }

   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      Object object;
      sprueka[] asprueka = (object = sprvvja.spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja)) instanceof sprueka[] ? (sprueka[])object : null;
      if (asprueka != null) {
         this.spr_u2505__u251E_/* $VF was: spr┅┞ */(asprueka, i);
      } else {
         this.spr_u00B6__u251E_/* $VF was: spr¶┞ */(sprvvja, i);
         sprnyja[] asprnyja = object instanceof sprnyja[] ? (sprnyja[])object : null;
         if (asprnyja != null) {
            int j;
            for (int k = j = 0; k < this.spr_u2046_; k = ++j) {
               if ((this.spr_u2020_[j].spr_u2031_ & -2147483648) != 0) {
                  asprnyja[i++] = new sprnyja(this.spr_u00A9_[j], this.spr_u2018_[j]);
               }
            }
         } else {
            this.spr_u2446__u2525_/* $VF was: spr⑆┥ */(sprvvja, i, new spryeka(this));
         }
      }
   }

   public static <K, V> HashMap<K, V> spr_u2519__u2525_/* $VF was: spr┙┥ */(sprtyo<K, V> sprtyo) {
      HashMap hashmap = new HashMap();
      Iterator iterator;
      Iterator iterator1 = iterator = sprtyo.iterator();

      while (iterator1.hasNext()) {
         sprueka sprueka = (sprueka)iterator.next();
         iterator1 = iterator;
         hashmap.put(sprueka.spr_u2447_/* $VF was: spr⑇ */(), sprueka.spr_u2540_/* $VF was: spr╀ */());
      }

      return hashmap;
   }

   public sprtyo(sprtq<TKey, TValue> sprtq, sprhwa<TKey> sprhwa) {
      if (sprtq == null) {
         throw new sprkyja(sprvgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u0003\r\u001e\u0007\u0005\u0000\u000b\u001c\u0013"));
      }

      this.spr_u251B__u251E_/* $VF was: spr┛┞ */(sprtq.size(), sprhwa);
      Iterator iterator;
      Iterator iterator1 = iterator = sprtq.iterator();

      while (iterator1.hasNext()) {
         sprueka sprueka = (sprueka)iterator.next();
         iterator1 = iterator;
         this.spr_u2545__u00AC_/* $VF was: spr╅¬ */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */(), (TValue)sprueka.spr_u2540_/* $VF was: spr╀ */());
      }
   }

   public sprwyja<TKey, TValue> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprwyja<>(this);
   }

   public boolean spr_u2555__u2525_/* $VF was: spr╕┥ */() {
      return false;
   }

   @Override
   public boolean spr_u257B__u00AC_/* $VF was: spr╻¬ */(TKey object, Object[] aobject) {
      if (object == null) {
         throw new sprkyja("key");
      }

      int i = this.spr_u2031_.spr_u252B__u2018_/* $VF was: spr┫‘ */((TKey)object) | -2147483648;

      int j;
      for (int k = j = this.spr_u2022_[(i & 2147483647) % this.spr_u2022_.length] - 1; k != -1; k = j = this.spr_u2020_[j].spr_u203C_) {
         if (this.spr_u2020_[j].spr_u2031_ == i && this.spr_u2031_.spr_u2533__u2019_/* $VF was: spr┳’ */((TKey)this.spr_u00A9_[j], (TKey)object)) {
            aobject[0] = this.spr_u2018_[j];
            return true;
         }
      }

      return false;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "Version";
      astring[1] = sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010:>%2'6'");
      astring[2] = sprvgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u000b\u001d\u0002=\u0003\u0014\u000f");
      astring[3] = sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e6,\u00054? 6\u00052<!&");
      spr_u2026_ = new sprusca(astring);
   }

   public sproq<sprnyja> spr_u232D__u2525_/* $VF was: spr⌭┥ */() {
      return new sprzgka<>(this, this);
   }

   public static <TKey, TValue> TValue spr_u257C__u2525_/* $VF was: spr╼┥ */(TKey object, TValue object1) {
      return (TValue)object1;
   }

   public spriaka<TKey, TValue> spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      return new spriaka<>(this);
   }

   public sprtyo(int i, sprhwa<TKey> sprhwa) {
      this.spr_u251B__u251E_/* $VF was: spr┛┞ */(i, sprhwa);
   }

   public boolean spr_u21AE__u251E_/* $VF was: spr↮┞ */(sprueka<TKey, TValue> sprueka) {
      if (sprueka == null) {
         throw new sprkyja(sprvgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u000f\u0017<\u000f\u0006\u001b\u000f>\u000b\u0007\u0018"));
      } else {
         return !this.spr_u2523__u251E_/* $VF was: spr┣┞ */(sprueka.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
            ? false
            : this.spr_u250F__u00A9_/* $VF was: spr┏© */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */());
      }
   }

   public void spr_u2505__u251E_(com.spire.presentation.packages.sprueka<TKey, TValue>[] arg0, int arg1) {
      com.spire.presentation.packages.sprvvja recoveredValue0 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
      this.spr_u00B6__u251E_((com.spire.presentation.packages.sprvvja)(recoveredValue0), (int)(arg1));
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(arg1);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2046_;
         if (recoveredValue4 >= recoveredValue6) {
            return;
         } else {
            com.spire.presentation.packages.sprpfka[] recoveredValue7 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2020_;
            com.spire.presentation.packages.sprpfka recoveredValue8 = recoveredValue7[recoveredValue3];
            int recoveredValue9 = ((com.spire.presentation.packages.sprpfka)(recoveredValue8)).spr_u2031_;
            int recoveredValue10 = (recoveredValue9 & -2147483648);
            if (recoveredValue10 == 0) {
               int recoveredValue11 = recoveredValue3 + (1);
               int recoveredValue12 = (int)(recoveredValue2);
               int recoveredValue13 = (int)(recoveredValue11);
               int recoveredValue14 = (int)(recoveredValue11);
               recoveredValue2 = recoveredValue12;
               recoveredValue3 = recoveredValue13;
               recoveredValue4 = recoveredValue14;
               continue looprecoveredValue5;
            } else {
               int recoveredValue16;
               java.lang.Object[] recoveredValue17;
               java.lang.Object recoveredValue18;
               java.lang.Object[] recoveredValue19;
               java.lang.Object recoveredValue20;
               com.spire.presentation.packages.sprueka recoveredValue21 = new com.spire.presentation.packages.sprueka((switch (0) { default -> {
                  recoveredValue16 = recoveredValue2 + (1);
                  recoveredValue17 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u00A9_;
                  recoveredValue18 = recoveredValue17[recoveredValue3];
                  recoveredValue19 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2018_;
                  recoveredValue20 = recoveredValue19[recoveredValue3];
                  yield (java.lang.Object)(recoveredValue18);
               } }), (java.lang.Object)(recoveredValue20));
               ((java.lang.Object[])(arg0))[recoveredValue2] = recoveredValue21;
               int recoveredValue22 = recoveredValue3 + (1);
               int recoveredValue23 = (int)(recoveredValue16);
               int recoveredValue24 = (int)(recoveredValue22);
               int recoveredValue25 = (int)(recoveredValue22);
               recoveredValue2 = recoveredValue23;
               recoveredValue3 = recoveredValue24;
               recoveredValue4 = recoveredValue25;
               continue looprecoveredValue5;
            }
         }
      }
   }

   public void spr_u2031__u251E_/* $VF was: spr‱┞ */(sprueka<TKey, TValue> sprueka) {
      this.spr_u2545__u00AC_/* $VF was: spr╅¬ */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */(), (TValue)sprueka.spr_u2540_/* $VF was: spr╀ */());
   }

   @Override
   public void clear() {
      int j = this.spr_u2122_ = 0;
      Arrays.fill(this.spr_u2022_, 0);
      Arrays.fill(this.spr_u00A9_, null);
      Arrays.fill(this.spr_u2018_, null);

      for (int i = 0; j < this.spr_u2020_.length; j = i) {
         sprpfka[] asprpfka = this.spr_u2020_;
         int k = i;
         sprpfka sprpfka = new sprpfka();
         i++;
         asprpfka[k] = sprpfka;
      }

      this.spr_u00AE_ = -1;
      this.spr_u2046_ = 0;
      this.spr_u00B6_++;
   }

   @Override
   public TValue spr_u2447__u00A9_/* $VF was: spr⑇© */(TKey object) {
      if (object == null) {
         throw new sprkyja("key");
      }

      int i = this.spr_u2031_.spr_u252B__u2018_/* $VF was: spr┫‘ */((TKey)object) | -2147483648;

      int j;
      for (int k = j = this.spr_u2022_[(i & 2147483647) % this.spr_u2022_.length] - 1; k != -1; k = j = this.spr_u2020_[j].spr_u203C_) {
         if (this.spr_u2020_[j].spr_u2031_ == i && this.spr_u2031_.spr_u2533__u2019_/* $VF was: spr┳’ */((TKey)this.spr_u00A9_[j], (TKey)object)) {
            return (TValue)this.spr_u2018_[j];
         }
      }

      return null;
   }

   public sprwyja spr_u222B__u2525_/* $VF was: spr∫┥ */() {
      return new sprwyja<>(this);
   }

   public Object spr_u2557__u2525_/* $VF was: spr╗┥ */() {
      return this;
   }

   @Override
   public void spr_u257A__u00AC_/* $VF was: spr╺¬ */(TKey object, TValue object1) {
      if (object == null) {
         throw new sprkyja("key");
      }

      int i;
      int j;
      int k;
      int l;
      int i1;
      label42: {
         j = ((i = this.spr_u2031_.spr_u252B__u2018_/* $VF was: spr┫‘ */((TKey)object) | -2147483648) & 2147483647) % this.spr_u2022_.length;
         k = this.spr_u2022_[j] - 1;
         l = -1;
         if (k != -1) {
            do {
               if (this.spr_u2020_[k].spr_u2031_ == i && this.spr_u2031_.spr_u2533__u2019_/* $VF was: spr┳’ */((TKey)this.spr_u00A9_[k], (TKey)object)) {
                  i1 = k;
                  break label42;
               }

               l = k;
            } while ((k = this.spr_u2020_[k].spr_u203C_) != -1);
         }

         i1 = k;
      }

      sprtyo sprtyo;
      if (i1 == -1) {
         if (++this.spr_u2122_ > this.spr_u2021_) {
            this.spr_u2021__u251E_/* $VF was: spr‡┞ */();
            j = (i & 2147483647) % this.spr_u2022_.length;
         }

         k = this.spr_u00AE_;
         sprtyo sprtyox;
         if (this.spr_u00AE_ == -1) {
            k = this.spr_u2046_++;
            sprtyox = this;
         } else {
            sprtyox = this;
            this.spr_u00AE_ = this.spr_u2020_[k].spr_u203C_;
         }

         sprtyox.spr_u2020_[k].spr_u203C_ = this.spr_u2022_[j] - 1;
         sprtyo = this;
         this.spr_u2022_[j] = k + 1;
         this.spr_u2020_[k].spr_u2031_ = i;
         this.spr_u00A9_[k] = object;
      } else {
         if (l != -1) {
            this.spr_u2020_[l].spr_u203C_ = this.spr_u2020_[k].spr_u203C_;
            this.spr_u2020_[k].spr_u203C_ = this.spr_u2022_[j] - 1;
            this.spr_u2022_[j] = k + 1;
         }

         sprtyo = this;
      }

      sprtyo.spr_u2018_[k] = object1;
      this.spr_u00B6_++;
   }

   public static <TKey, TValue> sprueka<TKey, TValue> spr_u2517__u251E_/* $VF was: spr┗┞ */(TKey object, TValue object1) {
      return new sprueka<>((TKey)object, (TValue)object1);
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(TValue object) {
      sprggka sprggka = new sprggka();

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u2022_.length; l = ++i) {
         for (int k = j = this.spr_u2022_[i] - 1; k != -1; k = j = this.spr_u2020_[j].spr_u203C_) {
            if (sprggka.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u2018_[j], object)) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean spr_u2502__u251E_/* $VF was: spr│┞ */(sprueka<TKey, TValue> sprueka) {
      if (sprueka == null) {
         throw new sprkyja(sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("80*\u000329&0\u00034:'"));
      } else {
         return this.spr_u2523__u251E_/* $VF was: spr┣┞ */(sprueka.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public sprtyo() {
      this.spr_u251B__u251E_/* $VF was: spr┛┞ */(10, null);
   }

   public sprtyo(int i) {
      this.spr_u251B__u251E_/* $VF was: spr┛┞ */(i, null);
   }

   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return false;
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public sprpzja<TKey, TValue> spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new sprpzja<>(this);
   }

   public sprhwa<TKey> spr_u2109__u2525_/* $VF was: spr℉┥ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u250F__u00A9_/* $VF was: spr┏© */(TKey object) {
      if (object == null) {
         throw new sprkyja("key");
      }

      int i;
      int j = ((i = this.spr_u2031_.spr_u252B__u2018_/* $VF was: spr┫‘ */((TKey)object) | -2147483648) & 2147483647) % this.spr_u2022_.length;
      int k;
      if ((k = this.spr_u2022_[j] - 1) == -1) {
         return false;
      }

      int l = -1;

      int i1;
      while (true) {
         if (this.spr_u2020_[k].spr_u2031_ == i && this.spr_u2031_.spr_u2533__u2019_/* $VF was: spr┳’ */((TKey)this.spr_u00A9_[k], (TKey)object)) {
            i1 = k;
            break;
         }

         l = k;
         if ((k = this.spr_u2020_[k].spr_u203C_) == -1) {
            i1 = k;
            break;
         }
      }

      if (i1 == -1) {
         return false;
      }

      this.spr_u2122_--;
      sprtyo sprtyo;
      if (l == -1) {
         sprtyo = this;
         this.spr_u2022_[j] = this.spr_u2020_[k].spr_u203C_ + 1;
      } else {
         sprtyo = this;
         this.spr_u2020_[l].spr_u203C_ = this.spr_u2020_[k].spr_u203C_;
      }

      sprtyo.spr_u2020_[k].spr_u203C_ = this.spr_u00AE_;
      this.spr_u00AE_ = k;
      this.spr_u2020_[k].spr_u2031_ = 0;
      this.spr_u00A9_[k] = null;
      this.spr_u2018_[k] = null;
      this.spr_u00B6_++;
      return true;
   }

   @Override
   public int size() {
      return this.spr_u2122_;
   }

   public sprtyo(sprhwa<TKey> sprhwa) {
      this.spr_u251B__u251E_/* $VF was: spr┛┞ */(10, sprhwa);
   }

   public static void spr_u2519__u251E_(sprtyo arg0, sprvvja arg1, int arg2) {
      arg0.spr_u00B6__u251E_(arg1, arg2);
   }

   public static void spr_u233A__u251E_(com.spire.presentation.packages.sprtyo arg0, com.spire.presentation.packages.sprvvja arg1, int arg2, com.spire.presentation.packages.sprpma arg3) {
      arg0.spr_u2446__u2525_((com.spire.presentation.packages.sprvvja)(arg1), (int)(arg2), (com.spire.presentation.packages.sprpma)(arg3));
      return;
   }

   private void spr_u251B__u251E_(int arg0, com.spire.presentation.packages.sprhwa<TKey> arg1) {
      if (!(arg0 >= 0)) {
         com.spire.presentation.packages.sprawja recoveredValue3 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprbvh.spr_u2156__u201C_((java.lang.String)(("04#40<',"))))));
         throw recoveredValue3;
      }
      if (arg1 == null) {
         com.spire.presentation.packages.sprggka recoveredValue5 = new com.spire.presentation.packages.sprggka();
         ((com.spire.presentation.packages.sprtyo)(this)).spr_u2031_ = recoveredValue5;
         if (arg0 != 0) {
            float recoveredValue6 = (float)(arg0);
            float recoveredValue7 = (recoveredValue6 / 0.8999999761581421F);
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (recoveredValue8 + 1);
            int recoveredValue10 = recoveredValue9;
            this.spr_u2535__u2525_((int)(recoveredValue10));
            ((com.spire.presentation.packages.sprtyo)(this)).spr_u00B6_ = 0;
            return;
         } else {
            int recoveredValue11 = 10;
            float recoveredValue12 = (float)(recoveredValue11);
            float recoveredValue13 = (recoveredValue12 / 0.8999999761581421F);
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (recoveredValue14 + 1);
            int recoveredValue16 = recoveredValue15;
            this.spr_u2535__u2525_((int)(recoveredValue16));
            ((com.spire.presentation.packages.sprtyo)(this)).spr_u00B6_ = 0;
            return;
         }
      } else {
         ((com.spire.presentation.packages.sprtyo)(this)).spr_u2031_ = arg1;
         if (arg0 != 0) {
            float recoveredValue17 = (float)(arg0);
            float recoveredValue18 = (recoveredValue17 / 0.8999999761581421F);
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (recoveredValue19 + 1);
            int recoveredValue21 = recoveredValue20;
            this.spr_u2535__u2525_((int)(recoveredValue21));
            ((com.spire.presentation.packages.sprtyo)(this)).spr_u00B6_ = 0;
            return;
         } else {
            int recoveredValue22 = 10;
            float recoveredValue23 = (float)(recoveredValue22);
            float recoveredValue24 = (recoveredValue23 / 0.8999999761581421F);
            int recoveredValue25 = (int)(recoveredValue24);
            int recoveredValue26 = (recoveredValue25 + 1);
            int recoveredValue27 = recoveredValue26;
            this.spr_u2535__u2525_((int)(recoveredValue27));
            ((com.spire.presentation.packages.sprtyo)(this)).spr_u00B6_ = 0;
            return;
         }
      }
   }

   private void spr_u2021__u251E_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2022_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = (recoveredValue1 << 1);
      int recoveredValue3 = (recoveredValue2 | 1);
      int recoveredValue4 = com.spire.presentation.packages.spryega.spr_u250F__u2042__uFEFF__u2014_((int)(recoveredValue3));
      int recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = new int[recoveredValue4];
      int[] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprpfka[] recoveredValue8 = this.spr_u2013__u251E_((int)(recoveredValue5));
      com.spire.presentation.packages.sprpfka[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         int[] recoveredValue14 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2022_;
         int recoveredValue15 = recoveredValue14.length;
         if (recoveredValue12 >= recoveredValue15) {
            ((com.spire.presentation.packages.sprtyo)(this)).spr_u2022_ = recoveredValue7;
            ((com.spire.presentation.packages.sprtyo)(this)).spr_u2020_ = recoveredValue9;
            java.lang.Object[] recoveredValue16 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u00A9_;
            java.lang.Object[] recoveredValue17 = java.util.Arrays.copyOf((java.lang.Object[])(recoveredValue16), (int)(recoveredValue5));
            ((com.spire.presentation.packages.sprtyo)(this)).spr_u00A9_ = recoveredValue17;
            java.lang.Object[] recoveredValue18 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2018_;
            java.lang.Object[] recoveredValue19 = java.util.Arrays.copyOf((java.lang.Object[])(recoveredValue18), (int)(recoveredValue5));
            ((com.spire.presentation.packages.sprtyo)(this)).spr_u2018_ = recoveredValue19;
            float recoveredValue20 = (float)(recoveredValue5);
            float recoveredValue21 = (recoveredValue20 * 0.8999999761581421F);
            int recoveredValue22 = (int)(recoveredValue21);
            ((com.spire.presentation.packages.sprtyo)(this)).spr_u2021_ = recoveredValue22;
            return;
         } else {
            int[] recoveredValue23 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2022_;
            int recoveredValue24 = recoveredValue23[recoveredValue11];
            int recoveredValue25 = (recoveredValue24 - 1);
            int recoveredValue26 = recoveredValue25;
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = (int)(recoveredValue25);
            looprecoveredValue29: while (true) {
               if (recoveredValue28 == -1) {
                  int recoveredValue30 = recoveredValue11 + (1);
                  int recoveredValue31 = (int)(recoveredValue30);
                  int recoveredValue32 = (int)(recoveredValue30);
                  recoveredValue11 = recoveredValue31;
                  recoveredValue12 = recoveredValue32;
                  continue looprecoveredValue13;
               } else {
                  com.spire.presentation.packages.sprpfka recoveredValue33 = recoveredValue9[recoveredValue27];
                  com.spire.presentation.packages.sprhwa recoveredValue34 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2031_;
                  java.lang.Object[] recoveredValue35 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u00A9_;
                  java.lang.Object recoveredValue36 = recoveredValue35[recoveredValue27];
                  int recoveredValue37 = ((com.spire.presentation.packages.sprhwa)(recoveredValue34)).spr_u252B__u2018_((java.lang.Object)(recoveredValue36));
                  int recoveredValue38 = (recoveredValue37 | -2147483648);
                  ((com.spire.presentation.packages.sprpfka)(recoveredValue33)).spr_u2031_ = recoveredValue38;
                  int recoveredValue39 = (recoveredValue38 & 2147483647);
                  int recoveredValue40 = (recoveredValue39 % recoveredValue5);
                  int recoveredValue41 = recoveredValue40;
                  com.spire.presentation.packages.sprpfka recoveredValue42 = recoveredValue9[recoveredValue27];
                  int recoveredValue43 = recoveredValue7[recoveredValue41];
                  int recoveredValue44 = (recoveredValue43 - 1);
                  ((com.spire.presentation.packages.sprpfka)(recoveredValue42)).spr_u203C_ = recoveredValue44;
                  int recoveredValue45 = (recoveredValue27 + 1);
                  recoveredValue7[recoveredValue41] = recoveredValue45;
                  com.spire.presentation.packages.sprpfka[] recoveredValue46 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprpfka recoveredValue47 = recoveredValue46[recoveredValue27];
                  int recoveredValue48 = ((com.spire.presentation.packages.sprpfka)(recoveredValue47)).spr_u203C_;
                  int recoveredValue49 = recoveredValue48;
                  int recoveredValue50 = (int)(recoveredValue49);
                  int recoveredValue51 = (int)(recoveredValue48);
                  recoveredValue27 = recoveredValue50;
                  recoveredValue28 = recoveredValue51;
                  continue looprecoveredValue29;
               }
            }
         }
      }
   }

   private /* synthetic */ void spr_u00B6__u251E_(sprvvja arg0, int arg1) {
        if (arg0 == null) {
            throw new sprkyja("array");
        }
        if (arg1 < 0) {
            throw new sprawja("index");
        }
        if (arg1 > arg0.spr_u2031__u2013_()) {
            throw new sprquha(sprvgp.spr_u2156__u201C_((String)"\u0007\u0004\n\u000f\u0016J\u0002\u000b\u001c\r\u000b\u0018N\u001e\u0006\u000b\u0000J\u0002\u000b\u001c\r\u000b\u0019\u001aJ\u0018\u000b\u0002\u0003\nJ\u0007\u0004\n\u000f\u0016J\u0001\fN\u000b\u001c\u0018\u000f\u0013"));
        }
        if (arg0.spr_u2031__u2013_() - arg1 < this.size()) {
            throw new sprquha(sprbvh.spr_u2156__u201C_((String)"\u00116&'<=4'<<;s4!'2,s62;=:'u;:?1s!;0s'6$&0 !61s0?0>0=! t"));
        }
    }

   private /* synthetic */ boolean spr_u2523__u251E_(sprueka<TKey, TValue> arg0) {
        Object object = null;
        Object[] objectArray = new Object[1];
        objectArray[0] = object;
        Object[] objectArray2 = objectArray;
        boolean bl = !this.spr_u257B__u00AC_(arg0.spr_u2447_(), objectArray2);
        object = objectArray2[0];
        if (bl) {
            return false;
        }
        return new sprggka().spr_u2533__u2019_(arg0.spr_u2540_(), object);
    }

   @Override
   public sprtca<sprueka<TKey, TValue>> iterator() { return this.spr_u222D__u00AC_(); }

   public static java.lang.Object[] spr_u25A6__u2525_(com.spire.presentation.packages.sprtyo arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u00A9_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprpfka[] spr_u3180__u2525_(com.spire.presentation.packages.sprtyo arg0) {
      com.spire.presentation.packages.sprpfka[] recoveredValue0 = arg0.spr_u2020_;
      return recoveredValue0;
   }

   public static int spr_u322C__u20DD__u2525_(com.spire.presentation.packages.sprtyo arg0) {
      int recoveredValue0 = arg0.spr_u2046_;
      return recoveredValue0;
   }

   public static java.lang.Object[] spr_u215F__u2525_(com.spire.presentation.packages.sprtyo arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u2018_;
      return recoveredValue0;
   }

   public static void spr_u2530__u2525_(com.spire.presentation.packages.sprtyo arg0, java.lang.Object[] arg1, int arg2) {
      arg0.spr_u2247__u2525_((java.lang.Object[])(arg1), (int)(arg2));
      return;
   }

   public static void spr_u2582__u2525_(com.spire.presentation.packages.sprtyo arg0, java.lang.Object[] arg1, int arg2) {
      arg0.spr_u251A__u2525_((java.lang.Object[])(arg1), (int)(arg2));
      return;
   }

   private void spr_u2535__u2525_(int arg0) {
      int[] recoveredValue0 = new int[arg0];
      this.spr_u2022_ = recoveredValue0;
      com.spire.presentation.packages.sprpfka[] recoveredValue1 = this.spr_u2013__u251E_((int)(arg0));
      this.spr_u2020_ = recoveredValue1;
      this.spr_u00AE_ = -1;
      java.lang.Object[] recoveredValue2 = new java.lang.Object[arg0];
      this.spr_u00A9_ = recoveredValue2;
      java.lang.Object[] recoveredValue3 = new java.lang.Object[arg0];
      this.spr_u2018_ = recoveredValue3;
      this.spr_u2046_ = 0;
      int[] recoveredValue4 = this.spr_u2022_;
      int recoveredValue5 = recoveredValue4.length;
      float recoveredValue6 = (float)(recoveredValue5);
      float recoveredValue7 = (recoveredValue6 * 0.8999999761581421F);
      int recoveredValue8 = (int)(recoveredValue7);
      this.spr_u2021_ = recoveredValue8;
      int recoveredValue9 = this.spr_u2021_;
      if (recoveredValue9 != 0) {
         return;
      } else {
         int[] recoveredValue10 = this.spr_u2022_;
         int recoveredValue11 = recoveredValue10.length;
         if (recoveredValue11 <= 0) {
            return;
         } else {
            this.spr_u2021_ = 1;
            return;
         }
      }
   }

   private void spr_u251A__u2525_(TKey[] arg0, int arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(arg1);
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2046_;
         if (recoveredValue3 >= recoveredValue5) {
            return;
         } else {
            com.spire.presentation.packages.sprpfka[] recoveredValue6 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2020_;
            com.spire.presentation.packages.sprpfka recoveredValue7 = recoveredValue6[recoveredValue2];
            int recoveredValue8 = ((com.spire.presentation.packages.sprpfka)(recoveredValue7)).spr_u2031_;
            int recoveredValue9 = (recoveredValue8 & -2147483648);
            if (recoveredValue9 == 0) {
               int recoveredValue10 = recoveredValue2 + (1);
               int recoveredValue11 = (int)(recoveredValue1);
               int recoveredValue12 = (int)(recoveredValue10);
               int recoveredValue13 = (int)(recoveredValue10);
               recoveredValue1 = recoveredValue11;
               recoveredValue2 = recoveredValue12;
               recoveredValue3 = recoveredValue13;
               continue looprecoveredValue4;
            } else {
               java.lang.Object[] recoveredValue14 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u00A9_;
               int recoveredValue15 = recoveredValue1 + (1);
               java.lang.Object recoveredValue16 = recoveredValue14[recoveredValue2];
               ((java.lang.Object[])(arg0))[recoveredValue1] = recoveredValue16;
               int recoveredValue17 = recoveredValue2 + (1);
               int recoveredValue18 = (int)(recoveredValue15);
               int recoveredValue19 = (int)(recoveredValue17);
               int recoveredValue20 = (int)(recoveredValue17);
               recoveredValue1 = recoveredValue18;
               recoveredValue2 = recoveredValue19;
               recoveredValue3 = recoveredValue20;
               continue looprecoveredValue4;
            }
         }
      }
   }

   private com.spire.presentation.packages.sprpfka[] spr_u2013__u251E_(int arg0) {
      com.spire.presentation.packages.sprpfka[] recoveredValue0 = new com.spire.presentation.packages.sprpfka[arg0];
      com.spire.presentation.packages.sprpfka[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = recoveredValue1.length;
         if (recoveredValue4 >= recoveredValue6) {
            return (com.spire.presentation.packages.sprpfka[])(recoveredValue1);
         } else {
            com.spire.presentation.packages.sprpfka recoveredValue8 = new com.spire.presentation.packages.sprpfka();
            int recoveredValue9 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue1))[recoveredValue3] = recoveredValue8;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(recoveredValue9);
            recoveredValue3 = recoveredValue10;
            recoveredValue4 = recoveredValue11;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u2247__u2525_(TValue[] arg0, int arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(arg1);
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2046_;
         if (recoveredValue3 >= recoveredValue5) {
            return;
         } else {
            com.spire.presentation.packages.sprpfka[] recoveredValue6 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2020_;
            com.spire.presentation.packages.sprpfka recoveredValue7 = recoveredValue6[recoveredValue2];
            int recoveredValue8 = ((com.spire.presentation.packages.sprpfka)(recoveredValue7)).spr_u2031_;
            int recoveredValue9 = (recoveredValue8 & -2147483648);
            if (recoveredValue9 == 0) {
               int recoveredValue10 = recoveredValue2 + (1);
               int recoveredValue11 = (int)(recoveredValue1);
               int recoveredValue12 = (int)(recoveredValue10);
               int recoveredValue13 = (int)(recoveredValue10);
               recoveredValue1 = recoveredValue11;
               recoveredValue2 = recoveredValue12;
               recoveredValue3 = recoveredValue13;
               continue looprecoveredValue4;
            } else {
               java.lang.Object[] recoveredValue14 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2018_;
               int recoveredValue15 = recoveredValue1 + (1);
               java.lang.Object recoveredValue16 = recoveredValue14[recoveredValue2];
               ((java.lang.Object[])(arg0))[recoveredValue1] = recoveredValue16;
               int recoveredValue17 = recoveredValue2 + (1);
               int recoveredValue18 = (int)(recoveredValue15);
               int recoveredValue19 = (int)(recoveredValue17);
               int recoveredValue20 = (int)(recoveredValue17);
               recoveredValue1 = recoveredValue18;
               recoveredValue2 = recoveredValue19;
               recoveredValue3 = recoveredValue20;
               continue looprecoveredValue4;
            }
         }
      }
   }

   private <TRet> void spr_u2446__u2525_(com.spire.presentation.packages.sprvvja arg0, int arg1, com.spire.presentation.packages.sprpma<TKey, TValue, TRet> arg2) {
      try {
         java.lang.Object recoveredValue0 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0));
         java.lang.Object[] recoveredValue1 = (java.lang.Object[])((java.lang.Object)(recoveredValue0));
         java.lang.Object[] recoveredValue2 = (java.lang.Object[])((java.lang.Object)(recoveredValue1));
         java.lang.Object[] recoveredValue3 = recoveredValue2;
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(arg1);
         int recoveredValue6 = (int)(recoveredValue4);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2046_;
            if (recoveredValue6 >= recoveredValue8) {
               return;
            } else {
               com.spire.presentation.packages.sprpfka[] recoveredValue9 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2020_;
               com.spire.presentation.packages.sprpfka recoveredValue10 = recoveredValue9[recoveredValue6];
               int recoveredValue11 = ((com.spire.presentation.packages.sprpfka)(recoveredValue10)).spr_u2031_;
               int recoveredValue12 = (recoveredValue11 & -2147483648);
               if (recoveredValue12 == 0) {
                  int recoveredValue13 = recoveredValue6 + (1);
                  int recoveredValue14 = (int)(recoveredValue5);
                  int recoveredValue15 = (int)(recoveredValue13);
                  recoveredValue5 = recoveredValue14;
                  recoveredValue6 = recoveredValue15;
                  continue looprecoveredValue7;
               } else {
                  java.lang.Object[] recoveredValue16 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u00A9_;
                  int recoveredValue17 = recoveredValue5 + (1);
                  java.lang.Object recoveredValue18 = recoveredValue16[recoveredValue6];
                  java.lang.Object[] recoveredValue19 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2018_;
                  java.lang.Object recoveredValue20 = recoveredValue19[recoveredValue6];
                  java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.sprpma)(arg2)).spr_u2532__u201C_((java.lang.Object)(recoveredValue18), (java.lang.Object)(recoveredValue20));
                  ((java.lang.Object[])(recoveredValue3))[recoveredValue5] = recoveredValue21;
                  int recoveredValue22 = recoveredValue6 + (1);
                  int recoveredValue23 = (int)(recoveredValue17);
                  int recoveredValue24 = (int)(recoveredValue22);
                  recoveredValue5 = recoveredValue23;
                  recoveredValue6 = recoveredValue24;
                  continue looprecoveredValue7;
               }
            }
         }
      } catch (java.lang.RuntimeException recoveredValue25) {
         com.spire.presentation.packages.sprquha recoveredValue30 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprvgp.spr_u2156__u201C_((java.lang.String)((")\u000f\u0004\u0000\u0005\u001aJ\r\u0005\u001e\u0013N\u0019\u0001\u001f\u001c\t\u000bJ\r\u0005\u0002\u0006\u000b\t\u001a\u0003\u0001\u0004N\u000f\u0002\u000f\u0003\u000f\u0000\u001e\u001dJ\u001a\u0005N\u000e\u000b\u0019\u001a\u0003\u0000\u000b\u001a\u0003\u0001\u0004N\u000b\u001c\u0018\u000f\u0013"))))), (java.lang.String)(("array")), (java.lang.Throwable)(recoveredValue25));
         throw recoveredValue30;
      }
   }

   public void spr_u3028__u00AC_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprueka recoveredValue0 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprtyo)(this)).spr_u2031__u251E_((com.spire.presentation.packages.sprueka)(recoveredValue0));
      return;
   }


   public void spr_u2521__u00AC_(java.lang.Object[] arg0, int arg1) {
      com.spire.presentation.packages.sprueka[] recoveredValue0 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprtyo)(this)).spr_u2505__u251E_((com.spire.presentation.packages.sprueka[])(recoveredValue0), (int)(arg1));
      return;
   }


   public boolean spr_u2527__u00AC_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprueka recoveredValue0 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u21AE__u251E_((com.spire.presentation.packages.sprueka)(recoveredValue0));
      return recoveredValue1;
   }


   public boolean spr_u251A__u00AC_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprueka recoveredValue0 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u2502__u251E_((com.spire.presentation.packages.sprueka)(recoveredValue0));
      return recoveredValue1;
   }


   public static int spr_u2509__u2525_(com.spire.presentation.packages.sprtyo arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u00B6_;
      return (int)(recoveredValue0);
   }

   public java.util.Iterator recoveryBridge$c05f04ef118d() {
      com.spire.presentation.packages.sprwyja recoveredValue0 = ((com.spire.presentation.packages.sprtyo)(this)).spr_u222D__u00AC_();
      return (java.util.Iterator)(recoveredValue0);
   }

}
