package com.spire.presentation.packages;

import com.spire.presentation.SaveToImageOption;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class sprkhh {
   public spraj spr_uFE3B_;
   public BigInteger spr_u203B_;
   public String spr_u00A7_;
   public sprkhh spr_u2046_;
   public ArrayList<sprkhh> spr_u2122_ = new ArrayList<>();
   public ArrayList<sprco> spr_u2021_;
   public boolean spr_u2022_ = true;
   public int spr_u00AE_;
   public Map<String, sprzl> spr_u00A9_;
   public Boolean spr_u2019_;
   public BigInteger spr_u00B6_;
   private final spruf spr_u201C_;
   public sprzl spr_u2018_;
   public final sprvhh spr_u2020_;
   public boolean spr_u2026_;
   public BigInteger spr_u203C_;
   public String spr_u201D_;
   public sprco spr_u2031_;

   public sprkhh spr_u2518__u232E_/* $VF was: spr┘⌮ */(boolean i, Object object) {
      if (object instanceof sprkhh) {
         return ((sprkhh)object).spr_u2447__u2339_/* $VF was: spr⑇⌹ */((boolean)i);
      } else if (object instanceof sprvhh) {
         return new sprkhh((sprvhh)object).spr_u2447__u2339_/* $VF was: spr⑇⌹ */((boolean)i);
      } else if (object instanceof String) {
         return sproih.spr_u2527__u2339_/* $VF was: spr┧⌹ */((String)object);
      } else {
         throw new IllegalStateException(
            SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("2g\u0006k\u000blG}\b)\u0010{\u0006yG`\u0013l\n)\u000egGk\u0012`\u000bm\u0002{")
         );
      }
   }

   public sprkhh(sprvhh sprvhh) {
      this.spr_u2021_ = new ArrayList<>();
      this.spr_u00A9_ = new HashMap<>();
      this.spr_u201C_ = new sprefh(this);
      this.spr_u2020_ = sprvhh;
   }

   public sprkhh spr_u2530__u2339_/* $VF was: spr┰⌹ */(int i, sprkhh sprkhh) {
      return this.spr_u254B__u232E_/* $VF was: spr╋⌮ */(new sprleh(this, i, sprkhh));
   }

   public sprkhh spr_u2019__u2339_/* $VF was: spr’⌹ */(BigInteger biginteger) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      this.spr_u00B6_ = biginteger;
      return sprkhh;
   }

   public sprkhh spr_u252F__u232E_/* $VF was: spr┯⌮ */() {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u203C_ = null;
      sprkhh.spr_u203B_ = null;
      return sprkhh;
   }

   public sprkhh spr_u21AE__u2339_/* $VF was: spr↮⌹ */(long i) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u203B_ = BigInteger.valueOf(i);
      sprkhh.spr_u203C_ = BigInteger.ZERO;
      return sprkhh;
   }

   public sprkhh spr_u250D__u2339_/* $VF was: spr┍⌹ */(String s) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u201D_ = s + " " + this.spr_u201D_;
      return sprkhh;
   }

   public void spr_u233A__u2339_/* $VF was: spr⌺⌹ */(sprkhh sprkhh, int i, sprueh sprueh) {
      Iterator iterator = sprueh.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) instanceof sprnmh) {
            this.spr_u2153__u232E_/* $VF was: spr⅓⌮ */(sprkhh, (sprnmh)object);
         } else {
            sprkhh sprkhhx = this.spr_u2518__u232E_/* $VF was: spr┘⌮ */(false, object);
            sprkhhx.spr_u00AE_ = i;
            sprkhh.spr_u2122_.add(sprkhhx);
         }
      }
   }

   public sprkhh spr_u253A__u232E_/* $VF was: spr┺⌮ */(String... astring) {
      sprkhh sprkhhx = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      HashSet hashset;
      (hashset = new HashSet()).addAll(Arrays.asList(astring));
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.spr_u2122_.iterator();
      Iterator iterator1 = iterator;

      while (iterator1.hasNext()) {
         sprkhh sprkhhx__local107_17 = (sprkhh)iterator.next();
         iterator1 = iterator;
         arraylist.add(sprkhhx__local107_17.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */().spr_u2339__u2339_/* $VF was: spr⌹⌹ */(hashset.contains(sprkhhx__local107_17.spr_u201D_)));
      }

      sprkhhx.spr_u2122_ = arraylist;
      return sprkhhx;
   }

   public void spr_u2153__u232E_/* $VF was: spr⅓⌮ */(sprkhh sprkhh, sprnmh sprnmh) {
      if (sprnmh.isEmpty()) {
         sprkhh sprkhhx = new sprkhh(sprvhh.spr_u2026_);
         sprkhhx.spr_u00AE_ = sprnmh.spr_u2031_;
         sprkhh.spr_u2122_.add(sprkhhx);
      } else {
         Iterator iterator = sprnmh.iterator();

         while (iterator.hasNext()) {
            Object object;
            if ((object = iterator.next()) instanceof sprueh) {
               this.spr_u233A__u2339_/* $VF was: spr⌺⌹ */(sprkhh, sprnmh.spr_u2031_, (sprueh)object);
            } else {
               sprkhh sprkhhx = this.spr_u2518__u232E_/* $VF was: spr┘⌮ */(true, object);
               sprkhhx.spr_u00AE_ = sprnmh.spr_u2031_;
               sprkhh.spr_u2122_.add(sprkhhx);
            }
         }
      }
   }

   public sprkhh spr_u2517__u2339_/* $VF was: spr┗⌹ */(BigInteger biginteger, BigInteger biginteger1) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u203C_ = biginteger;
      sprkhh.spr_u203B_ = biginteger1;
      return sprkhh;
   }

   public sprkhh spr_u2447__u2339_/* $VF was: spr⑇⌹ */(boolean i) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u2022_ = (boolean)i;
      return sprkhh;
   }

   public sprkhh spr_u257A__u232E_/* $VF was: spr╺⌮ */(boolean i) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u2026_ = (boolean)i;
      return sprkhh;
   }

   public sprkhh spr_u2584__u2339_/* $VF was: spr▄⌹ */(long i, long j, sprco sprco) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u203C_ = BigInteger.valueOf(i);
      sprkhh.spr_u203B_ = BigInteger.valueOf(j);
      sprkhh.spr_u2031_ = sprco;
      return sprkhh;
   }

   public sprkhh spr_u2440__u2339_/* $VF was: spr⑀⌹ */(long i) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u203C_ = BigInteger.valueOf(i);
      sprkhh.spr_u203B_ = null;
      return sprkhh;
   }

   public sprkhh spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return this.spr_u254B__u232E_/* $VF was: spr╋⌮ */(this.spr_u201C_);
   }

   public sprkhh spr_u2540__u2339_/* $VF was: spr╀⌹ */(Object... aobject) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();

      int i;
      for (int l = i = 0; l != aobject.length; l = ++i) {
         Object object;
         if ((object = aobject[i]) instanceof sprnmh) {
            this.spr_u2153__u232E_/* $VF was: spr⅓⌮ */(sprkhh, (sprnmh)object);
         } else if (object instanceof sprueh) {
            this.spr_u233A__u2339_/* $VF was: spr⌺⌹ */(sprkhh, sprkhh.spr_u00AE_, (sprueh)object);
         } else {
            int j;
            if (object.getClass().isArray()) {
               for (int k = j = 0; k < ((Object[])((Object[])object)).length; k = j) {
                  sprkhh.spr_u2122_.add(this.spr_u2518__u232E_/* $VF was: spr┘⌮ */(true, ((Object[])object)[j++]));
               }
            } else {
               sprkhh.spr_u2122_.add(this.spr_u2518__u232E_/* $VF was: spr┘⌮ */(true, object));
            }
         }
      }

      return sprkhh;
   }

   public sprkhh spr_u00A7__u2339_/* $VF was: spr§⌹ */(long i) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u203B_ = BigInteger.valueOf(i);
      sprkhh.spr_u203C_ = BigInteger.valueOf(i);
      return sprkhh;
   }

   public sprkhh spr_u2591__u232E_/* $VF was: spr░⌮ */(sprco... asprco) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u2021_.addAll(Arrays.asList(asprco));
      return sprkhh;
   }

   public sprkhh spr_u2541__u232E_/* $VF was: spr╁⌮ */(sprco sprco) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u2031_ = sprco;
      return sprkhh;
   }

   public sprkhh spr_u2339__u2339_/* $VF was: spr⌹⌹ */(boolean i) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u2019_ = Boolean.valueOf((boolean)i);
      return sprkhh;
   }

   public sprkhh spr_u2103__u232E_/* $VF was: spr℃⌮ */(String s) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u201D_ = s;
      return sprkhh;
   }

   public sprkhh spr_u251E__u232E_/* $VF was: spr┞⌮ */(sprzl sprzl) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u2018_ = sprzl;
      return sprkhh;
   }

   public sprkhh spr_u2534__u2339_/* $VF was: spr┴⌹ */(spraj spraj) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_uFE3B_ = spraj;
      return sprkhh;
   }

   public sprkhh spr_u250A__u2339_/* $VF was: spr┊⌹ */(int i) {
      sprkhh sprkhh = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhh.spr_u00AE_ = i;
      return sprkhh;
   }

   public com.spire.presentation.packages.sprvlh spr_u2535__u2013_() {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      com.spire.presentation.packages.sprvhh recoveredValue4 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2020_;
      com.spire.presentation.packages.sprvhh recoveredValue5 = com.spire.presentation.packages.sprvhh.spr_u00A7_;
      if (((java.lang.Object)(recoveredValue4)) != ((java.lang.Object)(recoveredValue5))) {
         int recoveredValue6 = 0;
         int recoveredValue7 = 0;
         java.util.ArrayList recoveredValue8 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2122_;
         java.util.Iterator recoveredValue9 = ((java.util.ArrayList)(recoveredValue8)).iterator();
         java.util.Iterator recoveredValue10 = recoveredValue9;
         int recoveredValue11 = (int)(recoveredValue3);
         int recoveredValue12 = (int)(recoveredValue6);
         int recoveredValue13 = (int)(recoveredValue7);
         java.util.Iterator recoveredValue14 = (java.util.Iterator)(recoveredValue9);
         looprecoveredValue15: while (true) {
            boolean recoveredValue16 = ((java.util.Iterator)(recoveredValue14)).hasNext();
            if ((recoveredValue16 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprvhh recoveredValue18;
               com.spire.presentation.packages.sprco recoveredValue19;
               int recoveredValue25;
               java.lang.String recoveredValue26;
               java.math.BigInteger recoveredValue27;
               java.math.BigInteger recoveredValue28;
               java.math.BigInteger recoveredValue29;
               com.spire.presentation.packages.sprco recoveredValue30;
               com.spire.presentation.packages.spraj recoveredValue31;
               java.util.ArrayList recoveredValue32;
               boolean recoveredValue33;
               java.util.ArrayList recoveredValue38;
               com.spire.presentation.packages.sprzl recoveredValue39;
               boolean recoveredValue40;
               java.lang.String recoveredValue41;
               java.util.Map recoveredValue42;
               boolean recoveredValue43;
               java.util.Map recoveredValue48;
               int recoveredValue49;
               com.spire.presentation.packages.sprvlh recoveredValue50 = new com.spire.presentation.packages.sprvlh((switch (0) { default -> {
                  recoveredValue18 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2020_;
                  recoveredValue19 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2031_;
                  joinrecoveredValue20: {
         if (recoveredValue19 != null) {
                  recoveredValue25 = (int)(0);
                  break joinrecoveredValue20;
               } else {
                  boolean recoveredValue22 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2022_;
                  if ((recoveredValue22 ? 1 : 0) == 0) {
                     recoveredValue25 = (int)(0);
                     break joinrecoveredValue20;
                  } else {
                     recoveredValue25 = (int)(1);
                     break joinrecoveredValue20;
                  }
               }
               }
                  recoveredValue26 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u201D_;
                  recoveredValue27 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u203C_;
                  recoveredValue28 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u203B_;
                  recoveredValue29 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u00B6_;
                  recoveredValue30 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2031_;
                  recoveredValue31 = ((com.spire.presentation.packages.sprkhh)(this)).spr_uFE3B_;
                  recoveredValue32 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2021_;
                  recoveredValue33 = ((java.util.ArrayList)(recoveredValue32)).isEmpty();
                  joinrecoveredValue34: {
         if ((recoveredValue33 ? 1 : 0) == 0) {
                  java.util.ArrayList recoveredValue35 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2021_;
                  recoveredValue38 = (java.util.ArrayList)(recoveredValue35);
                  break joinrecoveredValue34;
               } else {
                  recoveredValue38 = (java.util.ArrayList)(null);
                  break joinrecoveredValue34;
               }
               }
                  recoveredValue39 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2018_;
                  recoveredValue40 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2026_;
                  recoveredValue41 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u00A7_;
                  recoveredValue42 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u00A9_;
                  recoveredValue43 = ((java.util.Map)(recoveredValue42)).isEmpty();
                  joinrecoveredValue44: {
         if ((recoveredValue43 ? 1 : 0) == 0) {
                  java.util.Map recoveredValue45 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u00A9_;
                  recoveredValue48 = (java.util.Map)(recoveredValue45);
                  break joinrecoveredValue44;
               } else {
                  recoveredValue48 = (java.util.Map)(null);
                  break joinrecoveredValue44;
               }
               }
                  recoveredValue49 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u00AE_;
                  yield (com.spire.presentation.packages.sprvhh)(recoveredValue18);
               } }), (java.util.List)(recoveredValue2), (boolean)(((recoveredValue25 & 1) != 0)), (java.lang.String)(recoveredValue26), (java.math.BigInteger)(recoveredValue27), (java.math.BigInteger)(recoveredValue28), (boolean)(((recoveredValue11 & 1) != 0)), (java.math.BigInteger)(recoveredValue29), (com.spire.presentation.packages.sprco)(recoveredValue30), (com.spire.presentation.packages.spraj)(recoveredValue31), (java.util.List)(recoveredValue38), (com.spire.presentation.packages.sprzl)(recoveredValue39), (boolean)(recoveredValue40), (java.lang.String)(recoveredValue41), (java.util.Map)(recoveredValue48), (int)(recoveredValue49), (int)(recoveredValue12), (boolean)(((recoveredValue13 & 1) != 0)));
               return (com.spire.presentation.packages.sprvlh)(recoveredValue50);
            } else {
               java.lang.Object recoveredValue51 = ((java.util.Iterator)(recoveredValue10)).next();
               com.spire.presentation.packages.sprkhh recoveredValue52 = (com.spire.presentation.packages.sprkhh)((java.lang.Object)(recoveredValue51));
               com.spire.presentation.packages.sprkhh recoveredValue53 = recoveredValue52;
               int recoveredValue60;
               joinrecoveredValue54: {
         if (recoveredValue11 != 0) {
                  recoveredValue60 = (int)(recoveredValue11);
                  break joinrecoveredValue54;
               } else {
                  int recoveredValue56 = ((com.spire.presentation.packages.sprkhh)(recoveredValue53)).spr_u00AE_;
                  if (recoveredValue56 <= 0) {
                     recoveredValue60 = (int)(recoveredValue11);
                     break joinrecoveredValue54;
                  } else {
                     int recoveredValue58 = 1;
                     recoveredValue60 = (int)(recoveredValue58);
                     break joinrecoveredValue54;
                  }
               }
               }
               boolean recoveredValue61 = ((com.spire.presentation.packages.sprkhh)(recoveredValue53)).spr_u2022_;
               int recoveredValue66;
               joinrecoveredValue62: {
         if ((recoveredValue61 ? 1 : 0) != 0) {
                  recoveredValue66 = (int)(recoveredValue12);
                  break joinrecoveredValue62;
               } else {
                  int recoveredValue64 = recoveredValue12 + (1);
                  recoveredValue66 = (int)(recoveredValue64);
                  break joinrecoveredValue62;
               }
               }
               int recoveredValue73;
               joinrecoveredValue67: {
         if (recoveredValue13 != 0) {
                  recoveredValue73 = (int)(recoveredValue13);
                  break joinrecoveredValue67;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue69 = ((com.spire.presentation.packages.sprkhh)(recoveredValue53)).spr_u2031_;
                  if (recoveredValue69 == null) {
                     recoveredValue73 = (int)(recoveredValue13);
                     break joinrecoveredValue67;
                  } else {
                     int recoveredValue71 = 1;
                     recoveredValue73 = (int)(recoveredValue71);
                     break joinrecoveredValue67;
                  }
               }
               }
               com.spire.presentation.packages.sprvlh recoveredValue74 = ((com.spire.presentation.packages.sprkhh)(recoveredValue53)).spr_u2535__u2013_();
               boolean recoveredValue75 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue74));
               int recoveredValue76 = (int)(recoveredValue60);
               int recoveredValue77 = (int)(recoveredValue66);
               int recoveredValue78 = (int)(recoveredValue73);
               java.util.Iterator recoveredValue79 = (java.util.Iterator)(recoveredValue10);
               recoveredValue11 = recoveredValue76;
               recoveredValue12 = recoveredValue77;
               recoveredValue13 = recoveredValue78;
               recoveredValue14 = recoveredValue79;
               continue looprecoveredValue15;
            }
         }
      } else {
         int recoveredValue80 = 0;
         java.util.HashSet recoveredValue82 = new java.util.HashSet();
         java.util.HashSet recoveredValue83 = recoveredValue82;
         int recoveredValue84 = 0;
         int recoveredValue85 = (int)(recoveredValue80);
         int recoveredValue86 = (int)(recoveredValue84);
         int recoveredValue87 = (int)(0);
         looprecoveredValue88: while (true) {
            java.util.ArrayList recoveredValue89 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2122_;
            int recoveredValue90 = ((java.util.ArrayList)(recoveredValue89)).size();
            if (recoveredValue87 >= recoveredValue90) {
               int recoveredValue91 = 0;
               int recoveredValue92 = 0;
               java.util.ArrayList recoveredValue93 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2122_;
               java.util.Iterator recoveredValue94 = ((java.util.ArrayList)(recoveredValue93)).iterator();
               java.util.Iterator recoveredValue95 = recoveredValue94;
               int recoveredValue96 = (int)(recoveredValue3);
               int recoveredValue97 = (int)(recoveredValue91);
               int recoveredValue98 = (int)(recoveredValue92);
               java.util.Iterator recoveredValue99 = (java.util.Iterator)(recoveredValue94);
               looprecoveredValue100: while (true) {
                  boolean recoveredValue101 = ((java.util.Iterator)(recoveredValue99)).hasNext();
                  if ((recoveredValue101 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprvhh recoveredValue103;
                     com.spire.presentation.packages.sprco recoveredValue104;
                     int recoveredValue110;
                     java.lang.String recoveredValue111;
                     java.math.BigInteger recoveredValue112;
                     java.math.BigInteger recoveredValue113;
                     java.math.BigInteger recoveredValue114;
                     com.spire.presentation.packages.sprco recoveredValue115;
                     com.spire.presentation.packages.spraj recoveredValue116;
                     java.util.ArrayList recoveredValue117;
                     boolean recoveredValue118;
                     java.util.ArrayList recoveredValue123;
                     com.spire.presentation.packages.sprzl recoveredValue124;
                     boolean recoveredValue125;
                     java.lang.String recoveredValue126;
                     java.util.Map recoveredValue127;
                     boolean recoveredValue128;
                     java.util.Map recoveredValue133;
                     int recoveredValue134;
                     com.spire.presentation.packages.sprvlh recoveredValue135 = new com.spire.presentation.packages.sprvlh((switch (0) { default -> {
                        recoveredValue103 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2020_;
                        recoveredValue104 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2031_;
                        joinrecoveredValue105: {
               if (recoveredValue104 != null) {
                        recoveredValue110 = (int)(0);
                        break joinrecoveredValue105;
                     } else {
                        boolean recoveredValue107 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2022_;
                        if ((recoveredValue107 ? 1 : 0) == 0) {
                           recoveredValue110 = (int)(0);
                           break joinrecoveredValue105;
                        } else {
                           recoveredValue110 = (int)(1);
                           break joinrecoveredValue105;
                        }
                     }
                     }
                        recoveredValue111 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u201D_;
                        recoveredValue112 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u203C_;
                        recoveredValue113 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u203B_;
                        recoveredValue114 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u00B6_;
                        recoveredValue115 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2031_;
                        recoveredValue116 = ((com.spire.presentation.packages.sprkhh)(this)).spr_uFE3B_;
                        recoveredValue117 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2021_;
                        recoveredValue118 = ((java.util.ArrayList)(recoveredValue117)).isEmpty();
                        joinrecoveredValue119: {
               if ((recoveredValue118 ? 1 : 0) == 0) {
                        java.util.ArrayList recoveredValue120 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2021_;
                        recoveredValue123 = (java.util.ArrayList)(recoveredValue120);
                        break joinrecoveredValue119;
                     } else {
                        recoveredValue123 = (java.util.ArrayList)(null);
                        break joinrecoveredValue119;
                     }
                     }
                        recoveredValue124 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2018_;
                        recoveredValue125 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2026_;
                        recoveredValue126 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u00A7_;
                        recoveredValue127 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u00A9_;
                        recoveredValue128 = ((java.util.Map)(recoveredValue127)).isEmpty();
                        joinrecoveredValue129: {
               if ((recoveredValue128 ? 1 : 0) == 0) {
                        java.util.Map recoveredValue130 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u00A9_;
                        recoveredValue133 = (java.util.Map)(recoveredValue130);
                        break joinrecoveredValue129;
                     } else {
                        recoveredValue133 = (java.util.Map)(null);
                        break joinrecoveredValue129;
                     }
                     }
                        recoveredValue134 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u00AE_;
                        yield (com.spire.presentation.packages.sprvhh)(recoveredValue103);
                     } }), (java.util.List)(recoveredValue2), (boolean)(((recoveredValue110 & 1) != 0)), (java.lang.String)(recoveredValue111), (java.math.BigInteger)(recoveredValue112), (java.math.BigInteger)(recoveredValue113), (boolean)(((recoveredValue96 & 1) != 0)), (java.math.BigInteger)(recoveredValue114), (com.spire.presentation.packages.sprco)(recoveredValue115), (com.spire.presentation.packages.spraj)(recoveredValue116), (java.util.List)(recoveredValue123), (com.spire.presentation.packages.sprzl)(recoveredValue124), (boolean)(recoveredValue125), (java.lang.String)(recoveredValue126), (java.util.Map)(recoveredValue133), (int)(recoveredValue134), (int)(recoveredValue97), (boolean)(((recoveredValue98 & 1) != 0)));
                     return (com.spire.presentation.packages.sprvlh)(recoveredValue135);
                  } else {
                     java.lang.Object recoveredValue136 = ((java.util.Iterator)(recoveredValue95)).next();
                     com.spire.presentation.packages.sprkhh recoveredValue137 = (com.spire.presentation.packages.sprkhh)((java.lang.Object)(recoveredValue136));
                     com.spire.presentation.packages.sprkhh recoveredValue138 = recoveredValue137;
                     int recoveredValue145;
                     joinrecoveredValue139: {
               if (recoveredValue96 != 0) {
                        recoveredValue145 = (int)(recoveredValue96);
                        break joinrecoveredValue139;
                     } else {
                        int recoveredValue141 = ((com.spire.presentation.packages.sprkhh)(recoveredValue138)).spr_u00AE_;
                        if (recoveredValue141 <= 0) {
                           recoveredValue145 = (int)(recoveredValue96);
                           break joinrecoveredValue139;
                        } else {
                           int recoveredValue143 = 1;
                           recoveredValue145 = (int)(recoveredValue143);
                           break joinrecoveredValue139;
                        }
                     }
                     }
                     boolean recoveredValue146 = ((com.spire.presentation.packages.sprkhh)(recoveredValue138)).spr_u2022_;
                     int recoveredValue151;
                     joinrecoveredValue147: {
               if ((recoveredValue146 ? 1 : 0) != 0) {
                        recoveredValue151 = (int)(recoveredValue97);
                        break joinrecoveredValue147;
                     } else {
                        int recoveredValue149 = recoveredValue97 + (1);
                        recoveredValue151 = (int)(recoveredValue149);
                        break joinrecoveredValue147;
                     }
                     }
                     int recoveredValue158;
                     joinrecoveredValue152: {
               if (recoveredValue98 != 0) {
                        recoveredValue158 = (int)(recoveredValue98);
                        break joinrecoveredValue152;
                     } else {
                        com.spire.presentation.packages.sprco recoveredValue154 = ((com.spire.presentation.packages.sprkhh)(recoveredValue138)).spr_u2031_;
                        if (recoveredValue154 == null) {
                           recoveredValue158 = (int)(recoveredValue98);
                           break joinrecoveredValue152;
                        } else {
                           int recoveredValue156 = 1;
                           recoveredValue158 = (int)(recoveredValue156);
                           break joinrecoveredValue152;
                        }
                     }
                     }
                     com.spire.presentation.packages.sprvlh recoveredValue159 = ((com.spire.presentation.packages.sprkhh)(recoveredValue138)).spr_u2535__u2013_();
                     boolean recoveredValue160 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue159));
                     int recoveredValue161 = (int)(recoveredValue145);
                     int recoveredValue162 = (int)(recoveredValue151);
                     int recoveredValue163 = (int)(recoveredValue158);
                     java.util.Iterator recoveredValue164 = (java.util.Iterator)(recoveredValue95);
                     recoveredValue96 = recoveredValue161;
                     recoveredValue97 = recoveredValue162;
                     recoveredValue98 = recoveredValue163;
                     recoveredValue99 = recoveredValue164;
                     continue looprecoveredValue100;
                  }
               }
            } else {
               java.util.ArrayList recoveredValue165 = ((com.spire.presentation.packages.sprkhh)(this)).spr_u2122_;
               java.lang.Object recoveredValue166 = ((java.util.ArrayList)(recoveredValue165)).get((int)(recoveredValue86));
               com.spire.presentation.packages.sprkhh recoveredValue167 = (com.spire.presentation.packages.sprkhh)((java.lang.Object)(recoveredValue166));
               com.spire.presentation.packages.sprkhh recoveredValue168 = recoveredValue167;
               java.math.BigInteger recoveredValue169 = ((com.spire.presentation.packages.sprkhh)(recoveredValue167)).spr_u00B6_;
               int recoveredValue176;
               joinrecoveredValue170: {
         if (recoveredValue169 != null) {
                  recoveredValue176 = (int)(recoveredValue85);
                  break joinrecoveredValue170;
               } else {
                  int recoveredValue172 = recoveredValue85 + (1);
                  long recoveredValue173 = (long)(recoveredValue85);
                  java.math.BigInteger recoveredValue174 = java.math.BigInteger.valueOf((long)(recoveredValue173));
                  ((com.spire.presentation.packages.sprkhh)(recoveredValue168)).spr_u00B6_ = recoveredValue174;
                  recoveredValue176 = (int)(recoveredValue172);
                  break joinrecoveredValue170;
               }
               }
               java.math.BigInteger recoveredValue177 = ((com.spire.presentation.packages.sprkhh)(recoveredValue168)).spr_u00B6_;
               boolean recoveredValue178 = ((java.util.HashSet)(recoveredValue83)).contains((java.lang.Object)(recoveredValue177));
               if ((recoveredValue178 ? 1 : 0) != 0) {
                  java.lang.IllegalStateException recoveredValue187 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsdz.spr_u2156__u201C_((java.lang.String)(("\u0005r\u0011k\bd\u0000s\u0004'\u0004i\u0014jAq\u0000k\u0014bAf\u0015'\bi\u0005b\u0019'"))))))))).append((int)(recoveredValue86))))).toString())));
                  throw recoveredValue187;
               } else {
                  java.math.BigInteger recoveredValue188 = ((com.spire.presentation.packages.sprkhh)(recoveredValue168)).spr_u00B6_;
                  boolean recoveredValue189 = ((java.util.HashSet)(recoveredValue83)).add((java.lang.Object)(recoveredValue188));
                  int recoveredValue190 = recoveredValue86 + (1);
                  int recoveredValue191 = (int)(recoveredValue176);
                  int recoveredValue192 = (int)(recoveredValue190);
                  int recoveredValue193 = (int)(recoveredValue190);
                  recoveredValue85 = recoveredValue191;
                  recoveredValue86 = recoveredValue192;
                  recoveredValue87 = recoveredValue193;
                  continue looprecoveredValue88;
               }
            }
         }
      }
   }

   public sprkhh spr_u246B__u2339_/* $VF was: spr⑫⌹ */(String s) {
      sprkhh sprkhhx;
      sprkhh sprkhhx__local346_14 = sprkhhx = this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      sprkhhx__local346_14.spr_u00A7_ = s;
      if (sprkhhx__local346_14.spr_u201D_ == null) {
         sprkhhx__local346_14.spr_u201D_ = s;
      }

      return sprkhhx__local346_14;
   }

   private sprkhh spr_u254B__u232E_(spruf arg0) {
      sprkhh var2 = new sprkhh(this.spr_u2020_);
      int var3 = 0;

      Iterator var4;
      for(Iterator var10000 = var4 = this.spr_u2122_.iterator(); var10000.hasNext(); ++var3) {
         sprkhh var5 = (sprkhh)var4.next();
         var10000 = var4;
         var2.spr_u2122_.add(arg0.spr_u2509__u2013_(var3, var5));
      }

      var2.spr_u2022_ = this.spr_u2022_;
      var2.spr_u201D_ = this.spr_u201D_;
      var2.spr_u203B_ = this.spr_u203B_;
      var2.spr_u203C_ = this.spr_u203C_;
      var2.spr_u2031_ = this.spr_u2031_;
      var2.spr_u00B6_ = this.spr_u00B6_;
      var2.spr_u2019_ = this.spr_u2019_;
      var2.spr_uFE3B_ = this.spr_uFE3B_;
      var2.spr_u2021_ = new ArrayList(this.spr_u2021_);
      var2.spr_u2018_ = this.spr_u2018_;
      var2.spr_u2026_ = this.spr_u2026_;
      var2.spr_u00A7_ = this.spr_u00A7_;
      var2.spr_u00A9_ = new HashMap(this.spr_u00A9_);
      var2.spr_u00AE_ = this.spr_u00AE_;
      return var2;
   }

   public static com.spire.presentation.packages.spruf spr_u257F__u2339_(com.spire.presentation.packages.sprkhh arg0) {
      com.spire.presentation.packages.spruf recoveredValue0 = arg0.spr_u201C_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprkhh spr_u21A1__u2339_(com.spire.presentation.packages.sprkhh arg0, com.spire.presentation.packages.spruf arg1) {
      com.spire.presentation.packages.sprkhh recoveredValue0 = arg0.spr_u254B__u232E_((com.spire.presentation.packages.spruf)(arg1));
      return recoveredValue0;
   }
}
