package com.spire.presentation.packages;

@sprrsa
public final class spripia {
   private String spr_uFE3B_;
   private boolean spr_u203B_;
   private int spr_u00A7_;
   private String spr_u2046_;
   private String spr_u2122_;
   private String spr_u2021_;
   private sprgtja spr_u2022_;
   private int[] spr_u00AE_;
   private boolean spr_u00A9_;
   private sprspga spr_u2019_;
   private boolean spr_u00B6_;
   private String spr_u201C_;
   private sprgtja spr_u2018_ = new sprgtja();
   public static char[] spr_u2020_;
   private boolean spr_u2026_;
   public static String spr_u203C_ = "()<>@,;:\\\"/[]?={} \t";
   public static char[] spr_u201D_;
   private String spr_u2031_;

   public void spr_u2515__u2553_/* $VF was: spr┕╓ */(String s) {
      this.spr_u2122_ = s == null ? sprraia.spr_u201D_ : s;
   }

   public void spr_u25A4__u2326__uFEFF__u2014_/* $VF was: spr▤⌦﻿— */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   public spripia(String s, String s1) {
      this();
      this.spr_u2503__u00AC_/* $VF was: spr┃¬ */(s);
      this.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s1);
   }

   @Override
   public String toString() {
      return this.spr_u00A9__u232B__uFEFF__u2014_/* $VF was: spr©⌫﻿— */(null);
   }

   public boolean spr_u258D__u2326__uFEFF__u2014_/* $VF was: spr▍⌦﻿— */() {
      return this.spr_u203B_;
   }

   public void spr_u2522__u2326__uFEFF__u2014_/* $VF was: spr┢⌦﻿— */(boolean i) {
      if (i) {
         sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */().spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2018_);
      }
   }

   public void spr_u2543__u2326__uFEFF__u2014_/* $VF was: spr╃⌦﻿— */(boolean i) {
      this.spr_u203B_ = (boolean)i;
   }

   public sprspga spr_u201D__u2326__uFEFF__u2014_/* $VF was: spr”⌦﻿— */() {
      return this.spr_u2019_;
   }

   public void spr_u2103__u2326__uFEFF__u2014_/* $VF was: spr℃⌦﻿— */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         this.spr_u2021_ = sprraia.spr_u201D_;
      } else if (s.charAt(0) == '"' && s.charAt(s.length() - 1) == '"') {
         this.spr_u2021_ = s;
         String[] astring;
         int[] aint = new int[sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(astring = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(this.spr_u2021_, spr_u201D_)).spr_u2031__u2013_/* $VF was: spr‱– */()];
         boolean flag1 = true;
         this.spr_u00AE_ = aint;

         int i;
         for (int j = i = 0; j < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00AE_).spr_u2031__u2013_/* $VF was: spr‱– */(); j = ++i) {
            this.spr_u00AE_[i] = Integer.MIN_VALUE;
            if (astring[i].length() != 0) {
               try {
                  this.spr_u00AE_[i] = sprmija.spr_u251E__u2512_/* $VF was: spr┞┒ */(astring[i]);
               } catch (sprcqq sprcqq) {
                  String[] astring1 = new String[4];
                  boolean flag = true;
                  astring1[0] = sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00103!{c\u000b+)0|y|");
                  astring1[1] = s;
                  astring1[2] = sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "J\\\u001d\u001d\u001f\bM\u0013\u000b\\\u0019\u0014\b\\\u000e\u0013\u0002\u0017\u0004\u0019M\u0015\u001e\\\u0004\u0012\u001b\u001d\u0001\u0015\tRM5\u0003\n\f\u0010\u0004\u0018M\n\f\u0010\u0018\u0019W\\"
                  );
                  astring1[3] = astring[i];
                  throw new sprpsia(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1), sprcqq);
               }
            }
         }

         this.spr_u2554__u21C7_/* $VF was: spr╔⇇ */(1);
      } else {
         String[] astring2 = new String[3];
         boolean flag2 = true;
         astring2[0] = sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00103!{c\u000b+)0|y|");
         astring2[1] = s;
         astring2[2] = sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "J\\\u001d\u001d\u001f\bM\u0013\u000b\\\u0019\u0014\b\\\u000e\u0013\u0002\u0017\u0004\u0019M\u0015\u001e\\\u0004\u0012\u001b\u001d\u0001\u0015\tRM,\u0002\u000e\u0019\\\u0000\t\u001e\bM\u001e\b\\\b\u0012\u000e\u0010\u0002\u000f\b\u0018M\u001e\u0014\\\t\u0013\u0018\u001e\u0001\u0019M\r\u0018\u0013\u0019\u0019\u001eR"
         );
         throw new sprpsia(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring2));
      }
   }

   static {
      char[] achar = new char[7];
      boolean flag = true;
      achar[0] = ' ';
      achar[1] = '=';
      achar[2] = ';';
      achar[3] = ',';
      achar[4] = '\n';
      achar[5] = '\r';
      achar[6] = '\t';
      spr_u2020_ = achar;
      achar = new char[2];
      flag = true;
      achar[0] = '"';
      achar[1] = ',';
      spr_u201D_ = achar;
   }

   public void spr_u2328__u2503_/* $VF was: spr⌨┃ */(String s) {
      this.spr_u2046_ = s == null ? sprraia.spr_u201D_ : s;
   }

   public spripia(String s, String s1, String s2, String s3) {
      this(s, s1, s2);
      this.spr_u2030__u215D_/* $VF was: spr‰⅝ */(s3);
   }

   @Override
   public boolean equals(Object object) {
      spripia spripia;
      return (spripia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, spripia.class)) != null
         && sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(this.spr_uFE3B_, spripia.spr_uFE3B_, true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0
         && sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(this.spr_u201C_, spripia.spr_u201C_, false, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0
         && sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(
               this.spr_u233C__u224B_/* $VF was: spr⌼≋ */(), spripia.spr_u233C__u224B_/* $VF was: spr⌼≋ */(), false, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
            )
            == 0
         && sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(this.spr_u2031_, spripia.spr_u2031_, true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0
         && this.spr_u00A7_ == spripia.spr_u00A7_;
   }

   public int[] spr_u06E9__u2326__uFEFF__u2014_/* $VF was: spr۩⌦﻿— */() {
      return this.spr_u00AE_;
   }

   public void spr_u233E__u2326__uFEFF__u2014_/* $VF was: spr⌾⌦﻿— */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public void spr_u2554__u21C7_/* $VF was: spr╔⇇ */(int i) {
      if (i >= 0 && i <= 10) {
         this.spr_u00A7_ = i;
      } else {
         this.spr_u00A7_ = 0;
      }
   }

   public String spr_u00A9__u232B__uFEFF__u2014_/* $VF was: spr©⌫﻿— */(sprspga sprspga) {
      if (this.spr_uFE3B_.length() == 0) {
         return sprraia.spr_u201D_;
      }

      sprghha sprghha = new sprghha(64);
      if (this.spr_u00A7_ > 0) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0012>6(-4*f"))
            .spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(this.spr_u00A7_)
            .spr_u253F__u2523_/* $VF was: spr┿┣ */(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\\"));
      }

      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_uFE3B_).spr_u253F__u2523_/* $VF was: spr┿┣ */("=").spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u201C_);
      if (this.spr_u00A7_ == 0) {
         return sprghha.toString();
      }

      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u2122_)) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f{`\u000b%/,f")).spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2122_);
      }

      boolean flag = sprspga == null || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprspga.spr_u250E__u215D_/* $VF was: spr┎⅝ */(), this.spr_u2031_);
      if (flag && !sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u2031_)) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\\I8\u0002\u0011\f\u0015\u0003A")).spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2031_);
      }

      if (this.spr_u2021_ != null && this.spr_u2021_.length() != 0) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f{`\u000b+)0f")).spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2021_);
      }

      return sprghha.toString();
   }

   public void spr_u00A7__u2326__uFEFF__u2014_/* $VF was: spr§⌦﻿— */(int[] aint) {
      this.spr_u00AE_ = aint;
   }

   public spripia(String s, String s1, String s2) {
      this(s, s1);
      this.spr_u2515__u2553_/* $VF was: spr┕╓ */(s2);
   }

   public spripia() {
      this.spr_u2022_ = new sprgtja();
      sprgtja.spr_u2042_.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2018_);
      sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */().spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2022_);
      this.spr_u2031_ = sprraia.spr_u201D_;
      this.spr_uFE3B_ = sprraia.spr_u201D_;
      this.spr_u201C_ = sprraia.spr_u201D_;
      this.spr_u2046_ = sprraia.spr_u201D_;
      this.spr_u2021_ = sprraia.spr_u201D_;
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         throw new sprpsia(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u001d\u0000\u0019M\u001f\f\u0012\u0003\u0013\u0019\\\u000f\u0019M\u0019\u0000\f\u0019\u0005"));
      }

      if (s.charAt(0) != '$' && sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u2020_) == -1) {
         this.spr_uFE3B_ = s;
      } else {
         this.spr_uFE3B_ = sprraia.spr_u201D_;
         throw new sprpsia(sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n:)>d8+50:-57{-52:(2 {'3%)%80>6("));
      }
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u00A7_;
   }

   public void spr_u25D1__u2326__uFEFF__u2014_/* $VF was: spr◑⌦﻿— */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public String spr_u2120__u2500_/* $VF was: spr℠─ */() {
      return this.spr_u2046_;
   }

   public boolean spr_u2593__u2326__uFEFF__u2014_/* $VF was: spr▓⌦﻿— */() {
      return sprgtja.spr_u00B6__u2440__uFEFF__u2014_/* $VF was: spr¶⑀﻿— */(this.spr_u2018_, sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */())
         && sprgtja.spr_u2547__u2440__uFEFF__u2014_/* $VF was: spr╇⑀﻿— */(this.spr_u2018_, sprgtja.spr_u2042_);
   }

   public boolean spr_u2447__u232B__uFEFF__u2014_/* $VF was: spr⑇⌫﻿— */() {
      return this.spr_u00A9_;
   }

   public sprgtja spr_u25A7__u2326__uFEFF__u2014_/* $VF was: spr▧⌦﻿— */() {
      return this.spr_u2018_;
   }

   public String spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      return this.spr_u2122_ == null ? sprraia.spr_u201D_ : this.spr_u2122_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_uFE3B_;
   }

   public void spr_u2030__u215D_/* $VF was: spr‰⅝ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         this.spr_u2031_ = sprraia.spr_u201D_;
         this.spr_u25D1__u2326__uFEFF__u2014_/* $VF was: spr◑⌦﻿— */(false);
      } else {
         this.spr_u2031_ = s;
         Object object = null;
         sprdyia[] asprdyia1 = new sprdyia[1];
         boolean flag1 = true;
         asprdyia1[0] = (sprdyia)object;
         sprdyia[] asprdyia = asprdyia1;
         boolean flag = sprdyia.spr_u25D0__u2247__uFEFF__u2014_/* $VF was: spr◐≇﻿— */(s, asprdyia);
         object = asprdyia[0];
         if (flag) {
            this.spr_u25D1__u2326__uFEFF__u2014_/* $VF was: spr◑⌦﻿— */(false);
         } else {
            this.spr_u25D1__u2326__uFEFF__u2014_/* $VF was: spr◑⌦﻿— */(true);
         }
      }
   }

   public void spr_u2512__u2326__uFEFF__u2014_/* $VF was: spr┒⌦﻿— */(sprspga sprspga) {
      this.spr_u2019_ = sprspga;
   }

   public sprgtja spr_u232D__u2501_/* $VF was: spr⌭━ */() {
      return this.spr_u2022_;
   }

   public String spr_u21A1__u232B__uFEFF__u2014_/* $VF was: spr↡⌫﻿— */() {
      if (this.spr_uFE3B_.length() == 0) {
         return sprraia.spr_u201D_;
      }

      sprghha sprghha = new sprghha(64);
      if (this.spr_u00A7_ > 0) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u0019\u001f\u000f\u0004\u0013\u0003A"))
            .spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(this.spr_u00A7_)
            .spr_u253F__u2523_/* $VF was: spr┿┣ */(sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("`"));
      }

      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_uFE3B_).spr_u253F__u2523_/* $VF was: spr┿┣ */("=").spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u201C_);
      if (this.spr_u2122_ != null && this.spr_u2122_.length() != 0) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("V,\f\b\u0005A"))
            .spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2444__u232B__uFEFF__u2014_/* $VF was: spr⑄⌫﻿— */(this.spr_u2122_));
      }

      if (this.spr_u2031_ != null && this.spr_u2031_.length() != 0) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001f+6%2*f"))
            .spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2444__u232B__uFEFF__u2014_/* $VF was: spr⑄⌫﻿— */(this.spr_u2031_));
      }

      if (this.spr_u2021_ != null && this.spr_u2021_.length() != 0) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("V,\u0002\u000e\u0019A")).spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2021_);
      }

      return sprghha.toString();
   }

   @Override
   public int hashCode() {
      return spr_u2516__u2326__uFEFF__u2014_/* $VF was: spr┖⌦﻿— */(
         sprjzja.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */().spr_u252B__u2018_/* $VF was: spr┫‘ */(this.spr_uFE3B_),
         this.spr_u201C_.hashCode(),
         this.spr_u233C__u224B_/* $VF was: spr⌼≋ */().hashCode(),
         sprjzja.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */().spr_u252B__u2018_/* $VF was: spr┫‘ */(this.spr_u2031_),
         this.spr_u00A7_
      );
   }

   public String spr_u2580__u250A_/* $VF was: spr▀┊ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u252A__u2247__uFEFF__u2014_/* $VF was: spr┪≇﻿— */() {
      return this.spr_u00B6_;
   }

   public void spr_u25CD__u2506_/* $VF was: spr◍┆ */(String s) {
      if (s == null) {
         this.spr_u201C_ = sprraia.spr_u201D_;
      } else {
         this.spr_u201C_ = s;
      }
   }

   public String spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */() {
      return this.spr_u2021_;
   }

   public boolean spr_u254B__u2326__uFEFF__u2014_/* $VF was: spr╋⌦﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u251B__u2326__uFEFF__u2014_/* $VF was: spr┛⌦﻿— */(sprgtja sprgtja) {
      sprgtja.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2018_);
   }

   private java.lang.String spr_u2444__u232B__uFEFF__u2014_(java.lang.String arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.spripia)(this)).spr_u00A7_;
      if (recoveredValue0 == 0) {
         return (java.lang.String)(arg0);
      } else {
         boolean recoveredValue1 = this.spr_u2526__u2326__uFEFF__u2014_((java.lang.String)(arg0));
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            return (java.lang.String)(arg0);
         }
         java.lang.String[] recoveredValue2 = new java.lang.String[3];
         java.lang.String recoveredValue3 = "y";
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprcty.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
         ((java.lang.Object[])(recoveredValue2))[0] = recoveredValue4;
         java.lang.String recoveredValue5 = "^";
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
         java.lang.String recoveredValue7 = "\u0018y";
         java.lang.String recoveredValue8 = com.spire.presentation.packages.sprcty.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
         java.lang.String recoveredValue9 = com.spire.presentation.packages.sprraia.spr_u224C__u222B__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue8));
         ((java.lang.Object[])(recoveredValue2))[1] = recoveredValue9;
         java.lang.String recoveredValue10 = "^";
         java.lang.String recoveredValue11 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
         ((java.lang.Object[])(recoveredValue2))[2] = recoveredValue11;
         java.lang.String recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue2));
         return (java.lang.String)(recoveredValue12);
      }
   }

   private static int spr_u2516__u2326__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3, int arg4) {
      int recoveredValue0 = (arg1 << 13);
      int recoveredValue1 = (arg1 >> 19);
      int recoveredValue2 = (recoveredValue0 | recoveredValue1);
      int recoveredValue3 = (arg0 ^ recoveredValue2);
      int recoveredValue4 = (arg2 << 26);
      int recoveredValue5 = (arg2 >> 6);
      int recoveredValue6 = (recoveredValue4 | recoveredValue5);
      int recoveredValue7 = (recoveredValue3 ^ recoveredValue6);
      int recoveredValue8 = (arg3 << 7);
      int recoveredValue9 = (arg3 >> 25);
      int recoveredValue10 = (recoveredValue8 | recoveredValue9);
      int recoveredValue11 = (recoveredValue7 ^ recoveredValue10);
      int recoveredValue12 = (arg4 << 20);
      int recoveredValue13 = (arg4 >> 12);
      int recoveredValue14 = (recoveredValue12 | recoveredValue13);
      int recoveredValue15 = (recoveredValue11 ^ recoveredValue14);
      return (int)(recoveredValue15);
   }

   private boolean spr_u2526__u2326__uFEFF__u2014_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= recoveredValue1) {
            return ((1 & 1) != 0);
         } else {
            char recoveredValue6 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue3));
            char recoveredValue7 = recoveredValue6;
            if (recoveredValue6 < 32) {
               return ((0 & 1) != 0);
            } else {
               if (recoveredValue7 >= 127) {
                  return ((0 & 1) != 0);
               } else {
                  java.lang.String recoveredValue8 = com.spire.presentation.packages.spripia.spr_u203C_;
                  int recoveredValue9 = com.spire.presentation.packages.sprraia.spr_u2522__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue8), (char)(recoveredValue7));
                  if (recoveredValue9 == -1) {
                     int recoveredValue10 = recoveredValue3 + (1);
                     int recoveredValue11 = (int)(recoveredValue10);
                     int recoveredValue12 = (int)(recoveredValue10);
                     recoveredValue3 = recoveredValue11;
                     recoveredValue4 = recoveredValue12;
                     continue looprecoveredValue5;
                  } else {
                     return ((0 & 1) != 0);
                  }
               }
            }
         }
      }
   }
}
