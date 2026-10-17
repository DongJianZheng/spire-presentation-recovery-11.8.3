package com.spire.presentation.packages;

import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class sprdiia implements sprpta {
   private String spr_u2020_;
   private sprwjia spr_u2026_;
   private sprvfia spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public static sprdiia[] spr_u00AC__u2243__uFEFF__u2014_/* $VF was: spr¬≃﻿— */(sprzlia sprzlia, sprdiia[] asprdiia, boolean i) {
      Type[] atype = sprzlia.spr_u2122__u2242__uFEFF__u2014_/* $VF was: spr™≂﻿— */();
      boolean flag = false;
      if (sprzlia instanceof spreiia) {
         sprvfia sprvfia;
         flag = (sprvfia = sprzlia.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */()).spr_u2120__u2242__uFEFF__u2014_/* $VF was: spr℠≂﻿— */()
            && !Modifier.isStatic(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */().getModifiers());
      }

      Type type1 = sprzlia.spr_u2550__u2242__uFEFF__u2014_/* $VF was: spr═≂﻿— */();
      sprdiia[] asprdiia2;
      if (i) {
         asprdiia2 = null;
      } else {
         asprdiia2 = new sprdiia[flag ? atype.length - 1 : atype.length];
         boolean flag1 = true;
      }

      sprdiia[] asprdiia1 = asprdiia2;
      if (i) {
         asprdiia[0] = spr_u2444__u2243__uFEFF__u2014_/* $VF was: spr⑄≃﻿— */(type1, sprzlia, 0);
         return asprdiia1;
      }

      int j = flag ? 1 : 0;
      int k = 0;
      int l = atype.length;

      for (int i1 = j; i1 < l; i1 = j) {
         Type type = atype[j];
         sprdiia sprdiia = spr_u2444__u2243__uFEFF__u2014_/* $VF was: spr⑄≃﻿— */(type, sprzlia, k);
         j++;
         asprdiia1[k] = sprdiia;
         k++;
      }

      return asprdiia1;
   }

   @Override
   public Object[] spr_u2449__u2018_/* $VF was: spr⑉‘ */(boolean i) {
      return sprudia.spr_u2122__u25CF_/* $VF was: spr™● */(this, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Object.class));
   }

   @Override
   public boolean spr_u253A__u2018_/* $VF was: spr┺‘ */(sprvfia sprvfia, boolean i) {
      return sprudia.spr_u2589__u25D0_/* $VF was: spr▉◐ */(this, sprvfia);
   }

   public sprdiia(sprvfia sprvfia, sprwjia sprwjia, String s, int i, int j) {
      this.spr_u203C_ = sprvfia;
      this.spr_u2026_ = sprwjia;
      this.spr_u2020_ = s;
      this.spr_u201D_ = i;
      this.spr_u2031_ = j;
   }

   @Override
   public Object[] spr_u2540__u2018_/* $VF was: spr╀‘ */(sprvfia sprvfia, boolean i) {
      if (sprvfia == null) {
         throw new sprkyja(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("U8@>].A8Q\u0018M<Q"));
      } else {
         sprclia sprclia;
         if ((sprclia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvfia.spr_u2557__u201C_/* $VF was: spr╗“ */(), sprclia.class)) == null) {
            throw new sprquha(
               spraiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e<* z(/6.e8 z$z1#5?e*7533!?!z'#e.-?e(0413(?k"), sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("U8@>].A8Q\u0018M<Q")
            );
         } else {
            return sprudia.spr_u2122__u25CF_/* $VF was: spr™● */(this, sprclia);
         }
      }
   }

   public boolean spr_u25A5__u2242__uFEFF__u2014_/* $VF was: spr▥≂﻿— */() {
      return (this.spr_u2042_/* $VF was: spr⁂ */() & 2) != 0;
   }

   public int spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u201D_;
   }

   public sprwjia spr_u2505__u2022__uFEFF__u2014_/* $VF was: spr┅•﻿— */() {
      return this.spr_u2026_;
   }

   public static sprdiia spr_u2444__u2243__uFEFF__u2014_/* $VF was: spr⑄≃﻿— */(Type type, sprzlia sprzlia, int i) {
      if (type instanceof Class) {
         Class oclass = (Class)type;
         return new sprdiia(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(oclass), sprzlia, oclass.getName(), i, 0);
      }

      try {
         return spr_u2444__u2243__uFEFF__u2014_/* $VF was: spr⑄≃﻿— */(((ParameterizedType)type).getRawType(), sprzlia, i);
      } catch (Exception exception) {
         throw new sprrdia();
      }
   }

   public int spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u201D__u2242__uFEFF__u2014_/* $VF was: spr”≂﻿— */() {
      return (this.spr_u2042_/* $VF was: spr⁂ */() & 4) != 0;
   }

   public sprvfia spr_u00A9__u2242__uFEFF__u2014_/* $VF was: spr©≂﻿— */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2508__u2242__uFEFF__u2014_/* $VF was: spr┈≂﻿— */() {
      return (this.spr_u2042_/* $VF was: spr⁂ */() & 8) != 0;
   }

   public static sprdiia[] spr_u2122__u2242__uFEFF__u2014_/* $VF was: spr™≂﻿— */(sprzlia sprzlia, sprwjia sprwjia) {
      Object object = null;
      sprdiia[] asprdiia2 = new sprdiia[1];
      boolean flag = true;
      asprdiia2[0] = (sprdiia)object;
      sprdiia[] asprdiia = asprdiia2;
      sprdiia[] asprdiia1 = spr_u00AC__u2243__uFEFF__u2014_/* $VF was: spr¬≃﻿— */(sprzlia, asprdiia, false);
      object = asprdiia[0];
      return asprdiia1;
   }

   public static sprdiia spr_u222F__u2243__uFEFF__u2014_/* $VF was: spr∯≃﻿— */(sprzlia sprzlia, sprwjia sprwjia) {
      Object object = null;
      sprdiia[] asprdiia1 = new sprdiia[1];
      boolean flag = true;
      asprdiia1[0] = (sprdiia)object;
      sprdiia[] asprdiia = asprdiia1;
      spr_u00AC__u2243__uFEFF__u2014_/* $VF was: spr¬≃﻿— */(sprzlia, asprdiia, true);
      return asprdiia[0];
   }

   public sprdiia() {
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public boolean spr_u25A7__u2242__uFEFF__u2014_/* $VF was: spr▧≂﻿— */() {
      return (this.spr_u2042_/* $VF was: spr⁂ */() & 16) != 0;
   }

   public Annotation[] spr_u258C__u233C_/* $VF was: spr▌⌼ */() {
      Annotation[] aannotation = null;
      sprwjia sprwjiaxx;
      if ((sprwjiaxx = this.spr_u2505__u2022__uFEFF__u2014_/* $VF was: spr┅•﻿— */()) instanceof sprjjia) {
         sprdiia[] asprdiia2 = ((sprjjia)sprwjiaxx).spr_u25D1_/* $VF was: spr◑ */();
         int l = 0;
         sprdiia[] asprdiia3 = asprdiia2;
         int i1 = asprdiia2.length;
         int j1;
         int k1 = j1 = 0;
         sprwjia sprwjia = sprwjiaxx;

         while (true) {
            if (k1 >= i1) {
               sprwjia = sprwjiaxx;
               break;
            }

            sprdiia sprdiia;
            if ((sprdiia = asprdiia3[j1]).equals(this)) {
               sprwjia = sprwjiaxx;
               break;
            }

            l++;
            k1 = ++j1;
         }

         return ((sprjjia)sprwjia).spr_u2512__u2242__uFEFF__u2014_/* $VF was: spr┒≂﻿— */().getParameterAnnotations()[l];
      } else {
         if (sprwjiaxx instanceof spreiia) {
            sprdiia[] asprdiia = ((spreiia)sprwjiaxx).spr_u25D1_/* $VF was: spr◑ */();
            int i = 0;
            sprdiia[] asprdiia1 = asprdiia;
            int j = asprdiia.length;
            int k;
            int l1 = k = 0;
            sprwjia sprwjiax = sprwjiaxx;

            while (true) {
               if (l1 >= j) {
                  sprwjiax = sprwjiaxx;
                  break;
               }

               sprdiia sprdiiax;
               if ((sprdiiax = asprdiia1[k]).equals(this)) {
                  sprwjiax = sprwjiaxx;
                  break;
               }

               i++;
               l1 = ++k;
            }

            aannotation = ((spreiia)sprwjiax).spr_u232E__u2242__uFEFF__u2014_/* $VF was: spr⌮≂﻿— */().getParameterAnnotations()[i];
         }

         return aannotation;
      }
   }

   public boolean spr_u250C__u2242__uFEFF__u2014_/* $VF was: spr┌≂﻿— */() {
      return (this.spr_u2042_/* $VF was: spr⁂ */() & 1) != 0;
   }
}
