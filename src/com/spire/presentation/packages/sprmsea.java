package com.spire.presentation.packages;

import java.awt.Color;

public abstract class sprmsea extends sprhuea implements sprdwa {
   private sprmsea spr_u203C_;
   private sprvna spr_u201D_;
   private boolean spr_u2031_ = true;

   public void spr_u00A7__u00AE__uFEFF__u2014_/* $VF was: spr§®﻿— */(sprvna sprvna) {
      if (this.spr_u201D_ != sprvna) {
         sprvna sprvnax = this.spr_u201D_;
         this.spr_u2511__u2122__uFEFF__u2014_/* $VF was: spr┑™﻿— */(this.spr_u201D_, sprvna);
         this.spr_u201D_ = sprvna;
         this.spr_u2242__u2122__uFEFF__u2014_/* $VF was: spr≂™﻿— */(sprvnax, sprvna);
      }
   }

   @Override
   public sprcrfa spr_u2122__u2013_/* $VF was: spr™– */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return new sprcrfa(sprkrfa.spr_u2518__u25A0_/* $VF was: spr┘■ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(), this.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   public sprvna spr_u2579__u2512_/* $VF was: spr╹┒ */() {
      return this.spr_u201D_;
   }

   public static sprcrfa spr_u2533__u2122__uFEFF__u2014_/* $VF was: spr┳™﻿— */(sprcrfa sprcrfa, int[] aint, int i, int j) {
      if (aint == null) {
         throw new sprkyja(sprndda.spr_u2156__u201C_/* $VF was: spr⅖“ */("R~ZrNd"));
      } else {
         sprcrfa sprcrfax = spr_u246B__u2122__uFEFF__u2014_/* $VF was: spr⑫™﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), i, j).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         if (aint.length < sprcrfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
            String s1 = sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "W#fks*p8f/#9f(w*m,o.#/l.pkm$wk`$q9f8s$m/#?lks\"{.o8#*q9b2#8j1fe#\u000e{;f(w.gq#036#;j3f'pg#;b8p.gq#026#;j3f'pe"
            );
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = sprcrfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            aobject[1] = aint.length;
            String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
            throw new sprquha(s);
         } else {
            return sprcrfax;
         }
      }
   }

   @Override
   public sprbufa spr_u252F__u2013_/* $VF was: spr┯– */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return new sprbufa(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public boolean spr_u06E9__u2122__uFEFF__u2014_/* $VF was: spr۩™﻿— */() {
      return false;
   }

   public void spr_u232E__u00A7__uFEFF__u2014_/* $VF was: spr⌮§﻿— */(int i, int j) {
      this.spr_u2046__u2122__uFEFF__u2014_/* $VF was: spr⁆™﻿— */(i, j, 1);
   }

   public abstract void spr_u2046__u2122__uFEFF__u2014_/* $VF was: spr⁆™﻿— */(int i, int j, int k);

   @Override
   public void spr_u2031__u00A7__uFEFF__u2014_/* $VF was: spr‱§﻿— */() {
      this.spr_u203C_ = null;
      this.spr_u201D_ = null;
      super.spr_u2031__u00A7__uFEFF__u2014_/* $VF was: spr‱§﻿— */();
   }

   public sprcrfa spr_u25A0__u2122__uFEFF__u2014_/* $VF was: spr■™﻿— */(sprcrfa sprcrfa) {
      return spr_u246B__u2122__uFEFF__u2014_/* $VF was: spr⑫™﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public void spr_u232D__u00A7__uFEFF__u2014_/* $VF was: spr⌭§﻿— */(sprmsea sprmsea) {
      this.spr_u203C_ = sprmsea;
   }

   public abstract void spr_u2339__u2122__uFEFF__u2014_/* $VF was: spr⌹™﻿— */(sprvna sprvna, boolean flag);

   public sprmsea() {
   }

   public int spr_u253B__u2026_/* $VF was: spr┻… */() {
      return Color.WHITE.getRGB();
   }

   public static sprcrfa spr_u246B__u2122__uFEFF__u2014_/* $VF was: spr⑫™﻿— */(sprcrfa sprcrfa, int i, int j) {
      sprcrfa sprcrfax;
      if ((sprcrfax = sprcrfa.spr_u2591__u201C__uFEFF__u2014_/* $VF was: spr░“﻿— */(
                     sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
                     new sprcrfa(new sprkrfa(), new sprbufa(sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(i), sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(j)))
                  )
                  .spr_u215C__u2530_/* $VF was: spr⅜┰ */())
               .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
            > 0
         && sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > 0) {
         return sprcrfax;
      } else {
         throw new sprquha(sprndda.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u007fG7PrAcCyE{G7JvQ7Lx\u0002tMzOxL7ReMtGdQ~Lp\u0002vPrC9\u0002TCyLxV7ReMtGrF9"));
      }
   }

   @Override
   public abstract int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();

   public abstract int spr_u258F__u25A5_/* $VF was: spr▏▥ */();

   public boolean spr_u222E__u00A7__uFEFF__u2014_/* $VF was: spr∮§﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2592__u2122__uFEFF__u2014_/* $VF was: spr▒™﻿— */(boolean i) {
   }

   @Override
   public abstract int spr_u222B__u00AC_/* $VF was: spr∫¬ */();

   public sprcrfa spr_u232E__u2122__uFEFF__u2014_/* $VF was: spr⌮™﻿— */(sprcrfa sprcrfa, int[] aint) {
      return spr_u2533__u2122__uFEFF__u2014_/* $VF was: spr┳™﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), aint, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public abstract void spr_u25A4__u00AE__uFEFF__u2014_/* $VF was: spr▤®﻿— */(int i);

   public sprmsea(sprvna sprvna) {
      this.spr_u201D_ = sprvna;
   }

   public void spr_u2242__u2122__uFEFF__u2014_/* $VF was: spr≂™﻿— */(sprvna sprvna, sprvna sprvna2) {
   }

   public void spr_u215E__u2122__uFEFF__u2014_/* $VF was: spr⅞™﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u2511__u2122__uFEFF__u2014_/* $VF was: spr┑™﻿— */(sprvna sprvna, sprvna sprvna2) {
   }

   public sprmsea spr_u253F__u2517_/* $VF was: spr┿┗ */() {
      return this.spr_u203C_;
   }

   public void spr_u253F__u00AE__uFEFF__u2014_/* $VF was: spr┿®﻿— */(int i) {
   }
}
