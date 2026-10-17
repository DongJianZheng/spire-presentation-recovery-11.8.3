package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprbzja;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfica;
import com.spire.presentation.packages.sprfzja;
import com.spire.presentation.packages.sprggka;
import com.spire.presentation.packages.sprgho;
import com.spire.presentation.packages.sprgy;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprmdka;
import com.spire.presentation.packages.sprmeka;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprpdka;
import com.spire.presentation.packages.sprpjia;
import com.spire.presentation.packages.sprqq;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprsgia;
import com.spire.presentation.packages.sprtdka;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtq;
import com.spire.presentation.packages.sprueka;
import com.spire.presentation.packages.spruga;
import com.spire.presentation.packages.sprwbka;
import com.spire.presentation.packages.sprwcka;
import com.spire.presentation.packages.sprwfka;
import com.spire.presentation.packages.sprww;
import com.spire.presentation.packages.sprxaka;
import com.spire.presentation.packages.sprxgka;
import com.spire.presentation.packages.spryfka;
import java.util.Comparator;
import java.util.Iterator;

@sprrsa
public class sprqbka<TKey, TValue> implements sprtq<TKey, TValue>, sprgy<sprueka<TKey, TValue>>, sprqq<sprueka<TKey, TValue>>, spruga {
   private sprtdka spr_u201D_;
   private sprxaka spr_u2031_;

   @sprtea
   public int spr_u2524__u2447__uFEFF__u2014_/* $VF was: spr┤⑇﻿— */() {
      return this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   @sprtea
   public boolean spr_u252F__u2447__uFEFF__u2014_/* $VF was: spr┯⑇﻿— */(TKey object) {
      return this.spr_u2031_.spr_u253F__u00A9_/* $VF was: spr┿© */(object) != null;
   }

   @sprtea
   public void spr_u2579__u2447__uFEFF__u2014_/* $VF was: spr╹⑇﻿— */() {
      this.spr_u2031_.spr_u222D_/* $VF was: spr∭ */();
   }

   @Override
   public void spr_u257A__u00AC_/* $VF was: spr╺¬ */(TKey object, TValue object1) {
      this.spr_u252E__u2447__uFEFF__u2014_/* $VF was: spr┮⑇﻿— */((TKey)object, (TValue)object1);
   }

   public boolean spr_u21AE__u251E_/* $VF was: spr↮┞ */(sprueka<TKey, TValue> sprueka) {
      return this.spr_u250F__u00A9_/* $VF was: spr┏© */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */());
   }

   public sprmy spr_u2587__u2447__uFEFF__u2014_/* $VF was: spr▇⑇﻿— */() {
      return new sprwfka(this);
   }

   @Override
   public int size() {
      return this.spr_u2524__u2447__uFEFF__u2014_/* $VF was: spr┤⑇﻿— */();
   }

   public void spr_u253C__u2446__uFEFF__u2014_/* $VF was: spr┼⑆﻿— */(sprueka<TKey, TValue>[] asprueka, int i) {
      if (this.size() != 0) {
         if (asprueka == null) {
            throw new sprkyja();
         }

         if (i < 0) {
            throw new sprawja();
         }

         if (asprueka.length <= i) {
            throw new sprquha();
         }

         if (asprueka.length < this.size()) {
            throw new sprquha();
         }

         if (asprueka.length - i < this.size()) {
            throw new sprquha();
         }

         Iterator iterator;
         Iterator iterator1 = iterator = this.spr_u2031_.spr_u2511__u2444__uFEFF__u2014_/* $VF was: spr┑⑄﻿— */().iterator();

         while (iterator1.hasNext()) {
            sprmdka sprmdka = (sprmdka)iterator.next();
            iterator1 = iterator;
            int j = i;
            sprueka sprueka = sprmdka.spr_u2581__u2446__uFEFF__u2014_/* $VF was: spr▁⑆﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
            i++;
            asprueka[j] = sprueka;
         }
      }
   }

   public sprwcka<TKey, TValue> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprwcka<>(this);
   }

   public sprwbka<TKey, TValue> spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      return new sprwbka<>(this);
   }

   public sprxgka<TKey, TValue> spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new sprxgka<>(this);
   }

   @Override
   public void spr_u252F__u00AE_/* $VF was: spr┯® */(sprsgia sprsgia, sprpjia sprpjia) {
      if (sprsgia == null) {
         throw new sprkyja(sprgho.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000z\u000f{"));
      }

      sprueka[] asprueka = sprjgga.spr_u215A__u2042__uFEFF__u2014_/* $VF was: spr⅚⁂﻿— */(sprueka.class, this.size());
      this.spr_u2505__u251E_/* $VF was: spr┅┞ */(asprueka, 0);
      sprsgia.spr_u2502__u222D__uFEFF__u2014_/* $VF was: spr│∭﻿— */(sprfica.spr_u2156__u201C_/* $VF was: spr⅖“ */("8J\ny\u0012C\u0006J#N\u001a]\u0000"), asprueka);
      sprsgia.spr_u2502__u222D__uFEFF__u2014_/* $VF was: spr│∭﻿— */(sprgho.spr_u2156__u201C_/* $VF was: spr⅖“ */("!q\u0005d\ff"), this.spr_u201D_);
   }

   @Override
   public void spr_u2545__u00AC_/* $VF was: spr╅¬ */(TKey object, TValue object1) {
      this.spr_u222F__u2447__uFEFF__u2014_/* $VF was: spr∯⑇﻿— */((TKey)object, (TValue)object1);
   }

   @sprtea
   public void spr_u222F__u2447__uFEFF__u2014_/* $VF was: spr∯⑇﻿— */(TKey object, TValue object1) {
      if (object == null) {
         throw new sprkyja("key");
      }

      sprmdka sprmdka = new sprmdka<>(object, object1);
      if (this.spr_u2031_.spr_u2327__u2447__uFEFF__u2014_/* $VF was: spr⌧⑇﻿— */(object, sprmdka) != sprmdka) {
         throw new sprquha(
            sprfica.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0018J\n\u000f\u0012C\u0001J\u0012K\n\u000f\u0003]\u0016\\\u0016A\u0007\u000f\u001aASK\u001aL\u0007F\u001cA\u0012]\n"
            ),
            "key"
         );
      }
   }

   public sprqbka(Comparator<TKey> comparator) {
      this.spr_u201D_ = sprtdka.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(comparator);
      this.spr_u2031_ = new sprxaka(this.spr_u201D_);
   }

   public Comparator<TKey> spr_u2109__u2525_/* $VF was: spr℉┥ */() {
      return this.spr_u201D_.spr_u201D_;
   }

   public boolean spr_u2555__u2447__uFEFF__u2014_/* $VF was: spr╕⑇﻿— */(TKey object) {
      if (object == null) {
         throw new sprkyja();
      } else {
         return this.spr_u2031_.spr_u251C__u2447__uFEFF__u2014_/* $VF was: spr├⑇﻿— */(object) != null;
      }
   }

   @sprtea
   public void spr_u252E__u2447__uFEFF__u2014_/* $VF was: spr┮⑇﻿— */(TKey object, TValue object1) {
      if (object == null) {
         throw new sprkyja("key");
      }

      ((sprmdka)this.spr_u2031_.spr_u2327__u2447__uFEFF__u2014_/* $VF was: spr⌧⑇﻿— */(object, null)).spr_u2031_ = (TValue)object1;
   }

   public void spr_u2505__u251E_/* $VF was: spr┅┞ */(sprueka<TKey, TValue>[] asprueka, int i) {
      this.spr_u253C__u2446__uFEFF__u2014_/* $VF was: spr┼⑆﻿— */(asprueka, i);
   }

   @Override
   public boolean spr_u257B__u00AC_/* $VF was: spr╻¬ */(TKey object, Object[] aobject) {
      sprmdka sprmdka = (sprmdka)this.spr_u2031_.spr_u251C__u2447__uFEFF__u2014_/* $VF was: spr├⑇﻿— */(object);
      aobject[0] = sprmdka == null ? null : sprmdka.spr_u2031_;
      return sprmdka != null;
   }

   @sprtea
   public TValue spr_u2026__u2447__uFEFF__u2014_(TKey arg0) {
      com.spire.presentation.packages.sprxaka recoveredValue0 = ((com.spire.presentation.packages.sprqbka)(this)).spr_u2031_;
      com.spire.presentation.packages.spryfka recoveredValue1 = ((com.spire.presentation.packages.sprxaka)(recoveredValue0)).spr_u251C__u2447__uFEFF__u2014_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprmdka recoveredValue2 = (com.spire.presentation.packages.sprmdka)(recoveredValue1);
      com.spire.presentation.packages.sprmdka recoveredValue3 = recoveredValue2;
      if (recoveredValue2 != null) {
         java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sprmdka)(recoveredValue3)).spr_u2031_;
         return (TValue)((java.lang.Object)(recoveredValue4));
      } else {
         com.spire.presentation.packages.sprbzja recoveredValue6 = new com.spire.presentation.packages.sprbzja();
         throw recoveredValue6;
      }
   }

   public sprqbka(sprsgia sprsgia, sprpjia sprpjia) {
      this.spr_u201D_ = (sprtdka)sprsgia.spr_u25A8__u222D__uFEFF__u2014_/* $VF was: spr▨∭﻿— */(
         sprgho.spr_u2156__u201C_/* $VF was: spr⅖“ */("!q\u0005d\ff"), spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprtdka.class)
      );
      this.spr_u2031_ = new sprxaka(this.spr_u201D_);
      sprueka[] asprueka;
      int i = (
         asprueka = (sprueka[])sprsgia.spr_u25A8__u222D__uFEFF__u2014_/* $VF was: spr▨∭﻿— */(
            sprfica.spr_u2156__u201C_/* $VF was: spr⅖“ */("8J\ny\u0012C\u0006J#N\u001a]\u0000"), spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprueka[].class)
         )
      ).length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprueka sprueka = asprueka[j];
         Object object = sprueka.spr_u2447_/* $VF was: spr⑇ */();
         j++;
         this.spr_u2545__u00AC_/* $VF was: spr╅¬ */((TKey)object, (TValue)sprueka.spr_u2540_/* $VF was: spr╀ */());
      }
   }

   @Override
   public boolean spr_u250F__u00A9_/* $VF was: spr┏© */(TKey object) {
      return this.spr_u252F__u2447__uFEFF__u2014_/* $VF was: spr┯⑇﻿— */((TKey)object);
   }

   public boolean spr_u2502__u251E_/* $VF was: spr│┞ */(sprueka<TKey, TValue> sprueka) {
      Object[] aobject1 = new Object[1];
      boolean flag2 = true;
      aobject1[0] = null;
      Object[] aobject = aobject1;
      boolean flag = this.spr_u257B__u00AC_/* $VF was: spr╻¬ */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */(), aobject);
      boolean flag1 = new sprggka<Object>().spr_u2533__u2019_/* $VF was: spr┳’ */(sprueka.spr_u2540_/* $VF was: spr╀ */(), aobject[0]);
      return flag && flag1;
   }

   public sprqbka<TKey, TValue> spr_u21A0__u222F_/* $VF was: spr↠∯ */() {
      return this;
   }

   @Override
   public void clear() {
      this.spr_u2579__u2447__uFEFF__u2014_/* $VF was: spr╹⑇﻿— */();
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(TValue object) {
      sprggka sprggka = new sprggka();

      for (Object __recoveredObject254 : this.spr_u2031_.spr_u2511__u2444__uFEFF__u2014_/* $VF was: spr┑⑄﻿— */()) { sprmdka sprmdka = (sprmdka)__recoveredObject254;
         if (sprggka.spr_u2533__u2019_/* $VF was: spr┳’ */(object, sprmdka.spr_u2031_)) {
            return true;
         }
      }

      return false;
   }

   public sprqbka(sprtq<TKey, TValue> sprtq) {
      this(sprtq, null);
   }

   @Override
   public TValue spr_u2447__u00A9_/* $VF was: spr⑇© */(TKey object) {
      return this.spr_u2026__u2447__uFEFF__u2014_/* $VF was: spr…⑇﻿— */((TKey)object);
   }

   @Override
   public boolean spr_u215F__u00AC_/* $VF was: spr⅟¬ */(TKey object) {
      return this.spr_u2555__u2447__uFEFF__u2014_/* $VF was: spr╕⑇﻿— */((TKey)object);
   }

   public sprqbka() {
      this((Comparator<TKey>)null);
   }

   public sprww spr_u222F__u2328__uFEFF__u2014_/* $VF was: spr∯⌨﻿— */() {
      return new sprmeka(this);
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public sprqbka(sprtq<TKey, TValue> sprtq, Comparator<TKey> comparator) {
      this(comparator);
      if (sprtq == null) {
         throw new sprkyja(sprgho.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r}\n`\u0000{\u0007u\u001bm"));
      }

      Iterator iterator;
      Iterator iterator1 = iterator = sprtq.iterator();

      while (iterator1.hasNext()) {
         sprueka sprueka = (sprueka)iterator.next();
         iterator1 = iterator;
         this.spr_u2545__u00AC_/* $VF was: spr╅¬ */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */(), (TValue)sprueka.spr_u2540_/* $VF was: spr╀ */());
      }
   }

   public sproq spr_u2511__u2444__uFEFF__u2014_/* $VF was: spr┑⑄﻿— */() {
      return new sprfzja(this);
   }

   public sprqq<sprueka<TKey, TValue>> spr_u2021__u2447__uFEFF__u2014_/* $VF was: spr‡⑇﻿— */() {
      return new sprpdka(this);
   }

   public void spr_u2031__u251E_/* $VF was: spr‱┞ */(sprueka<TKey, TValue> sprueka) {
      this.spr_u2545__u00AC_/* $VF was: spr╅¬ */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */(), (TValue)sprueka.spr_u2540_/* $VF was: spr╀ */());
   }

   @Override
   public sprtca<sprueka<TKey, TValue>> iterator() { return this.spr_u222D__u00AC_(); }

   public static /* synthetic */ Object spr_u215E__u2446__uFEFF__u2014_(sprqbka arg0, Object arg1) {
        return arg0.spr_u2586__u2446__uFEFF__u2014_(arg1);
    }

   public static /* synthetic */ sprxaka spr_u2595__u2446__uFEFF__u2014_(sprqbka arg0) {
        return arg0.spr_u2031_;
    }

   public static /* synthetic */ Object spr_u25D0__u2447__uFEFF__u2014_(sprqbka arg0, Object arg1) {
        return arg0.spr_u2533__u2447__uFEFF__u2014_(arg1);
    }

   private java.lang.Object spr_u2533__u2447__uFEFF__u2014_(java.lang.Object arg0) {
      return arg0;
   }

   private TKey spr_u2586__u2446__uFEFF__u2014_(java.lang.Object arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("key")));
         throw recoveredValue2;
      }
      return (TKey)((java.lang.Object)(arg0));
   }

   public void spr_u3028__u00AC_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprueka recoveredValue0 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprqbka)(this)).spr_u2031__u251E_((com.spire.presentation.packages.sprueka)(recoveredValue0));
      return;
   }


   public void spr_u2521__u00AC_(java.lang.Object[] arg0, int arg1) {
      com.spire.presentation.packages.sprueka[] recoveredValue0 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprqbka)(this)).spr_u2505__u251E_((com.spire.presentation.packages.sprueka[])(recoveredValue0), (int)(arg1));
      return;
   }


   public boolean spr_u251A__u00AC_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprueka recoveredValue0 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprqbka)(this)).spr_u2502__u251E_((com.spire.presentation.packages.sprueka)(recoveredValue0));
      return recoveredValue1;
   }


   public boolean spr_u2527__u00AC_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprueka recoveredValue0 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprqbka)(this)).spr_u21AE__u251E_((com.spire.presentation.packages.sprueka)(recoveredValue0));
      return recoveredValue1;
   }

}
