package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprbzja;
import com.spire.presentation.packages.sprcqq;
import com.spire.presentation.packages.sprdz;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.sprfeka;
import com.spire.presentation.packages.sprgy;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprmba;
import com.spire.presentation.packages.sprmcs;
import com.spire.presentation.packages.sprplc;
import com.spire.presentation.packages.sprqq;
import com.spire.presentation.packages.sprqtq;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtq;
import com.spire.presentation.packages.sprueka;
import com.spire.presentation.packages.sprufka;
import com.spire.presentation.packages.sprvrx;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.spryra;
import com.spire.presentation.packages.sprzfka;
import java.util.Comparator;
import java.util.Iterator;

@sprrsa
public class sprefka<TKey, TValue> implements sprtq<TKey, TValue>, sprgy<sprueka<TKey, TValue>>, sprqq<sprueka<TKey, TValue>> {
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private sprueka[] spr_u203C_;
   private static final int spr_u201D_ = 4;
   private Comparator<TKey> spr_u2031_;

   @Override
   public void spr_u257A__u00AC_/* $VF was: spr╺¬ */(TKey object, TValue object1) {
      if (object == null) {
         throw new sprkyja("key");
      }

      this.spr_u251A__u251F_/* $VF was: spr┚┟ */((TKey)object, (TValue)object1, true);
   }

   public int spr_u2591__u251F_/* $VF was: spr░┟ */(TKey object) {
      if (object == null) {
         throw new sprkyja("key");
      }

      int i = 0;

      try {
         i = this.spr_u25D0__u251F_/* $VF was: spr◐┟ */((TKey)object);
      } catch (sprcqq sprcqq) {
         throw new spreica();
      }

      return i | i >> 31;
   }

   public int spr_u3020__u2526_/* $VF was: spr〠┦ */(TValue object) {
      if (this.spr_u2018_ == 0) {
         return -1;
      }

      int i;
      for (int j = i = 0; j < this.spr_u2018_; j = ++i) {
         sprueka sprueka = this.spr_u203C_[i].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(object, sprueka.spr_u2540_/* $VF was: spr╀ */())) {
            return i;
         }
      }

      return -1;
   }

   public spryra spr_u222B__u2525_/* $VF was: spr∫┥ */() {
      return new sprzfka<>(this, 2);
   }

   @Override
   public boolean spr_u215F__u00AC_/* $VF was: spr⅟¬ */(TKey object) {
      if (object == null) {
         throw new sprkyja("key");
      } else {
         return this.spr_u25D0__u251F_/* $VF was: spr◐┟ */((TKey)object) >= 0;
      }
   }

   public sprefka(sprtq<TKey, TValue> sprtq) {
      this(sprtq, null);
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      if (this.spr_u2018_ < (int)(this.spr_u203C_.length * 0.9)) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u2018_);
      }
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      sprueka[] asprueka = this.spr_u203C_;
      int j = this.size();
      if (i >= 0 && i < j) {
         sprefka sprefka;
         if (i != j - 1) {
            sprefka = this;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprueka), i + 1, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprueka), i, j - 1 - i);
         } else {
            asprueka[i] = null;
            sprefka = this;
         }

         sprefka.spr_u2018_--;
         this.spr_u2020_++;
      } else {
         throw new sprawja(sprmcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("IuD~X;OnT;O}\u0000iAuG~"));
      }
   }

   public TValue spr_u244A__u2447__uFEFF__u2014_/* $VF was: spr⑊⑇﻿— */(int i) {
      if (i >= 0 && i < this.size()) {
         return (TValue)this.spr_u203C_[i].spr_u2540_/* $VF was: spr╀ */();
      } else {
         throw new sprawja(sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("/#\u0002(\u001em\t8\u0012m\t+F?\u0007#\u0001("));
      }
   }

   @Override
   public void spr_u2545__u00AC_/* $VF was: spr╅¬ */(TKey object, TValue object1) {
      if (object == null) {
         throw new sprkyja("key");
      }

      this.spr_u251A__u251F_/* $VF was: spr┚┟ */((TKey)object, (TValue)object1, false);
   }

   @Override
   public boolean spr_u257B__u00AC_/* $VF was: spr╻¬ */(TKey object, Object[] aobject) {
      if (object == null) {
         throw new sprkyja("key");
      } else {
         int i;
         if ((i = this.spr_u25D0__u251F_/* $VF was: spr◐┟ */((TKey)object)) >= 0) {
            aobject[0] = this.spr_u203C_[i].spr_u2540_/* $VF was: spr╀ */();
            return true;
         } else {
            aobject[0] = null;
            return false;
         }
      }
   }

   public sprdz<TKey> spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      return new sprufka<>(this);
   }

   public sprefka() {
      this(4, null);
   }

   public sprefka(Comparator<TKey> comparator) {
      this(4, comparator);
   }

   @sprtea
   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      if (this.size() != 0) {
         if (null == sprvvja) {
            throw new sprkyja();
         }

         if (i < 0) {
            throw new sprawja();
         }

         if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
            throw new sprquha(sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007?\u0014,\u001fm\u000f>F \u0013!\u0012$K)\u000f \u0003#\u0015$\t#\u0007!"));
         }

         if (i >= sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */()) {
            throw new sprkyja(sprmcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("zRiAbiuD~X;Ih\u0000|R~AoEi\u0000oHzN;Oi\u0000~QnAw\u0000oO;AiRzY5l~N|Ts"));
         }

         if (this.size() > sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i) {
            throw new sprkyja(
               sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0003\t9F(\b\"\u0013*\u000em\u0015=\u0007.\u0003m\u000f#F,\u0014?\u00074F+\u0014\"\u000bm\u0007?\u0014,\u001f\u0004\b)\u00035F9\tm\u0003#\u0002m\t+F,\u0014?\u00074"
               )
            );
         }

         sprmba sprmbax = this.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
         int j = i;

         for (sprmba sprmbax__local174_22 = sprmbax; sprmbax__local174_22.hasNext(); j++) {
            sprjgga.spr_u232E__u203B__uFEFF__u2014_/* $VF was: spr⌮※﻿— */(sprvvja, ((sprueka)sprmbax__local174_22.next()).spr_u215C__u2530_/* $VF was: spr⅜┰ */(), j);
            sprmbax__local174_22 = sprmbax__local174_22;
         }
      }
   }

   public void spr_u2031__u251E_/* $VF was: spr‱┞ */(sprueka<TKey, TValue> sprueka) {
      this.spr_u2545__u00AC_/* $VF was: spr╅¬ */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */(), (TValue)sprueka.spr_u2540_/* $VF was: spr╀ */());
   }

   public sprdz<TValue> spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new sprfeka<>(this);
   }

   @Override
   public TValue spr_u2447__u00A9_/* $VF was: spr⑇© */(TKey object) {
      if (object == null) {
         throw new sprkyja("key");
      } else {
         int i;
         if ((i = this.spr_u25D0__u251F_/* $VF was: spr◐┟ */((TKey)object)) >= 0) {
            return (TValue)this.spr_u203C_[i].spr_u2540_/* $VF was: spr╀ */();
         } else {
            throw new sprbzja();
         }
      }
   }

   @Override
   public int size() {
      return this.spr_u2018_;
   }

   public Comparator<TKey> spr_u2109__u2525_/* $VF was: spr℉┥ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u250F__u00A9_/* $VF was: spr┏© */(TKey object) {
      if (object == null) {
         throw new sprkyja("key");
      } else {
         int i;
         if ((i = this.spr_u2591__u251F_/* $VF was: spr░┟ */((TKey)object)) >= 0) {
            this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
            return true;
         } else {
            return false;
         }
      }
   }

   public sprefka(sprtq<TKey, TValue> sprtq, Comparator<TKey> comparator) {
      if (sprtq == null) {
         throw new sprkyja(sprmcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("DrCoItNzRb"));
      }

      this.spr_u2019__u2447__uFEFF__u2014_/* $VF was: spr’⑇﻿— */(comparator, sprtq.size(), true);
      Iterator iterator;
      Iterator iterator1 = iterator = sprtq.iterator();

      while (iterator1.hasNext()) {
         sprueka sprueka = (sprueka)iterator.next();
         iterator1 = iterator;
         this.spr_u2545__u00AC_/* $VF was: spr╅¬ */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */(), (TValue)sprueka.spr_u2540_/* $VF was: spr╀ */());
      }
   }

   @sprtea
   public boolean spr_u21AE__u251E_/* $VF was: spr↮┞ */(sprueka<TKey, TValue> sprueka) {
      int i;
      if ((i = this.spr_u25D0__u251F_/* $VF was: spr◐┟ */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */())) >= 0
         && sprqtq.<sprueka>spr_u2592__u2534_/* $VF was: spr▒┴ */().compare(this.spr_u203C_[i].spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprueka.spr_u215C__u2530_/* $VF was: spr⅜┰ */()) == 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         return true;
      } else {
         return false;
      }
   }

   @sprtea
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return false;
   }

   @Override
   public sprmba<sprueka<TKey, TValue>> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      sprvrx sprvrx = new sprvrx();

      int i;
      for (int j = i = 0; j < this.spr_u2018_; j = i) {
         sprueka sprueka = this.spr_u203C_[i].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         Object object = sprueka.spr_u2447_/* $VF was: spr⑇ */();
         i++;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprueka<>(object, sprueka.spr_u2540_/* $VF was: spr╀ */()));
      }

      return sprvrx.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public sprefka(int i) {
      this(i, null);
   }

   @sprtea
   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public sprefka(int i, Comparator<TKey> comparator) {
      if (i < 0) {
         throw new sprawja(sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\b$\u0012$\u0007!%,\u0016,\u0005$\u00124"));
      }

      sprefka sprefka;
      if (i == 0) {
         sprefka = this;
         this.spr_u2026_ = 0;
      } else {
         sprefka = this;
         this.spr_u2026_ = 4;
      }

      sprefka.spr_u2019__u2447__uFEFF__u2014_/* $VF was: spr’⑇﻿— */(comparator, i, true);
   }

   @sprtea
   public Object spr_u2557__u2525_/* $VF was: spr╗┥ */() {
      return this;
   }

   @Override
   public void clear() {
      this.spr_u2018_ = 0;
      this.spr_u2020_++;
   }

   @sprtea
   public boolean spr_u2502__u251E_/* $VF was: spr│┞ */(sprueka<TKey, TValue> sprueka) {
      int i;
      return (i = this.spr_u25D0__u251F_/* $VF was: spr◐┟ */((TKey)sprueka.spr_u2447_/* $VF was: spr⑇ */())) >= 0
         ? sprqtq.<sprueka>spr_u2592__u2534_/* $VF was: spr▒┴ */().compare(this.spr_u203C_[i].spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprueka.spr_u215C__u2530_/* $VF was: spr⅜┰ */()) == 0
         : false;
   }

   public void spr_u2505__u251E_/* $VF was: spr┅┞ */(sprueka<TKey, TValue>[] asprueka, int i) {
      if (this.size() != 0) {
         if (null == asprueka) {
            throw new sprkyja();
         }

         if (i < 0) {
            throw new sprawja();
         }

         if (i >= asprueka.length) {
            throw new sprkyja(sprmcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("zRiAbiuD~X;Ih\u0000|R~AoEi\u0000oHzN;Oi\u0000~QnAw\u0000oO;AiRzY5l~N|Ts"));
         }

         if (this.size() > asprueka.length - i) {
            throw new sprkyja(
               sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0003\t9F(\b\"\u0013*\u000em\u0015=\u0007.\u0003m\u000f#F,\u0014?\u00074F+\u0014\"\u000bm\u0007?\u0014,\u001f\u0004\b)\u00035F9\tm\u0003#\u0002m\t+F,\u0014?\u00074"
               )
            );
         }

         int j = i;

         Iterator iterator;
         for (Iterator iterator1 = iterator = this.iterator(); iterator1.hasNext(); j++) {
            ((sprueka)iterator.next()).spr_u25A8__u2447__uFEFF__u2014_/* $VF was: spr▨⑇﻿— */(asprueka[j]);
            iterator1 = iterator;
         }
      }
   }

   public TKey spr_u25A0__u2446__uFEFF__u2014_/* $VF was: spr■⑆﻿— */(int i) {
      if (i >= 0 && i < this.size()) {
         return (TKey)this.spr_u203C_[i].spr_u2447_/* $VF was: spr⑇ */();
      } else {
         throw new sprawja(sprmcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("iuD~X;OnT;O}\u0000iAuG~"));
      }
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      int j = this.spr_u203C_.length;
      if (this.spr_u2018_ > i) {
         throw new sprawja(sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005,\u0016,\u0005$\u00124F9\t\"F>\u000b,\n!"));
      }

      if (i == 0) {
         sprueka[] asprueka3 = new sprueka[0];
         boolean flag = true;
         this.spr_u203C_ = asprueka3;
      } else if (i >= this.spr_u2018_) {
         sprueka[] asprueka1;
         sprueka[] asprueka2 = asprueka1 = sprjgga.spr_u215A__u2042__uFEFF__u2014_/* $VF was: spr⅚⁂﻿— */(sprueka.class, i);
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprueka1), 0, this.spr_u2018_);
         this.spr_u203C_ = asprueka2;
      } else {
         if (i > j) {
            sprueka[] asprueka;
            sprueka[] asprueka4 = asprueka = sprjgga.spr_u215A__u2042__uFEFF__u2014_/* $VF was: spr⅚⁂﻿— */(sprueka.class, i);
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprueka), 0, j);
            this.spr_u203C_ = asprueka4;
         }
      }
   }

   @sprtea
   public boolean spr_u2555__u2525_/* $VF was: spr╕┥ */() {
      return false;
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(TValue object) {
      return this.spr_u3020__u2526_/* $VF was: spr〠┦ */((TValue)object) >= 0;
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u203C_.length;
   }

   public static int spr_u2157__u2446__uFEFF__u2014_(sprefka arg0) {
      return arg0.spr_u2020_;
   }

   private int spr_u25D0__u251F_(TKey arg0) {
      com.spire.presentation.packages.sprueka[] recoveredValue0 = ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_;
      com.spire.presentation.packages.sprueka[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprefka)(this)).size();
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 != 0) {
         int recoveredValue4 = 0;
         int recoveredValue5 = (recoveredValue3 - 1);
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = (int)(recoveredValue4);
         int recoveredValue8 = (int)(recoveredValue6);
         looprecoveredValue9: while (true) {
            if (recoveredValue7 > recoveredValue8) {
               int recoveredValue10 = (recoveredValue7 ^ -1);
               return (int)(recoveredValue10);
            } else {
               int recoveredValue11 = (recoveredValue7 + recoveredValue8);
               int recoveredValue12 = (recoveredValue11 >> 1);
               int recoveredValue13 = recoveredValue12;
               java.util.Comparator recoveredValue14 = ((com.spire.presentation.packages.sprefka)(this)).spr_u2031_;
               com.spire.presentation.packages.sprueka recoveredValue15 = recoveredValue1[recoveredValue13];
               java.lang.Object recoveredValue16 = ((com.spire.presentation.packages.sprueka)(recoveredValue15)).spr_u2447_();
               int recoveredValue17 = ((java.util.Comparator)(recoveredValue14)).compare((java.lang.Object)(recoveredValue16), (java.lang.Object)(arg0));
               int recoveredValue18 = recoveredValue17;
               if (recoveredValue17 != 0) {
                  if (recoveredValue18 >= 0) {
                     int recoveredValue19 = (recoveredValue13 - 1);
                     int recoveredValue20 = recoveredValue19;
                     int recoveredValue21 = (int)(recoveredValue7);
                     int recoveredValue22 = (int)(recoveredValue20);
                     recoveredValue7 = recoveredValue21;
                     recoveredValue8 = recoveredValue22;
                     continue looprecoveredValue9;
                  } else {
                     int recoveredValue23 = (recoveredValue13 + 1);
                     int recoveredValue24 = recoveredValue23;
                     int recoveredValue25 = (int)(recoveredValue24);
                     int recoveredValue26 = (int)(recoveredValue8);
                     recoveredValue7 = recoveredValue25;
                     recoveredValue8 = recoveredValue26;
                     continue looprecoveredValue9;
                  }
               } else {
                  return (int)(recoveredValue13);
               }
            }
         }
      } else {
         return (int)(-1);
      }
   }

   private void spr_u251A__u251F_(TKey arg0, TValue arg1, boolean arg2) {
      if (arg0 == null) {
         throw new sprkyja(sprmcs.spr_u2156__u201C_("NnLw\u0000pEb"));
      } else {
         sprueka[] var4 = this.spr_u203C_;
         int var5 = -1;

         try {
            var5 = this.spr_u25D0__u251F_(arg0);
         } catch (sprcqq var7) {
            throw new spreica();
         }

         if (var5 >= 0) {
            if (!arg2) {
               throw new sprquha(sprplc.spr_u2156__u201C_("\u0003!\u0003 \u0003#\u0012m\u0007!\u0014(\u0007)\u001fm\u00035\u000f>\u0012>"));
            } else {
               var4[var5] = new sprueka(arg0, arg1);
               ++this.spr_u2020_;
            }
         } else if ((var5 = ~var5) > this.spr_u232D__u2507_() + 1) {
            Object[] var10002 = new Object[7];
            boolean var10004 = true;
            var10002[0] = sprmcs.spr_u2156__u201C_("stRoE\u007flrSo\u001a!IuT~RuAw\u0000~RiOi\u00003");
            var10002[1] = arg0;
            var10002[2] = sprplc.spr_u2156__u201C_("Jm");
            var10002[3] = arg1;
            var10002[4] = sprmcs.spr_u2156__u201C_("\t;Ao\u0000@");
            var10002[5] = var5;
            var10002[6] = "]";
            throw new sprcqq(sprraia.spr_u2531__u21C6__uFEFF__u2014_(var10002));
         } else {
            this.spr_u2120__u2526_(this.size() + 1, var5);
            this.spr_u203C_[var5] = new sprueka(arg0, arg1);
            ++this.spr_u2018_;
            ++this.spr_u2020_;
         }
      }
   }

   @Override
   public sprtca<sprueka<TKey, TValue>> iterator() { return this.spr_u222D__u00AC_(); }

   public static void spr_u253D__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprefka arg0, com.spire.presentation.packages.sprvvja arg1, int arg2, int arg3) {
      arg0.spr_u2502__u251F_((com.spire.presentation.packages.sprvvja)(arg1), (int)(arg2), (int)(arg3));
      return;
   }


    public static  sprueka[] spr_u2594__u2446__uFEFF__u2014_(sprefka arg0) {
        return arg0.spr_u203C_;
    }

   private void spr_u2502__u251F_(com.spire.presentation.packages.sprvvja arg0, int arg1, int arg2) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("arr")));
         throw recoveredValue2;
      }
      if (arg1 < 0) {
         com.spire.presentation.packages.sprawja recoveredValue5 = new com.spire.presentation.packages.sprawja((java.lang.String)(("i")));
         throw recoveredValue5;
      } else {
         int recoveredValue6 = ((com.spire.presentation.packages.sprefka)(this)).size();
         int recoveredValue7 = (arg1 + recoveredValue6);
         int recoveredValue8 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2031__u2013_();
         if (!(recoveredValue7 <= recoveredValue8)) {
            com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)(("i")));
            throw recoveredValue11;
         }
         com.spire.presentation.packages.sprzfka recoveredValue13 = new com.spire.presentation.packages.sprzfka((com.spire.presentation.packages.sprefka)(this), (int)(arg2));
         com.spire.presentation.packages.sprzfka recoveredValue14 = recoveredValue13;
         int recoveredValue15 = (int)(arg1);
         com.spire.presentation.packages.sprzfka recoveredValue16 = (com.spire.presentation.packages.sprzfka)(recoveredValue13);
         looprecoveredValue17: while (true) {
            boolean recoveredValue18 = ((com.spire.presentation.packages.sprtca)(recoveredValue16)).hasNext();
            if ((recoveredValue18 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue19 = ((com.spire.presentation.packages.sprtca)(recoveredValue14)).next();
               com.spire.presentation.packages.sprjgga.spr_u232E__u203B__uFEFF__u2014_((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue19), (int)(recoveredValue15));
               int recoveredValue20 = recoveredValue15 + (1);
               int recoveredValue21 = (int)(recoveredValue20);
               com.spire.presentation.packages.sprzfka recoveredValue22 = (com.spire.presentation.packages.sprzfka)(recoveredValue14);
               recoveredValue15 = recoveredValue21;
               recoveredValue16 = recoveredValue22;
               continue looprecoveredValue17;
            }
         }
      }
   }

   private void spr_u2019__u2447__uFEFF__u2014_(java.util.Comparator<TKey> arg0, int arg1, boolean arg2) {
      if (arg0 != null) {
         ((com.spire.presentation.packages.sprefka)(this)).spr_u2031_ = arg0;
         if ((arg2 ? 1 : 0) != 0) {
            java.lang.Class recoveredValue0 = com.spire.presentation.packages.sprueka.class;
            java.lang.Object[] recoveredValue1 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue0), (int)(arg1));
            com.spire.presentation.packages.sprueka[] recoveredValue2 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue1));
            ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue2;
            ((com.spire.presentation.packages.sprefka)(this)).spr_u2018_ = 0;
            ((com.spire.presentation.packages.sprefka)(this)).spr_u2020_ = 0;
            return;
         } else {
            int recoveredValue3 = ((com.spire.presentation.packages.sprefka)(this)).spr_u2026_;
            if (arg1 >= recoveredValue3) {
               java.lang.Class recoveredValue4 = com.spire.presentation.packages.sprueka.class;
               java.lang.Object[] recoveredValue5 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue4), (int)(arg1));
               com.spire.presentation.packages.sprueka[] recoveredValue6 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue5));
               ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue6;
               ((com.spire.presentation.packages.sprefka)(this)).spr_u2018_ = 0;
               ((com.spire.presentation.packages.sprefka)(this)).spr_u2020_ = 0;
               return;
            } else {
               int recoveredValue7 = ((com.spire.presentation.packages.sprefka)(this)).spr_u2026_;
               int recoveredValue8 = recoveredValue7;
               java.lang.Class recoveredValue9 = com.spire.presentation.packages.sprueka.class;
               java.lang.Object[] recoveredValue10 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue9), (int)(recoveredValue8));
               com.spire.presentation.packages.sprueka[] recoveredValue11 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue10));
               ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue11;
               ((com.spire.presentation.packages.sprefka)(this)).spr_u2018_ = 0;
               ((com.spire.presentation.packages.sprefka)(this)).spr_u2020_ = 0;
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprqtq recoveredValue12 = com.spire.presentation.packages.sprqtq.spr_u2592__u2534_();
         com.spire.presentation.packages.sprqtq recoveredValue13 = recoveredValue12;
         ((com.spire.presentation.packages.sprefka)(this)).spr_u2031_ = recoveredValue13;
         if ((arg2 ? 1 : 0) != 0) {
            java.lang.Class recoveredValue14 = com.spire.presentation.packages.sprueka.class;
            java.lang.Object[] recoveredValue15 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue14), (int)(arg1));
            com.spire.presentation.packages.sprueka[] recoveredValue16 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue15));
            ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue16;
            ((com.spire.presentation.packages.sprefka)(this)).spr_u2018_ = 0;
            ((com.spire.presentation.packages.sprefka)(this)).spr_u2020_ = 0;
            return;
         } else {
            int recoveredValue17 = ((com.spire.presentation.packages.sprefka)(this)).spr_u2026_;
            if (arg1 >= recoveredValue17) {
               java.lang.Class recoveredValue18 = com.spire.presentation.packages.sprueka.class;
               java.lang.Object[] recoveredValue19 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue18), (int)(arg1));
               com.spire.presentation.packages.sprueka[] recoveredValue20 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue19));
               ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue20;
               ((com.spire.presentation.packages.sprefka)(this)).spr_u2018_ = 0;
               ((com.spire.presentation.packages.sprefka)(this)).spr_u2020_ = 0;
               return;
            } else {
               int recoveredValue21 = ((com.spire.presentation.packages.sprefka)(this)).spr_u2026_;
               int recoveredValue22 = recoveredValue21;
               java.lang.Class recoveredValue23 = com.spire.presentation.packages.sprueka.class;
               java.lang.Object[] recoveredValue24 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue23), (int)(recoveredValue22));
               com.spire.presentation.packages.sprueka[] recoveredValue25 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue24));
               ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue25;
               ((com.spire.presentation.packages.sprefka)(this)).spr_u2018_ = 0;
               ((com.spire.presentation.packages.sprefka)(this)).spr_u2020_ = 0;
               return;
            }
         }
      }
   }

   private void spr_u2120__u2526_(int arg0, int arg1) {
      com.spire.presentation.packages.sprueka[] recoveredValue0 = ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_;
      com.spire.presentation.packages.sprueka[] recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = null;
      int recoveredValue3 = ((com.spire.presentation.packages.sprefka)(this)).spr_u232D__u2507_();
      int recoveredValue4 = recoveredValue3;
      if (arg1 < 0) {
         int recoveredValue5 = 0;
         if (arg0 <= recoveredValue4) {
            if (!(recoveredValue2 == null)) {
               if (recoveredValue5 == 0) {
                  com.spire.presentation.packages.sprvvja recoveredValue6 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                  com.spire.presentation.packages.sprvvja recoveredValue7 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                  int recoveredValue8 = ((com.spire.presentation.packages.sprefka)(this)).size();
                  com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue6), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue7), (int)(0), (int)(recoveredValue8));
                  ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                  return;
               } else {
                  int recoveredValue9 = arg1;
                  if (arg1 <= 0) {
                     int recoveredValue10 = ((com.spire.presentation.packages.sprefka)(this)).size();
                     int recoveredValue11 = (recoveredValue10 - arg1);
                     int recoveredValue12 = recoveredValue11;
                     if (recoveredValue11 <= 0) {
                        ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                        return;
                     } else {
                        com.spire.presentation.packages.sprvvja recoveredValue13 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                        com.spire.presentation.packages.sprvvja recoveredValue14 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                        int recoveredValue15 = (arg1 + 1);
                        com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue13), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue14), (int)(recoveredValue15), (int)(recoveredValue12));
                        ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprvvja recoveredValue16 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     com.spire.presentation.packages.sprvvja recoveredValue17 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                     com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue16), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue17), (int)(0), (int)(recoveredValue9));
                     int recoveredValue18 = ((com.spire.presentation.packages.sprefka)(this)).size();
                     int recoveredValue19 = (recoveredValue18 - arg1);
                     int recoveredValue20 = recoveredValue19;
                     if (recoveredValue19 <= 0) {
                        ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                        return;
                     } else {
                        com.spire.presentation.packages.sprvvja recoveredValue21 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                        com.spire.presentation.packages.sprvvja recoveredValue22 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                        int recoveredValue23 = (arg1 + 1);
                        com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue21), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue22), (int)(recoveredValue23), (int)(recoveredValue20));
                        ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                        return;
                     }
                  }
               }
            }
            if (recoveredValue5 == 0) {
               return;
            } else {
               com.spire.presentation.packages.sprvvja recoveredValue24 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
               com.spire.presentation.packages.sprvvja recoveredValue25 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
               int recoveredValue26 = (arg1 + 1);
               int recoveredValue27 = ((com.spire.presentation.packages.sprefka)(this)).size();
               int recoveredValue28 = (recoveredValue27 - arg1);
               com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue24), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue25), (int)(recoveredValue26), (int)(recoveredValue28));
               return;
            }
         } else {
            if (arg0 != 1) {
               java.lang.Class recoveredValue29 = com.spire.presentation.packages.sprueka.class;
               int recoveredValue30 = (arg0 - 1);
               int recoveredValue31 = (recoveredValue30 << 1);
               java.lang.Object[] recoveredValue32 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue29), (int)(recoveredValue31));
               com.spire.presentation.packages.sprueka[] recoveredValue33 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue32));
               com.spire.presentation.packages.sprueka[] recoveredValue34 = recoveredValue33;
               if (!(recoveredValue34 == null)) {
                  if (recoveredValue5 == 0) {
                     com.spire.presentation.packages.sprvvja recoveredValue35 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     com.spire.presentation.packages.sprvvja recoveredValue36 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue34));
                     int recoveredValue37 = ((com.spire.presentation.packages.sprefka)(this)).size();
                     com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue35), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue36), (int)(0), (int)(recoveredValue37));
                     ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue34;
                     return;
                  } else {
                     int recoveredValue38 = arg1;
                     if (arg1 <= 0) {
                        int recoveredValue39 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        int recoveredValue40 = (recoveredValue39 - arg1);
                        int recoveredValue41 = recoveredValue40;
                        if (recoveredValue40 <= 0) {
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue34;
                           return;
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue42 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue43 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue34));
                           int recoveredValue44 = (arg1 + 1);
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue42), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue43), (int)(recoveredValue44), (int)(recoveredValue41));
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue34;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvvja recoveredValue45 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                        com.spire.presentation.packages.sprvvja recoveredValue46 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue34));
                        com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue45), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue46), (int)(0), (int)(recoveredValue38));
                        int recoveredValue47 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        int recoveredValue48 = (recoveredValue47 - arg1);
                        int recoveredValue49 = recoveredValue48;
                        if (recoveredValue48 <= 0) {
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue34;
                           return;
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue50 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue51 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue34));
                           int recoveredValue52 = (arg1 + 1);
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue50), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue51), (int)(recoveredValue52), (int)(recoveredValue49));
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue34;
                           return;
                        }
                     }
                  }
               }
               if (recoveredValue5 == 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprvvja recoveredValue53 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                  com.spire.presentation.packages.sprvvja recoveredValue54 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                  int recoveredValue55 = (arg1 + 1);
                  int recoveredValue56 = ((com.spire.presentation.packages.sprefka)(this)).size();
                  int recoveredValue57 = (recoveredValue56 - arg1);
                  com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue53), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue54), (int)(recoveredValue55), (int)(recoveredValue57));
                  return;
               }
            } else {
               java.lang.Class recoveredValue58 = com.spire.presentation.packages.sprueka.class;
               ((com.spire.presentation.packages.sprefka)(this)).spr_u2026_ = 4;
               int recoveredValue59 = ((com.spire.presentation.packages.sprefka)(this)).spr_u2026_;
               java.lang.Object[] recoveredValue60 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue58), (int)(recoveredValue59));
               com.spire.presentation.packages.sprueka[] recoveredValue61 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue60));
               com.spire.presentation.packages.sprueka[] recoveredValue62 = recoveredValue61;
               if (!(recoveredValue61 == null)) {
                  if (recoveredValue5 == 0) {
                     com.spire.presentation.packages.sprvvja recoveredValue63 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     com.spire.presentation.packages.sprvvja recoveredValue64 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue62));
                     int recoveredValue65 = ((com.spire.presentation.packages.sprefka)(this)).size();
                     com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue63), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue64), (int)(0), (int)(recoveredValue65));
                     ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue62;
                     return;
                  } else {
                     int recoveredValue66 = arg1;
                     if (arg1 <= 0) {
                        int recoveredValue67 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        int recoveredValue68 = (recoveredValue67 - arg1);
                        int recoveredValue69 = recoveredValue68;
                        if (recoveredValue68 <= 0) {
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue62;
                           return;
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue70 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue71 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue62));
                           int recoveredValue72 = (arg1 + 1);
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue70), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue71), (int)(recoveredValue72), (int)(recoveredValue69));
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue62;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvvja recoveredValue73 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                        com.spire.presentation.packages.sprvvja recoveredValue74 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue62));
                        com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue73), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue74), (int)(0), (int)(recoveredValue66));
                        int recoveredValue75 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        int recoveredValue76 = (recoveredValue75 - arg1);
                        int recoveredValue77 = recoveredValue76;
                        if (recoveredValue76 <= 0) {
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue62;
                           return;
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue78 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue79 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue62));
                           int recoveredValue80 = (arg1 + 1);
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue78), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue79), (int)(recoveredValue80), (int)(recoveredValue77));
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue62;
                           return;
                        }
                     }
                  }
               }
               if (recoveredValue5 == 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprvvja recoveredValue81 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                  com.spire.presentation.packages.sprvvja recoveredValue82 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                  int recoveredValue83 = (arg1 + 1);
                  int recoveredValue84 = ((com.spire.presentation.packages.sprefka)(this)).size();
                  int recoveredValue85 = (recoveredValue84 - arg1);
                  com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue81), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue82), (int)(recoveredValue83), (int)(recoveredValue85));
                  return;
               }
            }
         }
      } else {
         int recoveredValue86 = ((com.spire.presentation.packages.sprefka)(this)).size();
         if (arg1 >= recoveredValue86) {
            int recoveredValue87 = 0;
            if (arg0 <= recoveredValue4) {
               if (!(recoveredValue2 == null)) {
                  if (recoveredValue87 == 0) {
                     com.spire.presentation.packages.sprvvja recoveredValue88 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     com.spire.presentation.packages.sprvvja recoveredValue89 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                     int recoveredValue90 = ((com.spire.presentation.packages.sprefka)(this)).size();
                     com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue88), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue89), (int)(0), (int)(recoveredValue90));
                     ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                     return;
                  } else {
                     int recoveredValue91 = arg1;
                     if (arg1 <= 0) {
                        int recoveredValue92 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        int recoveredValue93 = (recoveredValue92 - arg1);
                        int recoveredValue94 = recoveredValue93;
                        if (recoveredValue93 <= 0) {
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                           return;
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue95 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue96 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                           int recoveredValue97 = (arg1 + 1);
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue95), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue96), (int)(recoveredValue97), (int)(recoveredValue94));
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvvja recoveredValue98 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                        com.spire.presentation.packages.sprvvja recoveredValue99 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                        com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue98), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue99), (int)(0), (int)(recoveredValue91));
                        int recoveredValue100 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        int recoveredValue101 = (recoveredValue100 - arg1);
                        int recoveredValue102 = recoveredValue101;
                        if (recoveredValue101 <= 0) {
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                           return;
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue103 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue104 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                           int recoveredValue105 = (arg1 + 1);
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue103), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue104), (int)(recoveredValue105), (int)(recoveredValue102));
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                           return;
                        }
                     }
                  }
               }
               if (recoveredValue87 == 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprvvja recoveredValue106 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                  com.spire.presentation.packages.sprvvja recoveredValue107 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                  int recoveredValue108 = (arg1 + 1);
                  int recoveredValue109 = ((com.spire.presentation.packages.sprefka)(this)).size();
                  int recoveredValue110 = (recoveredValue109 - arg1);
                  com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue106), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue107), (int)(recoveredValue108), (int)(recoveredValue110));
                  return;
               }
            } else {
               if (arg0 != 1) {
                  java.lang.Class recoveredValue111 = com.spire.presentation.packages.sprueka.class;
                  int recoveredValue112 = (arg0 - 1);
                  int recoveredValue113 = (recoveredValue112 << 1);
                  java.lang.Object[] recoveredValue114 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue111), (int)(recoveredValue113));
                  com.spire.presentation.packages.sprueka[] recoveredValue115 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue114));
                  com.spire.presentation.packages.sprueka[] recoveredValue116 = recoveredValue115;
                  if (!(recoveredValue116 == null)) {
                     if (recoveredValue87 == 0) {
                        com.spire.presentation.packages.sprvvja recoveredValue117 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                        com.spire.presentation.packages.sprvvja recoveredValue118 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue116));
                        int recoveredValue119 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue117), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue118), (int)(0), (int)(recoveredValue119));
                        ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue116;
                        return;
                     } else {
                        int recoveredValue120 = arg1;
                        if (arg1 <= 0) {
                           int recoveredValue121 = ((com.spire.presentation.packages.sprefka)(this)).size();
                           int recoveredValue122 = (recoveredValue121 - arg1);
                           int recoveredValue123 = recoveredValue122;
                           if (recoveredValue122 <= 0) {
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue116;
                              return;
                           } else {
                              com.spire.presentation.packages.sprvvja recoveredValue124 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                              com.spire.presentation.packages.sprvvja recoveredValue125 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue116));
                              int recoveredValue126 = (arg1 + 1);
                              com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue124), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue125), (int)(recoveredValue126), (int)(recoveredValue123));
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue116;
                              return;
                           }
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue127 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue128 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue116));
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue127), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue128), (int)(0), (int)(recoveredValue120));
                           int recoveredValue129 = ((com.spire.presentation.packages.sprefka)(this)).size();
                           int recoveredValue130 = (recoveredValue129 - arg1);
                           int recoveredValue131 = recoveredValue130;
                           if (recoveredValue130 <= 0) {
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue116;
                              return;
                           } else {
                              com.spire.presentation.packages.sprvvja recoveredValue132 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                              com.spire.presentation.packages.sprvvja recoveredValue133 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue116));
                              int recoveredValue134 = (arg1 + 1);
                              com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue132), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue133), (int)(recoveredValue134), (int)(recoveredValue131));
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue116;
                              return;
                           }
                        }
                     }
                  }
                  if (recoveredValue87 == 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprvvja recoveredValue135 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     com.spire.presentation.packages.sprvvja recoveredValue136 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     int recoveredValue137 = (arg1 + 1);
                     int recoveredValue138 = ((com.spire.presentation.packages.sprefka)(this)).size();
                     int recoveredValue139 = (recoveredValue138 - arg1);
                     com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue135), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue136), (int)(recoveredValue137), (int)(recoveredValue139));
                     return;
                  }
               } else {
                  java.lang.Class recoveredValue140 = com.spire.presentation.packages.sprueka.class;
                  ((com.spire.presentation.packages.sprefka)(this)).spr_u2026_ = 4;
                  int recoveredValue141 = ((com.spire.presentation.packages.sprefka)(this)).spr_u2026_;
                  java.lang.Object[] recoveredValue142 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue140), (int)(recoveredValue141));
                  com.spire.presentation.packages.sprueka[] recoveredValue143 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue142));
                  com.spire.presentation.packages.sprueka[] recoveredValue144 = recoveredValue143;
                  if (!(recoveredValue143 == null)) {
                     if (recoveredValue87 == 0) {
                        com.spire.presentation.packages.sprvvja recoveredValue145 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                        com.spire.presentation.packages.sprvvja recoveredValue146 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue144));
                        int recoveredValue147 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue145), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue146), (int)(0), (int)(recoveredValue147));
                        ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue144;
                        return;
                     } else {
                        int recoveredValue148 = arg1;
                        if (arg1 <= 0) {
                           int recoveredValue149 = ((com.spire.presentation.packages.sprefka)(this)).size();
                           int recoveredValue150 = (recoveredValue149 - arg1);
                           int recoveredValue151 = recoveredValue150;
                           if (recoveredValue150 <= 0) {
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue144;
                              return;
                           } else {
                              com.spire.presentation.packages.sprvvja recoveredValue152 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                              com.spire.presentation.packages.sprvvja recoveredValue153 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue144));
                              int recoveredValue154 = (arg1 + 1);
                              com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue152), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue153), (int)(recoveredValue154), (int)(recoveredValue151));
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue144;
                              return;
                           }
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue155 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue156 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue144));
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue155), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue156), (int)(0), (int)(recoveredValue148));
                           int recoveredValue157 = ((com.spire.presentation.packages.sprefka)(this)).size();
                           int recoveredValue158 = (recoveredValue157 - arg1);
                           int recoveredValue159 = recoveredValue158;
                           if (recoveredValue158 <= 0) {
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue144;
                              return;
                           } else {
                              com.spire.presentation.packages.sprvvja recoveredValue160 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                              com.spire.presentation.packages.sprvvja recoveredValue161 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue144));
                              int recoveredValue162 = (arg1 + 1);
                              com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue160), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue161), (int)(recoveredValue162), (int)(recoveredValue159));
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue144;
                              return;
                           }
                        }
                     }
                  }
                  if (recoveredValue87 == 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprvvja recoveredValue163 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     com.spire.presentation.packages.sprvvja recoveredValue164 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     int recoveredValue165 = (arg1 + 1);
                     int recoveredValue166 = ((com.spire.presentation.packages.sprefka)(this)).size();
                     int recoveredValue167 = (recoveredValue166 - arg1);
                     com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue163), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue164), (int)(recoveredValue165), (int)(recoveredValue167));
                     return;
                  }
               }
            }
         } else {
            int recoveredValue168 = 1;
            if (arg0 <= recoveredValue4) {
               if (!(recoveredValue2 == null)) {
                  if (recoveredValue168 == 0) {
                     com.spire.presentation.packages.sprvvja recoveredValue169 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     com.spire.presentation.packages.sprvvja recoveredValue170 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                     int recoveredValue171 = ((com.spire.presentation.packages.sprefka)(this)).size();
                     com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue169), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue170), (int)(0), (int)(recoveredValue171));
                     ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                     return;
                  } else {
                     int recoveredValue172 = arg1;
                     if (arg1 <= 0) {
                        int recoveredValue173 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        int recoveredValue174 = (recoveredValue173 - arg1);
                        int recoveredValue175 = recoveredValue174;
                        if (recoveredValue174 <= 0) {
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                           return;
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue176 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue177 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                           int recoveredValue178 = (arg1 + 1);
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue176), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue177), (int)(recoveredValue178), (int)(recoveredValue175));
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvvja recoveredValue179 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                        com.spire.presentation.packages.sprvvja recoveredValue180 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                        com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue179), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue180), (int)(0), (int)(recoveredValue172));
                        int recoveredValue181 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        int recoveredValue182 = (recoveredValue181 - arg1);
                        int recoveredValue183 = recoveredValue182;
                        if (recoveredValue182 <= 0) {
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                           return;
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue184 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue185 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)((java.lang.Object)(recoveredValue2)));
                           int recoveredValue186 = (arg1 + 1);
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue184), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue185), (int)(recoveredValue186), (int)(recoveredValue183));
                           ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = (com.spire.presentation.packages.sprueka[])(recoveredValue2);
                           return;
                        }
                     }
                  }
               }
               if (recoveredValue168 == 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprvvja recoveredValue187 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                  com.spire.presentation.packages.sprvvja recoveredValue188 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                  int recoveredValue189 = (arg1 + 1);
                  int recoveredValue190 = ((com.spire.presentation.packages.sprefka)(this)).size();
                  int recoveredValue191 = (recoveredValue190 - arg1);
                  com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue187), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue188), (int)(recoveredValue189), (int)(recoveredValue191));
                  return;
               }
            } else {
               if (arg0 != 1) {
                  java.lang.Class recoveredValue192 = com.spire.presentation.packages.sprueka.class;
                  int recoveredValue193 = (arg0 - 1);
                  int recoveredValue194 = (recoveredValue193 << 1);
                  java.lang.Object[] recoveredValue195 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue192), (int)(recoveredValue194));
                  com.spire.presentation.packages.sprueka[] recoveredValue196 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue195));
                  com.spire.presentation.packages.sprueka[] recoveredValue197 = recoveredValue196;
                  if (!(recoveredValue197 == null)) {
                     if (recoveredValue168 == 0) {
                        com.spire.presentation.packages.sprvvja recoveredValue198 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                        com.spire.presentation.packages.sprvvja recoveredValue199 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue197));
                        int recoveredValue200 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue198), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue199), (int)(0), (int)(recoveredValue200));
                        ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue197;
                        return;
                     } else {
                        int recoveredValue201 = arg1;
                        if (arg1 <= 0) {
                           int recoveredValue202 = ((com.spire.presentation.packages.sprefka)(this)).size();
                           int recoveredValue203 = (recoveredValue202 - arg1);
                           int recoveredValue204 = recoveredValue203;
                           if (recoveredValue203 <= 0) {
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue197;
                              return;
                           } else {
                              com.spire.presentation.packages.sprvvja recoveredValue205 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                              com.spire.presentation.packages.sprvvja recoveredValue206 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue197));
                              int recoveredValue207 = (arg1 + 1);
                              com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue205), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue206), (int)(recoveredValue207), (int)(recoveredValue204));
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue197;
                              return;
                           }
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue208 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue209 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue197));
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue208), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue209), (int)(0), (int)(recoveredValue201));
                           int recoveredValue210 = ((com.spire.presentation.packages.sprefka)(this)).size();
                           int recoveredValue211 = (recoveredValue210 - arg1);
                           int recoveredValue212 = recoveredValue211;
                           if (recoveredValue211 <= 0) {
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue197;
                              return;
                           } else {
                              com.spire.presentation.packages.sprvvja recoveredValue213 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                              com.spire.presentation.packages.sprvvja recoveredValue214 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue197));
                              int recoveredValue215 = (arg1 + 1);
                              com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue213), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue214), (int)(recoveredValue215), (int)(recoveredValue212));
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue197;
                              return;
                           }
                        }
                     }
                  }
                  if (recoveredValue168 == 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprvvja recoveredValue216 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     com.spire.presentation.packages.sprvvja recoveredValue217 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     int recoveredValue218 = (arg1 + 1);
                     int recoveredValue219 = ((com.spire.presentation.packages.sprefka)(this)).size();
                     int recoveredValue220 = (recoveredValue219 - arg1);
                     com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue216), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue217), (int)(recoveredValue218), (int)(recoveredValue220));
                     return;
                  }
               } else {
                  java.lang.Class recoveredValue221 = com.spire.presentation.packages.sprueka.class;
                  ((com.spire.presentation.packages.sprefka)(this)).spr_u2026_ = 4;
                  int recoveredValue222 = ((com.spire.presentation.packages.sprefka)(this)).spr_u2026_;
                  java.lang.Object[] recoveredValue223 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue221), (int)(recoveredValue222));
                  com.spire.presentation.packages.sprueka[] recoveredValue224 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(recoveredValue223));
                  com.spire.presentation.packages.sprueka[] recoveredValue225 = recoveredValue224;
                  if (!(recoveredValue224 == null)) {
                     if (recoveredValue168 == 0) {
                        com.spire.presentation.packages.sprvvja recoveredValue226 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                        com.spire.presentation.packages.sprvvja recoveredValue227 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue225));
                        int recoveredValue228 = ((com.spire.presentation.packages.sprefka)(this)).size();
                        com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue226), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue227), (int)(0), (int)(recoveredValue228));
                        ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue225;
                        return;
                     } else {
                        int recoveredValue229 = arg1;
                        if (arg1 <= 0) {
                           int recoveredValue230 = ((com.spire.presentation.packages.sprefka)(this)).size();
                           int recoveredValue231 = (recoveredValue230 - arg1);
                           int recoveredValue232 = recoveredValue231;
                           if (recoveredValue231 <= 0) {
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue225;
                              return;
                           } else {
                              com.spire.presentation.packages.sprvvja recoveredValue233 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                              com.spire.presentation.packages.sprvvja recoveredValue234 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue225));
                              int recoveredValue235 = (arg1 + 1);
                              com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue233), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue234), (int)(recoveredValue235), (int)(recoveredValue232));
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue225;
                              return;
                           }
                        } else {
                           com.spire.presentation.packages.sprvvja recoveredValue236 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                           com.spire.presentation.packages.sprvvja recoveredValue237 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue225));
                           com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue236), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue237), (int)(0), (int)(recoveredValue229));
                           int recoveredValue238 = ((com.spire.presentation.packages.sprefka)(this)).size();
                           int recoveredValue239 = (recoveredValue238 - arg1);
                           int recoveredValue240 = recoveredValue239;
                           if (recoveredValue239 <= 0) {
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue225;
                              return;
                           } else {
                              com.spire.presentation.packages.sprvvja recoveredValue241 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                              com.spire.presentation.packages.sprvvja recoveredValue242 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue225));
                              int recoveredValue243 = (arg1 + 1);
                              com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue241), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue242), (int)(recoveredValue243), (int)(recoveredValue240));
                              ((com.spire.presentation.packages.sprefka)(this)).spr_u203C_ = recoveredValue225;
                              return;
                           }
                        }
                     }
                  }
                  if (recoveredValue168 == 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprvvja recoveredValue244 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     com.spire.presentation.packages.sprvvja recoveredValue245 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
                     int recoveredValue246 = (arg1 + 1);
                     int recoveredValue247 = ((com.spire.presentation.packages.sprefka)(this)).size();
                     int recoveredValue248 = (recoveredValue247 - arg1);
                     com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue244), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue245), (int)(recoveredValue246), (int)(recoveredValue248));
                     return;
                  }
               }
            }
         }
      }
   }

   public void spr_u3028__u00AC_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprueka recoveredValue0 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprefka)(this)).spr_u2031__u251E_((com.spire.presentation.packages.sprueka)(recoveredValue0));
      return;
   }


   public void spr_u2521__u00AC_(java.lang.Object[] arg0, int arg1) {
      com.spire.presentation.packages.sprueka[] recoveredValue0 = (com.spire.presentation.packages.sprueka[])((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprefka)(this)).spr_u2505__u251E_((com.spire.presentation.packages.sprueka[])(recoveredValue0), (int)(arg1));
      return;
   }


   public boolean spr_u251A__u00AC_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprueka recoveredValue0 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprefka)(this)).spr_u2502__u251E_((com.spire.presentation.packages.sprueka)(recoveredValue0));
      return recoveredValue1;
   }


   public boolean spr_u2527__u00AC_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprueka recoveredValue0 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprefka)(this)).spr_u21AE__u251E_((com.spire.presentation.packages.sprueka)(recoveredValue0));
      return recoveredValue1;
   }


   public java.util.Iterator recoveryBridge$c05f04ef118d() {
      com.spire.presentation.packages.sprmba recoveredValue0 = ((com.spire.presentation.packages.sprefka)(this)).spr_u222D__u00AC_();
      return (java.util.Iterator)(recoveredValue0);
   }

}
