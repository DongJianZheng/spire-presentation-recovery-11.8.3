package com.spire.presentation.packages;

public abstract class sprlnga implements sprxt {
   private sprghha spr_u203C_;
   private sprgwga spr_u201D_;
   private sprcbha spr_u2031_;

   public static sprlnga spr_u252E__u2030__uFEFF__u2014_/* $VF was: spr┮‰﻿— */(spreen spreen, sprcbha sprcbha, sprscha sprscha) {
      sprcbha = spr_u2550__u2030__uFEFF__u2014_/* $VF was: spr═‰﻿— */(sprcbha);
      if (sprscha == null) {
         sprscha = spr_u257B__u2030__uFEFF__u2014_/* $VF was: spr╻‰﻿— */(sprcbha, sprraia.spr_u201D_);
      }

      return spr_u322C__u20DD__u2030__uFEFF__u2014_/* $VF was: spr㈬⃝‰﻿— */(new sprniga(spreen, spr_uFE3C__u2030__uFEFF__u2014_/* $VF was: spr︼‰﻿— */(sprcbha), sprscha), sprcbha);
   }

   public static sprlnga spr_u2546__u2030__uFEFF__u2014_/* $VF was: spr╆‰﻿— */(spreen spreen) {
      return spr_u232D__u2030__uFEFF__u2014_/* $VF was: spr⌭‰﻿— */(spreen, null);
   }

   public abstract String spr_u222E__u253B_/* $VF was: spr∮┻ */();

   public boolean spr_u232C__u2030__uFEFF__u2014_/* $VF was: spr⌬‰﻿— */() {
      return false;
   }

   public boolean spr_u322C__u20DD__u203C__uFEFF__u2014_/* $VF was: spr㈬⃝‼﻿— */(String s) {
      while (this.spr_u00A7_/* $VF was: spr§ */()) {
         if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            return true;
         }
      }

      return false;
   }

   public String spr_u2447__u2030__uFEFF__u2014_/* $VF was: spr⑇‰﻿— */() {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1 || this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15) {
         return sprraia.spr_u201D_;
      }

      if (this.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         this.spr_u00A7_/* $VF was: spr§ */();
         return sprraia.spr_u201D_;
      }

      sprvgja sprvgjax = new sprvgja();
      sprgmga sprgmga = new sprgmga(sprvgjax);
      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
         int i = this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
         this.spr_u00A7_/* $VF was: spr§ */();

         for (int j = i; j < this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */(); j = i) {
            if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1) {
               throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(
                  sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("%^\u0015H\u0000U\u0013D\u0015TPU\u001eTP_\u0016\u0010\u0004X\u0015\u0010(}<\u0010\u0002U\u0011T\u0015B^")
               );
            }

            sprgmga.spr_u2593__u25A8_/* $VF was: spr▓▨ */(this, false);
         }

         this.spr_u00A7_/* $VF was: spr§ */();
         sprvgjax = sprvgjax;
      } else {
         sprgmga.spr_u2593__u25A8_/* $VF was: spr▓▨ */(this, false);
         sprvgjax = sprvgjax;
      }

      return sprvgjax.toString();
   }

   public int spr_u25A5__u203C__uFEFF__u2014_/* $VF was: spr▥‼﻿— */(char[] achar, int i, int j) {
      if (!this.spr_u2540__u2030__uFEFF__u2014_/* $VF was: spr╀‰﻿— */()) {
         throw new sprmmia();
      }

      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprgwga(this);
      }

      return this.spr_u201D_.spr_u25A5__u203C__uFEFF__u2014_/* $VF was: spr▥‼﻿— */(achar, i, j);
   }

   public abstract spruiha spr_u3027__u252E_/* $VF was: spr〧┮ */();

   public boolean spr_u2590__u2030__uFEFF__u2014_/* $VF was: spr▐‰﻿— */() {
      return this.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */() == 1;
   }

   public double spr_u2587__u2030__uFEFF__u2014_/* $VF was: spr▇‰﻿— */() {
      try {
         return sprrwga.spr_u2120__u21A1__uFEFF__u2014_/* $VF was: spr℠↡﻿— */(this.spr_u222D__u2031__uFEFF__u2014_/* $VF was: spr∭‱﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public abstract boolean spr_u00A7_/* $VF was: spr§ */();

   public double spr_u00AE__u2030__uFEFF__u2014_/* $VF was: spr®‰﻿— */() {
      try {
         return sprrwga.spr_u2120__u21A1__uFEFF__u2014_/* $VF was: spr℠↡﻿— */(this.spr_u253E__u2030__uFEFF__u2014_/* $VF was: spr┾‰﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$I\u0000U\u0014\u0010\u0006Q\u001cE\u0015\u0010\u0019CPY\u001eF\u0011\\\u0019T^"), sprrpha
         );
      }
   }

   public abstract boolean spr_u2120__u2502_/* $VF was: spr℠│ */();

   public abstract void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();

   public static sprlnga spr_u2013__u2031__uFEFF__u2014_/* $VF was: spr–‱﻿— */(spriez spriez) {
      return spr_u2542__u203C__uFEFF__u2014_/* $VF was: spr╂‼﻿— */(spriez, null);
   }

   public abstract boolean spr_u2589__u2542_/* $VF was: spr▉╂ */();

   public String spr_u2243__u253B_/* $VF was: spr≃┻ */(String s) {
      return this.spr_u251B__u253B_/* $VF was: spr┛┻ */(s);
   }

   public abstract int spr_u2539__u2030__uFEFF__u2014_/* $VF was: spr┹‰﻿— */();

   public void spr_u203C__u2031__uFEFF__u2014_/* $VF was: spr‼‱﻿— */(sprdqa sprdqa) {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprgwga(this);
      }

      this.spr_u201D_.spr_u2527__uFE3B__uFEFF__u2014_/* $VF was: spr┧︻﻿— */(sprdqa);
   }

   public int spr_u2103__u2030__uFEFF__u2014_/* $VF was: spr℃‰﻿— */(byte[] abyte, int i, int j) {
      this.spr_u322F__u20E0__u203C__uFEFF__u2014_/* $VF was: spr㈯⃠‼﻿— */();
      return this.spr_u201D_.spr_u2103__u2030__uFEFF__u2014_/* $VF was: spr℃‰﻿— */(abyte, i, j);
   }

   public static sprlnga spr_u215F__u203C__uFEFF__u2014_/* $VF was: spr⅟‼﻿— */(String s, sprcbha sprcbha) {
      return spr_u2585__u203C__uFEFF__u2014_/* $VF was: spr▅‼﻿— */(s, sprcbha, null);
   }

   public abstract boolean spr_u21A1__u2030__uFEFF__u2014_/* $VF was: spr↡‰﻿— */();

   public String spr_u222D__u2031__uFEFF__u2014_/* $VF was: spr∭‱﻿— */() {
      boolean flag = this.spr_u2589__u2542_/* $VF was: spr▉╂ */();
      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
         String s1 = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u001bL\u001d[@\u0015\u0013\\\u0001\u0012@\u0019\f\u0019\r\u0019\u000e\b@\u0012\u000f\u0018\u0005R");
         Object[] aobject = new Object[1];
         boolean flag1 = true;
         aobject[0] = this.spr_u2586__u2122_/* $VF was: spr▆™ */();
         throw new spreica(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
      }

      this.spr_u203B__u2030__uFEFF__u2014_/* $VF was: spr※‰﻿— */();
      if (flag) {
         return sprraia.spr_u201D_;
      }

      String s = this.spr_u2122__u2030__uFEFF__u2014_/* $VF was: spr™‰﻿— */(false);
      this.spr_u3028__u203B__uFEFF__u2014_/* $VF was: spr〨※﻿— */();
      return s;
   }

   public boolean spr_u222D__u2030__uFEFF__u2014_/* $VF was: spr∭‰﻿— */(String s, String s1) {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1) {
         return false;
      }

      sprlnga sprlnga = this;
      int i = this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
      this.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();

      while (!sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() && i <= this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()) {
         if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u25A7__u253B_/* $VF was: spr▧┻ */())
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s1, this.spr_u25A0__u250E_/* $VF was: spr■┎ */())) {
            return true;
         }

         sprlnga = this;
         this.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
      }

      return false;
   }

   public static sprlnga spr_u203B__u2031__uFEFF__u2014_/* $VF was: spr※‱﻿— */(spriez spriez, sprcbha sprcbha, sprscha sprscha) {
      sprcbha = spr_u2550__u2030__uFEFF__u2014_/* $VF was: spr═‰﻿— */(sprcbha);
      if (sprscha == null) {
         sprscha = spr_u257B__u2030__uFEFF__u2014_/* $VF was: spr╻‰﻿— */(sprcbha, sprraia.spr_u201D_);
      }

      return spr_u322C__u20DD__u2030__uFEFF__u2014_/* $VF was: spr㈬⃝‰﻿— */(new sprniga(sprscha.spr_u222E__u253B_/* $VF was: spr∮┻ */(), spriez, spr_uFE3C__u2030__uFEFF__u2014_/* $VF was: spr︼‰﻿— */(sprcbha), sprscha), sprcbha);
   }

   public abstract String spr_u25A7__u253B_/* $VF was: spr▧┻ */();

   public String spr_u21C7__u2031__uFEFF__u2014_/* $VF was: spr⇇‱﻿— */(String s, String s1) {
      boolean flag = this.spr_u2589__u2542_/* $VF was: spr▉╂ */();
      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
         String s3 = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("WK@MW\u0010\u0019CPQ\u001e\u0010\u0015\\\u0015]\u0015^\u0004\u0010\u001e_\u0014U^");
         Object[] aobject = new Object[1];
         boolean flag1 = true;
         aobject[0] = this.spr_u2586__u2122_/* $VF was: spr▆™ */();
         throw new spreica(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject));
      }

      this.spr_u25A4__u2030__uFEFF__u2014_/* $VF was: spr▤‰﻿— */(s, s1);
      if (flag) {
         return sprraia.spr_u201D_;
      }

      String s2 = this.spr_u2122__u2030__uFEFF__u2014_/* $VF was: spr™‰﻿— */(false);
      this.spr_u3028__u203B__uFEFF__u2014_/* $VF was: spr〨※﻿— */();
      return s2;
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 4) {
         this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public static sprlnga spr_u232D__u2030__uFEFF__u2014_/* $VF was: spr⌭‰﻿— */(spreen spreen, sprcbha sprcbha) {
      return spr_u2030__u2031__uFEFF__u2014_/* $VF was: spr‰‱﻿— */(spreen, sprcbha, sprraia.spr_u201D_);
   }

   public boolean spr_u258A__u2030__uFEFF__u2014_/* $VF was: spr▊‰﻿— */(String s) {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() == 0) {
         this.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */();
         if (this.spr_uFEFF__u2014__u203C__uFEFF__u2014_/* $VF was: spr﻿—‼﻿— */(s)) {
            return true;
         }
      }

      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1 && !this.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
         this.spr_u00A7_/* $VF was: spr§ */();

         for (int j = i; j < this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */(); j = i) {
            if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               return true;
            }

            this.spr_u00A7_/* $VF was: spr§ */();
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean spr_u2593__u2030__uFEFF__u2014_/* $VF was: spr▓‰﻿— */() {
      try {
         return sprrwga.spr_u2534__u21A1__uFEFF__u2014_/* $VF was: spr┴↡﻿— */(this.spr_u222D__u2031__uFEFF__u2014_/* $VF was: spr∭‱﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public sprgtja spr_u00A9__u2031__uFEFF__u2014_/* $VF was: spr©‱﻿— */(String s, String s1) {
      try {
         return sprrwga.spr_u2525__u21A1__uFEFF__u2014_/* $VF was: spr┥↡﻿— */(this.spr_u21C7__u2031__uFEFF__u2014_/* $VF was: spr⇇‱﻿— */(s, s1));
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$I\u0000U\u0014\u0010\u0006Q\u001cE\u0015\u0010\u0019CPY\u001eF\u0011\\\u0019T^"), sprrpha
         );
      }
   }

   public char spr_u224B__u2031__uFEFF__u2014_/* $VF was: spr≋‱﻿— */() {
      return '"';
   }

   public double spr_u250A__u2030__uFEFF__u2014_/* $VF was: spr┊‰﻿— */(String s, String s1) {
      try {
         return sprrwga.spr_u2120__u21A1__uFEFF__u2014_/* $VF was: spr℠↡﻿— */(this.spr_u21C7__u2031__uFEFF__u2014_/* $VF was: spr⇇‱﻿— */(s, s1));
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public String spr_u2546__u2542_/* $VF was: spr╆╂ */() {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() == 1 && this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15) {
         switch (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
            case 1:
            case 2:
               sprvgja sprvgja = new sprvgja();
               new sprgmga(sprvgja).spr_u2593__u25A8_/* $VF was: spr▓▨ */(this, false);
               return sprvgja.toString();
            default:
               this.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
               return sprraia.spr_u201D_;
         }
      } else {
         return sprraia.spr_u201D_;
      }
   }

   public abstract boolean spr_u252D__u2542_/* $VF was: spr┭╂ */();

   public sprlnga spr_u2547__u2030__uFEFF__u2014_/* $VF was: spr╇‰﻿— */() {
      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
         String s = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ".\u0005\u001d\u0004/\u0015\u001e\u0014\u000e\u0005\u0019HU@\u001f\u0001\u0012@\u001e\u0005\\\t\u0012\u0016\u0013\u000b\u0019\u0004\\\u000f\u0012\f\u0005@\u000b\b\u0019\u000e\\\u0014\u0014\u0005\\\u0012\u0019\u0001\u0018\u0005\u000e@\u0015\u0013\\\u0010\u0013\u0013\u0015\u0014\u0015\u000f\u0012\u0005\u0018@\u0013\u000e\\\u0001\u0012@\u0019\f\u0019\r\u0019\u000e\bN\\#\t\u0012\u000e\u0005\u0012\u0014\\\u000e\u0013\u0004\u0019@\u0015\u0013\\\u001bL\u001dR@\u0007Q\u0001"
         );
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = this.spr_u2586__u2122_/* $VF was: spr▆™ */();
         aobject[1] = this.spr_u2528__u2502_/* $VF was: spr┨│ */();
         throw new spreica(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      } else {
         return new sprcxga(this);
      }
   }

   public sprgwga spr_u2513__u3020_/* $VF was: spr┓〠 */() {
      return this.spr_u201D_;
   }

   public boolean spr_u21C7__u2030__uFEFF__u2014_/* $VF was: spr⇇‰﻿— */(String s, String s1) {
      while (this.spr_u00A7_/* $VF was: spr§ */()) {
         if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u25A7__u253B_/* $VF was: spr▧┻ */())
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s1, this.spr_u25A0__u250E_/* $VF was: spr■┎ */())) {
            return true;
         }
      }

      return false;
   }

   public int spr_u252C__u2030__uFEFF__u2014_/* $VF was: spr┬‰﻿— */(String s, String s1) {
      try {
         return sprrwga.spr_u2121__u21A1__uFEFF__u2014_/* $VF was: spr℡↡﻿— */(this.spr_u21C7__u2031__uFEFF__u2014_/* $VF was: spr⇇‱﻿— */(s, s1));
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$I\u0000U\u0014\u0010\u0006Q\u001cE\u0015\u0010\u0019CPY\u001eF\u0011\\\u0019T^"), sprrpha
         );
      }
   }

   public abstract boolean spr_u215E__u203C__uFEFF__u2014_/* $VF was: spr⅞‼﻿— */(String s);

   public static sprcbha spr_u2550__u2030__uFEFF__u2014_/* $VF was: spr═‰﻿— */(sprcbha sprcbha) {
      return sprcbha == null ? new sprcbha() : sprcbha.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   public abstract void spr_u25A2__u203C__uFEFF__u2014_/* $VF was: spr▢‼﻿— */();

   public boolean spr_u2500__u2030__uFEFF__u2014_/* $VF was: spr─‰﻿— */() {
      try {
         return sprrwga.spr_u2534__u21A1__uFEFF__u2014_/* $VF was: spr┴↡﻿— */(this.spr_u253E__u2030__uFEFF__u2014_/* $VF was: spr┾‰﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public boolean spr_u2109__u2030__uFEFF__u2014_/* $VF was: spr℉‰﻿— */(String s, String s1) {
      return !this.spr_u2590__u2030__uFEFF__u2014_/* $VF was: spr▐‰﻿— */()
         ? false
         : sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1);
   }

   public sprgtja spr_u222F__u2030__uFEFF__u2014_/* $VF was: spr∯‰﻿— */() {
      try {
         return sprrwga.spr_u2525__u21A1__uFEFF__u2014_/* $VF was: spr┥↡﻿— */(this.spr_u253E__u2030__uFEFF__u2014_/* $VF was: spr┾‰﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$I\u0000U\u0014\u0010\u0006Q\u001cE\u0015\u0010\u0019CPY\u001eF\u0011\\\u0019T^"), sprrpha
         );
      }
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(false);
   }

   public static sprlnga spr_u2030__u2031__uFEFF__u2014_/* $VF was: spr‰‱﻿— */(spreen spreen, sprcbha sprcbha, String s) {
      sprcbha = spr_u2550__u2030__uFEFF__u2014_/* $VF was: spr═‰﻿— */(sprcbha);
      return spr_u252E__u2030__uFEFF__u2014_/* $VF was: spr┮‰﻿— */(spreen, sprcbha, spr_u257B__u2030__uFEFF__u2014_/* $VF was: spr╻‰﻿— */(sprcbha, s));
   }

   public String spr_u3020__u253B_/* $VF was: spr〠┻ */(String s, String s1) {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
   }

   public boolean spr_u250D__u2018_/* $VF was: spr┍‘ */() {
      return false;
   }

   public int spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */() {
      switch (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */()) {
         case 0:
         case 1:
            if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 2) {
               this.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
            }
            break;
         default:
            return this.spr_u2586__u2122_/* $VF was: spr▆™ */();
      }

      while (!this.spr_u2153__u203B__uFEFF__u2014_/* $VF was: spr⅓※﻿— */(this.spr_u2586__u2122_/* $VF was: spr▆™ */())) {
         this.spr_u00A7_/* $VF was: spr§ */();
         if (this.spr_u244A__u2508_/* $VF was: spr⑊┈ */()) {
            return 0;
         }
      }

      return this.spr_u2586__u2122_/* $VF was: spr▆™ */();
   }

   public abstract int spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();

   public long spr_u25CD__u2030__uFEFF__u2014_/* $VF was: spr◍‰﻿— */() {
      try {
         return sprrwga.spr_u201D__u06E9__uFEFF__u2014_/* $VF was: spr”۩﻿— */(this.spr_u222D__u2031__uFEFF__u2014_/* $VF was: spr∭‱﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public abstract boolean spr_u2042__u2542_/* $VF was: spr⁂╂ */();

   public sprxrja spr_u251A__u2030__uFEFF__u2014_/* $VF was: spr┚‰﻿— */(String s, String s1) {
      try {
         return sprrwga.spr_u2449__u21A0__uFEFF__u2014_/* $VF was: spr⑉↠﻿— */(this.spr_u21C7__u2031__uFEFF__u2014_/* $VF was: spr⇇‱﻿— */(s, s1));
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$I\u0000U\u0014\u0010\u0006Q\u001cE\u0015\u0010\u0019CPY\u001eF\u0011\\\u0019T^"), sprrpha
         );
      }
   }

   public boolean spr_u25A2__u253B_/* $VF was: spr▢┻ */() {
      return this.spr_u2539__u2030__uFEFF__u2014_/* $VF was: spr┹‰﻿— */() > 0;
   }

   public static boolean spr_u2507__u2030__uFEFF__u2014_/* $VF was: spr┇‰﻿— */(String s) {
      return s != null && sprazga.spr_u2507__u2030__uFEFF__u2014_/* $VF was: spr┇‰﻿— */(s);
   }

   public sprxrja spr_u25A6__u203C__uFEFF__u2014_/* $VF was: spr▦‼﻿— */() {
      try {
         return sprrwga.spr_u2449__u21A0__uFEFF__u2014_/* $VF was: spr⑉↠﻿— */(this.spr_u222D__u2031__uFEFF__u2014_/* $VF was: spr∭‱﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public abstract boolean spr_u2157__u2030__uFEFF__u2014_/* $VF was: spr⅗‰﻿— */(String s, String s1);

   public static sprlnga spr_u2508__u2030__uFEFF__u2014_/* $VF was: spr┈‰﻿— */(spriez spriez, sprcbha sprcbha, String s) {
      sprcbha = spr_u2550__u2030__uFEFF__u2014_/* $VF was: spr═‰﻿— */(sprcbha);
      return spr_u203B__u2031__uFEFF__u2014_/* $VF was: spr※‱﻿— */(spriez, sprcbha, spr_u257B__u2030__uFEFF__u2014_/* $VF was: spr╻‰﻿— */(sprcbha, s));
   }

   public float spr_u2242__u2031__uFEFF__u2014_/* $VF was: spr≂‱﻿— */() {
      try {
         return sprrwga.spr_u2013__u06E9__uFEFF__u2014_/* $VF was: spr–۩﻿— */(this.spr_u253E__u2030__uFEFF__u2014_/* $VF was: spr┾‰﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$I\u0000U\u0014\u0010\u0006Q\u001cE\u0015\u0010\u0019CPY\u001eF\u0011\\\u0019T^"), sprrpha
         );
      }
   }

   public void spr_u2328__u2031__uFEFF__u2014_/* $VF was: spr⌨‱﻿— */(int i) {
      if (i >= this.spr_u2539__u2030__uFEFF__u2014_/* $VF was: spr┹‰﻿— */()) {
         throw new sprawja();
      }

      this.spr_u257B__u203B__uFEFF__u2014_/* $VF was: spr╻※﻿— */();
      int j = 0;

      for (int k = j; k < i; k = j) {
         j++;
         this.spr_u252D__u2542_/* $VF was: spr┭╂ */();
      }
   }

   public String spr_u2553__u2030__uFEFF__u2014_/* $VF was: spr╓‰﻿— */(String s) {
      if (this.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */() != 1) {
         String s6 = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "G\u0007P\u0001G\\\t\u000f@\u001d\u000e\\\t\u0012\u0016\u001d\f\u0015\u0004\\\u000e\u0013\u0004\u0019@\b\u0019\f\u0005R"
         );
         Object[] aobject1 = new Object[1];
         boolean flag1 = true;
         aobject1[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqbha.class, this.spr_u2586__u2122_/* $VF was: spr▆™ */());
         String s4 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s6, aobject1);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s4);
      }

      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         String s5 = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "$X\u0015\u0010\u000b\u0000\r\u0010\u0004Q\u0017\u0010\u0016B\u001f]P^\u0011]\u0015C\u0000Q\u0013UPKAMPY\u0003\u0010\u0015H\u0000U\u0013D\u0015T^"
         );
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         aobject[1] = this.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         String s3 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s5, aobject);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s3);
      }

      String s1 = sprraia.spr_u201D_;
      if (!this.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         this.spr_u00A7_/* $VF was: spr§ */();
         s1 = this.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
         if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15) {
            String s7 = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "G\u0007P\u0001G\\\t\u000f@\u001d\u000e\\\t\u0012\u0016\u001d\f\u0015\u0004\\\u000e\u0013\u0004\u0019@\b\u0019\f\u0005R"
            );
            Object[] aobject2 = new Object[1];
            boolean flag2 = true;
            aobject2[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqbha.class, this.spr_u2586__u2122_/* $VF was: spr▆™ */());
            String s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s7, aobject2);
            throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s2);
         }
      }

      this.spr_u00A7_/* $VF was: spr§ */();
      return s1;
   }

   public sprvfia spr_u2594__u21AE_/* $VF was: spr▔↮ */() {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class);
   }

   public sprdqa spr_u00A7__u2030__uFEFF__u2014_/* $VF was: spr§‰﻿— */() {
      return this.spr_u201D_ != null ? this.spr_u201D_.spr_u25A0__uFE3C__uFEFF__u2014_/* $VF was: spr■︼﻿— */() : null;
   }

   public int spr_u2516__u253B_/* $VF was: spr┖┻ */() {
      return 0;
   }

   public void spr_u203B__u2030__uFEFF__u2014_/* $VF was: spr※‰﻿— */() {
      if (this.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */() != 1) {
         String s1 = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0017\u000b\u0000\r\u0017PY\u0003\u0010\u0011^PY\u001eF\u0011\\\u0019TP^\u001fT\u0015\u0010\u0004I\u0000U^"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqbha.class, this.spr_u2586__u2122_/* $VF was: spr▆™ */());
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s);
      }

      this.spr_u00A7_/* $VF was: spr§ */();
   }

   public abstract int spr_u2586__u2122_/* $VF was: spr▆™ */();

   public boolean spr_u224C__u2030__uFEFF__u2014_/* $VF was: spr≌‰﻿— */(String s) {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 1) {
         return false;
      }

      sprlnga sprlnga = this;
      this.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
      int i = this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
      this.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();

      while (!sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() && i <= this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()) {
         if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            return true;
         }

         sprlnga = this;
         this.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
      }

      return false;
   }

   public int spr_u2503__u2030__uFEFF__u2014_/* $VF was: spr┃‰﻿— */() {
      try {
         return sprrwga.spr_u2121__u21A1__uFEFF__u2014_/* $VF was: spr℡↡﻿— */(this.spr_u253E__u2030__uFEFF__u2014_/* $VF was: spr┾‰﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public static sprlnga spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return spr_u215F__u203C__uFEFF__u2014_/* $VF was: spr⅟‼﻿— */(s, null);
   }

   public boolean spr_u2540__u2030__uFEFF__u2014_/* $VF was: spr╀‰﻿— */() {
      return false;
   }

   public int spr_u2532__u2030__uFEFF__u2014_/* $VF was: spr┲‰﻿— */() {
      try {
         return sprrwga.spr_u2121__u21A1__uFEFF__u2014_/* $VF was: spr℡↡﻿— */(this.spr_u222D__u2031__uFEFF__u2014_/* $VF was: spr∭‱﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$I\u0000U\u0014\u0010\u0006Q\u001cE\u0015\u0010\u0019CPY\u001eF\u0011\\\u0019T^"), sprrpha
         );
      }
   }

   public abstract String spr_u25A0__u250E_/* $VF was: spr■┎ */();

   public int spr_u25A8__u2030__uFEFF__u2014_/* $VF was: spr▨‰﻿— */(byte[] abyte, int i, int j) {
      this.spr_u322F__u20E0__u203C__uFEFF__u2014_/* $VF was: spr㈯⃠‼﻿— */();
      return this.spr_u201D_.spr_u25A8__u2030__uFEFF__u2014_/* $VF was: spr▨‰﻿— */(abyte, i, j);
   }

   public abstract String spr_u258D__u250F_/* $VF was: spr▍┏ */();

   public void spr_u25A4__u2030__uFEFF__u2014_/* $VF was: spr▤‰﻿— */(String s, String s1) {
      if (this.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */() != 1) {
         String s4 = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "G\u0007P\u0001G\\\t\u000f@\u001d\u000e\\\t\u0012\u0016\u001d\f\u0015\u0004\\\u000e\u0013\u0004\u0019@\b\u0019\f\u0005R"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqbha.class, this.spr_u2586__u2122_/* $VF was: spr▆™ */());
         String s3 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s4, aobject);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s3);
      }

      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u25A7__u253B_/* $VF was: spr▧┻ */())
         && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1)) {
         this.spr_u00A7_/* $VF was: spr§ */();
      } else {
         String s5 = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "5H\u0000U\u0013D\u0019^\u0017\u0010\u000b\u0000\r\u0010\u0004Q\u0017\u0010\u0016B\u001f]P^\u0011]\u0015C\u0000Q\u0013UPKAM\\\u0010\u0017_\u0004\u0010\u000b\u0002\r\u0010\u0011^\u0014\u0010\u000b\u0003\r\u0010\u0019^\u0003D\u0015Q\u0014"
         );
         Object[] aobject1 = new Object[4];
         boolean flag1 = true;
         aobject1[0] = s;
         aobject1[1] = s1;
         aobject1[2] = this.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
         aobject1[3] = this.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         String s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s5, aobject1);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s2);
      }
   }

   public String spr_u2046__u2031__uFEFF__u2014_/* $VF was: spr⁆‱﻿— */(String s, String s1) {
      if (this.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */() != 1) {
         String s7 = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "G\u0007P\u0001G\\\t\u000f@\u001d\u000e\\\t\u0012\u0016\u001d\f\u0015\u0004\\\u000e\u0013\u0004\u0019@\b\u0019\f\u0005R"
         );
         Object[] aobject1 = new Object[1];
         boolean flag1 = true;
         aobject1[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqbha.class, this.spr_u2586__u2122_/* $VF was: spr▆™ */());
         String s5 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s7, aobject1);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s5);
      }

      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u25A7__u253B_/* $VF was: spr▧┻ */())
         && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1)) {
         String s4 = sprraia.spr_u201D_;
         if (!this.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
            this.spr_u00A7_/* $VF was: spr§ */();
            s4 = this.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
            if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15) {
               String s6 = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "G\u0007P\u0001G\\\t\u000f@\u001d\u000e\\\t\u0012\u0016\u001d\f\u0015\u0004\\\u000e\u0013\u0004\u0019@\b\u0019\f\u0005R"
               );
               Object[] aobject = new Object[1];
               boolean flag = true;
               aobject[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqbha.class, this.spr_u2586__u2122_/* $VF was: spr▆™ */());
               String s3 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s6, aobject);
               throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s3);
            }
         }

         this.spr_u00A7_/* $VF was: spr§ */();
         return s4;
      } else {
         String s8 = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "$X\u0015\u0010\u000b\u0000\r\u0010\u0004Q\u0017\u0010\u0016B\u001f]P^\u0011]\u0015C\u0000Q\u0013UPKAMPY\u0003\u0010\u0015H\u0000U\u0013D\u0015T^"
         );
         Object[] aobject2 = new Object[2];
         boolean flag2 = true;
         aobject2[0] = this.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
         aobject2[1] = this.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         String s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s8, aobject2);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s2);
      }
   }

   public sprfva spr_u2020__u253B_/* $VF was: spr†┻ */() {
      return null;
   }

   public String spr_u251F__u2446_/* $VF was: spr┟⑆ */() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprghha();
      }

      this.spr_u203C_.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
      this.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
      label56:
      switch (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 1:

            if (this.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
               return sprraia.spr_u201D_;
            }

            sprlnga sprlngax = this;

            while (true) {
               sprlngax.spr_u00A7_/* $VF was: spr§ */();
               switch (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
                  case 3:
                  case 4:
                  case 13:
                  case 14:
                     sprlngax = this;


                     this.spr_u203C_.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2540_/* $VF was: spr╀ */());
                     break;
                  default:
                     break label56;
               }
            }
         case 2:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         default:
            return sprraia.spr_u201D_;
         case 3:
         case 4:
         case 13:
         case 14:
            sprlnga sprlnga = this;

            label39:
            while (true) {
               switch (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
                  case 3:
                  case 4:
                  case 13:
                  case 14:
                     sprlnga = this;


                     this.spr_u203C_.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2540_/* $VF was: spr╀ */());
                     this.spr_u00A7_/* $VF was: spr§ */();
                     break;
                  default:
                     break label39;
               }
            }
      }

      String s = this.spr_u203C_.toString();
      this.spr_u203C_.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
      return s;
   }

   public float spr_u2542__u2030__uFEFF__u2014_/* $VF was: spr╂‰﻿— */(String s, String s1) {
      try {
         return sprrwga.spr_u2013__u06E9__uFEFF__u2014_/* $VF was: spr–۩﻿— */(this.spr_u21C7__u2031__uFEFF__u2014_/* $VF was: spr⇇‱﻿— */(s, s1));
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public boolean spr_u201C__u2030__uFEFF__u2014_/* $VF was: spr“‰﻿— */(String s, String s1) {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() == 0) {
         this.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */();
         if (this.spr_u2109__u2030__uFEFF__u2014_/* $VF was: spr℉‰﻿— */(s, s1)) {
            return true;
         }
      }

      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1 && !this.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
         this.spr_u00A7_/* $VF was: spr§ */();

         for (int j = i; j < this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */(); j = i) {
            if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1
               && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u25A7__u253B_/* $VF was: spr▧┻ */())
               && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s1, this.spr_u25A0__u250E_/* $VF was: spr■┎ */())) {
               return true;
            }

            this.spr_u00A7_/* $VF was: spr§ */();
         }

         return false;
      } else {
         return false;
      }
   }

   public abstract String spr_u258B__u253B_/* $VF was: spr▋┻ */(String s, String s1);

   public static sprlnga spr_u251B__u2030__uFEFF__u2014_/* $VF was: spr┛‰﻿— */(sprlnga sprlnga, sprcbha sprcbha) {
      sprcbha = spr_u2550__u2030__uFEFF__u2014_/* $VF was: spr═‰﻿— */(sprcbha);
      sprlnga sprlngax = spr_u21C6__u203C__uFEFF__u2014_/* $VF was: spr⇆‼﻿— */(sprlnga, sprcbha);
      sprlngax.spr_u2031_ = sprcbha;
      return sprlngax;
   }

   public void spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */() {
      if (this.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() == 1) {
         this.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
         if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1 && !this.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
            sprlnga sprlnga = this;
            int i = this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();

            while (sprlnga.spr_u00A7_/* $VF was: spr§ */() && i < this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()) {
               sprlnga = this;
            }

            if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15) {
               this.spr_u00A7_/* $VF was: spr§ */();
            }
         } else {
            this.spr_u00A7_/* $VF was: spr§ */();
         }
      }
   }

   public abstract boolean spr_u244A__u2508_/* $VF was: spr⑊┈ */();

   public long spr_u250A__u203C__uFEFF__u2014_/* $VF was: spr┊‼﻿— */() {
      try {
         return sprrwga.spr_u201D__u06E9__uFEFF__u2014_/* $VF was: spr”۩﻿— */(this.spr_u253E__u2030__uFEFF__u2014_/* $VF was: spr┾‰﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$I\u0000U\u0014\u0010\u0006Q\u001cE\u0015\u0010\u0019CPY\u001eF\u0011\\\u0019T^"), sprrpha
         );
      }
   }

   public int spr_u2522__u203C__uFEFF__u2014_/* $VF was: spr┢‼﻿— */(byte[] abyte, int i, int j) {
      this.spr_u322F__u20E0__u203C__uFEFF__u2014_/* $VF was: spr㈯⃠‼﻿— */();
      return this.spr_u201D_.spr_u2522__u203C__uFEFF__u2014_/* $VF was: spr┢‼﻿— */(abyte, i, j);
   }

   public static boolean spr_u2536__u203C__uFEFF__u2014_/* $VF was: spr┶‼﻿— */(String s) {
      return s != null && sprazga.spr_u253C__u06E9__uFEFF__u2014_/* $VF was: spr┼۩﻿— */(s);
   }

   public boolean spr_uFEFF__u2014__u203C__uFEFF__u2014_/* $VF was: spr﻿—‼﻿— */(String s) {
      return !this.spr_u2590__u2030__uFEFF__u2014_/* $VF was: spr▐‰﻿— */() ? false : sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s);
   }

   public abstract boolean spr_u257B__u203B__uFEFF__u2014_/* $VF was: spr╻※﻿— */();

   public abstract String spr_u2525__u2018_/* $VF was: spr┥‘ */(String s);

   public int spr_u232C__u203C__uFEFF__u2014_/* $VF was: spr⌬‼﻿— */(byte[] abyte, int i, int j) {
      this.spr_u322F__u20E0__u203C__uFEFF__u2014_/* $VF was: spr㈯⃠‼﻿— */();
      return this.spr_u201D_.spr_u232C__u203C__uFEFF__u2014_/* $VF was: spr⌬‼﻿— */(abyte, i, j);
   }

   public sprxrja spr_u25CF__u203B__uFEFF__u2014_/* $VF was: spr●※﻿— */() {
      try {
         return sprrwga.spr_u2449__u21A0__uFEFF__u2014_/* $VF was: spr⑉↠﻿— */(this.spr_u253E__u2030__uFEFF__u2014_/* $VF was: spr┾‰﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public abstract int spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */();

   public void spr_u2581__u203C__uFEFF__u2014_/* $VF was: spr▁‼﻿— */(String s) {
      if (this.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */() != 1) {
         String s3 = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0017\u000b\u0000\r\u0017PY\u0003\u0010\u0011^PY\u001eF\u0011\\\u0019TP^\u001fT\u0015\u0010\u0004I\u0000U^"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqbha.class, this.spr_u2586__u2122_/* $VF was: spr▆™ */());
         String s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s2);
      }

      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         String s4 = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "(\b\u0019@\u0007P\u0001@\b\u0001\u001b@\u001a\u0012\u0013\r\\\u000e\u001d\r\u0019\u0013\f\u0001\u001f\u0005\\\u001bM\u001d\\\t\u000f@\u0019\u0018\f\u0005\u001f\u0014\u0019\u0004R"
         );
         Object[] aobject1 = new Object[2];
         boolean flag1 = true;
         aobject1[0] = this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         aobject1[1] = this.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s4, aobject1);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s1);
      }

      this.spr_u00A7_/* $VF was: spr§ */();
   }

   public sprcbha spr_u2523__u25A9_/* $VF was: spr┣▩ */() {
      return this.spr_u2031_;
   }

   public String spr_u2536__u203B__uFEFF__u2014_/* $VF was: spr┶※﻿— */() {
      return this.spr_u253E__u2030__uFEFF__u2014_/* $VF was: spr┾‰﻿— */();
   }

   public static sprlnga spr_u2542__u203C__uFEFF__u2014_/* $VF was: spr╂‼﻿— */(spriez spriez, sprcbha sprcbha) {
      return spr_u2508__u2030__uFEFF__u2014_/* $VF was: spr┈‰﻿— */(spriez, sprcbha, sprraia.spr_u201D_);
   }

   public long spr_u2587__u203B__uFEFF__u2014_/* $VF was: spr▇※﻿— */(String s, String s1) {
      try {
         return sprrwga.spr_u201D__u06E9__uFEFF__u2014_/* $VF was: spr”۩﻿— */(this.spr_u21C7__u2031__uFEFF__u2014_/* $VF was: spr⇇‱﻿— */(s, s1));
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$I\u0000U\u0014\u0010\u0006Q\u001cE\u0015\u0010\u0019CPY\u001eF\u0011\\\u0019T^"), sprrpha
         );
      }
   }

   public abstract String spr_u2540_/* $VF was: spr╀ */();

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprlnga spr_u2585__u203C__uFEFF__u2014_/* $VF was: spr▅‼﻿— */(String s, sprcbha sprcbha, sprscha sprscha) {
      sprcbha sprcbhax;
      boolean flag = (sprcbhax = spr_u2550__u2030__uFEFF__u2014_/* $VF was: spr═‰﻿— */(sprcbha)).spr_u3180__u2031__uFEFF__u2014_/* $VF was: sprㆀ‱﻿— */();

      sprlnga sprlnga;
      try {
         sprcbhax.spr_u00A7__u2022__uFEFF__u2014_/* $VF was: spr§•﻿— */(true);
         if (sprscha == null) {
            sprscha = spr_u257B__u2030__uFEFF__u2014_/* $VF was: spr╻‰﻿— */(sprcbhax, s);
         }

         sprlnga = spr_u322C__u20DD__u2030__uFEFF__u2014_/* $VF was: spr㈬⃝‰﻿— */(
            new sprniga(false, sprcbhax.spr_u2042__uFE34__uFEFF__u2014_/* $VF was: spr⁂︴﻿— */(), s, spr_uFE3C__u2030__uFEFF__u2014_/* $VF was: spr︼‰﻿— */(sprcbhax), sprscha), sprcbhax
         );
      } catch (Throwable throwable) {
         sprcbhax.spr_u00A7__u2022__uFEFF__u2014_/* $VF was: spr§•﻿— */(flag);
         throw throwable;
      }

      sprcbhax.spr_u00A7__u2022__uFEFF__u2014_/* $VF was: spr§•﻿— */(flag);
      return sprlnga;
   }

   public String spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2553__u203B__uFEFF__u2014_/* $VF was: spr╓※﻿— */(i);
   }

   public sprgtja spr_u25A5__u203B__uFEFF__u2014_/* $VF was: spr▥※﻿— */() {
      try {
         return sprrwga.spr_u2525__u21A1__uFEFF__u2014_/* $VF was: spr┥↡﻿— */(this.spr_u222D__u2031__uFEFF__u2014_/* $VF was: spr∭‱﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public float spr_u232B__u203C__uFEFF__u2014_/* $VF was: spr⌫‼﻿— */() {
      try {
         return sprrwga.spr_u2013__u06E9__uFEFF__u2014_/* $VF was: spr–۩﻿— */(this.spr_u222D__u2031__uFEFF__u2014_/* $VF was: spr∭‱﻿— */());
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$I\u0000U\u0014\u0010\u0006Q\u001cE\u0015\u0010\u0019CPY\u001eF\u0011\\\u0019T^"), sprrpha
         );
      }
   }

   public String spr_u2592__u203C__uFEFF__u2014_/* $VF was: spr▒‼﻿— */() {
      if (this.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */() != 1) {
         String s3 = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "G\u0007P\u0001G\\\t\u000f@\u001d\u000e\\\t\u0012\u0016\u001d\f\u0015\u0004\\\u000e\u0013\u0004\u0019@\b\u0019\f\u0005R"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqbha.class, this.spr_u2586__u2122_/* $VF was: spr▆™ */());
         String s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s2);
      }

      String s = sprraia.spr_u201D_;
      if (!this.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         this.spr_u00A7_/* $VF was: spr§ */();
         s = this.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
         if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15) {
            String s4 = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0017\u000b\u0000\r\u0017PY\u0003\u0010\u0011^PY\u001eF\u0011\\\u0019TP^\u001fT\u0015\u0010\u0004I\u0000U^"
            );
            Object[] aobject1 = new Object[1];
            boolean flag1 = true;
            aobject1[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqbha.class, this.spr_u2586__u2122_/* $VF was: spr▆™ */());
            String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s4, aobject1);
            throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s1);
         }
      }

      this.spr_u00A7_/* $VF was: spr§ */();
      return s;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      if (this.spr_u258D__u250F_/* $VF was: spr▍┏ */().length() > 0) {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = this.spr_u258D__u250F_/* $VF was: spr▍┏ */();
         astring[1] = ":";
         astring[2] = this.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
         return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
      } else {
         return this.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      }
   }

   public abstract String spr_u2553__u203B__uFEFF__u2014_/* $VF was: spr╓※﻿— */(int i);

   public String spr_u2525__u253B_/* $VF was: spr┥┻ */() {
      return sprraia.spr_u201D_;
   }

   public boolean spr_u322C__u20DD__u203B__uFEFF__u2014_/* $VF was: spr㈬⃝※﻿— */() {
      return false;
   }

   public abstract String spr_u251B__u253B_/* $VF was: spr┛┻ */(String s);

   public boolean spr_u2018__u203C__uFEFF__u2014_/* $VF was: spr‘‼﻿— */(String s, String s1) {
      try {
         return sprrwga.spr_u2534__u21A1__uFEFF__u2014_/* $VF was: spr┴↡﻿— */(this.spr_u21C7__u2031__uFEFF__u2014_/* $VF was: spr⇇‱﻿— */(s, s1));
      } catch (sprrpha sprrpha) {
         throw this.spr_u25CF__u203C__uFEFF__u2014_/* $VF was: spr●‼﻿— */(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0019\f\u0005\u0018@\n\u0001\u0010\u0015\u0019@\u0015\u0013\\\t\u0012\u0016\u001d\f\u0015\u0004R"), sprrpha
         );
      }
   }

   public void spr_u3028__u203B__uFEFF__u2014_/* $VF was: spr〨※﻿— */() {
      if (this.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */() != 15) {
         String s1 = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "G\u0007P\u0001G\\\t\u000f@\u001d\u000e\\\t\u0012\u0016\u001d\f\u0015\u0004\\\u000e\u0013\u0004\u0019@\b\u0019\f\u0005R"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprqbha.class, this.spr_u2586__u2122_/* $VF was: spr▆™ */());
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         throw this.spr_u2512__u2030__uFEFF__u2014_/* $VF was: spr┒‰﻿— */(s);
      }

      this.spr_u00A7_/* $VF was: spr§ */();
   }

   private static sprscha spr_u257B__u2030__uFEFF__u2014_(sprcbha arg0, String arg1) {
      spruiha var2 = spr_u2046__u2030__uFEFF__u2014_(arg0);
      return new sprscha(var2, new sprpiga(var2), (String)null, (String)null, (String)null, (String)null, arg1, (String)null, 0, (sprszca)null);
   }

   private static int spr_uFE3C__u2030__uFEFF__u2014_(sprcbha arg0) {
      int var1 = arg0 != null ? arg0.spr_u3020__u203C__uFEFF__u2014_() : 0;
      return var1 == 1 ? 1 : 9;
   }

   private static sprlnga spr_u322C__u20DD__u2030__uFEFF__u2014_(sprniga arg0, sprcbha arg1) {
      arg0.spr_u253F__u253B_(arg1.spr_u2042__uFE34__uFEFF__u2014_());
      arg0.spr_u253C__u2031__uFEFF__u2014_(true);
      arg0.spr_u2536__u2022__uFEFF__u2014_(1);
      if (arg1.spr_u258C__u2031__uFEFF__u2014_()) {
         arg0.spr_u2523__u2031__uFEFF__u2014_(true);
      }

      if (!arg1.spr_u00B6__u2030__uFEFF__u2014_()) {
         arg0.spr_u251B__u2031__uFEFF__u2014_(false);
      }

      arg0.spr_u00A7__u2022__uFEFF__u2014_(arg1.spr_u3180__u2031__uFEFF__u2014_());
      arg0.spr_u2534__u2031__uFEFF__u2014_(arg1.spr_u3020__u203C__uFEFF__u2014_());
      arg0.spr_u2508__u2022__uFEFF__u2014_(arg1.spr_u2526__uFE3B__uFEFF__u2014_(), arg1.spr_u2532__uFE3C__uFEFF__u2014_());
      if (arg1.spr_u3027__u252E_() != null) {
         arg0.spr_u258E__u2031__uFEFF__u2014_(arg1.spr_u3027__u252E_());
      }

      sprlnga var10000 = spr_u21C6__u203C__uFEFF__u2014_(arg0, arg1);
      var10000.spr_u2031_ = arg1;
      return var10000;
   }

   private static sprlnga spr_u21C6__u203C__uFEFF__u2014_(sprlnga arg0, sprcbha arg1) {
      int var2 = 0;
      sprcbha var10000;
      if (arg0 instanceof sprniga) {
         var2 = ((sprniga)arg0).spr_u2512__u2031__uFEFF__u2014_();
         var10000 = arg1;
      } else if (arg0.spr_u2523__u25A9_() != null) {
         var10000 = arg1;
         var2 = arg0.spr_u2523__u25A9_().spr_u3020__u203C__uFEFF__u2014_();
      } else {
         var10000 = arg1;
         var2 = arg1.spr_u3020__u203C__uFEFF__u2014_();
      }

      if (var10000.spr_u3020__u203C__uFEFF__u2014_() != 0 && var2 != arg1.spr_u3020__u203C__uFEFF__u2014_()) {
         String var10002 = sprljn.spr_u2156__u201C_("s\u001f^\u0016_\u0002]\u0011^\u0013U<U\u0006U\u001c\u0010\u0013Q\u001e^\u001fDPR\u0015\u0010\u001fF\u0015B\u0007B\u0019D\u0004U\u001e\u0010\u0012IPQPG\u0002Q\u0000@\u0019^\u0017\u0010(]\u001cb\u0015Q\u0014U\u0002\u001ePd\u0018UPC\u001fE\u0002S\u0015\u0010\u0002U\u0011T\u0015BPX\u0011CPK@M\\\u0010\u0007X\u0019\\\u0015\u0010\u000b\u0001\r\u0010\u0019CPC\u0000U\u0013Y\u0016Y\u0015T^");
         Object[] var10003 = new Object[2];
         boolean var10005 = true;
         var10003[0] = var2;
         var10003[1] = arg1.spr_u3020__u203C__uFEFF__u2014_();
         throw new spreica(sprraia.spr_u215C__u2031__uFEFF__u2014_(var10002, var10003));
      } else {
         arg1.spr_u3180__u203C__uFEFF__u2014_(var2);
         arg0 = spr_u2541__u203C__uFEFF__u2014_(arg0, arg1);
         if (!arg1.spr_u3181__uFE3B__uFEFF__u2014_() && !arg1.spr_u2531__uFE3C__uFEFF__u2014_() && !arg1.spr_u2121__uFE3B__uFEFF__u2014_()) {
            arg0.spr_u2031_ = arg1;
            return arg0;
         } else {
            return new sprhbha(arg0, arg1);
         }
      }
   }

   private spryyga spr_u25CF__u203C__uFEFF__u2014_(String arg0, sprcqq arg1) {
      spryyga var10000;
      sprepa var10002;
      sprlnga var10003;
      if (this instanceof sprepa) {
         var10002 = (sprepa)this;
         var10003 = this;
      } else {
         var10002 = null;
         var10003 = this;
      }

      var10000 = new spryyga(var10002, var10003.spr_u222E__u253B_(), arg0);
      return var10000;
   }

   private spryyga spr_u2512__u2030__uFEFF__u2014_(String arg0) {
      spryyga var10000;
      sprepa var10002;
      sprlnga var10003;
      if (this instanceof sprepa) {
         var10002 = (sprepa)this;
         var10003 = this;
      } else {
         var10002 = null;
         var10003 = this;
      }

      var10000 = new spryyga(var10002, var10003.spr_u222E__u253B_(), arg0);
      return var10000;
   }

   private String spr_u253E__u2030__uFEFF__u2014_() {
      return this.spr_u2586__u2122_() != 2 && (this.spr_u2586__u2122_() == 1 || !this.spr_u25A2__u253B_()) ? this.spr_u2122__u2030__uFEFF__u2014_(true) : this.spr_u2540_();
   }

   private void spr_u322F__u20E0__u203C__uFEFF__u2014_() {
      if (this.spr_u232C__u2030__uFEFF__u2014_() && this.spr_u2540__u2030__uFEFF__u2014_()) {
         if (this.spr_u201D_ == null) {
            this.spr_u201D_ = new sprgwga(this);
         }

      } else {
         throw new sprmmia();
      }
   }

   private String spr_u2122__u2030__uFEFF__u2014_(boolean arg0) {
      if (arg0) {
         switch (this.spr_u2586__u2122_()) {
            case 1:
               String var10002 = sprljn.spr_u2156__u201C_("~\u001fT\u0015\u0010\u0004I\u0000UPK@MPY\u0003\u0010\u001e_\u0004\u0010\u0003E\u0000@\u001fB\u0004U\u0014\u0010\u0019^PD\u0018Y\u0003\u0010\u001f@\u0015B\u0011D\u0019_\u001e\u001e\u000b\u0001\r");
               Object[] var10003 = new Object[2];
               boolean var10005 = true;
               var10003[0] = this.spr_u2586__u2122_();
               var10003[1] = this.spr_u2528__u2502_();
               throw new spreica(sprraia.spr_u215C__u2031__uFEFF__u2014_(var10002, var10003));
            case 2:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            default:
               return sprraia.spr_u201D_;
            case 3:
            case 4:
            case 13:
            case 14:
         }
      }

      String var2 = sprraia.spr_u201D_;

      while(true) {
         switch (this.spr_u2586__u2122_()) {
            case 1:

               if (arg0) {
                  return var2;
               }

               throw this.spr_u2512__u2030__uFEFF__u2014_(sprafja.spr_u2156__u201C_("#\u0014\t\u0010\u0004\\\u0005\u0010\u0005\u0011\u0005\u0012\u0014\\\t\u000f@\u0012\u000f\b@\u0019\u0018\f\u0005\u001f\u0014\u0019\u0004\\\t\u0012@\b\b\u0015\u0013\\\u000f\f\u0005\u000e\u0001\b\t\u0013\u000eR"));
            case 3:
            case 4:
            case 13:
            case 14:
               var2 = sprraia.spr_u2519__u222B__uFEFF__u2014_(var2, this.spr_u2540_());
            case 2:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            default:
               if (!this.spr_u00A7_()) {
                  throw this.spr_u2512__u2030__uFEFF__u2014_(sprljn.spr_u2156__u201C_("%^\u0015H\u0000U\u0013D\u0015TPU\u001eTP_\u0016\u0010\u0014_\u0013E\u001dU\u001eD^"));
               }
               break;
            case 15:
               return var2;
         }
      }
   }

   private String spr_u2528__u2502_() {
      sprepa var1 = this instanceof sprepa ? (sprepa)this : null;
      if (var1 != null && var1.spr_u2546__u2019_()) {
         String var10000 = sprljn.spr_u2156__u201C_("PK@MP\u0018\u001cY\u001eUPKAM\\\u0010\u0013_\u001cE\u001d^PKBMY");
         Object[] var10001 = new Object[3];
         boolean var10003 = true;
         var10001[0] = this.spr_u222E__u253B_();
         var10001[1] = var1.spr_u2579__u2018_();
         var10001[2] = var1.spr_u253D__u2019_();
         return sprraia.spr_u215C__u2031__uFEFF__u2014_(var10000, var10001);
      } else {
         return sprraia.spr_u201D_;
      }
   }

   private static com.spire.presentation.packages.sprlnga spr_u2541__u203C__uFEFF__u2014_(com.spire.presentation.packages.sprlnga arg0, com.spire.presentation.packages.sprcbha arg1) {
      return arg0;
   }

   private static com.spire.presentation.packages.spruiha spr_u2046__u2030__uFEFF__u2014_(com.spire.presentation.packages.sprcbha arg0) {
      com.spire.presentation.packages.spruiha recoveredValue0 = ((com.spire.presentation.packages.sprcbha)(arg0)).spr_u3027__u252E_();
      com.spire.presentation.packages.spruiha recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         return (com.spire.presentation.packages.spruiha)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprylha recoveredValue3 = new com.spire.presentation.packages.sprylha();
         com.spire.presentation.packages.sprylha recoveredValue4 = recoveredValue3;
         return (com.spire.presentation.packages.spruiha)(recoveredValue4);
      }
   }

   private boolean spr_u2153__u203B__uFEFF__u2014_(int arg0) {
      switch (arg0) {
         case 1: {
         int recoveredValue0 = (int)(1);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return ((recoveredValue0 & 1) != 0);
            }
         }
         }
         case 2: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: default: {
         return ((0 & 1) != 0);
         }
         case 3: {
         return ((1 & 1) != 0);
         }
         case 4: {
         return ((1 & 1) != 0);
         }
         case 5: {
         return ((1 & 1) != 0);
         }
         case 15: {
         return ((1 & 1) != 0);
         }
         case 16: {
         return ((1 & 1) != 0);
         }
      }
   }
}
