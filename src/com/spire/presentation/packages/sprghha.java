package com.spire.presentation.packages;

import java.util.Arrays;

@sprrsa
public final class sprghha {
   private int spr_u2020_;
   private char[] spr_u2026_;
   private int spr_u203C_;
   private static final int spr_u201D_ = 16;
   private String spr_u2031_;

   public String spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(int i, int j) {
      if (i >= 0 && j >= 0 && i <= this.spr_u2020_ - j) {
         String s = this.toString();
         return i == 0 && j == this.spr_u2020_ ? s : sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i, j);
      } else {
         throw new sprawja();
      }
   }

   public sprghha spr_u2026__u21C7__uFEFF__u2014_/* $VF was: spr…⇇﻿— */(int i, boolean j) {
      return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, Boolean.toString((boolean)j));
   }

   public boolean spr_u2326__u21C6__uFEFF__u2014_/* $VF was: spr⌦⇆﻿— */(sprghha sprghha) {
      return sprghha == null
         ? false
         : this.spr_u2020_ == sprghha.spr_u2031__u2013_/* $VF was: spr‱– */() && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.toString(), sprghha.toString());
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object != null && this.getClass() == object.getClass()) {
         sprghha sprghha = (sprghha)object;
         return this.spr_u2326__u21C6__uFEFF__u2014_/* $VF was: spr⌦⇆﻿— */(sprghha);
      } else {
         return false;
      }
   }

   public sprghha spr_u2505__u21C7__uFEFF__u2014_/* $VF was: spr┅⇇﻿— */(byte i) {
      return this.spr_u253F__u2523_/* $VF was: spr┿┣ */(Byte.toString((byte)i));
   }

   public sprghha spr_u00AC__u21C7__uFEFF__u2014_/* $VF was: spr¬⇇﻿— */(String s, int i, int j) {
      if (s == null) {
         if (i != 0 && j != 0) {
            throw new sprkyja("value");
         } else {
            return this;
         }
      } else if (j >= 0 && i >= 0 && i <= s.length() - j) {
         int k = this.spr_u2020_ + j;
         if (this.spr_u2031_ != null || this.spr_u2026_.length < k) {
            this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(k);
         }

         this.spr_u2542__u21C7__uFEFF__u2014_/* $VF was: spr╂⇇﻿— */(this.spr_u2020_, s, i, j);
         this.spr_u2020_ = k;
         return this;
      } else {
         throw new sprawja();
      }
   }

   public static StringBuilder spr_uFE34__u21C7__uFEFF__u2014_/* $VF was: spr︴⇇﻿— */(StringBuilder stringbuilder, int i, char j, int k) {
      if (k == 0) {
         return stringbuilder;
      }

      if (k < 0) {
         throw new IllegalArgumentException(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("cyayphRsdre<xo1rt{phxjt="));
      }

      char[] achar1 = new char[k];
      boolean flag = true;
      char[] achar = achar1;

      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         achar[l++] = (char)j;
      }

      return stringbuilder.insert(i, achar);
   }

   public sprghha spr_u257E__u21C7__uFEFF__u2014_/* $VF was: spr╾⇇﻿— */(boolean i) {
      return this.spr_u253F__u2523_/* $VF was: spr┿┣ */(Boolean.toString((boolean)i));
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i < this.spr_u2020_) {
         throw new sprquha(
            spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1\u001c\u0002\u001c\u0011\u0014\u0006\u0004R\u0010\u0007\u000e\u0006]\u0010\u0018R\u0011\u0013\u000f\u0015\u0018\u0000]\u0006\u0015\u0013\u0013R\u0011\u0017\u0013\u0015\t\u001a"
            )
         );
      }

      if (i > this.spr_u203C_) {
         throw new sprawja("value", sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Oysdpu<sy1ptob<etpr1sc<tmd}}<es1QpdR}a}ruee"));
      }

      this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(i);
   }

   public sprghha(int i) {
      this(sprraia.spr_u201D_, 0, 0, i);
   }

   public sprghha spr_u252E__u2522_/* $VF was: spr┮┢ */(int i, byte j) {
      return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, Byte.toString((byte)j));
   }

   public sprghha spr_u253C__u2529_/* $VF was: spr┼┩ */(int i, double d0) {
      return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, Double.toString(d0));
   }

   public sprghha(String s, int i) {
      this(s == null ? "" : s, 0, s == null ? 0 : s.length(), i);
   }

   public sprghha(int i, int j) {
      this(sprraia.spr_u201D_, 0, 0, i, j);
   }

   public sprghha spr_u2555__u21C7__uFEFF__u2014_/* $VF was: spr╕⇇﻿— */(int i, String s, int j) {
      if (j < 0) {
         throw new sprawja();
      }

      int k;
      if (s != null && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, sprraia.spr_u201D_)) {
         for (int l = k = 0; l < j; l = k) {
            k++;
            this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, s);
         }
      }

      return this;
   }

   public void spr_u258F__u2529_/* $VF was: spr▏┩ */(int i, char[] achar, int j, int k) {
      if (achar == null) {
         throw new sprkyja("destination");
      }

      if (this.spr_u2031__u2013_/* $VF was: spr‱– */() - k >= i && achar.length - k >= j && i >= 0 && j >= 0 && k >= 0) {
         int l;
         for (int i1 = l = 0; i1 < k; i1 = l) {
            int j1 = j + l;
            char c0 = this.spr_u2026_[i + l];
            l++;
            achar[j1] = c0;
         }
      } else {
         throw new sprawja();
      }
   }

   public sprghha() {
      this(null);
   }

   public sprghha spr_u253F__u2523_/* $VF was: spr┿┣ */(String s) {
      if (s == null) {
         return this;
      }

      if (this.spr_u2020_ == 0 && s.length() < this.spr_u203C_ && s.length() > this.spr_u2026_.length) {
         this.spr_u2020_ = s.length();
         this.spr_u2026_ = s.toCharArray();
         this.spr_u2031_ = s;
         return this;
      }

      int i = this.spr_u2020_ + s.length();
      if (this.spr_u2031_ != null || this.spr_u2026_.length < i) {
         this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(i);
      }

      this.spr_u2542__u21C7__uFEFF__u2014_/* $VF was: spr╂⇇﻿— */(this.spr_u2020_, s, 0, s.length());
      this.spr_u2020_ = i;
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 1;
      int l1 = 5 << 4 ^ (3 ^ 5) << 1;
      int i2 = 4 << 3 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprghha spr_u25D1__u2522_/* $VF was: spr◑┢ */(int i, float f) {
      return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, sprpaia.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(f));
   }

   public sprghha(String s, int i, int j, int k) {
      this(s, i, j, k, Integer.MAX_VALUE);
   }

   public sprghha spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(String s, Object... aobject) {
      return this.spr_u250F__u21C7__uFEFF__u2014_/* $VF was: spr┏⇇﻿— */((sprcta)null, s, aobject);
   }

   public void spr_u215B__u2505_/* $VF was: spr⅛┅ */(int i) {
      if (i < 0 || i > this.spr_u203C_) {
         throw new sprawja();
      }

      if (i != this.spr_u2020_) {
         if (i < this.spr_u2020_) {
            this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(i);
            this.spr_u2020_ = i;
         } else {
            this.spr_u2120__u2523_/* $VF was: spr℠┣ */('\u0000', i - this.spr_u2020_);
         }
      }
   }

   public static StringBuilder spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(StringBuilder stringbuilder, String s) {
      stringbuilder.append(s);
      return stringbuilder.append("\r\n");
   }

   public int spr_u222E__u21C7__uFEFF__u2014_/* $VF was: spr∮⇇﻿— */() {
      return this.spr_u203C_;
   }

   public static sprghha spr_u222F__u21C6__uFEFF__u2014_/* $VF was: spr∯⇆﻿— */(sprghha sprghha, sprcta sprcta, String s, Object... aobject) {
      if (sprghha == null) {
         throw new sprdmia();
      } else if (sprcta == sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) {
         return sprghha.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      } else {
         throw new sprrdia();
      }
   }

   public sprghha spr_u215C__u21C7__uFEFF__u2014_/* $VF was: spr⅜⇇﻿— */(int i, sprxrja sprxrja) {
      return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, sprxrja.toString());
   }

   public sprghha spr_u2444__u21C7__uFEFF__u2014_/* $VF was: spr⑄⇇﻿— */(char i, char j) {
      return this.spr_u2023__u21C7__uFEFF__u2014_/* $VF was: spr‣⇇﻿— */((char)i, (char)j, 0, this.spr_u2020_);
   }

   public static StringBuilder spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(StringBuilder stringbuilder, String s) {
      if (s != null) {
         stringbuilder.append(s);
      }

      return stringbuilder;
   }

   public static StringBuilder spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(StringBuilder stringbuilder, String s, Object... aobject) {
      if (s != null && aobject != null) {
         char[] achar = s.toCharArray();
         int i = 0;
         int j = achar.length;
         char c0 = '\u0000';

         while (true) {
            int k = i;
            int l = i;
            int l1 = i;

            while (true) {
               label244:
               if (l1 < j) {
                  c0 = achar[i++];
                  char c1;
                  if (c0 == '}') {
                     if (i >= j || achar[i] != '}') {
                        throw new IllegalArgumentException(
                           new StringBuilder()
                              .insert(0, sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u007fjppxx1Z~n|}e<Bhcu\u007f{1}e<asbueu~r+<"))
                              .append(i)
                              .toString()
                        );
                     }

                     c1 = c0;
                     i++;
                  } else {
                     c1 = c0;
                  }

                  char[] achar1;
                  if (c1 == '{') {
                     if (i >= j || achar[i] != '{') {
                        i--;
                        l1 = l;
                        break label244;
                     }

                     achar1 = achar;
                     i++;
                  } else {
                     achar1 = achar;
                  }

                  achar1[l++] = c0;
                  l1 = i;
                  continue;
               } else {
                  l1 = l;
               }

               if (l1 > k) {
                  stringbuilder.append(achar, k, l - k);
               }

               if (i == j) {
                  return stringbuilder;
               }

               i++;
               if (i != j && (c0 = achar[i]) >= '0' && c0 <= '9') {
                  int i1 = 0;

                  do {
                     l1 = i1 * 10 + c0;
                     i++;
                     i1 = l1 - 48;
                     if (i == j) {
                        throw new IllegalArgumentException(
                           new StringBuilder()
                              .insert(0, sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u007fjppxx1Z~n|}e<Bhcu\u007f{1}e<asbueu~r+<"))
                              .append(i)
                              .toString()
                        );
                     }
                  } while ((c0 = achar[i]) >= '0' && c0 <= '9' && i1 < 1000000);

                  if (i1 >= aobject.length) {
                     throw new IllegalArgumentException(
                        new StringBuilder()
                           .insert(
                              0,
                              spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                 ";\u0013\u0004\u001c\u001e\u0014\u0016]4\u0012\u0000\u0010\u0013\tR.\u0006\u000f\u001b\u0013\u0015]\u0013\tR\r\u001d\u000e\u001b\t\u001b\u0012\u001cGR"
                              )
                           )
                           .append(i)
                           .toString()
                     );
                  }

                  l1 = i;

                  while (l1 < j && (c0 = achar[i]) == ' ') {
                     l1 = ++i;
                  }

                  boolean flag = false;
                  int j1 = 0;
                  if (c0 == ',') {
                     l1 = ++i;

                     while (l1 < j && achar[i] == ' ') {
                        l1 = ++i;
                     }

                     if (i == j) {
                        throw new IllegalArgumentException(
                           new StringBuilder()
                              .insert(0, sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u007fjppxx1Z~n|}e<Bhcu\u007f{1}e<asbueu~r+<"))
                              .append(i)
                              .toString()
                        );
                     }

                     if ((c0 = achar[i]) == '-') {
                        i++;
                        flag = true;
                        if (i == j) {
                           throw new IllegalArgumentException(
                              new StringBuilder()
                                 .insert(
                                    0,
                                    spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                       ";\u0013\u0004\u001c\u001e\u0014\u0016]4\u0012\u0000\u0010\u0013\tR.\u0006\u000f\u001b\u0013\u0015]\u0013\tR\r\u001d\u000e\u001b\t\u001b\u0012\u001cGR"
                                    )
                                 )
                                 .append(i)
                                 .toString()
                           );
                        }

                        c0 = achar[i];
                     }

                     if (c0 < '0' || c0 > '9') {
                        throw new IllegalArgumentException(
                           new StringBuilder()
                              .insert(0, sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u007fjppxx1Z~n|}e<Bhcu\u007f{1}e<asbueu~r+<"))
                              .append(i)
                              .toString()
                        );
                     }

                     do {
                        l1 = j1 * 10 + c0;
                        i++;
                        j1 = l1 - 48;
                        if (i == j) {
                           throw new IllegalArgumentException(
                              new StringBuilder()
                                 .insert(
                                    0,
                                    spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                       ";\u0013\u0004\u001c\u001e\u0014\u0016]4\u0012\u0000\u0010\u0013\tR.\u0006\u000f\u001b\u0013\u0015]\u0013\tR\r\u001d\u000e\u001b\t\u001b\u0012\u001cGR"
                                    )
                                 )
                                 .append(i)
                                 .toString()
                           );
                        }
                     } while ((c0 = achar[i]) >= '0' && c0 <= '9' && j1 < 1000000);
                  }

                  l1 = i;

                  while (l1 < j && (c0 = achar[i]) == ' ') {
                     l1 = ++i;
                  }

                  Object object = aobject[i1];
                  String s1 = null;
                  if (c0 == ':') {
                     k = ++i;
                     l = i;
                     l1 = i;

                     while (true) {
                        if (l1 == j) {
                           throw new IllegalArgumentException(
                              new StringBuilder()
                                 .insert(0, sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u007fjppxx1Z~n|}e<Bhcu\u007f{1}e<asbueu~r+<"))
                                 .append(i)
                                 .toString()
                           );
                        }

                        c0 = achar[i++];
                        char[] achar2;
                        if (c0 == '{') {
                           if (i >= j || achar[i] != '{') {
                              throw new IllegalArgumentException(
                                 new StringBuilder()
                                    .insert(
                                       0,
                                       spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                          ";\u0013\u0004\u001c\u001e\u0014\u0016]4\u0012\u0000\u0010\u0013\tR.\u0006\u000f\u001b\u0013\u0015]\u0013\tR\r\u001d\u000e\u001b\t\u001b\u0012\u001cGR"
                                       )
                                    )
                                    .append(i)
                                    .toString()
                              );
                           }

                           achar2 = achar;
                           i++;
                        } else if (c0 == '}') {
                           if (i >= j || achar[i] != '}') {
                              i--;
                              if (l > k) {
                                 s1 = new String(achar, k, l - k);
                              }
                              break;
                           }

                           achar2 = achar;
                           i++;
                        } else {
                           achar2 = achar;
                        }

                        achar2[l++] = c0;
                        l1 = i;
                     }
                  }

                  if (c0 != '}') {
                     throw new IllegalArgumentException(
                        new StringBuilder().insert(0, sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u007fjppxx1Z~n|}e<Bhcu\u007f{1}e<asbueu~r+<")).append(i).toString()
                     );
                  }

                  i++;
                  String s2 = null;
                  if ((
                        object == null
                           ? (s2 = "")
                           : (
                              object instanceof String
                                 ? (s2 = object.toString())
                                 : (
                                    object instanceof Number
                                       ? (s2 = sprxwda.spr_u258E__u215E_/* $VF was: spr▎⅞ */(object, s1, null))
                                       : (
                                          object instanceof sprlzia
                                             ? (s2 = ((sprlzia)object).spr_u21C6__u2030_/* $VF was: spr⇆‰ */(s1))
                                             : (object instanceof sprgtja ? (s2 = ((sprgtja)object).spr_u21C6__u2030_/* $VF was: spr⇆‰ */(s1)) : (s2 = object.toString()))
                                       )
                                 )
                           )
                     )
                     == null) {
                     s2 = "";
                  }

                  int k1 = j1 - s2.length();
                  if (!flag && k1 > 0) {
                     spr_u203B__u21C6__uFEFF__u2014_/* $VF was: spr※⇆﻿— */(stringbuilder, ' ', k1);
                  }

                  stringbuilder.append(s2);
                  if (flag && k1 > 0) {
                     spr_u203B__u21C6__uFEFF__u2014_/* $VF was: spr※⇆﻿— */(stringbuilder, ' ', k1);
                  }
                  break;
               }

               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(
                        0,
                        spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           ";\u0013\u0004\u001c\u001e\u0014\u0016]4\u0012\u0000\u0010\u0013\tR.\u0006\u000f\u001b\u0013\u0015]\u0013\tR\r\u001d\u000e\u001b\t\u001b\u0012\u001cGR"
                        )
                     )
                     .append(i)
                     .toString()
               );
            }
         }
      } else {
         throw new IllegalArgumentException(s == null ? "format" : spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u0000\u001a\u0001"));
      }
   }

   public sprghha spr_u2020__u21C6__uFEFF__u2014_/* $VF was: spr†⇆﻿— */(int i, short j) {
      return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, Short.toString((short)j));
   }

   public sprghha spr_u250F__u21C7__uFEFF__u2014_/* $VF was: spr┏⇇﻿— */(sprcta sprcta, String s, Object... aobject) {
      sprraia.spr_u2534__u222B__uFEFF__u2014_/* $VF was: spr┴∫﻿— */(this, sprcta, s, aobject);
      return this;
   }

   public sprghha spr_u2103__u2506_/* $VF was: spr℃┆ */(int i, Object object) {
      return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, object.toString());
   }

   @sprqqa(spr_u25CD__u2019_ = "Chars")
   public char spr_u2326__u21C7__uFEFF__u2014_/* $VF was: spr⌦⇇﻿— */(int i) {
      if (i < this.spr_u2020_ && i >= 0) {
         return this.spr_u2026_[i];
      } else {
         throw new sprdeja();
      }
   }

   public sprghha spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(int i) {
      return this.spr_u253F__u2523_/* $VF was: spr┿┣ */(Integer.toString(i));
   }

   public sprghha spr_u2582__u2529_/* $VF was: spr▂┩ */(int i, int j) {
      return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, Integer.toString(j));
   }

   public sprghha spr_u2550__u21C7__uFEFF__u2014_/* $VF was: spr═⇇﻿— */(String s, String s1) {
      return this.spr_u2590__u21C7__uFEFF__u2014_/* $VF was: spr▐⇇﻿— */(s, s1, 0, this.spr_u2020_);
   }

   public sprghha spr_u254B__u21C7__uFEFF__u2014_/* $VF was: spr╋⇇﻿— */(char[] achar, int i, int j) {
      if (achar == null) {
         if (i == 0 && j == 0) {
            return this;
         } else {
            throw new sprkyja("value");
         }
      } else if (j >= 0 && i >= 0 && i <= achar.length - j) {
         int k;
         this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(k = this.spr_u2020_ + j);
         this.spr_u2580__u21C7__uFEFF__u2014_/* $VF was: spr▀⇇﻿— */(this.spr_u2020_, achar, i, j);
         this.spr_u2020_ = k;
         return this;
      } else {
         throw new sprawja();
      }
   }

   public static StringBuilder spr_u203B__u21C6__uFEFF__u2014_/* $VF was: spr※⇆﻿— */(StringBuilder stringbuilder, char i, int j) {
      if (j == 0) {
         return stringbuilder;
      }

      if (j < 0) {
         throw new IllegalArgumentException(
            spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000f\u0017\r\u0017\u001c\u0006>\u001d\b\u001c\tR\u0014\u0001]\u001c\u0018\u0015\u001c\u0006\u0014\u0004\u0018S"
            )
         );
      }

      char[] achar1 = new char[j];
      boolean flag = true;
      char[] achar = achar1;

      int k;
      for (int l = k = 0; l < j; l = k) {
         achar[k++] = (char)i;
      }

      return stringbuilder.append(achar);
   }

   public sprghha spr_u2023__u21C7__uFEFF__u2014_/* $VF was: spr‣⇇﻿— */(char i, char j, int k, int l) {
      if (k <= this.spr_u2020_ - l && k >= 0 && l >= 0) {
         if (this.spr_u2031_ != null) {
            this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(this.spr_u2026_.length);
         }

         int i1;
         for (int j1 = i1 = k; j1 < k + l; j1 = ++i1) {
            if (this.spr_u2026_[i1] == i) {
               this.spr_u25D1__u21C7__uFEFF__u2014_/* $VF was: spr◑⇇﻿— */(i1, (char)j);
            }
         }

         return this;
      } else {
         throw new sprawja();
      }
   }

   public sprghha spr_u2590__u21C7__uFEFF__u2014_/* $VF was: spr▐⇇﻿— */(String s, String s1, int i, int j) {
      if (s == null) {
         throw new sprkyja(
            spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "&\u0015\u0017]\u001d\u0011\u0016]\u0004\u001c\u001e\b\u0017]\u0011\u001c\u001c\u0013\u001d\tR\u001f\u0017]\u001c\b\u001e\u0011\\"
            )
         );
      }

      if (i < 0 || j < 0 || i > this.spr_u2020_ - j) {
         throw new sprawja();
      }

      if (s.length() == 0) {
         throw new sprquha(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ett<~pu<g}}it<r}\u007fr~h1~t<kycs1ptrvhy2"));
      }

      char[] achar1 = new char[j];
      int k = 1;
      char[] achar = achar1;
      System.arraycopy(this.spr_u2026_, i, achar, 0, j);
      String s2;
      String s3;
      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s3 = sprraia.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(s2 = new String(achar), s, s1), s2)) {
         return this;
      }

      this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(s3.length() + (this.spr_u2020_ - j));
      sprghha sprghha;
      if (s3.length() < j) {
         k = i + s3.length();
         sprghha = this;
         this.spr_u2580__u21C7__uFEFF__u2014_/* $VF was: spr▀⇇﻿— */(k, this.spr_u2026_, i + j, this.spr_u2020_ - i - j);
      } else {
         if (s3.length() > j) {
            this.spr_u2593__u21C7__uFEFF__u2014_/* $VF was: spr▓⇇﻿— */(i + s3.length(), this.spr_u2026_, i + j, this.spr_u2020_ - i - j);
         }

         sprghha = this;
      }

      sprghha.spr_u2542__u21C7__uFEFF__u2014_/* $VF was: spr╂⇇﻿— */(i, s3, 0, s3.length());
      this.spr_u2020_ = s3.length() + (this.spr_u2020_ - j);
      return this;
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2026_.length == 0 ? Math.min(this.spr_u203C_, 16) : this.spr_u2026_.length;
   }

   public sprghha spr_u2018__u21C7__uFEFF__u2014_/* $VF was: spr‘⇇﻿— */(double d0) {
      return this.spr_u253F__u2523_/* $VF was: spr┿┣ */(Double.toString(d0));
   }

   public static sprghha spr_u2591__u21C7__uFEFF__u2014_/* $VF was: spr░⇇﻿— */(sprghha sprghha, String s, Object... aobject) {
      if (sprghha == null) {
         throw new sprdmia();
      } else if (s != null && aobject != null) {
         return sprghha.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      } else {
         throw new sprkyja(s == null ? "format" : spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u0000\u001a\u0001"));
      }
   }

   public int spr_u2031__u2510_/* $VF was: spr‱┐ */(int i) {
      if (i < 0) {
         throw new sprawja(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("R}a}ruee1qdoe<sy1{cyphtn1hy}\u007f<!2"));
      }

      if (i <= this.spr_u2026_.length) {
         return this.spr_u2026_.length;
      }

      this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(i);
      return this.spr_u2026_.length;
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2020_;
   }

   @Override
   public String toString() {
      if (this.spr_u2020_ == 0) {
         return sprraia.spr_u201D_;
      }

      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u2026_.length == this.spr_u2020_ ? new String(this.spr_u2026_) : new String(this.spr_u2026_, 0, this.spr_u2020_);
      }

      return this.spr_u2031_;
   }

   public static StringBuilder spr_u201C__u21C6__uFEFF__u2014_/* $VF was: spr“⇆﻿— */(StringBuilder stringbuilder, Object object) {
      if (object != null) {
         stringbuilder.append(object);
      }

      return stringbuilder;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2020_;
      return 31 * i + (this.spr_u2026_ != null ? Arrays.hashCode(this.spr_u2026_) : 0);
   }

   public sprghha spr_u2532__u21C7__uFEFF__u2014_/* $VF was: spr┲⇇﻿— */(int i, int j) {
      if (i >= 0 && j >= 0 && i <= this.spr_u2020_ - j) {
         if (this.spr_u2031_ != null) {
            this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(this.spr_u2020_);
         }

         if (this.spr_u2020_ - (i + j) > 0) {
            this.spr_u2580__u21C7__uFEFF__u2014_/* $VF was: spr▀⇇﻿— */(i, this.spr_u2026_, i + j, this.spr_u2020_ - (i + j));
         }

         this.spr_u2020_ -= j;
         return this;
      } else {
         throw new sprawja();
      }
   }

   public sprghha spr_u2440__u21C6__uFEFF__u2014_/* $VF was: spr⑀⇆﻿— */(long i) {
      return this.spr_u253F__u2523_/* $VF was: spr┿┣ */(Long.toString(i));
   }

   public sprghha spr_u2328__u21C7__uFEFF__u2014_/* $VF was: spr⌨⇇﻿— */(char[] achar) {
      if (achar == null) {
         return this;
      }

      int i = this.spr_u2020_ + achar.length;
      if (this.spr_u2031_ != null || this.spr_u2026_.length < i) {
         this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(i);
      }

      this.spr_u2580__u21C7__uFEFF__u2014_/* $VF was: spr▀⇇﻿— */(this.spr_u2020_, achar, 0, achar.length);
      this.spr_u2020_ = i;
      return this;
   }

   public sprghha spr_u21C7__u21C6__uFEFF__u2014_/* $VF was: spr⇇⇆﻿— */(float f) {
      return this.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprpaia.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(f));
   }

   @sprqqa(spr_u25CD__u2019_ = "Chars")
   public void spr_u2046__u21C6__uFEFF__u2014_/* $VF was: spr⁆⇆﻿— */(int i, char j) {
      if (i < this.spr_u2020_ && i >= 0) {
         if (this.spr_u2031_ != null) {
            this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(this.spr_u2020_);
         }

         this.spr_u25D1__u21C7__uFEFF__u2014_/* $VF was: spr◑⇇﻿— */(i, (char)j);
      } else {
         throw new sprdeja();
      }
   }

   public sprghha spr_u203B__u21C7__uFEFF__u2014_/* $VF was: spr※⇇﻿— */(short i) {
      return this.spr_u253F__u2523_/* $VF was: spr┿┣ */(Short.toString((short)i));
   }

   public sprghha spr_u2519__u21C7__uFEFF__u2014_/* $VF was: spr┙⇇﻿— */(String s) {
      return this.spr_u253F__u2523_/* $VF was: spr┿┣ */(s).spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2026_);
   }

   public sprghha spr_u257D__u2523_/* $VF was: spr╽┣ */(char i) {
      int j = this.spr_u2020_ + 1;
      if (this.spr_u2031_ != null || this.spr_u2026_.length < j) {
         this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(j);
      }

      this.spr_u25D1__u21C7__uFEFF__u2014_/* $VF was: spr◑⇇﻿— */(this.spr_u2020_, (char)i);
      this.spr_u2020_ = j;
      return this;
   }

   public sprghha spr_u2339__u21C7__uFEFF__u2014_/* $VF was: spr⌹⇇﻿— */(sprxrja sprxrja) {
      return this.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprxrja.toString());
   }

   public sprghha spr_u2511__u21C7__uFEFF__u2014_/* $VF was: spr┑⇇﻿— */(int i, char[] achar) {
      return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, new String(achar));
   }

   public sprghha spr_u257A__u2522_/* $VF was: spr╺┢ */(int i, long j) {
      return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, Long.toString(j));
   }

   public static StringBuilder spr_u258A__u21C7__uFEFF__u2014_/* $VF was: spr▊⇇﻿— */(StringBuilder stringbuilder, char i, char j, int k, int l) {
      if (k > stringbuilder.length()) {
         throw new IllegalArgumentException(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("bhpneU\u007fxtd"));
      }

      if (l >= 0 && k <= stringbuilder.length() - l) {
         int i1;
         for (int j1 = i1 = k; j1 < k + l; j1 = ++i1) {
            if (stringbuilder.charAt(i1) == i) {
               stringbuilder.setCharAt(i1, (char)j);
            }
         }

         return stringbuilder;
      } else {
         throw new IllegalArgumentException("count");
      }
   }

   public sprghha spr_u251F__u2521_/* $VF was: spr┟┡ */(int i, String s) {
      if (i > this.spr_u2020_ || i < 0) {
         throw new sprawja();
      } else if (s != null && s.length() != 0) {
         this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(this.spr_u2020_ + s.length());
         this.spr_u2593__u21C7__uFEFF__u2014_/* $VF was: spr▓⇇﻿— */(i + s.length(), this.spr_u2026_, i, this.spr_u2020_ - i);
         this.spr_u2542__u21C7__uFEFF__u2014_/* $VF was: spr╂⇇﻿— */(i, s, 0, s.length());
         this.spr_u2020_ = this.spr_u2020_ + s.length();
         return this;
      } else {
         return this;
      }
   }

   public sprghha spr_u252E__u21C7__uFEFF__u2014_/* $VF was: spr┮⇇﻿— */(int i, char[] achar, int j, int k) {
      if (achar == null) {
         if (j == 0 && k == 0) {
            return this;
         } else {
            throw new sprkyja("value");
         }
      } else if (k >= 0 && j >= 0 && j <= achar.length - k) {
         return this.spr_u251F__u2521_/* $VF was: spr┟┡ */(i, sprraia.spr_u3027__u21C6__uFEFF__u2014_/* $VF was: spr〧⇆﻿— */(achar, j, k));
      } else {
         throw new sprawja();
      }
   }

   public static StringBuilder spr_u2030__u21C6__uFEFF__u2014_/* $VF was: spr‰⇆﻿— */(StringBuilder stringbuilder, int i, String s, int j) {
      if (s == null || s.length() == 0 || j == 0) {
         return stringbuilder;
      }

      if (j < 0) {
         throw new IllegalArgumentException(
            spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u001d\b\u001c\tR\u0014\u0001]\u001c\u0018\u0015\u001c\u0006\u0014\u0004\u0018S")
         );
      }

      int k = stringbuilder.length();
      if (i >= 0 && i <= k) {
         int l = k + s.length() * j;
         stringbuilder.ensureCapacity(l);
         String s1 = null;
         if (i < k) {
            s1 = stringbuilder.substring(i);
            stringbuilder.setLength(i);
         }

         int i1;
         for (int j1 = i1 = 0; j1 < j; j1 = i1) {
            i1++;
            stringbuilder.append(s);
         }

         if (s1 != null) {
            stringbuilder.append(s1);
         }

         return stringbuilder;
      } else {
         throw new IllegalArgumentException(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u007fxtd1ub<~ie<~z1~~i\u007fxb="));
      }
   }

   public static StringBuilder spr_u21C7__u21C7__uFEFF__u2014_/* $VF was: spr⇇⇇﻿— */(StringBuilder stringbuilder, char i, char j) {
      int k;
      for (int l = k = 0; l < stringbuilder.length(); l = ++k) {
         if (stringbuilder.charAt(k) == i) {
            stringbuilder.setCharAt(k, (char)j);
         }
      }

      return stringbuilder;
   }

   public static StringBuilder spr_u2501__u21C7__uFEFF__u2014_/* $VF was: spr━⇇﻿— */(StringBuilder stringbuilder, String s, String s1) {
      if (s == null) {
         throw new NullPointerException(spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u001e\u0019!\t\u0000"));
      }

      if ("".equals(s)) {
         throw new IllegalArgumentException(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~puOen"));
      }

      if (s1 == null) {
         s1 = "";
      }

      int i = 0;
      StringBuilder stringbuilder1 = stringbuilder;
      int j = s.length();
      int k = s1.length();

      while ((i = stringbuilder1.indexOf(s, i)) >= 0) {
         stringbuilder1 = stringbuilder;
         stringbuilder.replace(i, i + j, s1);
         i += k;
      }

      return stringbuilder;
   }

   public static sprghha spr_u3020__u21C7__uFEFF__u2014_/* $VF was: spr〠⇇﻿— */(sprghha sprghha, String s, String s1) {
      if (sprghha == null) {
         throw new sprdmia();
      }

      if (s == null) {
         throw new sprkyja(spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u001e\u0019!\t\u0000"));
      }

      if ("".equals(s)) {
         throw new sprquha(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~puOen"));
      }

      if (s1 == null) {
         s1 = "";
      }

      return sprghha.spr_u2550__u21C7__uFEFF__u2014_/* $VF was: spr═⇇﻿— */(s, s1);
   }

   public sprghha spr_u222B__u21C7__uFEFF__u2014_/* $VF was: spr∫⇇﻿— */() {
      return this.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2026_);
   }

   public sprghha spr_u2120__u2523_/* $VF was: spr℠┣ */(char i, int j) {
      if (j < 0) {
         throw new sprawja();
      }

      this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(this.spr_u2020_ + j);

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = this.spr_u2020_;
         int j1 = this.spr_u2020_ + 1;
         k++;
         this.spr_u2020_ = j1;
         this.spr_u25D1__u21C7__uFEFF__u2014_/* $VF was: spr◑⇇﻿— */(i1, (char)i);
      }

      return this;
   }

   public static StringBuilder spr_u2507__u21C6__uFEFF__u2014_/* $VF was: spr┇⇆﻿— */(StringBuilder stringbuilder) {
      return stringbuilder.append("\r\n");
   }

   public sprghha spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(Object object) {
      return object == null ? this : this.spr_u253F__u2523_/* $VF was: spr┿┣ */(object.toString());
   }

   private sprghha(String value, int start, int length, int initialCapacity, int maximumCapacity) {
      if (value == null) value = "";
      if (start < 0) {
         throw new sprawja(spriifa.spr_u2156__u201C_("\u000e\u0006\u001c\u0000\t;\u0013\u0016\u0018\n"), Integer.valueOf(start), sprkfb.spr_u2156__u201C_("BhpneU\u007fxtd1\u007fpr\u007fse<sy1ptob<etpr1ftn~2"));
      }
      if (length < 0) {
         throw new sprawja("length", Integer.valueOf(length), spriifa.spr_u2156__u201C_("1\u0017\u0013\u0015\t\u001a]\u0011\u001c\u001c\u0013\u001d\tR\u001f\u0017]\u001e\u0018\u0001\u000eR\t\u001a\u001c\u001c]\b\u0018\u0000\u0012\\"));
      }
      if (initialCapacity < 0) {
         throw new sprawja(sprkfb.spr_u2156__u201C_("r}a}ruee"), Integer.valueOf(initialCapacity), spriifa.spr_u2156__u201C_("\u0011\u001c\u0002\u001c\u0011\u0014\u0006\u0004R\u0010\u0007\u000e\u0006]\u0010\u0018R\u001a\u0000\u0018\u0013\t\u0017\u000fR\t\u001a\u001c\u001c]\b\u0018\u0000\u0012\\"));
      }
      if (maximumCapacity < 1) {
         throw new sprawja(sprkfb.spr_u2156__u201C_("qpdR}a}ruee"), spriifa.spr_u2156__u201C_("\u001f\u001c\n>\u0013\r\u0013\u001e\u001b\t\u000b]\u001b\u000eR\u0011\u0017\u000e\u0001]\u0006\u0015\u0013\u0013R\u0012\u001c\u0018\\"));
      }
      if (initialCapacity > maximumCapacity) {
         throw new sprawja(sprkfb.spr_u2156__u201C_("r}a}ruee"), spriifa.spr_u2156__u201C_(">\u0013\r\u0013\u001e\u001b\t\u000b]\u0017\u0005\u0011\u0018\u0017\u0019\u0001]\u001f\u001c\n\u0014\u001f\b\u001f]\u0011\u001c\u0002\u001c\u0011\u0014\u0006\u0004\\"));
      }
      if (start > value.length() - length) {
         throw new sprawja(sprkfb.spr_u2156__u201C_("bhpneU\u007fxtd"), Integer.valueOf(start), spriifa.spr_u2156__u201C_("!\t\u0013\u000f\u00064\u001c\u0019\u0017\u0005R\u001c\u001c\u0019R\u0011\u0017\u0013\u0015\t\u001a]\u001f\b\u0001\tR\u000f\u0017\u001b\u0017\u000fR\t\u001d]\u0013]\u001e\u0012\u0011\u001c\u0006\u0014\u001d\u0013R\n\u001b\t\u001a\u0014\u001c]\u0006\u0015\u0017]\u0001\t\u0000\u0014\u001c\u001a\\"));
      }
      if (initialCapacity == 0) {
         if (maximumCapacity > 16) {
            initialCapacity = 16;
         } else {
            this.spr_u2026_ = new char[0];
            this.spr_u2031_ = sprraia.spr_u201D_;
         }
      }
      this.spr_u203C_ = maximumCapacity;
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new char[length > initialCapacity ? length : initialCapacity];
      }
      if (length > 0) {
         this.spr_u2542__u21C7__uFEFF__u2014_(0, value, start, length);
      }
      this.spr_u2020_ = length;
   }

   public sprghha(String s) {
      if (s == null) {
         s = sprraia.spr_u201D_;
      }

      this.spr_u2020_ = s.length();
      this.spr_u2026_ = s.toCharArray();
      this.spr_u2031_ = s;
      this.spr_u203C_ = Integer.MAX_VALUE;
   }

   public sprghha spr_u2585__u2529_/* $VF was: spr▅┩ */(int i, char j) {
      if (i <= this.spr_u2020_ && i >= 0) {
         this.spr_u2046__u21C7__uFEFF__u2014_/* $VF was: spr⁆⇇﻿— */(this.spr_u2020_ + 1);
         this.spr_u2593__u21C7__uFEFF__u2014_/* $VF was: spr▓⇇﻿— */(i + 1, this.spr_u2026_, i, this.spr_u2020_ - i);
         this.spr_u25D1__u21C7__uFEFF__u2014_/* $VF was: spr◑⇇﻿— */(i, (char)j);
         this.spr_u2020_++;
         return this;
      } else {
         throw new sprawja("index");
      }
   }

   private void spr_u2542__u21C7__uFEFF__u2014_(int index, String value, int sourceOffset, int length) {
      this.spr_u2580__u21C7__uFEFF__u2014_(index, value.toCharArray(), sourceOffset, length);
   }

   private void spr_u2593__u21C7__uFEFF__u2014_(int index, char[] source, int sourceOffset, int length) {
      System.arraycopy(source, sourceOffset, this.spr_u2026_, index, length);
   }

   private void spr_u2580__u21C7__uFEFF__u2014_(int index, char[] source, int sourceOffset, int length) {
      System.arraycopy(source, sourceOffset, this.spr_u2026_, index, length);
   }

   private void spr_u25D1__u21C7__uFEFF__u2014_(int index, char value) {
      if (index > this.spr_u2026_.length) {
         throw new sprawja("idx");
      }
      this.spr_u2026_[index] = value;
   }

   private void spr_u2046__u21C7__uFEFF__u2014_(int requestedCapacity) {
      if (requestedCapacity > this.spr_u2026_.length) {
         int oldCapacity = this.spr_u2026_.length;
         if (requestedCapacity > oldCapacity) {
            if (oldCapacity < 16) oldCapacity = 16;
            oldCapacity <<= 1;
            if (requestedCapacity > oldCapacity) oldCapacity = requestedCapacity;
            if (oldCapacity >= Integer.MAX_VALUE || oldCapacity < 0) oldCapacity = Integer.MAX_VALUE;
            if (oldCapacity > this.spr_u203C_ && requestedCapacity <= this.spr_u203C_) oldCapacity = this.spr_u203C_;
            if (oldCapacity > this.spr_u203C_) {
               throw new sprawja("size", sprkfb.spr_u2156__u201C_("r}a}ruee1kpo1ptob<etpr1hyy1\u007fdncy\u007fh1oxft2"));
            }
            char[] oldBuffer = this.spr_u2026_;
            this.spr_u2026_ = new char[oldCapacity];
            if (this.spr_u2020_ > 0) this.spr_u2580__u21C7__uFEFF__u2014_(0, oldBuffer, 0, this.spr_u2020_);
         }
      }
      this.spr_u2031_ = null;
   }

}
