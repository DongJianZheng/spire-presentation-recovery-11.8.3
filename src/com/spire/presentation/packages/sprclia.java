package com.spire.presentation.packages;

import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.lang.reflect.Modifier;

@sprrsa
public class sprclia extends sprvfia {
   private final Class spr_u2020_;
   private final sprvfia spr_u2026_;
   @sprlta
   private spromia spr_u203C_;
   private final Class spr_u201D_;
   private final int spr_u2031_int;
   private final sprvfia spr_u2031_type;

   @Override
   public boolean spr_u253A__u2018_/* $VF was: spr┺‘ */(sprvfia sprvfia, boolean i) {
      if (sprvfia == null) {
         throw new sprkyja(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("VcCe^uBcRCNgR"));
      } else {
         sprclia sprclia;
         if ((sprclia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvfia.spr_u2557__u201C_/* $VF was: spr╗“ */(), sprclia.class)) == null) {
            throw new sprquha(
               spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "1\u000b\u0015\u0017E\u001f\u0010\u0001\u0011R\u0007\u0017E\u0013E\u0006\u001c\u0002\u0000R\u0015\u0000\n\u0004\f\u0016\u0000\u0016E\u0010\u001cR\u0011\u001a\u0000R\u0017\u0007\u000b\u0006\f\u001f\u0000\\"
               ),
               sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("VcCe^uBcRCNgR")
            );
         } else {
            return sprudia.spr_u2339__u2242__uFEFF__u2014_/* $VF was: spr⌹≂﻿— */(this, sprclia, (boolean)i);
         }
      }
   }

   @Override
   public Class spr_u21C7__u2503_/* $VF was: spr⇇┃ */() {
      return this.spr_u2020_;
   }

   @Override
   public Object spr_u257B__u201C_/* $VF was: spr╻“ */(
      String s, int i, sprqjia sprqjia, Object object, Object[] aobject, sproiia[] asproiia, sprvfja sprvfja, String[] astring
   ) {
      throw new sprrdia();
   }

   public sprclia(Class oclass) {
      this.spr_u2020_ = oclass;
      boolean flag;
      this.spr_u201D_ = (flag = oclass.isPrimitive()) ? sprwgga.spr_u252E__u2042__uFEFF__u2014_/* $VF was: spr┮⁂﻿— */(oclass) : oclass;
      this.spr_u2026_ = flag ? spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(this.spr_u201D_) : this;
      this.spr_u2031_int = this.spr_u2447__u222D__uFEFF__u2014_/* $VF was: spr⑇∭﻿— */();
      this.spr_u2031_type = oclass.getDeclaringClass() != null ? spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(oclass.getDeclaringClass()) : null;
   }

   @Override
   public sprvfia[] spr_u25A2__u222F__uFEFF__u2014_/* $VF was: spr▢∯﻿— */(int i) {
      return this.spr_u224C__u2243__uFEFF__u2014_/* $VF was: spr≌≃﻿— */(null, i, false);
   }

   @Override
   public Annotation[] spr_u258C__u233C_/* $VF was: spr▌⌼ */() {
      return this.spr_u201D_.getAnnotations();
   }

   @Override
   public boolean spr_u2534__u222F__uFEFF__u2014_/* $VF was: spr┴∯﻿— */() {
      return this.spr_u201D_.getTypeParameters().length > 0;
   }

   @Override
   public spreiia[] spr_u203B__u222F__uFEFF__u2014_/* $VF was: spr※∯﻿— */(int i) {
      return this.spr_u2102__u2242__uFEFF__u2014_/* $VF was: sprℂ≂﻿— */(null, i, 3, null, false);
   }

   @Override
   public sprvfia spr_u251F__u2242__uFEFF__u2014_/* $VF was: spr┟≂﻿— */(String s, int i) {
      boolean flag = false;
      String s1 = "";
      String s2 = "";
      int j = 0;
      if (s == null) {
         throw new sprkyja();
      }

      String[] astring2 = new String[1];
      boolean flag1 = true;
      astring2[0] = s1;
      String[] astring = astring2;
      astring2 = new String[1];
      flag1 = true;
      astring2[0] = s2;
      String[] astring1 = astring2;
      boolean[] aboolean1 = new boolean[1];
      flag1 = true;
      aboolean1[0] = flag;
      boolean[] aboolean = aboolean1;
      int[] aint1 = new int[1];
      flag1 = true;
      aint1[0] = j;
      int[] aint = aint1;
      i &= -9;
      spr_u2547__u21A1__uFEFF__u2014_/* $VF was: spr╇↡﻿— */(s, astring, astring1);
      s2 = astring1[0];
      s1 = astring[0];
      spr_u257F__u2242__uFEFF__u2014_/* $VF was: spr╿≂﻿— */(i, astring, aboolean, aint);
      j = aint[0];
      s1 = astring[0];
      flag = aboolean[0];
      sprvrx sprvrx = this.spr_u224C__u2533_/* $VF was: spr≌┳ */().spr_u253D__u222F__uFEFF__u2014_/* $VF was: spr┽∯﻿— */(j, s1);
      sprclia sprcliax = null;

      int k;
      for (int l = k = 0; l < sprvrx.size(); l = ++k) {
         sprclia candidateType = (sprclia)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(k);
         if (spr_u06E9__u2242__uFEFF__u2014_/* $VF was: spr۩≂﻿— */(candidateType, i, s1, false, s2)) {
            if (sprcliax != null) {
               throw new sprqiia(
                  spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u001f\u0007\u001b\u0002\u0007\n\u0007\u0016R\b\u0013\u0011\u0011\rR\u0003\u001d\u0010\u001c\u0001\\")
               );
            }

            sprcliax = candidateType;
         }
      }

      return sprcliax;
   }

   @Override
   public sprvfia spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */() {
      return this.spr_u2031_type;
   }

   @Override
   public sprkkia[] spr_u2018__u201D_/* $VF was: spr‘” */(int i) {
      return this.spr_u2594__u2242__uFEFF__u2014_/* $VF was: spr▔≂﻿— */(null, i, null, false);
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u21C7__u2503_/* $VF was: spr⇇┃ */().getSimpleName();
   }

   @Override
   public sprrjia[] spr_u25A5__u222E__uFEFF__u2014_/* $VF was: spr▥∮﻿— */(int i) {
      return this.spr_u2592__u2242__uFEFF__u2014_/* $VF was: spr▒≂﻿— */(null, i, false);
   }

   @Override
   public sprwjia[] spr_u2526__u201C_/* $VF was: spr┦“ */(int i) {
      sprjjia[] asprjjia = this.spr_u25A8__u2242__uFEFF__u2014_/* $VF was: spr▨≂﻿— */(null, i, 3, null, false);
      spreiia[] aspreiia = this.spr_u2102__u2242__uFEFF__u2014_/* $VF was: sprℂ≂﻿— */(null, i, 3, null, false);
      sprkkia[] asprkkia = this.spr_u2594__u2242__uFEFF__u2014_/* $VF was: spr▔≂﻿— */(null, i, null, false);
      sprrjia[] asprrjia = this.spr_u2592__u2242__uFEFF__u2014_/* $VF was: spr▒≂﻿— */(null, i, false);
      sprhlia[] asprhlia = this.spr_u2501__u2243__uFEFF__u2014_/* $VF was: spr━≃﻿— */(null, i, false);
      sprvfia[] asprvfia = this.spr_u224C__u2243__uFEFF__u2014_/* $VF was: spr≌≃﻿— */(null, i, false);
      sprwjia[] asprwjia1 = new sprwjia[asprjjia.length + aspreiia.length + asprkkia.length + asprrjia.length + asprhlia.length + asprvfia.length];
      boolean flag = true;
      sprwjia[] asprwjia = asprwjia1;
      int j = 0;
      System.arraycopy(asprjjia, 0, asprwjia, j, asprjjia.length);
      j += asprjjia.length;
      System.arraycopy(aspreiia, 0, asprwjia, j, aspreiia.length);
      j += aspreiia.length;
      System.arraycopy(asprkkia, 0, asprwjia, j, asprkkia.length);
      j += asprkkia.length;
      System.arraycopy(asprrjia, 0, asprwjia, j, asprrjia.length);
      j += asprrjia.length;
      System.arraycopy(asprhlia, 0, asprwjia, j, asprhlia.length);
      j += asprhlia.length;
      System.arraycopy(asprvfia, 0, asprwjia, j, asprvfia.length);
      j += asprvfia.length;
      return asprwjia;
   }

   @Override
   public sprwjia[] spr_u2326__u2242__uFEFF__u2014_/* $VF was: spr⌦≂﻿— */(String s, int i, int j) {
      if (s == null) {
         throw new sprkyja();
      }

      sprjjia[] asprjjia1 = new sprjjia[0];
      boolean flag = true;
      sprjjia[] asprjjia = asprjjia1;
      spreiia[] aspreiia1 = new spreiia[0];
      flag = true;
      spreiia[] aspreiia = aspreiia1;
      sprkkia[] asprkkia1 = new sprkkia[0];
      flag = true;
      sprkkia[] asprkkia = asprkkia1;
      sprrjia[] asprrjia1 = new sprrjia[0];
      flag = true;
      sprrjia[] asprrjia = asprrjia1;
      sprhlia[] asprhlia1 = new sprhlia[0];
      flag = true;
      sprhlia[] asprhlia = asprhlia1;
      sprvfia[] asprvfia1 = new sprvfia[0];
      flag = true;
      sprvfia[] asprvfia = asprvfia1;
      if ((i & 8) != 0) {
         asprjjia = this.spr_u25A8__u2242__uFEFF__u2014_/* $VF was: spr▨≂﻿— */(s, j, 3, null, true);
      }

      if ((i & 1) != 0) {
         aspreiia = this.spr_u2102__u2242__uFEFF__u2014_/* $VF was: sprℂ≂﻿— */(s, j, 3, null, true);
      }

      if ((i & 16) != 0) {
         asprkkia = this.spr_u2594__u2242__uFEFF__u2014_/* $VF was: spr▔≂﻿— */(s, j, null, true);
      }

      if ((i & 2) != 0) {
         asprrjia = this.spr_u2592__u2242__uFEFF__u2014_/* $VF was: spr▒≂﻿— */(s, j, true);
      }

      if ((i & 4) != 0) {
         asprhlia = this.spr_u2501__u2243__uFEFF__u2014_/* $VF was: spr━≃﻿— */(s, j, true);
      }

      if ((i & 160) != 0) {
         asprvfia = this.spr_u224C__u2243__uFEFF__u2014_/* $VF was: spr≌≃﻿— */(s, j, true);
      }

      switch (i) {
         case 1:

            return aspreiia;
         case 2:
            return asprrjia;
         case 4:
            return asprhlia;
         case 8:
            return asprjjia;
         case 9:
            sprzlia[] asprzlia = new sprzlia[asprjjia.length + aspreiia.length];
            System.arraycopy(asprjjia, 0, asprzlia, 0, asprjjia.length);
            System.arraycopy(aspreiia, 0, asprzlia, asprjjia.length, aspreiia.length);
            return asprzlia;
         case 16:
            return asprkkia;
         case 32:
            return asprvfia;
         case 128:
            return asprvfia;
         default:
            sprwjia[] asprwjia = new sprwjia[asprjjia.length + aspreiia.length + asprkkia.length + asprrjia.length + asprhlia.length + asprvfia.length];
            int k = 0;
            if (asprjjia.length > 0) {
               System.arraycopy(asprjjia, 0, asprwjia, k, asprjjia.length);
            }

            k += asprjjia.length;
            if (aspreiia.length > 0) {
               System.arraycopy(aspreiia, 0, asprwjia, k, aspreiia.length);
            }

            k += aspreiia.length;
            if (asprkkia.length > 0) {
               System.arraycopy(asprkkia, 0, asprwjia, k, asprkkia.length);
            }

            k += asprkkia.length;
            if (asprrjia.length > 0) {
               System.arraycopy(asprrjia, 0, asprwjia, k, asprrjia.length);
            }

            k += asprrjia.length;
            if (asprhlia.length > 0) {
               System.arraycopy(asprhlia, 0, asprwjia, k, asprhlia.length);
            }

            k += asprhlia.length;
            if (asprvfia.length > 0) {
               System.arraycopy(asprvfia, 0, asprwjia, k, asprvfia.length);
            }

            k += asprvfia.length;
            return asprwjia;
      }
   }

   @Override
   public sprjjia spr_u232B__u2243__uFEFF__u2014_/* $VF was: spr⌫≃﻿— */(String s, int i, sprqjia sprqjia, int j, sprvfia[] asprvfia, sproiia[] asproiia) {
      sprjjia[] asprjjia;
      if ((asprjjia = this.spr_u25A8__u2242__uFEFF__u2014_/* $VF was: spr▨≂﻿— */(s, i, j, asprvfia, false)).length == 0) {
         return null;
      }

      if (asprvfia == null || asprvfia.length == 0) {
         if (asprjjia.length == 1) {
            return asprjjia[0];
         }

         if (asprvfia == null) {
            int k;
            for (int l = k = 1; l < asprjjia.length; l = ++k) {
               if (!sprgjia.spr_uFE34__u2243__uFEFF__u2014_/* $VF was: spr︴≃﻿— */(asprjjia[k], asprjjia[0])) {
                  throw new sprqiia(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("VZu^pBxBd\u0017zVcT\u007f\u0017qXbYs\u0019"));
               }
            }

            return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgjia.spr_u2584__u2242__uFEFF__u2014_/* $VF was: spr▄≂﻿— */(asprjjia, asprjjia.length), sprjjia.class);
         }
      }

      if (sprqjia == null) {
         sprqjia = sprvfia.spr_u253F__u222F__uFEFF__u2014_/* $VF was: spr┿∯﻿— */();
      }

      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprqjia.spr_u00A7__u2242__uFEFF__u2014_/* $VF was: spr§≂﻿— */(i, asprjjia, asprvfia, asproiia), sprjjia.class);
   }

   @Override
   public spreiia spr_u250F__u222F__uFEFF__u2014_/* $VF was: spr┏∯﻿— */(int i, sprqjia sprqjia, int j, sprvfia[] asprvfia, sproiia[] asproiia) {
      spreiia[] aspreiia = this.spr_u2102__u2242__uFEFF__u2014_/* $VF was: sprℂ≂﻿— */(null, i, 3, asprvfia, false);
      if (sprqjia == null) {
         sprqjia = sprvfia.spr_u253F__u222F__uFEFF__u2014_/* $VF was: spr┿∯﻿— */();
      }

      if (aspreiia.length == 0) {
         return null;
      } else {
         sprdiia[] asprdiia;
         if (asprvfia.length != 0 || aspreiia.length != 1 || (asprdiia = aspreiia[0].spr_u222D__u2242__uFEFF__u2014_/* $VF was: spr∭≂﻿— */()) != null && asprdiia.length != 0) {
            return (i & 65536) != 0
               ? spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgjia.spr_u215A__u2242__uFEFF__u2014_/* $VF was: spr⅚≂﻿— */(aspreiia, asprvfia, asproiia), spreiia.class)
               : spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprqjia.spr_u00A7__u2242__uFEFF__u2014_/* $VF was: spr§≂﻿— */(i, aspreiia, asprvfia, asproiia), spreiia.class);
         } else {
            return aspreiia[0];
         }
      }
   }

   @Override
   public sprrjia spr_u25A0__u222F__uFEFF__u2014_/* $VF was: spr■∯﻿— */(String s, int i) {
      boolean flag = false;
      int j = 0;
      if (s == null) {
         throw new sprkyja();
      }

      String[] astring1 = new String[1];
      boolean flag1 = true;
      astring1[0] = s;
      String[] astring = astring1;
      boolean[] aboolean1 = new boolean[1];
      flag1 = true;
      aboolean1[0] = flag;
      boolean[] aboolean = aboolean1;
      int[] aint1 = new int[1];
      flag1 = true;
      aint1[0] = j;
      int[] aint = aint1;
      spr_u257F__u2242__uFEFF__u2014_/* $VF was: spr╿≂﻿— */(i, astring, aboolean, aint);
      s = astring[0];
      flag = aboolean[0];
      j = aint[0];
      sprvrx sprvrx = this.spr_u224C__u2533_/* $VF was: spr≌┳ */().spr_u2553__u222F__uFEFF__u2014_/* $VF was: spr╓∯﻿— */(j, s);
      sprklia sprkliax = null;
      i ^= 2;

      int k;
      for (int l = k = 0; l < sprvrx.size(); l = ++k) {
         sprklia candidateMember = (sprklia)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(k);
         if ((i & candidateMember.spr_u2520__u222D__uFEFF__u2014_/* $VF was: spr┠∭﻿— */()) == candidateMember.spr_u2520__u222D__uFEFF__u2014_/* $VF was: spr┠∭﻿— */()) {
            if (sprkliax != null) {
               throw new sprqiia(
                  spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u001f\u0007\u001b\u0002\u0007\n\u0007\u0016R\b\u0013\u0011\u0011\rR\u0003\u001d\u0010\u001c\u0001\\")
               );
            }

            sprkliax = sprkliax;
         }
      }

      return sprkliax;
   }

   @Override
   public sprkkia spr_u2023__u222F__uFEFF__u2014_/* $VF was: spr‣∯﻿— */(String s, int i, sprqjia sprqjia, sprvfia sprvfia, sprvfia[] asprvfia, sproiia[] asproiia) {
      if (s == null) {
         throw new sprkyja();
      }

      sprkkia[] asprkkia = this.spr_u2594__u2242__uFEFF__u2014_/* $VF was: spr▔≂﻿— */(s, i, asprvfia, false);
      if (sprqjia == null) {
         sprqjia = sprvfia.spr_u253F__u222F__uFEFF__u2014_/* $VF was: spr┿∯﻿— */();
      }

      if (asprkkia.length == 0) {
         return null;
      }

      if (asprvfia == null || asprvfia.length == 0) {
         if (asprkkia.length == 1) {
            if (sprvfia != null && sprvfia != asprkkia[0].spr_u25A9__u2242__uFEFF__u2014_/* $VF was: spr▩≂﻿— */()) {
               return null;
            }

            return asprkkia[0];
         }

         if (sprvfia == null) {
            throw new sprqiia(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("VZu^pBxBd\u0017zVcT\u007f\u0017qXbYs\u0019"));
         }
      }

      return (i & 65536) != 0
         ? sprgjia.spr_u2026__u2242__uFEFF__u2014_/* $VF was: spr…≂﻿— */(asprkkia, sprvfia, asprvfia, asproiia)
         : sprqjia.spr_u322B__u20E1__u2242__uFEFF__u2014_/* $VF was: spr㈫⃡≂﻿— */(i, asprkkia, sprvfia, asprvfia, asproiia);
   }

   @Override
   public Object[] spr_u2449__u2018_/* $VF was: spr⑉‘ */(boolean i) {
      return sprudia.spr_u25D0__u2242__uFEFF__u2014_/* $VF was: spr◐≂﻿— */(this, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Object.class), (boolean)i);
   }

   @Override
   public String spr_u2551__u250C_/* $VF was: spr║┌ */() {
      return this.spr_u21C7__u2503_/* $VF was: spr⇇┃ */().getName();
   }

   @Override
   public sprvfia spr_u2557__u201C_/* $VF was: spr╗“ */() {
      return this.spr_u2026_;
   }

   @Override
   public Object[] spr_u2540__u2018_/* $VF was: spr╀‘ */(sprvfia sprvfia, boolean i) {
      if (sprvfia == null) {
         throw new sprkyja(spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0011\u0006\u0017\u001b\u0007\u0007\u0011\u00171\u000b\u0015\u0017"));
      } else {
         sprclia sprclia;
         if ((sprclia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvfia.spr_u2557__u201C_/* $VF was: spr╗“ */(), sprclia.class)) == null) {
            throw new sprquha(
               sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("vePbZrYc\u0017zBdC7Ur\u0017v\u0017CNgR"),
               spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0011\u0006\u0017\u001b\u0007\u0007\u0011\u00171\u000b\u0015\u0017")
            );
         } else {
            return sprudia.spr_u25D0__u2242__uFEFF__u2014_/* $VF was: spr◐≂﻿— */(this, sprclia, (boolean)i);
         }
      }
   }

   @Override
   public String spr_u257B__u2513_/* $VF was: spr╻┓ */() {
      return this.spr_u21C7__u2503_/* $VF was: spr⇇┃ */().getPackage().getName();
   }

   @Override
   public sprjjia[] spr_u233E__u201C_/* $VF was: spr⌾“ */(int i) {
      return this.spr_u25A8__u2242__uFEFF__u2014_/* $VF was: spr▨≂﻿— */(null, i, 3, null, false);
   }

   @Override
   public int spr_u257D__u222F__uFEFF__u2014_/* $VF was: spr╽∯﻿— */() {
      return this.spr_u2031_int;
   }

   @Override
   public sprvfia[] spr_u246B__u222F__uFEFF__u2014_/* $VF was: spr⑫∯﻿— */() {
      sprvrx sprvrx;
      sprvfia[] asprvfia1 = new sprvfia[(sprvrx = this.spr_u224C__u2533_/* $VF was: spr≌┳ */().spr_u2158__u222E__uFEFF__u2014_/* $VF was: spr⅘∮﻿— */(0, null)).size()];
      boolean flag = true;
      sprvfia[] asprvfia = asprvfia1;

      int i;
      for (int j = i = 0; j < sprvrx.size(); j = i) {
         int k = i;
         sprvfia sprvfia = (sprvfia)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         i++;
         asprvfia[k] = sprvfia;
      }

      return asprvfia;
   }

   @Override
   public boolean spr_u2581__u222F__uFEFF__u2014_/* $VF was: spr▁∯﻿— */() {
      return this.spr_u201D_.isArray() || sprvvja.class.isAssignableFrom(this.spr_u201D_);
   }

   @Override
   public sprvfia[] spr_u2553__u222E__uFEFF__u2014_/* $VF was: spr╓∮﻿— */() {
      return super.spr_u2553__u222E__uFEFF__u2014_/* $VF was: spr╓∮﻿— */();
   }

   @Override
   public int spr_u215E__u222E__uFEFF__u2014_/* $VF was: spr⅞∮﻿— */() {
      if (!this.spr_u201D_.isArray()) {
         throw new sprquha();
      }

      int i = 0;

      Class oclass;
      for (Class oclass1 = oclass = this.spr_u201D_; oclass1.isArray(); oclass = oclass1) {
         oclass1 = oclass.getComponentType();
         i++;
      }

      return i;
   }

   @Override
   public sprvfia spr_u25D1__u2242__uFEFF__u2014_/* $VF was: spr◑≂﻿— */(String s, boolean i) {
      String s1 = "";
      String s2 = "";
      int j = 0;
      if (s == null) {
         throw new sprkyja();
      }

      int k = 48;
      k = 48 & -9;
      if (i) {
         k |= 1;
      }

      String[] astring2 = new String[1];
      boolean flag = true;
      astring2[0] = s1;
      String[] astring = astring2;
      astring2 = new String[1];
      flag = true;
      astring2[0] = s2;
      String[] astring1 = astring2;
      spr_u2547__u21A1__uFEFF__u2014_/* $VF was: spr╇↡﻿— */(s, astring, astring1);
      s1 = astring[0];
      s2 = astring1[0];
      int[] aint1 = new int[1];
      boolean flag1 = true;
      aint1[0] = j;
      int[] aint = aint1;
      boolean[] aboolean1 = new boolean[1];
      flag1 = true;
      aboolean1[0] = (boolean)i;
      boolean[] aboolean = aboolean1;
      spr_u257F__u2242__uFEFF__u2014_/* $VF was: spr╿≂﻿— */(k, astring, aboolean, aint);
      s1 = astring[0];
      i = aboolean[0];
      j = aint[0];
      sprvrx sprvrx = this.spr_u224C__u2533_/* $VF was: spr≌┳ */().spr_u2158__u222E__uFEFF__u2014_/* $VF was: spr⅘∮﻿— */(j, s1);
      sprclia sprcliax = null;

      int l;
      for (int i1 = l = 0; i1 < sprvrx.size(); i1 = ++l) {
         sprclia candidateType = (sprclia)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(l);
         if (spr_u06E9__u2242__uFEFF__u2014_/* $VF was: spr۩≂﻿— */(candidateType, k, s1, false, s2)) {
            if (sprcliax != null) {
               throw new sprqiia(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("VZu^pBxBd\u0017zVcT\u007f\u0017qXbYs\u0019"));
            }

            sprcliax = candidateType;
         }
      }

      return sprcliax;
   }

   @Override
   public sprthia spr_u25A9__u222D__uFEFF__u2014_/* $VF was: spr▩∭﻿— */() {
      return null;
   }

   @Override
   public sprvfia spr_u2583__u232E_/* $VF was: spr▃⌮ */() {
      return this.spr_u201D_.getSuperclass() != null ? spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(this.spr_u201D_.getSuperclass()) : null;
   }

   @Override
   public sprhlia spr_u2109__u2019_/* $VF was: spr℉’ */(String s, int i) {
      boolean flag = false;
      int j = 0;
      if (s == null) {
         throw new sprkyja();
      }

      String[] astring1 = new String[1];
      boolean flag2 = true;
      astring1[0] = s;
      String[] astring = astring1;
      boolean[] aboolean1 = new boolean[1];
      flag2 = true;
      aboolean1[0] = flag;
      boolean[] aboolean = aboolean1;
      int[] aint1 = new int[1];
      flag2 = true;
      aint1[0] = j;
      int[] aint = aint1;
      spr_u257F__u2242__uFEFF__u2014_/* $VF was: spr╿≂﻿— */(i, astring, aboolean, aint);
      s = astring[0];
      flag = aboolean[0];
      j = aint[0];
      sprvrx sprvrx = this.spr_u224C__u2533_/* $VF was: spr≌┳ */().spr_u2031__u222F__uFEFF__u2014_/* $VF was: spr‱∯﻿— */(j, s);
      sprjdia sprjdia = null;
      i ^= 2;
      boolean flag1 = false;

      int k;
      for (int l = k = 0; l < sprvrx.size(); l = ++k) {
         sprjdia sprjdiax = (sprjdia)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(k);
         if ((i & sprjdiax.spr_u2520__u222D__uFEFF__u2014_/* $VF was: spr┠∭﻿— */()) == sprjdiax.spr_u2520__u222D__uFEFF__u2014_/* $VF was: spr┠∭﻿— */()) {
            if (sprjdia != null) {
               if (sprjdiax.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */() == sprjdia.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */()) {
                  throw new sprqiia(
                     spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u001f\u0007\u001b\u0002\u0007\n\u0007\u0016R\b\u0013\u0011\u0011\rR\u0003\u001d\u0010\u001c\u0001\\")
                  );
               }

               if (sprjdia.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */().spr_uFE3B__u222F__uFEFF__u2014_/* $VF was: spr︻∯﻿— */()
                  && sprjdiax.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */().spr_uFE3B__u222F__uFEFF__u2014_/* $VF was: spr︻∯﻿— */()) {
                  flag1 = true;
               }
            }

            if (sprjdia == null
               || sprjdiax.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */().spr_u2579__u222E__uFEFF__u2014_/* $VF was: spr╹∮﻿— */(sprjdia.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */())
               || sprjdia.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */().spr_uFE3B__u222F__uFEFF__u2014_/* $VF was: spr︻∯﻿— */()) {
               sprjdia = sprjdiax;
            }
         }
      }

      if (flag1 && sprjdia.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */().spr_uFE3B__u222F__uFEFF__u2014_/* $VF was: spr︻∯﻿— */()) {
         throw new sprqiia(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("VZu^pBxBd\u0017zVcT\u007f\u0017qXbYs\u0019"));
      } else {
         return sprjdia;
      }
   }

   public static int spr_u2516__u2242__uFEFF__u2014_/* $VF was: spr┖≂﻿— */(boolean i, boolean j, boolean k) {
      int l = i ? 16 : 32;
      if (j) {
         l |= 2;
         return k ? l | 72 : l | 4;
      } else {
         return k ? l | 8 : l | 4;
      }
   }

   @Override
   public sprvfia spr_u2440__u222E__uFEFF__u2014_/* $VF was: spr⑀∮﻿— */() {
      return this.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */();
   }

   @Override
   public boolean spr_u222B__u222F__uFEFF__u2014_/* $VF was: spr∫∯﻿— */() {
      return !super.spr_u215D__u222F__uFEFF__u2014_/* $VF was: spr⅝∯﻿— */() && !super.spr_u251A__u2242__uFEFF__u2014_/* $VF was: spr┚≂﻿— */() ? super.spr_u2590__u222F__uFEFF__u2014_/* $VF was: spr▐∯﻿— */() : true;
   }

   @Override
   public boolean spr_u25CF__u2242__uFEFF__u2014_/* $VF was: spr●≂﻿— */() {
      return sprwgga.spr_u2157__u2042__uFEFF__u2014_/* $VF was: spr⅗⁂﻿— */(this.spr_u201D_) != null;
   }

   @Override
   public sprllia spr_u2555__u222B__uFEFF__u2014_/* $VF was: spr╕∫﻿— */() {
      return sprllia.spr_u2532__u2242__uFEFF__u2014_/* $VF was: spr┲≂﻿— */();
   }

   @Override
   public sprvfia spr_u252E__u3180_/* $VF was: spr┮ㆀ */() {
      return this.spr_u201D_.isArray() ? spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(this.spr_u201D_.getComponentType()) : null;
   }

   @Override
   public sprhlia[] spr_u2587__u201C_/* $VF was: spr▇“ */(int i) {
      return this.spr_u2501__u2243__uFEFF__u2014_/* $VF was: spr━≃﻿— */(null, i, false);
   }

   private int spr_u2447__u222D__uFEFF__u2014_() {
      int flags = 0;
      int modifiers = this.spr_u201D_.getModifiers();
      if (this.spr_u201D_.isInterface()) flags |= 0x20;
      if (Modifier.isAbstract(modifiers) && !this.spr_u201D_.isInterface()) flags |= 0x80;
      if (Modifier.isFinal(modifiers)) flags |= 0x100;
      if (this.spr_u201D_.getDeclaringClass() != null) {
         if (Modifier.isPublic(modifiers)) return flags | 2;
         if (Modifier.isPrivate(modifiers)) return flags | 3;
         return flags | (Modifier.isProtected(modifiers) ? 4 : 5);
      }
      return flags | (Modifier.isPublic(modifiers) ? 1 : 0);
   }

   private spromia spr_u224C__u2533_() {
      if (this.spr_u203C_ == null) this.spr_u203C_ = new spromia(this.spr_u201D_);
      return this.spr_u203C_;
   }

   private static void spr_u2547__u21A1__uFEFF__u2014_(String name, String[] simpleName, String[] packageName) {
      simpleName[0] = null;
      packageName[0] = null;
      if (name == null) return;
      int dot = sprraia.spr_u2556__u21C6__uFEFF__u2014_(name, ".", (short)4);
      if (dot < 0) { simpleName[0] = name; return; }
      simpleName[0] = sprraia.spr_u2247__u222B__uFEFF__u2014_(name, dot + 1, name.length() - dot - 1);
      packageName[0] = sprraia.spr_u2247__u222B__uFEFF__u2014_(name, 0, dot);
   }

   private static void spr_u222E__u2243__uFEFF__u2014_(int flags, String[] names, boolean allowWildcard, boolean[] includeInherited, boolean[] wildcard, int[] modifiers) {
      includeInherited[0] = false;
      wildcard[0] = false;
      if (names[0] == null) { modifiers[0] = 0; return; }
      modifiers[0] = 1;
      if ((flags & 1) != 0) {
         names[0] = sprraia.spr_u2550__u21C6__uFEFF__u2014_(names[0], sprvfja.spr_u2042__u2243__uFEFF__u2014_());
         wildcard[0] = true;
         modifiers[0] = 2;
      }
      if (allowWildcard && sprraia.spr_u25A8__u21C6__uFEFF__u2014_(names[0], "*", (short)4)) {
         names[0] = sprraia.spr_u2247__u222B__uFEFF__u2014_(names[0], 0, names[0].length() - 1);
         includeInherited[0] = true;
         modifiers[0] = 0;
      }
   }

   private static void spr_u257F__u2242__uFEFF__u2014_(int flags, String[] names, boolean[] wildcard, int[] modifiers) {
      spr_u222E__u2243__uFEFF__u2014_(flags, names, false, new boolean[1], wildcard, modifiers);
   }


private /* synthetic */ sprrjia[] spr_u2592__u2242__uFEFF__u2014_(String arg0, int arg1, boolean arg2) {
        int n;
        boolean bl = false;
        boolean bl2 = false;
        int n2 = 0;
        String[] stringArray = new String[1];
        stringArray[0] = arg0;
        String[] stringArray2 = stringArray;
        boolean[] blArray = new boolean[1];
        blArray[0] = bl;
        boolean[] blArray2 = blArray;
        boolean[] blArray3 = new boolean[1];
        blArray3[0] = bl2;
        boolean[] blArray4 = blArray3;
        int[] nArray = new int[1];
        nArray[0] = n2;
        int[] nArray2 = nArray;
        sprclia.spr_u222E__u2243__uFEFF__u2014_(arg1, stringArray2, arg2, blArray2, blArray4, nArray2);
        arg0 = stringArray2[0];
        bl = blArray2[0];
        bl2 = blArray4[0];
        n2 = nArray2[0];
        sprvrx sprvrx2 = new sprvrx();
        sprvrx sprvrx3 = this.spr_u224C__u2533_().spr_u2553__u222F__uFEFF__u2014_(n2, arg0);
        arg1 ^= 2;
        int n3 = n = 0;
        while (n3 < sprvrx3.size()) {
            sprklia sprklia2 = (sprklia)sprvrx3.spr_u232C__u00A9_(n);
            if ((arg1 & sprklia2.spr_u2520__u222D__uFEFF__u2014_()) == sprklia2.spr_u2520__u222D__uFEFF__u2014_() && (!bl || sprclia.spr_u322E__u20DE__u2242__uFEFF__u2014_((sprwjia)sprklia2, arg0, bl2))) {
                sprvrx2.spr_u3028__u00AC_((Object)sprklia2);
            }
            n3 = ++n;
        }
        return (sprrjia[])sprvrx2.toArray((Object[])new sprrjia[0]);
    }

private /* synthetic */ sprkkia[] spr_u2594__u2242__uFEFF__u2014_(String arg0, int arg1, sprvfia[] arg2, boolean arg3) {
        int n;
        boolean bl = false;
        boolean bl2 = false;
        int n2 = 0;
        String[] stringArray = new String[1];
        stringArray[0] = arg0;
        String[] stringArray2 = stringArray;
        boolean[] blArray = new boolean[1];
        blArray[0] = bl;
        boolean[] blArray2 = blArray;
        boolean[] blArray3 = new boolean[1];
        blArray3[0] = bl2;
        boolean[] blArray4 = blArray3;
        int[] nArray = new int[1];
        nArray[0] = n2;
        int[] nArray2 = nArray;
        sprclia.spr_u222E__u2243__uFEFF__u2014_(arg1, stringArray2, arg3, blArray2, blArray4, nArray2);
        arg0 = stringArray2[0];
        bl = blArray2[0];
        bl2 = blArray4[0];
        n2 = nArray2[0];
        sprvrx sprvrx2 = new sprvrx();
        sprvrx sprvrx3 = this.spr_u224C__u2533_().spr_u257E__u222E__uFEFF__u2014_(n2, arg0);
        arg1 ^= 2;
        int n3 = n = 0;
        while (n3 < sprvrx3.size()) {
            sprkeia sprkeia2 = (sprkeia)sprvrx3.spr_u232C__u00A9_(n);
            if (!((arg1 & sprkeia2.spr_u2520__u222D__uFEFF__u2014_()) != sprkeia2.spr_u2520__u222D__uFEFF__u2014_() || bl && !sprclia.spr_u322E__u20DE__u2242__uFEFF__u2014_((sprwjia)sprkeia2, arg0, bl2) || arg2 != null && sprkeia2.spr_u252D__u2242__uFEFF__u2014_().length != arg2.length)) {
                sprvrx2.spr_u3028__u00AC_((Object)sprkeia2);
            }
            n3 = ++n;
        }
        return (sprkkia[])sprvrx2.toArray((Object[])new sprkkia[0]);
    }

private /* synthetic */ sprjjia[] spr_u25A8__u2242__uFEFF__u2014_(String arg0, int arg1, int arg2, sprvfia[] arg3, boolean arg4) {
        int n;
        boolean bl = false;
        boolean bl2 = false;
        int n2 = 0;
        String[] stringArray = new String[1];
        stringArray[0] = arg0;
        String[] stringArray2 = stringArray;
        boolean[] blArray = new boolean[1];
        blArray[0] = bl;
        boolean[] blArray2 = blArray;
        boolean[] blArray3 = new boolean[1];
        blArray3[0] = bl2;
        boolean[] blArray4 = blArray3;
        int[] nArray = new int[1];
        nArray[0] = n2;
        int[] nArray2 = nArray;
        sprclia.spr_u222E__u2243__uFEFF__u2014_(arg1, stringArray2, arg4, blArray2, blArray4, nArray2);
        arg0 = stringArray2[0];
        bl = blArray2[0];
        bl2 = blArray4[0];
        n2 = nArray2[0];
        sprvrx sprvrx2 = new sprvrx();
        sprvrx sprvrx3 = this.spr_u224C__u2533_().spr_u2154__u222F__uFEFF__u2014_(n2, arg0);
        arg1 ^= 2;
        int n3 = n = 0;
        while (n3 < sprvrx3.size()) {
            sprqmia sprqmia2 = (sprqmia)sprvrx3.spr_u232C__u00A9_(n);
            if ((arg1 & sprqmia2.spr_u2520__u222D__uFEFF__u2014_()) == sprqmia2.spr_u2520__u222D__uFEFF__u2014_() && sprclia.spr_u2509__u2243__uFEFF__u2014_((sprzlia)sprqmia2, arg1, arg2, arg3) && (!bl || sprclia.spr_u322E__u20DE__u2242__uFEFF__u2014_((sprwjia)sprqmia2, arg0, bl2))) {
                sprvrx2.spr_u3028__u00AC_((Object)sprqmia2);
            }
            n3 = ++n;
        }
        return (sprjjia[])sprvrx2.toArray((Object[])new sprjjia[0]);
    }

private /* synthetic */ spreiia[] spr_u2102__u2242__uFEFF__u2014_(String arg0, int arg1, int arg2, sprvfia[] arg3, boolean arg4) {
        int n;
        boolean bl = false;
        boolean bl2 = false;
        int n2 = 0;
        String[] stringArray = new String[1];
        stringArray[0] = arg0;
        String[] stringArray2 = stringArray;
        boolean[] blArray = new boolean[1];
        blArray[0] = bl;
        boolean[] blArray2 = blArray;
        boolean[] blArray3 = new boolean[1];
        blArray3[0] = bl2;
        boolean[] blArray4 = blArray3;
        int[] nArray = new int[1];
        nArray[0] = n2;
        int[] nArray2 = nArray;
        sprclia.spr_u222E__u2243__uFEFF__u2014_(arg1, stringArray2, arg4, blArray2, blArray4, nArray2);
        arg0 = stringArray2[0];
        bl = blArray2[0];
        bl2 = blArray4[0];
        n2 = nArray2[0];
        sprvrx sprvrx2 = new sprvrx();
        sprvrx sprvrx3 = this.spr_u224C__u2533_().spr_u201D__u222F__uFEFF__u2014_(n2, arg0);
        arg1 ^= 2;
        int n3 = n = 0;
        while (n3 < sprvrx3.size()) {
            sprxfia sprxfia2 = (sprxfia)sprvrx3.spr_u232C__u00A9_(n);
            if ((arg1 & sprxfia2.spr_u2520__u222D__uFEFF__u2014_()) != 0 && sprclia.spr_u2509__u2243__uFEFF__u2014_((sprzlia)sprxfia2, arg1, arg2, arg3) && (!bl || sprclia.spr_u322E__u20DE__u2242__uFEFF__u2014_((sprwjia)sprxfia2, arg0, bl2))) {
                sprvrx2.spr_u3028__u00AC_((Object)sprxfia2);
            }
            n3 = ++n;
        }
        return (spreiia[])sprvrx2.toArray((Object[])new spreiia[0]);
    }

private /* synthetic */ sprhlia[] spr_u2501__u2243__uFEFF__u2014_(String arg0, int arg1, boolean arg2) {
        int n;
        boolean bl = false;
        boolean bl2 = false;
        int n2 = 0;
        String[] stringArray = new String[1];
        stringArray[0] = arg0;
        String[] stringArray2 = stringArray;
        boolean[] blArray = new boolean[1];
        blArray[0] = bl;
        boolean[] blArray2 = blArray;
        boolean[] blArray3 = new boolean[1];
        blArray3[0] = bl2;
        boolean[] blArray4 = blArray3;
        int[] nArray = new int[1];
        nArray[0] = n2;
        int[] nArray2 = nArray;
        sprclia.spr_u222E__u2243__uFEFF__u2014_(arg1, stringArray2, arg2, blArray2, blArray4, nArray2);
        arg0 = stringArray2[0];
        bl = blArray2[0];
        bl2 = blArray4[0];
        n2 = nArray2[0];
        sprvrx sprvrx2 = new sprvrx();
        sprvrx sprvrx3 = this.spr_u224C__u2533_().spr_u2031__u222F__uFEFF__u2014_(n2, arg0);
        arg1 ^= 2;
        int n3 = n = 0;
        while (n3 < sprvrx3.size()) {
            sprjdia sprjdia2 = (sprjdia)sprvrx3.spr_u232C__u00A9_(n);
            if ((arg1 & sprjdia2.spr_u2520__u222D__uFEFF__u2014_()) == sprjdia2.spr_u2520__u222D__uFEFF__u2014_() && (!bl || sprclia.spr_u322E__u20DE__u2242__uFEFF__u2014_((sprwjia)sprjdia2, arg0, bl2))) {
                sprvrx2.spr_u3028__u00AC_((Object)sprjdia2);
            }
            n3 = ++n;
        }
        return (sprhlia[])sprvrx2.toArray((Object[])new sprhlia[0]);
    }

private /* synthetic */ sprvfia[] spr_u224C__u2243__uFEFF__u2014_(String arg0, int arg1, boolean arg2) {
        int n;
        boolean bl = false;
        boolean bl2 = false;
        String string = "";
        String string2 = "";
        int n2 = 0;
        String[] stringArray = new String[1];
        stringArray[0] = string;
        String[] stringArray2 = stringArray;
        String[] stringArray3 = new String[1];
        stringArray3[0] = string2;
        String[] stringArray4 = stringArray3;
        boolean[] blArray = new boolean[1];
        blArray[0] = bl;
        boolean[] blArray2 = blArray;
        boolean[] blArray3 = new boolean[1];
        blArray3[0] = bl2;
        boolean[] blArray4 = blArray3;
        int[] nArray = new int[1];
        nArray[0] = n2;
        int[] nArray2 = nArray;
        sprclia.spr_u2547__u21A1__uFEFF__u2014_(arg0, stringArray2, stringArray4);
        string2 = stringArray4[0];
        string = stringArray2[0];
        sprclia.spr_u222E__u2243__uFEFF__u2014_(arg1 &= 0xFFFFFFF7, stringArray2, arg2, blArray2, blArray4, nArray2);
        n2 = nArray2[0];
        string = stringArray2[0];
        bl = blArray2[0];
        bl2 = blArray4[0];
        sprvrx sprvrx2 = new sprvrx();
        sprvrx sprvrx3 = this.spr_u224C__u2533_().spr_u253D__u222F__uFEFF__u2014_(n2, string);
        int n3 = n = 0;
        while (n3 < sprvrx3.size()) {
            sprclia sprclia2 = (sprclia)((Object)sprvrx3.spr_u232C__u00A9_(n));
            if (sprclia.spr_u06E9__u2242__uFEFF__u2014_(sprclia2, arg1, string, bl, string2)) {
                sprvrx2.spr_u3028__u00AC_((Object)sprclia2);
            }
            n3 = ++n;
        }
        return (sprvfia[])sprvrx2.toArray((Object[])new sprvfia[0]);
    }

private static /* synthetic */ boolean spr_u06E9__u2242__uFEFF__u2014_(sprvfia arg0, int arg1, String arg2, boolean arg3, String arg4) {
        boolean bl = arg0.spr_u250A__u222F__uFEFF__u2014_() || arg0.spr_u250B__u2532_();
        boolean bl2 = false;
        sprvfia sprvfia2 = arg0;
        if (!sprclia.spr_u250B__u2242__uFEFF__u2014_((sprwjia)sprvfia2, arg1, bl, sprvfia2.spr_u21A1__u222F__uFEFF__u2014_(), bl2, arg2, arg3)) {
            return false;
        }
        return arg4 == null || arg0.spr_u257B__u2513_().equals(arg4);
    }

private static /* synthetic */ boolean spr_u250B__u2242__uFEFF__u2014_(sprwjia arg0, int arg1, boolean arg2, boolean arg3, boolean arg4, String arg5, boolean arg6) {
        boolean bl;
        if (arg2 ? (arg1 & 0x10) == 0 : (arg1 & 0x20) == 0) {
            return false;
        }
        boolean bl2 = bl = arg0.spr_u257B__uFE3C__uFEFF__u2014_() != arg0.spr_u2440__u222E__uFEFF__u2014_();
        if ((arg1 & 2) != 0 && bl) {
            return false;
        }
        if (arg0.spr_u252E__u2019_() != 32 && arg0.spr_u252E__u2019_() != 128) {
            if (arg4) {
                if ((arg1 & 0x40) == 0 && bl) {
                    return false;
                }
                if ((arg1 & 8) == 0) {
                    return false;
                }
            } else if ((arg1 & 4) == 0) {
                return false;
            }
        }
        if (arg6 && !sprclia.spr_u322E__u20DE__u2242__uFEFF__u2014_(arg0, arg5, (arg1 & 1) != 0)) {
            return false;
        }
        if ((arg1 & 2) == 0 && bl && arg3 && (arg1 & 0x20) != 0 && !arg4 && (arg1 & 4) != 0) {
            sprjjia sprjjia2 = spresca.spr_u2527__u2158_(arg0, sprjjia.class);
            if (sprjjia2 == null) {
                return false;
            }
            if (!sprjjia2.spr_u2120__u222F__uFEFF__u2014_() && !sprjjia2.spr_u2580__uFE3C__uFEFF__u2014_()) {
                return false;
            }
        }
        return true;
    }

private static /* synthetic */ boolean spr_u322E__u20DE__u2242__uFEFF__u2014_(sprwjia arg0, String arg1, boolean arg2) {
        return !(arg2 ? !sprraia.spr_u2476__u222B__uFEFF__u2014_((String)sprraia.spr_u2550__u21C6__uFEFF__u2014_((String)arg0.spr_u232D__uFEFF__u2014_(), (sprvfja)sprvfja.spr_u2042__u2243__uFEFF__u2014_()), (String)arg1, (short)4) : !sprraia.spr_u2476__u222B__uFEFF__u2014_((String)arg0.spr_u232D__uFEFF__u2014_(), (String)arg1, (short)4));
    }

   private static boolean spr_u2509__u2243__uFEFF__u2014_(sprzlia member, int flags, int access, sprvfia[] requested) {
      int visibility = member.spr_u258B__u2242__uFEFF__u2014_();
      if ((access & 3) == 0) {
         if ((access & 2) != 0 && (visibility & 2) == 0) return false;
         if ((access & 1) != 0 && (visibility & 1) == 0) return false;
      }
      if (requested == null) return true;
      sprdiia[] declared = member.spr_u222D__u2242__uFEFF__u2014_();
      if (requested.length != declared.length) {
         if ((flags & 13056) == 0) return false;
         boolean reject = false;
         if (requested.length > declared.length) {
            if ((visibility & 2) == 0) reject = true;
         } else if ((flags & 262144) == 0 || !declared[requested.length].spr_u25A7__u2242__uFEFF__u2014_()) {
            reject = true;
         }
         if (reject) {
            if (declared.length != 0) {
               if (requested.length < declared.length - 1) return false;
               if (!declared[declared.length - 1].spr_u00A9__u2242__uFEFF__u2014_().spr_u215D__u222F__uFEFF__u2014_()) return false;
            }
            return false;
         }
      } else if ((flags & 65536) != 0 && (flags & 256) == 0) {
         for (int i = 0; i < declared.length; i++) {
            if (requested[i] != null && declared[i].spr_u00A9__u2242__uFEFF__u2014_() != requested[i]) return false;
         }
      }
      return true;
   }
}
