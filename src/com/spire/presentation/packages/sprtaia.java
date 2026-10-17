package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprtaia {
   private sprfsha spr_u00B6_;
   private sprvaia spr_u201C_ = new sprvaia();
   private sprzyca spr_u2018_;
   private sprewca spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private sprbtha spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000H\u0006I\u0001C\u0001k\u0000U\u0016G\u0002C"));
      }

      try {
         this.spr_u2020_ = new sprewca(abyte);
         spralq spralq = new spralq();
         this.spr_u2031_ = this.spr_u2020_.spr_u2508__u21A0_/* $VF was: spr┈↠ */() == null;
         sprtaia sprtaia;
         if (this.spr_u2031_) {
            sprtaia = this;
            spravha spravha = new spravha(this.spr_u2020_.spr_u2583__u21A0_/* $VF was: spr▃↠ */().spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
            byte[] abyte1 = new byte[0];
            boolean flag = true;
            this.spr_u201D_ = new sprbtha(spravha, abyte1);
         } else {
            this.spr_u201D_ = new sprbtha(
               new spravha(this.spr_u2020_.spr_u3027__u2159_/* $VF was: spr〧⅙ */().spr_u2539__u2018_/* $VF was: spr┹‘ */()),
               (byte[])this.spr_u2020_.spr_u2508__u21A0_/* $VF was: spr┈↠ */().spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()
            );
            sprtaia = this;
         }

         sprtaia.spr_u203C_ = this.spr_u2020_.spr_u201D_/* $VF was: spr” */();
         sprww sprww = this.spr_u2020_.spr_u2247__u215A_/* $VF was: spr≇⅚ */("Collection").spr_u2521__u2026_/* $VF was: spr┡… */(null);
         sprvaia sprvaia = new sprvaia();
         Iterator iterator;
         Iterator iterator2 = iterator = sprww.iterator();

         while (iterator2.hasNext()) {
            sprfxca sprfxca = (sprfxca)iterator.next();
            spritha sprithax = new spritha(sprfxca.spr_u2018_/* $VF was: spr‘ */());
            iterator2 = iterator;
            spralq.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprithax, new spraxda(sprfxca.spr_u2018_/* $VF was: spr‘ */()));
            sprvaia.spr_u222C__u222D__uFEFF__u2014_/* $VF was: spr∬∭﻿— */(sprithax);
         }

         this.spr_u201C_ = sprvaia;
         this.spr_u00B6_ = new sprfsha();
         spritha spritha = sprvaia.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
         Iterator iterator1 = this.spr_u2020_.spr_u25A8__u21A1_/* $VF was: spr▨↡ */().spr_u2591__u21A0_/* $VF was: spr░↠ */().iterator();

         while (iterator1.hasNext()) {
            sprjuca sprjuca;
            sprgzha sprgzha = sprmzca.spr_u21C6__u215B_/* $VF was: spr⇆⅛ */((sprjuca = (sprjuca)iterator1.next()).spr_u257A__u215A_/* $VF was: spr╺⅚ */());
            if ((spritha = this.spr_u250E__u222E__uFEFF__u2014_/* $VF was: spr┎∮﻿— */(spralq, sprvaia, sprgzha, spritha)) == null) {
               throw new sprlcia(sprjzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u000eK\u001fP\rP\bX\u001f\\KN\nJKW\u0004MK_\u0004L\u0005]"));
            }

            sprfsha sprfsha = new sprfsha();
            spryzha spryzha = new spryzha(
               sprgzha,
               spritha,
               new spravha(sprjuca.spr_u232C__u215A_/* $VF was: spr⌬⅚ */().spr_u2555__u2013_/* $VF was: spr╕– */().spr_u2517__u21C6_/* $VF was: spr┗⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */()),
               sprfsha,
               sprmzca.spr_u2530__u215A_/* $VF was: spr┰⅚ */(sprjuca.spr_u00B6__u2021_/* $VF was: spr¶‡ */()),
               sprmzca.spr_u2530__u215A_/* $VF was: spr┰⅚ */(sprjuca.spr_u2532__u201D_/* $VF was: spr┲” */()),
               sprjuca.spr_u201D_/* $VF was: spr” */(),
               sprjuca
            );
            this.spr_u00B6_.spr_u252F__u222E__uFEFF__u2014_/* $VF was: spr┯∮﻿— */(spryzha);
         }
      } catch (Exception exception) {
         throw new sprlcia(exception.getMessage());
      }
   }

   public sprtaia(int i, sprbtha sprbtha, boolean j) {
      this(sprbtha, (boolean)j);
      this.spr_u2026_ = i;
   }

   public sprfsha spr_u25A8__u21A1_/* $VF was: spr▨↡ */() {
      return this.spr_u00B6_;
   }

   public void spr_u252A__u222E__uFEFF__u2014_/* $VF was: spr┪∮﻿— */(boolean i) {
      this.spr_u2530__u222E__uFEFF__u2014_/* $VF was: spr┰∮﻿— */(null, (boolean)i);
   }

   public void spr_u2508__u222D__uFEFF__u2014_(com.spire.presentation.packages.sprvrha arg0) {
      com.spire.presentation.packages.sprbtha recoveredValue0 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u201D_;
      if (!(recoveredValue0 != null)) {
         com.spire.presentation.packages.sprlcia recoveredValue4 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(("\bV\u0005M\u000eW\u001f\u0019\u0002JK\\\u0006I\u001f@"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.spritha recoveredValue5 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2023__uFEFF__u2014_();
      if (!(recoveredValue5 != null)) {
         com.spire.presentation.packages.sprlcia recoveredValue9 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("e\u0000T\u0011O\u0003O\u0006G\u0011CE\u001bX\u0006\u000bS\tJ"))))));
         throw recoveredValue9;
      }
      try {
         com.spire.presentation.packages.sprewca recoveredValue10 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
         joinrecoveredValue11: {
   if (recoveredValue10 == null) {
            
            break joinrecoveredValue11;
         } else {
            com.spire.presentation.packages.sprzyca recoveredValue14 = new com.spire.presentation.packages.sprzyca();
            ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_ = recoveredValue14;
            com.spire.presentation.packages.sprzyca recoveredValue15 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
            com.spire.presentation.packages.sprewca recoveredValue16 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
            com.spire.presentation.packages.sprauca recoveredValue17 = ((com.spire.presentation.packages.sprewca)(recoveredValue16)).spr_u25A8__u21A1_();
            ((com.spire.presentation.packages.sprzyca)(recoveredValue15)).spr_u21A0__u215B_((com.spire.presentation.packages.sprauca)(recoveredValue17));
            com.spire.presentation.packages.sprzyca recoveredValue18 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
            com.spire.presentation.packages.sprewca recoveredValue19 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
            java.lang.String recoveredValue20 = "Collection";
            com.spire.presentation.packages.sprpba recoveredValue21 = ((com.spire.presentation.packages.sprewca)(recoveredValue19)).spr_u2247__u215A_((java.lang.String)(recoveredValue20));
            ((com.spire.presentation.packages.sprzyca)(recoveredValue18)).spr_u2339__u215A_((com.spire.presentation.packages.sprpba)(recoveredValue21));
            
            break joinrecoveredValue11;
         }
         }
         com.spire.presentation.packages.spritha recoveredValue23 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2023__uFEFF__u2014_();
         com.spire.presentation.packages.spritha recoveredValue24 = recoveredValue23;
         com.spire.presentation.packages.sprfxca recoveredValue25 = com.spire.presentation.packages.sprmzca.spr_u2026__u215B_((com.spire.presentation.packages.sprezha)(recoveredValue23));
         com.spire.presentation.packages.sprfxca recoveredValue26 = recoveredValue25;
         com.spire.presentation.packages.sprcxda recoveredValue27 = ((com.spire.presentation.packages.spritha)(recoveredValue23)).spr_u25D1__u2042_();
         com.spire.presentation.packages.sprwnd recoveredValue28 = com.spire.presentation.packages.sprmzca.spr_u215A__u215A_((com.spire.presentation.packages.sprcxda)(recoveredValue27));
         com.spire.presentation.packages.sprhgb recoveredValue29 = ((com.spire.presentation.packages.sprwnd)(recoveredValue28)).spr_u252B_();
         com.spire.presentation.packages.sprhgb recoveredValue30 = recoveredValue29;
         com.spire.presentation.packages.sprzyca recoveredValue31 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
         com.spire.presentation.packages.spravha recoveredValue32 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_();
         java.lang.String recoveredValue33 = ((com.spire.presentation.packages.spravha)(recoveredValue32)).spr_u2540_();
         com.spire.presentation.packages.sprlhia recoveredValue34 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_();
         com.spire.presentation.packages.sprvte recoveredValue35 = com.spire.presentation.packages.sprmzca.spr_u2447__u215B_((com.spire.presentation.packages.sprlhia)(recoveredValue34));
         com.spire.presentation.packages.sprlhia recoveredValue36 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_();
         com.spire.presentation.packages.sprvte recoveredValue37 = com.spire.presentation.packages.sprmzca.spr_u2447__u215B_((com.spire.presentation.packages.sprlhia)(recoveredValue36));
         ((com.spire.presentation.packages.sprzyca)(recoveredValue31)).spr_u215C__u2159_((com.spire.presentation.packages.sprhgb)(recoveredValue30), (com.spire.presentation.packages.sprfxca)(recoveredValue26), (java.lang.String)(recoveredValue33), (com.spire.presentation.packages.sprvte)(recoveredValue35), (com.spire.presentation.packages.sprvte)(recoveredValue37));
         com.spire.presentation.packages.sprvaia recoveredValue38 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u233B__u2021_();
         boolean recoveredValue39 = ((com.spire.presentation.packages.sprvaia)(recoveredValue38)).spr_u257F__u222C__uFEFF__u2014_((com.spire.presentation.packages.spritha)(recoveredValue24));
         joinrecoveredValue40: {
   if ((recoveredValue39 ? 1 : 0) != 0) {
            
            break joinrecoveredValue40;
         } else {
            com.spire.presentation.packages.sprvaia recoveredValue42 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u233B__u2021_();
            int recoveredValue43 = ((com.spire.presentation.packages.sprvaia)(recoveredValue42)).spr_u222C__u222D__uFEFF__u2014_((com.spire.presentation.packages.spritha)(recoveredValue24));
            
            break joinrecoveredValue40;
         }
         }
         com.spire.presentation.packages.sprwvn recoveredValue46 = new com.spire.presentation.packages.sprwvn();
         com.spire.presentation.packages.sprwvn recoveredValue47 = recoveredValue46;
         int recoveredValue48 = ((com.spire.presentation.packages.sprvz)(recoveredValue47)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue26));
         com.spire.presentation.packages.sprvaia recoveredValue49 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u233B__u2021_();
         if (recoveredValue49 == null) {
            com.spire.presentation.packages.sprewca recoveredValue50 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
            if (recoveredValue50 == null) {
               java.lang.String recoveredValue51 = "(\\\u0019M\u0002_\u0002Z\nM\u000e\u0016(V\u0007U\u000eZ\u001fP\u0004W";
               java.lang.String recoveredValue52 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue51));
               com.spire.presentation.packages.sprxuca recoveredValue54 = new com.spire.presentation.packages.sprxuca((com.spire.presentation.packages.sprww)(recoveredValue47));
               com.spire.presentation.packages.sprpba recoveredValue55 = com.spire.presentation.packages.sprwada.spr_u215D__u2158_((java.lang.String)(recoveredValue52), (com.spire.presentation.packages.spruka)(recoveredValue54));
               com.spire.presentation.packages.sprpba recoveredValue56 = recoveredValue55;
               com.spire.presentation.packages.sprzyca recoveredValue57 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprzyca)(recoveredValue57)).spr_u2339__u215A_((com.spire.presentation.packages.sprpba)(recoveredValue56));
               com.spire.presentation.packages.sprzyca recoveredValue58 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
               com.spire.presentation.packages.sprdyca recoveredValue62 = new com.spire.presentation.packages.sprdyca((byte[])((((com.spire.presentation.packages.sprbtha)((((com.spire.presentation.packages.sprtaia)(this)).spr_u201D_))).spr_uFE34__uFEFF__u2014_())));
               boolean recoveredValue63 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2031_;
               int recoveredValue67;
               joinrecoveredValue64: {
         if ((recoveredValue63 ? 1 : 0) != 0) {
                  recoveredValue67 = (int)(0);
                  break joinrecoveredValue64;
               } else {
                  recoveredValue67 = (int)(1);
                  break joinrecoveredValue64;
               }
               }
               com.spire.presentation.packages.sprewca recoveredValue68 = ((com.spire.presentation.packages.sprzyca)(recoveredValue58)).spr_u2528__u215A_((com.spire.presentation.packages.sprhda)(recoveredValue62), (boolean)(((recoveredValue67 & 1) != 0)));
               ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_ = recoveredValue68;
               java.lang.Object recoveredValue69 = null;
               com.spire.presentation.packages.spritha recoveredValue70 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2023__uFEFF__u2014_();
               com.spire.presentation.packages.spritha recoveredValue71 = recoveredValue70;
               java.lang.Object recoveredValue72 = null;
               com.spire.presentation.packages.sprewca recoveredValue73 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
               com.spire.presentation.packages.sprauca recoveredValue74 = ((com.spire.presentation.packages.sprewca)(recoveredValue73)).spr_u25A8__u21A1_();
               com.spire.presentation.packages.sprww recoveredValue75 = ((com.spire.presentation.packages.sprauca)(recoveredValue74)).spr_u2591__u21A0_();
               java.util.Iterator recoveredValue76 = ((com.spire.presentation.packages.sprww)(recoveredValue75)).iterator();
               java.util.Iterator recoveredValue77 = recoveredValue76;
               com.spire.presentation.packages.sprgzha recoveredValue78 = (com.spire.presentation.packages.sprgzha)((com.spire.presentation.packages.sprgzha)(recoveredValue69));
               java.lang.Object recoveredValue79 = (java.lang.Object)((java.lang.Object)(recoveredValue72));
               looprecoveredValue80: while (true) {
                  boolean recoveredValue81 = ((java.util.Iterator)(recoveredValue77)).hasNext();
                  if ((recoveredValue81 ? 1 : 0) == 0) {
                     if (!(recoveredValue79 != null)) {
                        com.spire.presentation.packages.sprlcia recoveredValue85 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                        throw recoveredValue85;
                     }
                     com.spire.presentation.packages.spryzha recoveredValue93 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue78), (com.spire.presentation.packages.spritha)(recoveredValue71), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue79)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)((com.spire.presentation.packages.sprjuca)(recoveredValue79)));
                     com.spire.presentation.packages.spryzha recoveredValue94 = recoveredValue93;
                     com.spire.presentation.packages.sprfsha recoveredValue95 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                     ((com.spire.presentation.packages.sprfsha)(recoveredValue95)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue94));
                     return;
                  } else {
                     java.lang.Object recoveredValue96 = ((java.util.Iterator)(recoveredValue77)).next();
                     com.spire.presentation.packages.sprjuca recoveredValue97 = (com.spire.presentation.packages.sprjuca)((java.lang.Object)(recoveredValue96));
                     com.spire.presentation.packages.sprjuca recoveredValue98 = recoveredValue97;
                     com.spire.presentation.packages.sprhuca recoveredValue99 = ((com.spire.presentation.packages.sprjuca)(recoveredValue97)).spr_u257A__u215A_();
                     com.spire.presentation.packages.sprhuca recoveredValue100 = recoveredValue99;
                     com.spire.presentation.packages.spruib recoveredValue101 = ((com.spire.presentation.packages.sprhuca)(recoveredValue99)).spr_u2022_();
                     joinrecoveredValue102: {
               if (recoveredValue101 == null) {
                        
                        break joinrecoveredValue102;
                     } else {
                        java.lang.String recoveredValue104 = ((com.spire.presentation.packages.spritha)(recoveredValue71)).spr_u2022_();
                        if (recoveredValue104 == null) {
                           
                           break joinrecoveredValue102;
                        } else {
                           com.spire.presentation.packages.spruib recoveredValue106 = ((com.spire.presentation.packages.sprhuca)(recoveredValue100)).spr_u2022_();
                           com.spire.presentation.packages.spruhe recoveredValue107 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue106));
                           com.spire.presentation.packages.spraxda recoveredValue108 = ((com.spire.presentation.packages.spritha)(recoveredValue71)).spr_u2328__u233E_();
                           com.spire.presentation.packages.sprosda recoveredValue109 = ((com.spire.presentation.packages.spraxda)(recoveredValue108)).spr_u2121__u21AE_();
                           byte[] recoveredValue110 = ((com.spire.presentation.packages.sprosda)(recoveredValue109)).spr_u00A7__u00AC_();
                           com.spire.presentation.packages.spruhe recoveredValue111 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue110));
                           boolean recoveredValue112 = ((com.spire.presentation.packages.spruhe)(recoveredValue107)).equals((java.lang.Object)(recoveredValue111));
                           if ((recoveredValue112 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue102;
                           } else {
                              java.math.BigInteger recoveredValue114 = ((com.spire.presentation.packages.sprhuca)(recoveredValue100)).spr_u00AC_();
                              if (recoveredValue114 == null) {
                                 
                                 break joinrecoveredValue102;
                              } else {
                                 java.lang.String recoveredValue116 = ((com.spire.presentation.packages.spritha)(recoveredValue71)).spr_u258C__u222C__uFEFF__u2014_();
                                 if (recoveredValue116 == null) {
                                    
                                    break joinrecoveredValue102;
                                 } else {
                                    java.math.BigInteger recoveredValue118 = ((com.spire.presentation.packages.sprhuca)(recoveredValue100)).spr_u00AC_();
                                    byte[] recoveredValue119 = ((java.math.BigInteger)(recoveredValue118)).toByteArray();
                                    java.lang.String recoveredValue120 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue119));
                                    java.lang.String recoveredValue121 = ((java.lang.String)(recoveredValue120)).toUpperCase();
                                    java.lang.String recoveredValue122 = ((com.spire.presentation.packages.spritha)(recoveredValue71)).spr_u258C__u222C__uFEFF__u2014_();
                                    java.lang.String recoveredValue123 = ((java.lang.String)(recoveredValue122)).toUpperCase();
                                    boolean recoveredValue124 = ((java.lang.String)(recoveredValue121)).equals((java.lang.Object)(recoveredValue123));
                                    if ((recoveredValue124 ? 1 : 0) == 0) {
                                       
                                       break joinrecoveredValue102;
                                    } else {
                                       com.spire.presentation.packages.sprjuca recoveredValue126 = recoveredValue98;
                                       com.spire.presentation.packages.spraaia recoveredValue130 = new com.spire.presentation.packages.spraaia((java.lang.String)((((com.spire.presentation.packages.spritha)(recoveredValue71)).spr_u2022_())), (java.lang.String)((((com.spire.presentation.packages.spritha)(recoveredValue71)).spr_u258C__u222C__uFEFF__u2014_())));
                                       com.spire.presentation.packages.spraaia recoveredValue131 = recoveredValue130;
                                       com.spire.presentation.packages.sprgzha recoveredValue133 = new com.spire.presentation.packages.sprgzha((int)(1), (java.lang.Object)(recoveredValue131));
                                       com.spire.presentation.packages.sprgzha recoveredValue134 = recoveredValue133;
                                       if (!(recoveredValue126 != null)) {
                                          com.spire.presentation.packages.sprlcia recoveredValue138 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                                          throw recoveredValue138;
                                       }
                                       com.spire.presentation.packages.spryzha recoveredValue146 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue134), (com.spire.presentation.packages.spritha)(recoveredValue71), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue126)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)(recoveredValue126));
                                       com.spire.presentation.packages.spryzha recoveredValue147 = recoveredValue146;
                                       com.spire.presentation.packages.sprfsha recoveredValue148 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                                       ((com.spire.presentation.packages.sprfsha)(recoveredValue148)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue147));
                                       return;
                                    }
                                 }
                              }
                           }
                        }
                     }
                     }
                     java.math.BigInteger recoveredValue149 = ((com.spire.presentation.packages.sprhuca)(recoveredValue100)).spr_u00AC_();
                     if (recoveredValue149 == null) {
                        com.spire.presentation.packages.sprgzha recoveredValue150 = (com.spire.presentation.packages.sprgzha)(recoveredValue78);
                        java.lang.Object recoveredValue151 = (java.lang.Object)((java.lang.Object)(recoveredValue79));
                        recoveredValue78 = recoveredValue150;
                        recoveredValue79 = recoveredValue151;
                        continue looprecoveredValue80;
                     } else {
                        com.spire.presentation.packages.spraxda recoveredValue152 = ((com.spire.presentation.packages.spritha)(recoveredValue71)).spr_u2328__u233E_();
                        byte[] recoveredValue153 = com.spire.presentation.packages.sprtaia.spr_u250C__u222E__uFEFF__u2014_((com.spire.presentation.packages.spraxda)(recoveredValue152));
                        byte[] recoveredValue154 = recoveredValue153;
                        com.spire.presentation.packages.sprgzha recoveredValue158 = new com.spire.presentation.packages.sprgzha((int)(2), (java.lang.Object)((((java.lang.String)((com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue154))))).toUpperCase())));
                        com.spire.presentation.packages.sprgzha recoveredValue159 = recoveredValue158;
                        java.math.BigInteger recoveredValue160 = ((com.spire.presentation.packages.sprhuca)(recoveredValue100)).spr_u00AC_();
                        byte[] recoveredValue161 = ((java.math.BigInteger)(recoveredValue160)).toByteArray();
                        java.lang.String recoveredValue162 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue161));
                        java.lang.String recoveredValue163 = ((java.lang.String)(recoveredValue162)).toUpperCase();
                        java.lang.String recoveredValue164 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue154));
                        java.lang.String recoveredValue165 = ((java.lang.String)(recoveredValue164)).toUpperCase();
                        boolean recoveredValue166 = ((java.lang.String)(recoveredValue163)).equals((java.lang.Object)(recoveredValue165));
                        if ((recoveredValue166 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprgzha recoveredValue167 = (com.spire.presentation.packages.sprgzha)(recoveredValue159);
                           java.lang.Object recoveredValue168 = (java.lang.Object)((java.lang.Object)(recoveredValue79));
                           recoveredValue78 = recoveredValue167;
                           recoveredValue79 = recoveredValue168;
                           continue looprecoveredValue80;
                        } else {
                           com.spire.presentation.packages.sprjuca recoveredValue169 = recoveredValue98;
                           com.spire.presentation.packages.sprgzha recoveredValue173 = new com.spire.presentation.packages.sprgzha((int)(2), (java.lang.Object)((((java.lang.String)((com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue154))))).toUpperCase())));
                           com.spire.presentation.packages.sprgzha recoveredValue174 = recoveredValue173;
                           if (!(recoveredValue169 != null)) {
                              com.spire.presentation.packages.sprlcia recoveredValue178 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                              throw recoveredValue178;
                           }
                           com.spire.presentation.packages.spryzha recoveredValue186 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue174), (com.spire.presentation.packages.spritha)(recoveredValue71), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue169)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)(recoveredValue169));
                           com.spire.presentation.packages.spryzha recoveredValue187 = recoveredValue186;
                           com.spire.presentation.packages.sprfsha recoveredValue188 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                           ((com.spire.presentation.packages.sprfsha)(recoveredValue188)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue187));
                           return;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprewca recoveredValue189 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
               java.lang.String recoveredValue190 = "Collection";
               com.spire.presentation.packages.sprpba recoveredValue191 = ((com.spire.presentation.packages.sprewca)(recoveredValue189)).spr_u2247__u215A_((java.lang.String)(recoveredValue190));
               com.spire.presentation.packages.sprww recoveredValue192 = ((com.spire.presentation.packages.sprpba)(recoveredValue191)).spr_u2521__u2026_((com.spire.presentation.packages.sprqca)(null));
               com.spire.presentation.packages.sprww recoveredValue193 = recoveredValue192;
               java.util.Iterator recoveredValue194 = ((java.lang.Iterable)(recoveredValue192)).iterator();
               java.util.Iterator recoveredValue195 = recoveredValue194;
               loopExitrecoveredValue196: {
         looprecoveredValue197: while (true) {
                  boolean recoveredValue198 = ((java.util.Iterator)(recoveredValue195)).hasNext();
                  if ((recoveredValue198 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue196;
                  } else {
                     java.lang.Object recoveredValue200 = ((java.util.Iterator)(recoveredValue195)).next();
                     com.spire.presentation.packages.sprfxca recoveredValue201 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue200));
                     com.spire.presentation.packages.sprfxca recoveredValue202 = recoveredValue201;
                     boolean recoveredValue203 = ((com.spire.presentation.packages.sprvz)(recoveredValue47)).contains((java.lang.Object)(recoveredValue202));
                     if ((recoveredValue203 ? 1 : 0) == 0) {
                        continue looprecoveredValue197;
                     } else {
                        ((com.spire.presentation.packages.sprvz)(recoveredValue47)).spr_u2527__u00AC_((java.lang.Object)(recoveredValue202));
                        continue looprecoveredValue197;
                     }
                  }
               }
               }
               java.lang.String recoveredValue204 = "(\\\u0019M\u0002_\u0002Z\nM\u000e\u0016(V\u0007U\u000eZ\u001fP\u0004W";
               java.lang.String recoveredValue205 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue204));
               com.spire.presentation.packages.sprxuca recoveredValue207 = new com.spire.presentation.packages.sprxuca((com.spire.presentation.packages.sprww)(recoveredValue47));
               com.spire.presentation.packages.sprpba recoveredValue208 = com.spire.presentation.packages.sprwada.spr_u215D__u2158_((java.lang.String)(recoveredValue205), (com.spire.presentation.packages.spruka)(recoveredValue207));
               com.spire.presentation.packages.sprpba recoveredValue209 = recoveredValue208;
               com.spire.presentation.packages.sprzyca recoveredValue210 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprzyca)(recoveredValue210)).spr_u2339__u215A_((com.spire.presentation.packages.sprpba)(recoveredValue209));
               com.spire.presentation.packages.sprzyca recoveredValue211 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
               com.spire.presentation.packages.sprdyca recoveredValue215 = new com.spire.presentation.packages.sprdyca((byte[])((((com.spire.presentation.packages.sprbtha)((((com.spire.presentation.packages.sprtaia)(this)).spr_u201D_))).spr_uFE34__uFEFF__u2014_())));
               boolean recoveredValue216 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2031_;
               int recoveredValue220;
               joinrecoveredValue217: {
         if ((recoveredValue216 ? 1 : 0) != 0) {
                  recoveredValue220 = (int)(0);
                  break joinrecoveredValue217;
               } else {
                  recoveredValue220 = (int)(1);
                  break joinrecoveredValue217;
               }
               }
               com.spire.presentation.packages.sprewca recoveredValue221 = ((com.spire.presentation.packages.sprzyca)(recoveredValue211)).spr_u2528__u215A_((com.spire.presentation.packages.sprhda)(recoveredValue215), (boolean)(((recoveredValue220 & 1) != 0)));
               ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_ = recoveredValue221;
               java.lang.Object recoveredValue222 = null;
               com.spire.presentation.packages.spritha recoveredValue223 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2023__uFEFF__u2014_();
               com.spire.presentation.packages.spritha recoveredValue224 = recoveredValue223;
               java.lang.Object recoveredValue225 = null;
               com.spire.presentation.packages.sprewca recoveredValue226 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
               com.spire.presentation.packages.sprauca recoveredValue227 = ((com.spire.presentation.packages.sprewca)(recoveredValue226)).spr_u25A8__u21A1_();
               com.spire.presentation.packages.sprww recoveredValue228 = ((com.spire.presentation.packages.sprauca)(recoveredValue227)).spr_u2591__u21A0_();
               java.util.Iterator recoveredValue229 = ((com.spire.presentation.packages.sprww)(recoveredValue228)).iterator();
               java.util.Iterator recoveredValue230 = recoveredValue229;
               com.spire.presentation.packages.sprgzha recoveredValue231 = (com.spire.presentation.packages.sprgzha)((com.spire.presentation.packages.sprgzha)(recoveredValue222));
               java.lang.Object recoveredValue232 = (java.lang.Object)((java.lang.Object)(recoveredValue225));
               looprecoveredValue233: while (true) {
                  boolean recoveredValue234 = ((java.util.Iterator)(recoveredValue230)).hasNext();
                  if ((recoveredValue234 ? 1 : 0) == 0) {
                     if (!(recoveredValue232 != null)) {
                        com.spire.presentation.packages.sprlcia recoveredValue238 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                        throw recoveredValue238;
                     }
                     com.spire.presentation.packages.spryzha recoveredValue246 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue231), (com.spire.presentation.packages.spritha)(recoveredValue224), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue232)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)((com.spire.presentation.packages.sprjuca)(recoveredValue232)));
                     com.spire.presentation.packages.spryzha recoveredValue247 = recoveredValue246;
                     com.spire.presentation.packages.sprfsha recoveredValue248 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                     ((com.spire.presentation.packages.sprfsha)(recoveredValue248)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue247));
                     return;
                  } else {
                     java.lang.Object recoveredValue249 = ((java.util.Iterator)(recoveredValue230)).next();
                     com.spire.presentation.packages.sprjuca recoveredValue250 = (com.spire.presentation.packages.sprjuca)((java.lang.Object)(recoveredValue249));
                     com.spire.presentation.packages.sprjuca recoveredValue251 = recoveredValue250;
                     com.spire.presentation.packages.sprhuca recoveredValue252 = ((com.spire.presentation.packages.sprjuca)(recoveredValue250)).spr_u257A__u215A_();
                     com.spire.presentation.packages.sprhuca recoveredValue253 = recoveredValue252;
                     com.spire.presentation.packages.spruib recoveredValue254 = ((com.spire.presentation.packages.sprhuca)(recoveredValue252)).spr_u2022_();
                     joinrecoveredValue255: {
               if (recoveredValue254 == null) {
                        
                        break joinrecoveredValue255;
                     } else {
                        java.lang.String recoveredValue257 = ((com.spire.presentation.packages.spritha)(recoveredValue224)).spr_u2022_();
                        if (recoveredValue257 == null) {
                           
                           break joinrecoveredValue255;
                        } else {
                           com.spire.presentation.packages.spruib recoveredValue259 = ((com.spire.presentation.packages.sprhuca)(recoveredValue253)).spr_u2022_();
                           com.spire.presentation.packages.spruhe recoveredValue260 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue259));
                           com.spire.presentation.packages.spraxda recoveredValue261 = ((com.spire.presentation.packages.spritha)(recoveredValue224)).spr_u2328__u233E_();
                           com.spire.presentation.packages.sprosda recoveredValue262 = ((com.spire.presentation.packages.spraxda)(recoveredValue261)).spr_u2121__u21AE_();
                           byte[] recoveredValue263 = ((com.spire.presentation.packages.sprosda)(recoveredValue262)).spr_u00A7__u00AC_();
                           com.spire.presentation.packages.spruhe recoveredValue264 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue263));
                           boolean recoveredValue265 = ((com.spire.presentation.packages.spruhe)(recoveredValue260)).equals((java.lang.Object)(recoveredValue264));
                           if ((recoveredValue265 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue255;
                           } else {
                              java.math.BigInteger recoveredValue267 = ((com.spire.presentation.packages.sprhuca)(recoveredValue253)).spr_u00AC_();
                              if (recoveredValue267 == null) {
                                 
                                 break joinrecoveredValue255;
                              } else {
                                 java.lang.String recoveredValue269 = ((com.spire.presentation.packages.spritha)(recoveredValue224)).spr_u258C__u222C__uFEFF__u2014_();
                                 if (recoveredValue269 == null) {
                                    
                                    break joinrecoveredValue255;
                                 } else {
                                    java.math.BigInteger recoveredValue271 = ((com.spire.presentation.packages.sprhuca)(recoveredValue253)).spr_u00AC_();
                                    byte[] recoveredValue272 = ((java.math.BigInteger)(recoveredValue271)).toByteArray();
                                    java.lang.String recoveredValue273 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue272));
                                    java.lang.String recoveredValue274 = ((java.lang.String)(recoveredValue273)).toUpperCase();
                                    java.lang.String recoveredValue275 = ((com.spire.presentation.packages.spritha)(recoveredValue224)).spr_u258C__u222C__uFEFF__u2014_();
                                    java.lang.String recoveredValue276 = ((java.lang.String)(recoveredValue275)).toUpperCase();
                                    boolean recoveredValue277 = ((java.lang.String)(recoveredValue274)).equals((java.lang.Object)(recoveredValue276));
                                    if ((recoveredValue277 ? 1 : 0) == 0) {
                                       
                                       break joinrecoveredValue255;
                                    } else {
                                       com.spire.presentation.packages.sprjuca recoveredValue279 = recoveredValue251;
                                       com.spire.presentation.packages.spraaia recoveredValue283 = new com.spire.presentation.packages.spraaia((java.lang.String)((((com.spire.presentation.packages.spritha)(recoveredValue224)).spr_u2022_())), (java.lang.String)((((com.spire.presentation.packages.spritha)(recoveredValue224)).spr_u258C__u222C__uFEFF__u2014_())));
                                       com.spire.presentation.packages.spraaia recoveredValue284 = recoveredValue283;
                                       com.spire.presentation.packages.sprgzha recoveredValue286 = new com.spire.presentation.packages.sprgzha((int)(1), (java.lang.Object)(recoveredValue284));
                                       com.spire.presentation.packages.sprgzha recoveredValue287 = recoveredValue286;
                                       if (!(recoveredValue279 != null)) {
                                          com.spire.presentation.packages.sprlcia recoveredValue291 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                                          throw recoveredValue291;
                                       }
                                       com.spire.presentation.packages.spryzha recoveredValue299 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue287), (com.spire.presentation.packages.spritha)(recoveredValue224), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue279)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)(recoveredValue279));
                                       com.spire.presentation.packages.spryzha recoveredValue300 = recoveredValue299;
                                       com.spire.presentation.packages.sprfsha recoveredValue301 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                                       ((com.spire.presentation.packages.sprfsha)(recoveredValue301)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue300));
                                       return;
                                    }
                                 }
                              }
                           }
                        }
                     }
                     }
                     java.math.BigInteger recoveredValue302 = ((com.spire.presentation.packages.sprhuca)(recoveredValue253)).spr_u00AC_();
                     if (recoveredValue302 == null) {
                        com.spire.presentation.packages.sprgzha recoveredValue303 = (com.spire.presentation.packages.sprgzha)(recoveredValue231);
                        java.lang.Object recoveredValue304 = (java.lang.Object)((java.lang.Object)(recoveredValue232));
                        recoveredValue231 = recoveredValue303;
                        recoveredValue232 = recoveredValue304;
                        continue looprecoveredValue233;
                     } else {
                        com.spire.presentation.packages.spraxda recoveredValue305 = ((com.spire.presentation.packages.spritha)(recoveredValue224)).spr_u2328__u233E_();
                        byte[] recoveredValue306 = com.spire.presentation.packages.sprtaia.spr_u250C__u222E__uFEFF__u2014_((com.spire.presentation.packages.spraxda)(recoveredValue305));
                        byte[] recoveredValue307 = recoveredValue306;
                        com.spire.presentation.packages.sprgzha recoveredValue311 = new com.spire.presentation.packages.sprgzha((int)(2), (java.lang.Object)((((java.lang.String)((com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue307))))).toUpperCase())));
                        com.spire.presentation.packages.sprgzha recoveredValue312 = recoveredValue311;
                        java.math.BigInteger recoveredValue313 = ((com.spire.presentation.packages.sprhuca)(recoveredValue253)).spr_u00AC_();
                        byte[] recoveredValue314 = ((java.math.BigInteger)(recoveredValue313)).toByteArray();
                        java.lang.String recoveredValue315 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue314));
                        java.lang.String recoveredValue316 = ((java.lang.String)(recoveredValue315)).toUpperCase();
                        java.lang.String recoveredValue317 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue307));
                        java.lang.String recoveredValue318 = ((java.lang.String)(recoveredValue317)).toUpperCase();
                        boolean recoveredValue319 = ((java.lang.String)(recoveredValue316)).equals((java.lang.Object)(recoveredValue318));
                        if ((recoveredValue319 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprgzha recoveredValue320 = (com.spire.presentation.packages.sprgzha)(recoveredValue312);
                           java.lang.Object recoveredValue321 = (java.lang.Object)((java.lang.Object)(recoveredValue232));
                           recoveredValue231 = recoveredValue320;
                           recoveredValue232 = recoveredValue321;
                           continue looprecoveredValue233;
                        } else {
                           com.spire.presentation.packages.sprjuca recoveredValue322 = recoveredValue251;
                           com.spire.presentation.packages.sprgzha recoveredValue326 = new com.spire.presentation.packages.sprgzha((int)(2), (java.lang.Object)((((java.lang.String)((com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue307))))).toUpperCase())));
                           com.spire.presentation.packages.sprgzha recoveredValue327 = recoveredValue326;
                           if (!(recoveredValue322 != null)) {
                              com.spire.presentation.packages.sprlcia recoveredValue331 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                              throw recoveredValue331;
                           }
                           com.spire.presentation.packages.spryzha recoveredValue339 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue327), (com.spire.presentation.packages.spritha)(recoveredValue224), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue322)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)(recoveredValue322));
                           com.spire.presentation.packages.spryzha recoveredValue340 = recoveredValue339;
                           com.spire.presentation.packages.sprfsha recoveredValue341 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                           ((com.spire.presentation.packages.sprfsha)(recoveredValue341)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue340));
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprvaia recoveredValue342 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u233B__u2021_();
            java.util.Iterator recoveredValue343 = ((java.lang.Iterable)(recoveredValue342)).iterator();
            java.util.Iterator recoveredValue344 = recoveredValue343;
            java.util.Iterator recoveredValue346 = (java.util.Iterator)(recoveredValue343);
            loopExitrecoveredValue345: {
      looprecoveredValue347: while (true) {
               boolean recoveredValue348 = ((java.util.Iterator)(recoveredValue346)).hasNext();
               if ((recoveredValue348 ? 1 : 0) == 0) {
                  
                  break loopExitrecoveredValue345;
               } else {
                  java.lang.Object recoveredValue350 = ((java.util.Iterator)(recoveredValue344)).next();
                  com.spire.presentation.packages.spritha recoveredValue351 = (com.spire.presentation.packages.spritha)((java.lang.Object)(recoveredValue350));
                  com.spire.presentation.packages.spritha recoveredValue352 = recoveredValue351;
                  com.spire.presentation.packages.sprfxca recoveredValue353 = com.spire.presentation.packages.sprmzca.spr_u2026__u215B_((com.spire.presentation.packages.sprezha)(recoveredValue352));
                  int recoveredValue354 = ((com.spire.presentation.packages.sprvz)(recoveredValue47)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue353));
                  java.util.Iterator recoveredValue355 = (java.util.Iterator)(recoveredValue344);
                  recoveredValue346 = recoveredValue355;
                  continue looprecoveredValue347;
               }
            }
            }
            com.spire.presentation.packages.sprewca recoveredValue356 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
            if (recoveredValue356 == null) {
               java.lang.String recoveredValue357 = "(\\\u0019M\u0002_\u0002Z\nM\u000e\u0016(V\u0007U\u000eZ\u001fP\u0004W";
               java.lang.String recoveredValue358 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue357));
               com.spire.presentation.packages.sprxuca recoveredValue360 = new com.spire.presentation.packages.sprxuca((com.spire.presentation.packages.sprww)(recoveredValue47));
               com.spire.presentation.packages.sprpba recoveredValue361 = com.spire.presentation.packages.sprwada.spr_u215D__u2158_((java.lang.String)(recoveredValue358), (com.spire.presentation.packages.spruka)(recoveredValue360));
               com.spire.presentation.packages.sprpba recoveredValue362 = recoveredValue361;
               com.spire.presentation.packages.sprzyca recoveredValue363 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprzyca)(recoveredValue363)).spr_u2339__u215A_((com.spire.presentation.packages.sprpba)(recoveredValue362));
               com.spire.presentation.packages.sprzyca recoveredValue364 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
               com.spire.presentation.packages.sprdyca recoveredValue368 = new com.spire.presentation.packages.sprdyca((byte[])((((com.spire.presentation.packages.sprbtha)((((com.spire.presentation.packages.sprtaia)(this)).spr_u201D_))).spr_uFE34__uFEFF__u2014_())));
               boolean recoveredValue369 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2031_;
               int recoveredValue373;
               joinrecoveredValue370: {
         if ((recoveredValue369 ? 1 : 0) != 0) {
                  recoveredValue373 = (int)(0);
                  break joinrecoveredValue370;
               } else {
                  recoveredValue373 = (int)(1);
                  break joinrecoveredValue370;
               }
               }
               com.spire.presentation.packages.sprewca recoveredValue374 = ((com.spire.presentation.packages.sprzyca)(recoveredValue364)).spr_u2528__u215A_((com.spire.presentation.packages.sprhda)(recoveredValue368), (boolean)(((recoveredValue373 & 1) != 0)));
               ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_ = recoveredValue374;
               java.lang.Object recoveredValue375 = null;
               com.spire.presentation.packages.spritha recoveredValue376 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2023__uFEFF__u2014_();
               com.spire.presentation.packages.spritha recoveredValue377 = recoveredValue376;
               java.lang.Object recoveredValue378 = null;
               com.spire.presentation.packages.sprewca recoveredValue379 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
               com.spire.presentation.packages.sprauca recoveredValue380 = ((com.spire.presentation.packages.sprewca)(recoveredValue379)).spr_u25A8__u21A1_();
               com.spire.presentation.packages.sprww recoveredValue381 = ((com.spire.presentation.packages.sprauca)(recoveredValue380)).spr_u2591__u21A0_();
               java.util.Iterator recoveredValue382 = ((com.spire.presentation.packages.sprww)(recoveredValue381)).iterator();
               java.util.Iterator recoveredValue383 = recoveredValue382;
               com.spire.presentation.packages.sprgzha recoveredValue384 = (com.spire.presentation.packages.sprgzha)((com.spire.presentation.packages.sprgzha)(recoveredValue375));
               java.lang.Object recoveredValue385 = (java.lang.Object)((java.lang.Object)(recoveredValue378));
               looprecoveredValue386: while (true) {
                  boolean recoveredValue387 = ((java.util.Iterator)(recoveredValue383)).hasNext();
                  if ((recoveredValue387 ? 1 : 0) == 0) {
                     if (!(recoveredValue385 != null)) {
                        com.spire.presentation.packages.sprlcia recoveredValue391 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                        throw recoveredValue391;
                     }
                     com.spire.presentation.packages.spryzha recoveredValue399 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue384), (com.spire.presentation.packages.spritha)(recoveredValue377), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue385)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)((com.spire.presentation.packages.sprjuca)(recoveredValue385)));
                     com.spire.presentation.packages.spryzha recoveredValue400 = recoveredValue399;
                     com.spire.presentation.packages.sprfsha recoveredValue401 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                     ((com.spire.presentation.packages.sprfsha)(recoveredValue401)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue400));
                     return;
                  } else {
                     java.lang.Object recoveredValue402 = ((java.util.Iterator)(recoveredValue383)).next();
                     com.spire.presentation.packages.sprjuca recoveredValue403 = (com.spire.presentation.packages.sprjuca)((java.lang.Object)(recoveredValue402));
                     com.spire.presentation.packages.sprjuca recoveredValue404 = recoveredValue403;
                     com.spire.presentation.packages.sprhuca recoveredValue405 = ((com.spire.presentation.packages.sprjuca)(recoveredValue403)).spr_u257A__u215A_();
                     com.spire.presentation.packages.sprhuca recoveredValue406 = recoveredValue405;
                     com.spire.presentation.packages.spruib recoveredValue407 = ((com.spire.presentation.packages.sprhuca)(recoveredValue405)).spr_u2022_();
                     joinrecoveredValue408: {
               if (recoveredValue407 == null) {
                        
                        break joinrecoveredValue408;
                     } else {
                        java.lang.String recoveredValue410 = ((com.spire.presentation.packages.spritha)(recoveredValue377)).spr_u2022_();
                        if (recoveredValue410 == null) {
                           
                           break joinrecoveredValue408;
                        } else {
                           com.spire.presentation.packages.spruib recoveredValue412 = ((com.spire.presentation.packages.sprhuca)(recoveredValue406)).spr_u2022_();
                           com.spire.presentation.packages.spruhe recoveredValue413 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue412));
                           com.spire.presentation.packages.spraxda recoveredValue414 = ((com.spire.presentation.packages.spritha)(recoveredValue377)).spr_u2328__u233E_();
                           com.spire.presentation.packages.sprosda recoveredValue415 = ((com.spire.presentation.packages.spraxda)(recoveredValue414)).spr_u2121__u21AE_();
                           byte[] recoveredValue416 = ((com.spire.presentation.packages.sprosda)(recoveredValue415)).spr_u00A7__u00AC_();
                           com.spire.presentation.packages.spruhe recoveredValue417 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue416));
                           boolean recoveredValue418 = ((com.spire.presentation.packages.spruhe)(recoveredValue413)).equals((java.lang.Object)(recoveredValue417));
                           if ((recoveredValue418 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue408;
                           } else {
                              java.math.BigInteger recoveredValue420 = ((com.spire.presentation.packages.sprhuca)(recoveredValue406)).spr_u00AC_();
                              if (recoveredValue420 == null) {
                                 
                                 break joinrecoveredValue408;
                              } else {
                                 java.lang.String recoveredValue422 = ((com.spire.presentation.packages.spritha)(recoveredValue377)).spr_u258C__u222C__uFEFF__u2014_();
                                 if (recoveredValue422 == null) {
                                    
                                    break joinrecoveredValue408;
                                 } else {
                                    java.math.BigInteger recoveredValue424 = ((com.spire.presentation.packages.sprhuca)(recoveredValue406)).spr_u00AC_();
                                    byte[] recoveredValue425 = ((java.math.BigInteger)(recoveredValue424)).toByteArray();
                                    java.lang.String recoveredValue426 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue425));
                                    java.lang.String recoveredValue427 = ((java.lang.String)(recoveredValue426)).toUpperCase();
                                    java.lang.String recoveredValue428 = ((com.spire.presentation.packages.spritha)(recoveredValue377)).spr_u258C__u222C__uFEFF__u2014_();
                                    java.lang.String recoveredValue429 = ((java.lang.String)(recoveredValue428)).toUpperCase();
                                    boolean recoveredValue430 = ((java.lang.String)(recoveredValue427)).equals((java.lang.Object)(recoveredValue429));
                                    if ((recoveredValue430 ? 1 : 0) == 0) {
                                       
                                       break joinrecoveredValue408;
                                    } else {
                                       com.spire.presentation.packages.sprjuca recoveredValue432 = recoveredValue404;
                                       com.spire.presentation.packages.spraaia recoveredValue436 = new com.spire.presentation.packages.spraaia((java.lang.String)((((com.spire.presentation.packages.spritha)(recoveredValue377)).spr_u2022_())), (java.lang.String)((((com.spire.presentation.packages.spritha)(recoveredValue377)).spr_u258C__u222C__uFEFF__u2014_())));
                                       com.spire.presentation.packages.spraaia recoveredValue437 = recoveredValue436;
                                       com.spire.presentation.packages.sprgzha recoveredValue439 = new com.spire.presentation.packages.sprgzha((int)(1), (java.lang.Object)(recoveredValue437));
                                       com.spire.presentation.packages.sprgzha recoveredValue440 = recoveredValue439;
                                       if (!(recoveredValue432 != null)) {
                                          com.spire.presentation.packages.sprlcia recoveredValue444 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                                          throw recoveredValue444;
                                       }
                                       com.spire.presentation.packages.spryzha recoveredValue452 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue440), (com.spire.presentation.packages.spritha)(recoveredValue377), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue432)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)(recoveredValue432));
                                       com.spire.presentation.packages.spryzha recoveredValue453 = recoveredValue452;
                                       com.spire.presentation.packages.sprfsha recoveredValue454 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                                       ((com.spire.presentation.packages.sprfsha)(recoveredValue454)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue453));
                                       return;
                                    }
                                 }
                              }
                           }
                        }
                     }
                     }
                     java.math.BigInteger recoveredValue455 = ((com.spire.presentation.packages.sprhuca)(recoveredValue406)).spr_u00AC_();
                     if (recoveredValue455 == null) {
                        com.spire.presentation.packages.sprgzha recoveredValue456 = (com.spire.presentation.packages.sprgzha)(recoveredValue384);
                        java.lang.Object recoveredValue457 = (java.lang.Object)((java.lang.Object)(recoveredValue385));
                        recoveredValue384 = recoveredValue456;
                        recoveredValue385 = recoveredValue457;
                        continue looprecoveredValue386;
                     } else {
                        com.spire.presentation.packages.spraxda recoveredValue458 = ((com.spire.presentation.packages.spritha)(recoveredValue377)).spr_u2328__u233E_();
                        byte[] recoveredValue459 = com.spire.presentation.packages.sprtaia.spr_u250C__u222E__uFEFF__u2014_((com.spire.presentation.packages.spraxda)(recoveredValue458));
                        byte[] recoveredValue460 = recoveredValue459;
                        com.spire.presentation.packages.sprgzha recoveredValue464 = new com.spire.presentation.packages.sprgzha((int)(2), (java.lang.Object)((((java.lang.String)((com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue460))))).toUpperCase())));
                        com.spire.presentation.packages.sprgzha recoveredValue465 = recoveredValue464;
                        java.math.BigInteger recoveredValue466 = ((com.spire.presentation.packages.sprhuca)(recoveredValue406)).spr_u00AC_();
                        byte[] recoveredValue467 = ((java.math.BigInteger)(recoveredValue466)).toByteArray();
                        java.lang.String recoveredValue468 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue467));
                        java.lang.String recoveredValue469 = ((java.lang.String)(recoveredValue468)).toUpperCase();
                        java.lang.String recoveredValue470 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue460));
                        java.lang.String recoveredValue471 = ((java.lang.String)(recoveredValue470)).toUpperCase();
                        boolean recoveredValue472 = ((java.lang.String)(recoveredValue469)).equals((java.lang.Object)(recoveredValue471));
                        if ((recoveredValue472 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprgzha recoveredValue473 = (com.spire.presentation.packages.sprgzha)(recoveredValue465);
                           java.lang.Object recoveredValue474 = (java.lang.Object)((java.lang.Object)(recoveredValue385));
                           recoveredValue384 = recoveredValue473;
                           recoveredValue385 = recoveredValue474;
                           continue looprecoveredValue386;
                        } else {
                           com.spire.presentation.packages.sprjuca recoveredValue475 = recoveredValue404;
                           com.spire.presentation.packages.sprgzha recoveredValue479 = new com.spire.presentation.packages.sprgzha((int)(2), (java.lang.Object)((((java.lang.String)((com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue460))))).toUpperCase())));
                           com.spire.presentation.packages.sprgzha recoveredValue480 = recoveredValue479;
                           if (!(recoveredValue475 != null)) {
                              com.spire.presentation.packages.sprlcia recoveredValue484 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                              throw recoveredValue484;
                           }
                           com.spire.presentation.packages.spryzha recoveredValue492 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue480), (com.spire.presentation.packages.spritha)(recoveredValue377), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue475)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)(recoveredValue475));
                           com.spire.presentation.packages.spryzha recoveredValue493 = recoveredValue492;
                           com.spire.presentation.packages.sprfsha recoveredValue494 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                           ((com.spire.presentation.packages.sprfsha)(recoveredValue494)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue493));
                           return;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprewca recoveredValue495 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
               java.lang.String recoveredValue496 = "Collection";
               com.spire.presentation.packages.sprpba recoveredValue497 = ((com.spire.presentation.packages.sprewca)(recoveredValue495)).spr_u2247__u215A_((java.lang.String)(recoveredValue496));
               com.spire.presentation.packages.sprww recoveredValue498 = ((com.spire.presentation.packages.sprpba)(recoveredValue497)).spr_u2521__u2026_((com.spire.presentation.packages.sprqca)(null));
               com.spire.presentation.packages.sprww recoveredValue499 = recoveredValue498;
               java.util.Iterator recoveredValue500 = ((java.lang.Iterable)(recoveredValue498)).iterator();
               java.util.Iterator recoveredValue501 = recoveredValue500;
               loopExitrecoveredValue502: {
         looprecoveredValue503: while (true) {
                  boolean recoveredValue504 = ((java.util.Iterator)(recoveredValue501)).hasNext();
                  if ((recoveredValue504 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue502;
                  } else {
                     java.lang.Object recoveredValue506 = ((java.util.Iterator)(recoveredValue501)).next();
                     com.spire.presentation.packages.sprfxca recoveredValue507 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue506));
                     com.spire.presentation.packages.sprfxca recoveredValue508 = recoveredValue507;
                     boolean recoveredValue509 = ((com.spire.presentation.packages.sprvz)(recoveredValue47)).contains((java.lang.Object)(recoveredValue508));
                     if ((recoveredValue509 ? 1 : 0) == 0) {
                        continue looprecoveredValue503;
                     } else {
                        ((com.spire.presentation.packages.sprvz)(recoveredValue47)).spr_u2527__u00AC_((java.lang.Object)(recoveredValue508));
                        continue looprecoveredValue503;
                     }
                  }
               }
               }
               java.lang.String recoveredValue510 = "(\\\u0019M\u0002_\u0002Z\nM\u000e\u0016(V\u0007U\u000eZ\u001fP\u0004W";
               java.lang.String recoveredValue511 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue510));
               com.spire.presentation.packages.sprxuca recoveredValue513 = new com.spire.presentation.packages.sprxuca((com.spire.presentation.packages.sprww)(recoveredValue47));
               com.spire.presentation.packages.sprpba recoveredValue514 = com.spire.presentation.packages.sprwada.spr_u215D__u2158_((java.lang.String)(recoveredValue511), (com.spire.presentation.packages.spruka)(recoveredValue513));
               com.spire.presentation.packages.sprpba recoveredValue515 = recoveredValue514;
               com.spire.presentation.packages.sprzyca recoveredValue516 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprzyca)(recoveredValue516)).spr_u2339__u215A_((com.spire.presentation.packages.sprpba)(recoveredValue515));
               com.spire.presentation.packages.sprzyca recoveredValue517 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
               com.spire.presentation.packages.sprdyca recoveredValue521 = new com.spire.presentation.packages.sprdyca((byte[])((((com.spire.presentation.packages.sprbtha)((((com.spire.presentation.packages.sprtaia)(this)).spr_u201D_))).spr_uFE34__uFEFF__u2014_())));
               boolean recoveredValue522 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2031_;
               int recoveredValue526;
               joinrecoveredValue523: {
         if ((recoveredValue522 ? 1 : 0) != 0) {
                  recoveredValue526 = (int)(0);
                  break joinrecoveredValue523;
               } else {
                  recoveredValue526 = (int)(1);
                  break joinrecoveredValue523;
               }
               }
               com.spire.presentation.packages.sprewca recoveredValue527 = ((com.spire.presentation.packages.sprzyca)(recoveredValue517)).spr_u2528__u215A_((com.spire.presentation.packages.sprhda)(recoveredValue521), (boolean)(((recoveredValue526 & 1) != 0)));
               ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_ = recoveredValue527;
               java.lang.Object recoveredValue528 = null;
               com.spire.presentation.packages.spritha recoveredValue529 = ((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2023__uFEFF__u2014_();
               com.spire.presentation.packages.spritha recoveredValue530 = recoveredValue529;
               java.lang.Object recoveredValue531 = null;
               com.spire.presentation.packages.sprewca recoveredValue532 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
               com.spire.presentation.packages.sprauca recoveredValue533 = ((com.spire.presentation.packages.sprewca)(recoveredValue532)).spr_u25A8__u21A1_();
               com.spire.presentation.packages.sprww recoveredValue534 = ((com.spire.presentation.packages.sprauca)(recoveredValue533)).spr_u2591__u21A0_();
               java.util.Iterator recoveredValue535 = ((com.spire.presentation.packages.sprww)(recoveredValue534)).iterator();
               java.util.Iterator recoveredValue536 = recoveredValue535;
               com.spire.presentation.packages.sprgzha recoveredValue537 = (com.spire.presentation.packages.sprgzha)((com.spire.presentation.packages.sprgzha)(recoveredValue528));
               java.lang.Object recoveredValue538 = (java.lang.Object)((java.lang.Object)(recoveredValue531));
               looprecoveredValue539: while (true) {
                  boolean recoveredValue540 = ((java.util.Iterator)(recoveredValue536)).hasNext();
                  if ((recoveredValue540 ? 1 : 0) == 0) {
                     if (!(recoveredValue538 != null)) {
                        com.spire.presentation.packages.sprlcia recoveredValue544 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                        throw recoveredValue544;
                     }
                     com.spire.presentation.packages.spryzha recoveredValue552 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue537), (com.spire.presentation.packages.spritha)(recoveredValue530), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue538)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)((com.spire.presentation.packages.sprjuca)(recoveredValue538)));
                     com.spire.presentation.packages.spryzha recoveredValue553 = recoveredValue552;
                     com.spire.presentation.packages.sprfsha recoveredValue554 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                     ((com.spire.presentation.packages.sprfsha)(recoveredValue554)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue553));
                     return;
                  } else {
                     java.lang.Object recoveredValue555 = ((java.util.Iterator)(recoveredValue536)).next();
                     com.spire.presentation.packages.sprjuca recoveredValue556 = (com.spire.presentation.packages.sprjuca)((java.lang.Object)(recoveredValue555));
                     com.spire.presentation.packages.sprjuca recoveredValue557 = recoveredValue556;
                     com.spire.presentation.packages.sprhuca recoveredValue558 = ((com.spire.presentation.packages.sprjuca)(recoveredValue556)).spr_u257A__u215A_();
                     com.spire.presentation.packages.sprhuca recoveredValue559 = recoveredValue558;
                     com.spire.presentation.packages.spruib recoveredValue560 = ((com.spire.presentation.packages.sprhuca)(recoveredValue558)).spr_u2022_();
                     joinrecoveredValue561: {
               if (recoveredValue560 == null) {
                        
                        break joinrecoveredValue561;
                     } else {
                        java.lang.String recoveredValue563 = ((com.spire.presentation.packages.spritha)(recoveredValue530)).spr_u2022_();
                        if (recoveredValue563 == null) {
                           
                           break joinrecoveredValue561;
                        } else {
                           com.spire.presentation.packages.spruib recoveredValue565 = ((com.spire.presentation.packages.sprhuca)(recoveredValue559)).spr_u2022_();
                           com.spire.presentation.packages.spruhe recoveredValue566 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue565));
                           com.spire.presentation.packages.spraxda recoveredValue567 = ((com.spire.presentation.packages.spritha)(recoveredValue530)).spr_u2328__u233E_();
                           com.spire.presentation.packages.sprosda recoveredValue568 = ((com.spire.presentation.packages.spraxda)(recoveredValue567)).spr_u2121__u21AE_();
                           byte[] recoveredValue569 = ((com.spire.presentation.packages.sprosda)(recoveredValue568)).spr_u00A7__u00AC_();
                           com.spire.presentation.packages.spruhe recoveredValue570 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue569));
                           boolean recoveredValue571 = ((com.spire.presentation.packages.spruhe)(recoveredValue566)).equals((java.lang.Object)(recoveredValue570));
                           if ((recoveredValue571 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue561;
                           } else {
                              java.math.BigInteger recoveredValue573 = ((com.spire.presentation.packages.sprhuca)(recoveredValue559)).spr_u00AC_();
                              if (recoveredValue573 == null) {
                                 
                                 break joinrecoveredValue561;
                              } else {
                                 java.lang.String recoveredValue575 = ((com.spire.presentation.packages.spritha)(recoveredValue530)).spr_u258C__u222C__uFEFF__u2014_();
                                 if (recoveredValue575 == null) {
                                    
                                    break joinrecoveredValue561;
                                 } else {
                                    java.math.BigInteger recoveredValue577 = ((com.spire.presentation.packages.sprhuca)(recoveredValue559)).spr_u00AC_();
                                    byte[] recoveredValue578 = ((java.math.BigInteger)(recoveredValue577)).toByteArray();
                                    java.lang.String recoveredValue579 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue578));
                                    java.lang.String recoveredValue580 = ((java.lang.String)(recoveredValue579)).toUpperCase();
                                    java.lang.String recoveredValue581 = ((com.spire.presentation.packages.spritha)(recoveredValue530)).spr_u258C__u222C__uFEFF__u2014_();
                                    java.lang.String recoveredValue582 = ((java.lang.String)(recoveredValue581)).toUpperCase();
                                    boolean recoveredValue583 = ((java.lang.String)(recoveredValue580)).equals((java.lang.Object)(recoveredValue582));
                                    if ((recoveredValue583 ? 1 : 0) == 0) {
                                       
                                       break joinrecoveredValue561;
                                    } else {
                                       com.spire.presentation.packages.sprjuca recoveredValue585 = recoveredValue557;
                                       com.spire.presentation.packages.spraaia recoveredValue589 = new com.spire.presentation.packages.spraaia((java.lang.String)((((com.spire.presentation.packages.spritha)(recoveredValue530)).spr_u2022_())), (java.lang.String)((((com.spire.presentation.packages.spritha)(recoveredValue530)).spr_u258C__u222C__uFEFF__u2014_())));
                                       com.spire.presentation.packages.spraaia recoveredValue590 = recoveredValue589;
                                       com.spire.presentation.packages.sprgzha recoveredValue592 = new com.spire.presentation.packages.sprgzha((int)(1), (java.lang.Object)(recoveredValue590));
                                       com.spire.presentation.packages.sprgzha recoveredValue593 = recoveredValue592;
                                       if (!(recoveredValue585 != null)) {
                                          com.spire.presentation.packages.sprlcia recoveredValue597 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                                          throw recoveredValue597;
                                       }
                                       com.spire.presentation.packages.spryzha recoveredValue605 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue593), (com.spire.presentation.packages.spritha)(recoveredValue530), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue585)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)(recoveredValue585));
                                       com.spire.presentation.packages.spryzha recoveredValue606 = recoveredValue605;
                                       com.spire.presentation.packages.sprfsha recoveredValue607 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                                       ((com.spire.presentation.packages.sprfsha)(recoveredValue607)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue606));
                                       return;
                                    }
                                 }
                              }
                           }
                        }
                     }
                     }
                     java.math.BigInteger recoveredValue608 = ((com.spire.presentation.packages.sprhuca)(recoveredValue559)).spr_u00AC_();
                     if (recoveredValue608 == null) {
                        com.spire.presentation.packages.sprgzha recoveredValue609 = (com.spire.presentation.packages.sprgzha)(recoveredValue537);
                        java.lang.Object recoveredValue610 = (java.lang.Object)((java.lang.Object)(recoveredValue538));
                        recoveredValue537 = recoveredValue609;
                        recoveredValue538 = recoveredValue610;
                        continue looprecoveredValue539;
                     } else {
                        com.spire.presentation.packages.spraxda recoveredValue611 = ((com.spire.presentation.packages.spritha)(recoveredValue530)).spr_u2328__u233E_();
                        byte[] recoveredValue612 = com.spire.presentation.packages.sprtaia.spr_u250C__u222E__uFEFF__u2014_((com.spire.presentation.packages.spraxda)(recoveredValue611));
                        byte[] recoveredValue613 = recoveredValue612;
                        com.spire.presentation.packages.sprgzha recoveredValue617 = new com.spire.presentation.packages.sprgzha((int)(2), (java.lang.Object)((((java.lang.String)((com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue613))))).toUpperCase())));
                        com.spire.presentation.packages.sprgzha recoveredValue618 = recoveredValue617;
                        java.math.BigInteger recoveredValue619 = ((com.spire.presentation.packages.sprhuca)(recoveredValue559)).spr_u00AC_();
                        byte[] recoveredValue620 = ((java.math.BigInteger)(recoveredValue619)).toByteArray();
                        java.lang.String recoveredValue621 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue620));
                        java.lang.String recoveredValue622 = ((java.lang.String)(recoveredValue621)).toUpperCase();
                        java.lang.String recoveredValue623 = com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue613));
                        java.lang.String recoveredValue624 = ((java.lang.String)(recoveredValue623)).toUpperCase();
                        boolean recoveredValue625 = ((java.lang.String)(recoveredValue622)).equals((java.lang.Object)(recoveredValue624));
                        if ((recoveredValue625 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprgzha recoveredValue626 = (com.spire.presentation.packages.sprgzha)(recoveredValue618);
                           java.lang.Object recoveredValue627 = (java.lang.Object)((java.lang.Object)(recoveredValue538));
                           recoveredValue537 = recoveredValue626;
                           recoveredValue538 = recoveredValue627;
                           continue looprecoveredValue539;
                        } else {
                           com.spire.presentation.packages.sprjuca recoveredValue628 = recoveredValue557;
                           com.spire.presentation.packages.sprgzha recoveredValue632 = new com.spire.presentation.packages.sprgzha((int)(2), (java.lang.Object)((((java.lang.String)((com.spire.presentation.packages.sprvxca.spr_u252A__u201D_((byte[])(recoveredValue613))))).toUpperCase())));
                           com.spire.presentation.packages.sprgzha recoveredValue633 = recoveredValue632;
                           if (!(recoveredValue628 != null)) {
                              com.spire.presentation.packages.sprlcia recoveredValue637 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("O\u000bP\u0004J\fBEU\u0011G\u0011C"))))));
                              throw recoveredValue637;
                           }
                           com.spire.presentation.packages.spryzha recoveredValue645 = new com.spire.presentation.packages.spryzha((com.spire.presentation.packages.sprgzha)(recoveredValue633), (com.spire.presentation.packages.spritha)(recoveredValue530), (com.spire.presentation.packages.spravha)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2555__u2013_())), (com.spire.presentation.packages.sprfsha)((new com.spire.presentation.packages.sprfsha())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u00B6__u2021_())), (com.spire.presentation.packages.sprlhia)((((com.spire.presentation.packages.sprvrha)(arg0)).spr_u2532__u201D_())), (int)((((com.spire.presentation.packages.sprjuca)(recoveredValue628)).spr_u201D_())), (com.spire.presentation.packages.sprjuca)(recoveredValue628));
                           com.spire.presentation.packages.spryzha recoveredValue646 = recoveredValue645;
                           com.spire.presentation.packages.sprfsha recoveredValue647 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
                           ((com.spire.presentation.packages.sprfsha)(recoveredValue647)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue646));
                           return;
                        }
                     }
                  }
               }
            }
         }
      } catch (java.lang.Exception recoveredValue648) {
         com.spire.presentation.packages.sprlcia recoveredValue651 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((java.lang.Exception)(recoveredValue648)).getMessage())));
         throw recoveredValue651;
      }
   }

   public sprtaia(sprbtha sprbtha) {
      this(sprbtha, false);
   }

   public void spr_u2539__u222E__uFEFF__u2014_/* $VF was: spr┹∮﻿— */(int i) {
      if (i >= 0 && i < this.spr_u00B6_.size()) {
         this.spr_u253E__u222E__uFEFF__u2014_/* $VF was: spr┾∮﻿— */(this.spr_u00B6_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i));
      } else {
         throw new sprquha(sprjzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002W\u000f\\\u0013\u0019\u001cX\u0018\u0019\u0004L\u001f\u0019\u0004_KK\nW\f\\"));
      }
   }

   public sprtaia(int i) {
      this();
      this.spr_u2026_ = i;
   }

   public void spr_u21A0__u222E__uFEFF__u2014_/* $VF was: spr↠∮﻿— */() {
      throw new sprrdia();
   }

   public sprtaia() {
      this.spr_u00B6_ = new sprfsha();
      this.spr_u2018_ = new sprzyca();
   }

   public void spr_u2530__u222E__uFEFF__u2014_(com.spire.presentation.packages.sprvaia arg0, boolean arg1) {
      this.spr_u2046__u222E__uFEFF__u2014_((com.spire.presentation.packages.sprvaia)(arg0));
      return;
   }

   public void spr_u322F__u20E0__u222D__uFEFF__u2014_/* $VF was: spr㈯⃠∭﻿— */() {
      if (this.spr_u201D_ == null) {
         throw new sprlcia(sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006I\u000bR\u0000H\u0011\u0006\fUEC\bV\u0011_"));
      } else {
         throw new sprmmia(
            sprjzo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "?Q\u0002JKK\u000eH\u001eP\u0019\\\u0018\u0019\u001fQ\nMKM\u0003\\KZ\u001eK\u0019\\\u0005MKI\u0019V\b\\\u0018JKP\u0018\u0019\u0019L\u0005W\u0002W\f\u0019\u0002WKL\u0018\\\u0019\u0019\u0002W\u001f\\\u0019X\bM\u0002O\u000e\u0019\u0006V\u000f\\E\u0019?K\u0012\u0019\u001fVKL\u0018\\Kz\u0004T\u001bL\u001f\\8P\fW\nM\u001eK\u000e\u0011(T\u0018j\u0002^\u0005\\\u0019\u0010KT\u000eM\u0003V\u000f\u0017"
            )
         );
      }
   }

   public sprtaia(sprbtha sprbtha, boolean i) {
      this();
      if (sprbtha == null) {
         throw new sprkyja("content");
      }

      this.spr_u201D_ = sprbtha;
      this.spr_u2031_ = (boolean)i;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u203C_;
   }

   public sprvaia spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      return this.spr_u201C_;
   }

   public void spr_u253E__u222E__uFEFF__u2014_(com.spire.presentation.packages.spryzha arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("\u0016O\u0002H\u0000T,H\u0003I"))))));
         throw recoveredValue3;
      }
      com.spire.presentation.packages.sprfsha recoveredValue5 = new com.spire.presentation.packages.sprfsha();
      com.spire.presentation.packages.sprfsha recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprfsha recoveredValue7 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_;
      java.util.Iterator recoveredValue8 = ((java.lang.Iterable)(recoveredValue7)).iterator();
      java.util.Iterator recoveredValue9 = recoveredValue8;
      looprecoveredValue10: while (true) {
         boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
         if ((recoveredValue11 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprtaia)(this)).spr_u00B6_ = recoveredValue6;
            com.spire.presentation.packages.sprzyca recoveredValue13 = new com.spire.presentation.packages.sprzyca();
            ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_ = recoveredValue13;
            com.spire.presentation.packages.sprwvn recoveredValue15 = new com.spire.presentation.packages.sprwvn();
            com.spire.presentation.packages.sprwvn recoveredValue16 = recoveredValue15;
            java.util.Iterator recoveredValue17 = ((java.lang.Iterable)(recoveredValue6)).iterator();
            java.util.Iterator recoveredValue18 = recoveredValue17;
            java.util.Iterator recoveredValue19 = (java.util.Iterator)(recoveredValue17);
            looprecoveredValue20: while (true) {
               boolean recoveredValue21 = ((java.util.Iterator)(recoveredValue19)).hasNext();
               if ((recoveredValue21 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprewca recoveredValue22 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
                  if (recoveredValue22 == null) {
                     com.spire.presentation.packages.sprzyca recoveredValue23 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
                     com.spire.presentation.packages.sprdyca recoveredValue27 = new com.spire.presentation.packages.sprdyca((byte[])((((com.spire.presentation.packages.sprbtha)((((com.spire.presentation.packages.sprtaia)(this)).spr_u201D_))).spr_uFE34__uFEFF__u2014_())));
                     boolean recoveredValue28 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2031_;
                     if ((recoveredValue28 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprewca recoveredValue29 = ((com.spire.presentation.packages.sprzyca)(recoveredValue23)).spr_u2528__u215A_((com.spire.presentation.packages.sprhda)(recoveredValue27), (boolean)(((0 & 1) != 0)));
                        ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_ = recoveredValue29;
                        return;
                     } else {
                        com.spire.presentation.packages.sprewca recoveredValue30 = ((com.spire.presentation.packages.sprzyca)(recoveredValue23)).spr_u2528__u215A_((com.spire.presentation.packages.sprhda)(recoveredValue27), (boolean)(((1 & 1) != 0)));
                        ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_ = recoveredValue30;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprewca recoveredValue31 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
                     java.lang.String recoveredValue32 = "Collection";
                     com.spire.presentation.packages.sprpba recoveredValue33 = ((com.spire.presentation.packages.sprewca)(recoveredValue31)).spr_u2247__u215A_((java.lang.String)(recoveredValue32));
                     com.spire.presentation.packages.sprpba recoveredValue34 = recoveredValue33;
                     com.spire.presentation.packages.sprww recoveredValue35 = ((com.spire.presentation.packages.sprpba)(recoveredValue33)).spr_u2521__u2026_((com.spire.presentation.packages.sprqca)(null));
                     java.util.Iterator recoveredValue36 = ((java.lang.Iterable)(recoveredValue35)).iterator();
                     java.util.Iterator recoveredValue37 = recoveredValue36;
                     looprecoveredValue38: while (true) {
                        boolean recoveredValue39 = ((java.util.Iterator)(recoveredValue37)).hasNext();
                        if ((recoveredValue39 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue40 = "(\\\u0019M\u0002_\u0002Z\nM\u000e\u0016(V\u0007U\u000eZ\u001fP\u0004W";
                           java.lang.String recoveredValue41 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue40));
                           com.spire.presentation.packages.sprxuca recoveredValue43 = new com.spire.presentation.packages.sprxuca((com.spire.presentation.packages.sprww)(recoveredValue16));
                           com.spire.presentation.packages.sprpba recoveredValue44 = com.spire.presentation.packages.sprwada.spr_u215D__u2158_((java.lang.String)(recoveredValue41), (com.spire.presentation.packages.spruka)(recoveredValue43));
                           com.spire.presentation.packages.sprpba recoveredValue45 = recoveredValue44;
                           com.spire.presentation.packages.sprzyca recoveredValue46 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
                           ((com.spire.presentation.packages.sprzyca)(recoveredValue46)).spr_u2339__u215A_((com.spire.presentation.packages.sprpba)(recoveredValue45));
                           com.spire.presentation.packages.sprzyca recoveredValue47 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprdyca recoveredValue51 = new com.spire.presentation.packages.sprdyca((byte[])((((com.spire.presentation.packages.sprbtha)((((com.spire.presentation.packages.sprtaia)(this)).spr_u201D_))).spr_uFE34__uFEFF__u2014_())));
                           boolean recoveredValue52 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2031_;
                           if ((recoveredValue52 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.sprewca recoveredValue53 = ((com.spire.presentation.packages.sprzyca)(recoveredValue47)).spr_u2528__u215A_((com.spire.presentation.packages.sprhda)(recoveredValue51), (boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_ = recoveredValue53;
                              return;
                           } else {
                              com.spire.presentation.packages.sprewca recoveredValue54 = ((com.spire.presentation.packages.sprzyca)(recoveredValue47)).spr_u2528__u215A_((com.spire.presentation.packages.sprhda)(recoveredValue51), (boolean)(((1 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_ = recoveredValue54;
                              return;
                           }
                        } else {
                           java.lang.Object recoveredValue55 = ((java.util.Iterator)(recoveredValue37)).next();
                           com.spire.presentation.packages.sprfxca recoveredValue56 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue55));
                           com.spire.presentation.packages.sprfxca recoveredValue57 = recoveredValue56;
                           boolean recoveredValue58 = ((com.spire.presentation.packages.sprvz)(recoveredValue16)).contains((java.lang.Object)(recoveredValue57));
                           if ((recoveredValue58 ? 1 : 0) != 0) {
                              continue looprecoveredValue38;
                           } else {
                              int recoveredValue59 = ((com.spire.presentation.packages.sprvz)(recoveredValue16)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue57));
                              continue looprecoveredValue38;
                           }
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue60 = ((java.util.Iterator)(recoveredValue18)).next();
                  com.spire.presentation.packages.spryzha recoveredValue61 = (com.spire.presentation.packages.spryzha)((java.lang.Object)(recoveredValue60));
                  com.spire.presentation.packages.spryzha recoveredValue62 = recoveredValue61;
                  com.spire.presentation.packages.sprvrha recoveredValue67 = new com.spire.presentation.packages.sprvrha((int)((((com.spire.presentation.packages.sprgzha)((((com.spire.presentation.packages.spryzha)(recoveredValue62)).spr_uFEFF__u2014__u232D_()))).spr_u2583_())), (com.spire.presentation.packages.spritha)((((com.spire.presentation.packages.spryzha)(recoveredValue62)).spr_u2023__uFEFF__u2014_())));
                  com.spire.presentation.packages.sprvrha recoveredValue68 = recoveredValue67;
                  com.spire.presentation.packages.spritha recoveredValue69 = ((com.spire.presentation.packages.sprvrha)(recoveredValue67)).spr_u2023__uFEFF__u2014_();
                  com.spire.presentation.packages.spritha recoveredValue70 = recoveredValue69;
                  com.spire.presentation.packages.sprcxda recoveredValue71 = ((com.spire.presentation.packages.spritha)(recoveredValue69)).spr_u25D1__u2042_();
                  if (recoveredValue71 != null) {
                     com.spire.presentation.packages.sprfxca recoveredValue72 = com.spire.presentation.packages.sprmzca.spr_u2026__u215B_((com.spire.presentation.packages.sprezha)(recoveredValue70));
                     com.spire.presentation.packages.sprfxca recoveredValue73 = recoveredValue72;
                     com.spire.presentation.packages.sprcxda recoveredValue74 = ((com.spire.presentation.packages.spritha)(recoveredValue70)).spr_u25D1__u2042_();
                     com.spire.presentation.packages.sprwnd recoveredValue75 = com.spire.presentation.packages.sprmzca.spr_u215A__u215A_((com.spire.presentation.packages.sprcxda)(recoveredValue74));
                     com.spire.presentation.packages.sprhgb recoveredValue76 = ((com.spire.presentation.packages.sprwnd)(recoveredValue75)).spr_u252B_();
                     com.spire.presentation.packages.sprhgb recoveredValue77 = recoveredValue76;
                     com.spire.presentation.packages.sprzyca recoveredValue78 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
                     com.spire.presentation.packages.spravha recoveredValue79 = ((com.spire.presentation.packages.sprvrha)(recoveredValue68)).spr_u2555__u2013_();
                     java.lang.String recoveredValue80 = ((com.spire.presentation.packages.spravha)(recoveredValue79)).spr_u2540_();
                     com.spire.presentation.packages.sprlhia recoveredValue81 = ((com.spire.presentation.packages.sprvrha)(recoveredValue68)).spr_u00B6__u2021_();
                     com.spire.presentation.packages.sprvte recoveredValue82 = com.spire.presentation.packages.sprmzca.spr_u2447__u215B_((com.spire.presentation.packages.sprlhia)(recoveredValue81));
                     com.spire.presentation.packages.sprlhia recoveredValue83 = ((com.spire.presentation.packages.sprvrha)(recoveredValue68)).spr_u2532__u201D_();
                     com.spire.presentation.packages.sprvte recoveredValue84 = com.spire.presentation.packages.sprmzca.spr_u2447__u215B_((com.spire.presentation.packages.sprlhia)(recoveredValue83));
                     ((com.spire.presentation.packages.sprzyca)(recoveredValue78)).spr_u215C__u2159_((com.spire.presentation.packages.sprhgb)(recoveredValue77), (com.spire.presentation.packages.sprfxca)(recoveredValue73), (java.lang.String)(recoveredValue80), (com.spire.presentation.packages.sprvte)(recoveredValue82), (com.spire.presentation.packages.sprvte)(recoveredValue84));
                     int recoveredValue85 = ((com.spire.presentation.packages.sprvz)(recoveredValue16)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue73));
                     java.util.Iterator recoveredValue86 = (java.util.Iterator)(recoveredValue18);
                     recoveredValue19 = recoveredValue86;
                     continue looprecoveredValue20;
                  } else {
                     com.spire.presentation.packages.sprhxha recoveredValue88 = new com.spire.presentation.packages.sprhxha();
                     com.spire.presentation.packages.sprhxha recoveredValue89 = recoveredValue88;
                     ((com.spire.presentation.packages.sprhxha)(recoveredValue88)).spr_u2013__u222C__uFEFF__u2014_((int)(0));
                     com.spire.presentation.packages.sprvaia recoveredValue90 = ((com.spire.presentation.packages.sprhxha)(recoveredValue88)).spr_u233B__u2021_();
                     java.util.Iterator recoveredValue91 = ((com.spire.presentation.packages.sprvaia)(recoveredValue90)).iterator();
                     java.util.Iterator recoveredValue92 = recoveredValue91;
                     com.spire.presentation.packages.spritha recoveredValue93 = (com.spire.presentation.packages.spritha)(recoveredValue70);
                     looprecoveredValue94: while (true) {
                        boolean recoveredValue95 = ((java.util.Iterator)(recoveredValue92)).hasNext();
                        if ((recoveredValue95 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprhxha)(recoveredValue89)).spr_u222C__uFEFF__u2014_();
                           com.spire.presentation.packages.sprfxca recoveredValue96 = com.spire.presentation.packages.sprmzca.spr_u2026__u215B_((com.spire.presentation.packages.sprezha)(recoveredValue93));
                           com.spire.presentation.packages.sprfxca recoveredValue97 = recoveredValue96;
                           com.spire.presentation.packages.sprcxda recoveredValue98 = ((com.spire.presentation.packages.spritha)(recoveredValue93)).spr_u25D1__u2042_();
                           com.spire.presentation.packages.sprwnd recoveredValue99 = com.spire.presentation.packages.sprmzca.spr_u215A__u215A_((com.spire.presentation.packages.sprcxda)(recoveredValue98));
                           com.spire.presentation.packages.sprhgb recoveredValue100 = ((com.spire.presentation.packages.sprwnd)(recoveredValue99)).spr_u252B_();
                           com.spire.presentation.packages.sprhgb recoveredValue101 = recoveredValue100;
                           com.spire.presentation.packages.sprzyca recoveredValue102 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
                           com.spire.presentation.packages.spravha recoveredValue103 = ((com.spire.presentation.packages.sprvrha)(recoveredValue68)).spr_u2555__u2013_();
                           java.lang.String recoveredValue104 = ((com.spire.presentation.packages.spravha)(recoveredValue103)).spr_u2540_();
                           com.spire.presentation.packages.sprlhia recoveredValue105 = ((com.spire.presentation.packages.sprvrha)(recoveredValue68)).spr_u00B6__u2021_();
                           com.spire.presentation.packages.sprvte recoveredValue106 = com.spire.presentation.packages.sprmzca.spr_u2447__u215B_((com.spire.presentation.packages.sprlhia)(recoveredValue105));
                           com.spire.presentation.packages.sprlhia recoveredValue107 = ((com.spire.presentation.packages.sprvrha)(recoveredValue68)).spr_u2532__u201D_();
                           com.spire.presentation.packages.sprvte recoveredValue108 = com.spire.presentation.packages.sprmzca.spr_u2447__u215B_((com.spire.presentation.packages.sprlhia)(recoveredValue107));
                           ((com.spire.presentation.packages.sprzyca)(recoveredValue102)).spr_u215C__u2159_((com.spire.presentation.packages.sprhgb)(recoveredValue101), (com.spire.presentation.packages.sprfxca)(recoveredValue97), (java.lang.String)(recoveredValue104), (com.spire.presentation.packages.sprvte)(recoveredValue106), (com.spire.presentation.packages.sprvte)(recoveredValue108));
                           int recoveredValue109 = ((com.spire.presentation.packages.sprvz)(recoveredValue16)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue97));
                           java.util.Iterator recoveredValue110 = (java.util.Iterator)(recoveredValue18);
                           recoveredValue19 = recoveredValue110;
                           continue looprecoveredValue20;
                        } else {
                           java.lang.Object recoveredValue111 = ((java.util.Iterator)(recoveredValue92)).next();
                           java.lang.Object recoveredValue112 = recoveredValue111;
                           boolean recoveredValue113 = ((java.lang.Object)(recoveredValue111) instanceof com.spire.presentation.packages.spritha);
                           if ((recoveredValue113 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.spritha recoveredValue114 = (com.spire.presentation.packages.spritha)(recoveredValue93);
                              recoveredValue93 = recoveredValue114;
                              continue looprecoveredValue94;
                           } else {
                              com.spire.presentation.packages.spritha recoveredValue115 = (com.spire.presentation.packages.spritha)((java.lang.Object)(recoveredValue112));
                              com.spire.presentation.packages.spritha recoveredValue116 = recoveredValue115;
                              boolean recoveredValue117 = ((com.spire.presentation.packages.spritha)(recoveredValue93)).spr_u215A__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprezha)(recoveredValue116));
                              if ((recoveredValue117 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.spritha recoveredValue118 = (com.spire.presentation.packages.spritha)(recoveredValue93);
                                 recoveredValue93 = recoveredValue118;
                                 continue looprecoveredValue94;
                              } else {
                                 com.spire.presentation.packages.sprcxda recoveredValue119 = ((com.spire.presentation.packages.spritha)(recoveredValue116)).spr_u25D1__u2042_();
                                 if (recoveredValue119 == null) {
                                    com.spire.presentation.packages.spritha recoveredValue120 = (com.spire.presentation.packages.spritha)(recoveredValue93);
                                    recoveredValue93 = recoveredValue120;
                                    continue looprecoveredValue94;
                                 } else {
                                    com.spire.presentation.packages.spritha recoveredValue121 = recoveredValue116;
                                    ((com.spire.presentation.packages.sprhxha)(recoveredValue89)).spr_u222C__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprfxca recoveredValue122 = com.spire.presentation.packages.sprmzca.spr_u2026__u215B_((com.spire.presentation.packages.sprezha)(recoveredValue121));
                                    com.spire.presentation.packages.sprfxca recoveredValue123 = recoveredValue122;
                                    com.spire.presentation.packages.sprcxda recoveredValue124 = ((com.spire.presentation.packages.spritha)(recoveredValue121)).spr_u25D1__u2042_();
                                    com.spire.presentation.packages.sprwnd recoveredValue125 = com.spire.presentation.packages.sprmzca.spr_u215A__u215A_((com.spire.presentation.packages.sprcxda)(recoveredValue124));
                                    com.spire.presentation.packages.sprhgb recoveredValue126 = ((com.spire.presentation.packages.sprwnd)(recoveredValue125)).spr_u252B_();
                                    com.spire.presentation.packages.sprhgb recoveredValue127 = recoveredValue126;
                                    com.spire.presentation.packages.sprzyca recoveredValue128 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2018_;
                                    com.spire.presentation.packages.spravha recoveredValue129 = ((com.spire.presentation.packages.sprvrha)(recoveredValue68)).spr_u2555__u2013_();
                                    java.lang.String recoveredValue130 = ((com.spire.presentation.packages.spravha)(recoveredValue129)).spr_u2540_();
                                    com.spire.presentation.packages.sprlhia recoveredValue131 = ((com.spire.presentation.packages.sprvrha)(recoveredValue68)).spr_u00B6__u2021_();
                                    com.spire.presentation.packages.sprvte recoveredValue132 = com.spire.presentation.packages.sprmzca.spr_u2447__u215B_((com.spire.presentation.packages.sprlhia)(recoveredValue131));
                                    com.spire.presentation.packages.sprlhia recoveredValue133 = ((com.spire.presentation.packages.sprvrha)(recoveredValue68)).spr_u2532__u201D_();
                                    com.spire.presentation.packages.sprvte recoveredValue134 = com.spire.presentation.packages.sprmzca.spr_u2447__u215B_((com.spire.presentation.packages.sprlhia)(recoveredValue133));
                                    ((com.spire.presentation.packages.sprzyca)(recoveredValue128)).spr_u215C__u2159_((com.spire.presentation.packages.sprhgb)(recoveredValue127), (com.spire.presentation.packages.sprfxca)(recoveredValue123), (java.lang.String)(recoveredValue130), (com.spire.presentation.packages.sprvte)(recoveredValue132), (com.spire.presentation.packages.sprvte)(recoveredValue134));
                                    int recoveredValue135 = ((com.spire.presentation.packages.sprvz)(recoveredValue16)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue123));
                                    java.util.Iterator recoveredValue136 = (java.util.Iterator)(recoveredValue18);
                                    recoveredValue19 = recoveredValue136;
                                    continue looprecoveredValue20;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue137 = ((java.util.Iterator)(recoveredValue9)).next();
            com.spire.presentation.packages.spryzha recoveredValue138 = (com.spire.presentation.packages.spryzha)((java.lang.Object)(recoveredValue137));
            com.spire.presentation.packages.spryzha recoveredValue139 = recoveredValue138;
            boolean recoveredValue140 = ((java.lang.Object)(recoveredValue138)).equals((java.lang.Object)(arg0));
            if ((recoveredValue140 ? 1 : 0) != 0) {
               continue looprecoveredValue10;
            } else {
               ((com.spire.presentation.packages.sprfsha)(recoveredValue6)).spr_u252F__u222E__uFEFF__u2014_((com.spire.presentation.packages.spryzha)(recoveredValue139));
               continue looprecoveredValue10;
            }
         }
      }
   }

   public void spr_u2587__u222D__uFEFF__u2014_/* $VF was: spr▇∭﻿— */(sprvrha sprvrha, boolean i) {
      if (!i && sprvrha.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() == null) {
         throw new sprmmia(
            sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1N\fUET\u0000W\u0010O\u0017C\u0016\u0006\u0011N\u0004RER\rCEE\u0010T\u0017C\u000bREV\u0017I\u0006C\u0016UEO\u0016\u0006\u0017S\u000bH\fH\u0002\u0006\fHES\u0016C\u0017\u0006\fH\u0011C\u0017G\u0006R\fP\u0000\u0006\bI\u0001CK\u00061T\u001c\u0006\u0011IES\u0016CEe\nK\u0015S\u0011C6O\u0002H\u0004R\u0010T\u0000\u000e&K\u0016u\fA\u000bC\u0017\u000fEK\u0000R\rI\u0001\b"
            )
         );
      }

      this.spr_u2508__u222D__uFEFF__u2014_/* $VF was: spr┈∭﻿— */(sprvrha);
   }

   public sprtaia(int i, sprbtha sprbtha) {
      this(sprbtha, false);
      this.spr_u2026_ = i;
   }

   public byte[] spr_u25D0__u2510_/* $VF was: spr◐┐ */() {
      if (this.spr_u2020_ == null) {
         throw new sprdmia();
      }

      try {
         return this.spr_u2020_.spr_u2018_/* $VF was: spr‘ */();
      } catch (RuntimeException runtimeexception) {
         throw new sprlcia(runtimeexception.getMessage());
      }
   }

   public sprbtha spr_u2583__u21A0_/* $VF was: spr▃↠ */() {
      if (this.spr_u201D_ == null) {
         spravha spravha = new spravha("1.2.840.113549.1.7.1");
         byte[] abyte = new byte[0];
         boolean flag = true;
         this.spr_u201D_ = new sprbtha(spravha, abyte);
      }

      return this.spr_u201D_;
   }

   public boolean spr_u250B__u222E__uFEFF__u2014_/* $VF was: spr┋∮﻿— */() {
      return this.spr_u2031_;
   }

   public static String spr_u2121__u215A_/* $VF was: spr℡⅚ */(byte[] abyte, boolean i) {
      sprghha sprghha = new sprghha();
      int j;
      if (i) {
         for (int l = j = abyte.length - 1; l >= 0; l = j) {
            byte b1 = abyte[j];
            j--;
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprlyja.spr_u232E__u222D__uFEFF__u2014_/* $VF was: spr⌮∭﻿— */(b1, sprjzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u000b")));
         }
      } else {
         for (int k = j = 0; k < abyte.length; k = j) {
            byte b0 = abyte[j];
            j++;
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprlyja.spr_u232E__u222D__uFEFF__u2014_/* $VF was: spr⌮∭﻿— */(b0, sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0014")));
         }
      }

      return sprghha.toString();
   }

   private static byte[] spr_u250C__u222E__uFEFF__u2014_(com.spire.presentation.packages.spraxda arg0) {
      com.spire.presentation.packages.sprvvda recoveredValue0 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
      java.lang.String recoveredValue1 = "2.5.29.14";
      com.spire.presentation.packages.sprplda recoveredValue2 = ((com.spire.presentation.packages.sprvvda)(recoveredValue0)).spr_u2243__u253B_((java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprplda recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 == null)) {
         com.spire.presentation.packages.sprosda recoveredValue7 = new com.spire.presentation.packages.sprosda((byte[])((((com.spire.presentation.packages.sprosda)((((com.spire.presentation.packages.sprplda)(recoveredValue3)).spr_u2540_()))).spr_u2540_())));
         com.spire.presentation.packages.sprosda recoveredValue8 = recoveredValue7;
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprosda)(recoveredValue7)).spr_u2540_();
         return (byte[])(recoveredValue9);
      }
      com.spire.presentation.packages.sprosda recoveredValue11 = new com.spire.presentation.packages.sprosda((byte)((byte)(48)));
      com.spire.presentation.packages.sprosda recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprosda recoveredValue14 = new com.spire.presentation.packages.sprosda((byte)((byte)(48)));
      com.spire.presentation.packages.sprosda recoveredValue15 = ((com.spire.presentation.packages.sprosda)(recoveredValue12)).spr_uFE3C__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue14));
      com.spire.presentation.packages.sprosda recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprosda recoveredValue20 = new com.spire.presentation.packages.sprosda((byte[])((com.spire.presentation.packages.sprheia.spr_u2520__u2158_((java.lang.String)((((com.spire.presentation.packages.spraxda)(arg0)).spr_u2446__u2013_()))))));
      com.spire.presentation.packages.sprosda recoveredValue21 = ((com.spire.presentation.packages.sprosda)(recoveredValue15)).spr_uFE3C__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue20));
      com.spire.presentation.packages.sprosda recoveredValue24 = new com.spire.presentation.packages.sprosda((byte[])((((com.spire.presentation.packages.spraxda)(arg0)).spr_u2440__u215E_())));
      com.spire.presentation.packages.sprosda recoveredValue25 = ((com.spire.presentation.packages.sprosda)(recoveredValue16)).spr_uFE3C__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue24));
      byte[] recoveredValue26 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u2157_();
      byte[] recoveredValue27 = recoveredValue26;
      int recoveredValue28 = recoveredValue27.length;
      int recoveredValue29 = (recoveredValue28 + 1);
      byte[] recoveredValue30 = new byte[recoveredValue29];
      byte[] recoveredValue31 = recoveredValue30;
      com.spire.presentation.packages.sprvvja recoveredValue32 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue27));
      com.spire.presentation.packages.sprvvja recoveredValue33 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue31));
      int recoveredValue34 = recoveredValue27.length;
      com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue32), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue33), (int)(1), (int)(recoveredValue34));
      com.spire.presentation.packages.sprosda recoveredValue36 = new com.spire.presentation.packages.sprosda((byte)((byte)(3)), (byte[])(recoveredValue31));
      com.spire.presentation.packages.sprosda recoveredValue37 = ((com.spire.presentation.packages.sprosda)(recoveredValue12)).spr_uFE3C__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue36));
      com.spire.presentation.packages.sprwtha recoveredValue38 = com.spire.presentation.packages.sprwtha.spr_u2447__u203B_();
      byte[] recoveredValue39 = ((com.spire.presentation.packages.sprosda)(recoveredValue12)).spr_u00A7__u00AC_();
      byte[] recoveredValue40 = ((com.spire.presentation.packages.sprwtha)(recoveredValue38)).spr_u2518__u215C_((byte[])(recoveredValue39));
      return (byte[])(recoveredValue40);
   }

   private com.spire.presentation.packages.spritha spr_u250E__u222E__uFEFF__u2014_(java.lang.Iterable<com.spire.presentation.packages.sprnyja> arg0, java.lang.Iterable<com.spire.presentation.packages.spritha> arg1, com.spire.presentation.packages.sprgzha arg2, com.spire.presentation.packages.spritha arg3) {
      com.spire.presentation.packages.spritha recoveredValue0 = arg3;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgzha)(arg2)).spr_u2583_();
      if (recoveredValue1 != 1) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprgzha)(arg2)).spr_u2583_();
         if (recoveredValue2 != 2) {
            return (com.spire.presentation.packages.spritha)(arg3);
         } else {
            java.util.Iterator recoveredValue3 = ((java.lang.Iterable)(arg0)).iterator();
            java.util.Iterator recoveredValue4 = recoveredValue3;
            looprecoveredValue5: while (true) {
               boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
               if ((recoveredValue6 ? 1 : 0) == 0) {
                  return (com.spire.presentation.packages.spritha)(arg3);
               } else {
                  java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue4)).next();
                  com.spire.presentation.packages.sprnyja recoveredValue8 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue7));
                  com.spire.presentation.packages.sprnyja recoveredValue9 = recoveredValue8;
                  java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprnyja)(recoveredValue8)).getValue();
                  com.spire.presentation.packages.spraxda recoveredValue11 = (com.spire.presentation.packages.spraxda)((java.lang.Object)(recoveredValue10));
                  byte[] recoveredValue12 = com.spire.presentation.packages.sprtaia.spr_u250C__u222E__uFEFF__u2014_((com.spire.presentation.packages.spraxda)(recoveredValue11));
                  java.lang.String recoveredValue13 = com.spire.presentation.packages.sprtaia.spr_u2121__u215A_((byte[])(recoveredValue12), (boolean)(((0 & 1) != 0)));
                  java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprgzha)(arg2)).spr_u2540_();
                  java.lang.String recoveredValue15 = (java.lang.String)((java.lang.Object)(recoveredValue14));
                  boolean recoveredValue16 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue15));
                  if ((recoveredValue16 ? 1 : 0) == 0) {
                     continue looprecoveredValue5;
                  } else {
                     java.lang.Object recoveredValue17 = ((com.spire.presentation.packages.sprnyja)(recoveredValue9)).getKey();
                     com.spire.presentation.packages.spritha recoveredValue18 = (com.spire.presentation.packages.spritha)((java.lang.Object)(recoveredValue17));
                     return (com.spire.presentation.packages.spritha)(recoveredValue18);
                  }
               }
            }
         }
      } else {
         java.util.Iterator recoveredValue19 = ((java.lang.Iterable)(arg1)).iterator();
         java.util.Iterator recoveredValue20 = recoveredValue19;
         looprecoveredValue21: while (true) {
            boolean recoveredValue22 = ((java.util.Iterator)(recoveredValue20)).hasNext();
            if ((recoveredValue22 ? 1 : 0) == 0) {
               return (com.spire.presentation.packages.spritha)(arg3);
            } else {
               java.lang.Object recoveredValue23 = ((java.util.Iterator)(recoveredValue20)).next();
               com.spire.presentation.packages.spritha recoveredValue24 = (com.spire.presentation.packages.spritha)((java.lang.Object)(recoveredValue23));
               com.spire.presentation.packages.spritha recoveredValue25 = recoveredValue24;
               com.spire.presentation.packages.sprfaia recoveredValue26 = ((com.spire.presentation.packages.spritha)(recoveredValue24)).spr_u2594__u215E_();
               java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprfaia)(recoveredValue26)).spr_u232D__uFEFF__u2014_();
               java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprgzha)(arg2)).spr_u2540_();
               java.lang.Class recoveredValue29 = com.spire.presentation.packages.spraaia.class;
               java.lang.Object recoveredValue30 = com.spire.presentation.packages.spresca.spr_u2517__u2158_((java.lang.Object)(recoveredValue28), (java.lang.Class)(recoveredValue29));
               com.spire.presentation.packages.spraaia recoveredValue31 = (com.spire.presentation.packages.spraaia)((java.lang.Object)(recoveredValue30));
               java.lang.String recoveredValue32 = ((com.spire.presentation.packages.spraaia)(recoveredValue31)).spr_u2121__u21AE_();
               boolean recoveredValue33 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue32));
               if ((recoveredValue33 ? 1 : 0) == 0) {
                  continue looprecoveredValue21;
               } else {
                  java.lang.String recoveredValue34 = ((com.spire.presentation.packages.spritha)(recoveredValue25)).spr_u258C__u222C__uFEFF__u2014_();
                  java.lang.Object recoveredValue35 = ((com.spire.presentation.packages.sprgzha)(arg2)).spr_u2540_();
                  java.lang.Class recoveredValue36 = com.spire.presentation.packages.spraaia.class;
                  java.lang.Object recoveredValue37 = com.spire.presentation.packages.spresca.spr_u2517__u2158_((java.lang.Object)(recoveredValue35), (java.lang.Class)(recoveredValue36));
                  com.spire.presentation.packages.spraaia recoveredValue38 = (com.spire.presentation.packages.spraaia)((java.lang.Object)(recoveredValue37));
                  java.lang.String recoveredValue39 = ((com.spire.presentation.packages.spraaia)(recoveredValue38)).spr_u00AC_();
                  boolean recoveredValue40 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue34), (java.lang.String)(recoveredValue39));
                  if ((recoveredValue40 ? 1 : 0) == 0) {
                     continue looprecoveredValue21;
                  } else {
                     return (com.spire.presentation.packages.spritha)(recoveredValue25);
                  }
               }
            }
         }
      }
   }

   private void spr_u2046__u222E__uFEFF__u2014_(com.spire.presentation.packages.sprvaia arg0) {
      try {
         com.spire.presentation.packages.sprewca recoveredValue0 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
         java.lang.String recoveredValue1 = "Collection";
         com.spire.presentation.packages.sprpba recoveredValue2 = ((com.spire.presentation.packages.sprewca)(recoveredValue0)).spr_u2247__u215A_((java.lang.String)(recoveredValue1));
         com.spire.presentation.packages.sprpba recoveredValue3 = recoveredValue2;
         if (arg0 == null) {
            com.spire.presentation.packages.sprewca recoveredValue4 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
            com.spire.presentation.packages.sprauca recoveredValue5 = ((com.spire.presentation.packages.sprewca)(recoveredValue4)).spr_u25A8__u21A1_();
            com.spire.presentation.packages.sprauca recoveredValue6 = recoveredValue5;
            com.spire.presentation.packages.sprww recoveredValue7 = ((com.spire.presentation.packages.sprauca)(recoveredValue5)).spr_u2591__u21A0_();
            java.util.Iterator recoveredValue8 = ((java.lang.Iterable)(recoveredValue7)).iterator();
            java.util.Iterator recoveredValue9 = recoveredValue8;
            looprecoveredValue10: while (true) {
               boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue12 = ((java.util.Iterator)(recoveredValue9)).next();
                  com.spire.presentation.packages.sprjuca recoveredValue13 = (com.spire.presentation.packages.sprjuca)((java.lang.Object)(recoveredValue12));
                  com.spire.presentation.packages.sprjuca recoveredValue14 = recoveredValue13;
                  java.lang.Object recoveredValue15 = null;
                  com.spire.presentation.packages.sprhuca recoveredValue16 = ((com.spire.presentation.packages.sprjuca)(recoveredValue14)).spr_u257A__u215A_();
                  byte[] recoveredValue17 = ((com.spire.presentation.packages.sprhuca)(recoveredValue16)).spr_u2509__u21A0_();
                  if (recoveredValue17 == null) {
                     com.spire.presentation.packages.sprhuca recoveredValue18 = ((com.spire.presentation.packages.sprjuca)(recoveredValue14)).spr_u257A__u215A_();
                     com.spire.presentation.packages.sprww recoveredValue19 = ((com.spire.presentation.packages.sprpba)(recoveredValue3)).spr_u2521__u2026_((com.spire.presentation.packages.sprqca)(recoveredValue18));
                     com.spire.presentation.packages.sprww recoveredValue20 = recoveredValue19;
                     com.spire.presentation.packages.sprtca recoveredValue21 = ((com.spire.presentation.packages.sprww)(recoveredValue19)).iterator();
                     com.spire.presentation.packages.sprtca recoveredValue22 = recoveredValue21;
                     boolean recoveredValue23 = ((com.spire.presentation.packages.sprtca)(recoveredValue21)).hasNext();
                     java.lang.Object recoveredValue24 = ((com.spire.presentation.packages.sprtca)(recoveredValue21)).next();
                     com.spire.presentation.packages.sprfxca recoveredValue25 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue24));
                     com.spire.presentation.packages.sprfxca recoveredValue26 = recoveredValue25;
                     boolean recoveredValue27 = ((com.spire.presentation.packages.sprjuca)(recoveredValue14)).spr_u2122__u215B_((com.spire.presentation.packages.sprfxca)(recoveredValue26));
                     if ((recoveredValue27 ? 1 : 0) != 0) {
                        continue looprecoveredValue10;
                     } else {
                        com.spire.presentation.packages.sprlcia recoveredValue31 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("o\u000bP\u0004J\fBEU\fA\u000bG\u0011S\u0017C"))))));
                        throw recoveredValue31;
                     }
                  } else {
                     com.spire.presentation.packages.sprhuca recoveredValue32 = ((com.spire.presentation.packages.sprjuca)(recoveredValue14)).spr_u257A__u215A_();
                     com.spire.presentation.packages.sprgzha recoveredValue33 = com.spire.presentation.packages.sprmzca.spr_u21C6__u215B_((com.spire.presentation.packages.sprhuca)(recoveredValue32));
                     com.spire.presentation.packages.sprgzha recoveredValue34 = recoveredValue33;
                     java.util.ArrayList recoveredValue36 = new java.util.ArrayList();
                     java.util.ArrayList recoveredValue37 = recoveredValue36;
                     com.spire.presentation.packages.sprww recoveredValue38 = ((com.spire.presentation.packages.sprpba)(recoveredValue3)).spr_u2521__u2026_((com.spire.presentation.packages.sprqca)(null));
                     java.util.Iterator recoveredValue39 = ((java.lang.Iterable)(recoveredValue38)).iterator();
                     java.util.Iterator recoveredValue40 = recoveredValue39;
                     looprecoveredValue41: while (true) {
                        boolean recoveredValue42 = ((java.util.Iterator)(recoveredValue40)).hasNext();
                        if ((recoveredValue42 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprwvn recoveredValue43 = com.spire.presentation.packages.sprwvn.spr_u2503__u2510_((java.util.List)(recoveredValue37));
                           com.spire.presentation.packages.sprwvn recoveredValue44 = recoveredValue43;
                           com.spire.presentation.packages.sprtca recoveredValue45 = ((com.spire.presentation.packages.sprww)(recoveredValue43)).iterator();
                           com.spire.presentation.packages.sprtca recoveredValue46 = recoveredValue45;
                           boolean recoveredValue47 = ((com.spire.presentation.packages.sprtca)(recoveredValue45)).hasNext();
                           java.lang.Object recoveredValue48 = ((com.spire.presentation.packages.sprtca)(recoveredValue45)).next();
                           com.spire.presentation.packages.sprfxca recoveredValue49 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue48));
                           com.spire.presentation.packages.sprfxca recoveredValue50 = recoveredValue49;
                           boolean recoveredValue51 = ((com.spire.presentation.packages.sprjuca)(recoveredValue14)).spr_u2122__u215B_((com.spire.presentation.packages.sprfxca)(recoveredValue50));
                           if ((recoveredValue51 ? 1 : 0) != 0) {
                              continue looprecoveredValue10;
                           } else {
                              com.spire.presentation.packages.sprlcia recoveredValue55 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("o\u000bP\u0004J\fBEU\fA\u000bG\u0011S\u0017C"))))));
                              throw recoveredValue55;
                           }
                        } else {
                           java.lang.Object recoveredValue56 = ((java.util.Iterator)(recoveredValue40)).next();
                           com.spire.presentation.packages.sprfxca recoveredValue57 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue56));
                           com.spire.presentation.packages.sprfxca recoveredValue58 = recoveredValue57;
                           com.spire.presentation.packages.spraxda recoveredValue61 = new com.spire.presentation.packages.spraxda((byte[])((((com.spire.presentation.packages.sprfxca)(recoveredValue58)).spr_u2018_())));
                           byte[] recoveredValue62 = com.spire.presentation.packages.sprtaia.spr_u250C__u222E__uFEFF__u2014_((com.spire.presentation.packages.spraxda)(recoveredValue61));
                           java.lang.String recoveredValue63 = com.spire.presentation.packages.sprtaia.spr_u2121__u215A_((byte[])(recoveredValue62), (boolean)(((0 & 1) != 0)));
                           java.lang.Object recoveredValue64 = ((com.spire.presentation.packages.sprgzha)(recoveredValue34)).spr_u2540_();
                           java.lang.String recoveredValue65 = (java.lang.String)((java.lang.Object)(recoveredValue64));
                           boolean recoveredValue66 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue63), (java.lang.String)(recoveredValue65));
                           if ((recoveredValue66 ? 1 : 0) == 0) {
                              continue looprecoveredValue41;
                           } else {
                              boolean recoveredValue67 = ((java.util.List)(recoveredValue37)).add((java.lang.Object)(recoveredValue58));
                              continue looprecoveredValue41;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue68 = ((com.spire.presentation.packages.sprvaia)(arg0)).size();
            if (recoveredValue68 <= 0) {
               com.spire.presentation.packages.sprewca recoveredValue69 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
               com.spire.presentation.packages.sprauca recoveredValue70 = ((com.spire.presentation.packages.sprewca)(recoveredValue69)).spr_u25A8__u21A1_();
               com.spire.presentation.packages.sprauca recoveredValue71 = recoveredValue70;
               com.spire.presentation.packages.sprww recoveredValue72 = ((com.spire.presentation.packages.sprauca)(recoveredValue70)).spr_u2591__u21A0_();
               java.util.Iterator recoveredValue73 = ((java.lang.Iterable)(recoveredValue72)).iterator();
               java.util.Iterator recoveredValue74 = recoveredValue73;
               looprecoveredValue75: while (true) {
                  boolean recoveredValue76 = ((java.util.Iterator)(recoveredValue74)).hasNext();
                  if ((recoveredValue76 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.lang.Object recoveredValue77 = ((java.util.Iterator)(recoveredValue74)).next();
                     com.spire.presentation.packages.sprjuca recoveredValue78 = (com.spire.presentation.packages.sprjuca)((java.lang.Object)(recoveredValue77));
                     com.spire.presentation.packages.sprjuca recoveredValue79 = recoveredValue78;
                     java.lang.Object recoveredValue80 = null;
                     com.spire.presentation.packages.sprhuca recoveredValue81 = ((com.spire.presentation.packages.sprjuca)(recoveredValue79)).spr_u257A__u215A_();
                     byte[] recoveredValue82 = ((com.spire.presentation.packages.sprhuca)(recoveredValue81)).spr_u2509__u21A0_();
                     if (recoveredValue82 == null) {
                        com.spire.presentation.packages.sprhuca recoveredValue83 = ((com.spire.presentation.packages.sprjuca)(recoveredValue79)).spr_u257A__u215A_();
                        com.spire.presentation.packages.sprww recoveredValue84 = ((com.spire.presentation.packages.sprpba)(recoveredValue3)).spr_u2521__u2026_((com.spire.presentation.packages.sprqca)(recoveredValue83));
                        com.spire.presentation.packages.sprww recoveredValue85 = recoveredValue84;
                        com.spire.presentation.packages.sprtca recoveredValue86 = ((com.spire.presentation.packages.sprww)(recoveredValue84)).iterator();
                        com.spire.presentation.packages.sprtca recoveredValue87 = recoveredValue86;
                        boolean recoveredValue88 = ((com.spire.presentation.packages.sprtca)(recoveredValue86)).hasNext();
                        java.lang.Object recoveredValue89 = ((com.spire.presentation.packages.sprtca)(recoveredValue86)).next();
                        com.spire.presentation.packages.sprfxca recoveredValue90 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue89));
                        com.spire.presentation.packages.sprfxca recoveredValue91 = recoveredValue90;
                        boolean recoveredValue92 = ((com.spire.presentation.packages.sprjuca)(recoveredValue79)).spr_u2122__u215B_((com.spire.presentation.packages.sprfxca)(recoveredValue91));
                        if ((recoveredValue92 ? 1 : 0) != 0) {
                           continue looprecoveredValue75;
                        } else {
                           com.spire.presentation.packages.sprlcia recoveredValue96 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("o\u000bP\u0004J\fBEU\fA\u000bG\u0011S\u0017C"))))));
                           throw recoveredValue96;
                        }
                     } else {
                        com.spire.presentation.packages.sprhuca recoveredValue97 = ((com.spire.presentation.packages.sprjuca)(recoveredValue79)).spr_u257A__u215A_();
                        com.spire.presentation.packages.sprgzha recoveredValue98 = com.spire.presentation.packages.sprmzca.spr_u21C6__u215B_((com.spire.presentation.packages.sprhuca)(recoveredValue97));
                        com.spire.presentation.packages.sprgzha recoveredValue99 = recoveredValue98;
                        java.util.ArrayList recoveredValue101 = new java.util.ArrayList();
                        java.util.ArrayList recoveredValue102 = recoveredValue101;
                        com.spire.presentation.packages.sprww recoveredValue103 = ((com.spire.presentation.packages.sprpba)(recoveredValue3)).spr_u2521__u2026_((com.spire.presentation.packages.sprqca)(null));
                        java.util.Iterator recoveredValue104 = ((java.lang.Iterable)(recoveredValue103)).iterator();
                        java.util.Iterator recoveredValue105 = recoveredValue104;
                        looprecoveredValue106: while (true) {
                           boolean recoveredValue107 = ((java.util.Iterator)(recoveredValue105)).hasNext();
                           if ((recoveredValue107 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprwvn recoveredValue108 = com.spire.presentation.packages.sprwvn.spr_u2503__u2510_((java.util.List)(recoveredValue102));
                              com.spire.presentation.packages.sprwvn recoveredValue109 = recoveredValue108;
                              com.spire.presentation.packages.sprtca recoveredValue110 = ((com.spire.presentation.packages.sprww)(recoveredValue108)).iterator();
                              com.spire.presentation.packages.sprtca recoveredValue111 = recoveredValue110;
                              boolean recoveredValue112 = ((com.spire.presentation.packages.sprtca)(recoveredValue110)).hasNext();
                              java.lang.Object recoveredValue113 = ((com.spire.presentation.packages.sprtca)(recoveredValue110)).next();
                              com.spire.presentation.packages.sprfxca recoveredValue114 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue113));
                              com.spire.presentation.packages.sprfxca recoveredValue115 = recoveredValue114;
                              boolean recoveredValue116 = ((com.spire.presentation.packages.sprjuca)(recoveredValue79)).spr_u2122__u215B_((com.spire.presentation.packages.sprfxca)(recoveredValue115));
                              if ((recoveredValue116 ? 1 : 0) != 0) {
                                 continue looprecoveredValue75;
                              } else {
                                 com.spire.presentation.packages.sprlcia recoveredValue120 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("o\u000bP\u0004J\fBEU\fA\u000bG\u0011S\u0017C"))))));
                                 throw recoveredValue120;
                              }
                           } else {
                              java.lang.Object recoveredValue121 = ((java.util.Iterator)(recoveredValue105)).next();
                              com.spire.presentation.packages.sprfxca recoveredValue122 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue121));
                              com.spire.presentation.packages.sprfxca recoveredValue123 = recoveredValue122;
                              com.spire.presentation.packages.spraxda recoveredValue126 = new com.spire.presentation.packages.spraxda((byte[])((((com.spire.presentation.packages.sprfxca)(recoveredValue123)).spr_u2018_())));
                              byte[] recoveredValue127 = com.spire.presentation.packages.sprtaia.spr_u250C__u222E__uFEFF__u2014_((com.spire.presentation.packages.spraxda)(recoveredValue126));
                              java.lang.String recoveredValue128 = com.spire.presentation.packages.sprtaia.spr_u2121__u215A_((byte[])(recoveredValue127), (boolean)(((0 & 1) != 0)));
                              java.lang.Object recoveredValue129 = ((com.spire.presentation.packages.sprgzha)(recoveredValue99)).spr_u2540_();
                              java.lang.String recoveredValue130 = (java.lang.String)((java.lang.Object)(recoveredValue129));
                              boolean recoveredValue131 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue128), (java.lang.String)(recoveredValue130));
                              if ((recoveredValue131 ? 1 : 0) == 0) {
                                 continue looprecoveredValue106;
                              } else {
                                 boolean recoveredValue132 = ((java.util.List)(recoveredValue102)).add((java.lang.Object)(recoveredValue123));
                                 continue looprecoveredValue106;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               java.util.ArrayList recoveredValue134 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue135 = recoveredValue134;
               java.util.Iterator recoveredValue136 = ((java.lang.Iterable)(arg0)).iterator();
               java.util.Iterator recoveredValue137 = recoveredValue136;
               java.util.Iterator recoveredValue138 = (java.util.Iterator)(recoveredValue136);
               looprecoveredValue139: while (true) {
                  boolean recoveredValue140 = ((java.util.Iterator)(recoveredValue138)).hasNext();
                  if ((recoveredValue140 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprww recoveredValue141 = ((com.spire.presentation.packages.sprpba)(recoveredValue3)).spr_u2521__u2026_((com.spire.presentation.packages.sprqca)(null));
                     java.util.Iterator recoveredValue142 = ((java.lang.Iterable)(recoveredValue141)).iterator();
                     java.util.Iterator recoveredValue143 = recoveredValue142;
                     java.util.Iterator recoveredValue144 = (java.util.Iterator)(recoveredValue142);
                     looprecoveredValue145: while (true) {
                        boolean recoveredValue146 = ((java.util.Iterator)(recoveredValue144)).hasNext();
                        if ((recoveredValue146 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprntca recoveredValue149 = new com.spire.presentation.packages.sprntca((com.spire.presentation.packages.sprww)((com.spire.presentation.packages.sprwvn.spr_u2503__u2510_((java.util.List)(recoveredValue135)))));
                           com.spire.presentation.packages.sprntca recoveredValue150 = recoveredValue149;
                           com.spire.presentation.packages.sprewca recoveredValue151 = ((com.spire.presentation.packages.sprtaia)(this)).spr_u2020_;
                           com.spire.presentation.packages.sprauca recoveredValue152 = ((com.spire.presentation.packages.sprewca)(recoveredValue151)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprauca recoveredValue153 = recoveredValue152;
                           com.spire.presentation.packages.sprww recoveredValue154 = ((com.spire.presentation.packages.sprauca)(recoveredValue152)).spr_u2591__u21A0_();
                           java.util.Iterator recoveredValue155 = ((java.lang.Iterable)(recoveredValue154)).iterator();
                           java.util.Iterator recoveredValue156 = recoveredValue155;
                           looprecoveredValue157: while (true) {
                              boolean recoveredValue158 = ((java.util.Iterator)(recoveredValue156)).hasNext();
                              if ((recoveredValue158 ? 1 : 0) == 0) {
                                 return;
                              } else {
                                 java.lang.Object recoveredValue159 = ((java.util.Iterator)(recoveredValue156)).next();
                                 com.spire.presentation.packages.sprjuca recoveredValue160 = (com.spire.presentation.packages.sprjuca)((java.lang.Object)(recoveredValue159));
                                 com.spire.presentation.packages.sprjuca recoveredValue161 = recoveredValue160;
                                 java.lang.Object recoveredValue162 = null;
                                 com.spire.presentation.packages.sprhuca recoveredValue163 = ((com.spire.presentation.packages.sprjuca)(recoveredValue161)).spr_u257A__u215A_();
                                 byte[] recoveredValue164 = ((com.spire.presentation.packages.sprhuca)(recoveredValue163)).spr_u2509__u21A0_();
                                 if (recoveredValue164 == null) {
                                    com.spire.presentation.packages.sprhuca recoveredValue165 = ((com.spire.presentation.packages.sprjuca)(recoveredValue161)).spr_u257A__u215A_();
                                    com.spire.presentation.packages.sprww recoveredValue166 = ((com.spire.presentation.packages.sprpba)(recoveredValue150)).spr_u2521__u2026_((com.spire.presentation.packages.sprqca)(recoveredValue165));
                                    com.spire.presentation.packages.sprww recoveredValue167 = recoveredValue166;
                                    com.spire.presentation.packages.sprtca recoveredValue168 = ((com.spire.presentation.packages.sprww)(recoveredValue166)).iterator();
                                    com.spire.presentation.packages.sprtca recoveredValue169 = recoveredValue168;
                                    boolean recoveredValue170 = ((com.spire.presentation.packages.sprtca)(recoveredValue168)).hasNext();
                                    java.lang.Object recoveredValue171 = ((com.spire.presentation.packages.sprtca)(recoveredValue168)).next();
                                    com.spire.presentation.packages.sprfxca recoveredValue172 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue171));
                                    com.spire.presentation.packages.sprfxca recoveredValue173 = recoveredValue172;
                                    boolean recoveredValue174 = ((com.spire.presentation.packages.sprjuca)(recoveredValue161)).spr_u2122__u215B_((com.spire.presentation.packages.sprfxca)(recoveredValue173));
                                    if ((recoveredValue174 ? 1 : 0) != 0) {
                                       continue looprecoveredValue157;
                                    } else {
                                       com.spire.presentation.packages.sprlcia recoveredValue178 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("o\u000bP\u0004J\fBEU\fA\u000bG\u0011S\u0017C"))))));
                                       throw recoveredValue178;
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprhuca recoveredValue179 = ((com.spire.presentation.packages.sprjuca)(recoveredValue161)).spr_u257A__u215A_();
                                    com.spire.presentation.packages.sprgzha recoveredValue180 = com.spire.presentation.packages.sprmzca.spr_u21C6__u215B_((com.spire.presentation.packages.sprhuca)(recoveredValue179));
                                    com.spire.presentation.packages.sprgzha recoveredValue181 = recoveredValue180;
                                    java.util.ArrayList recoveredValue183 = new java.util.ArrayList();
                                    java.util.ArrayList recoveredValue184 = recoveredValue183;
                                    com.spire.presentation.packages.sprww recoveredValue185 = ((com.spire.presentation.packages.sprpba)(recoveredValue150)).spr_u2521__u2026_((com.spire.presentation.packages.sprqca)(null));
                                    java.util.Iterator recoveredValue186 = ((java.lang.Iterable)(recoveredValue185)).iterator();
                                    java.util.Iterator recoveredValue187 = recoveredValue186;
                                    looprecoveredValue188: while (true) {
                                       boolean recoveredValue189 = ((java.util.Iterator)(recoveredValue187)).hasNext();
                                       if ((recoveredValue189 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sprwvn recoveredValue190 = com.spire.presentation.packages.sprwvn.spr_u2503__u2510_((java.util.List)(recoveredValue184));
                                          com.spire.presentation.packages.sprwvn recoveredValue191 = recoveredValue190;
                                          com.spire.presentation.packages.sprtca recoveredValue192 = ((com.spire.presentation.packages.sprww)(recoveredValue190)).iterator();
                                          com.spire.presentation.packages.sprtca recoveredValue193 = recoveredValue192;
                                          boolean recoveredValue194 = ((com.spire.presentation.packages.sprtca)(recoveredValue192)).hasNext();
                                          java.lang.Object recoveredValue195 = ((com.spire.presentation.packages.sprtca)(recoveredValue192)).next();
                                          com.spire.presentation.packages.sprfxca recoveredValue196 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue195));
                                          com.spire.presentation.packages.sprfxca recoveredValue197 = recoveredValue196;
                                          boolean recoveredValue198 = ((com.spire.presentation.packages.sprjuca)(recoveredValue161)).spr_u2122__u215B_((com.spire.presentation.packages.sprfxca)(recoveredValue197));
                                          if ((recoveredValue198 ? 1 : 0) != 0) {
                                             continue looprecoveredValue157;
                                          } else {
                                             com.spire.presentation.packages.sprlcia recoveredValue202 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(("o\u000bP\u0004J\fBEU\fA\u000bG\u0011S\u0017C"))))));
                                             throw recoveredValue202;
                                          }
                                       } else {
                                          java.lang.Object recoveredValue203 = ((java.util.Iterator)(recoveredValue187)).next();
                                          com.spire.presentation.packages.sprfxca recoveredValue204 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue203));
                                          com.spire.presentation.packages.sprfxca recoveredValue205 = recoveredValue204;
                                          com.spire.presentation.packages.spraxda recoveredValue208 = new com.spire.presentation.packages.spraxda((byte[])((((com.spire.presentation.packages.sprfxca)(recoveredValue205)).spr_u2018_())));
                                          byte[] recoveredValue209 = com.spire.presentation.packages.sprtaia.spr_u250C__u222E__uFEFF__u2014_((com.spire.presentation.packages.spraxda)(recoveredValue208));
                                          java.lang.String recoveredValue210 = com.spire.presentation.packages.sprtaia.spr_u2121__u215A_((byte[])(recoveredValue209), (boolean)(((0 & 1) != 0)));
                                          java.lang.Object recoveredValue211 = ((com.spire.presentation.packages.sprgzha)(recoveredValue181)).spr_u2540_();
                                          java.lang.String recoveredValue212 = (java.lang.String)((java.lang.Object)(recoveredValue211));
                                          boolean recoveredValue213 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue210), (java.lang.String)(recoveredValue212));
                                          if ((recoveredValue213 ? 1 : 0) == 0) {
                                             continue looprecoveredValue188;
                                          } else {
                                             boolean recoveredValue214 = ((java.util.List)(recoveredValue184)).add((java.lang.Object)(recoveredValue205));
                                             continue looprecoveredValue188;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue215 = ((java.util.Iterator)(recoveredValue143)).next();
                           com.spire.presentation.packages.sprfxca recoveredValue216 = (com.spire.presentation.packages.sprfxca)((java.lang.Object)(recoveredValue215));
                           com.spire.presentation.packages.sprfxca recoveredValue217 = recoveredValue216;
                           boolean recoveredValue218 = ((java.util.List)(recoveredValue135)).add((java.lang.Object)(recoveredValue217));
                           java.util.Iterator recoveredValue219 = (java.util.Iterator)(recoveredValue143);
                           recoveredValue144 = recoveredValue219;
                           continue looprecoveredValue145;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue220 = ((java.util.Iterator)(recoveredValue137)).next();
                     com.spire.presentation.packages.spritha recoveredValue221 = (com.spire.presentation.packages.spritha)((java.lang.Object)(recoveredValue220));
                     com.spire.presentation.packages.spritha recoveredValue222 = recoveredValue221;
                     com.spire.presentation.packages.sprfxca recoveredValue223 = com.spire.presentation.packages.sprmzca.spr_u2026__u215B_((com.spire.presentation.packages.sprezha)(recoveredValue222));
                     boolean recoveredValue224 = ((java.util.List)(recoveredValue135)).add((java.lang.Object)(recoveredValue223));
                     java.util.Iterator recoveredValue225 = (java.util.Iterator)(recoveredValue137);
                     recoveredValue138 = recoveredValue225;
                     continue looprecoveredValue139;
                  }
               }
            }
         }
      } catch (java.lang.Exception recoveredValue226) {
         com.spire.presentation.packages.sprlcia recoveredValue229 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((java.lang.Exception)(recoveredValue226)).getMessage())));
         throw recoveredValue229;
      }
   }
}
