package com.spire.presentation.packages;

import java.util.Iterator;

public class sprxlba extends sprisq implements spraha {
   private sprlmba spr_u2031_;

   public int spr_u253A__u3004_/* $VF was: spr┺〄 */() {
      int i = 0;
      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         if (((sprxuba)iterator.next()).spr_u252D__u00A7_/* $VF was: spr┭§ */()) {
            i++;
         }
      }

      return i;
   }

   public sprxuba spr_u2534_/* $VF was: spr┴ */(int i) {
      return i < this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().size() ? (sprxuba)this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i) : null;
   }

   public void spr_u2521__u3004_/* $VF was: spr┡〄 */(sprxuba sprxuba) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */(), sprxuba);
   }

   public void spr_u3027__u2109_/* $VF was: spr〧℉ */(int i, sprxuba sprxuba) {
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().add(i, sprxuba);
   }

   public sprxlba(sprlmba sprlmba) {
      this.spr_u2031_ = sprlmba;
   }

   public boolean spr_u2517__u2109_/* $VF was: spr┗℉ */() {
      if (this.spr_u232D__u2506_/* $VF was: spr⌭┆ */() == null) {
         return false;
      }

      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         sprxuba a;
         if ((a = (sprxuba)iterator.next()).spr_u2583_/* $VF was: spr▃ */() == sprmeba.spr_u2026_) {
            return true;
         }

         if (a.spr_u2583_/* $VF was: spr▃ */() == sprmeba.spr_u2020_ && a.spr_u2530__u00A7_/* $VF was: spr┰§ */().spr_u2529__u2103_/* $VF was: spr┩℃ */()) {
            return true;
         }
      }

      return false;
   }

   public int spr_u2557__u3004_/* $VF was: spr╗〄 */() {
      int i = 0;
      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         if (!((sprxuba)iterator.next()).spr_u252D__u00A7_/* $VF was: spr┭§ */()) {
            i++;
         }
      }

      return i;
   }

   public sprwvn spr_u224B__u3004_/* $VF was: spr≋〄 */(boolean i, boolean j) {
      sprwvn a = this.spr_u2026__u3020_/* $VF was: spr…〠 */(sprmeba.spr_u2020_, false);
      sprwvn ax = this.spr_u2026__u3020_/* $VF was: spr…〠 */(sprmeba.spr_u2020_, true);
      sprwvn axx = this.spr_u2026__u3020_/* $VF was: spr…〠 */(sprmeba.spr_u2026_, false);
      sprwvn axxx = this.spr_u2026__u3020_/* $VF was: spr…〠 */(sprmeba.spr_u2026_, true);
      boolean axxxx = this.spr_u2031_.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */();
      boolean k = this.spr_u2031_.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */();
      boolean axxxxx = true;
      sprwvn axxxxxx;
      if ((axxxxxx = (sprwvn)this.spr_u2031_.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u250C__u2109_/* $VF was: spr┌℉ */()).size() > 0
         && ((sprqrba)axxxxxx.get(0)).spr_u2528__u00B6_/* $VF was: spr┨¶ */()) {
         axxxxx = false;
      }

      int l = 0;
      sprqrba axxxxxxx;
      if (a.size() > 0 && ((axxxxxxx = ((sprxuba)a.get(0)).spr_u2530__u00A7_/* $VF was: spr┰§ */()).spr_u224C__u2109_/* $VF was: spr≌℉ */() || axxxxxxx.spr_u2530__u2109_/* $VF was: spr┰℉ */())) {
         l = 1;
      }

      if (ax.size() > 0 && ((axxxxxxx = ((sprxuba)ax.get(0)).spr_u2530__u00A7_/* $VF was: spr┰§ */()).spr_u224C__u2109_/* $VF was: spr≌℉ */() || axxxxxxx.spr_u2530__u2109_/* $VF was: spr┰℉ */())) {
         l = 1;
      }

      if (j) {
         if (l == 0) {
            if (!axxxx && i) {
               a = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(a);
               ax = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(ax);
               axx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
               axxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
            }
         } else if (k && i) {
            a = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(a);
            ax = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(ax);
            axx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
            axxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         }
      } else if (l != 0 && i) {
         a = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(a);
         ax = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(ax);
         axx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         axxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
      }

      sprwvn sprwvnxxxxx = new sprwvn();
      if (axxxxx) {
         sprwvnxxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(a);
         sprwvnxxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(ax);
         sprwvnxxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(axx);
         sprwvnxxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(axxx);
         return sprwvnxxxxx;
      } else {
         sprwvnxxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(ax);
         sprwvnxxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(a);
         sprwvnxxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(axxx);
         sprwvnxxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(axx);
         return sprwvnxxxxx;
      }
   }

   @Override
   public sprvca spr_u2554__u00B6_/* $VF was: spr╔¶ */(int i) {
      sprxuba sprxuba = new sprxuba(this.spr_u2031_.spr_u203C__u3004_/* $VF was: spr‼〄 */(), i);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */(), sprxuba);
      return sprxuba;
   }

   public sprxuba spr_u2476__u3004_/* $VF was: spr⑶〄 */(int i) {
      Iterator iterator = this.spr_u2546__u2506_/* $VF was: spr╆┆ */().iterator();

      while (iterator.hasNext()) {
         sprxuba a;
         if ((a = (sprxuba)iterator.next()).spr_u2544__u00B6_/* $VF was: spr╄¶ */() == i) {
            return a;
         }
      }

      return null;
   }

   public sprwvn spr_u2523__u3004_/* $VF was: spr┣〄 */(boolean i, boolean j, sprqrba sprqrba) {
      sprwvn a = this.spr_u2026__u3020_/* $VF was: spr…〠 */(sprmeba.spr_u2020_, false);
      sprwvn ax = this.spr_u2026__u3020_/* $VF was: spr…〠 */(sprmeba.spr_u2020_, true);
      sprwvn axx = this.spr_u2026__u3020_/* $VF was: spr…〠 */(sprmeba.spr_u2026_, false);
      sprwvn axxx = this.spr_u2026__u3020_/* $VF was: spr…〠 */(sprmeba.spr_u2026_, true);
      boolean axxxx = this.spr_u2031_.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */();
      boolean k = this.spr_u2031_.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */();
      if (a.size() > 0) {
         sprqrba = ((sprxuba)a.get(0)).spr_u2530__u00A7_/* $VF was: spr┰§ */();
      }

      int l = !sprqrba.spr_u224C__u2109_/* $VF was: spr≌℉ */() && !sprqrba.spr_u2530__u2109_/* $VF was: spr┰℉ */() ? 0 : 1;
      if (j) {
         if (l == 0) {
            if (!axxxx && i) {
               a = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(a);
               ax = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(ax);
               axx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
               axxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
            }
         } else if (k && i) {
            a = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(a);
            ax = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(ax);
            axx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
            axxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         }
      } else if (l != 0 && i) {
         a = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(a);
         ax = this.spr_u244A__u3004_/* $VF was: spr⑊〄 */(ax);
         axx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         axxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
      }

      sprwvn axxxxx = new sprwvn();
      axxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(a);
      axxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(ax);
      axxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(axx);
      axxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(axxx);
      return axxxxx;
   }

   private sprwvn spr_u244A__u3004_(sprwvn list) {
      if (list.size() <= 0) {
         return list;
      }

      sprwvn groups = new sprwvn();
      sprqrba category = ((sprxuba)list.get(0)).spr_u2530__u00A7_();
      sprwvn group = new sprwvn();
      sprovja.spr_u2122__u2446__uFEFF__u2014_(group, list.get(0));
      sprovja.spr_u2122__u2446__uFEFF__u2014_(groups, group);

      for (int index = 1; index < list.size(); index++) {
         sprxuba item = (sprxuba)list.get(index);
         if (item.spr_u2530__u00A7_().spr_u258D__u2103_() == category.spr_u258D__u2103_()) {
            sprwvn lastGroup = (sprwvn)groups.get(groups.size() - 1);
            sprovja.spr_u2122__u2446__uFEFF__u2014_(lastGroup, item);
         } else {
            category = item.spr_u2530__u00A7_();
            group = new sprwvn();
            sprovja.spr_u2122__u2446__uFEFF__u2014_(group, item);
            sprovja.spr_u2122__u2446__uFEFF__u2014_(groups, group);
         }
      }

      sprwvn result = new sprwvn();
      for (int index = 0; index < groups.size(); index++) {
         sprwvn currentGroup = (sprwvn)groups.get(index);
         currentGroup.spr_u25A4__u2444_();
         sprovja.spr_u2122__u2446__uFEFF__u2014_(result, currentGroup);
      }
      return result;
   }

   private sprwvn spr_u2026__u3020_(sprmeba entryType, boolean plotOnSecondAxis) {
      sprwvn result = new sprwvn();
      for (int index = 0; index < this.size(); index++) {
         sprxuba item = this.spr_u2534_(index);
         if (item.spr_u2583_() == entryType && item.spr_u2530__u00A7_().spr_u2528__u00B6_() == plotOnSecondAxis) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_(result, item);
         }
      }
      return result;
   }
}
