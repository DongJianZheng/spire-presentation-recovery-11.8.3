package com.spire.presentation.packages;

import java.util.Iterator;

@sprrsa
public class sprtuia {
   public static final int spr_u00B6_ = 20;
   public static final int spr_u201C_ = 4096;
   private int spr_u2018_;
   private int spr_u2020_;
   private static final sprusca spr_u2026_;
   private sprmtia spr_u203C_;
   public static final int spr_u201D_ = 300;
   private int spr_u2031_ = 300;

   public sprtuia(int i) {
      this.spr_u2018_ = 20;
      this.spr_u2020_ = 4096;
      if (i <= 0) {
         throw new sprquha(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f928a.$l&>$-5)3l5$ \"a6$>."), sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018F+F8N/^"));
      }

      this.spr_u2031_ = i;
   }

   public static boolean spr_u2594__u2327__uFEFF__u2014_/* $VF was: spr▔⌧﻿— */(sprspga sprspga, String s) {
      if (!spr_u2584__u2328__uFEFF__u2014_/* $VF was: spr▄⌨﻿— */(s)) {
         return false;
      }

      sprdyia sprdyiax = null;
      sprdyia[] asprdyia2 = new sprdyia[1];
      boolean flag1 = true;
      asprdyia2[0] = sprdyiax;
      sprdyia[] asprdyia = asprdyia2;
      boolean flag = sprdyia.spr_u25D0__u2247__uFEFF__u2014_/* $VF was: spr◐≇﻿— */(s, asprdyia);
      sprdyiax = asprdyia[0];
      if (flag) {
         if (s.charAt(0) == '.') {
            return false;
         }

         sprdyia[] asprdyia1;
         int i = (asprdyia1 = spryvia.spr_u2506__u2327__uFEFF__u2014_/* $VF was: spr┆⌧﻿— */(sprspga.spr_u2588__u2022__uFEFF__u2014_/* $VF was: spr█•﻿— */())).length;

         int j;
         for (int k = j = 0; k < i; k = ++j) {
            sprdyia sprdyiax__local48_21 = asprdyia1[j];
            if (sprdyiax__local48_21.equals(sprdyiax__local48_21)) {
               return true;
            }
         }

         return false;
      } else {
         return spr_u2580__u2328__uFEFF__u2014_/* $VF was: spr▀⌨﻿— */(s, sprspga.spr_u250E__u215D_/* $VF was: spr┎⅝ */(), false);
      }
   }

   public void spr_u00A7__u2327__uFEFF__u2014_/* $VF was: spr§⌧﻿— */(spripia spripia) {
      if (spripia == null) {
         throw new sprkyja(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("/.#*%$"));
      }

      this.spr_u2550__u2328__uFEFF__u2014_/* $VF was: spr═⌨﻿— */(spripia);
   }

   public static spripia spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      String[] astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s, ';');
      spripia spripia = new spripia();

      int i;
      for (int k = i = 0; k < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(astring).spr_u2031__u2013_/* $VF was: spr‱– */(); k = ++i) {
         String s1;
         String s2;
         int j;
         if ((j = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(astring[i], '=')) == -1) {
            s1 = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(astring[i]);
            s2 = sprraia.spr_u201D_;
         } else {
            s1 = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(astring[i], 0, j));
            s2 = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(astring[i], j + 1));
         }

         switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprraia.spr_u222E__u222B__uFEFF__u2014_/* $VF was: spr∮∫﻿— */(s1))) {
            case 0:
            case 1:

               if (spripia.spr_u233C__u224B_/* $VF was: spr⌼≋ */().length() == 0) {
                  spripia.spr_u2515__u2553_/* $VF was: spr┕╓ */(s2);
               }
               break;
            case 2:
            case 3:
               if (spripia.spr_u2580__u250A_/* $VF was: spr▀┊ */().length() == 0) {
                  spripia.spr_u2030__u215D_/* $VF was: spr‰⅝ */(s2);
               }
               break;
            case 4:
            case 5:
               if (sprgtja.spr_u25D0__u2440__uFEFF__u2014_/* $VF was: spr◐⑀﻿— */(spripia.spr_u25A7__u2326__uFEFF__u2014_/* $VF was: spr▧⌦﻿— */(), sprgtja.spr_u2042_)) {
                  spripia.spr_u251B__u2326__uFEFF__u2014_/* $VF was: spr┛⌦﻿— */(
                     sprgtja.spr_u2042__u2444__uFEFF__u2014_/* $VF was: spr⁂⑄﻿— */(
                           sprgtja.spr_u2542__u2440__uFEFF__u2014_/* $VF was: spr╂⑀﻿— */(
                                 s2,
                                 sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("?C?\u000b{C?\n\u0016j\u0016\n\"^\"^{o\u0013\u001d6JaT(\u0007\u001c{\u0016s"),
                                 sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
                              )
                              .spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
                           1L
                        )
                        .spr_u215C__u2530_/* $VF was: spr⅜┰ */()
                  );
               }
               break;
            case 6:
               spripia.spr_u233E__u2326__uFEFF__u2014_/* $VF was: spr⌾⌦﻿— */(true);
               break;
            case 7:
               spripia.spr_u25A4__u2326__uFEFF__u2014_/* $VF was: spr▤⌦﻿— */(true);
               break;
            default:
               if (spripia.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().length() == 0) {
                  spripia.spr_u2503__u00AC_/* $VF was: spr┃¬ */(s1);
                  spripia.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s2);
               }
         }
      }

      return spripia;
   }

   public sprtuia() {
      this.spr_u2018_ = 20;
      this.spr_u2020_ = 4096;
   }

   public void spr_u251D__u2327__uFEFF__u2014_/* $VF was: spr┝⌧﻿— */(int i) {
      if (i <= 0) {
         throw new sprawja("value");
      }

      this.spr_u2020_ = i;
   }

   public int spr_u251E__u2327__uFEFF__u2014_/* $VF was: spr┞⌧﻿— */() {
      return this.spr_u2018_;
   }

   public void spr_u258E__u2327__uFEFF__u2014_/* $VF was: spr▎⌧﻿— */(sprspga sprspga, String s) {
      if (sprspga == null) {
         throw new sprkyja("uri");
      }

      if (s == null) {
         throw new sprkyja(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("8H4L2B\u0013B:C>U"));
      }

      if (s.length() != 0) {
         String[] astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s, ',');

         int i;
         for (int j = i = 0; j < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(astring).spr_u2031__u2013_/* $VF was: spr‱– */(); j = ++i) {
            String s1 = astring[i];
            if (sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(astring).spr_u2031__u2013_/* $VF was: spr‱– */() > i + 1
               && sprruha.spr_u250B__u222B__uFEFF__u2014_/* $VF was: spr┋∫﻿— */(
                  astring[i], sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("of$41%3)2\u00102f|\u00102fi\u0001.\"=\u00184)=\u001b$(=\u0018)9=\n3%=\u001f 8=\u001f4\"h"), 66
               )
               && sprruha.spr_u250B__u222B__uFEFF__u2014_/* $VF was: spr┋∫﻿— */(
                  astring[i + 1],
                  sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "{({?\\iZv\u000f\u0011F5[\u001dB9[\u0016F)[\u001aW)[\u0016F\"[\u0011R5[\u0011R7[\u001aR<[\bB+[\u0014D/[\u0015H-[\u001fB8\u000ev{?\\oZ{{?\\iZa{?\\iZa{?\\iZ{`\u0016s"
                  ),
                  66
               )) {
               s1 = new sprghha(s1).spr_u253F__u2523_/* $VF was: spr┿┣ */(",").spr_u253F__u2523_/* $VF was: spr┿┣ */(astring[++i]).toString();
            }

            try {
               spripia spripiax;
               spripia spripiax__local181_24;
               if ((spripiax__local181_24 = spr_u251E__u2512_/* $VF was: spr┞┒ */(s1)).spr_u233C__u224B_/* $VF was: spr⌼≋ */().length() == 0) {
                  spripiax__local181_24 = spripiax__local181_24;
                  spripiax__local181_24.spr_u2515__u2553_/* $VF was: spr┕╓ */(sprspga.spr_u203B__u2512_/* $VF was: spr※┒ */());
               } else {
                  if (!sprraia.spr_u2521__u21C6__uFEFF__u2014_/* $VF was: spr┡⇆﻿— */(sprspga.spr_u203B__u2512_/* $VF was: spr※┒ */(), spripiax__local181_24.spr_u233C__u224B_/* $VF was: spr⌼≋ */())) {
                     String s5 = sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0011-5$fqf7q1fl(?a%/:  ((a;(8)l\u0014\u001e\b");
                     Object[] aobject = new Object[1];
                     boolean flag = true;
                     aobject[0] = spripiax__local181_24.spr_u233C__u224B_/* $VF was: spr⌼≋ */();
                     String s3 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s5, aobject);
                     throw new sprpsia(s3);
                  }

                  spripiax__local181_24 = spripiax__local181_24;
               }

               sprtuia sprtuia;
               if (spripiax__local181_24.spr_u2580__u250A_/* $VF was: spr▀┊ */().length() == 0) {
                  spripiax__local181_24.spr_u2030__u215D_/* $VF was: spr‰⅝ */(sprspga.spr_u250E__u215D_/* $VF was: spr┎⅝ */());
                  sprtuia = this;
                  spripiax__local181_24.spr_u25D1__u2326__uFEFF__u2014_/* $VF was: spr◑⌦﻿— */(false);
               } else {
                  if (spripiax__local181_24.spr_u254B__u2326__uFEFF__u2014_/* $VF was: spr╋⌦﻿— */() && !spr_u2594__u2327__uFEFF__u2014_/* $VF was: spr▔⌧﻿— */(sprspga, spripiax__local181_24.spr_u2580__u250A_/* $VF was: spr▀┊ */())) {
                     String[] astring1 = new String[2];
                     boolean flag2 = true;
                     astring1[0] = sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("n5Q:K2C{D4H0N>\u0007?H6F2Ia\u0007");
                     astring1[1] = spripiax__local181_24.spr_u2580__u250A_/* $VF was: spr▀┊ */();
                     throw new sprpsia(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1));
                  }

                  sprtuia = this;
               }

               sprtuia.spr_u2550__u2328__uFEFF__u2014_/* $VF was: spr═⌨﻿— */(spripiax__local181_24);
            } catch (sprcqq sprcqq) {
               String s4 = sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f.9-(a\".8a< >2)a/.#*%$?a*.>ak:|<ko");
               Object[] aobject1 = new Object[1];
               boolean flag1 = true;
               aobject1[0] = sprspga;
               String s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s4, aobject1);
               throw new sprpsia(s2, sprcqq);
            }
         }
      }
   }

   public static boolean spr_u2540__u2327__uFEFF__u2014_/* $VF was: spr╀⌧﻿— */(String s, String s1) {
      if (s.length() == 0) {
         return false;
      }

      String s2 = s.charAt(0) == '.' ? sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, 1) : s;
      return sprraia.spr_u2339__u222B__uFEFF__u2014_/* $VF was: spr⌹∫﻿— */(s1, s2, (short)3) == 0;
   }

   public void spr_u258F__u2327__uFEFF__u2014_/* $VF was: spr▏⌧﻿— */(int i) {
      if (i == Integer.MAX_VALUE || i > 0 && i <= this.spr_u2031_) {
         this.spr_u2018_ = i;
      } else {
         throw new sprawja("value");
      }
   }

   public sprmtia spr_u2504__u2327__uFEFF__u2014_/* $VF was: spr┄⌧﻿— */(sprspga sprspga) {
      if (sprspga == null) {
         throw new sprkyja("uri");
      }

      this.spr_u252C__u2327__uFEFF__u2014_/* $VF was: spr┬⌧﻿— */();
      sprmtia sprmtia = new sprmtia();
      if (this.spr_u203C_ == null) {
         return sprmtia;
      }

      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u203C_.iterator();

      while (iterator1.hasNext()) {
         spripia spripiax;
         spripia spripiax__local261_18 = spripiax = (spripia)iterator.next();
         String s = spripiax__local261_18.spr_u2580__u250A_/* $VF was: spr▀┊ */();
         if (spripiax__local261_18.spr_u201D_/* $VF was: spr” */() == 1) {
            if (!spr_u2540__u2327__uFEFF__u2014_/* $VF was: spr╀⌧﻿— */(s, sprspga.spr_u250E__u215D_/* $VF was: spr┎⅝ */())) {
               iterator1 = iterator;
               continue;
            }
         } else if (!spr_u2580__u2328__uFEFF__u2014_/* $VF was: spr▀⌨﻿— */(s, sprspga.spr_u250E__u215D_/* $VF was: spr┎⅝ */(), !spripiax__local261_18.spr_u254B__u2326__uFEFF__u2014_/* $VF was: spr╋⌦﻿— */())) {
            iterator1 = iterator;
            continue;
         }

         if (spripiax__local261_18.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */().length() > 0
            && spripiax__local261_18.spr_u06E9__u2326__uFEFF__u2014_/* $VF was: spr۩⌦﻿— */() != null
            && sprspga.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */() != -1
            && sprvvja.spr_u2551__u2449__uFEFF__u2014_/* $VF was: spr║⑉﻿— */(
                  sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(spripiax__local261_18.spr_u06E9__u2326__uFEFF__u2014_/* $VF was: spr۩⌦﻿— */()), sprspga.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */()
               )
               == -1) {
            iterator1 = iterator;
         } else {
            String s1 = spripiax__local261_18.spr_u233C__u224B_/* $VF was: spr⌼≋ */();
            String s2 = sprspga.spr_u203B__u2512_/* $VF was: spr※┒ */();
            if (!"".equals(s1) && !"/".equals(s1) && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s2, s1)) {
               if (!sprraia.spr_u2521__u21C6__uFEFF__u2014_/* $VF was: spr┡⇆﻿— */(s2, s1)) {
                  iterator1 = iterator;
                  continue;
               }

               if (s1.charAt(s1.length() - 1) != '/' && s2.length() > s1.length() && s2.charAt(s1.length()) != '/') {
                  iterator1 = iterator;
                  continue;
               }
            }

            if (spripiax__local261_18.spr_u252A__u2247__uFEFF__u2014_/* $VF was: spr┪≇﻿— */() && !"https".equals(sprspga.spr_u222C__u2533_/* $VF was: spr∬┳ */())) {
               iterator1 = iterator;
            } else {
               sprmtia.spr_u00A7__u2327__uFEFF__u2014_/* $VF was: spr§⌧﻿— */(spripiax__local261_18);
               iterator1 = iterator;
            }
         }
      }

      sprmtia.spr_u2500__u222B_/* $VF was: spr─∫ */();
      return sprmtia;
   }

   public void spr_u2447__u2327__uFEFF__u2014_/* $VF was: spr⑇⌧﻿— */(sprspga sprspga, sprmtia sprmtia) {
      if (sprspga == null) {
         throw new sprkyja("uri");
      }

      if (sprmtia == null) {
         throw new sprkyja(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"#.'()2"));
      }

      Iterator iterator = sprmtia.iterator();

      while (iterator.hasNext()) {
         spripia spripia;
         if (!(spripia = (spripia)iterator.next()).spr_u2593__u2326__uFEFF__u2014_/* $VF was: spr▓⌦﻿— */()) {
            this.spr_u253C__u2327__uFEFF__u2014_/* $VF was: spr┼⌧﻿— */(sprspga, spripia);
            this.spr_u2550__u2328__uFEFF__u2014_/* $VF was: spr═⌨﻿— */(spripia);
         }
      }
   }

   public static boolean spr_u2580__u2328__uFEFF__u2014_/* $VF was: spr▀⌨﻿— */(String s, String s1, boolean i) {
      if (s.length() == 0) {
         return false;
      }

      String s2 = s.charAt(0) == '.' ? sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, 1) : s;
      if (i) {
         return sprraia.spr_u2339__u222B__uFEFF__u2014_/* $VF was: spr⌹∫﻿— */(s1, s2, (short)3) == 0;
      }

      if (!sprraia.spr_u25A8__u21C6__uFEFF__u2014_/* $VF was: spr▨⇆﻿— */(s1, s2, (short)3)) {
         return false;
      }

      int j;
      return (j = s1.length() - s2.length() - 1) < 0 ? true : s1.charAt(j) == '.';
   }

   static {
      String[] astring = new String[8];
      boolean flag = true;
      astring[0] = "path";
      astring[1] = sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003+F/O");
      astring[2] = "domain";
      astring[3] = sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("e(.! %/");
      astring[4] = sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("B#W2U>T");
      astring[5] = sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("h$41%3)2");
      astring[6] = sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("3S/W4I7^");
      astring[7] = sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("?$/4>$");
      spr_u2026_ = new sprusca(astring);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_;
   }

   public String spr_u2156__u2327__uFEFF__u2014_/* $VF was: spr⅖⌧﻿— */(sprspga sprspga) {
      if (sprspga == null) {
         throw new sprkyja("uri");
      }

      sprmtia sprmtia;
      if ((sprmtia = this.spr_u2504__u2327__uFEFF__u2014_/* $VF was: spr┄⌧﻿— */(sprspga)).size() == 0) {
         return "";
      }

      sprghha sprghha = new sprghha();
      Iterator iterator;
      Iterator iterator1 = iterator = sprmtia.iterator();

      while (iterator1.hasNext()) {
         spripia spripia = (spripia)iterator.next();
         iterator1 = iterator;
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(spripia.spr_u00A9__u232B__uFEFF__u2014_/* $VF was: spr©⌫﻿— */(sprspga));
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0007"));
      }

      if (sprghha.spr_u2031__u2013_/* $VF was: spr‱– */() > 0) {
         sprghha.spr_u215B__u2505_/* $VF was: spr⅛┅ */(sprghha.spr_u2031__u2013_/* $VF was: spr‱– */() - 2);
      }

      return sprghha.toString();
   }

   public void spr_u2556__u2328__uFEFF__u2014_/* $VF was: spr╖⌨﻿— */(sprmtia sprmtia) {
      if (sprmtia == null) {
         throw new sprkyja(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"#.'()2"));
      }

      Iterator iterator;
      Iterator iterator1 = iterator = sprmtia.iterator();

      while (iterator1.hasNext()) {
         spripia spripia = (spripia)iterator.next();
         iterator1 = iterator;
         this.spr_u00A7__u2327__uFEFF__u2014_/* $VF was: spr§⌧﻿— */(spripia);
      }
   }

   public sprtuia(int i, int j, int k) {
      this(i);
      if (j == Integer.MAX_VALUE || j > 0 && j <= i) {
         if (k <= 0) {
            throw new sprquha(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f928a.$l&>$-5)3l5$ \"a6$>."), sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("j:_\u0018H4L2B\bN!B"));
         }

         this.spr_u2018_ = j;
         this.spr_u2020_ = k;
      } else {
         String s1 = sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("W>U\u001fH6F2I\u0018F+F8N/^");
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c$>\u0005#,-(\"\u0002-1-\"%55a!4?5l#)a");
         astring[1] = sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("@)B:S>U{S3F5\u0007 \u0017&\u0007:I?\u00077B(T{S3F5\u0007 \u0016&\t");
         String s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         Object[] aobject = new Object[2];
         boolean flag1 = true;
         aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(0);
         aobject[1] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(i);
         throw new sprawja(s1, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public int spr_u258A__u2328__uFEFF__u2014_/* $VF was: spr▊⌨﻿— */() {
      return this.spr_u2020_;
   }

   public static boolean spr_u2584__u2328__uFEFF__u2014_/* $VF was: spr▄⌨﻿— */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         return true;
      }

      Object object = null;
      sprdyia[] asprdyia1 = new sprdyia[1];
      boolean flag1 = true;
      asprdyia1[0] = (sprdyia)object;
      sprdyia[] asprdyia = asprdyia1;
      boolean flag = sprdyia.spr_u25D0__u2247__uFEFF__u2014_/* $VF was: spr◐≇﻿— */(s, asprdyia);
      object = asprdyia[0];
      if (flag) {
         return s.charAt(0) != '.';
      }

      if (s.charAt(0) == '.') {
         s = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, 1);
      }

      return sprraia.spr_uFE34__u222B__uFEFF__u2014_/* $VF was: spr︴∫﻿— */(s, sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("-#\"--$.?5"), (short)3)
         ? true
         : sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s, '.')).spr_u2031__u2013_/* $VF was: spr‱– */() >= 2;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_ == null ? 0 : this.spr_u203C_.size();
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i >= 0 && (i >= this.spr_u2018_ || this.spr_u2018_ == Integer.MAX_VALUE)) {
         this.spr_u2031_ = i;
      } else {
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("d:W:D2S\"\u00076R(S{E>\u0007<U>F/B)\u0007");
         astring[1] = sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("5$ \"a7q1a-/(a $?2l5$ \"a7p1o");
         String s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         Object[] aobject = new Object[2];
         boolean flag1 = true;
         aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(0);
         aobject[1] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_);
         throw new sprawja("value", sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public void spr_u253D__u2328__uFEFF__u2014_/* $VF was: spr┽⌨﻿— */(sprspga sprspga, spripia spripia) {
      if (sprspga == null) {
         throw new sprkyja("uri");
      }

      if (spripia == null) {
         throw new sprkyja(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("8H4L2B"));
      }

      if (!spripia.spr_u2593__u2326__uFEFF__u2014_/* $VF was: spr▓⌦﻿— */()) {
         this.spr_u253C__u2327__uFEFF__u2014_/* $VF was: spr┼⌧﻿— */(sprspga, spripia);
         this.spr_u2550__u2328__uFEFF__u2014_/* $VF was: spr═⌨﻿— */(spripia);
      }
   }

   private void spr_u2550__u2328__uFEFF__u2014_(spripia arg0) {
      if (arg0.spr_u2580__u250A_().length() == 0) {
         throw new sprquha(sprehga.spr_u2156__u201C_("\u0018H4L2B{C4J:N5\u00075H/\u0007(B/\t"), sprfib.spr_u2156__u201C_("\"#.'()o\b.! %/"));
      } else if (arg0.spr_u2540_().length() > this.spr_u2020_) {
         throw new sprpsia(sprehga.spr_u2156__u201C_("Q:K.B{N(\u00077F)@>U{S3F5\u0007\u0016F#d4H0N>t2]>\t"));
      } else if (arg0.spr_u201D_() == 1 && arg0.spr_u2580__u250A_().charAt(0) != '.') {
         String[] var3 = new String[2];
         boolean var4 = true;
         var3[0] = sprfib.spr_u2156__u201C_("\b\"7--%%l\"#.'()a(.! %/va");
         var3[1] = arg0.spr_u2580__u250A_();
         throw new sprpsia(sprraia.spr_u2553__u222B__uFEFF__u2014_(var3));
      } else if (arg0.spr_u254B__u2326__uFEFF__u2014_() && !spr_u2584__u2328__uFEFF__u2014_(arg0.spr_u2580__u250A_())) {
         String[] var10002 = new String[2];
         boolean var10004 = true;
         var10002[0] = sprehga.spr_u2156__u201C_("n5Q:K2C{D4H0N>\u0007?H6F2Ia\u0007");
         var10002[1] = arg0.spr_u2580__u250A_();
         throw new sprpsia(sprraia.spr_u2553__u222B__uFEFF__u2014_(var10002));
      } else {
         if (this.spr_u203C_ == null) {
            this.spr_u203C_ = new sprmtia();
         }

         if (this.spr_u203C_.size() >= this.spr_u2031_) {
            this.spr_u25A8__u2327__uFEFF__u2014_((String)null);
         }

         if (this.spr_u203C_.size() >= this.spr_u2018_ && this.spr_u2579__u2328__uFEFF__u2014_(arg0.spr_u2580__u250A_()) >= this.spr_u2018_) {
            this.spr_u25A8__u2327__uFEFF__u2014_(arg0.spr_u2580__u250A_());
         }

         spripia var2 = new spripia(arg0.spr_u232D__uFEFF__u2014_(), arg0.spr_u2540_());
         var2.spr_u2515__u2553_(arg0.spr_u233C__u224B_());
         var2.spr_u2030__u215D_(arg0.spr_u2580__u250A_());
         var2.spr_u25D1__u2326__uFEFF__u2014_(arg0.spr_u254B__u2326__uFEFF__u2014_());
         var2.spr_u2554__u21C7_(arg0.spr_u201D_());
         var2.spr_u251B__u2326__uFEFF__u2014_(arg0.spr_u25A7__u2326__uFEFF__u2014_().spr_u215C__u2530_());
         var2.spr_u2512__u2326__uFEFF__u2014_(arg0.spr_u201D__u2326__uFEFF__u2014_());
         var2.spr_u2328__u2503_(arg0.spr_u2120__u2500_());
         var2.spr_u2543__u2326__uFEFF__u2014_(arg0.spr_u258D__u2326__uFEFF__u2014_());
         var2.spr_u233E__u2326__uFEFF__u2014_(arg0.spr_u2447__u232B__uFEFF__u2014_());
         var2.spr_u25A4__u2326__uFEFF__u2014_(arg0.spr_u252A__u2247__uFEFF__u2014_());
         this.spr_u203C_.spr_u00A7__u2327__uFEFF__u2014_(var2);
         this.spr_u252C__u2327__uFEFF__u2014_();
      }
   }

   private void spr_u252C__u2327__uFEFF__u2014_() {
      if (this.spr_u203C_ != null) {
         int var1;
         for(int var10000 = var1 = this.spr_u203C_.size() - 1; var10000 >= 0; var10000 = var1) {
            if (this.spr_u203C_.spr_u232C__u00A9_(var1).spr_u2593__u2326__uFEFF__u2014_()) {
               this.spr_u203C_.spr_u232D__u2506_().spr_u233B__u00A9_(var1);
            }

            --var1;
         }

      }
   }

   private void spr_u253C__u2327__uFEFF__u2014_(sprspga arg0, spripia arg1) {
      if (sprraia.spr_u2551__u2540_(arg1.spr_u232D__uFEFF__u2014_())) {
         throw new sprpsia(sprfib.spr_u2156__u201C_("\u0005/:  ((a/.#*%$va\" !$"));
      } else if (arg1.spr_u2540_() == null) {
         throw new sprpsia(sprehga.spr_u2156__u201C_("n5Q:K2C{D4H0N>\u001d{Q:K.B"));
      } else {
         spripia var10000;
         label48: {
            if (arg0 != null) {
               if (arg1.spr_u2580__u250A_().length() == 0) {
                  var10000 = arg1;
                  arg1.spr_u2030__u215D_(arg0.spr_u250E__u215D_());
                  arg1.spr_u25D1__u2326__uFEFF__u2014_(false);
                  break label48;
               }

               if (arg1.spr_u254B__u2326__uFEFF__u2014_() && !spr_u2594__u2327__uFEFF__u2014_(arg0, arg1.spr_u2580__u250A_())) {
                  String[] var10002 = new String[2];
                  boolean var10004 = true;
                  var10002[0] = sprfib.spr_u2156__u201C_("\b\"7--%%l\"#.'()a(.! %/va");
                  var10002[1] = arg1.spr_u2580__u250A_();
                  throw new sprpsia(sprraia.spr_u2553__u222B__uFEFF__u2014_(var10002));
               }
            }

            var10000 = arg1;
         }

         label42: {
            if (var10000.spr_u201D_() == 0 && sprraia.spr_u2551__u2540_(arg1.spr_u233C__u224B_())) {
               if (arg0 != null) {
                  var10000 = arg1;
                  arg1.spr_u2515__u2553_(arg0.spr_u203B__u2512_());
                  break label42;
               }

               arg1.spr_u2515__u2553_("/");
            }

            var10000 = arg1;
         }

         if (var10000.spr_u201D_() == 1 && arg1.spr_u253E__u2023__uFEFF__u2014_().length() == 0 && arg0 != null && !arg0.spr_u25A9__u2023__uFEFF__u2014_()) {
            int[] var10001 = new int[1];
            boolean var10003 = true;
            var10001[0] = arg0.spr_u253E__u2023__uFEFF__u2014_();
            arg1.spr_u00A7__u2326__uFEFF__u2014_(var10001);
         }

      }
   }

   private void spr_u25A8__u2327__uFEFF__u2014_(String arg0) {
      int var2 = 0;
      sprgtja var3 = sprgtja.spr_u250C_.spr_u215C__u2530_();

      int var4;
      for(int var10000 = var4 = 0; var10000 < this.spr_u203C_.size(); var10000 = var4) {
         spripia var5;
         if (sprgtja.spr_u2533__u2440__uFEFF__u2014_((var5 = this.spr_u203C_.spr_u232C__u00A9_(var4)).spr_u232D__u2501_(), var3) && (arg0 == null || sprraia.spr_u25A5__u21C6__uFEFF__u2014_(arg0, var5.spr_u2580__u250A_()))) {
            var5.spr_u232D__u2501_().spr_u2328__u2440__uFEFF__u2014_(var3);
            var2 = var4;
         }

         ++var4;
      }

      this.spr_u203C_.spr_u232D__u2506_().spr_u233B__u00A9_(var2);
   }

   private int spr_u2579__u2328__uFEFF__u2014_(java.lang.String arg0) {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprmtia recoveredValue1 = ((com.spire.presentation.packages.sprtuia)(this)).spr_u203C_;
      java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue0);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return (int)(recoveredValue4);
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.spripia recoveredValue8 = (com.spire.presentation.packages.spripia)(recoveredValue7);
            com.spire.presentation.packages.spripia recoveredValue9 = recoveredValue8;
            java.lang.String recoveredValue10 = ((com.spire.presentation.packages.spripia)(recoveredValue9)).spr_u2580__u250A_();
            boolean recoveredValue11 = com.spire.presentation.packages.sprtuia.spr_u2580__u2328__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue10), (boolean)(((1 & 1) != 0)));
            if ((recoveredValue11 ? 1 : 0) == 0) {
               int recoveredValue12 = (int)(recoveredValue4);
               recoveredValue4 = recoveredValue12;
               continue looprecoveredValue5;
            } else {
               int recoveredValue13 = recoveredValue4 + (1);
               int recoveredValue14 = (int)(recoveredValue13);
               recoveredValue4 = recoveredValue14;
               continue looprecoveredValue5;
            }
         }
      }
   }
}
