package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

public class spredba {
   private sprrraa spr_u201D_;
   public sprwvn spr_u2031_;

   public void spr_u2513__u00A9_/* $VF was: spr┓© */() throws Exception {
      sprjsy a;
      sprusy ax;
      if ((ax = (a = this.spr_u201D_.spr_u2447__u322E__u20DE_/* $VF was: spr⑇㈮⃞ */().spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u2532__u2590_/* $VF was: spr┲▐ */()).spr_u250F__u2584_/* $VF was: spr┏▄ */()) == null) {
         ax = new sprusy();
         ax.spr_u2019_ = this.spr_u201D_;
         ax.spr_u250A__u2544_/* $VF was: spr┊╄ */(true);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(a.spr_u2031_, ax);
      }

      sprqpy axx;
      if ((axx = ax.spr_u258D__u2587_/* $VF was: spr▍▇ */(sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u0019&\u0016)\u0012Hv"))) == null) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(
            (axx = new sprqpy()).spr_u2031_, new sprxez(sprfuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0016\u0004\u0019\u000b\u001djy"), (short)0)
         );
         sprets axxx = new sprets();
         axxx.spr_u2019_ = this.spr_u201D_;
         axx.spr_u250A__u2544_/* $VF was: spr┊╄ */(true);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axx.spr_u2031_, axxx);
         ax.spr_u2527__u258F_/* $VF was: spr┧▏ */(axx);
      }

      int i;
      sprets sprets;
      for (int l = i = (sprets = axx.spr_u2530__u258F_/* $VF was: spr┰▏ */()).spr_u2031_.size() - 1; l >= 0; l = --i) {
         if (sprets.spr_u2031_.get(i) instanceof sprmzy) {
            sprets.spr_u2031_.remove(i);
         }
      }

      i = spr_u2121__u322C__u20DD_/* $VF was: spr℡㈬⃝ */(sprets);

      int axxx;
      for (int k = axxx = 0; k < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = axxx) {
         sprziba sprziba = this.spr_u2534_/* $VF was: spr┴ */(axxx);
         sprmzy axxxx = new sprmzy();
         axxxx.spr_u2019_ = this.spr_u201D_;
         axxxx.spr_u250A__u2544_/* $VF was: spr┊╄ */(true);
         axx.spr_u2530__u258F_/* $VF was: spr┰▏ */().spr_u2031_.add(axxx + i, axxxx);
         sprxez axxxxx;
         (axxxxx = new sprxez(sprziba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), (short)0)).spr_u2019_ = this.spr_u201D_;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axxxx.spr_u2031_, axxxxx);
         sprgwy axxxxxx = new sprgwy();
         axxxxxx.spr_u2019_ = this.spr_u201D_;
         axxxxxx.spr_u201C__u2590_/* $VF was: spr“▐ */(sprziba.spr_u2527__u2588_/* $VF was: spr┧█ */());
         axxxxxx.spr_u3027__u258F_/* $VF was: spr〧▏ */(sprziba.spr_u2525__u322C__u20DD_/* $VF was: spr┥㈬⃝ */());
         axxx++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axxxx.spr_u2031_, axxxxxx);
      }

      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0 && sprets.spr_u2031_.size() == 0) {
         ax.spr_u252D__u2587_/* $VF was: spr┭▇ */(sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u0019&\u0016)\u0012Hv"));
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public spredba(sprrraa sprrraa) {
      this.spr_u201D_ = sprrraa;
      this.spr_u2031_ = new sprwvn();
   }

   public sprziba[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      return (sprziba[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), sprziba.class);
   }

   public sprziba spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprziba)this.spr_u2031_.get(i);
   }

   public sprrraa spr_u2157__u2539_/* $VF was: spr⅗┹ */() {
      return this.spr_u201D_;
   }

   public sprziba[] spr_u257D__u2506_/* $VF was: spr╽┆ */(String s) {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprziba a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprziba)iterator.next()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s)) {
            sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, a);
         }
      }

      return (sprziba[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */(arraylist, sprziba.class);
   }

   public void spr_u322E__u20DE__u322C__u20DD_/* $VF was: spr㈮⃞㈬⃝ */() throws Exception {
      sprusy a;
      if ((a = this.spr_u201D_.spr_u2447__u322E__u20DE_/* $VF was: spr⑇㈮⃞ */().spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u2532__u2590_/* $VF was: spr┲▐ */().spr_u250F__u2584_/* $VF was: spr┏▄ */()) != null) {
         sprqpy ax;
         if ((ax = a.spr_u258D__u2587_/* $VF was: spr▍▇ */(sprfuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0016\u0004\u0019\u000b\u001djy"))) != null) {
            sprets axx;
            if ((axx = ax.spr_u2530__u258F_/* $VF was: spr┰▏ */()) != null) {
               Iterator iterator = axx.spr_u2031_.iterator();

               label37:
               while (true) {
                  Iterator iterator1 = iterator;

                  while (iterator1.hasNext()) {
                     sprmzy axxx;
                     if ((axxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprtwr)iterator.next(), sprmzy.class)) == null) {
                        iterator1 = iterator;
                     } else {
                        String axxxx = axxx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
                        sprgwy sprgwy = axxx.spr_u2555__u2509_/* $VF was: spr╕┉ */();
                        if (axxxx.length() <= 0) {
                           continue label37;
                        }

                        if (sprgwy == null) {
                           iterator1 = iterator;
                        } else {
                           sprziba axxxxx = new sprziba(this.spr_u201D_, axxxx, sprgwy.spr_u2527__u2588_/* $VF was: spr┧█ */(), sprgwy.spr_u2584__u2588_/* $VF was: spr▄█ */());
                           iterator1 = iterator;
                           sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, axxxxx);
                        }
                     }
                  }

                  return;
               }
            }
         }
      }
   }

   public sprziba spr_u2507__u322C__u20DD_/* $VF was: spr┇㈬⃝ */(String s) {
      synchronized (this.spr_u2031_.getSyncRoot()) {
         if (this.spr_u257D__u2506_/* $VF was: spr╽┆ */(s).length > 0) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, s).append(sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y'\u00154\u001c'\u001d?Y#\u0001/\n2\nh")).toString()
            );
         }

         sprziba a = new sprziba(this.spr_u201D_, s, this.spr_u224C__u322F__u20E0_/* $VF was: spr≌㈯⃠ */(), 0L);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, a);
         return a;
      }
   }


    private static  int spr_u2121__u322C__u20DD_(sprrys pbt) {
        sprtwr a;
        int a2;
        int n = a2 = 0;
        while (n < pbt.spr_u2031_.size() && ((a = spresca.spr_u2527__u2158_(pbt.spr_u2031_.get(a2), sprtwr.class)) == null || a.spr_u2339__u2543_() == 2015 || a.spr_u2339__u2543_() == 4018 || a.spr_u2339__u2543_() == 4020 || a.spr_u2339__u2543_() == 1037 || a.spr_u2339__u2543_() == 12004)) {
            n = ++a2;
        }
        return a2;
    }

   private long spr_u224C__u322F__u20E0_() {
      long recoveredValue0 = 0L;
      com.spire.presentation.packages.sprwvn recoveredValue1 = ((com.spire.presentation.packages.spredba)(this)).spr_u2031_;
      java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      long recoveredValue4 = (long)(recoveredValue0);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return (long)(recoveredValue4);
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprziba recoveredValue8 = (com.spire.presentation.packages.sprziba)(recoveredValue7);
            com.spire.presentation.packages.sprziba recoveredValue9 = recoveredValue8;
            long recoveredValue10 = ((com.spire.presentation.packages.sprziba)(recoveredValue8)).spr_u2527__u2588_();
            long recoveredValue11 = (recoveredValue10 & 4294967295L);
            long recoveredValue12 = (recoveredValue4 & 4294967295L);
            int recoveredValue13 = (recoveredValue11 > recoveredValue12 ? 1 : recoveredValue11 == recoveredValue12 ? 0 : -1);
            if (recoveredValue13 < 0) {
               long recoveredValue14 = (long)(recoveredValue4);
               recoveredValue4 = recoveredValue14;
               continue looprecoveredValue5;
            } else {
               long recoveredValue15 = ((com.spire.presentation.packages.sprziba)(recoveredValue9)).spr_u2527__u2588_();
               long recoveredValue16 = (recoveredValue15 & 4294967295L);
               long recoveredValue17 = (recoveredValue16 + 1L);
               long recoveredValue18 = recoveredValue17;
               long recoveredValue19 = (long)(recoveredValue18);
               recoveredValue4 = recoveredValue19;
               continue looprecoveredValue5;
            }
         }
      }
   }
}
