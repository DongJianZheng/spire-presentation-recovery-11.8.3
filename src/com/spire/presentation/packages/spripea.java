package com.spire.presentation.packages;

import java.util.Iterator;

public final class spripea extends sprtqea {
   private spresea spr_u203C_;
   private final sprvrx<spresea> spr_u201D_ = new sprvrx<>();
   private int spr_u2031_ = 18761;

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   @Override
   public int spr_u258F__u25A5_/* $VF was: spr▏▥ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u258F__u25A5_/* $VF was: spr▏▥ */();
   }

   @Override
   public void spr_u2122__u2122__uFEFF__u2014_/* $VF was: spr™™﻿— */(sprcrfa sprcrfa, int[] aint) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u252C__u00A7__uFEFF__u2014_/* $VF was: spr┬§﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), aint);
   }

   public spripea(spresea spresea) {
      if (spresea == null) {
         throw new sprkyja("frame");
      }

      this.spr_u254B__u00A7__uFEFF__u2014_/* $VF was: spr╋§﻿— */(spresea);
      this.spr_u2031_ = spresea.spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u25CF__u00A9__uFEFF__u2014_/* $VF was: spr●©﻿— */();
      this.spr_u00AE__u00B6__uFEFF__u2014_/* $VF was: spr®¶﻿— */(spresea);
      this.spr_uFE3B__u00A7__uFEFF__u2014_/* $VF was: spr︻§﻿— */(new sprzwea(this));
   }

   @Override
   public void spr_u3020__u2122__uFEFF__u2014_/* $VF was: spr〠™﻿— */(sprcrfa sprcrfa) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (!sprcrfa.spr_u250A__u2013_/* $VF was: spr┊– */()
         && sprcrfa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() >= 0
         && sprcrfa.spr_u3181_() >= 0
         && sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() >= 0
         && sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() >= 0) {
         int i;
         for (int j = i = 0; j < this.spr_u201D_.size(); j = ++i) {
            try {
               this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u3020__u2122__uFEFF__u2014_/* $VF was: spr〠™﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
            } catch (RuntimeException runtimeexception) {
               String[] astring = new String[2];
               boolean flag = true;
               astring[0] = sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "=E\u0015O\u0011m\fK\u0011X\u0000A\u001bFN\b7I\u001a\u000f\u0000\b\u0017Z\u001bXTA\u0019I\u0013MZ\b2Z\u0015E\u0011\b\u001dF\u0010M\f\u0012T"
               );
               astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(i);
               throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring), runtimeexception);
            }
         }
      } else {
         throw new sprquha(sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010L!]#G%E'\t+G!F0['J6\u0007"), "rectangle");
      }
   }

   @Override
   public void spr_u224C__u00A7__uFEFF__u2014_/* $VF was: spr≌§﻿— */(float f, boolean i, int j) {
      spresea[] aspresea;
      int k = (aspresea = this.spr_u2588__u2593_/* $VF was: spr█▓ */()).length;

      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         spresea spresea = aspresea[l];
         l++;
         spresea.spr_u224C__u00A7__uFEFF__u2014_/* $VF was: spr≌§﻿— */(f, (boolean)i, j);
      }
   }

   @Override
   public void spr_u2046__u2122__uFEFF__u2014_/* $VF was: spr⁆™﻿— */(int i, int j, int k) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((spresea)iterator.next()).spr_u2046__u2122__uFEFF__u2014_/* $VF was: spr⁆™﻿— */(i, j, k);
      }
   }

   public int spr_u25CF__u00A9__uFEFF__u2014_/* $VF was: spr●©﻿— */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25A4__u00AE__uFEFF__u2014_/* $VF was: spr▤®﻿— */(int i) {
      this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u25A4__u00AE__uFEFF__u2014_/* $VF was: spr▤®﻿— */(i);
   }

   public spresea[] spr_u2588__u2593_/* $VF was: spr█▓ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      spresea[] aspresea1 = new spresea[this.spr_u201D_.size()];
      boolean flag = true;
      spresea[] aspresea = aspresea1;
      this.spr_u201D_.spr_u2521__u00AC_/* $VF was: spr┡¬ */(aspresea, 0);
      return aspresea;
   }

   public void spr_u2509__u00B6__uFEFF__u2014_/* $VF was: spr┉¶﻿— */(int i, int j) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         spresea spresea = (spresea)iterator.next();
      }
   }

   @Override
   public void spr_u322C__u20DD__u251B_/* $VF was: spr㈬⃝┛ */(double d0, double d1) {
      this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */()
         .spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */()
         .spr_u2546__u00A9__uFEFF__u2014_/* $VF was: spr╆©﻿— */(new sprovea(sprpkja.spr_u2538__u2444__uFEFF__u2014_/* $VF was: spr┸⑄﻿— */(d0)));
      this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */()
         .spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */()
         .spr_u2518__u00AE__uFEFF__u2014_/* $VF was: spr┘®﻿— */(new sprovea(sprpkja.spr_u2538__u2444__uFEFF__u2014_/* $VF was: spr┸⑄﻿— */(d1)));
   }

   public void spr_u2557__u00B6__uFEFF__u2014_/* $VF was: spr╗¶﻿— */(spresea spresea) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (spresea == null) {
         throw new sprkyja("frame");
      }

      if (spresea.spr_u253F__u2517_/* $VF was: spr┿┗ */() != this) {
         throw new sprawja("frame", sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016A'\t$[#D'\t&F'ZbG-]bK'E-G%\t6Fb]*LbJ7[0L,]b}\u000bo\u0004\t+D#N'\u0007"));
      }

      if (this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */() == spresea) {
         throw new spreica(
            sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "|\u001dN\u0012a\u0019I\u0013M1P\u0017M\u0004\\\u001dG\u001a\u0012T}\u001aI\u0016D\u0011\b\u0000GTZ\u0011E\u001b^\u0011\b\u0017]\u0006Z\u0011F\u0000\b\u0012Z\u0015E\u0011"
            )
         );
      }

      if (this.spr_u201D_.size() > 1) {
         this.spr_u201D_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(spresea);
      } else {
         throw new spreica(sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("}+O$`/H%L\u0007Q!L2]+F,\u0013b|,H E'\t6Fb['D-_'\t.H1]bO0H/L"));
      }
   }

   @Override
   public void spr_u2031__u00A7__uFEFF__u2014_/* $VF was: spr‱§﻿— */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((spresea)iterator.next()).dispose();
      }

      this.spr_u201D_.clear();
      this.spr_u203C_ = null;
      super.spr_u2031__u00A7__uFEFF__u2014_/* $VF was: spr‱§﻿— */();
   }

   @Override
   public final void spr_u2546__u2122__uFEFF__u2014_/* $VF was: spr╆™﻿— */() {
      spresea[] aspresea = this.spr_u2588__u2593_/* $VF was: spr█▓ */();

      int i;
      for (int j = i = 0; j < aspresea.length; j = i) {
         aspresea[i++].spr_u2546__u2122__uFEFF__u2014_/* $VF was: spr╆™﻿— */();
      }
   }

   @Override
   public double spr_u2026__u2513_/* $VF was: spr…┓ */() {
      return this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u2594__u00A9__uFEFF__u2014_/* $VF was: spr▔©﻿— */() == null
         ? super.spr_u2026__u2513_/* $VF was: spr…┓ */()
         : this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u2594__u00A9__uFEFF__u2014_/* $VF was: spr▔©﻿— */().spr_u2540_/* $VF was: spr╀ */();
   }

   public spripea(spresea[] aspresea) {
      if (aspresea == null) {
         throw new sprkyja(sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0006I\u0019M\u0007"));
      }

      if (aspresea.length > 0) {
         this.spr_u252D__u00B6__uFEFF__u2014_/* $VF was: spr┭¶﻿— */(aspresea);
         this.spr_u00AE__u00B6__uFEFF__u2014_/* $VF was: spr®¶﻿— */(aspresea[0]);
         this.spr_u2031_ = this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u25CF__u00A9__uFEFF__u2014_/* $VF was: spr●©﻿— */();
      }

      this.spr_uFE3B__u00A7__uFEFF__u2014_/* $VF was: spr︻§﻿— */(new sprzwea(this));
   }

   public void spr_u250D__u00A7__uFEFF__u2014_/* $VF was: spr┍§﻿— */(spripea spripea) {
      int i = spripea.spr_u201D_.size();

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         spresea spreseax;
         if ((spreseax = spripea.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j)) != null) {
            spresea spreseax__local204_21 = spresea.spr_u251F__u00B6__uFEFF__u2014_/* $VF was: spr┟¶﻿— */(spreseax);
            this.spr_u254B__u00A7__uFEFF__u2014_/* $VF was: spr╋§﻿— */(spreseax__local204_21);
         }
      }
   }

   public void spr_u2510__u00A7__uFEFF__u2014_/* $VF was: spr┐§﻿— */(sprsffa sprsffa) {
      this.spr_u203C_.spr_u2510__u00A7__uFEFF__u2014_/* $VF was: spr┐§﻿— */(sprsffa);
   }

   @Override
   public void spr_u251A__u2122__uFEFF__u2014_/* $VF was: spr┚™﻿— */(sprfhfa sprfhfa) {
      int i;
      for (int j = i = 0; j < this.spr_u201D_.size(); j = i) {
         Object object = this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         i++;
         ((spresea)object).spr_u251A__u2122__uFEFF__u2014_/* $VF was: spr┚™﻿— */(sprfhfa);
      }
   }

   public void spr_u2042__u00AE__uFEFF__u2014_/* $VF was: spr⁂®﻿— */(int i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u2031_ = i;
   }

   @Override
   public void spr_u258E__u2122__uFEFF__u2014_/* $VF was: spr▎™﻿— */(double d0) {
      if (this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u2594__u00A9__uFEFF__u2014_/* $VF was: spr▔©﻿— */() == null) {
         this.spr_u322C__u20DD__u251B_/* $VF was: spr㈬⃝┛ */(super.spr_u2026__u2513_/* $VF was: spr…┓ */(), d0);
      } else {
         this.spr_u322C__u20DD__u251B_/* $VF was: spr㈬⃝┛ */(
            this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u2594__u00A9__uFEFF__u2014_/* $VF was: spr▔©﻿— */().spr_u2540_/* $VF was: spr╀ */(), d0
         );
      }
   }

   public void spr_u254B__u00A7__uFEFF__u2014_/* $VF was: spr╋§﻿— */(spresea spresea) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (spresea.spr_u253F__u2517_/* $VF was: spr┿┗ */() != null && spresea.spr_u253F__u2517_/* $VF was: spr┿┗ */() != this) {
         throw new spreica(sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016@$O\u000bD#N'l:J'Y6@-Gx\t\u0004[#D'\t L.F,N1\t6FbF6A'[b@/H%L"));
      }

      spresea.spr_u232D__u00A7__uFEFF__u2014_/* $VF was: spr⌭§﻿— */(this);
      this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spresea);
   }

   public spresea spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (this.spr_u203C_ == null) {
         throw new spreica(
            sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "|\u001dN\u0012a\u0019I\u0013M1P\u0017M\u0004\\\u001dG\u001a\u0012T|\u001cM\u0006MTA\u0007\b\u001aGTI\u0017\\\u001d^\u0011\b\u0012Z\u0015E\u0011\b\u0007M\u0018M\u0017\\\u0011LZ"
            )
         );
      } else {
         return this.spr_u203C_;
      }
   }

   public spresea spr_u257B__u00A7__uFEFF__u2014_/* $VF was: spr╻§﻿— */(int i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (i >= 0 && i < this.spr_u201D_.size()) {
         spresea spresea = this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         if (this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */() == spresea) {
            throw new spreica(sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016@$O\u000bD#N'l:J'Y6@-Gx\t\u0017G#K.Lb]-\t0L/F4LbJ7[0L,]bO0H/L"));
         } else if (this.spr_u201D_.size() > 1) {
            this.spr_u201D_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
            return spresea;
         } else {
            throw new spreica(
               sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  " A\u0012N=E\u0015O\u0011m\fK\u0011X\u0000A\u001bFN\b!F\u0015J\u0018MT\\\u001b\b\u0006M\u0019G\u0002MTD\u0015[\u0000\b\u0012Z\u0015E\u0011"
               )
            );
         }
      } else {
         throw new sprquha(sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("}+O$`/H%L\u0007Q!L2]+F,\u0013b`,_#E+Mb@,M'Q"));
      }
   }

   public sprsffa spr_u2018__u00AE__uFEFF__u2014_/* $VF was: spr‘®﻿— */() {
      return this.spr_u203C_.spr_u2018__u00AE__uFEFF__u2014_/* $VF was: spr‘®﻿— */();
   }

   @Override
   public final boolean spr_u2013__u2122__uFEFF__u2014_/* $VF was: spr–™﻿— */() {
      spresea[] aspresea = this.spr_u2588__u2593_/* $VF was: spr█▓ */();
      boolean flag = true;

      int i;
      for (int j = i = 0; j < aspresea.length; j = ++i) {
         if (!(flag = aspresea[i].spr_u2013__u2122__uFEFF__u2014_/* $VF was: spr–™﻿— */())) {
            return flag;
         }
      }

      return flag;
   }

   public void spr_u222D__u00B6__uFEFF__u2014_/* $VF was: spr∭¶﻿— */(int i, spresea spresea) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (spresea == null) {
         throw new sprkyja(sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(" A\u0012N=E\u0015O\u0011m\fK\u0011X\u0000A\u001bFN\b2Z\u0015E\u0011\b=[Tf!d8"));
      }

      if (spresea.spr_u253F__u2517_/* $VF was: spr┿┗ */() != this && spresea.spr_u253F__u2517_/* $VF was: spr┿┗ */() != null) {
         throw new sprquha(sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016@$O\u000bD#N'l:J'Y6@-Gx\t\u0004[#D'\t L.F,N1\t6FbF6A'[b@/H%L"));
      }

      if (this.spr_u201D_.size() > i && i >= 0) {
         this.spr_u201D_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, spresea);
      } else {
         throw new sprquha(
            sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "|\u001dN\u0012a\u0019I\u0013M1P\u0017M\u0004\\\u001dG\u001a\u0012Ta\u001a^\u0015D\u001dLTA\u001aL\u0011PTG\u0006\b2Z\u0015E\u0011\b\u001d[TF\u0001D\u0018"
            )
         );
      }
   }

   public void spr_u252D__u00B6__uFEFF__u2014_/* $VF was: spr┭¶﻿— */(spresea[] aspresea) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (aspresea == null) {
         throw new sprkyja(sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016@$O\u000bD#N'l:J'Y6@-Gx\t\u0004[#D'ZbY#[#D']'[b@1\t,\\.E"));
      }

      int i;
      for (int i1 = i = 0; i1 < aspresea.length; i1 = ++i) {
         if (aspresea[i] == null) {
            throw new sprkyja(
               sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  " A\u0012N=E\u0015O\u0011m\fK\u0011X\u0000A\u001bFN\b2Z\u0015E\u0011\b\u001d[TF\u0001D\u0018\b\u001bZTF\u001b\\T|\u001dN\u0012n\u0006I\u0019MT\\\rX\u0011"
               )
            );
         }

         if (aspresea[i].spr_u253F__u2517_/* $VF was: spr┿┗ */() != this && aspresea[i].spr_u253F__u2517_/* $VF was: spr┿┗ */() != null) {
            throw new sprquha(sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016@$O\u000bD#N'l:J'Y6@-Gx\t\u0004[#D'\t L.F,N1\t6FbF6A'[b@/H%L"));
         }
      }

      spresea[] aspresea1 = aspresea;
      int j = aspresea.length;

      int k;
      for (int l = k = 0; l < j; l = k) {
         aspresea1[k++].spr_u232D__u00A7__uFEFF__u2014_/* $VF was: spr⌭§﻿— */(this);
      }

      this.spr_u201D_.spr_u2500__u2584_/* $VF was: spr─▄ */(sprvvja.spr_u3020__u2449__uFEFF__u2014_/* $VF was: spr〠⑉﻿— */(aspresea));
   }

   public void spr_u2503__u00B6__uFEFF__u2014_/* $VF was: spr┃¶﻿— */(int i, int j, int k) {
      double d0 = spresca.spr_u224B__u2157_/* $VF was: spr≋⅗ */(i, 9) / this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      double d1 = spresca.spr_u224B__u2157_/* $VF was: spr≋⅗ */(j, 9) / this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         spresea spresea = (spresea)iterator.next();
         int l = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(d0 * spresea.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 0.5, 14);
         int i1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(d1 * spresea.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 0.5, 14);
         iterator1 = iterator;
         spresea.spr_u2046__u2122__uFEFF__u2014_/* $VF was: spr⁆™﻿— */(l, i1, k);
      }
   }

   @Override
   public sprfhfa spr_u233C__u2122__uFEFF__u2014_/* $VF was: spr⌼™﻿— */() {
      return this.spr_u203C_.spr_u233C__u2122__uFEFF__u2014_/* $VF was: spr⌼™﻿— */();
   }

   public void spr_u224B__u00B6__uFEFF__u2014_/* $VF was: spr≋¶﻿— */(int i, int j) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         spresea spresea = (spresea)iterator.next();
      }
   }

   @Override
   public void spr_u257C__u00A7__uFEFF__u2014_/* $VF was: spr╼§﻿— */(double d0) {
      if (this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u232B__u00AE__uFEFF__u2014_/* $VF was: spr⌫®﻿— */() == null) {
         this.spr_u322C__u20DD__u251B_/* $VF was: spr㈬⃝┛ */(d0, super.spr_u2544__u250F_/* $VF was: spr╄┏ */());
      } else {
         this.spr_u322C__u20DD__u251B_/* $VF was: spr㈬⃝┛ */(
            d0, this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u232B__u00AE__uFEFF__u2014_/* $VF was: spr⌫®﻿— */().spr_u2540_/* $VF was: spr╀ */()
         );
      }
   }

   @Override
   public double spr_u2544__u250F_/* $VF was: spr╄┏ */() {
      return this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u232B__u00AE__uFEFF__u2014_/* $VF was: spr⌫®﻿— */() == null
         ? super.spr_u2544__u250F_/* $VF was: spr╄┏ */()
         : this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u232B__u00AE__uFEFF__u2014_/* $VF was: spr⌫®﻿— */().spr_u2540_/* $VF was: spr╀ */();
   }

   public void spr_u2506__u00B6__uFEFF__u2014_/* $VF was: spr┆¶﻿— */(int i) {
      spresea[] aspresea;
      int j = (aspresea = this.spr_u2588__u2593_/* $VF was: spr█▓ */()).length;

      int k;
      for (int l = k = 0; l < j; l = k) {
         aspresea[k++].spr_u25A4__u00AE__uFEFF__u2014_/* $VF was: spr▤®﻿— */(i);
      }
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u2532__u00A7__uFEFF__u2014_/* $VF was: spr┲§﻿— */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   @Override
   public void spr_u2026__u00B6__uFEFF__u2014_/* $VF was: spr…¶﻿— */(int i, int j, int k, int l) {
      int j1 = 0;
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();

      for (int i1 = 0; j1 < this.spr_u201D_.size(); j1 = ++i1) {
         try {
            this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i1).spr_u2026__u00B6__uFEFF__u2014_/* $VF was: spr…¶﻿— */(i, j, k, l);
         } catch (RuntimeException runtimeexception) {
            String[] astring = new String[2];
            boolean flag = true;
            astring[0] = sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=E\u0015O\u0011m\fK\u0011X\u0000A\u001bFN\b7I\u001a\u000f\u0000\b\u0017Z\u001bXTA\u0019I\u0013MZ\b2Z\u0015E\u0011\b\u001dF\u0010M\f\u0012T"
            );
            astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(i1);
            throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring), runtimeexception);
         }
      }
   }

   @Override
   public void spr_u250B__u2122__uFEFF__u2014_(com.spire.presentation.packages.spreen arg0) {
      ((com.spire.presentation.packages.spripea)(this)).spr_u2529__u2122__uFEFF__u2014_();
      int recoveredValue0 = this.spr_u2031_;
      com.spire.presentation.packages.sprbsea recoveredValue1 = com.spire.presentation.packages.sprmuea.spr_u203B__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (int)(recoveredValue0));
      this.spr_u258F__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprbsea)(recoveredValue1));
      return;
   }

   public void spr_u00AE__u00B6__uFEFF__u2014_/* $VF was: spr®¶﻿— */(spresea spresea) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (spresea != null && spresea.spr_u253F__u2517_/* $VF was: spr┿┗ */() != this) {
         throw new spreica(
            sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016@$O\u000bD#N'l:J'Y6@-Gx\t\u0016A'\t#J6@4LbO0H/LbJ#G,F6\t LbZ']bH1\t+]bK'E-G%Zb]-\t#G-]*L0\t+D#N'\u0007")
         );
      }

      this.spr_u203C_ = spresea;
   }

   public static spresea spr_u253A__u00A7__uFEFF__u2014_(spripea arg0) {
      return arg0.spr_u203C_;
   }

   public static void spr_u2042__u00B6__uFEFF__u2014_(com.spire.presentation.packages.spripea arg0) {
      ((com.spire.presentation.packages.spripea)(arg0)).spr_u2529__u2122__uFEFF__u2014_();
      return;
   }

   public static void spr_u2591__u00A7__uFEFF__u2014_(com.spire.presentation.packages.spripea arg0) {
      ((com.spire.presentation.packages.spripea)(arg0)).spr_u2529__u2122__uFEFF__u2014_();
      return;
   }

   private void spr_u258F__u00A7__uFEFF__u2014_(com.spire.presentation.packages.sprbsea arg0) {
      ((com.spire.presentation.packages.spripea)(this)).spr_u2529__u2122__uFEFF__u2014_();
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprbsea)(arg0)).spr_u25D1__u250D_();
      long recoveredValue1 = ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u2509__u2502_((long)(0L), (int)(0));
      com.spire.presentation.packages.spreqea.spr_u2154__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprbsea)(arg0));
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(recoveredValue2);
      looprecoveredValue5: while (true) {
         com.spire.presentation.packages.sprvrx recoveredValue6 = ((com.spire.presentation.packages.spripea)(this)).spr_u201D_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(recoveredValue6)).size();
         if (recoveredValue4 >= recoveredValue7) {
            return;
         } else {
            com.spire.presentation.packages.sprvrx recoveredValue8 = ((com.spire.presentation.packages.spripea)(this)).spr_u201D_;
            java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprvrx)(recoveredValue8)).spr_u232C__u00A9_((int)(recoveredValue3));
            com.spire.presentation.packages.spresea recoveredValue10 = (com.spire.presentation.packages.spresea)(recoveredValue9);
            com.spire.presentation.packages.spresea recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprvrx recoveredValue12 = ((com.spire.presentation.packages.spripea)(this)).spr_u201D_;
            int recoveredValue13 = ((com.spire.presentation.packages.sprvrx)(recoveredValue12)).size();
            int recoveredValue14 = (recoveredValue13 - 1);
            if (recoveredValue3 != recoveredValue14) {
               com.spire.presentation.packages.sprxhea recoveredValue15 = ((com.spire.presentation.packages.spresea)(recoveredValue11)).spr_u25CF__u00A7__uFEFF__u2014_();
               int recoveredValue16 = recoveredValue3 + (1);
               com.spire.presentation.packages.sprsffa recoveredValue17 = ((com.spire.presentation.packages.spresea)(recoveredValue11)).spr_u2018__u00AE__uFEFF__u2014_();
               com.spire.presentation.packages.spresea.spr_u2547__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprtqea)(recoveredValue10), (com.spire.presentation.packages.sprbsea)(arg0), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprxhea)(recoveredValue15), (com.spire.presentation.packages.sprsffa)(recoveredValue17));
               int recoveredValue18 = (int)(recoveredValue16);
               int recoveredValue19 = (int)(recoveredValue16);
               recoveredValue3 = recoveredValue18;
               recoveredValue4 = recoveredValue19;
               continue looprecoveredValue5;
            } else {
               com.spire.presentation.packages.sprxhea recoveredValue20 = ((com.spire.presentation.packages.spresea)(recoveredValue11)).spr_u25CF__u00A7__uFEFF__u2014_();
               int recoveredValue21 = recoveredValue3 + (1);
               com.spire.presentation.packages.sprsffa recoveredValue22 = ((com.spire.presentation.packages.spresea)(recoveredValue11)).spr_u2018__u00AE__uFEFF__u2014_();
               com.spire.presentation.packages.spresea.spr_u2547__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprtqea)(recoveredValue10), (com.spire.presentation.packages.sprbsea)(arg0), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprxhea)(recoveredValue20), (com.spire.presentation.packages.sprsffa)(recoveredValue22));
               int recoveredValue23 = (int)(recoveredValue21);
               int recoveredValue24 = (int)(recoveredValue21);
               recoveredValue3 = recoveredValue23;
               recoveredValue4 = recoveredValue24;
               continue looprecoveredValue5;
            }
         }
      }
   }
}
