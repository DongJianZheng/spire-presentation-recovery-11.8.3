package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartTextArea;

public final class sprmuha implements sprana {
   public int spr_uFE3B_ = 0;
   public int spr_u203B_;
   public int spr_u00A7_;
   public static final int spr_u2046_ = 1;
   public int spr_u2122_;
   public sprmvha spr_u2021_;
   public boolean spr_u2022_;
   public int[] spr_u00AE_;
   public boolean spr_u00A9_;
   public int spr_u2019_;
   public int[] spr_u00B6_;
   public int spr_u201C_;
   public CharSequence spr_u2018_;
   public static final int spr_u2020_ = 0;
   public boolean spr_u2026_;
   public int spr_u203C_ = -1;
   public boolean spr_u201D_;
   public int spr_u2031_;

   public sprmuha spr_u2507__u222B__uFEFF__u2014_/* $VF was: spr┇∫﻿— */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
      return this;
   }

   public boolean spr_u2157__u21C6__uFEFF__u2014_/* $VF was: spr⅗⇆﻿— */() {
      return this.spr_u2022__u222B__uFEFF__u2014_/* $VF was: spr•∫﻿— */(this.spr_u2031_, 0);
   }

   @Override
   public int spr_u2502__u00AE_/* $VF was: spr│® */() {
      if (this.spr_u203C_ < 0) {
         throw new IllegalStateException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0014\"\u0016c\u000fa\u0013\"\u001at\u001ak\u0017c\u0019n\u001e"));
      } else {
         return this.spr_u2122_;
      }
   }

   @Override
   public String spr_uFE3C__u2019_/* $VF was: spr︼’ */() {
      return this.spr_u2526__u2019_/* $VF was: spr┦’ */(0);
   }

   public sprana spr_u2588__u21C6__uFEFF__u2014_/* $VF was: spr█⇆﻿— */() {
      sprmuha sprmuha = new sprmuha(this.spr_u2021_, this.spr_u2018_.toString());
      sprmuha.spr_u203C_ = this.spr_u203C_;
      sprmuha.spr_u2122_ = this.spr_u2122_;
      sprmuha.spr_u00AE_ = (int[])this.spr_u00AE_.clone();
      return sprmuha;
   }

   @Override
   public int spr_u2534__u2019_/* $VF was: spr┴’ */(int i) {
      if (this.spr_u203C_ < 0) {
         throw new IllegalStateException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("jM\u0004OEVGJ\u0004CRCMNE@HG"));
      } else if (i > this.spr_u322B__u20E1__u2018_/* $VF was: spr㈫⃡‘ */()) {
         throw new IndexOutOfBoundsException(new StringBuilder().insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("5m[e\tm\u000er[")).append(i).toString());
      } else {
         return this.spr_u00AE_[i * 2 + 1];
      }
   }

   public boolean spr_u2523__u21C6__uFEFF__u2014_/* $VF was: spr┣⇆﻿— */() {
      int i = this.spr_u2122_;
      if (this.spr_u2122_ == this.spr_u203C_) {
         i++;
      }

      if (i < this.spr_u2031_) {
         i = this.spr_u2031_;
      }

      if (i <= this.spr_u00A7_) {
         return this.spr_u2020__u222B__uFEFF__u2014_/* $VF was: spr†∫﻿— */(i);
      }

      int j;
      for (int k = j = 0; k < this.spr_u00AE_.length; k = j) {
         this.spr_u00AE_[j++] = -1;
      }

      return false;
   }

   public CharSequence spr_u2587__u21C6__uFEFF__u2014_/* $VF was: spr▇⇆﻿— */(int i, int j) {
      return this.spr_u2018_.subSequence(i, j);
   }

   public sprmuha spr_u2504_/* $VF was: spr┄ */() {
      int l = 0;
      this.spr_u203C_ = -1;
      this.spr_u2122_ = 0;
      this.spr_u2019_ = -1;

      for (int i = 0; l < this.spr_u00AE_.length; l = i) {
         this.spr_u00AE_[i++] = -1;
      }

      int j;
      for (int k = j = 0; k < this.spr_u00B6_.length; k = j) {
         this.spr_u00B6_[j++] = -1;
      }

      this.spr_u201C_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u00A7_ = this.spr_u2120__u25A1_/* $VF was: spr℠□ */();
      return this;
   }

   @Override
   public int spr_u25D1__u2018_/* $VF was: spr◑‘ */() {
      if (this.spr_u203C_ < 0) {
         throw new IllegalStateException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("jM\u0004OEVGJ\u0004CRCMNE@HG"));
      } else {
         return this.spr_u203C_;
      }
   }

   public int spr_u2579__u222B__uFEFF__u2014_/* $VF was: spr╹∫﻿— */() {
      return this.spr_u00A7_;
   }

   public boolean spr_u2547__u21C6__uFEFF__u2014_/* $VF was: spr╇⇆﻿— */(int i) {
      int j = this.spr_u2120__u25A1_/* $VF was: spr℠□ */();
      if (i >= 0 && i <= j) {
         this.spr_u2504_/* $VF was: spr┄ */();
         return this.spr_u2020__u222B__uFEFF__u2014_/* $VF was: spr†∫﻿— */(i);
      } else {
         throw new IndexOutOfBoundsException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("2n\u0017g\u001cc\u0017\"\bv\u001ap\u000f\"\u0012l\u001fg\u0003"));
      }
   }

   public boolean spr_u2525__u21C6__uFEFF__u2014_/* $VF was: spr┥⇆﻿— */() {
      return this.spr_u2026_;
   }

   public StringBuffer spr_u2242__u222B__uFEFF__u2014_/* $VF was: spr≂∫﻿— */(StringBuffer stringbuffer) {
      stringbuffer.append(this.spr_u2018_, this.spr_u201C_, this.spr_u2120__u25A1_/* $VF was: spr℠□ */());
      return stringbuffer;
   }

   @Override
   public String spr_u2526__u2019_/* $VF was: spr┦’ */(int i) {
      if (this.spr_u203C_ < 0) {
         throw new IllegalStateException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("jM\u0004OEVGJ\u0004DKWJF"));
      } else if (i >= 0 && i <= this.spr_u322B__u20E1__u2018_/* $VF was: spr㈫⃡‘ */()) {
         return this.spr_u00AE_[i * 2] != -1 && this.spr_u00AE_[i * 2 + 1] != -1
            ? this.spr_u2587__u21C6__uFEFF__u2014_/* $VF was: spr▇⇆﻿— */(this.spr_u00AE_[i * 2], this.spr_u00AE_[i * 2 + 1]).toString()
            : null;
      } else {
         throw new IndexOutOfBoundsException(new StringBuilder().insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("5m[e\tm\u000er[")).append(i).toString());
      }
   }

   public sprmvha spr_u258D__u21C6__uFEFF__u2014_/* $VF was: spr▍⇆﻿— */() {
      return this.spr_u2021_;
   }

   public sprmuha spr_u258A__u21C6__uFEFF__u2014_/* $VF was: spr▊⇆﻿— */(int i, int j) {
      if (i < 0 || i > this.spr_u2120__u25A1_/* $VF was: spr℠□ */()) {
         throw new IndexOutOfBoundsException("start");
      }

      if (j < 0 || j > this.spr_u2120__u25A1_/* $VF was: spr℠□ */()) {
         throw new IndexOutOfBoundsException("end");
      }

      if (i > j) {
         throw new IndexOutOfBoundsException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("QPCVV\u0004\u001c\u0004GJF"));
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_ = i;
      this.spr_u00A7_ = j;
      return this;
   }

   public boolean spr_u2446__u222B__uFEFF__u2014_/* $VF was: spr⑆∫﻿— */() {
      return this.spr_u2022_;
   }

   public sprmuha() {
      this.spr_u2122_ = 0;
      this.spr_u2019_ = -1;
      this.spr_u201C_ = 0;
      this.spr_u2026_ = false;
      this.spr_u00A9_ = true;
   }

   public boolean spr_u2022__u222B__uFEFF__u2014_/* $VF was: spr•∫﻿— */(int i, int j) {
      this.spr_u2022_ = false;
      this.spr_u201D_ = false;
      i = i < 0 ? 0 : i;
      this.spr_u203C_ = i;
      this.spr_u2019_ = this.spr_u2019_ < 0 ? i : this.spr_u2019_;

      int k;
      for (int l = k = 0; l < this.spr_u00AE_.length; l = k) {
         this.spr_u00AE_[k++] = -1;
      }

      this.spr_uFE3B_ = j;
      boolean flag;
      if (!(flag = this.spr_u2021_.spr_u00AC_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(this, i, this.spr_u2018_))) {
         this.spr_u203C_ = -1;
      }

      this.spr_u2019_ = this.spr_u2122_;
      return flag;
   }

   public int spr_u2120__u25A1_/* $VF was: spr℠□ */() {
      return this.spr_u2018_.length();
   }

   public String spr_u25A7__u21C6__uFEFF__u2014_/* $VF was: spr▧⇆﻿— */(String s) {
      if (s == null) {
         throw new NullPointerException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tg\u000bn\u001aa\u001eo\u001el\u000f"));
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      if (!this.spr_u2523__u21C6__uFEFF__u2014_/* $VF was: spr┣⇆﻿— */()) {
         return this.spr_u2018_.toString();
      }

      StringBuffer stringbuffer = new StringBuffer();
      this.spr_u2444__u222B__uFEFF__u2014_/* $VF was: spr⑄∫﻿— */(stringbuffer, s);
      this.spr_u2242__u222B__uFEFF__u2014_/* $VF was: spr≂∫﻿— */(stringbuffer);
      return stringbuffer.toString();
   }

   public sprmuha(sprmvha sprmvha, CharSequence charsequence) {
      this.spr_u2122_ = 0;
      this.spr_u2019_ = -1;
      this.spr_u201C_ = 0;
      this.spr_u2026_ = false;
      this.spr_u00A9_ = true;
      this.spr_u2021_ = sprmvha;
      this.spr_u2018_ = charsequence;
      int[] aint1 = new int[Math.max(sprmvha.spr_u00AE_, 10) * 2];
      boolean flag1 = true;
      this.spr_u00AE_ = aint1;
      int[] aint = new int[sprmvha.spr_u203B_];
      boolean flag = true;
      this.spr_u00B6_ = aint;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public boolean spr_u06E9__u222B__uFEFF__u2014_/* $VF was: spr۩∫﻿— */() {
      return this.spr_u00A9_;
   }

   public sprmuha spr_u257A__u222B__uFEFF__u2014_/* $VF was: spr╺∫﻿— */(sprmvha sprmvha) {
      if (sprmvha == null) {
         throw new IllegalArgumentException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("tCPVAPJ\u0002GCJLKV\u0004@A\u0002JWHN"));
      }

      this.spr_u2021_ = sprmvha;
      int[] aint1 = new int[Math.max(sprmvha.spr_u00AE_, 10) * 2];
      boolean flag1 = true;
      this.spr_u00AE_ = aint1;
      int[] aint = new int[sprmvha.spr_u203B_];
      boolean flag = true;
      this.spr_u00B6_ = aint;

      int i;
      for (int k = i = 0; k < this.spr_u00AE_.length; k = i) {
         this.spr_u00AE_[i++] = -1;
      }

      for (int j = i = 0; j < this.spr_u00B6_.length; j = i) {
         this.spr_u00B6_[i++] = -1;
      }

      return this;
   }

   public sprmuha spr_u2590__u21C6__uFEFF__u2014_/* $VF was: spr▐⇆﻿— */(boolean i) {
      this.spr_u2026_ = (boolean)i;
      return this;
   }

   public char spr_u2527__u25CD_/* $VF was: spr┧◍ */(int i) {
      return this.spr_u2018_.charAt(i);
   }

   public String spr_u25D0__u21C6__uFEFF__u2014_/* $VF was: spr◐⇆﻿— */(String s) {
      if (s == null) {
         throw new NullPointerException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("5w\u0017n[e\tm\u000er[l\u001ao\u001e"));
      }

      if (this.spr_u203C_ < 0) {
         throw new IllegalStateException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("jM\u0004OEVGJ\u0004DKWJF"));
      }

      if (!this.spr_u2021_.spr_u2503__u222B__uFEFF__u2014_/* $VF was: spr┃∫﻿— */().containsKey(s)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0014\"\u001cp\u0014w\u000b\"\fk\u000fj[l\u001ao\u001e\"G"))
               .append(s)
               .append(">")
               .toString()
         );
      }

      int i = this.spr_u2021_.spr_u2503__u222B__uFEFF__u2014_/* $VF was: spr┃∫﻿— */().get(s);
      return this.spr_u00AE_[i * 2] != -1 && this.spr_u00AE_[i * 2 + 1] != -1
         ? this.spr_u2587__u21C6__uFEFF__u2014_/* $VF was: spr▇⇆﻿— */(this.spr_u00AE_[i * 2], this.spr_u00AE_[i * 2 + 1]).toString()
         : null;
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();
      stringbuilder.append(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("HETE\fQVMN\nPAEAZ\noEVGJAP"));
      stringbuilder.append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */(" r\u001av\u000fg\tlF") + this.spr_u258D__u21C6__uFEFF__u2014_/* $VF was: spr▍⇆﻿— */());
      stringbuilder.append(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004PAEMMJ\u001f"));
      stringbuilder.append(this.spr_u2530__u21C6__uFEFF__u2014_/* $VF was: spr┰⇆﻿— */() + "," + this.spr_u2579__u222B__uFEFF__u2014_/* $VF was: spr╹∫﻿— */());
      stringbuilder.append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("[n\u001aq\u000fo\u001av\u0018jF"));
      if (this.spr_u203C_ >= 0 && this.spr_uFE3C__u2019_/* $VF was: spr︼’ */() != null) {
         stringbuilder.append(this.spr_uFE3C__u2019_/* $VF was: spr︼’ */());
      }

      stringbuilder.append("]");
      return stringbuilder.toString();
   }

   @Override
   public int spr_u322B__u20E1__u2018_/* $VF was: spr㈫⃡‘ */() {
      return this.spr_u2021_.spr_u00AE_ - 1;
   }

   public boolean spr_u2122__u21C6__uFEFF__u2014_/* $VF was: spr™⇆﻿— */() {
      return this.spr_u201D_;
   }

   public boolean spr_u257E__u21C6__uFEFF__u2014_/* $VF was: spr╾⇆﻿— */() {
      return this.spr_u2022__u222B__uFEFF__u2014_/* $VF was: spr•∫﻿— */(this.spr_u2031_, 1);
   }

   public int spr_u2530__u21C6__uFEFF__u2014_/* $VF was: spr┰⇆﻿— */() {
      return this.spr_u2031_;
   }

   public static String spr_u2026__u222B__uFEFF__u2014_/* $VF was: spr…∫﻿— */(String s) {
      if (s.indexOf(92) == -1 && s.indexOf(36) == -1) {
         return s;
      }

      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < s.length(); j = i) {
         char c0;
         if ((c0 = s.charAt(i)) == '\\' || c0 == '$') {
            stringbuilder.append('\\');
         }

         i++;
         stringbuilder.append(c0);
      }

      return stringbuilder.toString();
   }

   public String spr_u252A__u21C6__uFEFF__u2014_/* $VF was: spr┪⇆﻿— */(String s) {
      this.spr_u2504_/* $VF was: spr┄ */();
      boolean flag = this.spr_u2523__u21C6__uFEFF__u2014_/* $VF was: spr┣⇆﻿— */();
      if (!flag) {
         return this.spr_u2018_.toString();
      }

      StringBuffer stringbuffer = new StringBuffer();

      do {
         this.spr_u2444__u222B__uFEFF__u2014_/* $VF was: spr⑄∫﻿— */(stringbuffer, s);
         flag = this.spr_u2523__u21C6__uFEFF__u2014_/* $VF was: spr┣⇆﻿— */();
      } while (flag);

      this.spr_u2242__u222B__uFEFF__u2014_/* $VF was: spr≂∫﻿— */(stringbuffer);
      return stringbuffer.toString();
   }

   @Override
   public int spr_u252B__u2019_/* $VF was: spr┫’ */(int i) {
      if (this.spr_u203C_ < 0) {
         throw new IllegalStateException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("jM\u0004OEVGJ\u0004CRCMNE@HG"));
      } else if (i > this.spr_u322B__u20E1__u2018_/* $VF was: spr㈫⃡‘ */()) {
         throw new IndexOutOfBoundsException(new StringBuilder().insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("5m[e\tm\u000er[")).append(i).toString());
      } else {
         return this.spr_u00AE_[i * 2];
      }
   }

   public sprmuha spr_u251F__u222B__uFEFF__u2014_/* $VF was: spr┟∫﻿— */(CharSequence charsequence) {
      this.spr_u2018_ = charsequence;
      return this.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprmuha spr_u2444__u222B__uFEFF__u2014_/* $VF was: spr⑄∫﻿— */(StringBuffer stringbuffer, String s) {
      if (this.spr_u203C_ < 0) {
         throw new IllegalStateException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("jM\u0004OEVGJ\u0004CRCMNE@HG"));
      }

      int i = 0;
      StringBuilder stringbuilder = new StringBuilder();

      while (i < s.length()) {
         char c0;
         if ((c0 = s.charAt(i)) == '\\') {
            char c1 = s.charAt(++i);
            i++;
            stringbuilder.append(c1);
         } else if (c0 == '$') {
            c0 = s.charAt(++i);
            int j = -1;
            sprmuha sprmuha;
            if (c0 == '{') {
               StringBuilder stringbuilder2 = new StringBuilder();
               i++;
               StringBuilder stringbuilder1 = stringbuilder2;

               for (int i1 = i;
                  i1 < s.length()
                     && (
                        sprzwha.spr_u2543__u222B__uFEFF__u2014_/* $VF was: spr╃∫﻿— */(c0 = s.charAt(i))
                           || sprzwha.spr_u2535__u222B__uFEFF__u2014_/* $VF was: spr┵∫﻿— */(c0)
                           || sprzwha.spr_u25CF__u2502_/* $VF was: spr●│ */(c0)
                     );
                  i1 = i
               ) {
                  i++;
                  stringbuilder1.append(c0);
               }

               if (stringbuilder1.length() == 0) {
                  throw new IllegalArgumentException(
                     ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0015c\u0016g\u001f\"\u0018c\u000bv\u000ep\u0012l\u001c\"\u001cp\u0014w\u000b\"\u0013c\b\"K\"\u0017g\u0015e\u000fj[l\u001ao\u001e"
                     )
                  );
               }

               if (c0 != '}') {
                  throw new IllegalArgumentException(
                     sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("LEOAF\u0004AERPWVKJE\u0004EVMQR\u0004KW\u0002IKWQMLC\u0002PPEKHKJE\u0004\u0005Y\u0005")
                  );
               }

               String s1;
               if (sprzwha.spr_u25CF__u2502_/* $VF was: spr●│ */((s1 = stringbuilder1.toString()).charAt(0))) {
                  throw new IllegalArgumentException(
                     new StringBuilder()
                        .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u001ar\u000fw\tk\u0015e[e\tm\u000er[l\u001ao\u001e\"\u0000"))
                        .append(s1)
                        .append(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0004QPCVVW\u0002SKPJ\u0004FMEMV\u0004ALCVCGVAP"))
                        .toString()
                  );
               }

               if (!this.spr_u2021_.spr_u2503__u222B__uFEFF__u2014_/* $VF was: spr┃∫﻿— */().containsKey(s1)) {
                  throw new IllegalArgumentException(
                     new StringBuilder()
                        .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0014\"\u001cp\u0014w\u000b\"\fk\u000fj[l\u001ao\u001e\"\u0000"))
                        .append(s1)
                        .append("}")
                        .toString()
                  );
               }

               Object object = this.spr_u2021_.spr_u2503__u222B__uFEFF__u2014_/* $VF was: spr┃∫﻿— */().get(s1);
               i++;
               j = (Integer)object;
               sprmuha = this;
            } else {
               label112: {
                  if ((j = c0 - '0') < 0 || j > 9) {
                     throw new IllegalArgumentException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("kHNAEEN\u0004EVMQR\u0004PADAPALGG"));
                  }

                  i++;
                  boolean flag = false;

                  while (!flag) {
                     if (i >= s.length()) {
                        sprmuha = this;
                        break label112;
                     }

                     int l;
                     if ((l = s.charAt(i) - '0') < 0) {
                        break;
                     }

                     if (l > 9) {
                        sprmuha = this;
                        break label112;
                     }

                     int k = j * 10 + l;
                     if (this.spr_u322B__u20E1__u2018_/* $VF was: spr㈫⃡‘ */() < k) {
                        flag = true;
                     } else {
                        i++;
                        j = k;
                     }
                  }

                  sprmuha = this;
               }
            }

            if (sprmuha.spr_u252B__u2019_/* $VF was: spr┫’ */(j) != -1 && this.spr_u2534__u2019_/* $VF was: spr┴’ */(j) != -1) {
               stringbuilder.append(this.spr_u2018_, this.spr_u252B__u2019_/* $VF was: spr┫’ */(j), this.spr_u2534__u2019_/* $VF was: spr┴’ */(j));
            }
         } else {
            i++;
            stringbuilder.append(c0);
         }
      }

      stringbuffer.append(this.spr_u2018_, this.spr_u201C_, this.spr_u203C_);
      stringbuffer.append(stringbuilder);
      this.spr_u201C_ = this.spr_u2122_;
      return this;
   }

   public boolean spr_u2020__u222B__uFEFF__u2014_/* $VF was: spr†∫﻿— */(int i) {
      this.spr_u2022_ = false;
      this.spr_u201D_ = false;
      i = i < 0 ? 0 : i;
      this.spr_u203C_ = i;
      this.spr_u2019_ = this.spr_u2019_ < 0 ? i : this.spr_u2019_;

      int j;
      for (int k = j = 0; k < this.spr_u00AE_.length; k = j) {
         this.spr_u00AE_[j++] = -1;
      }

      this.spr_uFE3B_ = 0;
      boolean flag;
      if (!(flag = this.spr_u2021_.spr_u201C_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(this, i, this.spr_u2018_))) {
         this.spr_u203C_ = -1;
      }

      this.spr_u2019_ = this.spr_u2122_;
      return flag;
   }
}
