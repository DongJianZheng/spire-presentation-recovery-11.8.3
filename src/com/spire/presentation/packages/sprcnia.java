package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.sprdyia;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprhdaa;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprmija;
import com.spire.presentation.packages.sprnvz;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrpha;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprvvja;
@sprrsa
public class sprcnia {
   public static final sprcnia spr_u2020_ = spr_u251E__u2512_/* $VF was: spr┞┒ */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bF\u0000"));
   private int[] spr_u2026_;
   private long spr_u203C_ = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(0, 9);
   public static final sprcnia spr_u201D_ = spr_u251E__u2512_/* $VF was: spr┞┒ */(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("{t"));
   private int spr_u2031_;

   public sprcnia(int[] aint, int i) {
      this(aint);
      if (i >= 0 && i <= 128) {
         this.spr_u2031_ = i;
      } else {
         throw new sprquha(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("1<$((6\r+/)5&"));
      }
   }

   public static sprcnia spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      if (s == null) {
         throw new sprkyja(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015A/E\u000eX\u0012V"));
      } else {
         sprcnia sprcnia = null;
         sprcnia[] asprcnia1 = new sprcnia[1];
         boolean flag1 = true;
         asprcnia1[0] = sprcnia;
         sprcnia[] asprcnia = asprcnia1;
         boolean flag = spr_u2476__u2328__uFEFF__u2014_/* $VF was: spr⑶⌨﻿— */(s, asprcnia);
         sprcnia = asprcnia[0];
         if (flag) {
            return sprcnia;
         } else {
            throw new sprrpha(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f!5n n7/-'%n\b\u001e7xa/%*3+2="));
         }
      }
   }

   public boolean spr_u2586__u2122_/* $VF was: spr▆™ */() {
      int i;
      for (int j = i = 0; j < 5; j = ++i) {
         if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[i], 8) != 0) {
            return false;
         }
      }

      return spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[6], 8) == 0 ? false : spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[5], 8) == 65535;
   }

   public int spr_u25A0__u2122_/* $VF was: spr■™ */() {
      return 23;
   }

   public static boolean spr_u258E__u215A_/* $VF was: spr▎⅚ */(String s, int[] aint) {
      return sprmija.spr_u232C__u215B_/* $VF was: spr⌬⅛ */(s, 7, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */(), aint);
   }

   public String spr_u2159__u215F_/* $VF was: spr⅙⅟ */(boolean i) {
      if (!i) {
         return this.toString();
      }

      sprghha sprghha = new sprghha();

      int j;
      for (int k = j = 0; k < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_).spr_u2031__u2013_/* $VF was: spr‱– */() - 1; k = j) {
         String s1 = sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("JL\u000b$\u0005\u0001\u000b");
         Object[] aobject1 = new Object[1];
         boolean flag1 = true;
         Object object = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_[j]);
         j++;
         aobject1[0] = object;
         sprghha.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s1, aobject1);
      }

      String s = sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":~{\u0016u3");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_[sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_).spr_u2031__u2013_/* $VF was: spr‱– */() - 1]);
      sprghha.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      return sprghha.toString();
   }

   public int spr_u2551__u2122_/* $VF was: spr║™ */() {
      return this.spr_u2031_;
   }

   public sprcnia(int[] aint) {
      if (aint == null) {
         throw new sprkyja(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dU\u0018C"));
      }

      if (sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint).spr_u2031__u2013_/* $VF was: spr‱– */() != 8) {
         throw new sprquha(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */(" *%<"));
      }

      this.spr_u2026_ = aint;
   }

   public boolean spr_u2530__u2122_/* $VF was: spr┰™ */() {
      int i;
      for (int j = i = 0; j < 6; j = ++i) {
         if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[i], 8) != 0) {
            return false;
         }
      }

      return spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[6], 8) == 0 ? false : spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u253E__u2122_/* $VF was: spr┾™ */(), 10) > 1L;
   }

   public sprcnia(int[] aint, int i, int j) {
      this(aint, i);
      this.spr_u203C_ = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(j, 9);
   }

   public int[] spr_u233E__u2534_/* $VF was: spr⌾┴ */() {
      return this.spr_u2026_;
   }

   public static boolean spr_u2476__u2328__uFEFF__u2014_/* $VF was: spr⑶⌨﻿— */(String s, sprcnia[] asprcnia) {
      asprcnia[0] = null;
      if (s == null) {
         return false;
      }

      if (s.length() > 2 && s.charAt(0) == '[' && s.charAt(s.length() - 1) == ']') {
         s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 1, s.length() - 2);
      }

      if (s.length() < 2) {
         return false;
      }

      int i = 0;
      int j = 0;
      int k;
      if ((k = sprraia.spr_u2533__u21C6__uFEFF__u2014_/* $VF was: spr┳⇆﻿— */(s, '/')) != -1) {
         String s1 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, k + 1);
         int[] aint5 = new int[1];
         boolean flag4 = true;
         aint5[0] = i;
         int[] aint = aint5;
         boolean flag = !spr_u258E__u215A_/* $VF was: spr▎⅚ */(s1, aint);
         i = aint[0];
         if (flag) {
            i = -1;
         }

         if (i < 0 || i > 128) {
            return false;
         }

         s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, k);
      } else if ((k = sprraia.spr_u2533__u21C6__uFEFF__u2014_/* $VF was: spr┳⇆﻿— */(s, '%')) != -1) {
         String s3 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, k + 1);
         int[] aint3 = new int[1];
         boolean flag3 = true;
         aint3[0] = j;
         int[] aint2 = aint3;
         boolean flag2 = !spr_u258E__u215A_/* $VF was: spr▎⅚ */(s3, aint2);
         j = aint2[0];
         if (flag2) {
            j = 0;
         }

         s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, k);
      }

      int[] aint4 = new int[8];
      int k2 = 1;
      int[] aint1 = aint4;
      int i1;
      if ((i1 = sprraia.spr_u2533__u21C6__uFEFF__u2014_/* $VF was: spr┳⇆﻿— */(s, ':')) == -1) {
         return false;
      }

      byte b0 = 0;
      String s2;
      if (i1 < s.length() - 1 && sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s2 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, i1 + 1), '.') != -1) {
         sprdyia sprdyia = null;
         sprdyia[] asprdyia1 = new sprdyia[1];
         k2 = 1;
         asprdyia1[0] = sprdyia;
         sprdyia[] asprdyia = asprdyia1;
         boolean flag1 = !sprdyia.spr_u25D0__u2247__uFEFF__u2014_/* $VF was: spr◐≇﻿— */(s2, asprdyia);
         sprdyia = asprdyia[0];
         if (flag1) {
            return false;
         }

         long l = sprdyia.spr_u00AC__u2122_/* $VF was: spr¬™ */();
         aint1[6] = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(
            (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(l & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11) << 8)
               + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(l >> 8 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11),
            9
         );
         aint1[7] = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(
            (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(l >> 16 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11) << 8)
               + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(l >> 24 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11),
            9
         );
         if (i1 > 0 && s.charAt(i1 - 1) == ':') {
            s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i1 + 1);
         } else {
            s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i1);
         }

         b0 = 2;
      }

      int j1;
      if ((j1 = sprraia.spr_u257A__u21C6__uFEFF__u2014_/* $VF was: spr╺⇆﻿— */(s, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u000b"), (short)4)) != -1) {
         int k1;
         if ((k1 = spr_u2447__u2122_/* $VF was: spr⑇™ */(aint1, sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, j1 + 2))) == -1) {
            return false;
         }

         if (k1 + b0 > 8) {
            return false;
         }

         int l1 = 8 - b0 - k1;

         int i2;
         for (int j2 = i2 = k1; j2 > 0; j2 = i2) {
            aint1[i2 + l1 - 1] = aint1[i2 - 1];
            int l2 = i2 - 1;
            k2 = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(0, 9);
            i2--;
            aint1[l2] = k2;
         }

         if ((i2 = spr_u2447__u2122_/* $VF was: spr⑇™ */(aint1, sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, j1))) == -1) {
            return false;
         }

         if (i2 + k1 + b0 > 7) {
            return false;
         }
      } else if (spr_u2447__u2122_/* $VF was: spr⑇™ */(aint1, s) != 8 - b0) {
         return false;
      }

      boolean flag5 = false;
      asprcnia[0] = new sprcnia(aint1, i, j);
      return true;
   }

   public long spr_u253B__u215F_/* $VF was: spr┻⅟ */() {
      return this.spr_u203C_;
   }

   public int spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2026_[i];
   }

   public void spr_u25A9__u2122_/* $VF was: spr▩™ */(long i) {
      this.spr_u203C_ = i;
   }

   @Override
   public String toString() {
      sprghha sprghha = new sprghha();
      if (!this.spr_u2530__u2122_/* $VF was: spr┰™ */() && !this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         int i = -1;
         int j = 0;
         int k = 0;

         int l;
         for (int j1 = l = 0; j1 < 8; j1 = ++l) {
            if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[l], 8) != 0) {
               if (k > j && k > 1) {
                  j = k;
                  i = l - k;
               }

               k = 0;
            } else {
               k++;
            }
         }

         if (k > j && k > 1) {
            j = k;
            i = 8 - k;
         }

         if (i == 0) {
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(":");
         }

         for (int i1 = l = 0; i1 < 8; i1 = ++l) {
            if (l == i) {
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(":");
               l += j - 1;
            } else {
               String s = sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5qt93");
               Object[] aobject = new Object[1];
               boolean flag = true;
               aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_[l]);
               sprghha.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
               if (l < 7) {
                  sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(':');
               }
            }
         }

         if (this.spr_u203C_ != 0L) {
            sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('%').spr_u2440__u21C6__uFEFF__u2014_/* $VF was: spr⑀⇆﻿— */(this.spr_u203C_);
         }

         return sprghha.toString();
      } else {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("{t"));
         if (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u001aW\u001a\u000b"));
         }

         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(new sprdyia(this.spr_u253E__u2122_/* $VF was: spr┾™ */()).toString());
         return sprghha.toString();
      }
   }

   @Override
   public boolean equals(Object object) {
      sprcnia sprcnia;
      if ((sprcnia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprcnia.class)) != null) {
         int j;
         for (int l = j = 0; l < 8; l = ++j) {
            if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[j], 8) != spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprcnia.spr_u2026_[j], 8)) {
               return false;
            }
         }

         return true;
      } else {
         sprdyia sprdyia;
         if ((sprdyia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprdyia.class)) != null) {
            int i;
            for (int i1 = i = 0; i1 < 5; i1 = ++i) {
               if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[i], 8) != 0) {
                  return false;
               }
            }

            if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[5], 8) != 0 && spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[5], 8) != 65535) {
               return false;
            }

            long k = sprdyia.spr_u00AC__u2122_/* $VF was: spr¬™ */();
            return spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[6], 8)
                  == spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(
                     spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(
                        (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(k & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11) << 8)
                           + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(k >> 8 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11),
                        9
                     ),
                     8
                  )
               && spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(this.spr_u2026_[7], 8)
                  == spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(
                     spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(
                        (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(k >> 16 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11) << 8)
                           + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(k >> 24 & spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(255, 9), 11),
                        9
                     ),
                     8
                  );
         } else {
            return false;
         }
      }
   }

   public static boolean spr_u2550__u2247__uFEFF__u2014_/* $VF was: spr═≇﻿— */(sprcnia sprcnia) {
      if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprcnia.spr_u2026_[7], 8) != 1) {
         return false;
      }

      int i;
      if ((i = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprcnia.spr_u2026_[6], 8) >> 8, 8)) != 127 && i != 0) {
         return false;
      }

      int j;
      for (int k = j = 0; k < 4; k = ++j) {
         if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprcnia.spr_u2026_[j], 8) != 0) {
            return false;
         }
      }

      return spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprcnia.spr_u2026_[5], 8) == 0 || spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(sprcnia.spr_u2026_[5], 8) == 65535;
   }

   @Override
   public int hashCode() {
      return spr_u2538__u215F_/* $VF was: spr┸⅟ */(
         (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2026_[0], 8) << 16) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2026_[1], 8),
         (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2026_[2], 8) << 16) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2026_[3], 8),
         (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2026_[4], 8) << 16) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2026_[5], 8),
         (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2026_[6], 8) << 16) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2026_[7], 8)
      );
   }

   public static int spr_u2447__u2122_/* $VF was: spr⑇™ */(int[] aint, String s) {
      int i = 0;
      int j = 0;
      int k = 0;
      if (s.length() == 0) {
         return 0;
      }

      if (sprraia.spr_u257A__u21C6__uFEFF__u2014_/* $VF was: spr╺⇆﻿— */(s, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u000b"), (short)4) != -1) {
         return -1;
      }

      int l;
      for (int k1 = l = 0; k1 < s.length(); k1 = ++l) {
         char c0;
         if ((c0 = s.charAt(l)) == ':') {
            if (l == 0) {
               return -1;
            }

            if (l == s.length() - 1) {
               return -1;
            }

            if (k == 8) {
               return -1;
            }

            int l1 = k;
            Integer integer1 = i;
            k++;
            aint[l1] = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(integer1, 9);
            i = 0;
            j = 0;
         } else {
            if (++j > 4) {
               return -1;
            }

            int i1;
            if ('0' <= c0 && c0 <= '9') {
               i1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(c0, 4) - spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */('0', 4);
               k1 = i;
            } else if ('a' <= c0 && c0 <= 'f') {
               i1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(c0, 4) - spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */('a', 4) + 10;
               k1 = i;
            } else {
               if ('A' > c0 || c0 > 'F') {
                  return -1;
               }

               i1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(c0, 4) - spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */('A', 4) + 10;
               k1 = i;
            }

            if ((i = (k1 << 4) + i1) > spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(65535, 8)) {
               return -1;
            }
         }
      }

      if (k == 8) {
         return -1;
      }

      int j1 = k;
      Integer integer = i;
      k++;
      aint[j1] = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(integer, 9);
      return k;
   }

   private /* synthetic */ long spr_u253E__u2122_() {
        return spresca.spr_u250C__u2158_((Object)((sprcnia.spr_u2504__u2122_(this.spr_u2026_[7]) << 16) + sprcnia.spr_u2504__u2122_(this.spr_u2026_[6])), (int)9);
    }

   private static /* synthetic */ int spr_u2504__u2122_(int arg0) {
        return spresca.spr_u3181__u2157_((Object)((arg0 >> 8 & 0xFF) + (arg0 << 8 & 0xFF00)), (int)9);
    }


    private static  int spr_u2538__u215F_(int arg0, int arg1, int arg2, int arg3) {
        return arg0 ^ (arg1 << 13 | arg1 >> 19) ^ (arg2 << 26 | arg2 >> 6) ^ (arg3 << 7 | arg3 >> 25);
    }
}
