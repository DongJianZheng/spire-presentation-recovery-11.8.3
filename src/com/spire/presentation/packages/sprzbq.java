package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public final class sprzbq {
   public String spr_u00B6_ = "";
   public String spr_u201C_;
   public String spr_u2018_ = "";
   public List<String> spr_u2020_;
   public int spr_u2026_ = -1;
   public String spr_u203C_;
   public final List<String> spr_u201D_ = new ArrayList<>();
   public String spr_u2031_;

   public sprzbq spr_u2512__u2533_/* $VF was: spr┒┳ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0014q\u0015v\u001fv*s\ta\r}\bvZ/G2\u0014g\u0016~"));
      }

      this.spr_u2018_ = sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
      return this;
   }

   public sprzbq() {
      this.spr_u201D_.add("");
   }

   public sprzbq spr_u2580__u2534_/* $VF was: spr▀┴ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("zm|l{f{S~ww#\">?mjos"));
      }

      if (!s.startsWith("/")) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f|\u001fj\nw\u0019f\u001fvZw\u0014q\u0015v\u001fv*s\u000ez@2"))
               .append(s)
               .toString()
         );
      }

      this.spr_u251C__u2533_/* $VF was: spr├┳ */(s, 0, s.length());
      return this;
   }

   public sprzbq spr_u06E9__u2533_/* $VF was: spr۩┳ */(String s, String s1) {
      this.spr_u250F__u2533_/* $VF was: spr┏┳ */(s);
      this.spr_u2509__u2533_/* $VF was: spr┉┳ */(s, s1);
      return this;
   }

   public sprzbq spr_u2545__u2534_/* $VF was: spr╅┴ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("kppk#\">?mjos"));
      }

      String s1;
      if ((s1 = spr_u2540__u2534_/* $VF was: spr╀┴ */(s, 0, s.length())) == null) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0014w\u0002b\u001fq\u000ew\u001e2\u0012}\tf@2")).append(s).toString()
         );
      }

      this.spr_u203C_ = s1;
      return this;
   }

   public sprzbq spr_u2504__u2533_/* $VF was: spr┄┳ */(int i, String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("obkkLfxnzmk#\">?mjos"));
      } else {
         String s1 = sprehq.spr_u2593__u2533_/* $VF was: spr▓┳ */(s, 0, s.length(), " \"<>^`{}|/\\?#", false, false, true);
         if (!this.spr_u3181__u2534_/* $VF was: sprㆁ┴ */(s1) && !this.spr_u215E__u2534_/* $VF was: spr⅞┴ */(s1)) {
            this.spr_u201D_.set(i, s1);
            return this;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0014w\u0002b\u001fq\u000ew\u001e2\ns\u000ezZa\u001fu\u0017w\u0014f@2"))
                  .append(s)
                  .toString()
            );
         }
      }
   }

   public sprzbq spr_u00B6__u2533_/* $VF was: spr¶┳ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("p|kznz#\">?mjos"));
      } else if (s.equalsIgnoreCase("http")) {
         this.spr_u2031_ = "http";
         return this;
      } else if (s.equalsIgnoreCase("https")) {
         this.spr_u2031_ = "https";
         return this;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0014w\u0002b\u001fq\u000ew\u001e2\tq\u0012w\u0017w@2")).append(s).toString()
         );
      }
   }

   public sprzbq spr_u251B__u2533_/* $VF was: spr┛┳ */(String s) {
      this.spr_u201C_ = s != null ? sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, "", true, false, false) : null;
      return this;
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder;
      (stringbuilder = new StringBuilder()).append(this.spr_u2031_);
      stringbuilder.append("://");
      if (!this.spr_u00B6_.isEmpty() || !this.spr_u2018_.isEmpty()) {
         stringbuilder.append(this.spr_u00B6_);
         if (!this.spr_u2018_.isEmpty()) {
            stringbuilder.append(':');
            stringbuilder.append(this.spr_u2018_);
         }

         stringbuilder.append('@');
      }

      sprzbq sprzbq;
      if (this.spr_u203C_.indexOf(58) != -1) {
         stringbuilder.append('[');
         sprzbq = this;
         stringbuilder.append(this.spr_u203C_);
         stringbuilder.append(']');
      } else {
         stringbuilder.append(this.spr_u203C_);
         sprzbq = this;
      }

      int i;
      if ((i = sprzbq.spr_u2589__u2534_/* $VF was: spr▉┴ */()) != sprehq.spr_u25A1__u2534_/* $VF was: spr□┴ */(this.spr_u2031_)) {
         stringbuilder.append(':');
         stringbuilder.append(i);
      }

      sprehq.spr_u250D__u2533_/* $VF was: spr┍┳ */(stringbuilder, this.spr_u201D_);
      if (this.spr_u2020_ != null) {
         stringbuilder.append('?');
         sprehq.spr_u2554__u2533_/* $VF was: spr╔┳ */(stringbuilder, this.spr_u2020_);
      }

      if (this.spr_u201C_ != null) {
         stringbuilder.append('#');
         stringbuilder.append(this.spr_u201C_);
      }

      return stringbuilder.toString();
   }

   public sprzbq spr_u25CD__u2534_/* $VF was: spr◍┴ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("s~pltpq{#\">?mjos"));
      }

      this.spr_u2018_ = sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, " \"':;<=>@[]^`{}|/\\?#", false, false, true);
      return this;
   }

   public com.spire.presentation.packages.sprehq spr_u2535__u2013_() {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprzbq)(this)).spr_u2031_;
      if (!(recoveredValue0 != null)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprwrz.spr_u2156__u201C_((java.lang.String)(("\tq\u0012w\u0017wZ/G2\u0014g\u0016~"))))));
         throw recoveredValue4;
      }
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprzbq)(this)).spr_u203C_;
      if (!(recoveredValue5 != null)) {
         java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprvrb.spr_u2156__u201C_((java.lang.String)(("kppk#\">?mjos"))))));
         throw recoveredValue9;
      }
      com.spire.presentation.packages.sprehq recoveredValue11 = new com.spire.presentation.packages.sprehq((com.spire.presentation.packages.sprzbq)(this), (com.spire.presentation.packages.sprpzp)(null));
      return (com.spire.presentation.packages.sprehq)(recoveredValue11);
   }

   public sprzbq spr_u2530__u2533_/* $VF was: spr┰┳ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u001bf\u0012A\u001fu\u0017w\u0014fZ/G2\u0014g\u0016~"));
      }

      this.spr_u2247__u2533_/* $VF was: spr≇┳ */(s, 0, s.length(), false, false);
      return this;
   }

   public sprzbq spr_u250F__u2533_/* $VF was: spr┏┳ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("m~nz#\">?mjos"));
      }

      if (this.spr_u2020_ == null) {
         return this;
      }

      String s1 = sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, " \"'<>#&=", false, true, true);
      this.spr_u258A__u2534_/* $VF was: spr▊┴ */(s1);
      return this;
   }

   public sprzbq spr_u2595__u2533_/* $VF was: spr▕┳ */() {
      int i = 0;
      int j = this.spr_u201D_.size();

      for (int l = i; l < j; l = i) {
         String s = this.spr_u201D_.get(i);
         this.spr_u201D_.set(i++, sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, "[]", true, false, true));
      }

      if (this.spr_u2020_ != null) {
         i = 0;
         j = this.spr_u2020_.size();

         for (int k = i; k < j; k = ++i) {
            String s1;
            if ((s1 = this.spr_u2020_.get(i)) != null) {
               this.spr_u2020_.set(i, sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s1, "\\^`{|}", true, true, true));
            }
         }
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_ = sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(this.spr_u201C_, " \"#<>\\^`{|}", true, false, false);
      }

      return this;
   }

   public sprzbq spr_u2509__u2533_/* $VF was: spr┉┳ */(String s, String s1) {
      if (s == null) {
         throw new IllegalArgumentException(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014s\u0017wZ/G2\u0014g\u0016~"));
      }

      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new ArrayList<>();
      }

      this.spr_u2020_.add(sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, " \"'<>#&=", false, true, true));
      this.spr_u2020_.add(s1 != null ? sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s1, " \"'<>#&=", false, true, true) : null);
      return this;
   }

   public spryyp spr_u252A__u2534_/* $VF was: spr┪┴ */(sprehq sprehq, String s) {
      int i;
      int j = this.spr_u2157__u2534_/* $VF was: spr⅗┴ */(s, i = this.spr_u2523__u2534_/* $VF was: spr┣┴ */(s, 0, s.length()), s.length());
      if (spr_u257D__u2534_/* $VF was: spr╽┴ */(s, i, j) != -1) {
         if (s.regionMatches(true, i, sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("kkwop%"), 0, 6)) {
            this.spr_u2031_ = "https";
            i += sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012f\u000eb\t(").length();
         } else {
            if (!s.regionMatches(true, i, sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("wwks%"), 0, 5)) {
               return spryyp.spr_u2018_;
            }

            this.spr_u2031_ = "http";
            i += sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u000ef\n(").length();
         }
      } else {
         if (sprehq == null) {
            return spryyp.spr_u2031_;
         }

         this.spr_u2031_ = sprehq.spr_u2529__u2533_/* $VF was: spr┩┳ */(sprehq);
      }

      boolean flag = false;
      boolean flag1 = false;
      int k;
      String s2;
      if ((k = spr_u2538__u2534_/* $VF was: spr┸┴ */(s, i, j)) < 2 && sprehq != null && sprehq.spr_u2529__u2533_/* $VF was: spr┩┳ */(sprehq).equals(this.spr_u2031_)) {
         this.spr_u00B6_ = sprehq.spr_u253D__u2533_/* $VF was: spr┽┳ */();
         this.spr_u2018_ = sprehq.spr_u2515__u2533_/* $VF was: spr┕┳ */();
         this.spr_u203C_ = sprehq.spr_u25A0__u2533_/* $VF was: spr■┳ */(sprehq);
         this.spr_u2026_ = sprehq.spr_u2521__u2534_/* $VF was: spr┡┴ */(sprehq);
         this.spr_u201D_.clear();
         this.spr_u201D_.addAll(sprehq.spr_u257F__u2534_/* $VF was: spr╿┴ */());
         if (i == j || s.charAt(i) == '#') {
            this.spr_u2535__u2533_/* $VF was: spr┵┳ */(sprehq.spr_u258C__u2534_/* $VF was: spr▌┴ */());
         }

         s2 = s;
      } else {
         i += k;

         label88:
         while (true) {
            int l;
            int i1 = (l = sprehq.spr_u2546__u2534_/* $VF was: spr╆┴ */(s, i, j, sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("_,C<<"))) != j ? s.charAt(l) : -1;
            switch (i1) {
               case -1:
               case 35:
               case 47:
               case 63:
               case 92:

                  int i2;
                  if ((i2 = spr_u2547__u2534_/* $VF was: spr╇┴ */(s, i, l)) + 1 < l) {
                     this.spr_u203C_ = spr_u2540__u2534_/* $VF was: spr╀┴ */(s, i, i2);
                     this.spr_u2026_ = spr_u2595__u2534_/* $VF was: spr▕┴ */(s, i2 + 1, l);
                     if (this.spr_u2026_ == -1) {
                        return spryyp.spr_u2026_;
                     }
                  } else {
                     this.spr_u203C_ = spr_u2540__u2534_/* $VF was: spr╀┴ */(s, i, i2);
                     this.spr_u2026_ = sprehq.spr_u25A1__u2534_/* $VF was: spr□┴ */(this.spr_u2031_);
                  }

                  if (this.spr_u203C_ == null) {
                     return spryyp.spr_u2020_;
                  }

                  i = l;
                  s2 = s;
                  break label88;
               case 64:
                  int k2;
                  if (!flag1) {
                     int j1 = sprehq.spr_u2546__u2534_/* $VF was: spr╆┴ */(s, i, l, ":");
                     String s1 = sprehq.spr_u2593__u2533_/* $VF was: spr▓┳ */(s, i, j1, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
                     this.spr_u00B6_ = flag ? new StringBuilder().insert(0, this.spr_u00B6_).append(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7N\"")).append(s1).toString() : s1;
                     if (j1 != l) {
                        flag1 = true;
                        this.spr_u2018_ = sprehq.spr_u2593__u2533_/* $VF was: spr▓┳ */(s, j1 + 1, l, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
                     }

                     flag = true;
                     k2 = l;
                  } else {
                     this.spr_u2018_ = new StringBuilder()
                        .insert(0, this.spr_u2018_)
                        .append(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */(":7/"))
                        .append(sprehq.spr_u2593__u2533_/* $VF was: spr▓┳ */(s, i, l, " \"':;<=>@[]^`{}|/\\?#", true, false, true))
                        .toString();
                     k2 = l;
                  }

                  i = k2 + 1;
            }
         }
      }

      int k1;
      int j2 = k1 = sprehq.spr_u2546__u2534_/* $VF was: spr╆┴ */(s2, i, j, sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("E1"));
      this.spr_u251C__u2533_/* $VF was: spr├┳ */(s, i, k1);
      i = j2;
      if (j2 < j && s.charAt(i) == '?') {
         int l1 = sprehq.spr_u2546__u2534_/* $VF was: spr╆┴ */(s, i, j, "#");
         this.spr_u2020_ = sprehq.spr_u2524__u2533_/* $VF was: spr┤┳ */(sprehq.spr_u2593__u2533_/* $VF was: spr▓┳ */(s, i + 1, l1, " \"'<>#", true, true, true));
         i = l1;
      }

      if (i < j && s.charAt(i) == '#') {
         this.spr_u201C_ = sprehq.spr_u2593__u2533_/* $VF was: spr▓┳ */(s, i + 1, j, "", true, false, false);
      }

      return spryyp.spr_u201D_;
   }

   public sprzbq spr_u2535__u2533_/* $VF was: spr┵┳ */(String s) {
      this.spr_u2020_ = s != null ? sprehq.spr_u2524__u2533_/* $VF was: spr┤┳ */(sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, " \"'<>#", true, true, true)) : null;
      return this;
   }

   public sprzbq spr_u2547__u2533_/* $VF was: spr╇┳ */(int i) {
      if (i > 0 && i <= 65535) {
         this.spr_u2026_ = i;
         return this;
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("jmz{of|wzg?spqk9?")).append(i).toString());
      }
   }

   public int spr_u2589__u2534_/* $VF was: spr▉┴ */() {
      return this.spr_u2026_ != -1 ? this.spr_u2026_ : sprehq.spr_u25A1__u2534_/* $VF was: spr□┴ */(this.spr_u2031_);
   }

   public sprzbq spr_u21C7__u2533_/* $VF was: spr⇇┳ */(int i) {
      this.spr_u201D_.remove(i);
      if (this.spr_u201D_.isEmpty()) {
         this.spr_u201D_.add("");
      }

      return this;
   }

   public sprzbq spr_u25CD__u2533_/* $VF was: spr◍┳ */(String s) {
      this.spr_u201C_ = s != null ? sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, "", false, false, false) : null;
      return this;
   }

   public sprzbq spr_u2579__u2534_/* $VF was: spr╹┴ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fa\u001f`\u0014s\u0017wZ/G2\u0014g\u0016~"));
      }

      this.spr_u00B6_ = sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, " \"':;<=>@[]^`{}|/\\?#", false, false, true);
      return this;
   }

   public sprzbq spr_u252D__u2534_/* $VF was: spr┭┴ */(int i, String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("fq`pgzgObkkLfxnzmk#\">?mjos"));
      } else {
         String s1;
         String s2 = s1 = sprehq.spr_u2593__u2533_/* $VF was: spr▓┳ */(s, 0, s.length(), " \"<>^`{}|/\\?#", true, false, true);
         this.spr_u201D_.set(i, s1);
         if (!this.spr_u3181__u2534_/* $VF was: sprㆁ┴ */(s2) && !this.spr_u215E__u2534_/* $VF was: spr⅞┴ */(s1)) {
            return this;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0014w\u0002b\u001fq\u000ew\u001e2\ns\u000ezZa\u001fu\u0017w\u0014f@2"))
                  .append(s)
                  .toString()
            );
         }
      }
   }

   public sprzbq spr_u2122__u2534_/* $VF was: spr™┴ */(String s, String s1) {
      this.spr_u2021__u2533_/* $VF was: spr‡┳ */(s);
      this.spr_u258E__u2534_/* $VF was: spr▎┴ */(s, s1);
      return this;
   }

   public sprzbq spr_u257A__u2533_/* $VF was: spr╺┳ */(String s) {
      this.spr_u2020_ = s != null ? sprehq.spr_u2524__u2533_/* $VF was: spr┤┳ */(sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, " \"'<>#", false, true, true)) : null;
      return this;
   }

   public sprzbq spr_u3180__u2533_/* $VF was: sprㆀ┳ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("fq`pgzgObkkLfxnzmk#\">?mjos"));
      }

      this.spr_u2247__u2533_/* $VF was: spr≇┳ */(s, 0, s.length(), false, true);
      return this;
   }

   public sprzbq spr_u258E__u2534_/* $VF was: spr▎┴ */(String s, String s1) {
      if (s == null) {
         throw new IllegalArgumentException(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0014q\u0015v\u001fv4s\u0017wZ/G2\u0014g\u0016~"));
      }

      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new ArrayList<>();
      }

      this.spr_u2020_.add(sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, " \"'<>#&=", true, true, true));
      this.spr_u2020_.add(s1 != null ? sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s1, " \"'<>#&=", true, true, true) : null);
      return this;
   }

   public sprzbq spr_u2021__u2533_/* $VF was: spr‡┳ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("zm|l{f{M~nz#\">?mjos"));
      }

      if (this.spr_u2020_ == null) {
         return this;
      }

      this.spr_u258A__u2534_/* $VF was: spr▊┴ */(sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, " \"'<>#&=", true, true, true));
      return this;
   }

   public sprzbq spr_u2538__u2533_/* $VF was: spr┸┳ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0014q\u0015v\u001fv/a\u001f`\u0014s\u0017wZ/G2\u0014g\u0016~"));
      }

      this.spr_u00B6_ = sprehq.spr_u2544__u2534_/* $VF was: spr╄┴ */(s, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
      return this;
   }

   private void spr_u251C__u2533_(String arg0, int arg1, int arg2) {
      if (arg1 != arg2) {
         char var4;
         int var10000;
         if ((var4 = arg0.charAt(arg1)) != '/' && var4 != '\\') {
            this.spr_u201D_.set(this.spr_u201D_.size() - 1, "");
            var10000 = arg1;
         } else {
            this.spr_u201D_.clear();
            ++arg1;
            this.spr_u201D_.add("");
            var10000 = arg1;
         }

         int var5 = var10000;

         while(var5 < arg2) {
            int var6;
            boolean var7 = (var6 = sprehq.spr_u2546__u2534_(arg0, var5, arg2, sprvrb.spr_u2156__u201C_(",C"))) < arg2;
            this.spr_u2247__u2533_(arg0, var5, var6, var7, true);
            var5 = var6;
            if (var7) {
               var5 = var6 + 1;
            }
         }

      }
   }

   private boolean spr_u3181__u2534_(String arg0) {
      return arg0.equals(".") || arg0.equalsIgnoreCase(sprvrb.spr_u2156__u201C_(":1z"));
   }

   private boolean spr_u215E__u2534_(String arg0) {
      return arg0.equals(sprvrb.spr_u2156__u201C_("-1")) || arg0.equalsIgnoreCase(sprwrz.spr_u2156__u201C_("_ \u001f<")) || arg0.equalsIgnoreCase(sprvrb.spr_u2156__u201C_("-:1z")) || arg0.equalsIgnoreCase(sprwrz.spr_u2156__u201C_("_ \u001f7Hw"));
   }

   private void spr_u2247__u2533_(String arg0, int arg1, int arg2, boolean arg3, boolean arg4) {
      String var6 = sprehq.spr_u2593__u2533_(arg0, arg1, arg2, " \"<>^`{}|/\\?#", (boolean)arg4, false, true);
      if (!this.spr_u3181__u2534_(var6)) {
         if (this.spr_u215E__u2534_(var6)) {
            this.spr_u2153__u2506_();
         } else {
            boolean var10000;
            if (((String)this.spr_u201D_.get(this.spr_u201D_.size() - 1)).isEmpty()) {
               this.spr_u201D_.set(this.spr_u201D_.size() - 1, var6);
               var10000 = (boolean)arg3;
            } else {
               this.spr_u201D_.add(var6);
               var10000 = (boolean)arg3;
            }

            if (var10000) {
               this.spr_u201D_.add("");
            }

         }
      }
   }

   private void spr_u258A__u2534_(String arg0) {
      int var2;
      for(int var10000 = var2 = this.spr_u2020_.size() - 2; var10000 >= 0; var10000 = var2) {
         if (arg0.equals(this.spr_u2020_.get(var2))) {
            this.spr_u2020_.remove(var2 + 1);
            this.spr_u2020_.remove(var2);
            if (this.spr_u2020_.isEmpty()) {
               this.spr_u2020_ = null;
               return;
            }
         }

         var2 -= 2;
      }

   }

   private void spr_u2153__u2506_() {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprzbq)(this)).spr_u201D_;
      java.util.List recoveredValue1 = ((com.spire.presentation.packages.sprzbq)(this)).spr_u201D_;
      int recoveredValue2 = ((java.util.List)(recoveredValue1)).size();
      int recoveredValue3 = (recoveredValue2 - 1);
      java.lang.Object recoveredValue4 = ((java.util.List)(recoveredValue0)).remove((int)(recoveredValue3));
      java.lang.String recoveredValue5 = (java.lang.String)((java.lang.Object)(recoveredValue4));
      boolean recoveredValue6 = ((java.lang.String)(recoveredValue5)).isEmpty();
      if ((recoveredValue6 ? 1 : 0) == 0) {
         java.util.List recoveredValue7 = ((com.spire.presentation.packages.sprzbq)(this)).spr_u201D_;
         java.lang.String recoveredValue8 = "";
         boolean recoveredValue9 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue8));
         return;
      } else {
         java.util.List recoveredValue10 = ((com.spire.presentation.packages.sprzbq)(this)).spr_u201D_;
         boolean recoveredValue11 = ((java.util.List)(recoveredValue10)).isEmpty();
         if (!((recoveredValue11 ? 1 : 0) != 0)) {
            java.util.List recoveredValue12 = ((com.spire.presentation.packages.sprzbq)(this)).spr_u201D_;
            java.util.List recoveredValue13 = ((com.spire.presentation.packages.sprzbq)(this)).spr_u201D_;
            int recoveredValue14 = ((java.util.List)(recoveredValue13)).size();
            int recoveredValue15 = (recoveredValue14 - 1);
            java.lang.String recoveredValue16 = "";
            java.lang.Object recoveredValue17 = ((java.util.List)(recoveredValue12)).set((int)(recoveredValue15), (java.lang.Object)(recoveredValue16));
            return;
         }
         java.util.List recoveredValue18 = ((com.spire.presentation.packages.sprzbq)(this)).spr_u201D_;
         java.lang.String recoveredValue19 = "";
         boolean recoveredValue20 = ((java.util.List)(recoveredValue18)).add((java.lang.Object)(recoveredValue19));
         return;
      }
   }

   private static java.lang.String spr_u2540__u2534_(java.lang.String arg0, int arg1, int arg2) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprehq.spr_u258B__u2534_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (boolean)(((0 & 1) != 0)));
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "[";
      boolean recoveredValue3 = ((java.lang.String)(recoveredValue0)).startsWith((java.lang.String)(recoveredValue2));
      if ((recoveredValue3 ? 1 : 0) == 0) {
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprzbq.spr_u257F__u2533_((java.lang.String)(recoveredValue1));
         return (java.lang.String)(recoveredValue4);
      } else {
         java.lang.String recoveredValue5 = "]";
         boolean recoveredValue6 = ((java.lang.String)(recoveredValue1)).endsWith((java.lang.String)(recoveredValue5));
         if (!((recoveredValue6 ? 1 : 0) == 0)) {
            int recoveredValue7 = ((java.lang.String)(recoveredValue1)).length();
            int recoveredValue8 = (recoveredValue7 - 1);
            java.net.InetAddress recoveredValue9 = com.spire.presentation.packages.sprzbq.spr_u2588__u2533_((java.lang.String)(recoveredValue1), (int)(1), (int)(recoveredValue8));
            java.net.InetAddress recoveredValue10 = recoveredValue9;
            if (!(recoveredValue9 != null)) {
               return (java.lang.String)(null);
            }
            byte[] recoveredValue11 = ((java.net.InetAddress)(recoveredValue10)).getAddress();
            byte[] recoveredValue12 = recoveredValue11;
            int recoveredValue13 = recoveredValue11.length;
            if (!(recoveredValue13 != 16)) {
               java.lang.String recoveredValue14 = com.spire.presentation.packages.sprzbq.spr_u233C__u2533_((byte[])(recoveredValue12));
               return (java.lang.String)(recoveredValue14);
            }
            java.lang.AssertionError recoveredValue16 = new java.lang.AssertionError();
            throw recoveredValue16;
         }
         java.lang.String recoveredValue17 = com.spire.presentation.packages.sprzbq.spr_u257F__u2533_((java.lang.String)(recoveredValue1));
         return (java.lang.String)(recoveredValue17);
      }
   }

   private static int spr_u2538__u2534_(java.lang.String arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(arg1);
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(arg1);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 >= arg2) {
            return (int)(recoveredValue2);
         } else {
            char recoveredValue5 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue1));
            char recoveredValue6 = recoveredValue5;
            if (recoveredValue5 == 92) {
               int recoveredValue7 = recoveredValue2 + (1);
               int recoveredValue8 = recoveredValue1 + (1);
               int recoveredValue9 = (int)(recoveredValue8);
               int recoveredValue10 = (int)(recoveredValue7);
               int recoveredValue11 = (int)(recoveredValue8);
               recoveredValue1 = recoveredValue9;
               recoveredValue2 = recoveredValue10;
               recoveredValue3 = recoveredValue11;
               continue looprecoveredValue4;
            } else {
               if (recoveredValue6 != 47) {
                  return (int)(recoveredValue2);
               } else {
                  int recoveredValue12 = recoveredValue2 + (1);
                  int recoveredValue13 = recoveredValue1 + (1);
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(recoveredValue12);
                  int recoveredValue16 = (int)(recoveredValue13);
                  recoveredValue1 = recoveredValue14;
                  recoveredValue2 = recoveredValue15;
                  recoveredValue3 = recoveredValue16;
                  continue looprecoveredValue4;
               }
            }
         }
      }
   }

   private static java.lang.String spr_u233C__u2533_(byte[] arg0) {
      int recoveredValue0 = -1;
      int recoveredValue1 = 0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg0.length;
         if (recoveredValue6 >= recoveredValue8) {
            com.spire.presentation.packages.sprhrp recoveredValue10 = new com.spire.presentation.packages.sprhrp();
            com.spire.presentation.packages.sprhrp recoveredValue11 = recoveredValue10;
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue12);
            looprecoveredValue14: while (true) {
               int recoveredValue15 = (int)(recoveredValue13);
               int recoveredValue16 = (int)(recoveredValue13);
               looprecoveredValue17: while (true) {
                  int recoveredValue18 = arg0.length;
                  if (recoveredValue16 >= recoveredValue18) {
                     java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprhrp)(recoveredValue11)).spr_u252D__u00A9_();
                     return (java.lang.String)(recoveredValue19);
                  } else {
                     if (recoveredValue15 != recoveredValue3) {
                        if (recoveredValue15 <= 0) {
                           byte recoveredValue20 = arg0[recoveredValue15];
                           int recoveredValue21 = (recoveredValue20 & 255);
                           int recoveredValue22 = (recoveredValue21 << 8);
                           int recoveredValue23 = (recoveredValue15 + 1);
                           byte recoveredValue24 = arg0[recoveredValue23];
                           int recoveredValue25 = (recoveredValue24 & 255);
                           int recoveredValue26 = (recoveredValue22 | recoveredValue25);
                           int recoveredValue27 = recoveredValue26;
                           int recoveredValue28 = recoveredValue15 + (2);
                           long recoveredValue29 = (long)(recoveredValue27);
                           com.spire.presentation.packages.sprhrp recoveredValue30 = ((com.spire.presentation.packages.sprhrp)(recoveredValue11)).spr_u2242__u00AE_((long)(recoveredValue29));
                           int recoveredValue31 = (int)(recoveredValue28);
                           int recoveredValue32 = (int)(recoveredValue28);
                           recoveredValue15 = recoveredValue31;
                           recoveredValue16 = recoveredValue32;
                           continue looprecoveredValue17;
                        } else {
                           com.spire.presentation.packages.sprhrp recoveredValue33 = ((com.spire.presentation.packages.sprhrp)(recoveredValue11)).spr_u2592__u00A9_((int)(58));
                           byte recoveredValue34 = arg0[recoveredValue15];
                           int recoveredValue35 = (recoveredValue34 & 255);
                           int recoveredValue36 = (recoveredValue35 << 8);
                           int recoveredValue37 = (recoveredValue15 + 1);
                           byte recoveredValue38 = arg0[recoveredValue37];
                           int recoveredValue39 = (recoveredValue38 & 255);
                           int recoveredValue40 = (recoveredValue36 | recoveredValue39);
                           int recoveredValue41 = recoveredValue40;
                           int recoveredValue42 = recoveredValue15 + (2);
                           long recoveredValue43 = (long)(recoveredValue41);
                           com.spire.presentation.packages.sprhrp recoveredValue44 = ((com.spire.presentation.packages.sprhrp)(recoveredValue11)).spr_u2242__u00AE_((long)(recoveredValue43));
                           int recoveredValue45 = (int)(recoveredValue42);
                           int recoveredValue46 = (int)(recoveredValue42);
                           recoveredValue15 = recoveredValue45;
                           recoveredValue16 = recoveredValue46;
                           continue looprecoveredValue17;
                        }
                     } else {
                        com.spire.presentation.packages.sprhrp recoveredValue47 = ((com.spire.presentation.packages.sprhrp)(recoveredValue11)).spr_u2592__u00A9_((int)(58));
                        int recoveredValue48 = (recoveredValue15 + recoveredValue4);
                        int recoveredValue49 = recoveredValue48;
                        if (recoveredValue49 != 16) {
                           int recoveredValue50 = (int)(recoveredValue49);
                           recoveredValue13 = recoveredValue50;
                           continue looprecoveredValue14;
                        } else {
                           com.spire.presentation.packages.sprhrp recoveredValue51 = ((com.spire.presentation.packages.sprhrp)(recoveredValue11)).spr_u2592__u00A9_((int)(58));
                           int recoveredValue52 = (int)(recoveredValue49);
                           int recoveredValue53 = (int)(recoveredValue49);
                           recoveredValue15 = recoveredValue52;
                           recoveredValue16 = recoveredValue53;
                           continue looprecoveredValue17;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue54 = recoveredValue5;
            int recoveredValue55 = (int)(recoveredValue5);
            int recoveredValue56 = (int)(recoveredValue5);
            looprecoveredValue57: while (true) {
               if (recoveredValue56 >= 16) {
                  int recoveredValue58 = (recoveredValue55 - recoveredValue54);
                  int recoveredValue59 = recoveredValue58;
                  if (recoveredValue58 <= recoveredValue4) {
                     int recoveredValue60 = recoveredValue55 + (2);
                     int recoveredValue61 = (int)(recoveredValue3);
                     int recoveredValue62 = (int)(recoveredValue4);
                     int recoveredValue63 = (int)(recoveredValue60);
                     int recoveredValue64 = (int)(recoveredValue60);
                     recoveredValue3 = recoveredValue61;
                     recoveredValue4 = recoveredValue62;
                     recoveredValue5 = recoveredValue63;
                     recoveredValue6 = recoveredValue64;
                     continue looprecoveredValue7;
                  } else {
                     int recoveredValue65 = recoveredValue54;
                     int recoveredValue66 = recoveredValue59;
                     int recoveredValue67 = recoveredValue55 + (2);
                     int recoveredValue68 = (int)(recoveredValue65);
                     int recoveredValue69 = (int)(recoveredValue66);
                     int recoveredValue70 = (int)(recoveredValue67);
                     int recoveredValue71 = (int)(recoveredValue67);
                     recoveredValue3 = recoveredValue68;
                     recoveredValue4 = recoveredValue69;
                     recoveredValue5 = recoveredValue70;
                     recoveredValue6 = recoveredValue71;
                     continue looprecoveredValue7;
                  }
               } else {
                  byte recoveredValue72 = arg0[recoveredValue55];
                  if (recoveredValue72 != 0) {
                     int recoveredValue73 = (recoveredValue55 - recoveredValue54);
                     int recoveredValue74 = recoveredValue73;
                     if (recoveredValue73 <= recoveredValue4) {
                        int recoveredValue75 = recoveredValue55 + (2);
                        int recoveredValue76 = (int)(recoveredValue3);
                        int recoveredValue77 = (int)(recoveredValue4);
                        int recoveredValue78 = (int)(recoveredValue75);
                        int recoveredValue79 = (int)(recoveredValue75);
                        recoveredValue3 = recoveredValue76;
                        recoveredValue4 = recoveredValue77;
                        recoveredValue5 = recoveredValue78;
                        recoveredValue6 = recoveredValue79;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue80 = recoveredValue54;
                        int recoveredValue81 = recoveredValue74;
                        int recoveredValue82 = recoveredValue55 + (2);
                        int recoveredValue83 = (int)(recoveredValue80);
                        int recoveredValue84 = (int)(recoveredValue81);
                        int recoveredValue85 = (int)(recoveredValue82);
                        int recoveredValue86 = (int)(recoveredValue82);
                        recoveredValue3 = recoveredValue83;
                        recoveredValue4 = recoveredValue84;
                        recoveredValue5 = recoveredValue85;
                        recoveredValue6 = recoveredValue86;
                        continue looprecoveredValue7;
                     }
                  } else {
                     int recoveredValue87 = (recoveredValue55 + 1);
                     byte recoveredValue88 = arg0[recoveredValue87];
                     if (recoveredValue88 != 0) {
                        int recoveredValue89 = (recoveredValue55 - recoveredValue54);
                        int recoveredValue90 = recoveredValue89;
                        if (recoveredValue89 <= recoveredValue4) {
                           int recoveredValue91 = recoveredValue55 + (2);
                           int recoveredValue92 = (int)(recoveredValue3);
                           int recoveredValue93 = (int)(recoveredValue4);
                           int recoveredValue94 = (int)(recoveredValue91);
                           int recoveredValue95 = (int)(recoveredValue91);
                           recoveredValue3 = recoveredValue92;
                           recoveredValue4 = recoveredValue93;
                           recoveredValue5 = recoveredValue94;
                           recoveredValue6 = recoveredValue95;
                           continue looprecoveredValue7;
                        } else {
                           int recoveredValue96 = recoveredValue54;
                           int recoveredValue97 = recoveredValue90;
                           int recoveredValue98 = recoveredValue55 + (2);
                           int recoveredValue99 = (int)(recoveredValue96);
                           int recoveredValue100 = (int)(recoveredValue97);
                           int recoveredValue101 = (int)(recoveredValue98);
                           int recoveredValue102 = (int)(recoveredValue98);
                           recoveredValue3 = recoveredValue99;
                           recoveredValue4 = recoveredValue100;
                           recoveredValue5 = recoveredValue101;
                           recoveredValue6 = recoveredValue102;
                           continue looprecoveredValue7;
                        }
                     } else {
                        int recoveredValue103 = recoveredValue55 + (2);
                        int recoveredValue104 = (int)(recoveredValue103);
                        int recoveredValue105 = (int)(recoveredValue103);
                        recoveredValue55 = recoveredValue104;
                        recoveredValue56 = recoveredValue105;
                        continue looprecoveredValue57;
                     }
                  }
               }
            }
         }
      }
   }

   private static int spr_u2547__u2534_(java.lang.String arg0, int arg1, int arg2) {
      int recoveredValue0 = arg1;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(arg1);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return (int)(arg2);
         } else {
            char recoveredValue4 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue1));
            switch (recoveredValue4) {
               case 58: {
               int recoveredValue5 = (int)(recoveredValue1);
               looprecoveredValue6: while (true) {
                  if (0 != 0) {
                     int recoveredValue7 = (int)(recoveredValue5);
                     recoveredValue5 = recoveredValue7;
                     continue looprecoveredValue6;
                  } else {
                     return (int)(recoveredValue5);
                  }
               }
               }
               case 91: {
               int recoveredValue8 = (int)(recoveredValue1);
               looprecoveredValue9: while (true) {
                  int recoveredValue10 = recoveredValue8 + (1);
                  if (recoveredValue10 >= arg2) {
                     int recoveredValue11 = recoveredValue10 + (1);
                     int recoveredValue12 = (int)(recoveredValue11);
                     int recoveredValue13 = (int)(recoveredValue11);
                     recoveredValue1 = recoveredValue12;
                     recoveredValue2 = recoveredValue13;
                     continue looprecoveredValue3;
                  } else {
                     char recoveredValue14 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue10));
                     if (recoveredValue14 != 93) {
                        int recoveredValue15 = (int)(recoveredValue10);
                        recoveredValue8 = recoveredValue15;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue16 = recoveredValue10 + (1);
                        int recoveredValue17 = (int)(recoveredValue16);
                        int recoveredValue18 = (int)(recoveredValue16);
                        recoveredValue1 = recoveredValue17;
                        recoveredValue2 = recoveredValue18;
                        continue looprecoveredValue3;
                     }
                  }
               }
               }
               default: {
               int recoveredValue19 = recoveredValue1 + (1);
               int recoveredValue20 = (int)(recoveredValue19);
               int recoveredValue21 = (int)(recoveredValue19);
               recoveredValue1 = recoveredValue20;
               recoveredValue2 = recoveredValue21;
               continue looprecoveredValue3;
               }
            }
         }
      }
   }

   private int spr_u2523__u2534_(java.lang.String arg0, int arg1, int arg2) {
      int recoveredValue0 = arg1;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(arg1);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return (int)(arg2);
         } else {
            char recoveredValue4 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue1));
            switch (recoveredValue4) {
               case 9: case 10: case 12: case 13: case 32: {
               int recoveredValue5 = recoveredValue1 + (1);
               int recoveredValue6 = (int)(recoveredValue5);
               int recoveredValue7 = (int)(recoveredValue5);
               recoveredValue1 = recoveredValue6;
               recoveredValue2 = recoveredValue7;
               continue looprecoveredValue3;
               }
               default: {
               return (int)(recoveredValue1);
               }
            }
         }
      }
   }

   private int spr_u2157__u2534_(java.lang.String arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg2 - 1);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(recoveredValue0);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 < arg1) {
            return (int)(arg1);
         } else {
            char recoveredValue5 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue2));
            switch (recoveredValue5) {
               case 9: case 10: case 12: case 13: case 32: {
               int recoveredValue6 = recoveredValue2 + (-1);
               int recoveredValue7 = (int)(recoveredValue6);
               int recoveredValue8 = (int)(recoveredValue6);
               recoveredValue2 = recoveredValue7;
               recoveredValue3 = recoveredValue8;
               continue looprecoveredValue4;
               }
               default: {
               int recoveredValue9 = (recoveredValue2 + 1);
               return (int)(recoveredValue9);
               }
            }
         }
      }
   }

   private static int spr_u2595__u2534_(java.lang.String arg0, int arg1, int arg2) {
      try {
         java.lang.String recoveredValue0 = "";
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprehq.spr_u2593__u2533_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue0), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
         java.lang.String recoveredValue2 = recoveredValue1;
         int recoveredValue3 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue1));
         int recoveredValue4 = recoveredValue3;
         if (recoveredValue3 <= 0) {
            return (int)(-1);
         } else {
            if (!(recoveredValue4 > 65535)) {
               return (int)(recoveredValue4);
            }
            return (int)(-1);
         }
      } catch (java.lang.NumberFormatException recoveredValue5) {
         return (int)(-1);
      }
   }

   private static java.lang.String spr_u257F__u2533_(java.lang.String arg0) {
      try {
         java.lang.String recoveredValue0 = java.net.IDN.toASCII((java.lang.String)(arg0));
         java.util.Locale recoveredValue1 = java.util.Locale.US;
         java.lang.String recoveredValue2 = ((java.lang.String)(recoveredValue0)).toLowerCase((java.util.Locale)(recoveredValue1));
         java.lang.String recoveredValue3 = recoveredValue2;
         boolean recoveredValue4 = ((java.lang.String)(recoveredValue2)).isEmpty();
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            return (java.lang.String)(null);
         }
         boolean recoveredValue5 = com.spire.presentation.packages.sprzbq.spr_u2550__u2533_((java.lang.String)(recoveredValue3));
         if (!((recoveredValue5 ? 1 : 0) == 0)) {
            return (java.lang.String)(null);
         }
         return (java.lang.String)(recoveredValue3);
      } catch (java.lang.IllegalArgumentException recoveredValue6) {
         return (java.lang.String)(null);
      }
   }

   private static boolean spr_u2550__u2533_(java.lang.String arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((java.lang.String)(arg0)).length();
         if (recoveredValue2 >= recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            char recoveredValue5 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue1));
            char recoveredValue6 = recoveredValue5;
            if (recoveredValue5 <= 31) {
               return ((1 & 1) != 0);
            } else {
               if (!(recoveredValue6 < 127)) {
                  return ((1 & 1) != 0);
               }
               java.lang.String recoveredValue7 = "Z1_=@-:I&O";
               java.lang.String recoveredValue8 = com.spire.presentation.packages.sprwrz.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
               int recoveredValue9 = ((java.lang.String)(recoveredValue8)).indexOf((int)(recoveredValue6));
               if (!(recoveredValue9 == -1)) {
                  return ((1 & 1) != 0);
               }
               int recoveredValue10 = recoveredValue1 + (1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue1 = recoveredValue11;
               recoveredValue2 = recoveredValue12;
               continue looprecoveredValue3;
            }
         }
      }
   }

   private static int spr_u257D__u2534_(java.lang.String arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg2 - arg1);
      if (!(recoveredValue0 >= 2)) {
         return (int)(-1);
      }
      char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(arg1));
      char recoveredValue2 = recoveredValue1;
      if (recoveredValue1 < 97) {
         if (recoveredValue2 < 65) {
            return (int)(-1);
         } else {
            if (!(recoveredValue2 <= 90)) {
               return (int)(-1);
            }
            int recoveredValue3 = (arg1 + 1);
            int recoveredValue4 = recoveredValue3;
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(recoveredValue3);
            looprecoveredValue7: while (true) {
               if (recoveredValue6 >= arg2) {
                  return (int)(-1);
               } else {
                  char recoveredValue8 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue5));
                  char recoveredValue9 = recoveredValue8;
                  if (recoveredValue8 < 97) {
                     if (recoveredValue9 < 65) {
                        if (recoveredValue9 < 48) {
                           if (recoveredValue9 == 43) {
                              int recoveredValue10 = recoveredValue5 + (1);
                              int recoveredValue11 = (int)(recoveredValue10);
                              int recoveredValue12 = (int)(recoveredValue10);
                              recoveredValue5 = recoveredValue11;
                              recoveredValue6 = recoveredValue12;
                              continue looprecoveredValue7;
                           } else {
                              if (recoveredValue9 == 45) {
                                 int recoveredValue13 = recoveredValue5 + (1);
                                 int recoveredValue14 = (int)(recoveredValue13);
                                 int recoveredValue15 = (int)(recoveredValue13);
                                 recoveredValue5 = recoveredValue14;
                                 recoveredValue6 = recoveredValue15;
                                 continue looprecoveredValue7;
                              } else {
                                 if (recoveredValue9 != 46) {
                                    if (!(recoveredValue9 != 58)) {
                                       return (int)(recoveredValue5);
                                    }
                                    return (int)(-1);
                                 } else {
                                    int recoveredValue16 = recoveredValue5 + (1);
                                    int recoveredValue17 = (int)(recoveredValue16);
                                    int recoveredValue18 = (int)(recoveredValue16);
                                    recoveredValue5 = recoveredValue17;
                                    recoveredValue6 = recoveredValue18;
                                    continue looprecoveredValue7;
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue9 <= 57) {
                              int recoveredValue19 = recoveredValue5 + (1);
                              int recoveredValue20 = (int)(recoveredValue19);
                              int recoveredValue21 = (int)(recoveredValue19);
                              recoveredValue5 = recoveredValue20;
                              recoveredValue6 = recoveredValue21;
                              continue looprecoveredValue7;
                           } else {
                              if (recoveredValue9 == 43) {
                                 int recoveredValue22 = recoveredValue5 + (1);
                                 int recoveredValue23 = (int)(recoveredValue22);
                                 int recoveredValue24 = (int)(recoveredValue22);
                                 recoveredValue5 = recoveredValue23;
                                 recoveredValue6 = recoveredValue24;
                                 continue looprecoveredValue7;
                              } else {
                                 if (recoveredValue9 == 45) {
                                    int recoveredValue25 = recoveredValue5 + (1);
                                    int recoveredValue26 = (int)(recoveredValue25);
                                    int recoveredValue27 = (int)(recoveredValue25);
                                    recoveredValue5 = recoveredValue26;
                                    recoveredValue6 = recoveredValue27;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue9 != 46) {
                                       if (!(recoveredValue9 != 58)) {
                                          return (int)(recoveredValue5);
                                       }
                                       return (int)(-1);
                                    } else {
                                       int recoveredValue28 = recoveredValue5 + (1);
                                       int recoveredValue29 = (int)(recoveredValue28);
                                       int recoveredValue30 = (int)(recoveredValue28);
                                       recoveredValue5 = recoveredValue29;
                                       recoveredValue6 = recoveredValue30;
                                       continue looprecoveredValue7;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        if (recoveredValue9 <= 90) {
                           int recoveredValue31 = recoveredValue5 + (1);
                           int recoveredValue32 = (int)(recoveredValue31);
                           int recoveredValue33 = (int)(recoveredValue31);
                           recoveredValue5 = recoveredValue32;
                           recoveredValue6 = recoveredValue33;
                           continue looprecoveredValue7;
                        } else {
                           if (recoveredValue9 < 48) {
                              if (recoveredValue9 == 43) {
                                 int recoveredValue34 = recoveredValue5 + (1);
                                 int recoveredValue35 = (int)(recoveredValue34);
                                 int recoveredValue36 = (int)(recoveredValue34);
                                 recoveredValue5 = recoveredValue35;
                                 recoveredValue6 = recoveredValue36;
                                 continue looprecoveredValue7;
                              } else {
                                 if (recoveredValue9 == 45) {
                                    int recoveredValue37 = recoveredValue5 + (1);
                                    int recoveredValue38 = (int)(recoveredValue37);
                                    int recoveredValue39 = (int)(recoveredValue37);
                                    recoveredValue5 = recoveredValue38;
                                    recoveredValue6 = recoveredValue39;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue9 != 46) {
                                       if (!(recoveredValue9 != 58)) {
                                          return (int)(recoveredValue5);
                                       }
                                       return (int)(-1);
                                    } else {
                                       int recoveredValue40 = recoveredValue5 + (1);
                                       int recoveredValue41 = (int)(recoveredValue40);
                                       int recoveredValue42 = (int)(recoveredValue40);
                                       recoveredValue5 = recoveredValue41;
                                       recoveredValue6 = recoveredValue42;
                                       continue looprecoveredValue7;
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue9 <= 57) {
                                 int recoveredValue43 = recoveredValue5 + (1);
                                 int recoveredValue44 = (int)(recoveredValue43);
                                 int recoveredValue45 = (int)(recoveredValue43);
                                 recoveredValue5 = recoveredValue44;
                                 recoveredValue6 = recoveredValue45;
                                 continue looprecoveredValue7;
                              } else {
                                 if (recoveredValue9 == 43) {
                                    int recoveredValue46 = recoveredValue5 + (1);
                                    int recoveredValue47 = (int)(recoveredValue46);
                                    int recoveredValue48 = (int)(recoveredValue46);
                                    recoveredValue5 = recoveredValue47;
                                    recoveredValue6 = recoveredValue48;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue9 == 45) {
                                       int recoveredValue49 = recoveredValue5 + (1);
                                       int recoveredValue50 = (int)(recoveredValue49);
                                       int recoveredValue51 = (int)(recoveredValue49);
                                       recoveredValue5 = recoveredValue50;
                                       recoveredValue6 = recoveredValue51;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue9 != 46) {
                                          if (!(recoveredValue9 != 58)) {
                                             return (int)(recoveredValue5);
                                          }
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue52 = recoveredValue5 + (1);
                                          int recoveredValue53 = (int)(recoveredValue52);
                                          int recoveredValue54 = (int)(recoveredValue52);
                                          recoveredValue5 = recoveredValue53;
                                          recoveredValue6 = recoveredValue54;
                                          continue looprecoveredValue7;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     if (recoveredValue9 <= 122) {
                        int recoveredValue55 = recoveredValue5 + (1);
                        int recoveredValue56 = (int)(recoveredValue55);
                        int recoveredValue57 = (int)(recoveredValue55);
                        recoveredValue5 = recoveredValue56;
                        recoveredValue6 = recoveredValue57;
                        continue looprecoveredValue7;
                     } else {
                        if (recoveredValue9 < 65) {
                           if (recoveredValue9 < 48) {
                              if (recoveredValue9 == 43) {
                                 int recoveredValue58 = recoveredValue5 + (1);
                                 int recoveredValue59 = (int)(recoveredValue58);
                                 int recoveredValue60 = (int)(recoveredValue58);
                                 recoveredValue5 = recoveredValue59;
                                 recoveredValue6 = recoveredValue60;
                                 continue looprecoveredValue7;
                              } else {
                                 if (recoveredValue9 == 45) {
                                    int recoveredValue61 = recoveredValue5 + (1);
                                    int recoveredValue62 = (int)(recoveredValue61);
                                    int recoveredValue63 = (int)(recoveredValue61);
                                    recoveredValue5 = recoveredValue62;
                                    recoveredValue6 = recoveredValue63;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue9 != 46) {
                                       if (!(recoveredValue9 != 58)) {
                                          return (int)(recoveredValue5);
                                       }
                                       return (int)(-1);
                                    } else {
                                       int recoveredValue64 = recoveredValue5 + (1);
                                       int recoveredValue65 = (int)(recoveredValue64);
                                       int recoveredValue66 = (int)(recoveredValue64);
                                       recoveredValue5 = recoveredValue65;
                                       recoveredValue6 = recoveredValue66;
                                       continue looprecoveredValue7;
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue9 <= 57) {
                                 int recoveredValue67 = recoveredValue5 + (1);
                                 int recoveredValue68 = (int)(recoveredValue67);
                                 int recoveredValue69 = (int)(recoveredValue67);
                                 recoveredValue5 = recoveredValue68;
                                 recoveredValue6 = recoveredValue69;
                                 continue looprecoveredValue7;
                              } else {
                                 if (recoveredValue9 == 43) {
                                    int recoveredValue70 = recoveredValue5 + (1);
                                    int recoveredValue71 = (int)(recoveredValue70);
                                    int recoveredValue72 = (int)(recoveredValue70);
                                    recoveredValue5 = recoveredValue71;
                                    recoveredValue6 = recoveredValue72;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue9 == 45) {
                                       int recoveredValue73 = recoveredValue5 + (1);
                                       int recoveredValue74 = (int)(recoveredValue73);
                                       int recoveredValue75 = (int)(recoveredValue73);
                                       recoveredValue5 = recoveredValue74;
                                       recoveredValue6 = recoveredValue75;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue9 != 46) {
                                          if (!(recoveredValue9 != 58)) {
                                             return (int)(recoveredValue5);
                                          }
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue76 = recoveredValue5 + (1);
                                          int recoveredValue77 = (int)(recoveredValue76);
                                          int recoveredValue78 = (int)(recoveredValue76);
                                          recoveredValue5 = recoveredValue77;
                                          recoveredValue6 = recoveredValue78;
                                          continue looprecoveredValue7;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue9 <= 90) {
                              int recoveredValue79 = recoveredValue5 + (1);
                              int recoveredValue80 = (int)(recoveredValue79);
                              int recoveredValue81 = (int)(recoveredValue79);
                              recoveredValue5 = recoveredValue80;
                              recoveredValue6 = recoveredValue81;
                              continue looprecoveredValue7;
                           } else {
                              if (recoveredValue9 < 48) {
                                 if (recoveredValue9 == 43) {
                                    int recoveredValue82 = recoveredValue5 + (1);
                                    int recoveredValue83 = (int)(recoveredValue82);
                                    int recoveredValue84 = (int)(recoveredValue82);
                                    recoveredValue5 = recoveredValue83;
                                    recoveredValue6 = recoveredValue84;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue9 == 45) {
                                       int recoveredValue85 = recoveredValue5 + (1);
                                       int recoveredValue86 = (int)(recoveredValue85);
                                       int recoveredValue87 = (int)(recoveredValue85);
                                       recoveredValue5 = recoveredValue86;
                                       recoveredValue6 = recoveredValue87;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue9 != 46) {
                                          if (!(recoveredValue9 != 58)) {
                                             return (int)(recoveredValue5);
                                          }
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue88 = recoveredValue5 + (1);
                                          int recoveredValue89 = (int)(recoveredValue88);
                                          int recoveredValue90 = (int)(recoveredValue88);
                                          recoveredValue5 = recoveredValue89;
                                          recoveredValue6 = recoveredValue90;
                                          continue looprecoveredValue7;
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue9 <= 57) {
                                    int recoveredValue91 = recoveredValue5 + (1);
                                    int recoveredValue92 = (int)(recoveredValue91);
                                    int recoveredValue93 = (int)(recoveredValue91);
                                    recoveredValue5 = recoveredValue92;
                                    recoveredValue6 = recoveredValue93;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue9 == 43) {
                                       int recoveredValue94 = recoveredValue5 + (1);
                                       int recoveredValue95 = (int)(recoveredValue94);
                                       int recoveredValue96 = (int)(recoveredValue94);
                                       recoveredValue5 = recoveredValue95;
                                       recoveredValue6 = recoveredValue96;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue9 == 45) {
                                          int recoveredValue97 = recoveredValue5 + (1);
                                          int recoveredValue98 = (int)(recoveredValue97);
                                          int recoveredValue99 = (int)(recoveredValue97);
                                          recoveredValue5 = recoveredValue98;
                                          recoveredValue6 = recoveredValue99;
                                          continue looprecoveredValue7;
                                       } else {
                                          if (recoveredValue9 != 46) {
                                             if (!(recoveredValue9 != 58)) {
                                                return (int)(recoveredValue5);
                                             }
                                             return (int)(-1);
                                          } else {
                                             int recoveredValue100 = recoveredValue5 + (1);
                                             int recoveredValue101 = (int)(recoveredValue100);
                                             int recoveredValue102 = (int)(recoveredValue100);
                                             recoveredValue5 = recoveredValue101;
                                             recoveredValue6 = recoveredValue102;
                                             continue looprecoveredValue7;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         if (recoveredValue2 <= 122) {
            int recoveredValue103 = (arg1 + 1);
            int recoveredValue104 = recoveredValue103;
            int recoveredValue105 = (int)(recoveredValue104);
            int recoveredValue106 = (int)(recoveredValue103);
            looprecoveredValue107: while (true) {
               if (recoveredValue106 >= arg2) {
                  return (int)(-1);
               } else {
                  char recoveredValue108 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue105));
                  char recoveredValue109 = recoveredValue108;
                  if (recoveredValue108 < 97) {
                     if (recoveredValue109 < 65) {
                        if (recoveredValue109 < 48) {
                           if (recoveredValue109 == 43) {
                              int recoveredValue110 = recoveredValue105 + (1);
                              int recoveredValue111 = (int)(recoveredValue110);
                              int recoveredValue112 = (int)(recoveredValue110);
                              recoveredValue105 = recoveredValue111;
                              recoveredValue106 = recoveredValue112;
                              continue looprecoveredValue107;
                           } else {
                              if (recoveredValue109 == 45) {
                                 int recoveredValue113 = recoveredValue105 + (1);
                                 int recoveredValue114 = (int)(recoveredValue113);
                                 int recoveredValue115 = (int)(recoveredValue113);
                                 recoveredValue105 = recoveredValue114;
                                 recoveredValue106 = recoveredValue115;
                                 continue looprecoveredValue107;
                              } else {
                                 if (recoveredValue109 != 46) {
                                    if (!(recoveredValue109 != 58)) {
                                       return (int)(recoveredValue105);
                                    }
                                    return (int)(-1);
                                 } else {
                                    int recoveredValue116 = recoveredValue105 + (1);
                                    int recoveredValue117 = (int)(recoveredValue116);
                                    int recoveredValue118 = (int)(recoveredValue116);
                                    recoveredValue105 = recoveredValue117;
                                    recoveredValue106 = recoveredValue118;
                                    continue looprecoveredValue107;
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue109 <= 57) {
                              int recoveredValue119 = recoveredValue105 + (1);
                              int recoveredValue120 = (int)(recoveredValue119);
                              int recoveredValue121 = (int)(recoveredValue119);
                              recoveredValue105 = recoveredValue120;
                              recoveredValue106 = recoveredValue121;
                              continue looprecoveredValue107;
                           } else {
                              if (recoveredValue109 == 43) {
                                 int recoveredValue122 = recoveredValue105 + (1);
                                 int recoveredValue123 = (int)(recoveredValue122);
                                 int recoveredValue124 = (int)(recoveredValue122);
                                 recoveredValue105 = recoveredValue123;
                                 recoveredValue106 = recoveredValue124;
                                 continue looprecoveredValue107;
                              } else {
                                 if (recoveredValue109 == 45) {
                                    int recoveredValue125 = recoveredValue105 + (1);
                                    int recoveredValue126 = (int)(recoveredValue125);
                                    int recoveredValue127 = (int)(recoveredValue125);
                                    recoveredValue105 = recoveredValue126;
                                    recoveredValue106 = recoveredValue127;
                                    continue looprecoveredValue107;
                                 } else {
                                    if (recoveredValue109 != 46) {
                                       if (!(recoveredValue109 != 58)) {
                                          return (int)(recoveredValue105);
                                       }
                                       return (int)(-1);
                                    } else {
                                       int recoveredValue128 = recoveredValue105 + (1);
                                       int recoveredValue129 = (int)(recoveredValue128);
                                       int recoveredValue130 = (int)(recoveredValue128);
                                       recoveredValue105 = recoveredValue129;
                                       recoveredValue106 = recoveredValue130;
                                       continue looprecoveredValue107;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        if (recoveredValue109 <= 90) {
                           int recoveredValue131 = recoveredValue105 + (1);
                           int recoveredValue132 = (int)(recoveredValue131);
                           int recoveredValue133 = (int)(recoveredValue131);
                           recoveredValue105 = recoveredValue132;
                           recoveredValue106 = recoveredValue133;
                           continue looprecoveredValue107;
                        } else {
                           if (recoveredValue109 < 48) {
                              if (recoveredValue109 == 43) {
                                 int recoveredValue134 = recoveredValue105 + (1);
                                 int recoveredValue135 = (int)(recoveredValue134);
                                 int recoveredValue136 = (int)(recoveredValue134);
                                 recoveredValue105 = recoveredValue135;
                                 recoveredValue106 = recoveredValue136;
                                 continue looprecoveredValue107;
                              } else {
                                 if (recoveredValue109 == 45) {
                                    int recoveredValue137 = recoveredValue105 + (1);
                                    int recoveredValue138 = (int)(recoveredValue137);
                                    int recoveredValue139 = (int)(recoveredValue137);
                                    recoveredValue105 = recoveredValue138;
                                    recoveredValue106 = recoveredValue139;
                                    continue looprecoveredValue107;
                                 } else {
                                    if (recoveredValue109 != 46) {
                                       if (!(recoveredValue109 != 58)) {
                                          return (int)(recoveredValue105);
                                       }
                                       return (int)(-1);
                                    } else {
                                       int recoveredValue140 = recoveredValue105 + (1);
                                       int recoveredValue141 = (int)(recoveredValue140);
                                       int recoveredValue142 = (int)(recoveredValue140);
                                       recoveredValue105 = recoveredValue141;
                                       recoveredValue106 = recoveredValue142;
                                       continue looprecoveredValue107;
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue109 <= 57) {
                                 int recoveredValue143 = recoveredValue105 + (1);
                                 int recoveredValue144 = (int)(recoveredValue143);
                                 int recoveredValue145 = (int)(recoveredValue143);
                                 recoveredValue105 = recoveredValue144;
                                 recoveredValue106 = recoveredValue145;
                                 continue looprecoveredValue107;
                              } else {
                                 if (recoveredValue109 == 43) {
                                    int recoveredValue146 = recoveredValue105 + (1);
                                    int recoveredValue147 = (int)(recoveredValue146);
                                    int recoveredValue148 = (int)(recoveredValue146);
                                    recoveredValue105 = recoveredValue147;
                                    recoveredValue106 = recoveredValue148;
                                    continue looprecoveredValue107;
                                 } else {
                                    if (recoveredValue109 == 45) {
                                       int recoveredValue149 = recoveredValue105 + (1);
                                       int recoveredValue150 = (int)(recoveredValue149);
                                       int recoveredValue151 = (int)(recoveredValue149);
                                       recoveredValue105 = recoveredValue150;
                                       recoveredValue106 = recoveredValue151;
                                       continue looprecoveredValue107;
                                    } else {
                                       if (recoveredValue109 != 46) {
                                          if (!(recoveredValue109 != 58)) {
                                             return (int)(recoveredValue105);
                                          }
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue152 = recoveredValue105 + (1);
                                          int recoveredValue153 = (int)(recoveredValue152);
                                          int recoveredValue154 = (int)(recoveredValue152);
                                          recoveredValue105 = recoveredValue153;
                                          recoveredValue106 = recoveredValue154;
                                          continue looprecoveredValue107;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     if (recoveredValue109 <= 122) {
                        int recoveredValue155 = recoveredValue105 + (1);
                        int recoveredValue156 = (int)(recoveredValue155);
                        int recoveredValue157 = (int)(recoveredValue155);
                        recoveredValue105 = recoveredValue156;
                        recoveredValue106 = recoveredValue157;
                        continue looprecoveredValue107;
                     } else {
                        if (recoveredValue109 < 65) {
                           if (recoveredValue109 < 48) {
                              if (recoveredValue109 == 43) {
                                 int recoveredValue158 = recoveredValue105 + (1);
                                 int recoveredValue159 = (int)(recoveredValue158);
                                 int recoveredValue160 = (int)(recoveredValue158);
                                 recoveredValue105 = recoveredValue159;
                                 recoveredValue106 = recoveredValue160;
                                 continue looprecoveredValue107;
                              } else {
                                 if (recoveredValue109 == 45) {
                                    int recoveredValue161 = recoveredValue105 + (1);
                                    int recoveredValue162 = (int)(recoveredValue161);
                                    int recoveredValue163 = (int)(recoveredValue161);
                                    recoveredValue105 = recoveredValue162;
                                    recoveredValue106 = recoveredValue163;
                                    continue looprecoveredValue107;
                                 } else {
                                    if (recoveredValue109 != 46) {
                                       if (!(recoveredValue109 != 58)) {
                                          return (int)(recoveredValue105);
                                       }
                                       return (int)(-1);
                                    } else {
                                       int recoveredValue164 = recoveredValue105 + (1);
                                       int recoveredValue165 = (int)(recoveredValue164);
                                       int recoveredValue166 = (int)(recoveredValue164);
                                       recoveredValue105 = recoveredValue165;
                                       recoveredValue106 = recoveredValue166;
                                       continue looprecoveredValue107;
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue109 <= 57) {
                                 int recoveredValue167 = recoveredValue105 + (1);
                                 int recoveredValue168 = (int)(recoveredValue167);
                                 int recoveredValue169 = (int)(recoveredValue167);
                                 recoveredValue105 = recoveredValue168;
                                 recoveredValue106 = recoveredValue169;
                                 continue looprecoveredValue107;
                              } else {
                                 if (recoveredValue109 == 43) {
                                    int recoveredValue170 = recoveredValue105 + (1);
                                    int recoveredValue171 = (int)(recoveredValue170);
                                    int recoveredValue172 = (int)(recoveredValue170);
                                    recoveredValue105 = recoveredValue171;
                                    recoveredValue106 = recoveredValue172;
                                    continue looprecoveredValue107;
                                 } else {
                                    if (recoveredValue109 == 45) {
                                       int recoveredValue173 = recoveredValue105 + (1);
                                       int recoveredValue174 = (int)(recoveredValue173);
                                       int recoveredValue175 = (int)(recoveredValue173);
                                       recoveredValue105 = recoveredValue174;
                                       recoveredValue106 = recoveredValue175;
                                       continue looprecoveredValue107;
                                    } else {
                                       if (recoveredValue109 != 46) {
                                          if (!(recoveredValue109 != 58)) {
                                             return (int)(recoveredValue105);
                                          }
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue176 = recoveredValue105 + (1);
                                          int recoveredValue177 = (int)(recoveredValue176);
                                          int recoveredValue178 = (int)(recoveredValue176);
                                          recoveredValue105 = recoveredValue177;
                                          recoveredValue106 = recoveredValue178;
                                          continue looprecoveredValue107;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue109 <= 90) {
                              int recoveredValue179 = recoveredValue105 + (1);
                              int recoveredValue180 = (int)(recoveredValue179);
                              int recoveredValue181 = (int)(recoveredValue179);
                              recoveredValue105 = recoveredValue180;
                              recoveredValue106 = recoveredValue181;
                              continue looprecoveredValue107;
                           } else {
                              if (recoveredValue109 < 48) {
                                 if (recoveredValue109 == 43) {
                                    int recoveredValue182 = recoveredValue105 + (1);
                                    int recoveredValue183 = (int)(recoveredValue182);
                                    int recoveredValue184 = (int)(recoveredValue182);
                                    recoveredValue105 = recoveredValue183;
                                    recoveredValue106 = recoveredValue184;
                                    continue looprecoveredValue107;
                                 } else {
                                    if (recoveredValue109 == 45) {
                                       int recoveredValue185 = recoveredValue105 + (1);
                                       int recoveredValue186 = (int)(recoveredValue185);
                                       int recoveredValue187 = (int)(recoveredValue185);
                                       recoveredValue105 = recoveredValue186;
                                       recoveredValue106 = recoveredValue187;
                                       continue looprecoveredValue107;
                                    } else {
                                       if (recoveredValue109 != 46) {
                                          if (!(recoveredValue109 != 58)) {
                                             return (int)(recoveredValue105);
                                          }
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue188 = recoveredValue105 + (1);
                                          int recoveredValue189 = (int)(recoveredValue188);
                                          int recoveredValue190 = (int)(recoveredValue188);
                                          recoveredValue105 = recoveredValue189;
                                          recoveredValue106 = recoveredValue190;
                                          continue looprecoveredValue107;
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue109 <= 57) {
                                    int recoveredValue191 = recoveredValue105 + (1);
                                    int recoveredValue192 = (int)(recoveredValue191);
                                    int recoveredValue193 = (int)(recoveredValue191);
                                    recoveredValue105 = recoveredValue192;
                                    recoveredValue106 = recoveredValue193;
                                    continue looprecoveredValue107;
                                 } else {
                                    if (recoveredValue109 == 43) {
                                       int recoveredValue194 = recoveredValue105 + (1);
                                       int recoveredValue195 = (int)(recoveredValue194);
                                       int recoveredValue196 = (int)(recoveredValue194);
                                       recoveredValue105 = recoveredValue195;
                                       recoveredValue106 = recoveredValue196;
                                       continue looprecoveredValue107;
                                    } else {
                                       if (recoveredValue109 == 45) {
                                          int recoveredValue197 = recoveredValue105 + (1);
                                          int recoveredValue198 = (int)(recoveredValue197);
                                          int recoveredValue199 = (int)(recoveredValue197);
                                          recoveredValue105 = recoveredValue198;
                                          recoveredValue106 = recoveredValue199;
                                          continue looprecoveredValue107;
                                       } else {
                                          if (recoveredValue109 != 46) {
                                             if (!(recoveredValue109 != 58)) {
                                                return (int)(recoveredValue105);
                                             }
                                             return (int)(-1);
                                          } else {
                                             int recoveredValue200 = recoveredValue105 + (1);
                                             int recoveredValue201 = (int)(recoveredValue200);
                                             int recoveredValue202 = (int)(recoveredValue200);
                                             recoveredValue105 = recoveredValue201;
                                             recoveredValue106 = recoveredValue202;
                                             continue looprecoveredValue107;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            if (recoveredValue2 < 65) {
               return (int)(-1);
            } else {
               if (!(recoveredValue2 <= 90)) {
                  return (int)(-1);
               }
               int recoveredValue203 = (arg1 + 1);
               int recoveredValue204 = recoveredValue203;
               int recoveredValue205 = (int)(recoveredValue204);
               int recoveredValue206 = (int)(recoveredValue203);
               looprecoveredValue207: while (true) {
                  if (recoveredValue206 >= arg2) {
                     return (int)(-1);
                  } else {
                     char recoveredValue208 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue205));
                     char recoveredValue209 = recoveredValue208;
                     if (recoveredValue208 < 97) {
                        if (recoveredValue209 < 65) {
                           if (recoveredValue209 < 48) {
                              if (recoveredValue209 == 43) {
                                 int recoveredValue210 = recoveredValue205 + (1);
                                 int recoveredValue211 = (int)(recoveredValue210);
                                 int recoveredValue212 = (int)(recoveredValue210);
                                 recoveredValue205 = recoveredValue211;
                                 recoveredValue206 = recoveredValue212;
                                 continue looprecoveredValue207;
                              } else {
                                 if (recoveredValue209 == 45) {
                                    int recoveredValue213 = recoveredValue205 + (1);
                                    int recoveredValue214 = (int)(recoveredValue213);
                                    int recoveredValue215 = (int)(recoveredValue213);
                                    recoveredValue205 = recoveredValue214;
                                    recoveredValue206 = recoveredValue215;
                                    continue looprecoveredValue207;
                                 } else {
                                    if (recoveredValue209 != 46) {
                                       if (!(recoveredValue209 != 58)) {
                                          return (int)(recoveredValue205);
                                       }
                                       return (int)(-1);
                                    } else {
                                       int recoveredValue216 = recoveredValue205 + (1);
                                       int recoveredValue217 = (int)(recoveredValue216);
                                       int recoveredValue218 = (int)(recoveredValue216);
                                       recoveredValue205 = recoveredValue217;
                                       recoveredValue206 = recoveredValue218;
                                       continue looprecoveredValue207;
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue209 <= 57) {
                                 int recoveredValue219 = recoveredValue205 + (1);
                                 int recoveredValue220 = (int)(recoveredValue219);
                                 int recoveredValue221 = (int)(recoveredValue219);
                                 recoveredValue205 = recoveredValue220;
                                 recoveredValue206 = recoveredValue221;
                                 continue looprecoveredValue207;
                              } else {
                                 if (recoveredValue209 == 43) {
                                    int recoveredValue222 = recoveredValue205 + (1);
                                    int recoveredValue223 = (int)(recoveredValue222);
                                    int recoveredValue224 = (int)(recoveredValue222);
                                    recoveredValue205 = recoveredValue223;
                                    recoveredValue206 = recoveredValue224;
                                    continue looprecoveredValue207;
                                 } else {
                                    if (recoveredValue209 == 45) {
                                       int recoveredValue225 = recoveredValue205 + (1);
                                       int recoveredValue226 = (int)(recoveredValue225);
                                       int recoveredValue227 = (int)(recoveredValue225);
                                       recoveredValue205 = recoveredValue226;
                                       recoveredValue206 = recoveredValue227;
                                       continue looprecoveredValue207;
                                    } else {
                                       if (recoveredValue209 != 46) {
                                          if (!(recoveredValue209 != 58)) {
                                             return (int)(recoveredValue205);
                                          }
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue228 = recoveredValue205 + (1);
                                          int recoveredValue229 = (int)(recoveredValue228);
                                          int recoveredValue230 = (int)(recoveredValue228);
                                          recoveredValue205 = recoveredValue229;
                                          recoveredValue206 = recoveredValue230;
                                          continue looprecoveredValue207;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue209 <= 90) {
                              int recoveredValue231 = recoveredValue205 + (1);
                              int recoveredValue232 = (int)(recoveredValue231);
                              int recoveredValue233 = (int)(recoveredValue231);
                              recoveredValue205 = recoveredValue232;
                              recoveredValue206 = recoveredValue233;
                              continue looprecoveredValue207;
                           } else {
                              if (recoveredValue209 < 48) {
                                 if (recoveredValue209 == 43) {
                                    int recoveredValue234 = recoveredValue205 + (1);
                                    int recoveredValue235 = (int)(recoveredValue234);
                                    int recoveredValue236 = (int)(recoveredValue234);
                                    recoveredValue205 = recoveredValue235;
                                    recoveredValue206 = recoveredValue236;
                                    continue looprecoveredValue207;
                                 } else {
                                    if (recoveredValue209 == 45) {
                                       int recoveredValue237 = recoveredValue205 + (1);
                                       int recoveredValue238 = (int)(recoveredValue237);
                                       int recoveredValue239 = (int)(recoveredValue237);
                                       recoveredValue205 = recoveredValue238;
                                       recoveredValue206 = recoveredValue239;
                                       continue looprecoveredValue207;
                                    } else {
                                       if (recoveredValue209 != 46) {
                                          if (!(recoveredValue209 != 58)) {
                                             return (int)(recoveredValue205);
                                          }
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue240 = recoveredValue205 + (1);
                                          int recoveredValue241 = (int)(recoveredValue240);
                                          int recoveredValue242 = (int)(recoveredValue240);
                                          recoveredValue205 = recoveredValue241;
                                          recoveredValue206 = recoveredValue242;
                                          continue looprecoveredValue207;
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue209 <= 57) {
                                    int recoveredValue243 = recoveredValue205 + (1);
                                    int recoveredValue244 = (int)(recoveredValue243);
                                    int recoveredValue245 = (int)(recoveredValue243);
                                    recoveredValue205 = recoveredValue244;
                                    recoveredValue206 = recoveredValue245;
                                    continue looprecoveredValue207;
                                 } else {
                                    if (recoveredValue209 == 43) {
                                       int recoveredValue246 = recoveredValue205 + (1);
                                       int recoveredValue247 = (int)(recoveredValue246);
                                       int recoveredValue248 = (int)(recoveredValue246);
                                       recoveredValue205 = recoveredValue247;
                                       recoveredValue206 = recoveredValue248;
                                       continue looprecoveredValue207;
                                    } else {
                                       if (recoveredValue209 == 45) {
                                          int recoveredValue249 = recoveredValue205 + (1);
                                          int recoveredValue250 = (int)(recoveredValue249);
                                          int recoveredValue251 = (int)(recoveredValue249);
                                          recoveredValue205 = recoveredValue250;
                                          recoveredValue206 = recoveredValue251;
                                          continue looprecoveredValue207;
                                       } else {
                                          if (recoveredValue209 != 46) {
                                             if (!(recoveredValue209 != 58)) {
                                                return (int)(recoveredValue205);
                                             }
                                             return (int)(-1);
                                          } else {
                                             int recoveredValue252 = recoveredValue205 + (1);
                                             int recoveredValue253 = (int)(recoveredValue252);
                                             int recoveredValue254 = (int)(recoveredValue252);
                                             recoveredValue205 = recoveredValue253;
                                             recoveredValue206 = recoveredValue254;
                                             continue looprecoveredValue207;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        if (recoveredValue209 <= 122) {
                           int recoveredValue255 = recoveredValue205 + (1);
                           int recoveredValue256 = (int)(recoveredValue255);
                           int recoveredValue257 = (int)(recoveredValue255);
                           recoveredValue205 = recoveredValue256;
                           recoveredValue206 = recoveredValue257;
                           continue looprecoveredValue207;
                        } else {
                           if (recoveredValue209 < 65) {
                              if (recoveredValue209 < 48) {
                                 if (recoveredValue209 == 43) {
                                    int recoveredValue258 = recoveredValue205 + (1);
                                    int recoveredValue259 = (int)(recoveredValue258);
                                    int recoveredValue260 = (int)(recoveredValue258);
                                    recoveredValue205 = recoveredValue259;
                                    recoveredValue206 = recoveredValue260;
                                    continue looprecoveredValue207;
                                 } else {
                                    if (recoveredValue209 == 45) {
                                       int recoveredValue261 = recoveredValue205 + (1);
                                       int recoveredValue262 = (int)(recoveredValue261);
                                       int recoveredValue263 = (int)(recoveredValue261);
                                       recoveredValue205 = recoveredValue262;
                                       recoveredValue206 = recoveredValue263;
                                       continue looprecoveredValue207;
                                    } else {
                                       if (recoveredValue209 != 46) {
                                          if (!(recoveredValue209 != 58)) {
                                             return (int)(recoveredValue205);
                                          }
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue264 = recoveredValue205 + (1);
                                          int recoveredValue265 = (int)(recoveredValue264);
                                          int recoveredValue266 = (int)(recoveredValue264);
                                          recoveredValue205 = recoveredValue265;
                                          recoveredValue206 = recoveredValue266;
                                          continue looprecoveredValue207;
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue209 <= 57) {
                                    int recoveredValue267 = recoveredValue205 + (1);
                                    int recoveredValue268 = (int)(recoveredValue267);
                                    int recoveredValue269 = (int)(recoveredValue267);
                                    recoveredValue205 = recoveredValue268;
                                    recoveredValue206 = recoveredValue269;
                                    continue looprecoveredValue207;
                                 } else {
                                    if (recoveredValue209 == 43) {
                                       int recoveredValue270 = recoveredValue205 + (1);
                                       int recoveredValue271 = (int)(recoveredValue270);
                                       int recoveredValue272 = (int)(recoveredValue270);
                                       recoveredValue205 = recoveredValue271;
                                       recoveredValue206 = recoveredValue272;
                                       continue looprecoveredValue207;
                                    } else {
                                       if (recoveredValue209 == 45) {
                                          int recoveredValue273 = recoveredValue205 + (1);
                                          int recoveredValue274 = (int)(recoveredValue273);
                                          int recoveredValue275 = (int)(recoveredValue273);
                                          recoveredValue205 = recoveredValue274;
                                          recoveredValue206 = recoveredValue275;
                                          continue looprecoveredValue207;
                                       } else {
                                          if (recoveredValue209 != 46) {
                                             if (!(recoveredValue209 != 58)) {
                                                return (int)(recoveredValue205);
                                             }
                                             return (int)(-1);
                                          } else {
                                             int recoveredValue276 = recoveredValue205 + (1);
                                             int recoveredValue277 = (int)(recoveredValue276);
                                             int recoveredValue278 = (int)(recoveredValue276);
                                             recoveredValue205 = recoveredValue277;
                                             recoveredValue206 = recoveredValue278;
                                             continue looprecoveredValue207;
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue209 <= 90) {
                                 int recoveredValue279 = recoveredValue205 + (1);
                                 int recoveredValue280 = (int)(recoveredValue279);
                                 int recoveredValue281 = (int)(recoveredValue279);
                                 recoveredValue205 = recoveredValue280;
                                 recoveredValue206 = recoveredValue281;
                                 continue looprecoveredValue207;
                              } else {
                                 if (recoveredValue209 < 48) {
                                    if (recoveredValue209 == 43) {
                                       int recoveredValue282 = recoveredValue205 + (1);
                                       int recoveredValue283 = (int)(recoveredValue282);
                                       int recoveredValue284 = (int)(recoveredValue282);
                                       recoveredValue205 = recoveredValue283;
                                       recoveredValue206 = recoveredValue284;
                                       continue looprecoveredValue207;
                                    } else {
                                       if (recoveredValue209 == 45) {
                                          int recoveredValue285 = recoveredValue205 + (1);
                                          int recoveredValue286 = (int)(recoveredValue285);
                                          int recoveredValue287 = (int)(recoveredValue285);
                                          recoveredValue205 = recoveredValue286;
                                          recoveredValue206 = recoveredValue287;
                                          continue looprecoveredValue207;
                                       } else {
                                          if (recoveredValue209 != 46) {
                                             if (!(recoveredValue209 != 58)) {
                                                return (int)(recoveredValue205);
                                             }
                                             return (int)(-1);
                                          } else {
                                             int recoveredValue288 = recoveredValue205 + (1);
                                             int recoveredValue289 = (int)(recoveredValue288);
                                             int recoveredValue290 = (int)(recoveredValue288);
                                             recoveredValue205 = recoveredValue289;
                                             recoveredValue206 = recoveredValue290;
                                             continue looprecoveredValue207;
                                          }
                                       }
                                    }
                                 } else {
                                    if (recoveredValue209 <= 57) {
                                       int recoveredValue291 = recoveredValue205 + (1);
                                       int recoveredValue292 = (int)(recoveredValue291);
                                       int recoveredValue293 = (int)(recoveredValue291);
                                       recoveredValue205 = recoveredValue292;
                                       recoveredValue206 = recoveredValue293;
                                       continue looprecoveredValue207;
                                    } else {
                                       if (recoveredValue209 == 43) {
                                          int recoveredValue294 = recoveredValue205 + (1);
                                          int recoveredValue295 = (int)(recoveredValue294);
                                          int recoveredValue296 = (int)(recoveredValue294);
                                          recoveredValue205 = recoveredValue295;
                                          recoveredValue206 = recoveredValue296;
                                          continue looprecoveredValue207;
                                       } else {
                                          if (recoveredValue209 == 45) {
                                             int recoveredValue297 = recoveredValue205 + (1);
                                             int recoveredValue298 = (int)(recoveredValue297);
                                             int recoveredValue299 = (int)(recoveredValue297);
                                             recoveredValue205 = recoveredValue298;
                                             recoveredValue206 = recoveredValue299;
                                             continue looprecoveredValue207;
                                          } else {
                                             if (recoveredValue209 != 46) {
                                                if (!(recoveredValue209 != 58)) {
                                                   return (int)(recoveredValue205);
                                                }
                                                return (int)(-1);
                                             } else {
                                                int recoveredValue300 = recoveredValue205 + (1);
                                                int recoveredValue301 = (int)(recoveredValue300);
                                                int recoveredValue302 = (int)(recoveredValue300);
                                                recoveredValue205 = recoveredValue301;
                                                recoveredValue206 = recoveredValue302;
                                                continue looprecoveredValue207;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static java.net.InetAddress spr_u2588__u2533_(java.lang.String arg0, int arg1, int arg2) {
      byte[] recoveredValue0 = new byte[16];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = -1;
      int recoveredValue4 = -1;
      int recoveredValue5 = arg1;
      int recoveredValue6 = (int)(recoveredValue2);
      int recoveredValue7 = (int)(recoveredValue3);
      int recoveredValue8 = (int)(recoveredValue4);
      int recoveredValue9 = (int)(recoveredValue5);
      int recoveredValue10 = (int)(arg1);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= arg2) {
            int recoveredValue12 = recoveredValue1.length;
            if (recoveredValue6 == recoveredValue12) {
               try {
                  java.net.InetAddress recoveredValue13 = java.net.InetAddress.getByAddress((byte[])(recoveredValue1));
                  return (java.net.InetAddress)(recoveredValue13);
               } catch (java.net.UnknownHostException recoveredValue14) {
                  java.lang.AssertionError recoveredValue16 = new java.lang.AssertionError();
                  throw recoveredValue16;
               }
            } else {
               if (!(recoveredValue7 != -1)) {
                  return (java.net.InetAddress)(null);
               }
               int recoveredValue17 = recoveredValue1.length;
               int recoveredValue18 = (recoveredValue6 - recoveredValue7);
               int recoveredValue19 = (recoveredValue17 - recoveredValue18);
               int recoveredValue20 = (recoveredValue6 - recoveredValue7);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(recoveredValue7), (java.lang.Object)(recoveredValue1), (int)(recoveredValue19), (int)(recoveredValue20));
               int recoveredValue21 = recoveredValue1.length;
               int recoveredValue22 = (recoveredValue21 - recoveredValue6);
               int recoveredValue23 = (recoveredValue7 + recoveredValue22);
               java.util.Arrays.fill((byte[])(recoveredValue1), (int)(recoveredValue7), (int)(recoveredValue23), (byte)((byte)(0)));
               try {
                  java.net.InetAddress recoveredValue24 = java.net.InetAddress.getByAddress((byte[])(recoveredValue1));
                  return (java.net.InetAddress)(recoveredValue24);
               } catch (java.net.UnknownHostException recoveredValue25) {
                  java.lang.AssertionError recoveredValue27 = new java.lang.AssertionError();
                  throw recoveredValue27;
               }
            }
         } else {
            int recoveredValue28 = recoveredValue1.length;
            if (!(recoveredValue6 != recoveredValue28)) {
               return (java.net.InetAddress)(null);
            }
            int recoveredValue29 = (recoveredValue9 + 2);
            if (recoveredValue29 > arg2) {
               if (recoveredValue6 == 0) {
                  int recoveredValue30 = 0;
                  int recoveredValue31 = recoveredValue9;
                  int recoveredValue32 = (int)(recoveredValue9);
                  int recoveredValue33 = (int)(recoveredValue30);
                  int recoveredValue34 = (int)(recoveredValue9);
                  looprecoveredValue35: while (true) {
                     if (recoveredValue34 >= arg2) {
                        int recoveredValue36 = (recoveredValue32 - recoveredValue31);
                        int recoveredValue37 = recoveredValue36;
                        if (recoveredValue36 == 0) {
                           return (java.net.InetAddress)(null);
                        } else {
                           if (!(recoveredValue37 <= 4)) {
                              return (java.net.InetAddress)(null);
                           }
                           int recoveredValue38 = (recoveredValue33 >>> 8);
                           int recoveredValue39 = recoveredValue6 + (1);
                           int recoveredValue40 = (recoveredValue38 & 255);
                           byte recoveredValue41 = (byte)(recoveredValue40);
                           recoveredValue1[recoveredValue6] = recoveredValue41;
                           int recoveredValue42 = (recoveredValue33 & 255);
                           int recoveredValue43 = recoveredValue39 + (1);
                           byte recoveredValue44 = (byte)(recoveredValue42);
                           recoveredValue1[recoveredValue39] = recoveredValue44;
                           int recoveredValue45 = (int)(recoveredValue43);
                           int recoveredValue46 = (int)(recoveredValue7);
                           int recoveredValue47 = (int)(recoveredValue31);
                           int recoveredValue48 = (int)(recoveredValue32);
                           int recoveredValue49 = (int)(recoveredValue32);
                           recoveredValue6 = recoveredValue45;
                           recoveredValue7 = recoveredValue46;
                           recoveredValue8 = recoveredValue47;
                           recoveredValue9 = recoveredValue48;
                           recoveredValue10 = recoveredValue49;
                           continue looprecoveredValue11;
                        }
                     } else {
                        char recoveredValue50 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue32));
                        char recoveredValue51 = recoveredValue50;
                        int recoveredValue52 = com.spire.presentation.packages.sprehq.spr_u215E__u252B_((char)(recoveredValue50));
                        int recoveredValue53 = recoveredValue52;
                        if (recoveredValue52 != -1) {
                           int recoveredValue54 = (recoveredValue33 << 4);
                           int recoveredValue55 = recoveredValue32 + (1);
                           int recoveredValue56 = (recoveredValue54 + recoveredValue53);
                           int recoveredValue57 = recoveredValue56;
                           int recoveredValue58 = (int)(recoveredValue55);
                           int recoveredValue59 = (int)(recoveredValue57);
                           int recoveredValue60 = (int)(recoveredValue55);
                           recoveredValue32 = recoveredValue58;
                           recoveredValue33 = recoveredValue59;
                           recoveredValue34 = recoveredValue60;
                           continue looprecoveredValue35;
                        } else {
                           int recoveredValue61 = (recoveredValue32 - recoveredValue31);
                           int recoveredValue62 = recoveredValue61;
                           if (recoveredValue61 == 0) {
                              return (java.net.InetAddress)(null);
                           } else {
                              if (!(recoveredValue62 <= 4)) {
                                 return (java.net.InetAddress)(null);
                              }
                              int recoveredValue63 = (recoveredValue33 >>> 8);
                              int recoveredValue64 = recoveredValue6 + (1);
                              int recoveredValue65 = (recoveredValue63 & 255);
                              byte recoveredValue66 = (byte)(recoveredValue65);
                              recoveredValue1[recoveredValue6] = recoveredValue66;
                              int recoveredValue67 = (recoveredValue33 & 255);
                              int recoveredValue68 = recoveredValue64 + (1);
                              byte recoveredValue69 = (byte)(recoveredValue67);
                              recoveredValue1[recoveredValue64] = recoveredValue69;
                              int recoveredValue70 = (int)(recoveredValue68);
                              int recoveredValue71 = (int)(recoveredValue7);
                              int recoveredValue72 = (int)(recoveredValue31);
                              int recoveredValue73 = (int)(recoveredValue32);
                              int recoveredValue74 = (int)(recoveredValue32);
                              recoveredValue6 = recoveredValue70;
                              recoveredValue7 = recoveredValue71;
                              recoveredValue8 = recoveredValue72;
                              recoveredValue9 = recoveredValue73;
                              recoveredValue10 = recoveredValue74;
                              continue looprecoveredValue11;
                           }
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue75 = ":";
                  boolean recoveredValue76 = ((java.lang.String)(arg0)).regionMatches((int)(recoveredValue9), (java.lang.String)(recoveredValue75), (int)(0), (int)(1));
                  if ((recoveredValue76 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue77 = ".";
                     boolean recoveredValue78 = ((java.lang.String)(arg0)).regionMatches((int)(recoveredValue9), (java.lang.String)(recoveredValue77), (int)(0), (int)(1));
                     if ((recoveredValue78 ? 1 : 0) == 0) {
                        return (java.net.InetAddress)(null);
                     } else {
                        int recoveredValue79 = (recoveredValue6 - 2);
                        boolean recoveredValue80 = com.spire.presentation.packages.sprzbq.spr_u2446__u2533_((java.lang.String)(arg0), (int)(recoveredValue8), (int)(arg2), (byte[])(recoveredValue1), (int)(recoveredValue79));
                        if (!((recoveredValue80 ? 1 : 0) != 0)) {
                           return (java.net.InetAddress)(null);
                        }
                        int recoveredValue81 = recoveredValue6 + (2);
                        int recoveredValue82 = recoveredValue1.length;
                        if (recoveredValue81 == recoveredValue82) {
                           try {
                              java.net.InetAddress recoveredValue83 = java.net.InetAddress.getByAddress((byte[])(recoveredValue1));
                              return (java.net.InetAddress)(recoveredValue83);
                           } catch (java.net.UnknownHostException recoveredValue84) {
                              java.lang.AssertionError recoveredValue86 = new java.lang.AssertionError();
                              throw recoveredValue86;
                           }
                        } else {
                           if (!(recoveredValue7 != -1)) {
                              return (java.net.InetAddress)(null);
                           }
                           int recoveredValue87 = recoveredValue1.length;
                           int recoveredValue88 = (recoveredValue81 - recoveredValue7);
                           int recoveredValue89 = (recoveredValue87 - recoveredValue88);
                           int recoveredValue90 = (recoveredValue81 - recoveredValue7);
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(recoveredValue7), (java.lang.Object)(recoveredValue1), (int)(recoveredValue89), (int)(recoveredValue90));
                           int recoveredValue91 = recoveredValue1.length;
                           int recoveredValue92 = (recoveredValue91 - recoveredValue81);
                           int recoveredValue93 = (recoveredValue7 + recoveredValue92);
                           java.util.Arrays.fill((byte[])(recoveredValue1), (int)(recoveredValue7), (int)(recoveredValue93), (byte)((byte)(0)));
                           try {
                              java.net.InetAddress recoveredValue94 = java.net.InetAddress.getByAddress((byte[])(recoveredValue1));
                              return (java.net.InetAddress)(recoveredValue94);
                           } catch (java.net.UnknownHostException recoveredValue95) {
                              java.lang.AssertionError recoveredValue97 = new java.lang.AssertionError();
                              throw recoveredValue97;
                           }
                        }
                     }
                  } else {
                     int recoveredValue98 = recoveredValue9 + (1);
                     int recoveredValue99 = 0;
                     int recoveredValue100 = recoveredValue98;
                     int recoveredValue101 = (int)(recoveredValue98);
                     int recoveredValue102 = (int)(recoveredValue99);
                     int recoveredValue103 = (int)(recoveredValue98);
                     looprecoveredValue104: while (true) {
                        if (recoveredValue103 >= arg2) {
                           int recoveredValue105 = (recoveredValue101 - recoveredValue100);
                           int recoveredValue106 = recoveredValue105;
                           if (recoveredValue105 == 0) {
                              return (java.net.InetAddress)(null);
                           } else {
                              if (!(recoveredValue106 <= 4)) {
                                 return (java.net.InetAddress)(null);
                              }
                              int recoveredValue107 = (recoveredValue102 >>> 8);
                              int recoveredValue108 = recoveredValue6 + (1);
                              int recoveredValue109 = (recoveredValue107 & 255);
                              byte recoveredValue110 = (byte)(recoveredValue109);
                              recoveredValue1[recoveredValue6] = recoveredValue110;
                              int recoveredValue111 = (recoveredValue102 & 255);
                              int recoveredValue112 = recoveredValue108 + (1);
                              byte recoveredValue113 = (byte)(recoveredValue111);
                              recoveredValue1[recoveredValue108] = recoveredValue113;
                              int recoveredValue114 = (int)(recoveredValue112);
                              int recoveredValue115 = (int)(recoveredValue7);
                              int recoveredValue116 = (int)(recoveredValue100);
                              int recoveredValue117 = (int)(recoveredValue101);
                              int recoveredValue118 = (int)(recoveredValue101);
                              recoveredValue6 = recoveredValue114;
                              recoveredValue7 = recoveredValue115;
                              recoveredValue8 = recoveredValue116;
                              recoveredValue9 = recoveredValue117;
                              recoveredValue10 = recoveredValue118;
                              continue looprecoveredValue11;
                           }
                        } else {
                           char recoveredValue119 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue101));
                           char recoveredValue120 = recoveredValue119;
                           int recoveredValue121 = com.spire.presentation.packages.sprehq.spr_u215E__u252B_((char)(recoveredValue119));
                           int recoveredValue122 = recoveredValue121;
                           if (recoveredValue121 != -1) {
                              int recoveredValue123 = (recoveredValue102 << 4);
                              int recoveredValue124 = recoveredValue101 + (1);
                              int recoveredValue125 = (recoveredValue123 + recoveredValue122);
                              int recoveredValue126 = recoveredValue125;
                              int recoveredValue127 = (int)(recoveredValue124);
                              int recoveredValue128 = (int)(recoveredValue126);
                              int recoveredValue129 = (int)(recoveredValue124);
                              recoveredValue101 = recoveredValue127;
                              recoveredValue102 = recoveredValue128;
                              recoveredValue103 = recoveredValue129;
                              continue looprecoveredValue104;
                           } else {
                              int recoveredValue130 = (recoveredValue101 - recoveredValue100);
                              int recoveredValue131 = recoveredValue130;
                              if (recoveredValue130 == 0) {
                                 return (java.net.InetAddress)(null);
                              } else {
                                 if (!(recoveredValue131 <= 4)) {
                                    return (java.net.InetAddress)(null);
                                 }
                                 int recoveredValue132 = (recoveredValue102 >>> 8);
                                 int recoveredValue133 = recoveredValue6 + (1);
                                 int recoveredValue134 = (recoveredValue132 & 255);
                                 byte recoveredValue135 = (byte)(recoveredValue134);
                                 recoveredValue1[recoveredValue6] = recoveredValue135;
                                 int recoveredValue136 = (recoveredValue102 & 255);
                                 int recoveredValue137 = recoveredValue133 + (1);
                                 byte recoveredValue138 = (byte)(recoveredValue136);
                                 recoveredValue1[recoveredValue133] = recoveredValue138;
                                 int recoveredValue139 = (int)(recoveredValue137);
                                 int recoveredValue140 = (int)(recoveredValue7);
                                 int recoveredValue141 = (int)(recoveredValue100);
                                 int recoveredValue142 = (int)(recoveredValue101);
                                 int recoveredValue143 = (int)(recoveredValue101);
                                 recoveredValue6 = recoveredValue139;
                                 recoveredValue7 = recoveredValue140;
                                 recoveredValue8 = recoveredValue141;
                                 recoveredValue9 = recoveredValue142;
                                 recoveredValue10 = recoveredValue143;
                                 continue looprecoveredValue11;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue144 = "@(";
               java.lang.String recoveredValue145 = com.spire.presentation.packages.sprwrz.spr_u2156__u201C_((java.lang.String)(recoveredValue144));
               boolean recoveredValue146 = ((java.lang.String)(arg0)).regionMatches((int)(recoveredValue9), (java.lang.String)(recoveredValue145), (int)(0), (int)(2));
               if ((recoveredValue146 ? 1 : 0) == 0) {
                  if (recoveredValue6 == 0) {
                     int recoveredValue147 = 0;
                     int recoveredValue148 = recoveredValue9;
                     int recoveredValue149 = (int)(recoveredValue9);
                     int recoveredValue150 = (int)(recoveredValue147);
                     int recoveredValue151 = (int)(recoveredValue9);
                     looprecoveredValue152: while (true) {
                        if (recoveredValue151 >= arg2) {
                           int recoveredValue153 = (recoveredValue149 - recoveredValue148);
                           int recoveredValue154 = recoveredValue153;
                           if (recoveredValue153 == 0) {
                              return (java.net.InetAddress)(null);
                           } else {
                              if (!(recoveredValue154 <= 4)) {
                                 return (java.net.InetAddress)(null);
                              }
                              int recoveredValue155 = (recoveredValue150 >>> 8);
                              int recoveredValue156 = recoveredValue6 + (1);
                              int recoveredValue157 = (recoveredValue155 & 255);
                              byte recoveredValue158 = (byte)(recoveredValue157);
                              recoveredValue1[recoveredValue6] = recoveredValue158;
                              int recoveredValue159 = (recoveredValue150 & 255);
                              int recoveredValue160 = recoveredValue156 + (1);
                              byte recoveredValue161 = (byte)(recoveredValue159);
                              recoveredValue1[recoveredValue156] = recoveredValue161;
                              int recoveredValue162 = (int)(recoveredValue160);
                              int recoveredValue163 = (int)(recoveredValue7);
                              int recoveredValue164 = (int)(recoveredValue148);
                              int recoveredValue165 = (int)(recoveredValue149);
                              int recoveredValue166 = (int)(recoveredValue149);
                              recoveredValue6 = recoveredValue162;
                              recoveredValue7 = recoveredValue163;
                              recoveredValue8 = recoveredValue164;
                              recoveredValue9 = recoveredValue165;
                              recoveredValue10 = recoveredValue166;
                              continue looprecoveredValue11;
                           }
                        } else {
                           char recoveredValue167 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue149));
                           char recoveredValue168 = recoveredValue167;
                           int recoveredValue169 = com.spire.presentation.packages.sprehq.spr_u215E__u252B_((char)(recoveredValue167));
                           int recoveredValue170 = recoveredValue169;
                           if (recoveredValue169 != -1) {
                              int recoveredValue171 = (recoveredValue150 << 4);
                              int recoveredValue172 = recoveredValue149 + (1);
                              int recoveredValue173 = (recoveredValue171 + recoveredValue170);
                              int recoveredValue174 = recoveredValue173;
                              int recoveredValue175 = (int)(recoveredValue172);
                              int recoveredValue176 = (int)(recoveredValue174);
                              int recoveredValue177 = (int)(recoveredValue172);
                              recoveredValue149 = recoveredValue175;
                              recoveredValue150 = recoveredValue176;
                              recoveredValue151 = recoveredValue177;
                              continue looprecoveredValue152;
                           } else {
                              int recoveredValue178 = (recoveredValue149 - recoveredValue148);
                              int recoveredValue179 = recoveredValue178;
                              if (recoveredValue178 == 0) {
                                 return (java.net.InetAddress)(null);
                              } else {
                                 if (!(recoveredValue179 <= 4)) {
                                    return (java.net.InetAddress)(null);
                                 }
                                 int recoveredValue180 = (recoveredValue150 >>> 8);
                                 int recoveredValue181 = recoveredValue6 + (1);
                                 int recoveredValue182 = (recoveredValue180 & 255);
                                 byte recoveredValue183 = (byte)(recoveredValue182);
                                 recoveredValue1[recoveredValue6] = recoveredValue183;
                                 int recoveredValue184 = (recoveredValue150 & 255);
                                 int recoveredValue185 = recoveredValue181 + (1);
                                 byte recoveredValue186 = (byte)(recoveredValue184);
                                 recoveredValue1[recoveredValue181] = recoveredValue186;
                                 int recoveredValue187 = (int)(recoveredValue185);
                                 int recoveredValue188 = (int)(recoveredValue7);
                                 int recoveredValue189 = (int)(recoveredValue148);
                                 int recoveredValue190 = (int)(recoveredValue149);
                                 int recoveredValue191 = (int)(recoveredValue149);
                                 recoveredValue6 = recoveredValue187;
                                 recoveredValue7 = recoveredValue188;
                                 recoveredValue8 = recoveredValue189;
                                 recoveredValue9 = recoveredValue190;
                                 recoveredValue10 = recoveredValue191;
                                 continue looprecoveredValue11;
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.String recoveredValue192 = ":";
                     boolean recoveredValue193 = ((java.lang.String)(arg0)).regionMatches((int)(recoveredValue9), (java.lang.String)(recoveredValue192), (int)(0), (int)(1));
                     if ((recoveredValue193 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue194 = ".";
                        boolean recoveredValue195 = ((java.lang.String)(arg0)).regionMatches((int)(recoveredValue9), (java.lang.String)(recoveredValue194), (int)(0), (int)(1));
                        if ((recoveredValue195 ? 1 : 0) == 0) {
                           return (java.net.InetAddress)(null);
                        } else {
                           int recoveredValue196 = (recoveredValue6 - 2);
                           boolean recoveredValue197 = com.spire.presentation.packages.sprzbq.spr_u2446__u2533_((java.lang.String)(arg0), (int)(recoveredValue8), (int)(arg2), (byte[])(recoveredValue1), (int)(recoveredValue196));
                           if (!((recoveredValue197 ? 1 : 0) != 0)) {
                              return (java.net.InetAddress)(null);
                           }
                           int recoveredValue198 = recoveredValue6 + (2);
                           int recoveredValue199 = recoveredValue1.length;
                           if (recoveredValue198 == recoveredValue199) {
                              try {
                                 java.net.InetAddress recoveredValue200 = java.net.InetAddress.getByAddress((byte[])(recoveredValue1));
                                 return (java.net.InetAddress)(recoveredValue200);
                              } catch (java.net.UnknownHostException recoveredValue201) {
                                 java.lang.AssertionError recoveredValue203 = new java.lang.AssertionError();
                                 throw recoveredValue203;
                              }
                           } else {
                              if (!(recoveredValue7 != -1)) {
                                 return (java.net.InetAddress)(null);
                              }
                              int recoveredValue204 = recoveredValue1.length;
                              int recoveredValue205 = (recoveredValue198 - recoveredValue7);
                              int recoveredValue206 = (recoveredValue204 - recoveredValue205);
                              int recoveredValue207 = (recoveredValue198 - recoveredValue7);
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(recoveredValue7), (java.lang.Object)(recoveredValue1), (int)(recoveredValue206), (int)(recoveredValue207));
                              int recoveredValue208 = recoveredValue1.length;
                              int recoveredValue209 = (recoveredValue208 - recoveredValue198);
                              int recoveredValue210 = (recoveredValue7 + recoveredValue209);
                              java.util.Arrays.fill((byte[])(recoveredValue1), (int)(recoveredValue7), (int)(recoveredValue210), (byte)((byte)(0)));
                              try {
                                 java.net.InetAddress recoveredValue211 = java.net.InetAddress.getByAddress((byte[])(recoveredValue1));
                                 return (java.net.InetAddress)(recoveredValue211);
                              } catch (java.net.UnknownHostException recoveredValue212) {
                                 java.lang.AssertionError recoveredValue214 = new java.lang.AssertionError();
                                 throw recoveredValue214;
                              }
                           }
                        }
                     } else {
                        int recoveredValue215 = recoveredValue9 + (1);
                        int recoveredValue216 = 0;
                        int recoveredValue217 = recoveredValue215;
                        int recoveredValue218 = (int)(recoveredValue215);
                        int recoveredValue219 = (int)(recoveredValue216);
                        int recoveredValue220 = (int)(recoveredValue215);
                        looprecoveredValue221: while (true) {
                           if (recoveredValue220 >= arg2) {
                              int recoveredValue222 = (recoveredValue218 - recoveredValue217);
                              int recoveredValue223 = recoveredValue222;
                              if (recoveredValue222 == 0) {
                                 return (java.net.InetAddress)(null);
                              } else {
                                 if (!(recoveredValue223 <= 4)) {
                                    return (java.net.InetAddress)(null);
                                 }
                                 int recoveredValue224 = (recoveredValue219 >>> 8);
                                 int recoveredValue225 = recoveredValue6 + (1);
                                 int recoveredValue226 = (recoveredValue224 & 255);
                                 byte recoveredValue227 = (byte)(recoveredValue226);
                                 recoveredValue1[recoveredValue6] = recoveredValue227;
                                 int recoveredValue228 = (recoveredValue219 & 255);
                                 int recoveredValue229 = recoveredValue225 + (1);
                                 byte recoveredValue230 = (byte)(recoveredValue228);
                                 recoveredValue1[recoveredValue225] = recoveredValue230;
                                 int recoveredValue231 = (int)(recoveredValue229);
                                 int recoveredValue232 = (int)(recoveredValue7);
                                 int recoveredValue233 = (int)(recoveredValue217);
                                 int recoveredValue234 = (int)(recoveredValue218);
                                 int recoveredValue235 = (int)(recoveredValue218);
                                 recoveredValue6 = recoveredValue231;
                                 recoveredValue7 = recoveredValue232;
                                 recoveredValue8 = recoveredValue233;
                                 recoveredValue9 = recoveredValue234;
                                 recoveredValue10 = recoveredValue235;
                                 continue looprecoveredValue11;
                              }
                           } else {
                              char recoveredValue236 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue218));
                              char recoveredValue237 = recoveredValue236;
                              int recoveredValue238 = com.spire.presentation.packages.sprehq.spr_u215E__u252B_((char)(recoveredValue236));
                              int recoveredValue239 = recoveredValue238;
                              if (recoveredValue238 != -1) {
                                 int recoveredValue240 = (recoveredValue219 << 4);
                                 int recoveredValue241 = recoveredValue218 + (1);
                                 int recoveredValue242 = (recoveredValue240 + recoveredValue239);
                                 int recoveredValue243 = recoveredValue242;
                                 int recoveredValue244 = (int)(recoveredValue241);
                                 int recoveredValue245 = (int)(recoveredValue243);
                                 int recoveredValue246 = (int)(recoveredValue241);
                                 recoveredValue218 = recoveredValue244;
                                 recoveredValue219 = recoveredValue245;
                                 recoveredValue220 = recoveredValue246;
                                 continue looprecoveredValue221;
                              } else {
                                 int recoveredValue247 = (recoveredValue218 - recoveredValue217);
                                 int recoveredValue248 = recoveredValue247;
                                 if (recoveredValue247 == 0) {
                                    return (java.net.InetAddress)(null);
                                 } else {
                                    if (!(recoveredValue248 <= 4)) {
                                       return (java.net.InetAddress)(null);
                                    }
                                    int recoveredValue249 = (recoveredValue219 >>> 8);
                                    int recoveredValue250 = recoveredValue6 + (1);
                                    int recoveredValue251 = (recoveredValue249 & 255);
                                    byte recoveredValue252 = (byte)(recoveredValue251);
                                    recoveredValue1[recoveredValue6] = recoveredValue252;
                                    int recoveredValue253 = (recoveredValue219 & 255);
                                    int recoveredValue254 = recoveredValue250 + (1);
                                    byte recoveredValue255 = (byte)(recoveredValue253);
                                    recoveredValue1[recoveredValue250] = recoveredValue255;
                                    int recoveredValue256 = (int)(recoveredValue254);
                                    int recoveredValue257 = (int)(recoveredValue7);
                                    int recoveredValue258 = (int)(recoveredValue217);
                                    int recoveredValue259 = (int)(recoveredValue218);
                                    int recoveredValue260 = (int)(recoveredValue218);
                                    recoveredValue6 = recoveredValue256;
                                    recoveredValue7 = recoveredValue257;
                                    recoveredValue8 = recoveredValue258;
                                    recoveredValue9 = recoveredValue259;
                                    recoveredValue10 = recoveredValue260;
                                    continue looprecoveredValue11;
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  if (!(recoveredValue7 == -1)) {
                     return (java.net.InetAddress)(null);
                  }
                  int recoveredValue261 = recoveredValue9 + (2);
                  int recoveredValue262 = recoveredValue6 + (2);
                  int recoveredValue263 = recoveredValue262;
                  if (recoveredValue261 != arg2) {
                     int recoveredValue264 = 0;
                     int recoveredValue265 = recoveredValue261;
                     int recoveredValue266 = (int)(recoveredValue261);
                     int recoveredValue267 = (int)(recoveredValue264);
                     int recoveredValue268 = (int)(recoveredValue261);
                     looprecoveredValue269: while (true) {
                        if (recoveredValue268 >= arg2) {
                           int recoveredValue270 = (recoveredValue266 - recoveredValue265);
                           int recoveredValue271 = recoveredValue270;
                           if (recoveredValue270 == 0) {
                              return (java.net.InetAddress)(null);
                           } else {
                              if (!(recoveredValue271 <= 4)) {
                                 return (java.net.InetAddress)(null);
                              }
                              int recoveredValue272 = (recoveredValue267 >>> 8);
                              int recoveredValue273 = recoveredValue262 + (1);
                              int recoveredValue274 = (recoveredValue272 & 255);
                              byte recoveredValue275 = (byte)(recoveredValue274);
                              recoveredValue1[recoveredValue262] = recoveredValue275;
                              int recoveredValue276 = (recoveredValue267 & 255);
                              int recoveredValue277 = recoveredValue273 + (1);
                              byte recoveredValue278 = (byte)(recoveredValue276);
                              recoveredValue1[recoveredValue273] = recoveredValue278;
                              int recoveredValue279 = (int)(recoveredValue277);
                              int recoveredValue280 = (int)(recoveredValue263);
                              int recoveredValue281 = (int)(recoveredValue265);
                              int recoveredValue282 = (int)(recoveredValue266);
                              int recoveredValue283 = (int)(recoveredValue266);
                              recoveredValue6 = recoveredValue279;
                              recoveredValue7 = recoveredValue280;
                              recoveredValue8 = recoveredValue281;
                              recoveredValue9 = recoveredValue282;
                              recoveredValue10 = recoveredValue283;
                              continue looprecoveredValue11;
                           }
                        } else {
                           char recoveredValue284 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue266));
                           char recoveredValue285 = recoveredValue284;
                           int recoveredValue286 = com.spire.presentation.packages.sprehq.spr_u215E__u252B_((char)(recoveredValue284));
                           int recoveredValue287 = recoveredValue286;
                           if (recoveredValue286 != -1) {
                              int recoveredValue288 = (recoveredValue267 << 4);
                              int recoveredValue289 = recoveredValue266 + (1);
                              int recoveredValue290 = (recoveredValue288 + recoveredValue287);
                              int recoveredValue291 = recoveredValue290;
                              int recoveredValue292 = (int)(recoveredValue289);
                              int recoveredValue293 = (int)(recoveredValue291);
                              int recoveredValue294 = (int)(recoveredValue289);
                              recoveredValue266 = recoveredValue292;
                              recoveredValue267 = recoveredValue293;
                              recoveredValue268 = recoveredValue294;
                              continue looprecoveredValue269;
                           } else {
                              int recoveredValue295 = (recoveredValue266 - recoveredValue265);
                              int recoveredValue296 = recoveredValue295;
                              if (recoveredValue295 == 0) {
                                 return (java.net.InetAddress)(null);
                              } else {
                                 if (!(recoveredValue296 <= 4)) {
                                    return (java.net.InetAddress)(null);
                                 }
                                 int recoveredValue297 = (recoveredValue267 >>> 8);
                                 int recoveredValue298 = recoveredValue262 + (1);
                                 int recoveredValue299 = (recoveredValue297 & 255);
                                 byte recoveredValue300 = (byte)(recoveredValue299);
                                 recoveredValue1[recoveredValue262] = recoveredValue300;
                                 int recoveredValue301 = (recoveredValue267 & 255);
                                 int recoveredValue302 = recoveredValue298 + (1);
                                 byte recoveredValue303 = (byte)(recoveredValue301);
                                 recoveredValue1[recoveredValue298] = recoveredValue303;
                                 int recoveredValue304 = (int)(recoveredValue302);
                                 int recoveredValue305 = (int)(recoveredValue263);
                                 int recoveredValue306 = (int)(recoveredValue265);
                                 int recoveredValue307 = (int)(recoveredValue266);
                                 int recoveredValue308 = (int)(recoveredValue266);
                                 recoveredValue6 = recoveredValue304;
                                 recoveredValue7 = recoveredValue305;
                                 recoveredValue8 = recoveredValue306;
                                 recoveredValue9 = recoveredValue307;
                                 recoveredValue10 = recoveredValue308;
                                 continue looprecoveredValue11;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue309 = recoveredValue1.length;
                     if (recoveredValue262 == recoveredValue309) {
                        try {
                           java.net.InetAddress recoveredValue310 = java.net.InetAddress.getByAddress((byte[])(recoveredValue1));
                           return (java.net.InetAddress)(recoveredValue310);
                        } catch (java.net.UnknownHostException recoveredValue311) {
                           java.lang.AssertionError recoveredValue313 = new java.lang.AssertionError();
                           throw recoveredValue313;
                        }
                     } else {
                        if (!(recoveredValue263 != -1)) {
                           return (java.net.InetAddress)(null);
                        }
                        int recoveredValue314 = recoveredValue1.length;
                        int recoveredValue315 = (recoveredValue262 - recoveredValue263);
                        int recoveredValue316 = (recoveredValue314 - recoveredValue315);
                        int recoveredValue317 = (recoveredValue262 - recoveredValue263);
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(recoveredValue263), (java.lang.Object)(recoveredValue1), (int)(recoveredValue316), (int)(recoveredValue317));
                        int recoveredValue318 = recoveredValue1.length;
                        int recoveredValue319 = (recoveredValue318 - recoveredValue262);
                        int recoveredValue320 = (recoveredValue263 + recoveredValue319);
                        java.util.Arrays.fill((byte[])(recoveredValue1), (int)(recoveredValue263), (int)(recoveredValue320), (byte)((byte)(0)));
                        try {
                           java.net.InetAddress recoveredValue321 = java.net.InetAddress.getByAddress((byte[])(recoveredValue1));
                           return (java.net.InetAddress)(recoveredValue321);
                        } catch (java.net.UnknownHostException recoveredValue322) {
                           java.lang.AssertionError recoveredValue324 = new java.lang.AssertionError();
                           throw recoveredValue324;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean spr_u2446__u2533_(java.lang.String arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      int recoveredValue0 = arg4;
      int recoveredValue1 = arg1;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(arg1);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg2) {
            int recoveredValue6 = (arg4 + 4);
            if (!(recoveredValue2 == recoveredValue6)) {
               return ((0 & 1) != 0);
            }
            return ((1 & 1) != 0);
         } else {
            int recoveredValue7 = arg3.length;
            if (!(recoveredValue2 != recoveredValue7)) {
               return ((0 & 1) != 0);
            }
            if (recoveredValue2 == arg4) {
               int recoveredValue8 = 0;
               int recoveredValue9 = recoveredValue3;
               int recoveredValue10 = (int)(recoveredValue3);
               int recoveredValue11 = (int)(recoveredValue8);
               int recoveredValue12 = (int)(recoveredValue3);
               looprecoveredValue13: while (true) {
                  if (recoveredValue12 >= arg2) {
                     int recoveredValue14 = (recoveredValue10 - recoveredValue9);
                     int recoveredValue15 = recoveredValue14;
                     if (!(recoveredValue14 != 0)) {
                        return ((0 & 1) != 0);
                     }
                     byte recoveredValue16 = (byte)(recoveredValue11);
                     int recoveredValue17 = recoveredValue2 + (1);
                     arg3[recoveredValue2] = recoveredValue16;
                     int recoveredValue18 = (int)(recoveredValue17);
                     int recoveredValue19 = (int)(recoveredValue10);
                     int recoveredValue20 = (int)(recoveredValue10);
                     recoveredValue2 = recoveredValue18;
                     recoveredValue3 = recoveredValue19;
                     recoveredValue4 = recoveredValue20;
                     continue looprecoveredValue5;
                  } else {
                     char recoveredValue21 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue10));
                     char recoveredValue22 = recoveredValue21;
                     if (recoveredValue21 < 48) {
                        int recoveredValue23 = (recoveredValue10 - recoveredValue9);
                        int recoveredValue24 = recoveredValue23;
                        if (!(recoveredValue23 != 0)) {
                           return ((0 & 1) != 0);
                        }
                        byte recoveredValue25 = (byte)(recoveredValue11);
                        int recoveredValue26 = recoveredValue2 + (1);
                        arg3[recoveredValue2] = recoveredValue25;
                        int recoveredValue27 = (int)(recoveredValue26);
                        int recoveredValue28 = (int)(recoveredValue10);
                        int recoveredValue29 = (int)(recoveredValue10);
                        recoveredValue2 = recoveredValue27;
                        recoveredValue3 = recoveredValue28;
                        recoveredValue4 = recoveredValue29;
                        continue looprecoveredValue5;
                     } else {
                        if (recoveredValue22 <= 57) {
                           if (recoveredValue11 != 0) {
                              int recoveredValue30 = (recoveredValue11 * 10);
                              int recoveredValue31 = (recoveredValue30 + recoveredValue22);
                              int recoveredValue32 = (recoveredValue31 - 48);
                              int recoveredValue33 = recoveredValue32;
                              if (!(recoveredValue32 <= 255)) {
                                 return ((0 & 1) != 0);
                              }
                              int recoveredValue34 = recoveredValue10 + (1);
                              int recoveredValue35 = (int)(recoveredValue34);
                              int recoveredValue36 = (int)(recoveredValue33);
                              int recoveredValue37 = (int)(recoveredValue34);
                              recoveredValue10 = recoveredValue35;
                              recoveredValue11 = recoveredValue36;
                              recoveredValue12 = recoveredValue37;
                              continue looprecoveredValue13;
                           } else {
                              if (!(recoveredValue9 == recoveredValue10)) {
                                 return ((0 & 1) != 0);
                              }
                              int recoveredValue38 = (recoveredValue11 * 10);
                              int recoveredValue39 = (recoveredValue38 + recoveredValue22);
                              int recoveredValue40 = (recoveredValue39 - 48);
                              int recoveredValue41 = recoveredValue40;
                              if (!(recoveredValue40 <= 255)) {
                                 return ((0 & 1) != 0);
                              }
                              int recoveredValue42 = recoveredValue10 + (1);
                              int recoveredValue43 = (int)(recoveredValue42);
                              int recoveredValue44 = (int)(recoveredValue41);
                              int recoveredValue45 = (int)(recoveredValue42);
                              recoveredValue10 = recoveredValue43;
                              recoveredValue11 = recoveredValue44;
                              recoveredValue12 = recoveredValue45;
                              continue looprecoveredValue13;
                           }
                        } else {
                           int recoveredValue46 = (recoveredValue10 - recoveredValue9);
                           int recoveredValue47 = recoveredValue46;
                           if (!(recoveredValue46 != 0)) {
                              return ((0 & 1) != 0);
                           }
                           byte recoveredValue48 = (byte)(recoveredValue11);
                           int recoveredValue49 = recoveredValue2 + (1);
                           arg3[recoveredValue2] = recoveredValue48;
                           int recoveredValue50 = (int)(recoveredValue49);
                           int recoveredValue51 = (int)(recoveredValue10);
                           int recoveredValue52 = (int)(recoveredValue10);
                           recoveredValue2 = recoveredValue50;
                           recoveredValue3 = recoveredValue51;
                           recoveredValue4 = recoveredValue52;
                           continue looprecoveredValue5;
                        }
                     }
                  }
               }
            } else {
               char recoveredValue53 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue3));
               if (!(recoveredValue53 == 46)) {
                  return ((0 & 1) != 0);
               }
               int recoveredValue54 = recoveredValue3 + (1);
               int recoveredValue55 = 0;
               int recoveredValue56 = recoveredValue54;
               int recoveredValue57 = (int)(recoveredValue54);
               int recoveredValue58 = (int)(recoveredValue55);
               int recoveredValue59 = (int)(recoveredValue54);
               looprecoveredValue60: while (true) {
                  if (recoveredValue59 >= arg2) {
                     int recoveredValue61 = (recoveredValue57 - recoveredValue56);
                     int recoveredValue62 = recoveredValue61;
                     if (!(recoveredValue61 != 0)) {
                        return ((0 & 1) != 0);
                     }
                     byte recoveredValue63 = (byte)(recoveredValue58);
                     int recoveredValue64 = recoveredValue2 + (1);
                     arg3[recoveredValue2] = recoveredValue63;
                     int recoveredValue65 = (int)(recoveredValue64);
                     int recoveredValue66 = (int)(recoveredValue57);
                     int recoveredValue67 = (int)(recoveredValue57);
                     recoveredValue2 = recoveredValue65;
                     recoveredValue3 = recoveredValue66;
                     recoveredValue4 = recoveredValue67;
                     continue looprecoveredValue5;
                  } else {
                     char recoveredValue68 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue57));
                     char recoveredValue69 = recoveredValue68;
                     if (recoveredValue68 < 48) {
                        int recoveredValue70 = (recoveredValue57 - recoveredValue56);
                        int recoveredValue71 = recoveredValue70;
                        if (!(recoveredValue70 != 0)) {
                           return ((0 & 1) != 0);
                        }
                        byte recoveredValue72 = (byte)(recoveredValue58);
                        int recoveredValue73 = recoveredValue2 + (1);
                        arg3[recoveredValue2] = recoveredValue72;
                        int recoveredValue74 = (int)(recoveredValue73);
                        int recoveredValue75 = (int)(recoveredValue57);
                        int recoveredValue76 = (int)(recoveredValue57);
                        recoveredValue2 = recoveredValue74;
                        recoveredValue3 = recoveredValue75;
                        recoveredValue4 = recoveredValue76;
                        continue looprecoveredValue5;
                     } else {
                        if (recoveredValue69 <= 57) {
                           if (recoveredValue58 != 0) {
                              int recoveredValue77 = (recoveredValue58 * 10);
                              int recoveredValue78 = (recoveredValue77 + recoveredValue69);
                              int recoveredValue79 = (recoveredValue78 - 48);
                              int recoveredValue80 = recoveredValue79;
                              if (!(recoveredValue79 <= 255)) {
                                 return ((0 & 1) != 0);
                              }
                              int recoveredValue81 = recoveredValue57 + (1);
                              int recoveredValue82 = (int)(recoveredValue81);
                              int recoveredValue83 = (int)(recoveredValue80);
                              int recoveredValue84 = (int)(recoveredValue81);
                              recoveredValue57 = recoveredValue82;
                              recoveredValue58 = recoveredValue83;
                              recoveredValue59 = recoveredValue84;
                              continue looprecoveredValue60;
                           } else {
                              if (!(recoveredValue56 == recoveredValue57)) {
                                 return ((0 & 1) != 0);
                              }
                              int recoveredValue85 = (recoveredValue58 * 10);
                              int recoveredValue86 = (recoveredValue85 + recoveredValue69);
                              int recoveredValue87 = (recoveredValue86 - 48);
                              int recoveredValue88 = recoveredValue87;
                              if (!(recoveredValue87 <= 255)) {
                                 return ((0 & 1) != 0);
                              }
                              int recoveredValue89 = recoveredValue57 + (1);
                              int recoveredValue90 = (int)(recoveredValue89);
                              int recoveredValue91 = (int)(recoveredValue88);
                              int recoveredValue92 = (int)(recoveredValue89);
                              recoveredValue57 = recoveredValue90;
                              recoveredValue58 = recoveredValue91;
                              recoveredValue59 = recoveredValue92;
                              continue looprecoveredValue60;
                           }
                        } else {
                           int recoveredValue93 = (recoveredValue57 - recoveredValue56);
                           int recoveredValue94 = recoveredValue93;
                           if (!(recoveredValue93 != 0)) {
                              return ((0 & 1) != 0);
                           }
                           byte recoveredValue95 = (byte)(recoveredValue58);
                           int recoveredValue96 = recoveredValue2 + (1);
                           arg3[recoveredValue2] = recoveredValue95;
                           int recoveredValue97 = (int)(recoveredValue96);
                           int recoveredValue98 = (int)(recoveredValue57);
                           int recoveredValue99 = (int)(recoveredValue57);
                           recoveredValue2 = recoveredValue97;
                           recoveredValue3 = recoveredValue98;
                           recoveredValue4 = recoveredValue99;
                           continue looprecoveredValue5;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
