package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Iterator;

public class sprxwca extends spryuca {
   private final String spr_u2026_;
   private final boolean spr_u203C_;
   private final byte[] spr_u201D_;
   private final sproje spr_u2031_;

   public void spr_u257C__u2018_/* $VF was: spr╼‘ */(sprhgb sprhgb) {
      if (!this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */().equals(this.spr_u2031_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u2046_/* $VF was: spr⁆ */())) {
         throw new sprsbda(
            sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(\u0001\u001c\u0006\u001a\u001c\u000e\u001a\u001eH\u001a\u0004\u001c\u0007\t\u0001\u000f\u0000\u0016H\u0014\u0006[+\u001e\u001a\u000f\u0001\u001d\u0001\u0018\t\u000f\r7\u0001\b\u001c[\f\u0014\r\bH\u0015\u0007\u000fH\u0016\t\u000f\u000b\u0013H/\n\b+\u001e\u001a\u000f$\u0012\u001b\u000fF"
            )
         );
      }

      sprta sprta;
      (sprta = spreada.spr_u06E9__u2444_/* $VF was: spr۩⑄ */(this.spr_u00A7__u2159_/* $VF was: spr§⅙ */())).spr_u2510_/* $VF was: spr┐ */(false, sprhgb);
      byte[] abyte = this.spr_u258F__u2159_/* $VF was: spr▏⅙ */();
      sprta.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      if (!sprta.spr_u2505_/* $VF was: spr┅ */(this.spr_u2046_/* $VF was: spr⁆ */())) {
         throw new sprnvca(sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("B}M\u000fe@d\\!An[!Yd]hIx\u000fvFuG!\\t_qChJe\u000fqZcChL!DdV/"));
      }
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public byte[] spr_u2582__u2158_/* $VF was: spr▂⅘ */() {
      return sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(this.spr_u201D_);
   }

   public byte[] spr_u258F__u2159_/* $VF was: spr▏⅙ */() {
      try {
         return this.spr_u2031_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (Exception exception) {
         throw new sprsbda(exception.toString());
      }
   }

   public String spr_u00A7__u2159_/* $VF was: spr§⅙ */() {
      return this.spr_u2026_;
   }

   public sprgtja spr_u21C6__u21A0_/* $VF was: spr⇆↠ */() {
      return sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(this.spr_u2031_.spr_u21C6__u21A0_/* $VF was: spr⇆↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */());
   }

   public sprrbda spr_u215B__u21AE_/* $VF was: spr⅛↮ */(BigInteger biginteger) {
      Enumeration enumeration = this.spr_u2031_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();
      spruib spruib = this.spr_u2541__u2159_/* $VF was: spr╁⅙ */();

      for (Enumeration enumeration1 = enumeration; enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         sprege sprege = (sprege)enumeration.nextElement();
         sprrbda sprrbda = new sprrbda(sprege, this.spr_u203C_, spruib);
         if (biginteger.equals(sprege.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2540_/* $VF was: spr╀ */())) {
            return sprrbda;
         }

         spruib = sprrbda.spr_u222C__u21AE_/* $VF was: spr∬↮ */();
      }

      return null;
   }

   public sprxwca(sproje sproje) {
      this.spr_u2031_ = sproje;

      try {
         this.spr_u2026_ = sprscda.spr_u2529__u2042_/* $VF was: spr┩⁂ */(sproje.spr_u2518__u203B_/* $VF was: spr┘※ */());
         sprxwca sprxwca;
         if (sproje.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */() != null) {
            sprxwca = this;
            this.spr_u201D_ = sproje.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */().spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         } else {
            sprxwca = this;
            this.spr_u201D_ = null;
         }

         this.spr_u203C_ = this.spr_u2554__u2159_/* $VF was: spr╔⅙ */();
      } catch (Exception exception) {
         throw new sprsbda(
            new StringBuilder()
               .insert(0, sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("8:7H\u0018\u0007\u0015\u001c\u001e\u0006\u000f\u001b[\u0001\u0015\u001e\u001a\u0004\u0012\fAH"))
               .append(exception)
               .toString()
         );
      }
   }

   public spruib spr_u2541__u2159_/* $VF was: spr╁⅙ */() {
      return spruib.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2022_/* $VF was: spr• */());
   }

   @Override
   public String toString() {
      sprghha sprghha = new sprghha();
      String s = sprkeda.spr_u2031_;
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000fWJs\\h@o\u0015!"))
         .spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(this.spr_u201D_/* $VF was: spr” */())
         .spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("H[H[H[H[H[H[H2\u001b\b\u001d\u001e\u001a?&AH"))
         .spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(this.spr_u2541__u2159_/* $VF was: spr╁⅙ */())
         .spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u000f!\u000f!\u000f!\u000f!\u000fUGh\\!ZqK`[d\u0015!"))
         .spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u21C6__u21A0_/* $VF was: spr⇆↠ */()))
         .spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("H[H[H[H[H[&\u001e\u0010\u000fH\u000e\u0018\u001f\t\u000f\rAH"))
         .spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(this.spr_u250B__u21A0_/* $VF was: spr┋↠ */())
         .spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u000fRFfA`[t]d\u000f@Cf@sFuGl\u0015!"))
         .spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u00A7__u2159_/* $VF was: spr§⅙ */())
         .spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
      byte[] abyte = this.spr_u2046_/* $VF was: spr⁆ */();
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("H[H[H[H[H[H[;\u0012\u000f\u0015\t\u000f\u001d\t\rAH"));
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprvxca.spr_u2510__u201D_/* $VF was: spr┐” */(abyte, 0, 20)).spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
      byte b0 = 20;

      for (byte b1 = b0; b1 < abyte.length; b1 = b0) {
         int i = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(20, abyte.length - b0);
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!"));
         String s1 = sprvxca.spr_u2510__u201D_/* $VF was: spr┐” */(abyte, b0, i);
         b0 += 20;
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s1).spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
      }

      sprude sprude;
      sprtzd[] asprtzd1;
      if ((sprude = com.spire.presentation.packages.sprude.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */())) != null
         && (asprtzd1 = sprude.spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */()).length > 0) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("H[H[H[H[H[H>\u0010\u000f\r\u0015\u001b\u0012\u0007\u0015\u001bAH"))
            .spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
         sprtzd[] asprtzd = asprtzd1;
         int j = asprtzd.length;

         int k;
         for (int l = k = 0; l < j; l = ++k) {
            sprtzd sprtzd = asprtzd[k];
            sprfje sprfje;
            if ((sprfje = sprude.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd)).spr_u2540_/* $VF was: spr╀ */() != null) {
               sprvva sprvva = spradda.spr_u252E__u2159_/* $VF was: spr┮⅙ */(sprfje.spr_u2540_/* $VF was: spr╀ */());
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(
                     sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000f!\u000fb]h[hL`C)")
                  )
                  .spr_u257E__u21C7__uFEFF__u2014_/* $VF was: spr╾⇇﻿— */(sprfje.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .spr_u253F__u2523_/* $VF was: spr┿┣ */(sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("RH"));

               try {
                  if (sprtzd.equals(sprude.spr_u00AC_)) {
                     sprghha.spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(new spraee(sprwre.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */()))
                        .spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
                  } else if (sprtzd.equals(sprude.spr_u2021_)) {
                     sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(
                           new StringBuilder()
                              .insert(0, sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m`\\d\u000fB}M\u0015!"))
                              .append(new spraee(sprwre.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */()))
                              .toString()
                        )
                        .spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
                  } else if (sprtzd.equals(sprude.spr_u2031_)) {
                     sprghha.spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(sprnge.spr_u2531__u201C_/* $VF was: spr┱“ */((sprbne)sprvva)).spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
                  } else if (sprtzd.equals(sprude.spr_u00AE_)) {
                     sprghha.spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(sprefe.spr_u2531__u201C_/* $VF was: spr┱“ */((sprbne)sprvva)).spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
                  } else if (sprtzd.equals(sprude.spr_u21A0_)) {
                     sprghha.spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(sprefe.spr_u2531__u201C_/* $VF was: spr┱“ */((sprbne)sprvva)).spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
                  } else {
                     sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                     sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\r\t\u0017\u001d\u001eHFH"))
                        .spr_u253F__u2523_/* $VF was: spr┿┣ */(sprcje.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprvva))
                        .spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
                  }
               } catch (RuntimeException runtimeexception) {
                  sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!Y`CtJ!\u0012!"))
                     .spr_u253F__u2523_/* $VF was: spr┿┣ */(sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("BQBQB"))
                     .spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
               }
            } else {
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
            }
         }
      }

      spraka spraka;
      if ((spraka = this.spr_u06E9__u21AE_/* $VF was: spr۩↮ */()) != null) {
         Iterator iterator;
         Iterator iterator1 = iterator = spraka.iterator();

         while (iterator1.hasNext()) {
            sprrbda sprrbda = (sprrbda)iterator.next();
            iterator1 = iterator;
            sprghha.spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(sprrbda);
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
         }
      }

      return sprghha.toString();
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      sprxwca sprxwca;
      return (sprxwca = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprxwca.class)) == null ? false : this.spr_u2031_.equals(sprxwca.spr_u2031_);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      try {
         return this.spr_u2031_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (Exception exception) {
         throw new sprsbda(exception.toString());
      }
   }

   @Override
   public sprude spr_u2513__u2159_/* $VF was: spr┓⅙ */() {
      return this.spr_u201D_/* $VF was: spr” */() == 2 ? sprude.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) : null;
   }

   public boolean spr_u251B__u2159_/* $VF was: spr┛⅙ */(sprfxca sprfxca) {
      sprege[] asprege;
      if ((asprege = this.spr_u2031_.spr_u06E9__u21AE_/* $VF was: spr۩↮ */()) != null) {
         BigInteger biginteger = sprfxca.spr_u00AC_/* $VF was: spr¬ */();

         int i;
         for (int j = i = 0; j < asprege.length; j = ++i) {
            if (asprege[i].spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2540_/* $VF was: spr╀ */().equals(biginteger)) {
               return true;
            }
         }
      }

      return false;
   }

   public sprecda spr_u250B__u21A0_/* $VF was: spr┋↠ */() {
      return this.spr_u2031_.spr_u250B__u21A0_/* $VF was: spr┋↠ */() == null
         ? null
         : new sprecda(sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(this.spr_u2031_.spr_u250B__u21A0_/* $VF was: spr┋↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */()).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public String spr_u257F__u2159_/* $VF was: spr╿⅙ */() {
      return this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u2517__u21C6_/* $VF was: spr┗⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public com.spire.presentation.packages.spraka spr_u06E9__u21AE_() {
      com.spire.presentation.packages.spraka recoveredValue0 = this.spr_u2538__u2159_();
      com.spire.presentation.packages.spraka recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.spraka)(recoveredValue0)).size();
      if (recoveredValue2 <= 0) {
         return (com.spire.presentation.packages.spraka)(null);
      } else {
         return (com.spire.presentation.packages.spraka)(recoveredValue1);
      }
   }

   public boolean spr_u2554__u2159_/* $VF was: spr╔⅙ */() {
      sprxue sprxue = this.spr_u2530__u2018_/* $VF was: spr┰‘ */(sprude.spr_u2031_);
      boolean flag = false;

      try {
         if (sprxue != null) {
            flag = sprnge.spr_u2531__u201C_/* $VF was: spr┱“ */(spradda.spr_u252E__u2159_/* $VF was: spr┮⅙ */(sprxue)).spr_u258A__u21AE_/* $VF was: spr▊↮ */();
         }

         return flag;
      } catch (RuntimeException runtimeexception) {
         throw new sprsbda(
            new StringBuilder().insert(0, sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("jyLd_uFnA!]dNeFoH!fr\\tFoHEFr[sFcZuFnAQ@hAu")).append(runtimeexception).toString()
         );
      }
   }

   private com.spire.presentation.packages.spraka spr_u2538__u2159_() {
      com.spire.presentation.packages.spruvca recoveredValue1 = new com.spire.presentation.packages.spruvca();
      com.spire.presentation.packages.spruvca recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sproje recoveredValue3 = ((com.spire.presentation.packages.sprxwca)(this)).spr_u2031_;
      java.util.Enumeration recoveredValue4 = ((com.spire.presentation.packages.sproje)(recoveredValue3)).spr_u2524__u21AE_();
      java.util.Enumeration recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.spruib recoveredValue6 = ((com.spire.presentation.packages.sprxwca)(this)).spr_u2541__u2159_();
      com.spire.presentation.packages.spruib recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.spruib recoveredValue8 = (com.spire.presentation.packages.spruib)(recoveredValue7);
      java.util.Enumeration recoveredValue9 = (java.util.Enumeration)(recoveredValue5);
      looprecoveredValue10: while (true) {
         boolean recoveredValue11 = ((java.util.Enumeration)(recoveredValue9)).hasMoreElements();
         if ((recoveredValue11 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.spraka)(recoveredValue2);
         } else {
            java.lang.Object recoveredValue12 = ((java.util.Enumeration)(recoveredValue5)).nextElement();
            com.spire.presentation.packages.sprege recoveredValue13 = (com.spire.presentation.packages.sprege)(recoveredValue12);
            com.spire.presentation.packages.sprege recoveredValue14 = recoveredValue13;
            com.spire.presentation.packages.sprrbda recoveredValue17 = new com.spire.presentation.packages.sprrbda((com.spire.presentation.packages.sprege)(recoveredValue14), (boolean)((((com.spire.presentation.packages.sprxwca)(this)).spr_u203C_)), (com.spire.presentation.packages.spruib)(recoveredValue8));
            com.spire.presentation.packages.sprrbda recoveredValue18 = recoveredValue17;
            ((com.spire.presentation.packages.spraka)(recoveredValue2)).spr_u2122__u00AC_((java.lang.Object)(recoveredValue18));
            com.spire.presentation.packages.spruib recoveredValue19 = ((com.spire.presentation.packages.sprrbda)(recoveredValue18)).spr_u222C__u21AE_();
            com.spire.presentation.packages.spruib recoveredValue20 = recoveredValue19;
            com.spire.presentation.packages.spruib recoveredValue21 = (com.spire.presentation.packages.spruib)(recoveredValue20);
            java.util.Enumeration recoveredValue22 = (java.util.Enumeration)(recoveredValue5);
            recoveredValue8 = recoveredValue21;
            recoveredValue9 = recoveredValue22;
            continue looprecoveredValue10;
         }
      }
   }
}
