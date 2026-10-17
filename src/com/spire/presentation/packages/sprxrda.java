package com.spire.presentation.packages;

public final class sprxrda {
   public sprgtja spr_u201C_;
   public sprazda[] spr_u2018_;
   public sprwcja spr_u2020_;
   public int spr_u2026_;
   private final long spr_u203C_;
   public int spr_u201D_ = 9999;
   public int[] spr_u2031_;

   public int spr_u252A__u215F_/* $VF was: spr┪⅟ */(sprgtja sprgtja) {
      return this.spr_u2022__u2122_/* $VF was: spr•™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
   }

   public boolean spr_u2440__u2122_/* $VF was: spr⑀™ */(int i, int j, int k) {
      i = this.spr_u2542__u215F_/* $VF was: spr╂⅟ */(i, k);
      if (j >= 1 && j <= 12) {
         return false;
      } else {
         throw new sprawja("month");
      }
   }

   public int spr_u2019__u2122_/* $VF was: spr’™ */(int i, int j) {
      int k;
      return (k = this.spr_u2542__u215F_/* $VF was: spr╂⅟ */(i, j)) % 4 != 0 || k % 100 == 0 && k % 400 != 0 ? 365 : 366;
   }

   public int spr_u2536__u215F_/* $VF was: spr┶⅟ */(int i, int j) {
      i = this.spr_u2542__u215F_/* $VF was: spr╂⅟ */(i, j);
      return 12;
   }

   public static long spr_u25A7__u2122_/* $VF was: spr▧™ */(int i, int j, int k) {
      return spr_u25A8__u2122_/* $VF was: spr▨™ */(i, j, k) * 864000000000L;
   }

   public int spr_u2585__u215F_/* $VF was: spr▅⅟ */(int i, int j, int k) {
      i = this.spr_u2542__u215F_/* $VF was: spr╂⅟ */(i, k);
      if (j >= 1 && j <= 12) {
         int[] aint = i % 4 != 0 || i % 100 == 0 && i % 400 != 0 ? sprcsda.spr_u2031_ : sprcsda.spr_u201D_;
         return aint[j] - aint[j - 1];
      } else {
         throw new sprawja("month");
      }
   }

   public int spr_u233C__u2122_/* $VF was: spr⌼™ */(int i, int j) {
      if (i < 0) {
         throw new sprawja("year");
      } else if (i < 100) {
         int k = i % 100;
         return (j / 100 - (k > j % 100 ? 1 : 0)) * 100 + k;
      } else if (i >= this.spr_u2026_ && i <= this.spr_u201D_) {
         return i;
      } else {
         throw new sprawja("year");
      }
   }

   public int spr_u2556__u2122_/* $VF was: spr╖™ */(sprgtja sprgtja) {
      return this.spr_u2022__u2122_/* $VF was: spr•™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 1);
   }

   public static long spr_u2444__u2122_/* $VF was: spr⑄™ */(int i, int j, int k) {
      long l;
      if ((l = i * 3600L + j * 60L + k) <= 922337203685L && l >= -922337203685L) {
         return l * 10000000L;
      } else {
         throw new sprawja(sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f7&3%-,6\u001c\u0015*,&\u00123 -\u0015,.\u000f.-&"));
      }
   }

   public int spr_u25D1__u215F_/* $VF was: spr◑⅟ */(int i, int j) {
      i = this.spr_u2542__u215F_/* $VF was: spr╂⅟ */(i, j);
      return 0;
   }

   public static long spr_u222E__u2122_/* $VF was: spr∮™ */(int i, int j, int k, int l) {
      if (i < 0 || i >= 24 || j < 0 || j >= 60 || k < 0 || k >= 60) {
         throw new sprawja(spruofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*c\fd\u0006t\u0005e$d\u001f^\rC\n\u007f\ft4S\nu#~\u001ec&x\u0005d\u001ft8t\b~\u0005u"));
      } else if (l >= 0 && l < 1000) {
         return spr_u2444__u2122_/* $VF was: spr⑄™ */(i, j, k) + l * 10000L;
      } else {
         throw new sprawja(sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */(",*-/(0$ .-%"));
      }
   }

   public int spr_u2510__u2122_/* $VF was: spr┐™ */(sprgtja sprgtja) {
      return this.spr_u2022__u2122_/* $VF was: spr•™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
   }

   public sprxrda(sprwcja sprwcja, sprazda[] asprazda) {
      this.spr_u203C_ = 864000000000L;
      this.spr_u2020_ = sprwcja;
      this.spr_u2018_ = asprazda;
      this.spr_u201C_ = this.spr_u2020_.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */();
      this.spr_u201D_ = this.spr_u2018_[0].spr_u203C_;
      this.spr_u2026_ = this.spr_u2018_[0].spr_u2031_;
   }

   public int spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja sprgtja) {
      long i = sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */();

      int j;
      for (int k = j = 0; k < this.spr_u2018_.length; k = ++j) {
         if (i >= this.spr_u2018_[j].spr_u2020_) {
            return this.spr_u2018_[j].spr_u2018_;
         }
      }

      throw new sprawja(spruofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*c\fd\u0006t\u0005e$d\u001f^\rC\n\u007f\ft4T\u0019p"));
   }

   public int[] spr_u2505__u2122_/* $VF was: spr┅™ */() {
      if (this.spr_u2031_ == null) {
         int[] aint = new int[this.spr_u2018_.length];
         boolean flag = true;
         this.spr_u2031_ = aint;

         int i;
         for (int k = i = 0; k < this.spr_u2018_.length; k = i) {
            int j = i;
            int l = this.spr_u2018_[i].spr_u2018_;
            i++;
            this.spr_u2031_[j] = l;
         }
      }

      return (int[])this.spr_u2031_.clone();
   }

   public boolean spr_u232C__u2122_/* $VF was: spr⌬™ */(int i, int j) {
      if (i >= 0) {
         if (j == 0) {
            j = this.spr_u2020_.spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */();
         }

         int k;
         for (int l = k = 0; l < this.spr_u2018_.length; l = ++k) {
            if (j == this.spr_u2018_[k].spr_u2018_) {
               if (i >= this.spr_u2018_[k].spr_u2031_ && i <= this.spr_u2018_[k].spr_u203C_) {
                  return true;
               }

               return false;
            }
         }
      }

      return false;
   }

   public void spr_u2157__u215F_/* $VF was: spr⅗⅟ */(long i) {
      sprcsda.spr_u2449__u2122_/* $VF was: spr⑉™ */(i, this.spr_u2020_.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */(), this.spr_u2020_.spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */());
   }

   public static long spr_u25A8__u2122_/* $VF was: spr▨™ */(int i, int j, int k) {
      if (i >= 1 && i <= 9999 && j >= 1 && j <= 12) {
         int[] aint = i % 4 != 0 || i % 100 == 0 && i % 400 != 0 ? sprcsda.spr_u2031_ : sprcsda.spr_u201D_;
         if (k >= 1 && k <= aint[j] - aint[j - 1]) {
            int l;
            return (l = i - 1) * 365 + l / 4 - l / 100 + l / 400 + aint[j - 1] + k - 1;
         }
      }

      throw new sprawja(sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00023$4.$-5\f47\u000e%\u0013\"/$$\u001c\u0003\"%\u001a$\"3\u000e.-5+\u0005\"8"));
   }

   public boolean spr_u3181__u215F_/* $VF was: sprㆁ⅟ */(int i, int j, int k, int l) {
      if (k < 1 || k > this.spr_u2585__u215F_/* $VF was: spr▅⅟ */(i, j, l)) {
         throw new sprawja("day");
      } else {
         return !this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, l) ? false : j == 2 && k == 29;
      }
   }

   public sprgtja spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja sprgtja, int i) {
      if (i >= -120000 && i <= 120000) {
         this.spr_u2157__u215F_/* $VF was: spr⅗⅟ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
         int j = this.spr_u2022__u2122_/* $VF was: spr•™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
         int k = this.spr_u2022__u2122_/* $VF was: spr•™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
         int l = this.spr_u2022__u2122_/* $VF was: spr•™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
         int i1;
         int l1;
         if ((i1 = k - 1 + i) >= 0) {
            k = i1 % 12 + 1;
            l1 = j = j + i1 / 12;
         } else {
            k = 12 + (i1 + 1) % 12;
            l1 = j = j + (i1 - 11) / 12;
         }

         int[] aint = l1 % 4 != 0 || j % 100 == 0 && j % 400 != 0 ? sprcsda.spr_u2031_ : sprcsda.spr_u201D_;
         int j1 = aint[k] - aint[k - 1];
         if (l > j1) {
            l = j1;
         }

         long k1;
         sprcsda.spr_u2449__u2122_/* $VF was: spr⑉™ */(
            k1 = spr_u25A7__u2122_/* $VF was: spr▧™ */(j, k, l) + sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 864000000000L,
            this.spr_u2020_.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */(),
            this.spr_u2020_.spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */()
         );
         return new sprgtja(k1);
      } else {
         throw new sprawja(spruofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006~\u0005e\u0003b"));
      }
   }

   public sprgtja spr_u322F__u20E0__u215F_/* $VF was: spr㈯⃠⅟ */(sprgtja sprgtja, int i) {
      return this.spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja, i * 12);
   }

   public int spr_u25A4__u215F_/* $VF was: spr▤⅟ */(int i, sprgtja sprgtja) {
      long j = sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */();

      int k;
      for (int l = k = 0; l < this.spr_u2018_.length; l = ++k) {
         if (j >= this.spr_u2018_[k].spr_u2020_) {
            return i - this.spr_u2018_[k].spr_u00B6_;
         }
      }

      throw new sprquha(sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00023$4.$-5\u001c\u000f,\u00041 "));
   }

   public int spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja sprgtja) {
      long i;
      int j = this.spr_u2022__u2122_/* $VF was: spr•™ */(i = sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);

      int k;
      for (int l = k = 0; l < this.spr_u2018_.length; l = ++k) {
         if (i >= this.spr_u2018_[k].spr_u2020_) {
            return j - this.spr_u2018_[k].spr_u00B6_;
         }
      }

      throw new sprquha(spruofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*c\fd\u0006t\u0005e4_\u0004T\u0019p"));
   }

   public int spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja sprgtja) {
      this.spr_u2157__u215F_/* $VF was: spr⅗⅟ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
      return (int)((sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 864000000000L + 1L) % 7L);
   }

   public int spr_u2022__u2122_/* $VF was: spr•™ */(long i, int j) {
      this.spr_u2157__u215F_/* $VF was: spr⅗⅟ */(i);
      int k;
      int l = (k = (int)(i / 864000000000L)) / 146097;
      int i1;
      if ((i1 = (k = k - l * 146097) / 36524) == 4) {
         i1 = 3;
      }

      int i2;
      int j1 = (i2 = k - i1 * 36524) / 1461;
      int k1;
      if ((k1 = (k = i2 - j1 * 1461) / 365) == 4) {
         k1 = 3;
      }

      if (j == 0) {
         return l * 400 + i1 * 100 + j1 * 4 + k1 + 1;
      }

      k -= k1 * 365;
      if (j == 1) {
         return k + 1;
      }

      int[] aint = k1 != 3 || j1 == 24 && i1 != 3 ? sprcsda.spr_u2031_ : sprcsda.spr_u201D_;
      int l1 = k >> 6;

      for (int j2 = k; j2 >= aint[l1]; l1++) {
         j2 = k;
      }

      return j == 2 ? l1 : k - aint[l1 - 1] + 1;
   }

   public int spr_u252B__u2122_/* $VF was: spr┫™ */() {
      return this.spr_u201D_;
   }

   public int spr_u322E__u20DE__u215F_/* $VF was: spr㈮⃞⅟ */(sprgtja sprgtja, int i, int j) {
      this.spr_u2157__u215F_/* $VF was: spr⅗⅟ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
      return sprqdja.spr_u232D__u232C__uFEFF__u2014_/* $VF was: spr⌭⌬﻿— */().spr_u322E__u20DE__u215F_/* $VF was: spr㈮⃞⅟ */(sprgtja, i, j);
   }

   public int spr_u2542__u215F_/* $VF was: spr╂⅟ */(int i, int j) {
      if (i < 0) {
         throw new sprawja("year");
      }

      if (j == 0) {
         j = this.spr_u2020_.spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */();
      }

      int k;
      for (int l = k = 0; l < this.spr_u2018_.length; l = ++k) {
         if (j == this.spr_u2018_[k].spr_u2018_) {
            if (i >= this.spr_u2018_[k].spr_u2031_ && i <= this.spr_u2018_[k].spr_u203C_) {
               return this.spr_u2018_[k].spr_u00B6_ + i;
            }

            throw new sprawja("year");
         }
      }

      throw new sprawja("era");
   }

   public boolean spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(int i, int j) {
      if ((i = this.spr_u2542__u215F_/* $VF was: spr╂⅟ */(i, j)) % 4 != 0) {
         return false;
      } else {
         return i % 100 == 0 ? i % 400 == 0 : true;
      }
   }

   public sprgtja spr_u21A0__u2122_/* $VF was: spr↠™ */(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
      long i2;
      this.spr_u2157__u215F_/* $VF was: spr⅗⅟ */(i2 = spr_u25A7__u2122_/* $VF was: spr▧™ */(this.spr_u2542__u215F_/* $VF was: spr╂⅟ */(i, l1), j, k) + spr_u222E__u2122_/* $VF was: spr∮™ */(l, i1, j1, k1));
      return new sprgtja(i2);
   }
}
