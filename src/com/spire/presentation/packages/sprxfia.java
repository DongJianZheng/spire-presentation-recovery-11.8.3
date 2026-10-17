package com.spire.presentation.packages;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;

public final class sprxfia extends spreiia {
   private int spr_u2026_;
   private final Constructor spr_u203C_;
   private sprdiia[] spr_u201D_;
   private final int spr_u2031_;

   @Override
   public boolean spr_u253A__u2018_/* $VF was: spr┺‘ */(sprvfia sprvfia, boolean i) {
      return sprudia.spr_u250A__u2242__uFEFF__u2014_/* $VF was: spr┊≂﻿— */(this, sprvfia);
   }

   @Override
   public sprdiia[] spr_u222D__u2242__uFEFF__u2014_/* $VF was: spr∭≂﻿— */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = sprdiia.spr_u2122__u2242__uFEFF__u2014_/* $VF was: spr™≂﻿— */(this, this);
      }

      return this.spr_u201D_;
   }

   @Override
   public Object[] spr_u2449__u2018_/* $VF was: spr⑉‘ */(boolean i) {
      return sprudia.spr_u2512__u2243__uFEFF__u2014_/* $VF was: spr┒≃﻿— */(this, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Object.class));
   }

   @Override
   public sprthia spr_u25A9__u222D__uFEFF__u2014_/* $VF was: spr▩∭﻿— */() {
      return null;
   }

   @Override
   public int spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u2026_;
   }

   @Override
   public Object spr_u21C6__u2243__uFEFF__u2014_/* $VF was: spr⇆≃﻿— */(Object object, int i, sprqjia sprqjia, Object[] aobject, sprvfja sprvfja) {
      if (object != null) {
         throw new sprnfia();
      }

      int j = this.spr_u203C_.getParameterTypes().length;
      int k = aobject != null ? aobject.length : 0;
      if (j != k) {
         throw new sprukia(sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("whuhjlsluz'mh)ifs)jhsjo)t``gf}r{b"));
      }

      if (k <= 0) {
         return this.spr_u2510__u2242__uFEFF__u2014_/* $VF was: spr┐≂﻿— */(null);
      }

      Object[] aobject1;
      Object object1 = this.spr_u2510__u2242__uFEFF__u2014_/* $VF was: spr┐≂﻿— */(aobject1 = this.spr_u2440__u2243__uFEFF__u2014_/* $VF was: spr⑀≃﻿— */(aobject, sprqjia, i, sprvfja, this.spr_u203C_));
      System.arraycopy(aobject1, 0, aobject, 0, k);
      return object1;
   }

   @Override
   public Object spr_u2544__u2242__uFEFF__u2014_/* $VF was: spr╄≂﻿— */(sprora sprora, Object object, int i, sprqjia sprqjia, Object[] aobject, sprvfja sprvfja) {
      throw new sprrdia();
   }

   @Override
   public Object spr_u258A__u2242__uFEFF__u2014_/* $VF was: spr▊≂﻿— */(int i, sprqjia sprqjia, Object[] aobject, sprvfja sprvfja) {
      int j = this.spr_u203C_.getParameterTypes().length;
      int k = aobject != null ? aobject.length : 0;
      if (j != k) {
         throw new sprukia(sprcxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\\u\\jXsXuN'Yh\u001diRs\u001dj\\s^o\u001dtT`SfIrOb"));
      }

      if (k <= 0) {
         return this.spr_u2510__u2242__uFEFF__u2014_/* $VF was: spr┐≂﻿— */(aobject);
      }

      Object[] aobject1;
      Object object = this.spr_u2510__u2242__uFEFF__u2014_/* $VF was: spr┐≂﻿— */(aobject1 = this.spr_u2440__u2243__uFEFF__u2014_/* $VF was: spr⑀≃﻿— */(aobject, sprqjia, i, sprvfja, this.spr_u203C_));
      System.arraycopy(aobject1, 0, aobject, 0, k);
      return object;
   }

   @Override
   public Constructor spr_u232E__u2242__uFEFF__u2014_/* $VF was: spr⌮≂﻿— */() {
      return this.spr_u203C_;
   }

   public sprxfia(Constructor constructor, int i) {
      this.spr_u203C_ = constructor;
      this.spr_u2031_ = i;
      this.spr_u2026_ = this.spr_u2447__u222D__uFEFF__u2014_/* $VF was: spr⑇∭﻿— */();
   }

   @Override
   public Type spr_u2550__u2242__uFEFF__u2014_/* $VF was: spr═≂﻿— */() {
      return null;
   }

   @Override
   public Type[] spr_u2122__u2242__uFEFF__u2014_/* $VF was: spr™≂﻿— */() {
      return this.spr_u203C_.getGenericParameterTypes();
   }

   @Override
   public sprdiia[] spr_u25D1_/* $VF was: spr◑ */() {
      sprdiia[] asprdiia;
      if ((asprdiia = this.spr_u222D__u2242__uFEFF__u2014_/* $VF was: spr∭≂﻿— */()).length == 0) {
         return asprdiia;
      }

      sprdiia[] asprdiia2 = new sprdiia[asprdiia.length];
      boolean flag = true;
      sprdiia[] asprdiia1 = asprdiia2;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprdiia), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprdiia1), 0, asprdiia.length);
      return asprdiia1;
   }

   public int spr_u2520__u222D__uFEFF__u2014_/* $VF was: spr┠∭﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2588__u222D__uFEFF__u2014_/* $VF was: spr█∭﻿— */() ? spreiia.spr_u201D_ : spreiia.spr_u2031_;
   }

   @Override
   public Annotation[] spr_u258C__u233C_/* $VF was: spr▌⌼ */() {
      return this.spr_u203C_.getAnnotations();
   }

   @Override
   public sprvfia spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */() {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(this.spr_u203C_.getDeclaringClass());
   }

   @Override
   public Object[] spr_u2540__u2018_/* $VF was: spr╀‘ */(sprvfia sprvfia, boolean i) {
      if (sprvfia == null) {
         throw new sprkyja(sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("f}s{nkr}b]~yb"));
      } else {
         sprclia sprclia;
         if ((sprclia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvfia.spr_u2557__u201C_/* $VF was: spr╗“ */(), sprclia.class)) == null) {
            throw new sprquha(
               sprcxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("i~Mb\u001djHtI'_b\u001df\u001dsDwX'MuRqTcXc\u001deD'IoX'OrSsTjX)"),
               sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("f}s{nkr}b]~yb")
            );
         } else {
            return sprudia.spr_u2512__u2243__uFEFF__u2014_/* $VF was: spr┒≃﻿— */(this, sprclia);
         }
      }
   }

   private Object[] spr_u2440__u2243__uFEFF__u2014_(Object[] args, sprqjia context, int flags, sprvfja options, Constructor constructor) {
      if (!sprwgga.spr_u2503__u203B__uFEFF__u2014_(constructor, args)) throw new sprquha();
      return args;
   }

   private Object spr_u2510__u2242__uFEFF__u2014_(Object[] args) {
      try {
         this.spr_u203C_.setAccessible(true);
         return this.spr_u203C_.newInstance(args);
      } catch (Exception exception) {
         throw new sprkhia(exception);
      }
   }

   private int spr_u2447__u222D__uFEFF__u2014_() {
      int modifiers = this.spr_u203C_.getModifiers();
      int flags = 0;
      if (Modifier.isPublic(modifiers)) flags |= 6;
      if (Modifier.isPrivate(modifiers)) flags |= 1;
      if (Modifier.isProtected(modifiers)) flags |= 4;
      return flags | 0x1000;
   }
}
