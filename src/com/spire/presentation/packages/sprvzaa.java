package com.spire.presentation.packages;

public abstract class sprvzaa {
   public sprqeba spr_u201C_;
   public spryaz spr_u2018_;
   public sprmpaa spr_u2020_ = new sprmpaa();
   public sprxxaa spr_u2026_;
   public sprnjy spr_u203C_;
   public sprrraa spr_u201D_;
   public sprpxaa spr_u2031_ = null;

   private static void spr_u2503__u322D__u20DF_/* $VF was: spr┃㈭⃟ */(sprwvn target, sprpoaa source) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(target, source);
   }

   public abstract sprxraa spr_u2516__u322D__u20DF_/* $VF was: spr┖㈭⃟ */(int i);

   public abstract sprozy spr_u25A8__u322D__u20DF_/* $VF was: spr▨㈭⃟ */(sprszaa sprszaa, short short1) throws Exception;

   public sprmpaa spr_u3027__u322D__u20DF_/* $VF was: spr〧㈭⃟ */() {
      return this.spr_u2020_;
   }

   public sprxxaa spr_u00AC__u00AE_/* $VF was: spr¬® */() {
      return this.spr_u2026_;
   }

   public sprmqja spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */(int i) throws sprftaa {
      return this.spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */(i);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u25CD__u322E__u20DE_/* $VF was: spr◍㈮⃞ */(sprupaa sprupaa, sprxraa sprxraa, sprlqaa sprlqaa) {
      if (sprupaa == null) {
         sprupaa = this.spr_u203C_.spr_u2030__u2590_/* $VF was: spr‰▐ */().spr_u2529__u25A2_/* $VF was: spr┩▢ */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
      }

      int a;
      for (int i1 = a = 1; i1 < sprupaa.size(); i1 = ++a) {
         if (sprupaa.get(a) == sprxraa.spr_u2550__u25A4_/* $VF was: spr═▤ */()) {
            int j;
            switch (sprpgba.spr_u2031_[sprlqaa.ordinal()]) {
               case 1:

                  if (a < sprupaa.size() - 1) {
                     Object object2 = sprupaa.get(a + 1);
                     sprupaa.set(a + 1, sprupaa.get(a));
                     sprupaa.set(a, object2);
                     return;
                  }
                  break;
               case 2:
                  if (a > 1) {
                     Object object1 = sprupaa.get(a - 1);
                     sprupaa.set(a - 1, sprupaa.get(a));
                     sprupaa.set(a, object1);
                     return;
                  }
                  break;
               case 3:
                  for (int l = j = a; l < sprupaa.size() - 1; l = j) {
                     Object object3 = sprupaa.get(j + 1);
                     sprupaa.set(j + 1, sprupaa.get(j));
                     sprupaa.set(j++, object3);
                  }
                  break;
               case 4:
                  for (int k = j = a; k > 1; k = j) {
                     Object ax = sprupaa.get(j - 1);
                     sprupaa.set(j - 1, sprupaa.get(j));
                     sprupaa.set(j--, ax);
                  }
            }

            return;
         }

         if (sprupaa.get(a) instanceof sprpoaa) {
            sprupaa sprupaax = ((sprpoaa)sprupaa.get(a)).spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
            this.spr_u25CD__u322E__u20DE_/* $VF was: spr◍㈮⃞ */(sprupaax, sprxraa, sprlqaa);
         }
      }
   }

   public sprrraa spr_u250B__u322E__u20DE_/* $VF was: spr┋㈮⃞ */() {
      return this.spr_u201D_;
   }

   public sprxraa spr_u2526__u322E__u20DE_/* $VF was: spr┦㈮⃞ */(int i) {
      int a;
      for (int i1 = a = 0; i1 < this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = ++a) {
         sprxraa ax;
         if ((ax = this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a)).spr_u250B__u25A2_/* $VF was: spr┋▢ */()
            && ax.spr_u2550__u25A4_/* $VF was: spr═▤ */() != null
            && ax.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u2156__u25A4_/* $VF was: spr⅖▤ */() != null
            && ax.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u2156__u25A4_/* $VF was: spr⅖▤ */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */() != null
            && ax.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u2156__u25A4_/* $VF was: spr⅖▤ */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */().spr_u2019__u2588_/* $VF was: spr’█ */() == i) {
            return this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a);
         }
      }

      for (int l = a = 0; l < this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = ++a) {
         sprxraa sprxraa;
         if ((sprxraa = this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a)).spr_u250B__u25A2_/* $VF was: spr┋▢ */()
            && sprxraa.spr_u2550__u25A4_/* $VF was: spr═▤ */() != null
            && sprxraa.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u2156__u25A4_/* $VF was: spr⅖▤ */() != null
            && sprxraa.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u2156__u25A4_/* $VF was: spr⅖▤ */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */() != null) {
            int ax;
            if ((
                  (ax = sprxraa.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u2156__u25A4_/* $VF was: spr⅖▤ */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */().spr_u2019__u2588_/* $VF was: spr’█ */())
                        == sprszaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()
                     || ax == sprszaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */()
               )
               && (i == sprszaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */() || i == sprszaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */())) {
               return this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a);
            }

            if ((
                  ax == sprszaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()
                     || ax == sprszaa.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */()
                     || ax == sprszaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */()
                     || ax == sprszaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()
                     || ax == sprszaa.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()
                     || ax == sprszaa.spr_u2019_.spr_u2540_/* $VF was: spr╀ */()
               )
               && (
                  i == sprszaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()
                     || i == sprszaa.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */()
                     || i == sprszaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */()
                     || i == sprszaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()
                     || i == sprszaa.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()
                     || i == sprszaa.spr_u2019_.spr_u2540_/* $VF was: spr╀ */()
               )) {
               return this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a);
            }
         }
      }

      return null;
   }

   public abstract sprrys spr_u2121__u3181_/* $VF was: spr℡ㆁ */();

   public sprvzaa(sprrraa sprrraa) {
      this.spr_u2026_ = new sprxxaa();
      this.spr_u201D_ = sprrraa;
      this.spr_u2018_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u201D_.spr_u2447__u322E__u20DE_/* $VF was: spr⑇㈮⃞ */().spr_u232D__u2556_/* $VF was: spr⌭╖ */(1000), spryaz.class);
      this.spr_u2026_.spr_u201D_ = this;
   }

   public abstract sprvzaa spr_u258D__u258F_/* $VF was: spr▍▏ */();

   public void spr_u2154__u3181_/* $VF was: spr⅔ㆁ */(sprxxaa sprxxaa, boolean i) {
   }

   public sprwvn spr_u250B__u3181_/* $VF was: spr┋ㆁ */(sprupaa sprupaa) {
      sprwvn sprwvn = new sprwvn();
      sprupaa sprupaax = null;
      int a;
      int k = a = 0;

      while (true) {
         if (k >= sprupaa.size()) {
            sprupaa = sprupaax;
            break;
         }

         if (sprupaa.get(a) instanceof sprpoaa) {
            sprupaa = sprupaax = ((sprpoaa)sprupaa.get(a)).spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
            break;
         }

         k = ++a;
      }

      if (sprupaa != null) {
         for (int j = a = 0; j < sprupaax.size(); j = ++a) {
            if (sprupaax.get(a) instanceof sprksaa) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprupaax.get(a));
            } else if (sprupaax.get(a) instanceof sprpoaa) {
               spr_u2503__u322D__u20DF_/* $VF was: spr┃㈭⃟ */(sprwvn, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprupaax.get(a), sprpoaa.class));
            }
         }
      }

      return sprwvn;
   }

   public sprqeba spr_u3020__u254B_/* $VF was: spr〠╋ */() {
      return this.spr_u201C_;
   }

   public sprxraa spr_u254B__u3181_/* $VF was: spr╋ㆁ */(int i) {
      int a;
      for (int k = a = 0; k < this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++a) {
         sprxraa ax;
         if ((ax = this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a)).spr_u2550__u25A4_/* $VF was: spr═▤ */() != null
            && ax.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u25CF__u258A_/* $VF was: spr●▊ */() != null
            && ax.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u2326__u25A2_/* $VF was: spr⌦▢ */() != null
            && ax.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u2326__u25A2_/* $VF was: spr⌦▢ */().spr_u2026__u2587_/* $VF was: spr…▇ */() == i) {
            return this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a);
         }
      }

      return null;
   }

   public void spr_u2518__u3180_/* $VF was: spr┘ㆀ */() {
      int a;
      for (int j = a = 0; j < this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++a) {
         sprjzaa ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a), sprjzaa.class)) != null) {
            ax.spr_u2518__u3180_/* $VF was: spr┘ㆀ */();
         }
      }
   }

   public boolean spr_u25A7__u3181_/* $VF was: spr▧ㆁ */() {
      return false;
   }

   public sprxraa spr_u252B__u3180_/* $VF was: spr┫ㆀ */(int i) {
      return this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u252B__u3180_/* $VF was: spr┫ㆀ */(i);
   }

   public void spr_u215D__u25A2_/* $VF was: spr⅝▢ */() {
      int a;
      for (int j = a = 0; j < this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++a) {
         sprjzaa ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a), sprjzaa.class)) != null) {
            ax.spr_u215D__u25A2_/* $VF was: spr⅝▢ */();
         }
      }
   }

   public sprxraa spr_u2589__u3181_/* $VF was: spr▉ㆁ */(int i) {
      int a;
      for (int k = a = 0; k < this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++a) {
         if (this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a).spr_u2544__u00B6_/* $VF was: spr╄¶ */() == i) {
            return this.spr_u00AC__u00AE_/* $VF was: spr¬® */().spr_u2534_/* $VF was: spr┴ */(a);
         }
      }

      return null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int k1 = (3 ^ 5) << 3 ^ 5;
      int l1 = 3 << 3 ^ 2;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public abstract sprlfja spr_u2539__u2589_/* $VF was: spr┹▉ */();

   public abstract long spr_u25A1__u2541_/* $VF was: spr□╁ */();

      public void spr_u2593__u3181_(com.spire.presentation.packages.sprwvn arg0, com.spire.presentation.packages.sprwvn arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprwvn)(arg1)).size();
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue1));
            java.lang.Class recoveredValue6 = com.spire.presentation.packages.sprksaa.class;
            java.lang.Object recoveredValue7 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue5), (java.lang.Class)(recoveredValue6));
            com.spire.presentation.packages.sprksaa recoveredValue8 = (com.spire.presentation.packages.sprksaa)((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprksaa recoveredValue9 = recoveredValue8;
            if (recoveredValue8 == null) {
               int recoveredValue10 = recoveredValue1 + (1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue1 = recoveredValue11;
               recoveredValue2 = recoveredValue12;
               continue looprecoveredValue3;
            } else {
               com.spire.presentation.packages.sprcyaa recoveredValue13 = com.spire.presentation.packages.sprcyaa.spr_u21A0_;
               com.spire.presentation.packages.sprvyaa recoveredValue14 = ((com.spire.presentation.packages.sprksaa)(recoveredValue9)).spr_u2555__u25A2_((com.spire.presentation.packages.sprcyaa)(recoveredValue13));
               com.spire.presentation.packages.sprrtaa recoveredValue15 = (com.spire.presentation.packages.sprrtaa)((java.lang.Object)(recoveredValue14));
               com.spire.presentation.packages.sprrtaa recoveredValue16 = recoveredValue15;
               if (recoveredValue15 == null) {
                  int recoveredValue17 = recoveredValue1 + (1);
                  int recoveredValue18 = (int)(recoveredValue17);
                  int recoveredValue19 = (int)(recoveredValue17);
                  recoveredValue1 = recoveredValue18;
                  recoveredValue2 = recoveredValue19;
                  continue looprecoveredValue3;
               } else {
                  com.spire.presentation.packages.sprxky recoveredValue20 = ((com.spire.presentation.packages.sprrtaa)(recoveredValue16)).spr_u2530__u2122_();
                  boolean recoveredValue21 = ((com.spire.presentation.packages.sprxky)(recoveredValue20)).spr_u250F__u2543_();
                  if ((recoveredValue21 ? 1 : 0) == 0) {
                     int recoveredValue22 = recoveredValue1 + (1);
                     int recoveredValue23 = (int)(recoveredValue22);
                     int recoveredValue24 = (int)(recoveredValue22);
                     recoveredValue1 = recoveredValue23;
                     recoveredValue2 = recoveredValue24;
                     continue looprecoveredValue3;
                  } else {
                     com.spire.presentation.packages.sprnty recoveredValue25 = ((com.spire.presentation.packages.sprrtaa)(recoveredValue16)).spr_u21C7__u2018_();
                     com.spire.presentation.packages.sprwvn recoveredValue26 = ((com.spire.presentation.packages.sprnty)(recoveredValue25)).spr_u203C_;
                     int recoveredValue27 = ((com.spire.presentation.packages.sprwvn)(recoveredValue26)).size();
                     com.spire.presentation.packages.sprqjy recoveredValue43;
                     com.spire.presentation.packages.sprqjy recoveredValue44;
                     joinrecoveredValue28: {
               if (recoveredValue27 <= 0) {
                        com.spire.presentation.packages.sprqjy recoveredValue30 = new com.spire.presentation.packages.sprqjy();
                        com.spire.presentation.packages.sprqjy recoveredValue31 = recoveredValue30;
                        com.spire.presentation.packages.sprnty recoveredValue32 = ((com.spire.presentation.packages.sprrtaa)(recoveredValue16)).spr_u21C7__u2018_();
                        ((com.spire.presentation.packages.sprqjy)(recoveredValue30)).spr_u2520__u258F_((com.spire.presentation.packages.sprnty)(recoveredValue32));
                        com.spire.presentation.packages.sprnty recoveredValue33 = ((com.spire.presentation.packages.sprrtaa)(recoveredValue16)).spr_u21C7__u2018_();
                        com.spire.presentation.packages.sprwvn recoveredValue34 = ((com.spire.presentation.packages.sprnty)(recoveredValue33)).spr_u203C_;
                        int recoveredValue35 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue34), (java.lang.Object)(recoveredValue31));
                        recoveredValue43 = (com.spire.presentation.packages.sprqjy)(recoveredValue31);
               recoveredValue44 = (com.spire.presentation.packages.sprqjy)(recoveredValue31);
                        break joinrecoveredValue28;
                     } else {
                        com.spire.presentation.packages.sprnty recoveredValue37 = ((com.spire.presentation.packages.sprrtaa)(recoveredValue16)).spr_u21C7__u2018_();
                        com.spire.presentation.packages.sprwvn recoveredValue38 = ((com.spire.presentation.packages.sprnty)(recoveredValue37)).spr_u203C_;
                        java.lang.Object recoveredValue39 = ((com.spire.presentation.packages.sprwvn)(recoveredValue38)).get((int)(0));
                        com.spire.presentation.packages.sprqjy recoveredValue40 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue39));
                        com.spire.presentation.packages.sprqjy recoveredValue41 = recoveredValue40;
                        recoveredValue43 = (com.spire.presentation.packages.sprqjy)(recoveredValue41);
               recoveredValue44 = (com.spire.presentation.packages.sprqjy)(recoveredValue40);
                        break joinrecoveredValue28;
                     }
                     }
                     java.lang.Class recoveredValue45 = com.spire.presentation.packages.sprfoy.class;
                     com.spire.presentation.packages.sprtwr recoveredValue46 = ((com.spire.presentation.packages.sprqjy)(recoveredValue44)).spr_u2519__u2590_((java.lang.Class)(recoveredValue45));
                     com.spire.presentation.packages.sprfoy recoveredValue47 = (com.spire.presentation.packages.sprfoy)((java.lang.Object)(recoveredValue46));
                     com.spire.presentation.packages.sprfoy recoveredValue48 = recoveredValue47;
                     java.lang.Class recoveredValue49 = com.spire.presentation.packages.sproky.class;
                     com.spire.presentation.packages.sprtwr recoveredValue50 = ((com.spire.presentation.packages.sprqjy)(recoveredValue43)).spr_u2519__u2590_((java.lang.Class)(recoveredValue49));
                     com.spire.presentation.packages.sproky recoveredValue51 = (com.spire.presentation.packages.sproky)((java.lang.Object)(recoveredValue50));
                     com.spire.presentation.packages.sproky recoveredValue52 = recoveredValue51;
                     if (recoveredValue48 == null) {
                        if (recoveredValue52 == null) {
                           int recoveredValue53 = recoveredValue1 + (1);
                           int recoveredValue54 = (int)(recoveredValue53);
                           int recoveredValue55 = (int)(recoveredValue53);
                           recoveredValue1 = recoveredValue54;
                           recoveredValue2 = recoveredValue55;
                           continue looprecoveredValue3;
                        } else {
                           int recoveredValue56 = 0;
                           int recoveredValue57 = (int)(recoveredValue56);
                           int recoveredValue58 = (int)(0);
                           looprecoveredValue59: while (true) {
                              int recoveredValue60 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                              if (recoveredValue58 >= recoveredValue60) {
                                 int recoveredValue61 = recoveredValue1 + (1);
                                 int recoveredValue62 = (int)(recoveredValue61);
                                 int recoveredValue63 = (int)(recoveredValue61);
                                 recoveredValue1 = recoveredValue62;
                                 recoveredValue2 = recoveredValue63;
                                 continue looprecoveredValue3;
                              } else {
                                 int recoveredValue64 = ((com.spire.presentation.packages.sproky)(recoveredValue52)).spr_u2595__u258F_();
                                 joinrecoveredValue65: {
                           if (recoveredValue64 != recoveredValue57) {
                                    
                                    break joinrecoveredValue65;
                                 } else {
                                    java.lang.Object recoveredValue67 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue57));
                                    com.spire.presentation.packages.sprqjy recoveredValue68 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue67));
                                    com.spire.presentation.packages.sprqjy recoveredValue69 = recoveredValue68;
                                    java.lang.Class recoveredValue70 = com.spire.presentation.packages.sprsqy.class;
                                    com.spire.presentation.packages.sprtwr recoveredValue71 = ((com.spire.presentation.packages.sprqjy)(recoveredValue68)).spr_u2519__u2590_((java.lang.Class)(recoveredValue70));
                                    if (recoveredValue71 == null) {
                                       com.spire.presentation.packages.sprmpaa recoveredValue72 = ((com.spire.presentation.packages.sprvzaa)(this)).spr_u2020_;
                                       com.spire.presentation.packages.sprcpaa recoveredValue74 = new com.spire.presentation.packages.sprcpaa((com.spire.presentation.packages.sprvzaa)(this), (com.spire.presentation.packages.sprqjy)(recoveredValue69), (com.spire.presentation.packages.sprksaa)(recoveredValue9));
                                       ((com.spire.presentation.packages.sprmpaa)(recoveredValue72)).spr_u2581__u322E__u20DE_((int)(recoveredValue57), (com.spire.presentation.packages.sprcpaa)(recoveredValue74));
                                       
                                       break joinrecoveredValue65;
                                    } else {
                                       com.spire.presentation.packages.sprmpaa recoveredValue76 = ((com.spire.presentation.packages.sprvzaa)(this)).spr_u2020_;
                                       com.spire.presentation.packages.sprowaa recoveredValue78 = new com.spire.presentation.packages.sprowaa((com.spire.presentation.packages.sprvzaa)(this), (com.spire.presentation.packages.sprqjy)(recoveredValue69), (com.spire.presentation.packages.sprksaa)(recoveredValue9));
                                       ((com.spire.presentation.packages.sprmpaa)(recoveredValue76)).spr_u2581__u322E__u20DE_((int)(recoveredValue57), (com.spire.presentation.packages.sprcpaa)(recoveredValue78));
                                       
                                       break joinrecoveredValue65;
                                    }
                                 }
                                 }
                                 int recoveredValue80 = recoveredValue57 + (1);
                                 int recoveredValue81 = (int)(recoveredValue80);
                                 int recoveredValue82 = (int)(recoveredValue80);
                                 recoveredValue57 = recoveredValue81;
                                 recoveredValue58 = recoveredValue82;
                                 continue looprecoveredValue59;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprjoaa recoveredValue83 = ((com.spire.presentation.packages.sprksaa)(recoveredValue9)).spr_u25CF__u258A_();
                        if (recoveredValue83 == null) {
                           if (recoveredValue52 == null) {
                              int recoveredValue84 = recoveredValue1 + (1);
                              int recoveredValue85 = (int)(recoveredValue84);
                              int recoveredValue86 = (int)(recoveredValue84);
                              recoveredValue1 = recoveredValue85;
                              recoveredValue2 = recoveredValue86;
                              continue looprecoveredValue3;
                           } else {
                              int recoveredValue87 = 0;
                              int recoveredValue88 = (int)(recoveredValue87);
                              int recoveredValue89 = (int)(0);
                              looprecoveredValue90: while (true) {
                                 int recoveredValue91 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                 if (recoveredValue89 >= recoveredValue91) {
                                    int recoveredValue92 = recoveredValue1 + (1);
                                    int recoveredValue93 = (int)(recoveredValue92);
                                    int recoveredValue94 = (int)(recoveredValue92);
                                    recoveredValue1 = recoveredValue93;
                                    recoveredValue2 = recoveredValue94;
                                    continue looprecoveredValue3;
                                 } else {
                                    int recoveredValue95 = ((com.spire.presentation.packages.sproky)(recoveredValue52)).spr_u2595__u258F_();
                                    joinrecoveredValue96: {
                              if (recoveredValue95 != recoveredValue88) {
                                       
                                       break joinrecoveredValue96;
                                    } else {
                                       java.lang.Object recoveredValue98 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue88));
                                       com.spire.presentation.packages.sprqjy recoveredValue99 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue98));
                                       com.spire.presentation.packages.sprqjy recoveredValue100 = recoveredValue99;
                                       java.lang.Class recoveredValue101 = com.spire.presentation.packages.sprsqy.class;
                                       com.spire.presentation.packages.sprtwr recoveredValue102 = ((com.spire.presentation.packages.sprqjy)(recoveredValue99)).spr_u2519__u2590_((java.lang.Class)(recoveredValue101));
                                       if (recoveredValue102 == null) {
                                          com.spire.presentation.packages.sprmpaa recoveredValue103 = ((com.spire.presentation.packages.sprvzaa)(this)).spr_u2020_;
                                          com.spire.presentation.packages.sprcpaa recoveredValue105 = new com.spire.presentation.packages.sprcpaa((com.spire.presentation.packages.sprvzaa)(this), (com.spire.presentation.packages.sprqjy)(recoveredValue100), (com.spire.presentation.packages.sprksaa)(recoveredValue9));
                                          ((com.spire.presentation.packages.sprmpaa)(recoveredValue103)).spr_u2581__u322E__u20DE_((int)(recoveredValue88), (com.spire.presentation.packages.sprcpaa)(recoveredValue105));
                                          
                                          break joinrecoveredValue96;
                                       } else {
                                          com.spire.presentation.packages.sprmpaa recoveredValue107 = ((com.spire.presentation.packages.sprvzaa)(this)).spr_u2020_;
                                          com.spire.presentation.packages.sprowaa recoveredValue109 = new com.spire.presentation.packages.sprowaa((com.spire.presentation.packages.sprvzaa)(this), (com.spire.presentation.packages.sprqjy)(recoveredValue100), (com.spire.presentation.packages.sprksaa)(recoveredValue9));
                                          ((com.spire.presentation.packages.sprmpaa)(recoveredValue107)).spr_u2581__u322E__u20DE_((int)(recoveredValue88), (com.spire.presentation.packages.sprcpaa)(recoveredValue109));
                                          
                                          break joinrecoveredValue96;
                                       }
                                    }
                                    }
                                    int recoveredValue111 = recoveredValue88 + (1);
                                    int recoveredValue112 = (int)(recoveredValue111);
                                    int recoveredValue113 = (int)(recoveredValue111);
                                    recoveredValue88 = recoveredValue112;
                                    recoveredValue89 = recoveredValue113;
                                    continue looprecoveredValue90;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprjoaa recoveredValue114 = ((com.spire.presentation.packages.sprksaa)(recoveredValue9)).spr_u25CF__u258A_();
                           com.spire.presentation.packages.sprjmy recoveredValue115 = ((com.spire.presentation.packages.sprjoaa)(recoveredValue114)).spr_u2326__u25A2_();
                           if (recoveredValue115 == null) {
                              if (recoveredValue52 == null) {
                                 int recoveredValue116 = recoveredValue1 + (1);
                                 int recoveredValue117 = (int)(recoveredValue116);
                                 int recoveredValue118 = (int)(recoveredValue116);
                                 recoveredValue1 = recoveredValue117;
                                 recoveredValue2 = recoveredValue118;
                                 continue looprecoveredValue3;
                              } else {
                                 int recoveredValue119 = 0;
                                 int recoveredValue120 = (int)(recoveredValue119);
                                 int recoveredValue121 = (int)(0);
                                 looprecoveredValue122: while (true) {
                                    int recoveredValue123 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                    if (recoveredValue121 >= recoveredValue123) {
                                       int recoveredValue124 = recoveredValue1 + (1);
                                       int recoveredValue125 = (int)(recoveredValue124);
                                       int recoveredValue126 = (int)(recoveredValue124);
                                       recoveredValue1 = recoveredValue125;
                                       recoveredValue2 = recoveredValue126;
                                       continue looprecoveredValue3;
                                    } else {
                                       int recoveredValue127 = ((com.spire.presentation.packages.sproky)(recoveredValue52)).spr_u2595__u258F_();
                                       joinrecoveredValue128: {
                                 if (recoveredValue127 != recoveredValue120) {
                                          
                                          break joinrecoveredValue128;
                                       } else {
                                          java.lang.Object recoveredValue130 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue120));
                                          com.spire.presentation.packages.sprqjy recoveredValue131 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue130));
                                          com.spire.presentation.packages.sprqjy recoveredValue132 = recoveredValue131;
                                          java.lang.Class recoveredValue133 = com.spire.presentation.packages.sprsqy.class;
                                          com.spire.presentation.packages.sprtwr recoveredValue134 = ((com.spire.presentation.packages.sprqjy)(recoveredValue131)).spr_u2519__u2590_((java.lang.Class)(recoveredValue133));
                                          if (recoveredValue134 == null) {
                                             com.spire.presentation.packages.sprmpaa recoveredValue135 = ((com.spire.presentation.packages.sprvzaa)(this)).spr_u2020_;
                                             com.spire.presentation.packages.sprcpaa recoveredValue137 = new com.spire.presentation.packages.sprcpaa((com.spire.presentation.packages.sprvzaa)(this), (com.spire.presentation.packages.sprqjy)(recoveredValue132), (com.spire.presentation.packages.sprksaa)(recoveredValue9));
                                             ((com.spire.presentation.packages.sprmpaa)(recoveredValue135)).spr_u2581__u322E__u20DE_((int)(recoveredValue120), (com.spire.presentation.packages.sprcpaa)(recoveredValue137));
                                             
                                             break joinrecoveredValue128;
                                          } else {
                                             com.spire.presentation.packages.sprmpaa recoveredValue139 = ((com.spire.presentation.packages.sprvzaa)(this)).spr_u2020_;
                                             com.spire.presentation.packages.sprowaa recoveredValue141 = new com.spire.presentation.packages.sprowaa((com.spire.presentation.packages.sprvzaa)(this), (com.spire.presentation.packages.sprqjy)(recoveredValue132), (com.spire.presentation.packages.sprksaa)(recoveredValue9));
                                             ((com.spire.presentation.packages.sprmpaa)(recoveredValue139)).spr_u2581__u322E__u20DE_((int)(recoveredValue120), (com.spire.presentation.packages.sprcpaa)(recoveredValue141));
                                             
                                             break joinrecoveredValue128;
                                          }
                                       }
                                       }
                                       int recoveredValue143 = recoveredValue120 + (1);
                                       int recoveredValue144 = (int)(recoveredValue143);
                                       int recoveredValue145 = (int)(recoveredValue143);
                                       recoveredValue120 = recoveredValue144;
                                       recoveredValue121 = recoveredValue145;
                                       continue looprecoveredValue122;
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprjoaa recoveredValue146 = ((com.spire.presentation.packages.sprksaa)(recoveredValue9)).spr_u25CF__u258A_();
                              com.spire.presentation.packages.sprjmy recoveredValue147 = ((com.spire.presentation.packages.sprjoaa)(recoveredValue146)).spr_u2326__u25A2_();
                              int recoveredValue148 = ((com.spire.presentation.packages.sprjmy)(recoveredValue147)).spr_u2026__u2587_();
                              if (recoveredValue148 == 0) {
                                 if (recoveredValue52 == null) {
                                    int recoveredValue149 = recoveredValue1 + (1);
                                    int recoveredValue150 = (int)(recoveredValue149);
                                    int recoveredValue151 = (int)(recoveredValue149);
                                    recoveredValue1 = recoveredValue150;
                                    recoveredValue2 = recoveredValue151;
                                    continue looprecoveredValue3;
                                 } else {
                                    int recoveredValue152 = 0;
                                    int recoveredValue153 = (int)(recoveredValue152);
                                    int recoveredValue154 = (int)(0);
                                    looprecoveredValue155: while (true) {
                                       int recoveredValue156 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       if (recoveredValue154 >= recoveredValue156) {
                                          int recoveredValue157 = recoveredValue1 + (1);
                                          int recoveredValue158 = (int)(recoveredValue157);
                                          int recoveredValue159 = (int)(recoveredValue157);
                                          recoveredValue1 = recoveredValue158;
                                          recoveredValue2 = recoveredValue159;
                                          continue looprecoveredValue3;
                                       } else {
                                          int recoveredValue160 = ((com.spire.presentation.packages.sproky)(recoveredValue52)).spr_u2595__u258F_();
                                          joinrecoveredValue161: {
                                    if (recoveredValue160 != recoveredValue153) {
                                             
                                             break joinrecoveredValue161;
                                          } else {
                                             java.lang.Object recoveredValue163 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue153));
                                             com.spire.presentation.packages.sprqjy recoveredValue164 = (com.spire.presentation.packages.sprqjy)((java.lang.Object)(recoveredValue163));
                                             com.spire.presentation.packages.sprqjy recoveredValue165 = recoveredValue164;
                                             java.lang.Class recoveredValue166 = com.spire.presentation.packages.sprsqy.class;
                                             com.spire.presentation.packages.sprtwr recoveredValue167 = ((com.spire.presentation.packages.sprqjy)(recoveredValue164)).spr_u2519__u2590_((java.lang.Class)(recoveredValue166));
                                             if (recoveredValue167 == null) {
                                                com.spire.presentation.packages.sprmpaa recoveredValue168 = ((com.spire.presentation.packages.sprvzaa)(this)).spr_u2020_;
                                                com.spire.presentation.packages.sprcpaa recoveredValue170 = new com.spire.presentation.packages.sprcpaa((com.spire.presentation.packages.sprvzaa)(this), (com.spire.presentation.packages.sprqjy)(recoveredValue165), (com.spire.presentation.packages.sprksaa)(recoveredValue9));
                                                ((com.spire.presentation.packages.sprmpaa)(recoveredValue168)).spr_u2581__u322E__u20DE_((int)(recoveredValue153), (com.spire.presentation.packages.sprcpaa)(recoveredValue170));
                                                
                                                break joinrecoveredValue161;
                                             } else {
                                                com.spire.presentation.packages.sprmpaa recoveredValue172 = ((com.spire.presentation.packages.sprvzaa)(this)).spr_u2020_;
                                                com.spire.presentation.packages.sprowaa recoveredValue174 = new com.spire.presentation.packages.sprowaa((com.spire.presentation.packages.sprvzaa)(this), (com.spire.presentation.packages.sprqjy)(recoveredValue165), (com.spire.presentation.packages.sprksaa)(recoveredValue9));
                                                ((com.spire.presentation.packages.sprmpaa)(recoveredValue172)).spr_u2581__u322E__u20DE_((int)(recoveredValue153), (com.spire.presentation.packages.sprcpaa)(recoveredValue174));
                                                
                                                break joinrecoveredValue161;
                                             }
                                          }
                                          }
                                          int recoveredValue176 = recoveredValue153 + (1);
                                          int recoveredValue177 = (int)(recoveredValue176);
                                          int recoveredValue178 = (int)(recoveredValue176);
                                          recoveredValue153 = recoveredValue177;
                                          recoveredValue154 = recoveredValue178;
                                          continue looprecoveredValue155;
                                       }
                                    }
                                 }
                              } else {
                                 java.lang.Class recoveredValue179 = com.spire.presentation.packages.sprsqy.class;
                                 com.spire.presentation.packages.sprtwr recoveredValue180 = ((com.spire.presentation.packages.sprqjy)(recoveredValue43)).spr_u2519__u2590_((java.lang.Class)(recoveredValue179));
                                 joinrecoveredValue181: {
                           if (recoveredValue180 == null) {
                                    com.spire.presentation.packages.sprmpaa recoveredValue182 = ((com.spire.presentation.packages.sprvzaa)(this)).spr_u2020_;
                                    com.spire.presentation.packages.sprjoaa recoveredValue183 = ((com.spire.presentation.packages.sprksaa)(recoveredValue9)).spr_u25CF__u258A_();
                                    com.spire.presentation.packages.sprjmy recoveredValue184 = ((com.spire.presentation.packages.sprjoaa)(recoveredValue183)).spr_u2326__u25A2_();
                                    int recoveredValue185 = ((com.spire.presentation.packages.sprjmy)(recoveredValue184)).spr_u2517__u258F_();
                                    com.spire.presentation.packages.sprcpaa recoveredValue187 = new com.spire.presentation.packages.sprcpaa((com.spire.presentation.packages.sprvzaa)(this), (com.spire.presentation.packages.sprqjy)(recoveredValue43), (com.spire.presentation.packages.sprksaa)(recoveredValue9));
                                    ((com.spire.presentation.packages.sprmpaa)(recoveredValue182)).spr_u2581__u322E__u20DE_((int)(recoveredValue185), (com.spire.presentation.packages.sprcpaa)(recoveredValue187));
                                    
                                    break joinrecoveredValue181;
                                 } else {
                                    com.spire.presentation.packages.sprmpaa recoveredValue189 = ((com.spire.presentation.packages.sprvzaa)(this)).spr_u2020_;
                                    com.spire.presentation.packages.sprjoaa recoveredValue190 = ((com.spire.presentation.packages.sprksaa)(recoveredValue9)).spr_u25CF__u258A_();
                                    com.spire.presentation.packages.sprjmy recoveredValue191 = ((com.spire.presentation.packages.sprjoaa)(recoveredValue190)).spr_u2326__u25A2_();
                                    int recoveredValue192 = ((com.spire.presentation.packages.sprjmy)(recoveredValue191)).spr_u2517__u258F_();
                                    com.spire.presentation.packages.sprowaa recoveredValue194 = new com.spire.presentation.packages.sprowaa((com.spire.presentation.packages.sprvzaa)(this), (com.spire.presentation.packages.sprqjy)(recoveredValue43), (com.spire.presentation.packages.sprksaa)(recoveredValue9));
                                    ((com.spire.presentation.packages.sprmpaa)(recoveredValue189)).spr_u2581__u322E__u20DE_((int)(recoveredValue192), (com.spire.presentation.packages.sprcpaa)(recoveredValue194));
                                    
                                    break joinrecoveredValue181;
                                 }
                                 }
                                 int recoveredValue196 = recoveredValue1 + (1);
                                 int recoveredValue197 = (int)(recoveredValue196);
                                 int recoveredValue198 = (int)(recoveredValue196);
                                 recoveredValue1 = recoveredValue197;
                                 recoveredValue2 = recoveredValue198;
                                 continue looprecoveredValue3;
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
