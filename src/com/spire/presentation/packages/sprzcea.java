package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.imageio.stream.ImageOutputStream;

public class sprzcea extends sprbnea {
   private HashMap<String, Integer> spr_u201D_;
   private final List<sprwkea> spr_u2031_ = new ArrayList<>();

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\"B$\\\u0006^9Cp\u0017=E#C>R$\rj"))
         .append(this.spr_u2020_.size())
         .append(spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("/-z9z95|"))
         .append(this.spr_u2031_.size())
         .toString();
   }

   public List<sprwkea> spr_u2530__u2013__uFEFF__u2014_/* $VF was: spr┰–﻿— */(sprwkea sprwkea) {
      return sprafea.spr_u257B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╻﻿—﻿— */(this.spr_u2031_, new sprajea(this, sprwkea));
   }

   public sprwkea spr_u3028__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr〨﻿—﻿— */(String s, boolean i) {
      return this.spr_u233B__u2013__uFEFF__u2014_/* $VF was: spr⌻–﻿— */(s, null, (boolean)i);
   }

   public boolean spr_u258E__u2013__uFEFF__u2014_/* $VF was: spr▎–﻿— */(sprwkea sprwkea) {
      return this.spr_u2031_.remove(sprwkea);
   }

   public boolean spr_u2534__u2013__uFEFF__u2014_/* $VF was: spr┴–﻿— */(sprwkea sprwkea) {
      this.spr_u2031_.add(sprwkea);
      return true;
   }

   public List<? extends sprwkea> spr_u257C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╼﻿—﻿— */(String s, String s1) {
      return spr_u2026__u00AC__uFEFF__u2014_/* $VF was: spr…¬﻿— */(this.spr_u2031_, s, s1);
   }

   public List<sprwkea> spr_u00AC__u00AC__uFEFF__u2014_/* $VF was: spr¬¬﻿— */() {
      return this.spr_u2031_;
   }

   public sprwkea spr_u2592__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▒﻿—﻿— */(String s) {
      return this.spr_u3028__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr〨﻿—﻿— */(s, false);
   }

   public List<? extends sprwkea> spr_u2444__u2013__uFEFF__u2014_/* $VF was: spr⑄–﻿— */(String s) {
      return this.spr_u257C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╼﻿—﻿— */(s, null);
   }

   public sprwkea spr_u233B__u2013__uFEFF__u2014_/* $VF was: spr⌻–﻿— */(String s, String s1, boolean i) {
      List list;
      if ((list = this.spr_u257C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╼﻿—﻿— */(s, s1)).isEmpty()) {
         return null;
      } else if (list.size() <= 1 || !i && ((sprwkea)list.get(0)).spr_u3180__u2013__uFEFF__u2014_/* $VF was: sprㆀ–﻿— */()) {
         return (sprwkea)list.get(list.size() - 1);
      } else {
         throw new sprseea(new StringBuilder().insert(0, sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("B$R2G/T>R.\u0017'B&C#G&RjT\"B$\\9\u0017#Sw")).append(s).toString());
      }
   }

   public int spr_u250F__u2013__uFEFF__u2014_(javax.imageio.stream.ImageOutputStream arg0, int arg1) {
      int recoveredValue0 = 0;
      java.util.List recoveredValue1 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u2031_;
      java.util.Iterator recoveredValue2 = ((java.util.List)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue0);
      java.util.Iterator recoveredValue5 = (java.util.Iterator)(recoveredValue2);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return (int)(recoveredValue4);
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprwkea recoveredValue9 = (com.spire.presentation.packages.sprwkea)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprwkea recoveredValue10 = recoveredValue9;
            boolean recoveredValue11 = com.spire.presentation.packages.sprzcea.spr_u25A2__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue9), (int)(arg1));
            if ((recoveredValue11 ? 1 : 0) != 0) {
               java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
               boolean recoveredValue13 = com.spire.presentation.packages.sprafea.spr_u258F__u2013__uFEFF__u2014_((java.lang.String)(recoveredValue12));
               if ((recoveredValue13 ? 1 : 0) == 0) {
                  java.util.HashMap recoveredValue14 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                  java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                  boolean recoveredValue16 = ((java.util.HashMap)(recoveredValue14)).containsKey((java.lang.Object)(recoveredValue15));
                  if ((recoveredValue16 ? 1 : 0) == 0) {
                     ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg0));
                     java.util.List recoveredValue17 = ((com.spire.presentation.packages.sprbnea)(this)).spr_u2020_;
                     boolean recoveredValue18 = ((java.util.List)(recoveredValue17)).add((java.lang.Object)(recoveredValue10));
                     java.util.HashMap recoveredValue19 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                     java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                     java.util.HashMap recoveredValue21 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                     java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                     boolean recoveredValue23 = ((java.util.HashMap)(recoveredValue21)).containsKey((java.lang.Object)(recoveredValue22));
                     if ((recoveredValue23 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue24 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue25 = ((java.util.HashMap)(recoveredValue19)).put((java.lang.Object)(recoveredValue20), (java.lang.Object)(recoveredValue24));
                        int recoveredValue26 = recoveredValue4 + (1);
                        ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u222B__u2013__uFEFF__u2014_((int)(arg1));
                        ((java.util.Iterator)(recoveredValue3)).remove();
                        int recoveredValue27 = (int)(recoveredValue26);
                        java.util.Iterator recoveredValue28 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue4 = recoveredValue27;
                        recoveredValue5 = recoveredValue28;
                        continue looprecoveredValue6;
                     } else {
                        java.util.HashMap recoveredValue29 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                        java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                        java.lang.Object recoveredValue31 = ((java.util.HashMap)(recoveredValue29)).get((java.lang.Object)(recoveredValue30));
                        java.lang.Integer recoveredValue32 = (java.lang.Integer)((java.lang.Object)(recoveredValue31));
                        int recoveredValue33 = ((java.lang.Integer)(recoveredValue32)).intValue();
                        int recoveredValue34 = (recoveredValue33 + 1);
                        java.lang.Integer recoveredValue35 = java.lang.Integer.valueOf((int)(recoveredValue34));
                        java.lang.Object recoveredValue36 = ((java.util.HashMap)(recoveredValue19)).put((java.lang.Object)(recoveredValue20), (java.lang.Object)(recoveredValue35));
                        int recoveredValue37 = recoveredValue4 + (1);
                        ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u222B__u2013__uFEFF__u2014_((int)(arg1));
                        ((java.util.Iterator)(recoveredValue3)).remove();
                        int recoveredValue38 = (int)(recoveredValue37);
                        java.util.Iterator recoveredValue39 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue4 = recoveredValue38;
                        recoveredValue5 = recoveredValue39;
                        continue looprecoveredValue6;
                     }
                  } else {
                     boolean recoveredValue40 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u3180__u2013__uFEFF__u2014_();
                     if (!((recoveredValue40 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprvhea recoveredValue49 = new com.spire.presentation.packages.sprvhea((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spryxg.spr_u2156__u201C_((java.lang.String)(("k)\u007f0f?n(j8/?g)a7/8`9||a3{|n0c3x|b)c(f,c95|"))))))))).append((java.lang.Object)(recoveredValue10))))).toString())));
                        throw recoveredValue49;
                     }
                     ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg0));
                     java.util.List recoveredValue50 = ((com.spire.presentation.packages.sprbnea)(this)).spr_u2020_;
                     boolean recoveredValue51 = ((java.util.List)(recoveredValue50)).add((java.lang.Object)(recoveredValue10));
                     java.util.HashMap recoveredValue52 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                     java.lang.String recoveredValue53 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                     java.util.HashMap recoveredValue54 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                     java.lang.String recoveredValue55 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                     boolean recoveredValue56 = ((java.util.HashMap)(recoveredValue54)).containsKey((java.lang.Object)(recoveredValue55));
                     if ((recoveredValue56 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue57 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue58 = ((java.util.HashMap)(recoveredValue52)).put((java.lang.Object)(recoveredValue53), (java.lang.Object)(recoveredValue57));
                        int recoveredValue59 = recoveredValue4 + (1);
                        ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u222B__u2013__uFEFF__u2014_((int)(arg1));
                        ((java.util.Iterator)(recoveredValue3)).remove();
                        int recoveredValue60 = (int)(recoveredValue59);
                        java.util.Iterator recoveredValue61 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue4 = recoveredValue60;
                        recoveredValue5 = recoveredValue61;
                        continue looprecoveredValue6;
                     } else {
                        java.util.HashMap recoveredValue62 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                        java.lang.String recoveredValue63 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                        java.lang.Object recoveredValue64 = ((java.util.HashMap)(recoveredValue62)).get((java.lang.Object)(recoveredValue63));
                        java.lang.Integer recoveredValue65 = (java.lang.Integer)((java.lang.Object)(recoveredValue64));
                        int recoveredValue66 = ((java.lang.Integer)(recoveredValue65)).intValue();
                        int recoveredValue67 = (recoveredValue66 + 1);
                        java.lang.Integer recoveredValue68 = java.lang.Integer.valueOf((int)(recoveredValue67));
                        java.lang.Object recoveredValue69 = ((java.util.HashMap)(recoveredValue52)).put((java.lang.Object)(recoveredValue53), (java.lang.Object)(recoveredValue68));
                        int recoveredValue70 = recoveredValue4 + (1);
                        ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u222B__u2013__uFEFF__u2014_((int)(arg1));
                        ((java.util.Iterator)(recoveredValue3)).remove();
                        int recoveredValue71 = (int)(recoveredValue70);
                        java.util.Iterator recoveredValue72 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue4 = recoveredValue71;
                        recoveredValue5 = recoveredValue72;
                        continue looprecoveredValue6;
                     }
                  }
               } else {
                  java.lang.String recoveredValue73 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                  java.lang.String recoveredValue74 = "PLTE";
                  boolean recoveredValue75 = ((java.lang.String)(recoveredValue73)).equals((java.lang.Object)(recoveredValue74));
                  if (!((recoveredValue75 ? 1 : 0) != 0)) {
                     com.spire.presentation.packages.sprvhea recoveredValue84 = new com.spire.presentation.packages.sprvhea((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprysha.spr_u2156__u201C_((java.lang.String)(("U+SjT\"B$\\jF?R?R.\rj"))))))))).append((java.lang.Object)(recoveredValue10))))).toString())));
                     throw recoveredValue84;
                  }
                  java.util.HashMap recoveredValue85 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                  java.lang.String recoveredValue86 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                  boolean recoveredValue87 = ((java.util.HashMap)(recoveredValue85)).containsKey((java.lang.Object)(recoveredValue86));
                  if ((recoveredValue87 ? 1 : 0) == 0) {
                     ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg0));
                     java.util.List recoveredValue88 = ((com.spire.presentation.packages.sprbnea)(this)).spr_u2020_;
                     boolean recoveredValue89 = ((java.util.List)(recoveredValue88)).add((java.lang.Object)(recoveredValue10));
                     java.util.HashMap recoveredValue90 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                     java.lang.String recoveredValue91 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                     java.util.HashMap recoveredValue92 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                     java.lang.String recoveredValue93 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                     boolean recoveredValue94 = ((java.util.HashMap)(recoveredValue92)).containsKey((java.lang.Object)(recoveredValue93));
                     if ((recoveredValue94 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue95 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue96 = ((java.util.HashMap)(recoveredValue90)).put((java.lang.Object)(recoveredValue91), (java.lang.Object)(recoveredValue95));
                        int recoveredValue97 = recoveredValue4 + (1);
                        ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u222B__u2013__uFEFF__u2014_((int)(arg1));
                        ((java.util.Iterator)(recoveredValue3)).remove();
                        int recoveredValue98 = (int)(recoveredValue97);
                        java.util.Iterator recoveredValue99 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue4 = recoveredValue98;
                        recoveredValue5 = recoveredValue99;
                        continue looprecoveredValue6;
                     } else {
                        java.util.HashMap recoveredValue100 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                        java.lang.String recoveredValue101 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                        java.lang.Object recoveredValue102 = ((java.util.HashMap)(recoveredValue100)).get((java.lang.Object)(recoveredValue101));
                        java.lang.Integer recoveredValue103 = (java.lang.Integer)((java.lang.Object)(recoveredValue102));
                        int recoveredValue104 = ((java.lang.Integer)(recoveredValue103)).intValue();
                        int recoveredValue105 = (recoveredValue104 + 1);
                        java.lang.Integer recoveredValue106 = java.lang.Integer.valueOf((int)(recoveredValue105));
                        java.lang.Object recoveredValue107 = ((java.util.HashMap)(recoveredValue90)).put((java.lang.Object)(recoveredValue91), (java.lang.Object)(recoveredValue106));
                        int recoveredValue108 = recoveredValue4 + (1);
                        ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u222B__u2013__uFEFF__u2014_((int)(arg1));
                        ((java.util.Iterator)(recoveredValue3)).remove();
                        int recoveredValue109 = (int)(recoveredValue108);
                        java.util.Iterator recoveredValue110 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue4 = recoveredValue109;
                        recoveredValue5 = recoveredValue110;
                        continue looprecoveredValue6;
                     }
                  } else {
                     boolean recoveredValue111 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u3180__u2013__uFEFF__u2014_();
                     if (!((recoveredValue111 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprvhea recoveredValue120 = new com.spire.presentation.packages.sprvhea((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spryxg.spr_u2156__u201C_((java.lang.String)(("k)\u007f0f?n(j8/?g)a7/8`9||a3{|n0c3x|b)c(f,c95|"))))))))).append((java.lang.Object)(recoveredValue10))))).toString())));
                        throw recoveredValue120;
                     }
                     ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2543__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(arg0));
                     java.util.List recoveredValue121 = ((com.spire.presentation.packages.sprbnea)(this)).spr_u2020_;
                     boolean recoveredValue122 = ((java.util.List)(recoveredValue121)).add((java.lang.Object)(recoveredValue10));
                     java.util.HashMap recoveredValue123 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                     java.lang.String recoveredValue124 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                     java.util.HashMap recoveredValue125 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                     java.lang.String recoveredValue126 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                     boolean recoveredValue127 = ((java.util.HashMap)(recoveredValue125)).containsKey((java.lang.Object)(recoveredValue126));
                     if ((recoveredValue127 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue128 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue129 = ((java.util.HashMap)(recoveredValue123)).put((java.lang.Object)(recoveredValue124), (java.lang.Object)(recoveredValue128));
                        int recoveredValue130 = recoveredValue4 + (1);
                        ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u222B__u2013__uFEFF__u2014_((int)(arg1));
                        ((java.util.Iterator)(recoveredValue3)).remove();
                        int recoveredValue131 = (int)(recoveredValue130);
                        java.util.Iterator recoveredValue132 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue4 = recoveredValue131;
                        recoveredValue5 = recoveredValue132;
                        continue looprecoveredValue6;
                     } else {
                        java.util.HashMap recoveredValue133 = ((com.spire.presentation.packages.sprzcea)(this)).spr_u201D_;
                        java.lang.String recoveredValue134 = ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u2020_;
                        java.lang.Object recoveredValue135 = ((java.util.HashMap)(recoveredValue133)).get((java.lang.Object)(recoveredValue134));
                        java.lang.Integer recoveredValue136 = (java.lang.Integer)((java.lang.Object)(recoveredValue135));
                        int recoveredValue137 = ((java.lang.Integer)(recoveredValue136)).intValue();
                        int recoveredValue138 = (recoveredValue137 + 1);
                        java.lang.Integer recoveredValue139 = java.lang.Integer.valueOf((int)(recoveredValue138));
                        java.lang.Object recoveredValue140 = ((java.util.HashMap)(recoveredValue123)).put((java.lang.Object)(recoveredValue124), (java.lang.Object)(recoveredValue139));
                        int recoveredValue141 = recoveredValue4 + (1);
                        ((com.spire.presentation.packages.sprwkea)(recoveredValue10)).spr_u222B__u2013__uFEFF__u2014_((int)(arg1));
                        ((java.util.Iterator)(recoveredValue3)).remove();
                        int recoveredValue142 = (int)(recoveredValue141);
                        java.util.Iterator recoveredValue143 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue4 = recoveredValue142;
                        recoveredValue5 = recoveredValue143;
                        continue looprecoveredValue6;
                     }
                  }
               }
            } else {
               int recoveredValue144 = (int)(recoveredValue4);
               java.util.Iterator recoveredValue145 = (java.util.Iterator)(recoveredValue3);
               recoveredValue4 = recoveredValue144;
               recoveredValue5 = recoveredValue145;
               continue looprecoveredValue6;
            }
         }
      }
   }

   @Override
   public String spr_u257E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╾﻿—﻿— */() {
      StringBuilder stringbuilder;
      (stringbuilder = new StringBuilder(this.toString())).append(sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0017\u001dE#C>R$\r@"));
      Iterator iterator = this.spr_u2020_.iterator();
      Iterator iterator1 = iterator;

      while (iterator1.hasNext()) {
         sprwkea sprwkeax = (sprwkea)iterator.next();
         iterator1 = iterator;
         stringbuilder.append(sprwkeax)
            .append(
               new StringBuilder().insert(0, spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("|Ha")).append(sprwkeax.spr_u2580__u2013__uFEFF__u2014_/* $VF was: spr▀–﻿— */()).append("\n").toString()
            );
      }

      if (!this.spr_u2031_.isEmpty()) {
         stringbuilder.append(sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("jf?R?R.\r@"));
         iterator = this.spr_u2031_.iterator();
         iterator1 = iterator;

         while (iterator1.hasNext()) {
            sprwkea sprwkea = (sprwkea)iterator.next();
            iterator1 = iterator;
            stringbuilder.append(sprwkea).append("\n");
         }
      }

      return stringbuilder.toString();
   }

   public sprzcea(sprndea sprndea) {
      super(sprndea);
      this.spr_u201D_ = new HashMap<>();
   }

   private static boolean spr_u25A2__uFEFF__u2014__uFEFF__u2014_(com.spire.presentation.packages.sprwkea arg0, int arg1) {
      if (!(arg1 != 2)) {
         java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2020_;
         java.lang.String recoveredValue1 = "PLTE";
         boolean recoveredValue2 = ((java.lang.String)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
         return recoveredValue2;
      }
      int recoveredValue3 = (arg1 % 2);
      if (!(recoveredValue3 != 0)) {
         com.spire.presentation.packages.sprvhea recoveredValue7 = new com.spire.presentation.packages.sprvhea((java.lang.String)((com.spire.presentation.packages.spryxg.spr_u2156__u201C_((java.lang.String)(("m=k|l4z2d|h.`)\u007fc"))))));
         throw recoveredValue7;
      }
      com.spire.presentation.packages.sprtfea recoveredValue8 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u215B__uFEFF__u2014__uFEFF__u2014_();
      boolean recoveredValue9 = ((com.spire.presentation.packages.sprtfea)(recoveredValue8)).spr_u2578__uFEFF__u2014__uFEFF__u2014_();
      if ((recoveredValue9 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprtfea recoveredValue10 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u215B__uFEFF__u2014__uFEFF__u2014_();
         boolean recoveredValue11 = ((com.spire.presentation.packages.sprtfea)(recoveredValue10)).spr_u2021__u2013__uFEFF__u2014_();
         if ((recoveredValue11 ? 1 : 0) == 0) {
            int recoveredValue12 = 5;
            int recoveredValue13 = 1;
            int recoveredValue14 = recoveredValue12;
            boolean recoveredValue15 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2588__u2013__uFEFF__u2014_();
            if ((recoveredValue15 ? 1 : 0) == 0) {
               boolean recoveredValue16 = com.spire.presentation.packages.sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(arg0));
               if ((recoveredValue16 ? 1 : 0) == 0) {
                  if (!(arg1 != recoveredValue14)) {
                     return ((1 & 1) != 0);
                  }
                  if (arg1 <= recoveredValue14) {
                     return ((0 & 1) != 0);
                  } else {
                     if (!(arg1 > recoveredValue12)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               } else {
                  int recoveredValue17 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                  if (recoveredValue17 <= 0) {
                     if (!(arg1 != recoveredValue14)) {
                        return ((1 & 1) != 0);
                     }
                     if (arg1 <= recoveredValue14) {
                        return ((0 & 1) != 0);
                     } else {
                        if (!(arg1 > recoveredValue12)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  } else {
                     int recoveredValue18 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                     int recoveredValue19 = recoveredValue18;
                     if (!(arg1 != recoveredValue19)) {
                        return ((1 & 1) != 0);
                     }
                     if (arg1 <= recoveredValue19) {
                        return ((0 & 1) != 0);
                     } else {
                        if (!(arg1 > recoveredValue12)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  }
               }
            } else {
               int recoveredValue20 = recoveredValue13;
               boolean recoveredValue21 = com.spire.presentation.packages.sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(arg0));
               if ((recoveredValue21 ? 1 : 0) == 0) {
                  if (!(arg1 != recoveredValue20)) {
                     return ((1 & 1) != 0);
                  }
                  if (arg1 <= recoveredValue20) {
                     return ((0 & 1) != 0);
                  } else {
                     if (!(arg1 > recoveredValue12)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               } else {
                  int recoveredValue22 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                  if (recoveredValue22 <= 0) {
                     if (!(arg1 != recoveredValue20)) {
                        return ((1 & 1) != 0);
                     }
                     if (arg1 <= recoveredValue20) {
                        return ((0 & 1) != 0);
                     } else {
                        if (!(arg1 > recoveredValue12)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  } else {
                     int recoveredValue23 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                     int recoveredValue24 = recoveredValue23;
                     if (!(arg1 != recoveredValue24)) {
                        return ((1 & 1) != 0);
                     }
                     if (arg1 <= recoveredValue24) {
                        return ((0 & 1) != 0);
                     } else {
                        if (!(arg1 > recoveredValue12)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  }
               }
            }
         } else {
            int recoveredValue25 = 3;
            com.spire.presentation.packages.sprtfea recoveredValue26 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u215B__uFEFF__u2014__uFEFF__u2014_();
            boolean recoveredValue27 = ((com.spire.presentation.packages.sprtfea)(recoveredValue26)).spr_u2159__u2013__uFEFF__u2014_();
            if ((recoveredValue27 ? 1 : 0) == 0) {
               int recoveredValue28 = 1;
               int recoveredValue29 = recoveredValue25;
               boolean recoveredValue30 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2588__u2013__uFEFF__u2014_();
               if ((recoveredValue30 ? 1 : 0) == 0) {
                  boolean recoveredValue31 = com.spire.presentation.packages.sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(arg0));
                  if ((recoveredValue31 ? 1 : 0) == 0) {
                     if (!(arg1 != recoveredValue29)) {
                        return ((1 & 1) != 0);
                     }
                     if (arg1 <= recoveredValue29) {
                        return ((0 & 1) != 0);
                     } else {
                        if (!(arg1 > recoveredValue25)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  } else {
                     int recoveredValue32 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                     if (recoveredValue32 <= 0) {
                        if (!(arg1 != recoveredValue29)) {
                           return ((1 & 1) != 0);
                        }
                        if (arg1 <= recoveredValue29) {
                           return ((0 & 1) != 0);
                        } else {
                           if (!(arg1 > recoveredValue25)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     } else {
                        int recoveredValue33 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                        int recoveredValue34 = recoveredValue33;
                        if (!(arg1 != recoveredValue34)) {
                           return ((1 & 1) != 0);
                        }
                        if (arg1 <= recoveredValue34) {
                           return ((0 & 1) != 0);
                        } else {
                           if (!(arg1 > recoveredValue25)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               } else {
                  int recoveredValue35 = recoveredValue28;
                  boolean recoveredValue36 = com.spire.presentation.packages.sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(arg0));
                  if ((recoveredValue36 ? 1 : 0) == 0) {
                     if (!(arg1 != recoveredValue35)) {
                        return ((1 & 1) != 0);
                     }
                     if (arg1 <= recoveredValue35) {
                        return ((0 & 1) != 0);
                     } else {
                        if (!(arg1 > recoveredValue25)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  } else {
                     int recoveredValue37 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                     if (recoveredValue37 <= 0) {
                        if (!(arg1 != recoveredValue35)) {
                           return ((1 & 1) != 0);
                        }
                        if (arg1 <= recoveredValue35) {
                           return ((0 & 1) != 0);
                        } else {
                           if (!(arg1 > recoveredValue25)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     } else {
                        int recoveredValue38 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                        int recoveredValue39 = recoveredValue38;
                        if (!(arg1 != recoveredValue39)) {
                           return ((1 & 1) != 0);
                        }
                        if (arg1 <= recoveredValue39) {
                           return ((0 & 1) != 0);
                        } else {
                           if (!(arg1 > recoveredValue25)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               }
            } else {
               int recoveredValue40 = 3;
               int recoveredValue41 = recoveredValue25;
               boolean recoveredValue42 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2588__u2013__uFEFF__u2014_();
               if ((recoveredValue42 ? 1 : 0) == 0) {
                  boolean recoveredValue43 = com.spire.presentation.packages.sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(arg0));
                  if ((recoveredValue43 ? 1 : 0) == 0) {
                     if (!(arg1 != recoveredValue41)) {
                        return ((1 & 1) != 0);
                     }
                     if (arg1 <= recoveredValue41) {
                        return ((0 & 1) != 0);
                     } else {
                        if (!(arg1 > recoveredValue25)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  } else {
                     int recoveredValue44 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                     if (recoveredValue44 <= 0) {
                        if (!(arg1 != recoveredValue41)) {
                           return ((1 & 1) != 0);
                        }
                        if (arg1 <= recoveredValue41) {
                           return ((0 & 1) != 0);
                        } else {
                           if (!(arg1 > recoveredValue25)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     } else {
                        int recoveredValue45 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                        int recoveredValue46 = recoveredValue45;
                        if (!(arg1 != recoveredValue46)) {
                           return ((1 & 1) != 0);
                        }
                        if (arg1 <= recoveredValue46) {
                           return ((0 & 1) != 0);
                        } else {
                           if (!(arg1 > recoveredValue25)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               } else {
                  int recoveredValue47 = recoveredValue40;
                  boolean recoveredValue48 = com.spire.presentation.packages.sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(arg0));
                  if ((recoveredValue48 ? 1 : 0) == 0) {
                     if (!(arg1 != recoveredValue47)) {
                        return ((1 & 1) != 0);
                     }
                     if (arg1 <= recoveredValue47) {
                        return ((0 & 1) != 0);
                     } else {
                        if (!(arg1 > recoveredValue25)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  } else {
                     int recoveredValue49 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                     if (recoveredValue49 <= 0) {
                        if (!(arg1 != recoveredValue47)) {
                           return ((1 & 1) != 0);
                        }
                        if (arg1 <= recoveredValue47) {
                           return ((0 & 1) != 0);
                        } else {
                           if (!(arg1 > recoveredValue25)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     } else {
                        int recoveredValue50 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                        int recoveredValue51 = recoveredValue50;
                        if (!(arg1 != recoveredValue51)) {
                           return ((1 & 1) != 0);
                        }
                        if (arg1 <= recoveredValue51) {
                           return ((0 & 1) != 0);
                        } else {
                           if (!(arg1 > recoveredValue25)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue52 = 1;
         int recoveredValue53 = 1;
         int recoveredValue54 = recoveredValue52;
         boolean recoveredValue55 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2588__u2013__uFEFF__u2014_();
         if ((recoveredValue55 ? 1 : 0) == 0) {
            boolean recoveredValue56 = com.spire.presentation.packages.sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(arg0));
            if ((recoveredValue56 ? 1 : 0) == 0) {
               if (!(arg1 != recoveredValue54)) {
                  return ((1 & 1) != 0);
               }
               if (arg1 <= recoveredValue54) {
                  return ((0 & 1) != 0);
               } else {
                  if (!(arg1 > recoveredValue52)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            } else {
               int recoveredValue57 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
               if (recoveredValue57 <= 0) {
                  if (!(arg1 != recoveredValue54)) {
                     return ((1 & 1) != 0);
                  }
                  if (arg1 <= recoveredValue54) {
                     return ((0 & 1) != 0);
                  } else {
                     if (!(arg1 > recoveredValue52)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               } else {
                  int recoveredValue58 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                  int recoveredValue59 = recoveredValue58;
                  if (!(arg1 != recoveredValue59)) {
                     return ((1 & 1) != 0);
                  }
                  if (arg1 <= recoveredValue59) {
                     return ((0 & 1) != 0);
                  } else {
                     if (!(arg1 > recoveredValue52)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               }
            }
         } else {
            int recoveredValue60 = recoveredValue53;
            boolean recoveredValue61 = com.spire.presentation.packages.sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(arg0));
            if ((recoveredValue61 ? 1 : 0) == 0) {
               if (!(arg1 != recoveredValue60)) {
                  return ((1 & 1) != 0);
               }
               if (arg1 <= recoveredValue60) {
                  return ((0 & 1) != 0);
               } else {
                  if (!(arg1 > recoveredValue52)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            } else {
               int recoveredValue62 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
               if (recoveredValue62 <= 0) {
                  if (!(arg1 != recoveredValue60)) {
                     return ((1 & 1) != 0);
                  }
                  if (arg1 <= recoveredValue60) {
                     return ((0 & 1) != 0);
                  } else {
                     if (!(arg1 > recoveredValue52)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               } else {
                  int recoveredValue63 = ((com.spire.presentation.packages.sprwkea)(arg0)).spr_u2580__u2013__uFEFF__u2014_();
                  int recoveredValue64 = recoveredValue63;
                  if (!(arg1 != recoveredValue64)) {
                     return ((1 & 1) != 0);
                  }
                  if (arg1 <= recoveredValue64) {
                     return ((0 & 1) != 0);
                  } else {
                     if (!(arg1 > recoveredValue52)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               }
            }
         }
      }
   }
}
