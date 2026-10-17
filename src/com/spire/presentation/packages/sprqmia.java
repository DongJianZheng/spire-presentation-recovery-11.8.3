package com.spire.presentation.packages;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;

public final class sprqmia extends sprjjia {
   public sprdiia spr_u00AE_;
   public boolean spr_u00A9_;
   private String spr_u2019_;
   public final Method spr_u00B6_;
   public boolean spr_u201C_;
   public boolean spr_u2018_;
   public sprdiia[] spr_u2020_;
   public final int spr_u2026_;
   public sprjjia spr_u203C_ = null;
   public final int spr_u201D_;
   public boolean spr_u2031_ = false;

   @Override
   public sprvfia[] spr_u2553__u222E__uFEFF__u2014_/* $VF was: spr╓∮﻿— */() {
      return null;
   }

   @Override
   public sprthia spr_u25A9__u222D__uFEFF__u2014_/* $VF was: spr▩∭﻿— */() {
      return null;
   }

   @Override
   public Type[] spr_u2122__u2242__uFEFF__u2014_/* $VF was: spr™≂﻿— */() {
      return this.spr_u00B6_.getGenericParameterTypes();
   }

   @Override
   public boolean spr_uFEFF__u2014__u2243__uFEFF__u2014_/* $VF was: spr﻿—≃﻿— */() {
      return false;
   }

   @Override
   public sprjjia spr_u2022__u2243__uFEFF__u2014_/* $VF was: spr•≃﻿— */() {
      if (this.spr_u203C_ == null) {
         sprvfia sprvfiaxx = this.spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */().spr_u2583__u232E_/* $VF was: spr▃⌮ */();
         sprjjia sprjjiax = this;

         for (sprvfia sprvfiax = sprvfiaxx;
            sprvfiax != null && !sprvfiaxx.spr_uFE3B__u222F__uFEFF__u2014_/* $VF was: spr︻∯﻿— */();
            sprvfiax = sprvfiaxx = sprvfiaxx.spr_u2583__u232E_/* $VF was: spr▃⌮ */()
         ) {
            Class[] aclass;
            sprvfia[] asprvfia1 = new sprvfia[(aclass = this.spr_u00B6_.getParameterTypes()).length];
            boolean flag = true;
            sprvfia[] asprvfia = asprvfia1;

            int i;
            for (int j = i = 0; j < asprvfia.length; j = i) {
               int k = i;
               sprvfia parameterType = spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(aclass[i]);
               i++;
               asprvfia[k] = parameterType;
            }

            sprjjia candidateMethod;
            if ((candidateMethod = sprvfiaxx.spr_u2339__u2243__uFEFF__u2014_/* $VF was: spr⌹≃﻿— */(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), asprvfia)) != null) {
               sprjjiax = candidateMethod;
            }
         }

         this.spr_u203C_ = sprjjiax;
      }

      return this.spr_u203C_;
   }

   @Override
   public sprpta spr_u2122__u222F__uFEFF__u2014_/* $VF was: spr™∯﻿— */() {
      return null;
   }

   @Override
   public Object[] spr_u2540__u2018_/* $VF was: spr╀‘ */(sprvfia sprvfia, boolean i) {
      if (sprvfia == null) {
         throw new sprkyja(sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014H\u0001N\u001c^\u0000H\u0010h\fL\u0010"));
      } else {
         sprclia sprclia;
         if ((sprclia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvfia.spr_u2557__u201C_/* $VF was: spr╗“ */(), sprclia.class)) == null) {
            throw new sprquha(
               sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015E1YaQ4O5\u001c#Ya]aH8L$\u001c1N.J(X$Xa^8\u001c5T$\u001c3I/H(Q$\u0012"),
               sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014H\u0001N\u001c^\u0000H\u0010h\fL\u0010")
            );
         } else {
            return sprudia.spr_u2446__u2243__uFEFF__u2014_/* $VF was: spr⑆≃﻿— */(this, sprclia, (boolean)i);
         }
      }
   }

   @Override
   public boolean spr_u244A__u2243__uFEFF__u2014_/* $VF was: spr⑊≃﻿— */() {
      return false;
   }

   @Override
   public Annotation[] spr_u258C__u233C_/* $VF was: spr▌⌼ */() {
      return this.spr_u00B6_.getAnnotations();
   }

   @Override
   public sprvfia spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return this.spr_u2535__u2242__uFEFF__u2014_/* $VF was: spr┵≂﻿— */().spr_u00A9__u2242__uFEFF__u2014_/* $VF was: spr©≂﻿— */();
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2019_;
   }

   @Override
   public sprdiia[] spr_u222D__u2242__uFEFF__u2014_/* $VF was: spr∭≂﻿— */() {
      this.spr_u233A__u2242__uFEFF__u2014_/* $VF was: spr⌺≂﻿— */();
      return this.spr_u2020_;
   }

   @Override
   public Type spr_u2550__u2242__uFEFF__u2014_/* $VF was: spr═≂﻿— */() {
      return this.spr_u00B6_.getGenericReturnType();
   }

   @Override
   public Method spr_u2512__u2242__uFEFF__u2014_/* $VF was: spr┒≂﻿— */() {
      return this.spr_u00B6_;
   }

   @Override
   public sprdiia spr_u2535__u2242__uFEFF__u2014_/* $VF was: spr┵≂﻿— */() {
      this.spr_u00A7__u2243__uFEFF__u2014_/* $VF was: spr§≃﻿— */();
      return this.spr_u00AE_;
   }

   public sprdiia[] spr_u233A__u2242__uFEFF__u2014_/* $VF was: spr⌺≂﻿— */() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = sprdiia.spr_u2122__u2242__uFEFF__u2014_/* $VF was: spr™≂﻿— */(this, this);
      }

      return this.spr_u2020_;
   }

   @Override
   public sprjjia spr_u2553__u2242__uFEFF__u2014_/* $VF was: spr╓≂﻿— */() {
      return null;
   }

   @Override
   public int spr_u258B__u2242__uFEFF__u2014_/* $VF was: spr▋≂﻿— */() {
      return super.spr_u258B__u2242__uFEFF__u2014_/* $VF was: spr▋≂﻿— */();
   }

   @Override
   public sprdiia[] spr_u25D1_/* $VF was: spr◑ */() {
      this.spr_u233A__u2242__uFEFF__u2014_/* $VF was: spr⌺≂﻿— */();
      if (this.spr_u2020_.length == 0) {
         return this.spr_u2020_;
      }

      sprdiia[] asprdiia1 = new sprdiia[this.spr_u2020_.length];
      boolean flag = true;
      sprdiia[] asprdiia = asprdiia1;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprdiia), 0, this.spr_u2020_.length);
      return asprdiia;
   }

   @Override
   public Object[] spr_u2449__u2018_/* $VF was: spr⑉‘ */(boolean i) {
      return sprudia.spr_u2446__u2243__uFEFF__u2014_/* $VF was: spr⑆≃﻿— */(this, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Object.class), (boolean)i);
   }

   @Override
   public int spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u201D_;
   }

   public sprqmia(Method method, int i) {
      this.spr_u00B6_ = method;
      this.spr_u2019_ = this.spr_u06E9__u2243__uFEFF__u2014_/* $VF was: spr۩≃﻿— */();
      this.spr_u2026_ = i;
      this.spr_u201D_ = this.spr_u2447__u222D__uFEFF__u2014_/* $VF was: spr⑇∭﻿— */();
   }

   @Override
   public sprvfia spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */() {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(this.spr_u00B6_.getDeclaringClass());
   }

   @Override
   public boolean spr_u253A__u2018_/* $VF was: spr┺‘ */(sprvfia sprvfia, boolean i) {
      if (sprvfia == null) {
         throw new sprkyja(sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("]5H3U#I5Y\u0015E1Y"));
      } else {
         sprclia sprclia;
         if ((sprclia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvfia.spr_u2557__u201C_/* $VF was: spr╗“ */(), sprclia.class)) == null) {
            throw new sprquha(
               sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */("4N\u0012I\u0018Y\u001bHUQ\u0000O\u0001\u001c\u0017YU]Uh\fL\u0010"),
               sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("]5H3U#I5Y\u0015E1Y")
            );
         } else {
            return sprudia.spr_u222E__u2242__uFEFF__u2014_/* $VF was: spr∮≂﻿— */(this, sprclia, (boolean)i);
         }
      }
   }

   @Override
   public Object spr_u2544__u2242__uFEFF__u2014_/* $VF was: spr╄≂﻿— */(sprora sprora, Object object, int i, sprqjia sprqjia, Object[] aobject, sprvfja sprvfja) {
      int j = this.spr_u00B6_.getParameterTypes().length;
      int k = aobject != null ? aobject.length : 0;
      if (j != k) {
         throw new sprukia(
            sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0005]\u0007]\u0018Y\u0001Y\u0007OUX\u001a\u001c\u001bS\u0001\u001c\u0018]\u0001_\u001d\u001c\u0006U\u0012R\u0014H\u0000N\u0010"
            )
         );
      }

      if (k <= 0) {
         return this.spr_u215F__u222F__uFEFF__u2014_/* $VF was: spr⅟∯﻿— */(sprora, object, null);
      }

      Object[] aobject1 = this.spr_u2030__u2243__uFEFF__u2014_/* $VF was: spr‰≃﻿— */(aobject, sprqjia, i, sprvfja, this.spr_u00B6_);
      Object object1 = this.spr_u215F__u222F__uFEFF__u2014_/* $VF was: spr⅟∯﻿— */(sprora, object, aobject1);
      System.arraycopy(aobject1, 0, aobject, 0, k);
      return object1;
   }

   @Override
   public sprvfia spr_u2440__u222E__uFEFF__u2014_/* $VF was: spr⑀∮﻿— */() {
      return null;
   }

   public int spr_u2520__u222D__uFEFF__u2014_/* $VF was: spr┠∭﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public Object spr_u21C6__u2243__uFEFF__u2014_/* $VF was: spr⇆≃﻿— */(Object object, int i, sprqjia sprqjia, Object[] aobject, sprvfja sprvfja) {
      int j = this.spr_u00B6_.getParameterTypes().length;
      int k = aobject != null ? aobject.length : 0;
      if (j != k) {
         throw new sprukia(sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("L N Q$H$N2\u001c%SaR.HaQ H\"TaO([/]5I3Y"));
      }

      if (k <= 0) {
         return this.spr_u2021__u2243__uFEFF__u2014_/* $VF was: spr‡≃﻿— */(object, null);
      }

      Object[] aobject1 = this.spr_u2030__u2243__uFEFF__u2014_/* $VF was: spr‰≃﻿— */(aobject, sprqjia, i, sprvfja, this.spr_u00B6_);
      Object object1 = this.spr_u2021__u2243__uFEFF__u2014_/* $VF was: spr‡≃﻿— */(object, aobject1);
      System.arraycopy(aobject1, 0, aobject, 0, k);
      return object1;
   }

   @Override
   public boolean spr_u2540__u222F__uFEFF__u2014_/* $VF was: spr╀∯﻿— */() {
      return super.spr_u2540__u222F__uFEFF__u2014_/* $VF was: spr╀∯﻿— */();
   }

   public sprdiia spr_u00A7__u2243__uFEFF__u2014_/* $VF was: spr§≃﻿— */() {
      if (this.spr_u00AE_ == null) {
         this.spr_u00AE_ = sprdiia.spr_u222F__u2243__uFEFF__u2014_/* $VF was: spr∯≃﻿— */(this, this);
      }

      return this.spr_u00AE_;
   }


private /* synthetic */ Object[] spr_u2030__u2243__uFEFF__u2014_(Object[] arg0, sprqjia arg1, int arg2, sprvfja arg3, Method arg4) {
        int n;
        int n2 = n = 0;
        while (n2 < arg0.length) {
            Class<?>[] classArray = arg4.getParameterTypes();
            if (arg0[n] == null && spresca.spr_u258F__u2157_(classArray[n]).spr_u233E__u21A1__uFEFF__u2014_()) {
                int n3 = n;
                arg0[n3] = spresca.spr_u00A9__u2158_(classArray[n3]);
            }
            n2 = ++n;
        }
        return arg0;
    }

private /* synthetic */ String spr_u06E9__u2243__uFEFF__u2014_() {
        Object object;
        sprqmia sprqmia2 = this;
        String string = sprqmia2.spr_u00B6_.getName();
        sprsga sprsga2 = sprqmia2.spr_u00B6_.getAnnotation(sprsga.class);
        if (sprsga2 != null) {
            String annotationValue = sprsga2.spr_u2522__u00AE_();
            String string2 = annotationValue;
            Object object2 = annotationValue;
            string = sprraia.spr_u224C__u222B__uFEFF__u2014_(string, (String)object2, "_" + (String)object2);
        }
        sprrda renameAnnotation = this.spr_u00B6_.getAnnotation(sprrda.class);
        if (renameAnnotation != null) {
            String string3 = renameAnnotation.spr_u2522__u00AE_();
            string = new StringBuilder().insert(0, sprraia.spr_u2247__u222B__uFEFF__u2014_(string, 0, 4)).append(string3).toString();
        }
        return string;
    }

private /* synthetic */ int spr_u2447__u222D__uFEFF__u2014_() {
        int n = this.spr_u00B6_.getModifiers();
        int n2 = 0;
        if (Modifier.isPublic(n)) {
            n2 |= 6;
        }
        if (Modifier.isPrivate(n)) {
            n2 |= 1;
        }
        if (Modifier.isProtected(n)) {
            n2 |= 4;
        }
        if (Modifier.isStatic(n)) {
            n2 |= 0x10;
        }
        if (this.spr_u201C__u2243__uFEFF__u2014_()) {
            n2 |= 0x800;
        }
        if (Modifier.isFinal(n)) {
            n2 |= 0x20;
        }
        if (Modifier.isAbstract(n)) {
            n2 |= 0x400;
        }
        return n2;
    }

private /* synthetic */ Object spr_u215F__u222F__uFEFF__u2014_(sprora arg0, Object arg1, Object[] arg2) {
        try {
            return arg0.spr_u2585__u201C_(this.spr_u00B6_, arg1, arg2);
        }
        catch (Exception exception) {
            throw new sprkhia(exception.getMessage(), exception);
        }
    }

private /* synthetic */ Object spr_u2021__u2243__uFEFF__u2014_(Object arg0, Object[] arg1) {
        try {
            return this.spr_u00B6_.invoke(arg0, arg1);
        }
        catch (Exception exception) {
            throw new sprkhia(exception.getMessage(), exception);
        }
    }

private /* synthetic */ boolean spr_u201C__u2243__uFEFF__u2014_() {
        String string = this.spr_u232D__uFEFF__u2014_();
        if (string.length() < 5) {
            return false;
        }
        sprqmia sprqmia2 = this;
        String string2 = string;
        this.spr_u00A9_ = sprraia.spr_u2521__u21C6__uFEFF__u2014_(string, sprtgba.spr_u2156__u201C_("&Y5c"));
        this.spr_u201C_ = sprraia.spr_u2521__u21C6__uFEFF__u2014_(string2, sprycga.spr_u2156__u201C_("O\u0010H*"));
        sprqmia2.spr_u2018_ = sprraia.spr_u2521__u21C6__uFEFF__u2014_(string2, sprtgba.spr_u2156__u201C_(" X%c"));
        sprqmia2.spr_u2031_ = sprraia.spr_u2521__u21C6__uFEFF__u2014_(string, sprycga.spr_u2156__u201C_("\u0007Y\u0018S\u0003Y*"));
        return this.spr_u00A9_ || this.spr_u201C_ || this.spr_u2018_ || this.spr_u2031_;
    }
}
