package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprehca implements sproq {
   private sprwvn spr_u203C_ = new sprwvn();
   private boolean spr_u201D_ = false;
   private sprkcca spr_u2031_ = null;

   public void spr_u2594__u2153_/* $VF was: spr▔⅓ */(sprhfr sprhfr, sprkcca sprkcca) {
      if (sprhfr != null) {
         this.spr_u2031_ = sprkcca;
         this.spr_u201D_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("recolorstate", "", false);
         sprhfr[] a;
         int i = (a = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("recolorinfoentry", "urn:schemas-microsoft-com:office:powerpoint")).length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            sprhfr sprhfrx = a[ax];
            sprvxba axx = new sprvxba();
            axx.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
            ax++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, axx);
         }
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u203C_.iterator();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_.size();
   }

   public void spr_u203B__u253A_(com.spire.presentation.packages.sprhfr arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprehca)(this)).spr_u2593__u00AC_();
      if (!(recoveredValue0 != 0)) {
         return;
      }
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = (java.lang.Object)((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprhfr recoveredValue99;
      tryExitrecoveredValue3: {
try {
         java.lang.String recoveredValue4 = "recolorinfo";
         java.lang.String recoveredValue5 = "urn:schemas-microsoft-com:office:powerpoint";
         com.spire.presentation.packages.sprhfr recoveredValue6 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue4), (java.lang.String)(recoveredValue5));
         com.spire.presentation.packages.sprhfr recoveredValue7 = recoveredValue6;
         recoveredValue2 = (java.lang.Object)(recoveredValue7);
         recoveredValue99 = (com.spire.presentation.packages.sprhfr)(recoveredValue7);
         break tryExitrecoveredValue3;
      } catch (java.lang.IllegalAccessException recoveredValue9) {
         java.lang.Object recoveredValue10 = recoveredValue2;
         ((java.lang.IllegalAccessException)(recoveredValue9)).printStackTrace();
         java.lang.String recoveredValue11 = "recolorstate";
         boolean recoveredValue12 = ((com.spire.presentation.packages.sprehca)(this)).spr_u201D_;
         if ((recoveredValue12 ? 1 : 0) == 0) {
            java.lang.String recoveredValue13 = "f";
            ((com.spire.presentation.packages.sprhfr)(recoveredValue10)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue13));
            java.lang.String recoveredValue14 = "numcolors";
            java.lang.String recoveredValue15 = "";
            int recoveredValue16 = ((com.spire.presentation.packages.sprehca)(this)).spr_u2593__u00AC_();
            ((com.spire.presentation.packages.sprhfr)(recoveredValue10)).spr_u3027__u253B_((java.lang.String)(recoveredValue14), (java.lang.String)(recoveredValue15), (int)(recoveredValue16));
            com.spire.presentation.packages.sprwvn recoveredValue17 = ((com.spire.presentation.packages.sprehca)(this)).spr_u203C_;
            java.util.Iterator recoveredValue18 = ((java.lang.Iterable)(recoveredValue17)).iterator();
            java.util.Iterator recoveredValue19 = recoveredValue18;
            java.util.Iterator recoveredValue20 = (java.util.Iterator)(recoveredValue18);
            looprecoveredValue21: while (true) {
               boolean recoveredValue22 = ((java.util.Iterator)(recoveredValue20)).hasNext();
               if ((recoveredValue22 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue23 = ((java.util.Iterator)(recoveredValue19)).next();
                  com.spire.presentation.packages.sprvxba recoveredValue24 = (com.spire.presentation.packages.sprvxba)((java.lang.Object)(recoveredValue23));
                  ((com.spire.presentation.packages.sprvxba)(recoveredValue24)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue10)));
                  java.util.Iterator recoveredValue25 = (java.util.Iterator)(recoveredValue19);
                  recoveredValue20 = recoveredValue25;
                  continue looprecoveredValue21;
               }
            }
         } else {
            java.lang.String recoveredValue26 = "t";
            ((com.spire.presentation.packages.sprhfr)(recoveredValue10)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue26));
            java.lang.String recoveredValue27 = "numcolors";
            java.lang.String recoveredValue28 = "";
            int recoveredValue29 = ((com.spire.presentation.packages.sprehca)(this)).spr_u2593__u00AC_();
            ((com.spire.presentation.packages.sprhfr)(recoveredValue10)).spr_u3027__u253B_((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue28), (int)(recoveredValue29));
            com.spire.presentation.packages.sprwvn recoveredValue30 = ((com.spire.presentation.packages.sprehca)(this)).spr_u203C_;
            java.util.Iterator recoveredValue31 = ((java.lang.Iterable)(recoveredValue30)).iterator();
            java.util.Iterator recoveredValue32 = recoveredValue31;
            java.util.Iterator recoveredValue33 = (java.util.Iterator)(recoveredValue31);
            looprecoveredValue34: while (true) {
               boolean recoveredValue35 = ((java.util.Iterator)(recoveredValue33)).hasNext();
               if ((recoveredValue35 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue36 = ((java.util.Iterator)(recoveredValue32)).next();
                  com.spire.presentation.packages.sprvxba recoveredValue37 = (com.spire.presentation.packages.sprvxba)((java.lang.Object)(recoveredValue36));
                  ((com.spire.presentation.packages.sprvxba)(recoveredValue37)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue10)));
                  java.util.Iterator recoveredValue38 = (java.util.Iterator)(recoveredValue32);
                  recoveredValue33 = recoveredValue38;
                  continue looprecoveredValue34;
               }
            }
         }
      } catch (java.lang.reflect.InvocationTargetException recoveredValue39) {
         java.lang.Object recoveredValue40 = recoveredValue2;
         ((java.lang.reflect.InvocationTargetException)(recoveredValue39)).printStackTrace();
         java.lang.String recoveredValue41 = "recolorstate";
         boolean recoveredValue42 = ((com.spire.presentation.packages.sprehca)(this)).spr_u201D_;
         if ((recoveredValue42 ? 1 : 0) == 0) {
            java.lang.String recoveredValue43 = "f";
            ((com.spire.presentation.packages.sprhfr)(recoveredValue40)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue41), (java.lang.String)(recoveredValue43));
            java.lang.String recoveredValue44 = "numcolors";
            java.lang.String recoveredValue45 = "";
            int recoveredValue46 = ((com.spire.presentation.packages.sprehca)(this)).spr_u2593__u00AC_();
            ((com.spire.presentation.packages.sprhfr)(recoveredValue40)).spr_u3027__u253B_((java.lang.String)(recoveredValue44), (java.lang.String)(recoveredValue45), (int)(recoveredValue46));
            com.spire.presentation.packages.sprwvn recoveredValue47 = ((com.spire.presentation.packages.sprehca)(this)).spr_u203C_;
            java.util.Iterator recoveredValue48 = ((java.lang.Iterable)(recoveredValue47)).iterator();
            java.util.Iterator recoveredValue49 = recoveredValue48;
            java.util.Iterator recoveredValue50 = (java.util.Iterator)(recoveredValue48);
            looprecoveredValue51: while (true) {
               boolean recoveredValue52 = ((java.util.Iterator)(recoveredValue50)).hasNext();
               if ((recoveredValue52 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue53 = ((java.util.Iterator)(recoveredValue49)).next();
                  com.spire.presentation.packages.sprvxba recoveredValue54 = (com.spire.presentation.packages.sprvxba)((java.lang.Object)(recoveredValue53));
                  ((com.spire.presentation.packages.sprvxba)(recoveredValue54)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue40)));
                  java.util.Iterator recoveredValue55 = (java.util.Iterator)(recoveredValue49);
                  recoveredValue50 = recoveredValue55;
                  continue looprecoveredValue51;
               }
            }
         } else {
            java.lang.String recoveredValue56 = "t";
            ((com.spire.presentation.packages.sprhfr)(recoveredValue40)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue41), (java.lang.String)(recoveredValue56));
            java.lang.String recoveredValue57 = "numcolors";
            java.lang.String recoveredValue58 = "";
            int recoveredValue59 = ((com.spire.presentation.packages.sprehca)(this)).spr_u2593__u00AC_();
            ((com.spire.presentation.packages.sprhfr)(recoveredValue40)).spr_u3027__u253B_((java.lang.String)(recoveredValue57), (java.lang.String)(recoveredValue58), (int)(recoveredValue59));
            com.spire.presentation.packages.sprwvn recoveredValue60 = ((com.spire.presentation.packages.sprehca)(this)).spr_u203C_;
            java.util.Iterator recoveredValue61 = ((java.lang.Iterable)(recoveredValue60)).iterator();
            java.util.Iterator recoveredValue62 = recoveredValue61;
            java.util.Iterator recoveredValue63 = (java.util.Iterator)(recoveredValue61);
            looprecoveredValue64: while (true) {
               boolean recoveredValue65 = ((java.util.Iterator)(recoveredValue63)).hasNext();
               if ((recoveredValue65 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue66 = ((java.util.Iterator)(recoveredValue62)).next();
                  com.spire.presentation.packages.sprvxba recoveredValue67 = (com.spire.presentation.packages.sprvxba)((java.lang.Object)(recoveredValue66));
                  ((com.spire.presentation.packages.sprvxba)(recoveredValue67)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue40)));
                  java.util.Iterator recoveredValue68 = (java.util.Iterator)(recoveredValue62);
                  recoveredValue63 = recoveredValue68;
                  continue looprecoveredValue64;
               }
            }
         }
      } catch (java.lang.InstantiationException recoveredValue69) {
         java.lang.Object recoveredValue70 = recoveredValue2;
         ((java.lang.InstantiationException)(recoveredValue69)).printStackTrace();
         java.lang.String recoveredValue71 = "recolorstate";
         boolean recoveredValue72 = ((com.spire.presentation.packages.sprehca)(this)).spr_u201D_;
         if ((recoveredValue72 ? 1 : 0) == 0) {
            java.lang.String recoveredValue73 = "f";
            ((com.spire.presentation.packages.sprhfr)(recoveredValue70)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue71), (java.lang.String)(recoveredValue73));
            java.lang.String recoveredValue74 = "numcolors";
            java.lang.String recoveredValue75 = "";
            int recoveredValue76 = ((com.spire.presentation.packages.sprehca)(this)).spr_u2593__u00AC_();
            ((com.spire.presentation.packages.sprhfr)(recoveredValue70)).spr_u3027__u253B_((java.lang.String)(recoveredValue74), (java.lang.String)(recoveredValue75), (int)(recoveredValue76));
            com.spire.presentation.packages.sprwvn recoveredValue77 = ((com.spire.presentation.packages.sprehca)(this)).spr_u203C_;
            java.util.Iterator recoveredValue78 = ((java.lang.Iterable)(recoveredValue77)).iterator();
            java.util.Iterator recoveredValue79 = recoveredValue78;
            java.util.Iterator recoveredValue80 = (java.util.Iterator)(recoveredValue78);
            looprecoveredValue81: while (true) {
               boolean recoveredValue82 = ((java.util.Iterator)(recoveredValue80)).hasNext();
               if ((recoveredValue82 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue83 = ((java.util.Iterator)(recoveredValue79)).next();
                  com.spire.presentation.packages.sprvxba recoveredValue84 = (com.spire.presentation.packages.sprvxba)((java.lang.Object)(recoveredValue83));
                  ((com.spire.presentation.packages.sprvxba)(recoveredValue84)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue70)));
                  java.util.Iterator recoveredValue85 = (java.util.Iterator)(recoveredValue79);
                  recoveredValue80 = recoveredValue85;
                  continue looprecoveredValue81;
               }
            }
         } else {
            java.lang.String recoveredValue86 = "t";
            ((com.spire.presentation.packages.sprhfr)(recoveredValue70)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue71), (java.lang.String)(recoveredValue86));
            java.lang.String recoveredValue87 = "numcolors";
            java.lang.String recoveredValue88 = "";
            int recoveredValue89 = ((com.spire.presentation.packages.sprehca)(this)).spr_u2593__u00AC_();
            ((com.spire.presentation.packages.sprhfr)(recoveredValue70)).spr_u3027__u253B_((java.lang.String)(recoveredValue87), (java.lang.String)(recoveredValue88), (int)(recoveredValue89));
            com.spire.presentation.packages.sprwvn recoveredValue90 = ((com.spire.presentation.packages.sprehca)(this)).spr_u203C_;
            java.util.Iterator recoveredValue91 = ((java.lang.Iterable)(recoveredValue90)).iterator();
            java.util.Iterator recoveredValue92 = recoveredValue91;
            java.util.Iterator recoveredValue93 = (java.util.Iterator)(recoveredValue91);
            looprecoveredValue94: while (true) {
               boolean recoveredValue95 = ((java.util.Iterator)(recoveredValue93)).hasNext();
               if ((recoveredValue95 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue96 = ((java.util.Iterator)(recoveredValue92)).next();
                  com.spire.presentation.packages.sprvxba recoveredValue97 = (com.spire.presentation.packages.sprvxba)((java.lang.Object)(recoveredValue96));
                  ((com.spire.presentation.packages.sprvxba)(recoveredValue97)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue70)));
                  java.util.Iterator recoveredValue98 = (java.util.Iterator)(recoveredValue92);
                  recoveredValue93 = recoveredValue98;
                  continue looprecoveredValue94;
               }
            }
         }
      }
      }
      java.lang.String recoveredValue100 = "recolorstate";
      boolean recoveredValue101 = ((com.spire.presentation.packages.sprehca)(this)).spr_u201D_;
      if ((recoveredValue101 ? 1 : 0) == 0) {
         java.lang.String recoveredValue102 = "f";
         ((com.spire.presentation.packages.sprhfr)(recoveredValue99)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue100), (java.lang.String)(recoveredValue102));
         java.lang.String recoveredValue103 = "numcolors";
         java.lang.String recoveredValue104 = "";
         int recoveredValue105 = ((com.spire.presentation.packages.sprehca)(this)).spr_u2593__u00AC_();
         ((com.spire.presentation.packages.sprhfr)(recoveredValue99)).spr_u3027__u253B_((java.lang.String)(recoveredValue103), (java.lang.String)(recoveredValue104), (int)(recoveredValue105));
         com.spire.presentation.packages.sprwvn recoveredValue106 = ((com.spire.presentation.packages.sprehca)(this)).spr_u203C_;
         java.util.Iterator recoveredValue107 = ((java.lang.Iterable)(recoveredValue106)).iterator();
         java.util.Iterator recoveredValue108 = recoveredValue107;
         java.util.Iterator recoveredValue109 = (java.util.Iterator)(recoveredValue107);
         looprecoveredValue110: while (true) {
            boolean recoveredValue111 = ((java.util.Iterator)(recoveredValue109)).hasNext();
            if ((recoveredValue111 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue112 = ((java.util.Iterator)(recoveredValue108)).next();
               com.spire.presentation.packages.sprvxba recoveredValue113 = (com.spire.presentation.packages.sprvxba)((java.lang.Object)(recoveredValue112));
               ((com.spire.presentation.packages.sprvxba)(recoveredValue113)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue99));
               java.util.Iterator recoveredValue114 = (java.util.Iterator)(recoveredValue108);
               recoveredValue109 = recoveredValue114;
               continue looprecoveredValue110;
            }
         }
      } else {
         java.lang.String recoveredValue115 = "t";
         ((com.spire.presentation.packages.sprhfr)(recoveredValue99)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue100), (java.lang.String)(recoveredValue115));
         java.lang.String recoveredValue116 = "numcolors";
         java.lang.String recoveredValue117 = "";
         int recoveredValue118 = ((com.spire.presentation.packages.sprehca)(this)).spr_u2593__u00AC_();
         ((com.spire.presentation.packages.sprhfr)(recoveredValue99)).spr_u3027__u253B_((java.lang.String)(recoveredValue116), (java.lang.String)(recoveredValue117), (int)(recoveredValue118));
         com.spire.presentation.packages.sprwvn recoveredValue119 = ((com.spire.presentation.packages.sprehca)(this)).spr_u203C_;
         java.util.Iterator recoveredValue120 = ((java.lang.Iterable)(recoveredValue119)).iterator();
         java.util.Iterator recoveredValue121 = recoveredValue120;
         java.util.Iterator recoveredValue122 = (java.util.Iterator)(recoveredValue120);
         looprecoveredValue123: while (true) {
            boolean recoveredValue124 = ((java.util.Iterator)(recoveredValue122)).hasNext();
            if ((recoveredValue124 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue125 = ((java.util.Iterator)(recoveredValue121)).next();
               com.spire.presentation.packages.sprvxba recoveredValue126 = (com.spire.presentation.packages.sprvxba)((java.lang.Object)(recoveredValue125));
               ((com.spire.presentation.packages.sprvxba)(recoveredValue126)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue99));
               java.util.Iterator recoveredValue127 = (java.util.Iterator)(recoveredValue121);
               recoveredValue122 = recoveredValue127;
               continue looprecoveredValue123;
            }
         }
      }
   }
}
