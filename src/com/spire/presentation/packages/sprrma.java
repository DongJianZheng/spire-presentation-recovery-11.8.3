package com.spire.presentation.packages;

import java.util.Vector;

public abstract class sprrma {
   public int spr_u2026_;
   public Vector spr_u203C_;
   public Vector spr_u201D_;
   public sprhua spr_u2031_;

   public abstract void spr_u25D0__u2020_/* $VF was: spr◐† */(sprrma sprrma);

   public final int spr_u2528_/* $VF was: spr┨ */() {
      return this.spr_u2026_;
   }

   public abstract void spr_u2546__u2020_/* $VF was: spr╆† */();

   @Override
   public int hashCode() {
      return this.spr_u2026_ + this.spr_u2031_.hashCode();
   }

   public final sprhua spr_u252B__u2020_/* $VF was: spr┫† */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2546__u2020_/* $VF was: spr╆† */();
      }

      return new sprhua(this.spr_u2031_);
   }

   public final spryua spr_u2578__u2020_/* $VF was: spr╸† */(spryua spryua, sprrma sprrma) throws RuntimeException {
      if (sprrma == this) {
         return (spryua)spryua.clone();
      }

      if (this.spr_u2031_.equals(sprrma.spr_u2031_)) {
         return (spryua)spryua.clone();
      }

      if (this.spr_u2026_ != sprrma.spr_u2026_) {
         throw new RuntimeException(
            sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7BBj6m\u0015h\u0014*\u0013k\u001er\u0015v\u0004>PFA$\u0018e\u0003$\u0011$\u0014m\u0016b\u0015v\u0015j\u0004$\u0014a\u0017v\u0015aPe\u001e`Pp\u0018q\u0003$\u0013e\u001ej\u001fpPf\u0015$\u0013k\u0006a\u0002p\u0015`Pp\u001f%"
            )
         );
      }

      int i;
      if ((i = this.spr_u201D_.indexOf(sprrma)) == -1) {
         this.spr_u25D0__u2020_/* $VF was: spr◐† */(sprrma);
         i = this.spr_u201D_.indexOf(sprrma);
      }

      sprhua[] asprhua = (sprhua[])this.spr_u203C_.elementAt(i);
      spryua spryuax;
      if ((spryuax = (spryua)spryua.clone()) instanceof sprsta) {
         ((sprsta)spryuax).spr_u2595__u2021_/* $VF was: spr▕‡ */();
      }

      sprhua sprhuax;
      (sprhuax = new sprhua(this.spr_u2026_, spryuax.spr_u222E_/* $VF was: spr∮ */())).spr_u21A1__u2046_/* $VF was: spr↡⁆ */(this.spr_u2026_);
      sprhua sprhuax__local63_14 = new sprhua(this.spr_u2026_);

      for (int j = i = 0; j < this.spr_u2026_; j = ++i) {
         if (sprhuax__local63_14.spr_u250C__u2046_/* $VF was: spr┌⁆ */(asprhua[i])) {
            sprhuax__local63_14.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(this.spr_u2026_ - 1 - i);
         }
      }

      if (sprrma instanceof sprcqa) {
         return new spryoa((sprcqa)sprrma, sprhuax__local63_14);
      } else if (sprrma instanceof sprwla) {
         sprsta sprsta = new sprsta((sprwla)sprrma, sprhuax__local63_14.spr_u222E_/* $VF was: spr∮ */());
         sprsta.spr_u2595__u2021_/* $VF was: spr▕‡ */();
         return sprsta;
      } else {
         throw new RuntimeException(
            sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fEym\rj.o/-(l%u.q?9kAz#&v8wka.#*mkj%p?b%`.#$ekD\r1%S$o2m$n\"b'E\"f'gkl9#\fEym\u0004M\tE\"f'gj")
         );
      }
   }

   public abstract spryua spr_u257D__u2021_/* $VF was: spr╽‡ */(sprhua sprhua);

   @Override
   public final boolean equals(Object object) {
      if (object != null && object instanceof sprrma) {
         sprrma sprrma;
         if ((sprrma = (sprrma)object).spr_u2026_ != this.spr_u2026_) {
            return false;
         } else if (!this.spr_u2031_.equals(sprrma.spr_u2031_)) {
            return false;
         } else {
            return this instanceof sprcqa && !(sprrma instanceof sprcqa) ? false : !(this instanceof sprwla) || sprrma instanceof sprwla;
         }
      } else {
         return false;
      }
   }

   public final sprhua[] spr_u232B__u2020_/* $VF was: spr⌫† */(sprhua[] asprhua) {
      sprhua[] asprhua3 = new sprhua[asprhua.length];
      boolean flag = true;
      sprhua[] asprhua1 = asprhua3;
      asprhua3 = new sprhua[asprhua.length];
      flag = true;
      sprhua[] asprhua2 = asprhua3;

      int i;
      for (int l = i = 0; l < this.spr_u2026_; l = ++i) {
         try {
            asprhua1[i] = new sprhua(asprhua[i]);
            asprhua2[i] = new sprhua(this.spr_u2026_);
            asprhua2[i].spr_u233A__u2046_/* $VF was: spr⌺⁆ */(this.spr_u2026_ - 1 - i);
         } catch (RuntimeException runtimeexception) {
            runtimeexception.printStackTrace();
         }
      }

      for (int i1 = i = 0; i1 < this.spr_u2026_ - 1; i1 = ++i) {
         int j;
         int j1 = j = i;

         while (j1 < this.spr_u2026_ && !asprhua1[j].spr_u2444__u2020_/* $VF was: spr⑄† */(this.spr_u2026_ - 1 - i)) {
            j1 = ++j;
         }

         if (j >= this.spr_u2026_) {
            throw new RuntimeException(
               sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "7BBj6m\u0015h\u0014*\u0019j\u0006a\u0002p=e\u0004v\u0019|J$=e\u0004v\u0019|Pg\u0011j\u001ek\u0004$\u0012aPm\u001er\u0015v\u0004a\u0014%"
               )
            );
         }

         if (i != j) {
            sprhua sprhua = asprhua1[i];
            asprhua1[i] = asprhua1[j];
            asprhua1[j] = sprhua;
            sprhua = asprhua2[i];
            asprhua2[i] = asprhua2[j];
            asprhua2[j] = sprhua;
         }

         for (int k1 = j = i + 1; k1 < this.spr_u2026_; k1 = ++j) {
            if (asprhua1[j].spr_u2444__u2020_/* $VF was: spr⑄† */(this.spr_u2026_ - 1 - i)) {
               asprhua1[j].spr_u2023__u2042_/* $VF was: spr‣⁂ */(asprhua1[i]);
               asprhua2[j].spr_u2023__u2042_/* $VF was: spr‣⁂ */(asprhua2[i]);
            }
         }
      }

      int k;
      for (int l1 = i = this.spr_u2026_ - 1; l1 > 0; l1 = --i) {
         for (int i2 = k = i - 1; i2 >= 0; i2 = --k) {
            if (asprhua1[k].spr_u2444__u2020_/* $VF was: spr⑄† */(this.spr_u2026_ - 1 - i)) {
               asprhua1[k].spr_u2023__u2042_/* $VF was: spr‣⁂ */(asprhua1[i]);
               asprhua2[k].spr_u2023__u2042_/* $VF was: spr‣⁂ */(asprhua2[i]);
            }
         }
      }

      return asprhua2;
   }
}
