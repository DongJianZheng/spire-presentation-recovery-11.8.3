package com.spire.presentation.packages;



import java.lang.reflect.InvocationTargetException;

import java.util.Iterator;



public class sprlgr extends sprlar {

   public sprarr spr_u00A7_;

   public sprbor spr_u2046_;

   public sprwvn spr_u2122_;

   public sprxpr spr_u2021_;

   public sprwvn spr_u2022_ = new sprwvn();

   public sprwvn spr_u00AE_;

   private static sprvqz spr_u00A9_;

   public sprwvn spr_u2019_;

   private static sprvqz spr_u00B6_;

   public String spr_u201C_;

   public sprwvn spr_u2018_ = new sprwvn();

   public String spr_u2020_;

   private static sprvqz spr_u2026_;

   public sprwvn spr_u203C_ = new sprwvn();

   private static sprvqz spr_u201D_;

   private static sprvqz spr_u2031_;



   @Override

   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {

      this.spr_u2021_ = sprxpr.spr_u2020__u253F_/* $VF was: spr†┿ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u00B6_, "arg", "", 0));

      this.spr_u00A7_ = sprarr.spr_u2153__u253E_/* $VF was: spr⅓┾ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "func", "", 0));

      this.spr_u2046_ = sprbor.spr_u3180__u253F_/* $VF was: sprㆀ┿ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "op", "", 0));

      this.spr_u201C_ = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("val", "");

      this.spr_u2020_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", "", "");

      this.spr_u2022_.clear();

      String s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("axis", "", "");

      char[] achar = new char[1];

      boolean flag = true;

      achar[0] = ' ';

      String[] astring = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);

      int i = astring.length;



      int j;

      for (int i2 = j = 0; i2 < i; i2 = ++j) {

         String a;

         if ((a = astring[j]).length() != 0) {

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2022_, spr_u2026_.spr_u251A_/* $VF was: spr┚ */(a));

         }

      }



      this.spr_u203C_.clear();

      s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("ptType", "", "");

      achar = new char[1];

      flag = true;

      achar[0] = ' ';

      String[] astring1 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);

      j = astring1.length;



      int l;

      for (int j2 = l = 0; j2 < j; j2 = ++l) {

         String a;

         if ((a = astring1[l]).length() != 0) {

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, spr_u00A9_.spr_u251A_/* $VF was: spr┚ */(a));

         }

      }



      this.spr_u2018_.clear();

      s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("cnt", "", "");

      achar = new char[1];

      flag = true;

      achar[0] = ' ';

      String[] astring2 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);

      l = astring2.length;



      int i1;

      for (int k2 = i1 = 0; k2 < l; k2 = ++i1) {

         String a;

         if ((a = astring2[i1]).length() != 0) {

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2018_, Integer.parseInt(a));

         }

      }



      this.spr_u00AE_.clear();

      s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("st", "", "");

      achar = new char[1];

      flag = true;

      achar[0] = ' ';

      String[] astring3 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);

      i1 = astring3.length;



      int j1;

      for (int l2 = j1 = 0; l2 < i1; l2 = ++j1) {

         String a;

         if ((a = astring3[j1]).length() != 0) {

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00AE_, Integer.parseInt(a));

         }

      }



      this.spr_u2122_.clear();

      s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("step", "", "");

      achar = new char[1];

      flag = true;

      achar[0] = ' ';

      String[] astring4 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);

      j1 = astring4.length;



      int k1;

      for (int i3 = k1 = 0; i3 < j1; i3 = ++k1) {

         String a;

         if ((a = astring4[k1]).length() != 0) {

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2122_, Integer.parseInt(a));

         }

      }



      this.spr_u2019_.clear();

      s6 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("hideLastTrans", "", "");

      achar = new char[1];

      flag = true;

      achar[0] = ' ';

      String[] astring5 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s6, achar);

      k1 = astring5.length;



      int l1;

      for (int j3 = l1 = 0; j3 < k1; j3 = ++l1) {

         String a;

         if ((a = astring5[l1]).length() != 0) {

            int k = 1;

            if ("false".equals(a) || "0".equals(a) || "False".equals(a) || "f".equals(a)) {

               k = 0;

            }



            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2019_, Boolean.valueOf(k != 0));

         }

      }



      super.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);

   }



   // $VF: Unable to simplify switch on enum

   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)

   public boolean spr_u2541__u253B_(com.spire.presentation.packages.sprckr arg0) throws com.spire.presentation.packages.sprftaa {
      com.spire.presentation.packages.sprwgr recoveredValue0 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u00A9_;
      com.spire.presentation.packages.sprwgr recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprwvn recoveredValue2 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2022_;
      com.spire.presentation.packages.sprwvn recoveredValue3 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u203C_;
      com.spire.presentation.packages.sprwvn recoveredValue4 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2018_;
      com.spire.presentation.packages.sprwvn recoveredValue5 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u00AE_;
      com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2122_;
      com.spire.presentation.packages.sprwvn recoveredValue7 = ((com.spire.presentation.packages.sprwgr)(recoveredValue0)).spr_u2247__u253F_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (com.spire.presentation.packages.sprwvn)(recoveredValue3), (com.spire.presentation.packages.sprwvn)(recoveredValue4), (com.spire.presentation.packages.sprwvn)(recoveredValue5), (com.spire.presentation.packages.sprwvn)(recoveredValue6), (com.spire.presentation.packages.sprckr)(arg0));
      com.spire.presentation.packages.sprwvn recoveredValue8 = recoveredValue7;
      java.lang.String recoveredValue9 = "";
      java.lang.String recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = com.spire.presentation.packages.sprrer.spr_u2031_;
      com.spire.presentation.packages.sprarr recoveredValue12 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u00A7_;
      int recoveredValue13 = ((com.spire.presentation.packages.sprarr)(recoveredValue12)).ordinal();
      int recoveredValue14 = recoveredValue11[recoveredValue13];
      switch ((int)(recoveredValue14)) {
         case 1: {
         java.lang.String recoveredValue15 = (java.lang.String)(recoveredValue10);
         com.spire.presentation.packages.sprwvn recoveredValue16 = (com.spire.presentation.packages.sprwvn)(recoveredValue8);
         looprecoveredValue17: while (true) {
            if (0 != 0) {
               java.lang.String recoveredValue18 = (java.lang.String)(recoveredValue15);
               com.spire.presentation.packages.sprwvn recoveredValue19 = (com.spire.presentation.packages.sprwvn)(recoveredValue16);
               recoveredValue15 = recoveredValue18;
               recoveredValue16 = recoveredValue19;
               continue looprecoveredValue17;
            } else {
               int recoveredValue20 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
               int recoveredValue21 = recoveredValue20;
               java.lang.String recoveredValue22 = java.lang.Integer.toString((int)(recoveredValue20));
               java.lang.String recoveredValue23 = recoveredValue22;
               int recoveredValue24 = 0;
               int recoveredValue25 = 0;
               int recoveredValue26 = (int)(recoveredValue24);
               int recoveredValue27 = (int)(recoveredValue25);
               int recoveredValue41;
               int recoveredValue42;
               int recoveredValue43;
               tryExitrecoveredValue28: {
         try {
                  int recoveredValue29 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue23));
                  int recoveredValue30 = recoveredValue29;
                  recoveredValue26 = (int)(recoveredValue30);
                  java.lang.String recoveredValue31 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  int recoveredValue32 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue31));
                  int recoveredValue33 = recoveredValue32;
                  recoveredValue27 = (int)(recoveredValue33);
                  int recoveredValue34 = 1;
                  recoveredValue41 = (int)(recoveredValue30);
         recoveredValue42 = (int)(recoveredValue33);
         recoveredValue43 = (int)(recoveredValue34);
                  break tryExitrecoveredValue28;
               } catch (java.lang.NumberFormatException recoveredValue36) {
                  int recoveredValue37 = recoveredValue26;
                  int recoveredValue38 = recoveredValue27;
                  int recoveredValue39 = 0;
                  recoveredValue41 = (int)(recoveredValue37);
         recoveredValue42 = (int)(recoveredValue38);
         recoveredValue43 = (int)(recoveredValue39);
                  break tryExitrecoveredValue28;
               }
               }
               int recoveredValue44 = 0;
               int[] recoveredValue45 = com.spire.presentation.packages.sprrer.spr_u201D_;
               com.spire.presentation.packages.sprbor recoveredValue46 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
               int recoveredValue47 = ((com.spire.presentation.packages.sprbor)(recoveredValue46)).ordinal();
               int recoveredValue48 = recoveredValue45[recoveredValue47];
               switch ((int)(recoveredValue48)) {
                  case 1: {
                  int recoveredValue49 = (int)(recoveredValue44);
                  int recoveredValue50 = (int)(recoveredValue43);
                  looprecoveredValue51: while (true) {
                     if (!(0 != 0)) {
                        if (!(recoveredValue50 == 0)) {
                           int recoveredValue55;
                           joinrecoveredValue52: {
                     if (recoveredValue41 != recoveredValue42) {
                              recoveredValue55 = (int)(0);
                              break joinrecoveredValue52;
                           } else {
                              recoveredValue55 = (int)(1);
                              break joinrecoveredValue52;
                           }
                           }
                           int recoveredValue56 = recoveredValue55;
                           return ((recoveredValue56 & 1) != 0);
                        }
                        java.lang.String recoveredValue57 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                        boolean recoveredValue58 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue23), (java.lang.String)(recoveredValue57));
                        boolean recoveredValue59 = recoveredValue58;
                        return recoveredValue58;
                     }
                     int recoveredValue60 = (int)(recoveredValue49);
                     int recoveredValue61 = (int)(recoveredValue50);
                     recoveredValue49 = recoveredValue60;
                     recoveredValue50 = recoveredValue61;
                     continue looprecoveredValue51;
                  }
                  }
                  case 2: {
                  if (!(recoveredValue43 == 0)) {
                     int recoveredValue65;
                     joinrecoveredValue62: {
               if (recoveredValue41 == recoveredValue42) {
                        recoveredValue65 = (int)(0);
                        break joinrecoveredValue62;
                     } else {
                        recoveredValue65 = (int)(1);
                        break joinrecoveredValue62;
                     }
                     }
                     int recoveredValue66 = recoveredValue65;
                     return ((recoveredValue66 & 1) != 0);
                  }
                  java.lang.String recoveredValue67 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  boolean recoveredValue68 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue23), (java.lang.String)(recoveredValue67));
                  int recoveredValue72;
                  joinrecoveredValue69: {
            if ((recoveredValue68 ? 1 : 0) != 0) {
                     recoveredValue72 = (int)(0);
                     break joinrecoveredValue69;
                  } else {
                     recoveredValue72 = (int)(1);
                     break joinrecoveredValue69;
                  }
                  }
                  int recoveredValue73 = recoveredValue72;
                  return ((recoveredValue73 & 1) != 0);
                  }
                  case 3: {
                  if (!(recoveredValue43 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue77 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue77;
                  }
                  int recoveredValue81;
                  joinrecoveredValue78: {
            if (recoveredValue41 <= recoveredValue42) {
                     recoveredValue81 = (int)(0);
                     break joinrecoveredValue78;
                  } else {
                     recoveredValue81 = (int)(1);
                     break joinrecoveredValue78;
                  }
                  }
                  int recoveredValue82 = recoveredValue81;
                  return ((recoveredValue82 & 1) != 0);
                  }
                  case 4: {
                  if (!(recoveredValue43 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue86 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue86;
                  }
                  int recoveredValue90;
                  joinrecoveredValue87: {
            if (recoveredValue41 < recoveredValue42) {
                     recoveredValue90 = (int)(0);
                     break joinrecoveredValue87;
                  } else {
                     recoveredValue90 = (int)(1);
                     break joinrecoveredValue87;
                  }
                  }
                  int recoveredValue91 = recoveredValue90;
                  return ((recoveredValue91 & 1) != 0);
                  }
                  case 5: {
                  if (!(recoveredValue43 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue95 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue95;
                  }
                  int recoveredValue99;
                  joinrecoveredValue96: {
            if (recoveredValue41 >= recoveredValue42) {
                     recoveredValue99 = (int)(0);
                     break joinrecoveredValue96;
                  } else {
                     recoveredValue99 = (int)(1);
                     break joinrecoveredValue96;
                  }
                  }
                  int recoveredValue100 = recoveredValue99;
                  return ((recoveredValue100 & 1) != 0);
                  }
                  case 6: {
                  if (!(recoveredValue43 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue104 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue104;
                  }
                  int recoveredValue108;
                  joinrecoveredValue105: {
            if (recoveredValue41 > recoveredValue42) {
                     recoveredValue108 = (int)(0);
                     break joinrecoveredValue105;
                  } else {
                     recoveredValue108 = (int)(1);
                     break joinrecoveredValue105;
                  }
                  }
                  int recoveredValue109 = recoveredValue108;
                  return ((recoveredValue109 & 1) != 0);
                  }
                  default: {
                  return ((recoveredValue44 & 1) != 0);
                  }
               }
            }
         }
         }
         case 2: {
         int recoveredValue110 = 0;
         java.util.Iterator recoveredValue111 = ((java.lang.Iterable)(recoveredValue8)).iterator();
         java.util.Iterator recoveredValue112 = recoveredValue111;
         int recoveredValue113 = (int)(recoveredValue110);
         looprecoveredValue114: while (true) {
            boolean recoveredValue115 = ((java.util.Iterator)(recoveredValue112)).hasNext();
            if ((recoveredValue115 ? 1 : 0) == 0) {
               java.lang.String recoveredValue116 = java.lang.Integer.toString((int)(recoveredValue113));
               java.lang.String recoveredValue117 = recoveredValue116;
               int recoveredValue118 = 0;
               int recoveredValue119 = 0;
               int recoveredValue120 = (int)(recoveredValue118);
               int recoveredValue121 = (int)(recoveredValue119);
               int recoveredValue135;
               int recoveredValue136;
               int recoveredValue137;
               tryExitrecoveredValue122: {
         try {
                  int recoveredValue123 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue117));
                  int recoveredValue124 = recoveredValue123;
                  recoveredValue120 = (int)(recoveredValue124);
                  java.lang.String recoveredValue125 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  int recoveredValue126 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue125));
                  int recoveredValue127 = recoveredValue126;
                  recoveredValue121 = (int)(recoveredValue127);
                  int recoveredValue128 = 1;
                  recoveredValue135 = (int)(recoveredValue124);
         recoveredValue136 = (int)(recoveredValue127);
         recoveredValue137 = (int)(recoveredValue128);
                  break tryExitrecoveredValue122;
               } catch (java.lang.NumberFormatException recoveredValue130) {
                  int recoveredValue131 = recoveredValue120;
                  int recoveredValue132 = recoveredValue121;
                  int recoveredValue133 = 0;
                  recoveredValue135 = (int)(recoveredValue131);
         recoveredValue136 = (int)(recoveredValue132);
         recoveredValue137 = (int)(recoveredValue133);
                  break tryExitrecoveredValue122;
               }
               }
               int recoveredValue138 = 0;
               int[] recoveredValue139 = com.spire.presentation.packages.sprrer.spr_u201D_;
               com.spire.presentation.packages.sprbor recoveredValue140 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
               int recoveredValue141 = ((com.spire.presentation.packages.sprbor)(recoveredValue140)).ordinal();
               int recoveredValue142 = recoveredValue139[recoveredValue141];
               switch ((int)(recoveredValue142)) {
                  case 1: {
                  int recoveredValue143 = (int)(recoveredValue138);
                  int recoveredValue144 = (int)(recoveredValue137);
                  looprecoveredValue145: while (true) {
                     if (!(0 != 0)) {
                        if (!(recoveredValue144 == 0)) {
                           int recoveredValue149;
                           joinrecoveredValue146: {
                     if (recoveredValue135 != recoveredValue136) {
                              recoveredValue149 = (int)(0);
                              break joinrecoveredValue146;
                           } else {
                              recoveredValue149 = (int)(1);
                              break joinrecoveredValue146;
                           }
                           }
                           int recoveredValue150 = recoveredValue149;
                           return ((recoveredValue150 & 1) != 0);
                        }
                        java.lang.String recoveredValue151 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                        boolean recoveredValue152 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue117), (java.lang.String)(recoveredValue151));
                        boolean recoveredValue153 = recoveredValue152;
                        return recoveredValue152;
                     }
                     int recoveredValue154 = (int)(recoveredValue143);
                     int recoveredValue155 = (int)(recoveredValue144);
                     recoveredValue143 = recoveredValue154;
                     recoveredValue144 = recoveredValue155;
                     continue looprecoveredValue145;
                  }
                  }
                  case 2: {
                  if (!(recoveredValue137 == 0)) {
                     int recoveredValue159;
                     joinrecoveredValue156: {
               if (recoveredValue135 == recoveredValue136) {
                        recoveredValue159 = (int)(0);
                        break joinrecoveredValue156;
                     } else {
                        recoveredValue159 = (int)(1);
                        break joinrecoveredValue156;
                     }
                     }
                     int recoveredValue160 = recoveredValue159;
                     return ((recoveredValue160 & 1) != 0);
                  }
                  java.lang.String recoveredValue161 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  boolean recoveredValue162 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue117), (java.lang.String)(recoveredValue161));
                  int recoveredValue166;
                  joinrecoveredValue163: {
            if ((recoveredValue162 ? 1 : 0) != 0) {
                     recoveredValue166 = (int)(0);
                     break joinrecoveredValue163;
                  } else {
                     recoveredValue166 = (int)(1);
                     break joinrecoveredValue163;
                  }
                  }
                  int recoveredValue167 = recoveredValue166;
                  return ((recoveredValue167 & 1) != 0);
                  }
                  case 3: {
                  if (!(recoveredValue137 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue171 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue171;
                  }
                  int recoveredValue175;
                  joinrecoveredValue172: {
            if (recoveredValue135 <= recoveredValue136) {
                     recoveredValue175 = (int)(0);
                     break joinrecoveredValue172;
                  } else {
                     recoveredValue175 = (int)(1);
                     break joinrecoveredValue172;
                  }
                  }
                  int recoveredValue176 = recoveredValue175;
                  return ((recoveredValue176 & 1) != 0);
                  }
                  case 4: {
                  if (!(recoveredValue137 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue180 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue180;
                  }
                  int recoveredValue184;
                  joinrecoveredValue181: {
            if (recoveredValue135 < recoveredValue136) {
                     recoveredValue184 = (int)(0);
                     break joinrecoveredValue181;
                  } else {
                     recoveredValue184 = (int)(1);
                     break joinrecoveredValue181;
                  }
                  }
                  int recoveredValue185 = recoveredValue184;
                  return ((recoveredValue185 & 1) != 0);
                  }
                  case 5: {
                  if (!(recoveredValue137 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue189 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue189;
                  }
                  int recoveredValue193;
                  joinrecoveredValue190: {
            if (recoveredValue135 >= recoveredValue136) {
                     recoveredValue193 = (int)(0);
                     break joinrecoveredValue190;
                  } else {
                     recoveredValue193 = (int)(1);
                     break joinrecoveredValue190;
                  }
                  }
                  int recoveredValue194 = recoveredValue193;
                  return ((recoveredValue194 & 1) != 0);
                  }
                  case 6: {
                  if (!(recoveredValue137 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue198 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue198;
                  }
                  int recoveredValue202;
                  joinrecoveredValue199: {
            if (recoveredValue135 > recoveredValue136) {
                     recoveredValue202 = (int)(0);
                     break joinrecoveredValue199;
                  } else {
                     recoveredValue202 = (int)(1);
                     break joinrecoveredValue199;
                  }
                  }
                  int recoveredValue203 = recoveredValue202;
                  return ((recoveredValue203 & 1) != 0);
                  }
                  default: {
                  return ((recoveredValue138 & 1) != 0);
                  }
               }
            } else {
               java.lang.Object recoveredValue204 = ((java.util.Iterator)(recoveredValue112)).next();
               com.spire.presentation.packages.sprair recoveredValue205 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue204));
               com.spire.presentation.packages.sprair recoveredValue206 = recoveredValue205;
               com.spire.presentation.packages.sprckr recoveredValue207 = ((com.spire.presentation.packages.sprwgr)(recoveredValue1)).spr_u252B__u253F_((com.spire.presentation.packages.sprair)(recoveredValue206));
               com.spire.presentation.packages.sprckr recoveredValue208 = recoveredValue207;
               int recoveredValue209 = ((com.spire.presentation.packages.sprckr)(recoveredValue207)).spr_u2020_;
               if (recoveredValue209 <= recoveredValue113) {
                  int recoveredValue210 = (int)(recoveredValue113);
                  recoveredValue113 = recoveredValue210;
                  continue looprecoveredValue114;
               } else {
                  int recoveredValue211 = ((com.spire.presentation.packages.sprckr)(recoveredValue208)).spr_u2020_;
                  int recoveredValue212 = recoveredValue211;
                  int recoveredValue213 = (int)(recoveredValue212);
                  recoveredValue113 = recoveredValue213;
                  continue looprecoveredValue114;
               }
            }
         }
         }
         case 3: {
         int recoveredValue214 = 0;
         java.lang.String recoveredValue215 = (java.lang.String)(recoveredValue10);
         int recoveredValue216 = (int)(recoveredValue214);
         int recoveredValue217 = (int)(0);
         looprecoveredValue218: while (true) {
            com.spire.presentation.packages.sprckr recoveredValue219 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u2019_;
            com.spire.presentation.diagrams.ISmartArtNodeCollection recoveredValue220 = ((com.spire.presentation.packages.sprckr)(recoveredValue219)).getChildNodes();
            int recoveredValue221 = ((com.spire.presentation.diagrams.ISmartArtNodeCollection)(recoveredValue220)).getCount();
            if (recoveredValue217 >= recoveredValue221) {
               int recoveredValue222 = 0;
               int recoveredValue223 = 0;
               int recoveredValue224 = (int)(recoveredValue222);
               int recoveredValue225 = (int)(recoveredValue223);
               int recoveredValue239;
               int recoveredValue240;
               int recoveredValue241;
               tryExitrecoveredValue226: {
         try {
                  int recoveredValue227 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue215));
                  int recoveredValue228 = recoveredValue227;
                  recoveredValue224 = (int)(recoveredValue228);
                  java.lang.String recoveredValue229 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  int recoveredValue230 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue229));
                  int recoveredValue231 = recoveredValue230;
                  recoveredValue225 = (int)(recoveredValue231);
                  int recoveredValue232 = 1;
                  recoveredValue239 = (int)(recoveredValue228);
         recoveredValue240 = (int)(recoveredValue231);
         recoveredValue241 = (int)(recoveredValue232);
                  break tryExitrecoveredValue226;
               } catch (java.lang.NumberFormatException recoveredValue234) {
                  int recoveredValue235 = recoveredValue224;
                  int recoveredValue236 = recoveredValue225;
                  int recoveredValue237 = 0;
                  recoveredValue239 = (int)(recoveredValue235);
         recoveredValue240 = (int)(recoveredValue236);
         recoveredValue241 = (int)(recoveredValue237);
                  break tryExitrecoveredValue226;
               }
               }
               int recoveredValue242 = 0;
               int[] recoveredValue243 = com.spire.presentation.packages.sprrer.spr_u201D_;
               com.spire.presentation.packages.sprbor recoveredValue244 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
               int recoveredValue245 = ((com.spire.presentation.packages.sprbor)(recoveredValue244)).ordinal();
               int recoveredValue246 = recoveredValue243[recoveredValue245];
               switch ((int)(recoveredValue246)) {
                  case 1: {
                  int recoveredValue247 = (int)(recoveredValue242);
                  int recoveredValue248 = (int)(recoveredValue241);
                  looprecoveredValue249: while (true) {
                     if (!(0 != 0)) {
                        if (!(recoveredValue248 == 0)) {
                           int recoveredValue253;
                           joinrecoveredValue250: {
                     if (recoveredValue239 != recoveredValue240) {
                              recoveredValue253 = (int)(0);
                              break joinrecoveredValue250;
                           } else {
                              recoveredValue253 = (int)(1);
                              break joinrecoveredValue250;
                           }
                           }
                           int recoveredValue254 = recoveredValue253;
                           return ((recoveredValue254 & 1) != 0);
                        }
                        java.lang.String recoveredValue255 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                        boolean recoveredValue256 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue215), (java.lang.String)(recoveredValue255));
                        boolean recoveredValue257 = recoveredValue256;
                        return recoveredValue256;
                     }
                     int recoveredValue258 = (int)(recoveredValue247);
                     int recoveredValue259 = (int)(recoveredValue248);
                     recoveredValue247 = recoveredValue258;
                     recoveredValue248 = recoveredValue259;
                     continue looprecoveredValue249;
                  }
                  }
                  case 2: {
                  if (!(recoveredValue241 == 0)) {
                     int recoveredValue263;
                     joinrecoveredValue260: {
               if (recoveredValue239 == recoveredValue240) {
                        recoveredValue263 = (int)(0);
                        break joinrecoveredValue260;
                     } else {
                        recoveredValue263 = (int)(1);
                        break joinrecoveredValue260;
                     }
                     }
                     int recoveredValue264 = recoveredValue263;
                     return ((recoveredValue264 & 1) != 0);
                  }
                  java.lang.String recoveredValue265 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  boolean recoveredValue266 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue215), (java.lang.String)(recoveredValue265));
                  int recoveredValue270;
                  joinrecoveredValue267: {
            if ((recoveredValue266 ? 1 : 0) != 0) {
                     recoveredValue270 = (int)(0);
                     break joinrecoveredValue267;
                  } else {
                     recoveredValue270 = (int)(1);
                     break joinrecoveredValue267;
                  }
                  }
                  int recoveredValue271 = recoveredValue270;
                  return ((recoveredValue271 & 1) != 0);
                  }
                  case 3: {
                  if (!(recoveredValue241 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue275 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue275;
                  }
                  int recoveredValue279;
                  joinrecoveredValue276: {
            if (recoveredValue239 <= recoveredValue240) {
                     recoveredValue279 = (int)(0);
                     break joinrecoveredValue276;
                  } else {
                     recoveredValue279 = (int)(1);
                     break joinrecoveredValue276;
                  }
                  }
                  int recoveredValue280 = recoveredValue279;
                  return ((recoveredValue280 & 1) != 0);
                  }
                  case 4: {
                  if (!(recoveredValue241 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue284 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue284;
                  }
                  int recoveredValue288;
                  joinrecoveredValue285: {
            if (recoveredValue239 < recoveredValue240) {
                     recoveredValue288 = (int)(0);
                     break joinrecoveredValue285;
                  } else {
                     recoveredValue288 = (int)(1);
                     break joinrecoveredValue285;
                  }
                  }
                  int recoveredValue289 = recoveredValue288;
                  return ((recoveredValue289 & 1) != 0);
                  }
                  case 5: {
                  if (!(recoveredValue241 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue293 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue293;
                  }
                  int recoveredValue297;
                  joinrecoveredValue294: {
            if (recoveredValue239 >= recoveredValue240) {
                     recoveredValue297 = (int)(0);
                     break joinrecoveredValue294;
                  } else {
                     recoveredValue297 = (int)(1);
                     break joinrecoveredValue294;
                  }
                  }
                  int recoveredValue298 = recoveredValue297;
                  return ((recoveredValue298 & 1) != 0);
                  }
                  case 6: {
                  if (!(recoveredValue241 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue302 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue302;
                  }
                  int recoveredValue306;
                  joinrecoveredValue303: {
            if (recoveredValue239 > recoveredValue240) {
                     recoveredValue306 = (int)(0);
                     break joinrecoveredValue303;
                  } else {
                     recoveredValue306 = (int)(1);
                     break joinrecoveredValue303;
                  }
                  }
                  int recoveredValue307 = recoveredValue306;
                  return ((recoveredValue307 & 1) != 0);
                  }
                  default: {
                  return ((recoveredValue242 & 1) != 0);
                  }
               }
            } else {
               com.spire.presentation.packages.sprckr recoveredValue308 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u2019_;
               com.spire.presentation.diagrams.ISmartArtNodeCollection recoveredValue309 = ((com.spire.presentation.packages.sprckr)(recoveredValue308)).getChildNodes();
               com.spire.presentation.diagrams.ISmartArtNode recoveredValue310 = ((com.spire.presentation.diagrams.ISmartArtNodeCollection)(recoveredValue309)).get((int)(recoveredValue216));
               if (((java.lang.Object)(recoveredValue310)) != ((java.lang.Object)(arg0))) {
                  int recoveredValue311 = recoveredValue216 + (1);
                  java.lang.String recoveredValue312 = (java.lang.String)(recoveredValue215);
                  int recoveredValue313 = (int)(recoveredValue311);
                  int recoveredValue314 = (int)(recoveredValue311);
                  recoveredValue215 = recoveredValue312;
                  recoveredValue216 = recoveredValue313;
                  recoveredValue217 = recoveredValue314;
                  continue looprecoveredValue218;
               } else {
                  int recoveredValue315 = (recoveredValue216 + 1);
                  java.lang.String recoveredValue316 = java.lang.Integer.toString((int)(recoveredValue315));
                  java.lang.String recoveredValue317 = recoveredValue316;
                  int recoveredValue318 = 0;
                  int recoveredValue319 = 0;
                  int recoveredValue320 = (int)(recoveredValue318);
                  int recoveredValue321 = (int)(recoveredValue319);
                  int recoveredValue335;
                  int recoveredValue336;
                  int recoveredValue337;
                  tryExitrecoveredValue322: {
            try {
                     int recoveredValue323 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue317));
                     int recoveredValue324 = recoveredValue323;
                     recoveredValue320 = (int)(recoveredValue324);
                     java.lang.String recoveredValue325 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                     int recoveredValue326 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue325));
                     int recoveredValue327 = recoveredValue326;
                     recoveredValue321 = (int)(recoveredValue327);
                     int recoveredValue328 = 1;
                     recoveredValue335 = (int)(recoveredValue324);
            recoveredValue336 = (int)(recoveredValue327);
            recoveredValue337 = (int)(recoveredValue328);
                     break tryExitrecoveredValue322;
                  } catch (java.lang.NumberFormatException recoveredValue330) {
                     int recoveredValue331 = recoveredValue320;
                     int recoveredValue332 = recoveredValue321;
                     int recoveredValue333 = 0;
                     recoveredValue335 = (int)(recoveredValue331);
            recoveredValue336 = (int)(recoveredValue332);
            recoveredValue337 = (int)(recoveredValue333);
                     break tryExitrecoveredValue322;
                  }
                  }
                  int recoveredValue338 = 0;
                  int[] recoveredValue339 = com.spire.presentation.packages.sprrer.spr_u201D_;
                  com.spire.presentation.packages.sprbor recoveredValue340 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
                  int recoveredValue341 = ((com.spire.presentation.packages.sprbor)(recoveredValue340)).ordinal();
                  int recoveredValue342 = recoveredValue339[recoveredValue341];
                  switch ((int)(recoveredValue342)) {
                     case 1: {
                     int recoveredValue343 = (int)(recoveredValue338);
                     int recoveredValue344 = (int)(recoveredValue337);
                     looprecoveredValue345: while (true) {
                        if (!(0 != 0)) {
                           if (!(recoveredValue344 == 0)) {
                              int recoveredValue349;
                              joinrecoveredValue346: {
                        if (recoveredValue335 != recoveredValue336) {
                                 recoveredValue349 = (int)(0);
                                 break joinrecoveredValue346;
                              } else {
                                 recoveredValue349 = (int)(1);
                                 break joinrecoveredValue346;
                              }
                              }
                              int recoveredValue350 = recoveredValue349;
                              return ((recoveredValue350 & 1) != 0);
                           }
                           java.lang.String recoveredValue351 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                           boolean recoveredValue352 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue317), (java.lang.String)(recoveredValue351));
                           boolean recoveredValue353 = recoveredValue352;
                           return recoveredValue352;
                        }
                        int recoveredValue354 = (int)(recoveredValue343);
                        int recoveredValue355 = (int)(recoveredValue344);
                        recoveredValue343 = recoveredValue354;
                        recoveredValue344 = recoveredValue355;
                        continue looprecoveredValue345;
                     }
                     }
                     case 2: {
                     if (!(recoveredValue337 == 0)) {
                        int recoveredValue359;
                        joinrecoveredValue356: {
                  if (recoveredValue335 == recoveredValue336) {
                           recoveredValue359 = (int)(0);
                           break joinrecoveredValue356;
                        } else {
                           recoveredValue359 = (int)(1);
                           break joinrecoveredValue356;
                        }
                        }
                        int recoveredValue360 = recoveredValue359;
                        return ((recoveredValue360 & 1) != 0);
                     }
                     java.lang.String recoveredValue361 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                     boolean recoveredValue362 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue317), (java.lang.String)(recoveredValue361));
                     int recoveredValue366;
                     joinrecoveredValue363: {
               if ((recoveredValue362 ? 1 : 0) != 0) {
                        recoveredValue366 = (int)(0);
                        break joinrecoveredValue363;
                     } else {
                        recoveredValue366 = (int)(1);
                        break joinrecoveredValue363;
                     }
                     }
                     int recoveredValue367 = recoveredValue366;
                     return ((recoveredValue367 & 1) != 0);
                     }
                     case 3: {
                     if (!(recoveredValue337 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue371 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                        throw recoveredValue371;
                     }
                     int recoveredValue375;
                     joinrecoveredValue372: {
               if (recoveredValue335 <= recoveredValue336) {
                        recoveredValue375 = (int)(0);
                        break joinrecoveredValue372;
                     } else {
                        recoveredValue375 = (int)(1);
                        break joinrecoveredValue372;
                     }
                     }
                     int recoveredValue376 = recoveredValue375;
                     return ((recoveredValue376 & 1) != 0);
                     }
                     case 4: {
                     if (!(recoveredValue337 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue380 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                        throw recoveredValue380;
                     }
                     int recoveredValue384;
                     joinrecoveredValue381: {
               if (recoveredValue335 < recoveredValue336) {
                        recoveredValue384 = (int)(0);
                        break joinrecoveredValue381;
                     } else {
                        recoveredValue384 = (int)(1);
                        break joinrecoveredValue381;
                     }
                     }
                     int recoveredValue385 = recoveredValue384;
                     return ((recoveredValue385 & 1) != 0);
                     }
                     case 5: {
                     if (!(recoveredValue337 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue389 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                        throw recoveredValue389;
                     }
                     int recoveredValue393;
                     joinrecoveredValue390: {
               if (recoveredValue335 >= recoveredValue336) {
                        recoveredValue393 = (int)(0);
                        break joinrecoveredValue390;
                     } else {
                        recoveredValue393 = (int)(1);
                        break joinrecoveredValue390;
                     }
                     }
                     int recoveredValue394 = recoveredValue393;
                     return ((recoveredValue394 & 1) != 0);
                     }
                     case 6: {
                     if (!(recoveredValue337 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue398 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                        throw recoveredValue398;
                     }
                     int recoveredValue402;
                     joinrecoveredValue399: {
               if (recoveredValue335 > recoveredValue336) {
                        recoveredValue402 = (int)(0);
                        break joinrecoveredValue399;
                     } else {
                        recoveredValue402 = (int)(1);
                        break joinrecoveredValue399;
                     }
                     }
                     int recoveredValue403 = recoveredValue402;
                     return ((recoveredValue403 & 1) != 0);
                     }
                     default: {
                     return ((recoveredValue338 & 1) != 0);
                     }
                  }
               }
            }
         }
         }
         case 4: {
         int recoveredValue404 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u2020_;
         java.lang.String recoveredValue405 = java.lang.Integer.toString((int)(recoveredValue404));
         java.lang.String recoveredValue406 = recoveredValue405;
         int recoveredValue407 = 0;
         int recoveredValue408 = 0;
         int recoveredValue409 = (int)(recoveredValue407);
         int recoveredValue410 = (int)(recoveredValue408);
         int recoveredValue424;
         int recoveredValue425;
         int recoveredValue426;
         tryExitrecoveredValue411: {
   try {
            int recoveredValue412 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue406));
            int recoveredValue413 = recoveredValue412;
            recoveredValue409 = (int)(recoveredValue413);
            java.lang.String recoveredValue414 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
            int recoveredValue415 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue414));
            int recoveredValue416 = recoveredValue415;
            recoveredValue410 = (int)(recoveredValue416);
            int recoveredValue417 = 1;
            recoveredValue424 = (int)(recoveredValue413);
   recoveredValue425 = (int)(recoveredValue416);
   recoveredValue426 = (int)(recoveredValue417);
            break tryExitrecoveredValue411;
         } catch (java.lang.NumberFormatException recoveredValue419) {
            int recoveredValue420 = recoveredValue409;
            int recoveredValue421 = recoveredValue410;
            int recoveredValue422 = 0;
            recoveredValue424 = (int)(recoveredValue420);
   recoveredValue425 = (int)(recoveredValue421);
   recoveredValue426 = (int)(recoveredValue422);
            break tryExitrecoveredValue411;
         }
         }
         int recoveredValue427 = 0;
         int[] recoveredValue428 = com.spire.presentation.packages.sprrer.spr_u201D_;
         com.spire.presentation.packages.sprbor recoveredValue429 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
         int recoveredValue430 = ((com.spire.presentation.packages.sprbor)(recoveredValue429)).ordinal();
         int recoveredValue431 = recoveredValue428[recoveredValue430];
         switch ((int)(recoveredValue431)) {
            case 1: {
            int recoveredValue432 = (int)(recoveredValue427);
            int recoveredValue433 = (int)(recoveredValue426);
            looprecoveredValue434: while (true) {
               if (!(0 != 0)) {
                  if (!(recoveredValue433 == 0)) {
                     int recoveredValue438;
                     joinrecoveredValue435: {
               if (recoveredValue424 != recoveredValue425) {
                        recoveredValue438 = (int)(0);
                        break joinrecoveredValue435;
                     } else {
                        recoveredValue438 = (int)(1);
                        break joinrecoveredValue435;
                     }
                     }
                     int recoveredValue439 = recoveredValue438;
                     return ((recoveredValue439 & 1) != 0);
                  }
                  java.lang.String recoveredValue440 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  boolean recoveredValue441 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue406), (java.lang.String)(recoveredValue440));
                  boolean recoveredValue442 = recoveredValue441;
                  return recoveredValue441;
               }
               int recoveredValue443 = (int)(recoveredValue432);
               int recoveredValue444 = (int)(recoveredValue433);
               recoveredValue432 = recoveredValue443;
               recoveredValue433 = recoveredValue444;
               continue looprecoveredValue434;
            }
            }
            case 2: {
            if (!(recoveredValue426 == 0)) {
               int recoveredValue448;
               joinrecoveredValue445: {
         if (recoveredValue424 == recoveredValue425) {
                  recoveredValue448 = (int)(0);
                  break joinrecoveredValue445;
               } else {
                  recoveredValue448 = (int)(1);
                  break joinrecoveredValue445;
               }
               }
               int recoveredValue449 = recoveredValue448;
               return ((recoveredValue449 & 1) != 0);
            }
            java.lang.String recoveredValue450 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
            boolean recoveredValue451 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue406), (java.lang.String)(recoveredValue450));
            int recoveredValue455;
            joinrecoveredValue452: {
      if ((recoveredValue451 ? 1 : 0) != 0) {
               recoveredValue455 = (int)(0);
               break joinrecoveredValue452;
            } else {
               recoveredValue455 = (int)(1);
               break joinrecoveredValue452;
            }
            }
            int recoveredValue456 = recoveredValue455;
            return ((recoveredValue456 & 1) != 0);
            }
            case 3: {
            if (!(recoveredValue426 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue460 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
               throw recoveredValue460;
            }
            int recoveredValue464;
            joinrecoveredValue461: {
      if (recoveredValue424 <= recoveredValue425) {
               recoveredValue464 = (int)(0);
               break joinrecoveredValue461;
            } else {
               recoveredValue464 = (int)(1);
               break joinrecoveredValue461;
            }
            }
            int recoveredValue465 = recoveredValue464;
            return ((recoveredValue465 & 1) != 0);
            }
            case 4: {
            if (!(recoveredValue426 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue469 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
               throw recoveredValue469;
            }
            int recoveredValue473;
            joinrecoveredValue470: {
      if (recoveredValue424 < recoveredValue425) {
               recoveredValue473 = (int)(0);
               break joinrecoveredValue470;
            } else {
               recoveredValue473 = (int)(1);
               break joinrecoveredValue470;
            }
            }
            int recoveredValue474 = recoveredValue473;
            return ((recoveredValue474 & 1) != 0);
            }
            case 5: {
            if (!(recoveredValue426 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue478 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
               throw recoveredValue478;
            }
            int recoveredValue482;
            joinrecoveredValue479: {
      if (recoveredValue424 >= recoveredValue425) {
               recoveredValue482 = (int)(0);
               break joinrecoveredValue479;
            } else {
               recoveredValue482 = (int)(1);
               break joinrecoveredValue479;
            }
            }
            int recoveredValue483 = recoveredValue482;
            return ((recoveredValue483 & 1) != 0);
            }
            case 6: {
            if (!(recoveredValue426 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue487 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
               throw recoveredValue487;
            }
            int recoveredValue491;
            joinrecoveredValue488: {
      if (recoveredValue424 > recoveredValue425) {
               recoveredValue491 = (int)(0);
               break joinrecoveredValue488;
            } else {
               recoveredValue491 = (int)(1);
               break joinrecoveredValue488;
            }
            }
            int recoveredValue492 = recoveredValue491;
            return ((recoveredValue492 & 1) != 0);
            }
            default: {
            return ((recoveredValue427 & 1) != 0);
            }
         }
         }
         case 5: {
         int recoveredValue493 = 0;
         java.lang.String recoveredValue494 = (java.lang.String)(recoveredValue10);
         int recoveredValue495 = (int)(recoveredValue493);
         int recoveredValue496 = (int)(0);
         looprecoveredValue497: while (true) {
            com.spire.presentation.packages.sprckr recoveredValue498 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u2019_;
            com.spire.presentation.diagrams.ISmartArtNodeCollection recoveredValue499 = ((com.spire.presentation.packages.sprckr)(recoveredValue498)).getChildNodes();
            int recoveredValue500 = ((com.spire.presentation.diagrams.ISmartArtNodeCollection)(recoveredValue499)).getCount();
            if (recoveredValue496 >= recoveredValue500) {
               int recoveredValue501 = 0;
               int recoveredValue502 = 0;
               int recoveredValue503 = (int)(recoveredValue501);
               int recoveredValue504 = (int)(recoveredValue502);
               int recoveredValue518;
               int recoveredValue519;
               int recoveredValue520;
               tryExitrecoveredValue505: {
         try {
                  int recoveredValue506 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue494));
                  int recoveredValue507 = recoveredValue506;
                  recoveredValue503 = (int)(recoveredValue507);
                  java.lang.String recoveredValue508 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  int recoveredValue509 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue508));
                  int recoveredValue510 = recoveredValue509;
                  recoveredValue504 = (int)(recoveredValue510);
                  int recoveredValue511 = 1;
                  recoveredValue518 = (int)(recoveredValue507);
         recoveredValue519 = (int)(recoveredValue510);
         recoveredValue520 = (int)(recoveredValue511);
                  break tryExitrecoveredValue505;
               } catch (java.lang.NumberFormatException recoveredValue513) {
                  int recoveredValue514 = recoveredValue503;
                  int recoveredValue515 = recoveredValue504;
                  int recoveredValue516 = 0;
                  recoveredValue518 = (int)(recoveredValue514);
         recoveredValue519 = (int)(recoveredValue515);
         recoveredValue520 = (int)(recoveredValue516);
                  break tryExitrecoveredValue505;
               }
               }
               int recoveredValue521 = 0;
               int[] recoveredValue522 = com.spire.presentation.packages.sprrer.spr_u201D_;
               com.spire.presentation.packages.sprbor recoveredValue523 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
               int recoveredValue524 = ((com.spire.presentation.packages.sprbor)(recoveredValue523)).ordinal();
               int recoveredValue525 = recoveredValue522[recoveredValue524];
               switch ((int)(recoveredValue525)) {
                  case 1: {
                  int recoveredValue526 = (int)(recoveredValue521);
                  int recoveredValue527 = (int)(recoveredValue520);
                  looprecoveredValue528: while (true) {
                     if (!(0 != 0)) {
                        if (!(recoveredValue527 == 0)) {
                           int recoveredValue532;
                           joinrecoveredValue529: {
                     if (recoveredValue518 != recoveredValue519) {
                              recoveredValue532 = (int)(0);
                              break joinrecoveredValue529;
                           } else {
                              recoveredValue532 = (int)(1);
                              break joinrecoveredValue529;
                           }
                           }
                           int recoveredValue533 = recoveredValue532;
                           return ((recoveredValue533 & 1) != 0);
                        }
                        java.lang.String recoveredValue534 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                        boolean recoveredValue535 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue494), (java.lang.String)(recoveredValue534));
                        boolean recoveredValue536 = recoveredValue535;
                        return recoveredValue535;
                     }
                     int recoveredValue537 = (int)(recoveredValue526);
                     int recoveredValue538 = (int)(recoveredValue527);
                     recoveredValue526 = recoveredValue537;
                     recoveredValue527 = recoveredValue538;
                     continue looprecoveredValue528;
                  }
                  }
                  case 2: {
                  if (!(recoveredValue520 == 0)) {
                     int recoveredValue542;
                     joinrecoveredValue539: {
               if (recoveredValue518 == recoveredValue519) {
                        recoveredValue542 = (int)(0);
                        break joinrecoveredValue539;
                     } else {
                        recoveredValue542 = (int)(1);
                        break joinrecoveredValue539;
                     }
                     }
                     int recoveredValue543 = recoveredValue542;
                     return ((recoveredValue543 & 1) != 0);
                  }
                  java.lang.String recoveredValue544 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  boolean recoveredValue545 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue494), (java.lang.String)(recoveredValue544));
                  int recoveredValue549;
                  joinrecoveredValue546: {
            if ((recoveredValue545 ? 1 : 0) != 0) {
                     recoveredValue549 = (int)(0);
                     break joinrecoveredValue546;
                  } else {
                     recoveredValue549 = (int)(1);
                     break joinrecoveredValue546;
                  }
                  }
                  int recoveredValue550 = recoveredValue549;
                  return ((recoveredValue550 & 1) != 0);
                  }
                  case 3: {
                  if (!(recoveredValue520 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue554 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue554;
                  }
                  int recoveredValue558;
                  joinrecoveredValue555: {
            if (recoveredValue518 <= recoveredValue519) {
                     recoveredValue558 = (int)(0);
                     break joinrecoveredValue555;
                  } else {
                     recoveredValue558 = (int)(1);
                     break joinrecoveredValue555;
                  }
                  }
                  int recoveredValue559 = recoveredValue558;
                  return ((recoveredValue559 & 1) != 0);
                  }
                  case 4: {
                  if (!(recoveredValue520 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue563 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue563;
                  }
                  int recoveredValue567;
                  joinrecoveredValue564: {
            if (recoveredValue518 < recoveredValue519) {
                     recoveredValue567 = (int)(0);
                     break joinrecoveredValue564;
                  } else {
                     recoveredValue567 = (int)(1);
                     break joinrecoveredValue564;
                  }
                  }
                  int recoveredValue568 = recoveredValue567;
                  return ((recoveredValue568 & 1) != 0);
                  }
                  case 5: {
                  if (!(recoveredValue520 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue572 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue572;
                  }
                  int recoveredValue576;
                  joinrecoveredValue573: {
            if (recoveredValue518 >= recoveredValue519) {
                     recoveredValue576 = (int)(0);
                     break joinrecoveredValue573;
                  } else {
                     recoveredValue576 = (int)(1);
                     break joinrecoveredValue573;
                  }
                  }
                  int recoveredValue577 = recoveredValue576;
                  return ((recoveredValue577 & 1) != 0);
                  }
                  case 6: {
                  if (!(recoveredValue520 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue581 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue581;
                  }
                  int recoveredValue585;
                  joinrecoveredValue582: {
            if (recoveredValue518 > recoveredValue519) {
                     recoveredValue585 = (int)(0);
                     break joinrecoveredValue582;
                  } else {
                     recoveredValue585 = (int)(1);
                     break joinrecoveredValue582;
                  }
                  }
                  int recoveredValue586 = recoveredValue585;
                  return ((recoveredValue586 & 1) != 0);
                  }
                  default: {
                  return ((recoveredValue521 & 1) != 0);
                  }
               }
            } else {
               com.spire.presentation.packages.sprckr recoveredValue587 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u2019_;
               com.spire.presentation.diagrams.ISmartArtNodeCollection recoveredValue588 = ((com.spire.presentation.packages.sprckr)(recoveredValue587)).getChildNodes();
               com.spire.presentation.diagrams.ISmartArtNode recoveredValue589 = ((com.spire.presentation.diagrams.ISmartArtNodeCollection)(recoveredValue588)).get((int)(recoveredValue495));
               if (((java.lang.Object)(recoveredValue589)) != ((java.lang.Object)(arg0))) {
                  int recoveredValue590 = recoveredValue495 + (1);
                  java.lang.String recoveredValue591 = (java.lang.String)(recoveredValue494);
                  int recoveredValue592 = (int)(recoveredValue590);
                  int recoveredValue593 = (int)(recoveredValue590);
                  recoveredValue494 = recoveredValue591;
                  recoveredValue495 = recoveredValue592;
                  recoveredValue496 = recoveredValue593;
                  continue looprecoveredValue497;
               } else {
                  int recoveredValue594 = (recoveredValue495 % 2);
                  java.lang.String recoveredValue600;
                  joinrecoveredValue595: {
            if (recoveredValue594 != 0) {
                     java.lang.String recoveredValue596 = "0";
                     recoveredValue600 = (java.lang.String)(recoveredValue596);
                     break joinrecoveredValue595;
                  } else {
                     java.lang.String recoveredValue598 = "1";
                     recoveredValue600 = (java.lang.String)(recoveredValue598);
                     break joinrecoveredValue595;
                  }
                  }
                  java.lang.String recoveredValue601 = recoveredValue600;
                  int recoveredValue602 = 0;
                  int recoveredValue603 = 0;
                  int recoveredValue604 = (int)(recoveredValue602);
                  int recoveredValue605 = (int)(recoveredValue603);
                  int recoveredValue619;
                  int recoveredValue620;
                  int recoveredValue621;
                  tryExitrecoveredValue606: {
            try {
                     int recoveredValue607 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue601));
                     int recoveredValue608 = recoveredValue607;
                     recoveredValue604 = (int)(recoveredValue608);
                     java.lang.String recoveredValue609 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                     int recoveredValue610 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue609));
                     int recoveredValue611 = recoveredValue610;
                     recoveredValue605 = (int)(recoveredValue611);
                     int recoveredValue612 = 1;
                     recoveredValue619 = (int)(recoveredValue608);
            recoveredValue620 = (int)(recoveredValue611);
            recoveredValue621 = (int)(recoveredValue612);
                     break tryExitrecoveredValue606;
                  } catch (java.lang.NumberFormatException recoveredValue614) {
                     int recoveredValue615 = recoveredValue604;
                     int recoveredValue616 = recoveredValue605;
                     int recoveredValue617 = 0;
                     recoveredValue619 = (int)(recoveredValue615);
            recoveredValue620 = (int)(recoveredValue616);
            recoveredValue621 = (int)(recoveredValue617);
                     break tryExitrecoveredValue606;
                  }
                  }
                  int recoveredValue622 = 0;
                  int[] recoveredValue623 = com.spire.presentation.packages.sprrer.spr_u201D_;
                  com.spire.presentation.packages.sprbor recoveredValue624 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
                  int recoveredValue625 = ((com.spire.presentation.packages.sprbor)(recoveredValue624)).ordinal();
                  int recoveredValue626 = recoveredValue623[recoveredValue625];
                  switch ((int)(recoveredValue626)) {
                     case 1: {
                     int recoveredValue627 = (int)(recoveredValue622);
                     int recoveredValue628 = (int)(recoveredValue621);
                     looprecoveredValue629: while (true) {
                        if (!(0 != 0)) {
                           if (!(recoveredValue628 == 0)) {
                              int recoveredValue633;
                              joinrecoveredValue630: {
                        if (recoveredValue619 != recoveredValue620) {
                                 recoveredValue633 = (int)(0);
                                 break joinrecoveredValue630;
                              } else {
                                 recoveredValue633 = (int)(1);
                                 break joinrecoveredValue630;
                              }
                              }
                              int recoveredValue634 = recoveredValue633;
                              return ((recoveredValue634 & 1) != 0);
                           }
                           java.lang.String recoveredValue635 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                           boolean recoveredValue636 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue601), (java.lang.String)(recoveredValue635));
                           boolean recoveredValue637 = recoveredValue636;
                           return recoveredValue636;
                        }
                        int recoveredValue638 = (int)(recoveredValue627);
                        int recoveredValue639 = (int)(recoveredValue628);
                        recoveredValue627 = recoveredValue638;
                        recoveredValue628 = recoveredValue639;
                        continue looprecoveredValue629;
                     }
                     }
                     case 2: {
                     if (!(recoveredValue621 == 0)) {
                        int recoveredValue643;
                        joinrecoveredValue640: {
                  if (recoveredValue619 == recoveredValue620) {
                           recoveredValue643 = (int)(0);
                           break joinrecoveredValue640;
                        } else {
                           recoveredValue643 = (int)(1);
                           break joinrecoveredValue640;
                        }
                        }
                        int recoveredValue644 = recoveredValue643;
                        return ((recoveredValue644 & 1) != 0);
                     }
                     java.lang.String recoveredValue645 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                     boolean recoveredValue646 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue601), (java.lang.String)(recoveredValue645));
                     int recoveredValue650;
                     joinrecoveredValue647: {
               if ((recoveredValue646 ? 1 : 0) != 0) {
                        recoveredValue650 = (int)(0);
                        break joinrecoveredValue647;
                     } else {
                        recoveredValue650 = (int)(1);
                        break joinrecoveredValue647;
                     }
                     }
                     int recoveredValue651 = recoveredValue650;
                     return ((recoveredValue651 & 1) != 0);
                     }
                     case 3: {
                     if (!(recoveredValue621 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue655 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                        throw recoveredValue655;
                     }
                     int recoveredValue659;
                     joinrecoveredValue656: {
               if (recoveredValue619 <= recoveredValue620) {
                        recoveredValue659 = (int)(0);
                        break joinrecoveredValue656;
                     } else {
                        recoveredValue659 = (int)(1);
                        break joinrecoveredValue656;
                     }
                     }
                     int recoveredValue660 = recoveredValue659;
                     return ((recoveredValue660 & 1) != 0);
                     }
                     case 4: {
                     if (!(recoveredValue621 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue664 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                        throw recoveredValue664;
                     }
                     int recoveredValue668;
                     joinrecoveredValue665: {
               if (recoveredValue619 < recoveredValue620) {
                        recoveredValue668 = (int)(0);
                        break joinrecoveredValue665;
                     } else {
                        recoveredValue668 = (int)(1);
                        break joinrecoveredValue665;
                     }
                     }
                     int recoveredValue669 = recoveredValue668;
                     return ((recoveredValue669 & 1) != 0);
                     }
                     case 5: {
                     if (!(recoveredValue621 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue673 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                        throw recoveredValue673;
                     }
                     int recoveredValue677;
                     joinrecoveredValue674: {
               if (recoveredValue619 >= recoveredValue620) {
                        recoveredValue677 = (int)(0);
                        break joinrecoveredValue674;
                     } else {
                        recoveredValue677 = (int)(1);
                        break joinrecoveredValue674;
                     }
                     }
                     int recoveredValue678 = recoveredValue677;
                     return ((recoveredValue678 & 1) != 0);
                     }
                     case 6: {
                     if (!(recoveredValue621 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue682 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                        throw recoveredValue682;
                     }
                     int recoveredValue686;
                     joinrecoveredValue683: {
               if (recoveredValue619 > recoveredValue620) {
                        recoveredValue686 = (int)(0);
                        break joinrecoveredValue683;
                     } else {
                        recoveredValue686 = (int)(1);
                        break joinrecoveredValue683;
                     }
                     }
                     int recoveredValue687 = recoveredValue686;
                     return ((recoveredValue687 & 1) != 0);
                     }
                     default: {
                     return ((recoveredValue622 & 1) != 0);
                     }
                  }
               }
            }
         }
         }
         case 6: {
         int recoveredValue688 = 0;
         java.lang.String recoveredValue689 = (java.lang.String)(recoveredValue10);
         int recoveredValue690 = (int)(recoveredValue688);
         int recoveredValue691 = (int)(0);
         looprecoveredValue692: while (true) {
            com.spire.presentation.packages.sprckr recoveredValue693 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u2019_;
            com.spire.presentation.diagrams.ISmartArtNodeCollection recoveredValue694 = ((com.spire.presentation.packages.sprckr)(recoveredValue693)).getChildNodes();
            int recoveredValue695 = ((com.spire.presentation.diagrams.ISmartArtNodeCollection)(recoveredValue694)).getCount();
            if (recoveredValue691 >= recoveredValue695) {
               int recoveredValue696 = 0;
               int recoveredValue697 = 0;
               int recoveredValue698 = (int)(recoveredValue696);
               int recoveredValue699 = (int)(recoveredValue697);
               int recoveredValue713;
               int recoveredValue714;
               int recoveredValue715;
               tryExitrecoveredValue700: {
         try {
                  int recoveredValue701 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue689));
                  int recoveredValue702 = recoveredValue701;
                  recoveredValue698 = (int)(recoveredValue702);
                  java.lang.String recoveredValue703 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  int recoveredValue704 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue703));
                  int recoveredValue705 = recoveredValue704;
                  recoveredValue699 = (int)(recoveredValue705);
                  int recoveredValue706 = 1;
                  recoveredValue713 = (int)(recoveredValue702);
         recoveredValue714 = (int)(recoveredValue705);
         recoveredValue715 = (int)(recoveredValue706);
                  break tryExitrecoveredValue700;
               } catch (java.lang.NumberFormatException recoveredValue708) {
                  int recoveredValue709 = recoveredValue698;
                  int recoveredValue710 = recoveredValue699;
                  int recoveredValue711 = 0;
                  recoveredValue713 = (int)(recoveredValue709);
         recoveredValue714 = (int)(recoveredValue710);
         recoveredValue715 = (int)(recoveredValue711);
                  break tryExitrecoveredValue700;
               }
               }
               int recoveredValue716 = 0;
               int[] recoveredValue717 = com.spire.presentation.packages.sprrer.spr_u201D_;
               com.spire.presentation.packages.sprbor recoveredValue718 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
               int recoveredValue719 = ((com.spire.presentation.packages.sprbor)(recoveredValue718)).ordinal();
               int recoveredValue720 = recoveredValue717[recoveredValue719];
               switch ((int)(recoveredValue720)) {
                  case 1: {
                  int recoveredValue721 = (int)(recoveredValue716);
                  int recoveredValue722 = (int)(recoveredValue715);
                  looprecoveredValue723: while (true) {
                     if (!(0 != 0)) {
                        if (!(recoveredValue722 == 0)) {
                           int recoveredValue727;
                           joinrecoveredValue724: {
                     if (recoveredValue713 != recoveredValue714) {
                              recoveredValue727 = (int)(0);
                              break joinrecoveredValue724;
                           } else {
                              recoveredValue727 = (int)(1);
                              break joinrecoveredValue724;
                           }
                           }
                           int recoveredValue728 = recoveredValue727;
                           return ((recoveredValue728 & 1) != 0);
                        }
                        java.lang.String recoveredValue729 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                        boolean recoveredValue730 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue689), (java.lang.String)(recoveredValue729));
                        boolean recoveredValue731 = recoveredValue730;
                        return recoveredValue730;
                     }
                     int recoveredValue732 = (int)(recoveredValue721);
                     int recoveredValue733 = (int)(recoveredValue722);
                     recoveredValue721 = recoveredValue732;
                     recoveredValue722 = recoveredValue733;
                     continue looprecoveredValue723;
                  }
                  }
                  case 2: {
                  if (!(recoveredValue715 == 0)) {
                     int recoveredValue737;
                     joinrecoveredValue734: {
               if (recoveredValue713 == recoveredValue714) {
                        recoveredValue737 = (int)(0);
                        break joinrecoveredValue734;
                     } else {
                        recoveredValue737 = (int)(1);
                        break joinrecoveredValue734;
                     }
                     }
                     int recoveredValue738 = recoveredValue737;
                     return ((recoveredValue738 & 1) != 0);
                  }
                  java.lang.String recoveredValue739 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  boolean recoveredValue740 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue689), (java.lang.String)(recoveredValue739));
                  int recoveredValue744;
                  joinrecoveredValue741: {
            if ((recoveredValue740 ? 1 : 0) != 0) {
                     recoveredValue744 = (int)(0);
                     break joinrecoveredValue741;
                  } else {
                     recoveredValue744 = (int)(1);
                     break joinrecoveredValue741;
                  }
                  }
                  int recoveredValue745 = recoveredValue744;
                  return ((recoveredValue745 & 1) != 0);
                  }
                  case 3: {
                  if (!(recoveredValue715 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue749 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue749;
                  }
                  int recoveredValue753;
                  joinrecoveredValue750: {
            if (recoveredValue713 <= recoveredValue714) {
                     recoveredValue753 = (int)(0);
                     break joinrecoveredValue750;
                  } else {
                     recoveredValue753 = (int)(1);
                     break joinrecoveredValue750;
                  }
                  }
                  int recoveredValue754 = recoveredValue753;
                  return ((recoveredValue754 & 1) != 0);
                  }
                  case 4: {
                  if (!(recoveredValue715 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue758 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue758;
                  }
                  int recoveredValue762;
                  joinrecoveredValue759: {
            if (recoveredValue713 < recoveredValue714) {
                     recoveredValue762 = (int)(0);
                     break joinrecoveredValue759;
                  } else {
                     recoveredValue762 = (int)(1);
                     break joinrecoveredValue759;
                  }
                  }
                  int recoveredValue763 = recoveredValue762;
                  return ((recoveredValue763 & 1) != 0);
                  }
                  case 5: {
                  if (!(recoveredValue715 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue767 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue767;
                  }
                  int recoveredValue771;
                  joinrecoveredValue768: {
            if (recoveredValue713 >= recoveredValue714) {
                     recoveredValue771 = (int)(0);
                     break joinrecoveredValue768;
                  } else {
                     recoveredValue771 = (int)(1);
                     break joinrecoveredValue768;
                  }
                  }
                  int recoveredValue772 = recoveredValue771;
                  return ((recoveredValue772 & 1) != 0);
                  }
                  case 6: {
                  if (!(recoveredValue715 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue776 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue776;
                  }
                  int recoveredValue780;
                  joinrecoveredValue777: {
            if (recoveredValue713 > recoveredValue714) {
                     recoveredValue780 = (int)(0);
                     break joinrecoveredValue777;
                  } else {
                     recoveredValue780 = (int)(1);
                     break joinrecoveredValue777;
                  }
                  }
                  int recoveredValue781 = recoveredValue780;
                  return ((recoveredValue781 & 1) != 0);
                  }
                  default: {
                  return ((recoveredValue716 & 1) != 0);
                  }
               }
            } else {
               com.spire.presentation.packages.sprckr recoveredValue782 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u2019_;
               com.spire.presentation.diagrams.ISmartArtNodeCollection recoveredValue783 = ((com.spire.presentation.packages.sprckr)(recoveredValue782)).getChildNodes();
               com.spire.presentation.diagrams.ISmartArtNode recoveredValue784 = ((com.spire.presentation.diagrams.ISmartArtNodeCollection)(recoveredValue783)).get((int)(recoveredValue690));
               if (((java.lang.Object)(recoveredValue784)) != ((java.lang.Object)(arg0))) {
                  int recoveredValue785 = recoveredValue690 + (1);
                  java.lang.String recoveredValue786 = (java.lang.String)(recoveredValue689);
                  int recoveredValue787 = (int)(recoveredValue785);
                  int recoveredValue788 = (int)(recoveredValue785);
                  recoveredValue689 = recoveredValue786;
                  recoveredValue690 = recoveredValue787;
                  recoveredValue691 = recoveredValue788;
                  continue looprecoveredValue692;
               } else {
                  int recoveredValue789 = (recoveredValue690 % 2);
                  java.lang.String recoveredValue795;
                  joinrecoveredValue790: {
            if (recoveredValue789 == 0) {
                     java.lang.String recoveredValue791 = "0";
                     recoveredValue795 = (java.lang.String)(recoveredValue791);
                     break joinrecoveredValue790;
                  } else {
                     java.lang.String recoveredValue793 = "1";
                     recoveredValue795 = (java.lang.String)(recoveredValue793);
                     break joinrecoveredValue790;
                  }
                  }
                  java.lang.String recoveredValue796 = recoveredValue795;
                  int recoveredValue797 = 0;
                  int recoveredValue798 = 0;
                  int recoveredValue799 = (int)(recoveredValue797);
                  int recoveredValue800 = (int)(recoveredValue798);
                  int recoveredValue814;
                  int recoveredValue815;
                  int recoveredValue816;
                  tryExitrecoveredValue801: {
            try {
                     int recoveredValue802 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue796));
                     int recoveredValue803 = recoveredValue802;
                     recoveredValue799 = (int)(recoveredValue803);
                     java.lang.String recoveredValue804 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                     int recoveredValue805 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue804));
                     int recoveredValue806 = recoveredValue805;
                     recoveredValue800 = (int)(recoveredValue806);
                     int recoveredValue807 = 1;
                     recoveredValue814 = (int)(recoveredValue803);
            recoveredValue815 = (int)(recoveredValue806);
            recoveredValue816 = (int)(recoveredValue807);
                     break tryExitrecoveredValue801;
                  } catch (java.lang.NumberFormatException recoveredValue809) {
                     int recoveredValue810 = recoveredValue799;
                     int recoveredValue811 = recoveredValue800;
                     int recoveredValue812 = 0;
                     recoveredValue814 = (int)(recoveredValue810);
            recoveredValue815 = (int)(recoveredValue811);
            recoveredValue816 = (int)(recoveredValue812);
                     break tryExitrecoveredValue801;
                  }
                  }
                  int recoveredValue817 = 0;
                  int[] recoveredValue818 = com.spire.presentation.packages.sprrer.spr_u201D_;
                  com.spire.presentation.packages.sprbor recoveredValue819 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
                  int recoveredValue820 = ((com.spire.presentation.packages.sprbor)(recoveredValue819)).ordinal();
                  int recoveredValue821 = recoveredValue818[recoveredValue820];
                  switch ((int)(recoveredValue821)) {
                     case 1: {
                     int recoveredValue822 = (int)(recoveredValue817);
                     int recoveredValue823 = (int)(recoveredValue816);
                     looprecoveredValue824: while (true) {
                        if (!(0 != 0)) {
                           if (!(recoveredValue823 == 0)) {
                              int recoveredValue828;
                              joinrecoveredValue825: {
                        if (recoveredValue814 != recoveredValue815) {
                                 recoveredValue828 = (int)(0);
                                 break joinrecoveredValue825;
                              } else {
                                 recoveredValue828 = (int)(1);
                                 break joinrecoveredValue825;
                              }
                              }
                              int recoveredValue829 = recoveredValue828;
                              return ((recoveredValue829 & 1) != 0);
                           }
                           java.lang.String recoveredValue830 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                           boolean recoveredValue831 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue796), (java.lang.String)(recoveredValue830));
                           boolean recoveredValue832 = recoveredValue831;
                           return recoveredValue831;
                        }
                        int recoveredValue833 = (int)(recoveredValue822);
                        int recoveredValue834 = (int)(recoveredValue823);
                        recoveredValue822 = recoveredValue833;
                        recoveredValue823 = recoveredValue834;
                        continue looprecoveredValue824;
                     }
                     }
                     case 2: {
                     if (!(recoveredValue816 == 0)) {
                        int recoveredValue838;
                        joinrecoveredValue835: {
                  if (recoveredValue814 == recoveredValue815) {
                           recoveredValue838 = (int)(0);
                           break joinrecoveredValue835;
                        } else {
                           recoveredValue838 = (int)(1);
                           break joinrecoveredValue835;
                        }
                        }
                        int recoveredValue839 = recoveredValue838;
                        return ((recoveredValue839 & 1) != 0);
                     }
                     java.lang.String recoveredValue840 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                     boolean recoveredValue841 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue796), (java.lang.String)(recoveredValue840));
                     int recoveredValue845;
                     joinrecoveredValue842: {
               if ((recoveredValue841 ? 1 : 0) != 0) {
                        recoveredValue845 = (int)(0);
                        break joinrecoveredValue842;
                     } else {
                        recoveredValue845 = (int)(1);
                        break joinrecoveredValue842;
                     }
                     }
                     int recoveredValue846 = recoveredValue845;
                     return ((recoveredValue846 & 1) != 0);
                     }
                     case 3: {
                     if (!(recoveredValue816 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue850 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                        throw recoveredValue850;
                     }
                     int recoveredValue854;
                     joinrecoveredValue851: {
               if (recoveredValue814 <= recoveredValue815) {
                        recoveredValue854 = (int)(0);
                        break joinrecoveredValue851;
                     } else {
                        recoveredValue854 = (int)(1);
                        break joinrecoveredValue851;
                     }
                     }
                     int recoveredValue855 = recoveredValue854;
                     return ((recoveredValue855 & 1) != 0);
                     }
                     case 4: {
                     if (!(recoveredValue816 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue859 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                        throw recoveredValue859;
                     }
                     int recoveredValue863;
                     joinrecoveredValue860: {
               if (recoveredValue814 < recoveredValue815) {
                        recoveredValue863 = (int)(0);
                        break joinrecoveredValue860;
                     } else {
                        recoveredValue863 = (int)(1);
                        break joinrecoveredValue860;
                     }
                     }
                     int recoveredValue864 = recoveredValue863;
                     return ((recoveredValue864 & 1) != 0);
                     }
                     case 5: {
                     if (!(recoveredValue816 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue868 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                        throw recoveredValue868;
                     }
                     int recoveredValue872;
                     joinrecoveredValue869: {
               if (recoveredValue814 >= recoveredValue815) {
                        recoveredValue872 = (int)(0);
                        break joinrecoveredValue869;
                     } else {
                        recoveredValue872 = (int)(1);
                        break joinrecoveredValue869;
                     }
                     }
                     int recoveredValue873 = recoveredValue872;
                     return ((recoveredValue873 & 1) != 0);
                     }
                     case 6: {
                     if (!(recoveredValue816 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue877 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                        throw recoveredValue877;
                     }
                     int recoveredValue881;
                     joinrecoveredValue878: {
               if (recoveredValue814 > recoveredValue815) {
                        recoveredValue881 = (int)(0);
                        break joinrecoveredValue878;
                     } else {
                        recoveredValue881 = (int)(1);
                        break joinrecoveredValue878;
                     }
                     }
                     int recoveredValue882 = recoveredValue881;
                     return ((recoveredValue882 & 1) != 0);
                     }
                     default: {
                     return ((recoveredValue817 & 1) != 0);
                     }
                  }
               }
            }
         }
         }
         case 7: {
         int recoveredValue883 = 0;
         java.lang.String recoveredValue884 = (java.lang.String)(recoveredValue10);
         int recoveredValue885 = (int)(recoveredValue883);
         int recoveredValue886 = (int)(0);
         looprecoveredValue887: while (true) {
            com.spire.presentation.packages.sprckr recoveredValue888 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u2019_;
            com.spire.presentation.diagrams.ISmartArtNodeCollection recoveredValue889 = ((com.spire.presentation.packages.sprckr)(recoveredValue888)).getChildNodes();
            int recoveredValue890 = ((com.spire.presentation.diagrams.ISmartArtNodeCollection)(recoveredValue889)).getCount();
            if (recoveredValue886 >= recoveredValue890) {
               java.lang.String recoveredValue891 = "";
               boolean recoveredValue892 = ((java.lang.String)(recoveredValue891)).equals((java.lang.Object)(recoveredValue884));
               java.lang.String recoveredValue898;
               joinrecoveredValue893: {
         if ((recoveredValue892 ? 1 : 0) == 0) {
                  recoveredValue898 = (java.lang.String)(recoveredValue884);
                  break joinrecoveredValue893;
               } else {
                  java.lang.String recoveredValue895 = "0";
                  java.lang.String recoveredValue896 = recoveredValue895;
                  recoveredValue898 = (java.lang.String)(recoveredValue896);
                  break joinrecoveredValue893;
               }
               }
               int recoveredValue899 = 0;
               int recoveredValue900 = 0;
               int recoveredValue901 = (int)(recoveredValue899);
               int recoveredValue902 = (int)(recoveredValue900);
               int recoveredValue916;
               int recoveredValue917;
               int recoveredValue918;
               tryExitrecoveredValue903: {
         try {
                  int recoveredValue904 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue898));
                  int recoveredValue905 = recoveredValue904;
                  recoveredValue901 = (int)(recoveredValue905);
                  java.lang.String recoveredValue906 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  int recoveredValue907 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue906));
                  int recoveredValue908 = recoveredValue907;
                  recoveredValue902 = (int)(recoveredValue908);
                  int recoveredValue909 = 1;
                  recoveredValue916 = (int)(recoveredValue905);
         recoveredValue917 = (int)(recoveredValue908);
         recoveredValue918 = (int)(recoveredValue909);
                  break tryExitrecoveredValue903;
               } catch (java.lang.NumberFormatException recoveredValue911) {
                  int recoveredValue912 = recoveredValue901;
                  int recoveredValue913 = recoveredValue902;
                  int recoveredValue914 = 0;
                  recoveredValue916 = (int)(recoveredValue912);
         recoveredValue917 = (int)(recoveredValue913);
         recoveredValue918 = (int)(recoveredValue914);
                  break tryExitrecoveredValue903;
               }
               }
               int recoveredValue919 = 0;
               int[] recoveredValue920 = com.spire.presentation.packages.sprrer.spr_u201D_;
               com.spire.presentation.packages.sprbor recoveredValue921 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
               int recoveredValue922 = ((com.spire.presentation.packages.sprbor)(recoveredValue921)).ordinal();
               int recoveredValue923 = recoveredValue920[recoveredValue922];
               switch ((int)(recoveredValue923)) {
                  case 1: {
                  int recoveredValue924 = (int)(recoveredValue919);
                  int recoveredValue925 = (int)(recoveredValue918);
                  looprecoveredValue926: while (true) {
                     if (!(0 != 0)) {
                        if (!(recoveredValue925 == 0)) {
                           int recoveredValue930;
                           joinrecoveredValue927: {
                     if (recoveredValue916 != recoveredValue917) {
                              recoveredValue930 = (int)(0);
                              break joinrecoveredValue927;
                           } else {
                              recoveredValue930 = (int)(1);
                              break joinrecoveredValue927;
                           }
                           }
                           int recoveredValue931 = recoveredValue930;
                           return ((recoveredValue931 & 1) != 0);
                        }
                        java.lang.String recoveredValue932 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                        boolean recoveredValue933 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue898), (java.lang.String)(recoveredValue932));
                        boolean recoveredValue934 = recoveredValue933;
                        return recoveredValue933;
                     }
                     int recoveredValue935 = (int)(recoveredValue924);
                     int recoveredValue936 = (int)(recoveredValue925);
                     recoveredValue924 = recoveredValue935;
                     recoveredValue925 = recoveredValue936;
                     continue looprecoveredValue926;
                  }
                  }
                  case 2: {
                  if (!(recoveredValue918 == 0)) {
                     int recoveredValue940;
                     joinrecoveredValue937: {
               if (recoveredValue916 == recoveredValue917) {
                        recoveredValue940 = (int)(0);
                        break joinrecoveredValue937;
                     } else {
                        recoveredValue940 = (int)(1);
                        break joinrecoveredValue937;
                     }
                     }
                     int recoveredValue941 = recoveredValue940;
                     return ((recoveredValue941 & 1) != 0);
                  }
                  java.lang.String recoveredValue942 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  boolean recoveredValue943 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue898), (java.lang.String)(recoveredValue942));
                  int recoveredValue947;
                  joinrecoveredValue944: {
            if ((recoveredValue943 ? 1 : 0) != 0) {
                     recoveredValue947 = (int)(0);
                     break joinrecoveredValue944;
                  } else {
                     recoveredValue947 = (int)(1);
                     break joinrecoveredValue944;
                  }
                  }
                  int recoveredValue948 = recoveredValue947;
                  return ((recoveredValue948 & 1) != 0);
                  }
                  case 3: {
                  if (!(recoveredValue918 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue952 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue952;
                  }
                  int recoveredValue956;
                  joinrecoveredValue953: {
            if (recoveredValue916 <= recoveredValue917) {
                     recoveredValue956 = (int)(0);
                     break joinrecoveredValue953;
                  } else {
                     recoveredValue956 = (int)(1);
                     break joinrecoveredValue953;
                  }
                  }
                  int recoveredValue957 = recoveredValue956;
                  return ((recoveredValue957 & 1) != 0);
                  }
                  case 4: {
                  if (!(recoveredValue918 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue961 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue961;
                  }
                  int recoveredValue965;
                  joinrecoveredValue962: {
            if (recoveredValue916 < recoveredValue917) {
                     recoveredValue965 = (int)(0);
                     break joinrecoveredValue962;
                  } else {
                     recoveredValue965 = (int)(1);
                     break joinrecoveredValue962;
                  }
                  }
                  int recoveredValue966 = recoveredValue965;
                  return ((recoveredValue966 & 1) != 0);
                  }
                  case 5: {
                  if (!(recoveredValue918 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue970 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                     throw recoveredValue970;
                  }
                  int recoveredValue974;
                  joinrecoveredValue971: {
            if (recoveredValue916 >= recoveredValue917) {
                     recoveredValue974 = (int)(0);
                     break joinrecoveredValue971;
                  } else {
                     recoveredValue974 = (int)(1);
                     break joinrecoveredValue971;
                  }
                  }
                  int recoveredValue975 = recoveredValue974;
                  return ((recoveredValue975 & 1) != 0);
                  }
                  case 6: {
                  if (!(recoveredValue918 != 0)) {
                     com.spire.presentation.packages.sprftaa recoveredValue979 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                     throw recoveredValue979;
                  }
                  int recoveredValue983;
                  joinrecoveredValue980: {
            if (recoveredValue916 > recoveredValue917) {
                     recoveredValue983 = (int)(0);
                     break joinrecoveredValue980;
                  } else {
                     recoveredValue983 = (int)(1);
                     break joinrecoveredValue980;
                  }
                  }
                  int recoveredValue984 = recoveredValue983;
                  return ((recoveredValue984 & 1) != 0);
                  }
                  default: {
                  return ((recoveredValue919 & 1) != 0);
                  }
               }
            } else {
               com.spire.presentation.packages.sprckr recoveredValue985 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u2019_;
               com.spire.presentation.diagrams.ISmartArtNodeCollection recoveredValue986 = ((com.spire.presentation.packages.sprckr)(recoveredValue985)).getChildNodes();
               com.spire.presentation.diagrams.ISmartArtNode recoveredValue987 = ((com.spire.presentation.diagrams.ISmartArtNodeCollection)(recoveredValue986)).get((int)(recoveredValue885));
               if (((java.lang.Object)(recoveredValue987)) != ((java.lang.Object)(arg0))) {
                  int recoveredValue988 = recoveredValue885 + (1);
                  java.lang.String recoveredValue989 = (java.lang.String)(recoveredValue884);
                  int recoveredValue990 = (int)(recoveredValue988);
                  int recoveredValue991 = (int)(recoveredValue988);
                  recoveredValue884 = recoveredValue989;
                  recoveredValue885 = recoveredValue990;
                  recoveredValue886 = recoveredValue991;
                  continue looprecoveredValue887;
               } else {
                  com.spire.presentation.packages.sprckr recoveredValue992 = ((com.spire.presentation.packages.sprckr)(arg0)).spr_u2019_;
                  com.spire.presentation.diagrams.ISmartArtNodeCollection recoveredValue993 = ((com.spire.presentation.packages.sprckr)(recoveredValue992)).getChildNodes();
                  int recoveredValue994 = ((com.spire.presentation.diagrams.ISmartArtNodeCollection)(recoveredValue993)).getCount();
                  int recoveredValue995 = (recoveredValue994 - recoveredValue885);
                  int recoveredValue996 = recoveredValue995;
                  java.lang.String recoveredValue997 = java.lang.Integer.toString((int)(recoveredValue995));
                  java.lang.String recoveredValue998 = recoveredValue997;
                  java.lang.String recoveredValue999 = "";
                  boolean recoveredValue1000 = ((java.lang.String)(recoveredValue999)).equals((java.lang.Object)(recoveredValue998));
                  java.lang.String recoveredValue1006;
                  joinrecoveredValue1001: {
            if ((recoveredValue1000 ? 1 : 0) == 0) {
                     recoveredValue1006 = (java.lang.String)(recoveredValue998);
                     break joinrecoveredValue1001;
                  } else {
                     java.lang.String recoveredValue1003 = "0";
                     java.lang.String recoveredValue1004 = recoveredValue1003;
                     recoveredValue1006 = (java.lang.String)(recoveredValue1004);
                     break joinrecoveredValue1001;
                  }
                  }
                  int recoveredValue1007 = 0;
                  int recoveredValue1008 = 0;
                  int recoveredValue1009 = (int)(recoveredValue1007);
                  int recoveredValue1010 = (int)(recoveredValue1008);
                  int recoveredValue1024;
                  int recoveredValue1025;
                  int recoveredValue1026;
                  tryExitrecoveredValue1011: {
            try {
                     int recoveredValue1012 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue1006));
                     int recoveredValue1013 = recoveredValue1012;
                     recoveredValue1009 = (int)(recoveredValue1013);
                     java.lang.String recoveredValue1014 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                     int recoveredValue1015 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue1014));
                     int recoveredValue1016 = recoveredValue1015;
                     recoveredValue1010 = (int)(recoveredValue1016);
                     int recoveredValue1017 = 1;
                     recoveredValue1024 = (int)(recoveredValue1013);
            recoveredValue1025 = (int)(recoveredValue1016);
            recoveredValue1026 = (int)(recoveredValue1017);
                     break tryExitrecoveredValue1011;
                  } catch (java.lang.NumberFormatException recoveredValue1019) {
                     int recoveredValue1020 = recoveredValue1009;
                     int recoveredValue1021 = recoveredValue1010;
                     int recoveredValue1022 = 0;
                     recoveredValue1024 = (int)(recoveredValue1020);
            recoveredValue1025 = (int)(recoveredValue1021);
            recoveredValue1026 = (int)(recoveredValue1022);
                     break tryExitrecoveredValue1011;
                  }
                  }
                  int recoveredValue1027 = 0;
                  int[] recoveredValue1028 = com.spire.presentation.packages.sprrer.spr_u201D_;
                  com.spire.presentation.packages.sprbor recoveredValue1029 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
                  int recoveredValue1030 = ((com.spire.presentation.packages.sprbor)(recoveredValue1029)).ordinal();
                  int recoveredValue1031 = recoveredValue1028[recoveredValue1030];
                  switch ((int)(recoveredValue1031)) {
                     case 1: {
                     int recoveredValue1032 = (int)(recoveredValue1027);
                     int recoveredValue1033 = (int)(recoveredValue1026);
                     looprecoveredValue1034: while (true) {
                        if (!(0 != 0)) {
                           if (!(recoveredValue1033 == 0)) {
                              int recoveredValue1038;
                              joinrecoveredValue1035: {
                        if (recoveredValue1024 != recoveredValue1025) {
                                 recoveredValue1038 = (int)(0);
                                 break joinrecoveredValue1035;
                              } else {
                                 recoveredValue1038 = (int)(1);
                                 break joinrecoveredValue1035;
                              }
                              }
                              int recoveredValue1039 = recoveredValue1038;
                              return ((recoveredValue1039 & 1) != 0);
                           }
                           java.lang.String recoveredValue1040 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                           boolean recoveredValue1041 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue1006), (java.lang.String)(recoveredValue1040));
                           boolean recoveredValue1042 = recoveredValue1041;
                           return recoveredValue1041;
                        }
                        int recoveredValue1043 = (int)(recoveredValue1032);
                        int recoveredValue1044 = (int)(recoveredValue1033);
                        recoveredValue1032 = recoveredValue1043;
                        recoveredValue1033 = recoveredValue1044;
                        continue looprecoveredValue1034;
                     }
                     }
                     case 2: {
                     if (!(recoveredValue1026 == 0)) {
                        int recoveredValue1048;
                        joinrecoveredValue1045: {
                  if (recoveredValue1024 == recoveredValue1025) {
                           recoveredValue1048 = (int)(0);
                           break joinrecoveredValue1045;
                        } else {
                           recoveredValue1048 = (int)(1);
                           break joinrecoveredValue1045;
                        }
                        }
                        int recoveredValue1049 = recoveredValue1048;
                        return ((recoveredValue1049 & 1) != 0);
                     }
                     java.lang.String recoveredValue1050 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                     boolean recoveredValue1051 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue1006), (java.lang.String)(recoveredValue1050));
                     int recoveredValue1055;
                     joinrecoveredValue1052: {
               if ((recoveredValue1051 ? 1 : 0) != 0) {
                        recoveredValue1055 = (int)(0);
                        break joinrecoveredValue1052;
                     } else {
                        recoveredValue1055 = (int)(1);
                        break joinrecoveredValue1052;
                     }
                     }
                     int recoveredValue1056 = recoveredValue1055;
                     return ((recoveredValue1056 & 1) != 0);
                     }
                     case 3: {
                     if (!(recoveredValue1026 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue1060 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                        throw recoveredValue1060;
                     }
                     int recoveredValue1064;
                     joinrecoveredValue1061: {
               if (recoveredValue1024 <= recoveredValue1025) {
                        recoveredValue1064 = (int)(0);
                        break joinrecoveredValue1061;
                     } else {
                        recoveredValue1064 = (int)(1);
                        break joinrecoveredValue1061;
                     }
                     }
                     int recoveredValue1065 = recoveredValue1064;
                     return ((recoveredValue1065 & 1) != 0);
                     }
                     case 4: {
                     if (!(recoveredValue1026 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue1069 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                        throw recoveredValue1069;
                     }
                     int recoveredValue1073;
                     joinrecoveredValue1070: {
               if (recoveredValue1024 < recoveredValue1025) {
                        recoveredValue1073 = (int)(0);
                        break joinrecoveredValue1070;
                     } else {
                        recoveredValue1073 = (int)(1);
                        break joinrecoveredValue1070;
                     }
                     }
                     int recoveredValue1074 = recoveredValue1073;
                     return ((recoveredValue1074 & 1) != 0);
                     }
                     case 5: {
                     if (!(recoveredValue1026 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue1078 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
                        throw recoveredValue1078;
                     }
                     int recoveredValue1082;
                     joinrecoveredValue1079: {
               if (recoveredValue1024 >= recoveredValue1025) {
                        recoveredValue1082 = (int)(0);
                        break joinrecoveredValue1079;
                     } else {
                        recoveredValue1082 = (int)(1);
                        break joinrecoveredValue1079;
                     }
                     }
                     int recoveredValue1083 = recoveredValue1082;
                     return ((recoveredValue1083 & 1) != 0);
                     }
                     case 6: {
                     if (!(recoveredValue1026 != 0)) {
                        com.spire.presentation.packages.sprftaa recoveredValue1087 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
                        throw recoveredValue1087;
                     }
                     int recoveredValue1091;
                     joinrecoveredValue1088: {
               if (recoveredValue1024 > recoveredValue1025) {
                        recoveredValue1091 = (int)(0);
                        break joinrecoveredValue1088;
                     } else {
                        recoveredValue1091 = (int)(1);
                        break joinrecoveredValue1088;
                     }
                     }
                     int recoveredValue1092 = recoveredValue1091;
                     return ((recoveredValue1092 & 1) != 0);
                     }
                     default: {
                     return ((recoveredValue1027 & 1) != 0);
                     }
                  }
               }
            }
         }
         }
         case 8: {
         com.spire.presentation.packages.sprxpr recoveredValue1093 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
         java.lang.String recoveredValue1094 = this.spr_u322D__u20DF__u253B_((com.spire.presentation.packages.sprxpr)(recoveredValue1093));
         java.lang.String recoveredValue1095 = recoveredValue1094;
         int recoveredValue1096 = 0;
         int recoveredValue1097 = 0;
         int recoveredValue1098 = (int)(recoveredValue1096);
         int recoveredValue1099 = (int)(recoveredValue1097);
         int recoveredValue1113;
         int recoveredValue1114;
         int recoveredValue1115;
         tryExitrecoveredValue1100: {
   try {
            int recoveredValue1101 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue1095));
            int recoveredValue1102 = recoveredValue1101;
            recoveredValue1098 = (int)(recoveredValue1102);
            java.lang.String recoveredValue1103 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
            int recoveredValue1104 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue1103));
            int recoveredValue1105 = recoveredValue1104;
            recoveredValue1099 = (int)(recoveredValue1105);
            int recoveredValue1106 = 1;
            recoveredValue1113 = (int)(recoveredValue1102);
   recoveredValue1114 = (int)(recoveredValue1105);
   recoveredValue1115 = (int)(recoveredValue1106);
            break tryExitrecoveredValue1100;
         } catch (java.lang.NumberFormatException recoveredValue1108) {
            int recoveredValue1109 = recoveredValue1098;
            int recoveredValue1110 = recoveredValue1099;
            int recoveredValue1111 = 0;
            recoveredValue1113 = (int)(recoveredValue1109);
   recoveredValue1114 = (int)(recoveredValue1110);
   recoveredValue1115 = (int)(recoveredValue1111);
            break tryExitrecoveredValue1100;
         }
         }
         int recoveredValue1116 = 0;
         int[] recoveredValue1117 = com.spire.presentation.packages.sprrer.spr_u201D_;
         com.spire.presentation.packages.sprbor recoveredValue1118 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
         int recoveredValue1119 = ((com.spire.presentation.packages.sprbor)(recoveredValue1118)).ordinal();
         int recoveredValue1120 = recoveredValue1117[recoveredValue1119];
         switch ((int)(recoveredValue1120)) {
            case 1: {
            int recoveredValue1121 = (int)(recoveredValue1116);
            int recoveredValue1122 = (int)(recoveredValue1115);
            looprecoveredValue1123: while (true) {
               if (!(0 != 0)) {
                  if (!(recoveredValue1122 == 0)) {
                     int recoveredValue1127;
                     joinrecoveredValue1124: {
               if (recoveredValue1113 != recoveredValue1114) {
                        recoveredValue1127 = (int)(0);
                        break joinrecoveredValue1124;
                     } else {
                        recoveredValue1127 = (int)(1);
                        break joinrecoveredValue1124;
                     }
                     }
                     int recoveredValue1128 = recoveredValue1127;
                     return ((recoveredValue1128 & 1) != 0);
                  }
                  java.lang.String recoveredValue1129 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  boolean recoveredValue1130 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue1095), (java.lang.String)(recoveredValue1129));
                  boolean recoveredValue1131 = recoveredValue1130;
                  return recoveredValue1130;
               }
               int recoveredValue1132 = (int)(recoveredValue1121);
               int recoveredValue1133 = (int)(recoveredValue1122);
               recoveredValue1121 = recoveredValue1132;
               recoveredValue1122 = recoveredValue1133;
               continue looprecoveredValue1123;
            }
            }
            case 2: {
            if (!(recoveredValue1115 == 0)) {
               int recoveredValue1137;
               joinrecoveredValue1134: {
         if (recoveredValue1113 == recoveredValue1114) {
                  recoveredValue1137 = (int)(0);
                  break joinrecoveredValue1134;
               } else {
                  recoveredValue1137 = (int)(1);
                  break joinrecoveredValue1134;
               }
               }
               int recoveredValue1138 = recoveredValue1137;
               return ((recoveredValue1138 & 1) != 0);
            }
            java.lang.String recoveredValue1139 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
            boolean recoveredValue1140 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue1095), (java.lang.String)(recoveredValue1139));
            int recoveredValue1144;
            joinrecoveredValue1141: {
      if ((recoveredValue1140 ? 1 : 0) != 0) {
               recoveredValue1144 = (int)(0);
               break joinrecoveredValue1141;
            } else {
               recoveredValue1144 = (int)(1);
               break joinrecoveredValue1141;
            }
            }
            int recoveredValue1145 = recoveredValue1144;
            return ((recoveredValue1145 & 1) != 0);
            }
            case 3: {
            if (!(recoveredValue1115 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue1149 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
               throw recoveredValue1149;
            }
            int recoveredValue1153;
            joinrecoveredValue1150: {
      if (recoveredValue1113 <= recoveredValue1114) {
               recoveredValue1153 = (int)(0);
               break joinrecoveredValue1150;
            } else {
               recoveredValue1153 = (int)(1);
               break joinrecoveredValue1150;
            }
            }
            int recoveredValue1154 = recoveredValue1153;
            return ((recoveredValue1154 & 1) != 0);
            }
            case 4: {
            if (!(recoveredValue1115 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue1158 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
               throw recoveredValue1158;
            }
            int recoveredValue1162;
            joinrecoveredValue1159: {
      if (recoveredValue1113 < recoveredValue1114) {
               recoveredValue1162 = (int)(0);
               break joinrecoveredValue1159;
            } else {
               recoveredValue1162 = (int)(1);
               break joinrecoveredValue1159;
            }
            }
            int recoveredValue1163 = recoveredValue1162;
            return ((recoveredValue1163 & 1) != 0);
            }
            case 5: {
            if (!(recoveredValue1115 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue1167 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
               throw recoveredValue1167;
            }
            int recoveredValue1171;
            joinrecoveredValue1168: {
      if (recoveredValue1113 >= recoveredValue1114) {
               recoveredValue1171 = (int)(0);
               break joinrecoveredValue1168;
            } else {
               recoveredValue1171 = (int)(1);
               break joinrecoveredValue1168;
            }
            }
            int recoveredValue1172 = recoveredValue1171;
            return ((recoveredValue1172 & 1) != 0);
            }
            case 6: {
            if (!(recoveredValue1115 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue1176 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
               throw recoveredValue1176;
            }
            int recoveredValue1180;
            joinrecoveredValue1177: {
      if (recoveredValue1113 > recoveredValue1114) {
               recoveredValue1180 = (int)(0);
               break joinrecoveredValue1177;
            } else {
               recoveredValue1180 = (int)(1);
               break joinrecoveredValue1177;
            }
            }
            int recoveredValue1181 = recoveredValue1180;
            return ((recoveredValue1181 & 1) != 0);
            }
            default: {
            return ((recoveredValue1116 & 1) != 0);
            }
         }
         }
         default: {
         int recoveredValue1182 = 0;
         int recoveredValue1183 = 0;
         int recoveredValue1184 = (int)(recoveredValue1182);
         int recoveredValue1185 = (int)(recoveredValue1183);
         int recoveredValue1199;
         int recoveredValue1200;
         int recoveredValue1201;
         tryExitrecoveredValue1186: {
   try {
            int recoveredValue1187 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue10));
            int recoveredValue1188 = recoveredValue1187;
            recoveredValue1184 = (int)(recoveredValue1188);
            java.lang.String recoveredValue1189 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
            int recoveredValue1190 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue1189));
            int recoveredValue1191 = recoveredValue1190;
            recoveredValue1185 = (int)(recoveredValue1191);
            int recoveredValue1192 = 1;
            recoveredValue1199 = (int)(recoveredValue1188);
   recoveredValue1200 = (int)(recoveredValue1191);
   recoveredValue1201 = (int)(recoveredValue1192);
            break tryExitrecoveredValue1186;
         } catch (java.lang.NumberFormatException recoveredValue1194) {
            int recoveredValue1195 = recoveredValue1184;
            int recoveredValue1196 = recoveredValue1185;
            int recoveredValue1197 = 0;
            recoveredValue1199 = (int)(recoveredValue1195);
   recoveredValue1200 = (int)(recoveredValue1196);
   recoveredValue1201 = (int)(recoveredValue1197);
            break tryExitrecoveredValue1186;
         }
         }
         int recoveredValue1202 = 0;
         int[] recoveredValue1203 = com.spire.presentation.packages.sprrer.spr_u201D_;
         com.spire.presentation.packages.sprbor recoveredValue1204 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
         int recoveredValue1205 = ((com.spire.presentation.packages.sprbor)(recoveredValue1204)).ordinal();
         int recoveredValue1206 = recoveredValue1203[recoveredValue1205];
         switch ((int)(recoveredValue1206)) {
            case 1: {
            int recoveredValue1207 = (int)(recoveredValue1202);
            int recoveredValue1208 = (int)(recoveredValue1201);
            looprecoveredValue1209: while (true) {
               if (!(0 != 0)) {
                  if (!(recoveredValue1208 == 0)) {
                     int recoveredValue1213;
                     joinrecoveredValue1210: {
               if (recoveredValue1199 != recoveredValue1200) {
                        recoveredValue1213 = (int)(0);
                        break joinrecoveredValue1210;
                     } else {
                        recoveredValue1213 = (int)(1);
                        break joinrecoveredValue1210;
                     }
                     }
                     int recoveredValue1214 = recoveredValue1213;
                     return ((recoveredValue1214 & 1) != 0);
                  }
                  java.lang.String recoveredValue1215 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  boolean recoveredValue1216 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue1215));
                  boolean recoveredValue1217 = recoveredValue1216;
                  return recoveredValue1216;
               }
               int recoveredValue1218 = (int)(recoveredValue1207);
               int recoveredValue1219 = (int)(recoveredValue1208);
               recoveredValue1207 = recoveredValue1218;
               recoveredValue1208 = recoveredValue1219;
               continue looprecoveredValue1209;
            }
            }
            case 2: {
            if (!(recoveredValue1201 == 0)) {
               int recoveredValue1223;
               joinrecoveredValue1220: {
         if (recoveredValue1199 == recoveredValue1200) {
                  recoveredValue1223 = (int)(0);
                  break joinrecoveredValue1220;
               } else {
                  recoveredValue1223 = (int)(1);
                  break joinrecoveredValue1220;
               }
               }
               int recoveredValue1224 = recoveredValue1223;
               return ((recoveredValue1224 & 1) != 0);
            }
            java.lang.String recoveredValue1225 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
            boolean recoveredValue1226 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue1225));
            int recoveredValue1230;
            joinrecoveredValue1227: {
      if ((recoveredValue1226 ? 1 : 0) != 0) {
               recoveredValue1230 = (int)(0);
               break joinrecoveredValue1227;
            } else {
               recoveredValue1230 = (int)(1);
               break joinrecoveredValue1227;
            }
            }
            int recoveredValue1231 = recoveredValue1230;
            return ((recoveredValue1231 & 1) != 0);
            }
            case 3: {
            if (!(recoveredValue1201 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue1235 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
               throw recoveredValue1235;
            }
            int recoveredValue1239;
            joinrecoveredValue1236: {
      if (recoveredValue1199 <= recoveredValue1200) {
               recoveredValue1239 = (int)(0);
               break joinrecoveredValue1236;
            } else {
               recoveredValue1239 = (int)(1);
               break joinrecoveredValue1236;
            }
            }
            int recoveredValue1240 = recoveredValue1239;
            return ((recoveredValue1240 & 1) != 0);
            }
            case 4: {
            if (!(recoveredValue1201 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue1244 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
               throw recoveredValue1244;
            }
            int recoveredValue1248;
            joinrecoveredValue1245: {
      if (recoveredValue1199 < recoveredValue1200) {
               recoveredValue1248 = (int)(0);
               break joinrecoveredValue1245;
            } else {
               recoveredValue1248 = (int)(1);
               break joinrecoveredValue1245;
            }
            }
            int recoveredValue1249 = recoveredValue1248;
            return ((recoveredValue1249 & 1) != 0);
            }
            case 5: {
            if (!(recoveredValue1201 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue1253 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"))))));
               throw recoveredValue1253;
            }
            int recoveredValue1257;
            joinrecoveredValue1254: {
      if (recoveredValue1199 >= recoveredValue1200) {
               recoveredValue1257 = (int)(0);
               break joinrecoveredValue1254;
            } else {
               recoveredValue1257 = (int)(1);
               break joinrecoveredValue1254;
            }
            }
            int recoveredValue1258 = recoveredValue1257;
            return ((recoveredValue1258 & 1) != 0);
            }
            case 6: {
            if (!(recoveredValue1201 != 0)) {
               com.spire.presentation.packages.sprftaa recoveredValue1262 = new com.spire.presentation.packages.sprftaa((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"))))));
               throw recoveredValue1262;
            }
            int recoveredValue1266;
            joinrecoveredValue1263: {
      if (recoveredValue1199 > recoveredValue1200) {
               recoveredValue1266 = (int)(0);
               break joinrecoveredValue1263;
            } else {
               recoveredValue1266 = (int)(1);
               break joinrecoveredValue1263;
            }
            }
            int recoveredValue1267 = recoveredValue1266;
            return ((recoveredValue1267 & 1) != 0);
            }
            default: {
            return ((recoveredValue1202 & 1) != 0);
            }
         }
         }
      }
   }



   @Override
   public void spr_u25A9__u253B_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
      java.lang.String recoveredValue0 = "name";
      java.lang.String recoveredValue1 = "";
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2020_;
      java.lang.String recoveredValue3 = "";
      ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue4 = recoveredValue1;
      com.spire.presentation.packages.sprwvn recoveredValue5 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2022_;
      java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(recoveredValue5)).iterator();
      java.util.Iterator recoveredValue7 = recoveredValue6;
      java.lang.String recoveredValue8 = (java.lang.String)(recoveredValue4);
      java.util.Iterator recoveredValue9 = (java.util.Iterator)(recoveredValue6);
      looprecoveredValue10: while (true) {
         boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
         if ((recoveredValue11 ? 1 : 0) == 0) {
            java.lang.String recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue8));
            java.lang.String recoveredValue13 = recoveredValue12;
            java.lang.String recoveredValue14 = "axis";
            java.lang.String recoveredValue15 = "";
            java.lang.String recoveredValue16 = "";
            ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue14), (java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue16));
            java.lang.String recoveredValue17 = recoveredValue15;
            com.spire.presentation.packages.sprwvn recoveredValue18 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u203C_;
            java.util.Iterator recoveredValue19 = ((java.lang.Iterable)(recoveredValue18)).iterator();
            java.util.Iterator recoveredValue20 = recoveredValue19;
            java.lang.String recoveredValue21 = (java.lang.String)(recoveredValue17);
            looprecoveredValue22: while (true) {
               boolean recoveredValue23 = ((java.util.Iterator)(recoveredValue20)).hasNext();
               if ((recoveredValue23 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue21));
                  java.lang.String recoveredValue25 = recoveredValue24;
                  java.lang.String recoveredValue26 = "";
                  java.lang.String recoveredValue27 = "val";
                  java.lang.String recoveredValue28 = "ptType";
                  java.lang.String recoveredValue29 = "";
                  ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue28), (java.lang.String)(recoveredValue29), (java.lang.String)(recoveredValue25), (java.lang.String)(recoveredValue29));
                  com.spire.presentation.packages.sprvqz recoveredValue30 = com.spire.presentation.packages.sprlgr.spr_u2031_;
                  java.lang.String recoveredValue31 = "func";
                  java.lang.String recoveredValue32 = "";
                  com.spire.presentation.packages.sprarr recoveredValue33 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u00A7_;
                  int recoveredValue34 = ((com.spire.presentation.packages.sprarr)(recoveredValue33)).spr_u2540_();
                  ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue30), (java.lang.String)(recoveredValue31), (java.lang.String)(recoveredValue32), (int)(recoveredValue34));
                  com.spire.presentation.packages.sprvqz recoveredValue35 = com.spire.presentation.packages.sprlgr.spr_u201D_;
                  java.lang.String recoveredValue36 = "op";
                  java.lang.String recoveredValue37 = "";
                  com.spire.presentation.packages.sprbor recoveredValue38 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2046_;
                  int recoveredValue39 = ((com.spire.presentation.packages.sprbor)(recoveredValue38)).spr_u2540_();
                  ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25CD__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue35), (java.lang.String)(recoveredValue36), (java.lang.String)(recoveredValue37), (int)(recoveredValue39));
                  java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.sprhfr)(arg0)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue40));
                  com.spire.presentation.packages.sprvqz recoveredValue41 = com.spire.presentation.packages.sprlgr.spr_u00B6_;
                  java.lang.String recoveredValue42 = "arg";
                  java.lang.String recoveredValue43 = "";
                  com.spire.presentation.packages.sprxpr recoveredValue44 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
                  int recoveredValue45 = ((com.spire.presentation.packages.sprxpr)(recoveredValue44)).spr_u2540_();
                  ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u251E__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue41), (java.lang.String)(recoveredValue42), (java.lang.String)(recoveredValue43), (int)(recoveredValue45), (int)(0));
                  java.lang.String recoveredValue46 = recoveredValue26;
                  com.spire.presentation.packages.sprwvn recoveredValue47 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2018_;
                  java.util.Iterator recoveredValue48 = ((java.lang.Iterable)(recoveredValue47)).iterator();
                  java.util.Iterator recoveredValue49 = recoveredValue48;
                  java.lang.String recoveredValue50 = (java.lang.String)(recoveredValue46);
                  java.util.Iterator recoveredValue51 = (java.util.Iterator)(recoveredValue48);
                  looprecoveredValue52: while (true) {
                     boolean recoveredValue53 = ((java.util.Iterator)(recoveredValue51)).hasNext();
                     if ((recoveredValue53 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue54 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue50));
                        java.lang.String recoveredValue55 = recoveredValue54;
                        java.lang.String recoveredValue56 = "cnt";
                        java.lang.String recoveredValue57 = "";
                        java.lang.String recoveredValue58 = "";
                        ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue56), (java.lang.String)(recoveredValue57), (java.lang.String)(recoveredValue55), (java.lang.String)(recoveredValue58));
                        java.lang.String recoveredValue59 = recoveredValue57;
                        com.spire.presentation.packages.sprwvn recoveredValue60 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u00AE_;
                        java.util.Iterator recoveredValue61 = ((java.lang.Iterable)(recoveredValue60)).iterator();
                        java.util.Iterator recoveredValue62 = recoveredValue61;
                        java.lang.String recoveredValue63 = (java.lang.String)(recoveredValue59);
                        java.util.Iterator recoveredValue64 = (java.util.Iterator)(recoveredValue61);
                        looprecoveredValue65: while (true) {
                           boolean recoveredValue66 = ((java.util.Iterator)(recoveredValue64)).hasNext();
                           if ((recoveredValue66 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue67 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue63));
                              java.lang.String recoveredValue68 = recoveredValue67;
                              java.lang.String recoveredValue69 = "st";
                              java.lang.String recoveredValue70 = "";
                              java.lang.String recoveredValue71 = "";
                              ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue69), (java.lang.String)(recoveredValue70), (java.lang.String)(recoveredValue68), (java.lang.String)(recoveredValue71));
                              java.lang.String recoveredValue72 = recoveredValue70;
                              com.spire.presentation.packages.sprwvn recoveredValue73 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2122_;
                              java.util.Iterator recoveredValue74 = ((java.lang.Iterable)(recoveredValue73)).iterator();
                              java.util.Iterator recoveredValue75 = recoveredValue74;
                              java.lang.String recoveredValue76 = (java.lang.String)(recoveredValue72);
                              java.util.Iterator recoveredValue77 = (java.util.Iterator)(recoveredValue74);
                              looprecoveredValue78: while (true) {
                                 boolean recoveredValue79 = ((java.util.Iterator)(recoveredValue77)).hasNext();
                                 if ((recoveredValue79 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue80 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue76));
                                    java.lang.String recoveredValue81 = recoveredValue80;
                                    java.lang.String recoveredValue82 = "step";
                                    java.lang.String recoveredValue83 = "";
                                    java.lang.String recoveredValue84 = "";
                                    ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue82), (java.lang.String)(recoveredValue83), (java.lang.String)(recoveredValue81), (java.lang.String)(recoveredValue84));
                                    java.lang.String recoveredValue85 = recoveredValue83;
                                    com.spire.presentation.packages.sprwvn recoveredValue86 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2019_;
                                    java.util.Iterator recoveredValue87 = ((java.lang.Iterable)(recoveredValue86)).iterator();
                                    java.util.Iterator recoveredValue88 = recoveredValue87;
                                    java.lang.String recoveredValue89 = (java.lang.String)(recoveredValue85);
                                    java.util.Iterator recoveredValue90 = (java.util.Iterator)(recoveredValue87);
                                    looprecoveredValue91: while (true) {
                                       boolean recoveredValue92 = ((java.util.Iterator)(recoveredValue90)).hasNext();
                                       if ((recoveredValue92 ? 1 : 0) == 0) {
                                          java.lang.String recoveredValue93 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue89));
                                          java.lang.String recoveredValue94 = recoveredValue93;
                                          java.lang.String recoveredValue95 = "hideLastTrans";
                                          java.lang.String recoveredValue96 = "";
                                          ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25D1__u253A_((java.lang.String)(recoveredValue95), (java.lang.String)(recoveredValue96), (java.lang.String)(recoveredValue94), (java.lang.String)(recoveredValue96));
                                          super.spr_u25A9__u253B_((com.spire.presentation.packages.sprhfr)(arg0));
                                          return;
                                       } else {
                                          java.lang.Object recoveredValue97 = ((java.util.Iterator)(recoveredValue88)).next();
                                          java.lang.Boolean recoveredValue98 = (java.lang.Boolean)((java.lang.Object)(recoveredValue97));
                                          boolean recoveredValue99 = ((java.lang.Boolean)(recoveredValue98)).booleanValue();
                                          boolean recoveredValue100 = recoveredValue99;
                                          java.lang.StringBuilder recoveredValue102 = new java.lang.StringBuilder();
                                          if ((recoveredValue100 ? 1 : 0) != 0) {
                                             java.lang.String recoveredValue103 = "true";
                                             java.lang.StringBuilder recoveredValue104 = ((java.lang.StringBuilder)(recoveredValue102)).append((java.lang.String)(recoveredValue103));
                                             java.lang.StringBuilder recoveredValue105 = ((java.lang.StringBuilder)(recoveredValue104)).append((char)((char)(32)));
                                             java.lang.String recoveredValue106 = ((java.lang.StringBuilder)(recoveredValue105)).toString();
                                             java.lang.String recoveredValue107 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue89), (java.lang.String)(recoveredValue106));
                                             java.lang.String recoveredValue108 = recoveredValue107;
                                             java.lang.String recoveredValue109 = (java.lang.String)(recoveredValue108);
                                             java.util.Iterator recoveredValue110 = (java.util.Iterator)(recoveredValue88);
                                             recoveredValue89 = recoveredValue109;
                                             recoveredValue90 = recoveredValue110;
                                             continue looprecoveredValue91;
                                          } else {
                                             java.lang.String recoveredValue111 = "false";
                                             java.lang.StringBuilder recoveredValue112 = ((java.lang.StringBuilder)(recoveredValue102)).append((java.lang.String)(recoveredValue111));
                                             java.lang.StringBuilder recoveredValue113 = ((java.lang.StringBuilder)(recoveredValue112)).append((char)((char)(32)));
                                             java.lang.String recoveredValue114 = ((java.lang.StringBuilder)(recoveredValue113)).toString();
                                             java.lang.String recoveredValue115 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue89), (java.lang.String)(recoveredValue114));
                                             java.lang.String recoveredValue116 = recoveredValue115;
                                             java.lang.String recoveredValue117 = (java.lang.String)(recoveredValue116);
                                             java.util.Iterator recoveredValue118 = (java.util.Iterator)(recoveredValue88);
                                             recoveredValue89 = recoveredValue117;
                                             recoveredValue90 = recoveredValue118;
                                             continue looprecoveredValue91;
                                          }
                                       }
                                    }
                                 } else {
                                    java.lang.Object recoveredValue119 = ((java.util.Iterator)(recoveredValue75)).next();
                                    java.lang.Integer recoveredValue120 = (java.lang.Integer)((java.lang.Object)(recoveredValue119));
                                    int recoveredValue121 = ((java.lang.Integer)(recoveredValue120)).intValue();
                                    int recoveredValue122 = recoveredValue121;
                                    java.lang.StringBuilder recoveredValue124 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue125 = java.lang.Integer.toString((int)(recoveredValue122));
                                    java.lang.StringBuilder recoveredValue126 = ((java.lang.StringBuilder)(recoveredValue124)).insert((int)(0), (java.lang.String)(recoveredValue125));
                                    java.lang.StringBuilder recoveredValue127 = ((java.lang.StringBuilder)(recoveredValue126)).append((char)((char)(32)));
                                    java.lang.String recoveredValue128 = ((java.lang.StringBuilder)(recoveredValue127)).toString();
                                    java.lang.String recoveredValue129 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue76), (java.lang.String)(recoveredValue128));
                                    java.lang.String recoveredValue130 = recoveredValue129;
                                    java.lang.String recoveredValue131 = (java.lang.String)(recoveredValue130);
                                    java.util.Iterator recoveredValue132 = (java.util.Iterator)(recoveredValue75);
                                    recoveredValue76 = recoveredValue131;
                                    recoveredValue77 = recoveredValue132;
                                    continue looprecoveredValue78;
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue133 = ((java.util.Iterator)(recoveredValue62)).next();
                              java.lang.Integer recoveredValue134 = (java.lang.Integer)((java.lang.Object)(recoveredValue133));
                              int recoveredValue135 = ((java.lang.Integer)(recoveredValue134)).intValue();
                              int recoveredValue136 = recoveredValue135;
                              java.lang.StringBuilder recoveredValue138 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue139 = java.lang.Integer.toString((int)(recoveredValue136));
                              java.lang.StringBuilder recoveredValue140 = ((java.lang.StringBuilder)(recoveredValue138)).insert((int)(0), (java.lang.String)(recoveredValue139));
                              java.lang.StringBuilder recoveredValue141 = ((java.lang.StringBuilder)(recoveredValue140)).append((char)((char)(32)));
                              java.lang.String recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue141)).toString();
                              java.lang.String recoveredValue143 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue63), (java.lang.String)(recoveredValue142));
                              java.lang.String recoveredValue144 = recoveredValue143;
                              java.lang.String recoveredValue145 = (java.lang.String)(recoveredValue144);
                              java.util.Iterator recoveredValue146 = (java.util.Iterator)(recoveredValue62);
                              recoveredValue63 = recoveredValue145;
                              recoveredValue64 = recoveredValue146;
                              continue looprecoveredValue65;
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue147 = ((java.util.Iterator)(recoveredValue49)).next();
                        java.lang.Integer recoveredValue148 = (java.lang.Integer)((java.lang.Object)(recoveredValue147));
                        int recoveredValue149 = ((java.lang.Integer)(recoveredValue148)).intValue();
                        int recoveredValue150 = recoveredValue149;
                        java.lang.StringBuilder recoveredValue152 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue153 = java.lang.Integer.toString((int)(recoveredValue150));
                        java.lang.StringBuilder recoveredValue154 = ((java.lang.StringBuilder)(recoveredValue152)).insert((int)(0), (java.lang.String)(recoveredValue153));
                        java.lang.StringBuilder recoveredValue155 = ((java.lang.StringBuilder)(recoveredValue154)).append((char)((char)(32)));
                        java.lang.String recoveredValue156 = ((java.lang.StringBuilder)(recoveredValue155)).toString();
                        java.lang.String recoveredValue157 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue50), (java.lang.String)(recoveredValue156));
                        java.lang.String recoveredValue158 = recoveredValue157;
                        java.lang.String recoveredValue159 = (java.lang.String)(recoveredValue158);
                        java.util.Iterator recoveredValue160 = (java.util.Iterator)(recoveredValue49);
                        recoveredValue50 = recoveredValue159;
                        recoveredValue51 = recoveredValue160;
                        continue looprecoveredValue52;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue161 = ((java.util.Iterator)(recoveredValue20)).next();
                  com.spire.presentation.packages.sprjkr recoveredValue162 = (com.spire.presentation.packages.sprjkr)((java.lang.Object)(recoveredValue161));
                  com.spire.presentation.packages.sprjkr recoveredValue163 = recoveredValue162;
                  int recoveredValue164 = ((com.spire.presentation.packages.sprjkr)(recoveredValue162)).spr_u2540_();
                  com.spire.presentation.packages.sprukr recoveredValue165 = com.spire.presentation.packages.sprukr.spr_u203C_;
                  int recoveredValue166 = ((com.spire.presentation.packages.sprukr)(recoveredValue165)).spr_u2540_();
                  if (recoveredValue164 == recoveredValue166) {
                     java.lang.String recoveredValue167 = (java.lang.String)(recoveredValue21);
                     recoveredValue21 = recoveredValue167;
                     continue looprecoveredValue22;
                  } else {
                     com.spire.presentation.packages.sprvqz recoveredValue168 = com.spire.presentation.packages.sprlgr.spr_u00A9_;
                     int recoveredValue169 = ((com.spire.presentation.packages.sprjkr)(recoveredValue163)).spr_u2540_();
                     int recoveredValue170 = (recoveredValue169 + 32);
                     java.lang.String recoveredValue171 = ((com.spire.presentation.packages.sprvqz)(recoveredValue168)).spr_u2534_((int)(recoveredValue170));
                     java.lang.String recoveredValue172 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue21), (java.lang.String)(recoveredValue171));
                     java.lang.String recoveredValue173 = recoveredValue172;
                     java.lang.String recoveredValue174 = (java.lang.String)(recoveredValue173);
                     recoveredValue21 = recoveredValue174;
                     continue looprecoveredValue22;
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue175 = ((java.util.Iterator)(recoveredValue7)).next();
            java.lang.Integer recoveredValue176 = (java.lang.Integer)((java.lang.Object)(recoveredValue175));
            int recoveredValue177 = ((java.lang.Integer)(recoveredValue176)).intValue();
            int recoveredValue178 = recoveredValue177;
            java.lang.StringBuilder recoveredValue180 = new java.lang.StringBuilder();
            com.spire.presentation.packages.sprvqz recoveredValue181 = com.spire.presentation.packages.sprlgr.spr_u2026_;
            java.lang.Integer recoveredValue182 = java.lang.Integer.valueOf((int)(recoveredValue178));
            int recoveredValue183 = ((java.lang.Integer)(recoveredValue182)).intValue();
            java.lang.String recoveredValue184 = ((com.spire.presentation.packages.sprvqz)(recoveredValue181)).spr_u2534_((int)(recoveredValue183));
            java.lang.StringBuilder recoveredValue185 = ((java.lang.StringBuilder)(recoveredValue180)).append((java.lang.String)(recoveredValue184));
            java.lang.StringBuilder recoveredValue186 = ((java.lang.StringBuilder)(recoveredValue185)).append((char)((char)(32)));
            java.lang.String recoveredValue187 = ((java.lang.StringBuilder)(recoveredValue186)).toString();
            java.lang.String recoveredValue188 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue8), (java.lang.String)(recoveredValue187));
            java.lang.String recoveredValue189 = recoveredValue188;
            java.lang.String recoveredValue190 = (java.lang.String)(recoveredValue189);
            java.util.Iterator recoveredValue191 = (java.util.Iterator)(recoveredValue7);
            recoveredValue8 = recoveredValue190;
            recoveredValue9 = recoveredValue191;
            continue looprecoveredValue10;
         }
      }
   }



   // $VF: Unable to simplify switch on enum

   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)

   public boolean spr_u2585__u253B_/* $VF was: spr▅┻ */(sprmpr sprmpr) throws sprecr {

      String s = this.spr_u25A4__u253B_/* $VF was: spr▤┻ */(sprmpr);

      int i = 0;

      int j = 0;

      int[] aint2 = new int[1];

      boolean flag1 = true;

      aint2[0] = i;

      int[] aint = aint2;

      boolean a = sprmija.spr_u258E__u215A_/* $VF was: spr▎⅚ */(s, aint);
      i = aint[0];

      if (a) {

         aint2 = new int[1];

         flag1 = true;

         aint2[0] = j;

         int[] aint1 = aint2;

         sprmija.spr_u258E__u215A_/* $VF was: spr▎⅚ */(this.spr_u201C_, aint1);

         j = aint1[0];

      }



      int k = 0;

      switch (sprrer.spr_u201D_[this.spr_u2046_.ordinal()]) {

         case 1:



            return a ? i == j : sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u201C_);

         case 2:

            if (a) {

               return i != j;

            }



            return !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, this.spr_u201C_);

         case 3:

            if (!a) {

               throw new sprecr(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"));

            }



            return i > j;

         case 4:

            if (!a) {

               throw new sprecr(

                  sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */(

                     "\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"

                  )

               );

            }



            return i >= j;

         case 5:

            if (!a) {

               throw new sprecr(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("}UwWsQ}W2\u0007{C0\u0005w]bWwVaL}K2La\u0005{KdD~Lv"));

            }



            return i < j;

         case 6:

            if (!a) {

               throw new sprecr(

                  sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */(

                     "\u0018\u0019\u0012\u001b\u0016\u001d\u0018\u001bWK\u001e\u000fUI\u0012\u0011\u0007\u001b\u0012\u001a\u0004\u0000\u0018\u0007W\u0000\u0004I\u001e\u0007\u0001\b\u001b\u0000\u0013"

                  )

               );

            } else {

               k = i <= j ? 1 : 0;

            }

         default:

            return k != 0;

      }

   }



   static {

      String[] astring = new String[10];

      boolean flag = true;

      astring[0] = "none";

      astring[1] = "animLvl";

      astring[2] = "animOne";

      astring[3] = sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("GgIWKsG~@v");

      astring[4] = "chMax";

      astring[5] = "chPref";

      astring[6] = "dir";

      astring[7] = "hierBranch";

      astring[8] = "orgChart";

      astring[9] = "resizeHandles";

      spr_u00B6_ = new sprvqz(astring);

      astring = new String[10];

      flag = true;

      astring[0] = "all";

      astring[1] = "asst";

      astring[2] = "doc";

      astring[3] = "node";

      astring[4] = "nonAsst";

      astring[5] = "nonNorm";

      astring[6] = "norm";

      astring[7] = "parTrans";

      astring[8] = "pres";

      astring[9] = "sibTrans";

      spr_u00A9_ = new sprvqz(astring);

      astring = new String[8];

      flag = true;

      astring[0] = "cnt";

      astring[1] = sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\f\u0007\u001d\u001f");

      astring[2] = sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hs]V@bQz");

      astring[3] = "pos";

      astring[4] = sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0006\u0004,\u0001\f\u0019");

      astring[5] = sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("U}V]Av");

      astring[6] = sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0012\u001f'\u0006\u0004");

      astring[7] = sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("dD`");

      spr_u2031_ = new sprvqz(astring);

      astring = new String[6];

      flag = true;

      astring[0] = sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0018\u0002");

      astring[1] = sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("Bf");

      astring[2] = "gte";

      astring[3] = "lt";

      astring[4] = sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u001d\u0012");

      astring[5] = sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("|@c");

      spr_u201D_ = new sprvqz(astring);

      astring = new String[13];

      flag = true;

      astring[0] = "none";

      astring[1] = "ancst";

      astring[2] = "ancstOrSelf";

      astring[3] = "ch";

      astring[4] = "des";

      astring[5] = "desOrSelf";

      astring[6] = "follow";

      astring[7] = "followSib";

      astring[8] = "par";

      astring[9] = "preced";

      astring[10] = "precedSib";

      astring[11] = "root";

      astring[12] = "self";

      spr_u2026_ = new sprvqz(astring);

   }



   public sprlgr(sprhfr sprhfr) throws sprpvaa {

      this.spr_u00AE_ = new sprwvn();

      this.spr_u2122_ = new sprwvn();

      this.spr_u2019_ = new sprwvn();

      this.spr_u2020_ = "";

      this.spr_u201C_ = "";

      this.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);

   }


   private java.lang.String spr_u25A4__u253B_(com.spire.presentation.packages.sprmpr arg0) {
      java.lang.String recoveredValue0 = "";
      java.lang.String recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = com.spire.presentation.packages.sprrer.spr_u2031_;
      com.spire.presentation.packages.sprarr recoveredValue3 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u00A7_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprarr)(recoveredValue3)).ordinal();
      int recoveredValue5 = recoveredValue2[recoveredValue4];
      switch (recoveredValue5) {
         case 1: {
         java.lang.String recoveredValue6 = (java.lang.String)(recoveredValue1);
         com.spire.presentation.packages.sprmpr recoveredValue7 = (com.spire.presentation.packages.sprmpr)(arg0);
         looprecoveredValue8: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sproor recoveredValue9 = ((com.spire.presentation.packages.sprmpr)(recoveredValue7)).spr_u222B__u253E_((com.spire.presentation.packages.sprlar)(this), (boolean)(((0 & 1) != 0)));
               int recoveredValue10 = ((com.spire.presentation.packages.sproor)(recoveredValue9)).size();
               java.lang.String recoveredValue11 = java.lang.Integer.toString((int)(recoveredValue10));
               java.lang.String recoveredValue12 = recoveredValue11;
               return (java.lang.String)(recoveredValue11);
            }
            java.lang.String recoveredValue13 = (java.lang.String)(recoveredValue6);
            com.spire.presentation.packages.sprmpr recoveredValue14 = (com.spire.presentation.packages.sprmpr)(recoveredValue7);
            recoveredValue6 = recoveredValue13;
            recoveredValue7 = recoveredValue14;
            continue looprecoveredValue8;
         }
         }
         case 2: {
         int recoveredValue15 = 0;
         com.spire.presentation.packages.sproor recoveredValue16 = ((com.spire.presentation.packages.sprmpr)(arg0)).spr_u222B__u253E_((com.spire.presentation.packages.sprlar)(this), (boolean)(((0 & 1) != 0)));
         java.util.Iterator recoveredValue17 = ((java.lang.Iterable)(recoveredValue16)).iterator();
         java.util.Iterator recoveredValue18 = recoveredValue17;
         int recoveredValue19 = (int)(recoveredValue15);
         looprecoveredValue20: while (true) {
            boolean recoveredValue21 = ((java.util.Iterator)(recoveredValue18)).hasNext();
            if ((recoveredValue21 ? 1 : 0) == 0) {
               java.lang.String recoveredValue22 = java.lang.Integer.toString((int)(recoveredValue19));
               java.lang.String recoveredValue23 = recoveredValue22;
               return (java.lang.String)(recoveredValue22);
            } else {
               java.lang.Object recoveredValue24 = ((java.util.Iterator)(recoveredValue18)).next();
               com.spire.presentation.packages.sprmpr recoveredValue25 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue24));
               com.spire.presentation.packages.sprmpr recoveredValue26 = recoveredValue25;
               int recoveredValue27 = ((com.spire.presentation.packages.sprmpr)(recoveredValue25)).spr_u203C__u2508_();
               if (recoveredValue27 <= recoveredValue19) {
                  int recoveredValue28 = (int)(recoveredValue19);
                  recoveredValue19 = recoveredValue28;
                  continue looprecoveredValue20;
               } else {
                  int recoveredValue29 = ((com.spire.presentation.packages.sprmpr)(recoveredValue26)).spr_u203C__u2508_();
                  int recoveredValue30 = recoveredValue29;
                  int recoveredValue31 = (int)(recoveredValue30);
                  recoveredValue19 = recoveredValue31;
                  continue looprecoveredValue20;
               }
            }
         }
         }
         case 3: {
         int recoveredValue32 = ((com.spire.presentation.packages.sprmpr)(arg0)).spr_u21A1__u253E_();
         java.lang.String recoveredValue33 = java.lang.Integer.toString((int)(recoveredValue32));
         java.lang.String recoveredValue34 = recoveredValue33;
         return (java.lang.String)(recoveredValue33);
         }
         case 4: {
         int recoveredValue35 = ((com.spire.presentation.packages.sprmpr)(arg0)).spr_u203C__u2508_();
         java.lang.String recoveredValue36 = java.lang.Integer.toString((int)(recoveredValue35));
         java.lang.String recoveredValue37 = recoveredValue36;
         return (java.lang.String)(recoveredValue36);
         }
         case 5: {
         int recoveredValue38 = ((com.spire.presentation.packages.sprmpr)(arg0)).spr_u21A1__u253E_();
         int recoveredValue39 = (recoveredValue38 - 1);
         int recoveredValue40 = (recoveredValue39 % 2);
         if (recoveredValue40 != 0) {
            java.lang.String recoveredValue41 = "0";
            java.lang.String recoveredValue42 = recoveredValue41;
            return (java.lang.String)(recoveredValue42);
         } else {
            java.lang.String recoveredValue43 = "1";
            java.lang.String recoveredValue44 = recoveredValue43;
            return (java.lang.String)(recoveredValue44);
         }
         }
         case 6: {
         int recoveredValue45 = ((com.spire.presentation.packages.sprmpr)(arg0)).spr_u21A1__u253E_();
         int recoveredValue46 = (recoveredValue45 - 1);
         int recoveredValue47 = (recoveredValue46 % 2);
         if (recoveredValue47 == 0) {
            java.lang.String recoveredValue48 = "0";
            java.lang.String recoveredValue49 = recoveredValue48;
            return (java.lang.String)(recoveredValue49);
         } else {
            java.lang.String recoveredValue50 = "1";
            java.lang.String recoveredValue51 = recoveredValue50;
            return (java.lang.String)(recoveredValue51);
         }
         }
         case 7: {
         int recoveredValue52 = ((com.spire.presentation.packages.sprmpr)(arg0)).spr_u2587__u253E_();
         java.lang.String recoveredValue53 = java.lang.Integer.toString((int)(recoveredValue52));
         java.lang.String recoveredValue54 = recoveredValue53;
         return (java.lang.String)(recoveredValue53);
         }
         case 8: {
         java.lang.String recoveredValue55 = this.spr_u322D__u20DF__u253A_();
         java.lang.String recoveredValue56 = recoveredValue55;
         return (java.lang.String)(recoveredValue56);
         }
         default: {
         return (java.lang.String)(recoveredValue1);
         }
      }
   }

   private java.lang.String spr_u322D__u20DF__u253B_(com.spire.presentation.packages.sprxpr arg0) {
      com.spire.presentation.packages.sprxpr recoveredValue0 = com.spire.presentation.packages.sprxpr.spr_u2021_;
      if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue0)))) {
         return (java.lang.String)(null);
      }
      com.spire.presentation.packages.sprpjr recoveredValue1 = ((com.spire.presentation.packages.sprbgr)(this)).spr_u2031_;
      com.spire.presentation.packages.sprbgr recoveredValue2 = ((com.spire.presentation.packages.sprpjr)(recoveredValue1)).spr_u2031_;
      com.spire.presentation.packages.sprbgr recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprbgr recoveredValue5 = (com.spire.presentation.packages.sprbgr)(recoveredValue3);
      com.spire.presentation.packages.sprbgr recoveredValue6 = (com.spire.presentation.packages.sprbgr)(recoveredValue2);
      com.spire.presentation.packages.sprbgr recoveredValue82;
      loopExitrecoveredValue4: {
looprecoveredValue7: while (true) {
         if (recoveredValue6 == null) {
            recoveredValue82 = (com.spire.presentation.packages.sprbgr)(recoveredValue5);
            break loopExitrecoveredValue4;
         } else {
            boolean recoveredValue9 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprcxq);
            if ((recoveredValue9 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpjr recoveredValue10 = ((com.spire.presentation.packages.sprbgr)(recoveredValue5)).spr_u2031_;
               com.spire.presentation.packages.sprbgr recoveredValue11 = ((com.spire.presentation.packages.sprpjr)(recoveredValue10)).spr_u2031_;
               com.spire.presentation.packages.sprbgr recoveredValue12 = recoveredValue11;
               com.spire.presentation.packages.sprbgr recoveredValue13 = (com.spire.presentation.packages.sprbgr)(recoveredValue12);
               com.spire.presentation.packages.sprbgr recoveredValue14 = (com.spire.presentation.packages.sprbgr)(recoveredValue11);
               recoveredValue5 = recoveredValue13;
               recoveredValue6 = recoveredValue14;
               continue looprecoveredValue7;
            } else {
               com.spire.presentation.packages.sprcxq recoveredValue15 = (com.spire.presentation.packages.sprcxq)((java.lang.Object)(recoveredValue5));
               com.spire.presentation.packages.sprjgr recoveredValue16 = ((com.spire.presentation.packages.sprcxq)(recoveredValue15)).spr_u2026_;
               java.util.Iterator recoveredValue17 = ((java.lang.Iterable)(recoveredValue16)).iterator();
               java.util.Iterator recoveredValue18 = recoveredValue17;
               loopExitrecoveredValue19: {
         looprecoveredValue20: while (true) {
                  boolean recoveredValue21 = ((java.util.Iterator)(recoveredValue18)).hasNext();
                  if ((recoveredValue21 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue19;
                  } else {
                     java.lang.Object recoveredValue23 = ((java.util.Iterator)(recoveredValue18)).next();
                     com.spire.presentation.packages.sprivq recoveredValue24 = (com.spire.presentation.packages.sprivq)((java.lang.Object)(recoveredValue23));
                     com.spire.presentation.packages.sprivq recoveredValue25 = recoveredValue24;
                     boolean recoveredValue26 = ((java.lang.Object)(recoveredValue24) instanceof com.spire.presentation.packages.sprgbr);
                     joinrecoveredValue27: {
               if ((recoveredValue26 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue27;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue29 = com.spire.presentation.packages.sprxpr.spr_u2031_;
                        if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue29)))) {
                           java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprivq)(recoveredValue25)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue30);
                        }
                        
                        break joinrecoveredValue27;
                     }
                     }
                     boolean recoveredValue32 = ((java.lang.Object)(recoveredValue25) instanceof com.spire.presentation.packages.sprdxq);
                     joinrecoveredValue33: {
               if ((recoveredValue32 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue33;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue35 = com.spire.presentation.packages.sprxpr.spr_u2020_;
                        if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue35)))) {
                           java.lang.String recoveredValue36 = ((com.spire.presentation.packages.sprivq)(recoveredValue25)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue36);
                        }
                        
                        break joinrecoveredValue33;
                     }
                     }
                     boolean recoveredValue38 = ((java.lang.Object)(recoveredValue25) instanceof com.spire.presentation.packages.sprher);
                     joinrecoveredValue39: {
               if ((recoveredValue38 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue39;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue41 = com.spire.presentation.packages.sprxpr.spr_u2018_;
                        if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue41)))) {
                           java.lang.String recoveredValue42 = ((com.spire.presentation.packages.sprivq)(recoveredValue25)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue42);
                        }
                        
                        break joinrecoveredValue39;
                     }
                     }
                     boolean recoveredValue44 = ((java.lang.Object)(recoveredValue25) instanceof com.spire.presentation.packages.sprgdr);
                     joinrecoveredValue45: {
               if ((recoveredValue44 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue45;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue47 = com.spire.presentation.packages.sprxpr.spr_u2019_;
                        if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue47)))) {
                           java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprivq)(recoveredValue25)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue48);
                        }
                        
                        break joinrecoveredValue45;
                     }
                     }
                     boolean recoveredValue50 = ((java.lang.Object)(recoveredValue25) instanceof com.spire.presentation.packages.spryfr);
                     joinrecoveredValue51: {
               if ((recoveredValue50 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue51;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue53 = com.spire.presentation.packages.sprxpr.spr_u201C_;
                        if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue53)))) {
                           java.lang.String recoveredValue54 = ((com.spire.presentation.packages.sprivq)(recoveredValue25)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue54);
                        }
                        
                        break joinrecoveredValue51;
                     }
                     }
                     boolean recoveredValue56 = ((java.lang.Object)(recoveredValue25) instanceof com.spire.presentation.packages.sprmxq);
                     joinrecoveredValue57: {
               if ((recoveredValue56 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue57;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue59 = com.spire.presentation.packages.sprxpr.spr_u2022_;
                        if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue59)))) {
                           java.lang.String recoveredValue60 = ((com.spire.presentation.packages.sprivq)(recoveredValue25)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue60);
                        }
                        
                        break joinrecoveredValue57;
                     }
                     }
                     boolean recoveredValue62 = ((java.lang.Object)(recoveredValue25) instanceof com.spire.presentation.packages.spriyq);
                     joinrecoveredValue63: {
               if ((recoveredValue62 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue63;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue65 = com.spire.presentation.packages.sprxpr.spr_u00A9_;
                        if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue65)))) {
                           java.lang.String recoveredValue66 = ((com.spire.presentation.packages.sprivq)(recoveredValue25)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue66);
                        }
                        
                        break joinrecoveredValue63;
                     }
                     }
                     boolean recoveredValue68 = ((java.lang.Object)(recoveredValue25) instanceof com.spire.presentation.packages.sprsxq);
                     if ((recoveredValue68 ? 1 : 0) == 0) {
                        boolean recoveredValue69 = ((java.lang.Object)(recoveredValue25) instanceof com.spire.presentation.packages.sprbzq);
                        if ((recoveredValue69 ? 1 : 0) == 0) {
                           continue looprecoveredValue20;
                        } else {
                           com.spire.presentation.packages.sprxpr recoveredValue70 = com.spire.presentation.packages.sprxpr.spr_u201D_;
                           if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue70))) {
                              continue looprecoveredValue20;
                           } else {
                              java.lang.String recoveredValue71 = ((com.spire.presentation.packages.sprivq)(recoveredValue25)).spr_uFE34__u253B_();
                              return (java.lang.String)(recoveredValue71);
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue72 = com.spire.presentation.packages.sprxpr.spr_u00B6_;
                        if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue72)))) {
                           java.lang.String recoveredValue73 = ((com.spire.presentation.packages.sprivq)(recoveredValue25)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue73);
                        }
                        boolean recoveredValue74 = ((java.lang.Object)(recoveredValue25) instanceof com.spire.presentation.packages.sprbzq);
                        if ((recoveredValue74 ? 1 : 0) == 0) {
                           continue looprecoveredValue20;
                        } else {
                           com.spire.presentation.packages.sprxpr recoveredValue75 = com.spire.presentation.packages.sprxpr.spr_u201D_;
                           if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue75))) {
                              continue looprecoveredValue20;
                           } else {
                              java.lang.String recoveredValue76 = ((com.spire.presentation.packages.sprivq)(recoveredValue25)).spr_uFE34__u253B_();
                              return (java.lang.String)(recoveredValue76);
                           }
                        }
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprpjr recoveredValue77 = ((com.spire.presentation.packages.sprbgr)(recoveredValue5)).spr_u2031_;
               com.spire.presentation.packages.sprbgr recoveredValue78 = ((com.spire.presentation.packages.sprpjr)(recoveredValue77)).spr_u2031_;
               com.spire.presentation.packages.sprbgr recoveredValue79 = recoveredValue78;
               com.spire.presentation.packages.sprbgr recoveredValue80 = (com.spire.presentation.packages.sprbgr)(recoveredValue79);
               com.spire.presentation.packages.sprbgr recoveredValue81 = (com.spire.presentation.packages.sprbgr)(recoveredValue78);
               recoveredValue5 = recoveredValue80;
               recoveredValue6 = recoveredValue81;
               continue looprecoveredValue7;
            }
         }
      }
      }
      return (java.lang.String)(null);
   }

   private java.lang.String spr_u322D__u20DF__u253A_() {
      com.spire.presentation.packages.sprxpr recoveredValue0 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
      com.spire.presentation.packages.sprxpr recoveredValue1 = com.spire.presentation.packages.sprxpr.spr_u2021_;
      if (!(((java.lang.Object)(recoveredValue0)) != ((java.lang.Object)(recoveredValue1)))) {
         return (java.lang.String)(null);
      }
      com.spire.presentation.packages.sprpjr recoveredValue2 = ((com.spire.presentation.packages.sprbgr)(this)).spr_u2031_;
      com.spire.presentation.packages.sprbgr recoveredValue3 = ((com.spire.presentation.packages.sprpjr)(recoveredValue2)).spr_u2031_;
      com.spire.presentation.packages.sprbgr recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprbgr recoveredValue6 = (com.spire.presentation.packages.sprbgr)(recoveredValue4);
      com.spire.presentation.packages.sprbgr recoveredValue7 = (com.spire.presentation.packages.sprbgr)(recoveredValue3);
      com.spire.presentation.packages.sprbgr recoveredValue94;
      loopExitrecoveredValue5: {
looprecoveredValue8: while (true) {
         if (recoveredValue7 == null) {
            recoveredValue94 = (com.spire.presentation.packages.sprbgr)(recoveredValue6);
            break loopExitrecoveredValue5;
         } else {
            boolean recoveredValue10 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.sprcxq);
            if ((recoveredValue10 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpjr recoveredValue11 = ((com.spire.presentation.packages.sprbgr)(recoveredValue6)).spr_u2031_;
               if (!(recoveredValue11 != null)) {
                  return (java.lang.String)(null);
               }
               com.spire.presentation.packages.sprpjr recoveredValue12 = ((com.spire.presentation.packages.sprbgr)(recoveredValue6)).spr_u2031_;
               com.spire.presentation.packages.sprbgr recoveredValue13 = ((com.spire.presentation.packages.sprpjr)(recoveredValue12)).spr_u2031_;
               com.spire.presentation.packages.sprbgr recoveredValue14 = recoveredValue13;
               com.spire.presentation.packages.sprbgr recoveredValue15 = (com.spire.presentation.packages.sprbgr)(recoveredValue14);
               com.spire.presentation.packages.sprbgr recoveredValue16 = (com.spire.presentation.packages.sprbgr)(recoveredValue13);
               recoveredValue6 = recoveredValue15;
               recoveredValue7 = recoveredValue16;
               continue looprecoveredValue8;
            } else {
               com.spire.presentation.packages.sprcxq recoveredValue17 = (com.spire.presentation.packages.sprcxq)((java.lang.Object)(recoveredValue6));
               com.spire.presentation.packages.sprjgr recoveredValue18 = ((com.spire.presentation.packages.sprcxq)(recoveredValue17)).spr_u2026_;
               java.util.Iterator recoveredValue19 = ((java.lang.Iterable)(recoveredValue18)).iterator();
               java.util.Iterator recoveredValue20 = recoveredValue19;
               loopExitrecoveredValue21: {
         looprecoveredValue22: while (true) {
                  boolean recoveredValue23 = ((java.util.Iterator)(recoveredValue20)).hasNext();
                  if ((recoveredValue23 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue21;
                  } else {
                     java.lang.Object recoveredValue25 = ((java.util.Iterator)(recoveredValue20)).next();
                     com.spire.presentation.packages.sprivq recoveredValue26 = (com.spire.presentation.packages.sprivq)((java.lang.Object)(recoveredValue25));
                     com.spire.presentation.packages.sprivq recoveredValue27 = recoveredValue26;
                     boolean recoveredValue28 = ((java.lang.Object)(recoveredValue26) instanceof com.spire.presentation.packages.sprgbr);
                     joinrecoveredValue29: {
               if ((recoveredValue28 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue29;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue31 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprxpr recoveredValue32 = com.spire.presentation.packages.sprxpr.spr_u2031_;
                        if (!(((java.lang.Object)(recoveredValue31)) != ((java.lang.Object)(recoveredValue32)))) {
                           java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprivq)(recoveredValue27)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue33);
                        }
                        
                        break joinrecoveredValue29;
                     }
                     }
                     boolean recoveredValue35 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprdxq);
                     joinrecoveredValue36: {
               if ((recoveredValue35 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue36;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue38 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprxpr recoveredValue39 = com.spire.presentation.packages.sprxpr.spr_u2020_;
                        if (!(((java.lang.Object)(recoveredValue38)) != ((java.lang.Object)(recoveredValue39)))) {
                           java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprivq)(recoveredValue27)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue40);
                        }
                        
                        break joinrecoveredValue36;
                     }
                     }
                     boolean recoveredValue42 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprher);
                     joinrecoveredValue43: {
               if ((recoveredValue42 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue43;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue45 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprxpr recoveredValue46 = com.spire.presentation.packages.sprxpr.spr_u2018_;
                        if (!(((java.lang.Object)(recoveredValue45)) != ((java.lang.Object)(recoveredValue46)))) {
                           java.lang.String recoveredValue47 = ((com.spire.presentation.packages.sprivq)(recoveredValue27)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue47);
                        }
                        
                        break joinrecoveredValue43;
                     }
                     }
                     boolean recoveredValue49 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprgdr);
                     joinrecoveredValue50: {
               if ((recoveredValue49 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue50;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue52 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprxpr recoveredValue53 = com.spire.presentation.packages.sprxpr.spr_u2019_;
                        if (!(((java.lang.Object)(recoveredValue52)) != ((java.lang.Object)(recoveredValue53)))) {
                           java.lang.String recoveredValue54 = ((com.spire.presentation.packages.sprivq)(recoveredValue27)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue54);
                        }
                        
                        break joinrecoveredValue50;
                     }
                     }
                     boolean recoveredValue56 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.spryfr);
                     joinrecoveredValue57: {
               if ((recoveredValue56 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue57;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue59 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprxpr recoveredValue60 = com.spire.presentation.packages.sprxpr.spr_u201C_;
                        if (!(((java.lang.Object)(recoveredValue59)) != ((java.lang.Object)(recoveredValue60)))) {
                           java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprivq)(recoveredValue27)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue61);
                        }
                        
                        break joinrecoveredValue57;
                     }
                     }
                     boolean recoveredValue63 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprmxq);
                     joinrecoveredValue64: {
               if ((recoveredValue63 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue64;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue66 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprxpr recoveredValue67 = com.spire.presentation.packages.sprxpr.spr_u2022_;
                        if (!(((java.lang.Object)(recoveredValue66)) != ((java.lang.Object)(recoveredValue67)))) {
                           java.lang.String recoveredValue68 = ((com.spire.presentation.packages.sprivq)(recoveredValue27)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue68);
                        }
                        
                        break joinrecoveredValue64;
                     }
                     }
                     boolean recoveredValue70 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.spriyq);
                     joinrecoveredValue71: {
               if ((recoveredValue70 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue71;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue73 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprxpr recoveredValue74 = com.spire.presentation.packages.sprxpr.spr_u00A9_;
                        if (!(((java.lang.Object)(recoveredValue73)) != ((java.lang.Object)(recoveredValue74)))) {
                           java.lang.String recoveredValue75 = ((com.spire.presentation.packages.sprivq)(recoveredValue27)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue75);
                        }
                        
                        break joinrecoveredValue71;
                     }
                     }
                     boolean recoveredValue77 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprsxq);
                     joinrecoveredValue78: {
               if ((recoveredValue77 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue78;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue80 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprxpr recoveredValue81 = com.spire.presentation.packages.sprxpr.spr_u00B6_;
                        if (!(((java.lang.Object)(recoveredValue80)) != ((java.lang.Object)(recoveredValue81)))) {
                           java.lang.String recoveredValue82 = ((com.spire.presentation.packages.sprivq)(recoveredValue27)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue82);
                        }
                        
                        break joinrecoveredValue78;
                     }
                     }
                     boolean recoveredValue84 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprbzq);
                     if ((recoveredValue84 ? 1 : 0) == 0) {
                        continue looprecoveredValue22;
                     } else {
                        com.spire.presentation.packages.sprxpr recoveredValue85 = ((com.spire.presentation.packages.sprlgr)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprxpr recoveredValue86 = com.spire.presentation.packages.sprxpr.spr_u201D_;
                        if (((java.lang.Object)(recoveredValue85)) != ((java.lang.Object)(recoveredValue86))) {
                           continue looprecoveredValue22;
                        } else {
                           java.lang.String recoveredValue87 = ((com.spire.presentation.packages.sprivq)(recoveredValue27)).spr_uFE34__u253B_();
                           return (java.lang.String)(recoveredValue87);
                        }
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprpjr recoveredValue88 = ((com.spire.presentation.packages.sprbgr)(recoveredValue6)).spr_u2031_;
               if (!(recoveredValue88 != null)) {
                  return (java.lang.String)(null);
               }
               com.spire.presentation.packages.sprpjr recoveredValue89 = ((com.spire.presentation.packages.sprbgr)(recoveredValue6)).spr_u2031_;
               com.spire.presentation.packages.sprbgr recoveredValue90 = ((com.spire.presentation.packages.sprpjr)(recoveredValue89)).spr_u2031_;
               com.spire.presentation.packages.sprbgr recoveredValue91 = recoveredValue90;
               com.spire.presentation.packages.sprbgr recoveredValue92 = (com.spire.presentation.packages.sprbgr)(recoveredValue91);
               com.spire.presentation.packages.sprbgr recoveredValue93 = (com.spire.presentation.packages.sprbgr)(recoveredValue90);
               recoveredValue6 = recoveredValue92;
               recoveredValue7 = recoveredValue93;
               continue looprecoveredValue8;
            }
         }
      }
      }
      return (java.lang.String)(null);
   }
}
