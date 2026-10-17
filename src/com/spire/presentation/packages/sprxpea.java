package com.spire.presentation.packages;

public abstract class sprxpea implements Comparable {
   private int spr_u2031_;

   public boolean spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */() {
      return spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2031_, 8) > 32768;
   }

   public abstract void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object);

   public abstract sprxpea spr_uFE3C__u2018_/* $VF was: spr︼‘ */();

   public void spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea sprxpea) {
      sprxpea.spr_u2031_ = this.spr_u2031_;
   }

   public void spr_u2588__u2122__uFEFF__u2014_/* $VF was: spr█™﻿— */(sprbsea sprbsea, long i) {
      if (sprbsea == null) {
         throw new sprkyja(sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t1\u00191>$\u001f5\f="));
      }

      try {
         sprbsea.spr_u250D__u250D_/* $VF was: spr┍┍ */(this.spr_u2031_);
         sprbsea.spr_u250D__u250D_/* $VF was: spr┍┍ */(this.spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */());
         sprbsea.spr_u2553__u2122__uFEFF__u2014_/* $VF was: spr╓™﻿— */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */());
         this.spr_u224B__u2122__uFEFF__u2014_/* $VF was: spr≋™﻿— */(sprbsea, i);
      } catch (RuntimeException runtimeexception) {
         String[] astring = new String[4];
         boolean flag = true;
         astring[0] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("?[\u000bW\u0006PJA\u0005\u0015=G\u0003A\u000f\u0015\u001cT\u0006@\u000fFJS\u0005GJ");
         astring[1] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprnoea.class, this.spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */());
         astring[2] = sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("p 5\u001e#\f7\bpWp");
         astring[3] = runtimeexception.getMessage();
         throw new sprrgfa(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }
   }

   public abstract long spr_u2593__u00AC_/* $VF was: spr▓¬ */();

   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2031_;
   }

   public abstract long spr_u2023__u00A7__uFEFF__u2014_/* $VF was: spr‣§﻿— */(sprbsea sprbsea);

   public abstract long spr_u2557__u2514_/* $VF was: spr╗└ */();

   public sprxpea(int i) {
      this.spr_u2031_ = i;
   }

   public static sprxpea spr_u3181__u00AE__uFEFF__u2014_/* $VF was: sprㆁ®﻿— */(sprbsea sprbsea) {
      if (sprbsea == null) {
         throw new sprkyja(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u000bA\u000bf\u001eG\u000fT\u0007"));
      }

      sprbsea sprbseax = sprbsea;
      int i = 0;

      try {
         i = sprbseax.spr_u224B__u00A7__uFEFF__u2014_/* $VF was: spr≋§﻿— */();
         int j = sprbseax.spr_u224B__u00A7__uFEFF__u2014_/* $VF was: spr≋§﻿— */();
         long k = sprbseax.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */();
         sprxpea sprxpea;
         if ((sprxpea = sprcwea.spr_u2327__u2122__uFEFF__u2014_/* $VF was: spr⌧™﻿— */(j, i)) == null) {
            long l = sprbseax.spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */();
            sprxpea = new sprgyea(sprbsea, j, i, k, l);
         }

         sprxpea.spr_u2031_ = i;
         if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprxpea, sprgyea.class)) {
            sprxpea.spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea, k);
         }

         return sprxpea;
      } catch (RuntimeException runtimeexception) {
         String[] astring = new String[4];
         boolean flag = true;
         astring[0] = sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("8>\f2\u00015M$\u0002p\u001f5\f4M&\f<\u00185\u001ep\u000b?\u001fp");
         astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i, 8));
         astring[2] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u001eT\r\u001bJx\u000fF\u0019T\rPJ\u000fJ");
         astring[3] = runtimeexception.getMessage();
         throw new sprfifa(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }
   }

   public long spr_u2121__u00AE__uFEFF__u2014_/* $VF was: spr℡®﻿— */() {
      return sprmofa.spr_u2590__u201C__uFEFF__u2014_/* $VF was: spr▐“﻿— */(this.spr_u2557__u2514_/* $VF was: spr╗└ */());
   }

   public sprxpea spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprxpea sprxpea;
      this.spr_u2449__u2122__uFEFF__u2014_/* $VF was: spr⑉™﻿— */(sprxpea = this.spr_uFE3C__u2018_/* $VF was: spr︼‘ */());
      return sprxpea;
   }

   public abstract Object spr_u2540_/* $VF was: spr╀ */();

   public abstract void spr_u224B__u2122__uFEFF__u2014_/* $VF was: spr≋™﻿— */(sprbsea sprbsea, long i);

   public abstract void spr_u253B__u2122__uFEFF__u2014_/* $VF was: spr┻™﻿— */(sprbsea sprbsea, long i);

   public boolean spr_u2046__u2026_/* $VF was: spr⁆… */() {
      return spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(), 10) > 0L;
   }

   @Override
   public String toString() {
      String s = null;
      Object object;
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object = this.spr_u2540_/* $VF was: spr╀ */(), sprvvja.class)) {
         sprghha sprghha = new sprghha();
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('{');
         sprvvja sprvvja = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprvvja.class);

         int i;
         for (int j = i = 0; j < sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */(); j = ++i) {
            if (i < sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - 1) {
               String s1 = sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("+]-Ap");
               Object[] aobject = new Object[1];
               boolean flag1 = true;
               aobject[0] = sprvvja.spr_u2557__u2018_/* $VF was: spr╗‘ */(i);
               sprghha.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s1, aobject);
            } else {
               sprghha.spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(sprvvja.spr_u2557__u2018_/* $VF was: spr╗‘ */(i));
               sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('}');
            }
         }

         s = sprghha.toString();
      } else if (this.spr_u2540_/* $VF was: spr╀ */() != null) {
         s = this.spr_u2540_/* $VF was: spr╀ */().toString();
      }

      String[] astring = new String[8];
      boolean flag = true;
      astring[0] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */(">T\r\u000fJ");
      astring[1] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqnea.class, this.spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */());
      astring[2] = sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("p9)\u001d5Wp");
      astring[3] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprnoea.class, this.spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */());
      astring[4] = sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015)Z\u001f[\u001e\u000fJ");
      astring[5] = sprhjha.spr_u2583__u2515_/* $VF was: spr▃┕ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */());
      astring[6] = sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0006\f<\u00185Wp");
      astring[7] = s;
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public int spr_u21AE__u00A7__uFEFF__u2014_/* $VF was: spr↮§﻿— */() {
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_, 8);
   }

   public abstract int spr_u2502__u2122__uFEFF__u2014_/* $VF was: spr│™﻿— */();

   @Override
   public int compareTo(Object object) {
      if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, sprxpea.class)) {
         throw new sprkcfa(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("/M\u001aP\tA\u000fQJa\u0003S\fq\u000bA\u000ba\u0013E\u000f\u0015\u001eL\u001aPD"));
      }

      sprxpea sprxpea = (sprxpea)object;
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_, 8) - spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprxpea.spr_u2031_, 8);
   }
}
