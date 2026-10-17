package com.spire.presentation.packages;

import com.spire.presentation.TextHighLightingOptions;
import java.util.HashSet;
import java.util.Set;

@sprtea
public final class sprxdaa implements sprcda {
   private char spr_u203C_;
   private sprsdaa spr_u201D_;
   private String spr_u2031_;

   @Override
   public void spr_u2476__u2122_/* $VF was: spr⑶™ */(sprwnaa sprwnaa, sprqwq sprqwq, sprnbaa sprnbaa) throws sprogaa, sprieaa, sprqrz {
      if (sprnbaa.spr_u232D__u25D0_/* $VF was: spr⌭◐ */() == 2) {
         if (this.spr_u2031_ == null) {
            throw new sprogaa(
               sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "&\u0006\u0016\u0010\u0003\r\u0010\u001c\u0016\fS\u0004\u001c\u000f\u001a\u000bS\n\u0001\t\u001d\u000b\u001bH^H\u0006\u0006\u0016\u0010\u0003\r\u0010\u001c\u0016\fS\t\u0010\u000b\u0016\u0006\u0007H\u0015\u0007\u0006\u0006\u0017H\u001a\u0006S%2<;H\u001e\u0007\u0017\r"
               )
            );
         }

         this.spr_u2515__u25CD_/* $VF was: spr┕◍ */(sprwnaa, sprqwq, sprnbaa);
      } else {
         this.spr_u2534__u25CD_/* $VF was: spr┴◍ */(sprwnaa, sprqwq, sprnbaa);
      }
   }

   public sprxdaa(sprsdaa sprsdaa, char i, String s) {
      this.spr_u201D_ = sprsdaa;
      this.spr_u203C_ = (char)i;
      this.spr_u2031_ = s;
   }

   public sprxdaa(sprsdaa sprsdaa) {
      this(sprsdaa, '\u0000', null);
   }

   public void spr_u2515__u25CD_/* $VF was: spr┕◍ */(sprwnaa sprwnaa, sprqwq sprqwq, sprnbaa sprnbaa) throws sprogaa, sprieaa, sprqrz {
      sprvrx a = sprnbaa.spr_u2538__u2022_/* $VF was: spr┸• */()[0].spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */();
      if (sprnbaa.spr_u2538__u2022_/* $VF was: spr┸• */().length == 2) {
         a = sprnbaa.spr_u2538__u2022_/* $VF was: spr┸• */()[1].spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */();
      }

      int i = 0;
      if (this.spr_u201D_ != null && a.size() == 1) {
         sprmtz sprmtz = (sprmtz)a.get(0);
         int[] aint = new int[1];
         boolean flag = true;
         aint[0] = 2;
         String ax;
         if (sprmtz.spr_u2449__u25CF_/* $VF was: spr⑉● */(aint)
            && (ax = ((spreuz)((sprmtz)a.get(0)).spr_u2530__u25D0_/* $VF was: spr┰◐ */(2)).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).length() == 1) {
            if (sprnbaa.spr_u2247__u25D0_/* $VF was: spr≇◐ */()
                  .spr_u2440__u00A7_/* $VF was: spr⑀§ */()
                  .equals(TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0011\u0002\u0015\u0014\u0002\u0013"))
               && ((sprnbaa)sprnbaa.spr_u2538__u2022_/* $VF was: spr┸• */()[0].spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */().get(0))
                  .spr_u2247__u25D0_/* $VF was: spr≇◐ */()
                  .spr_u2440__u00A7_/* $VF was: spr⑀§ */()
                  .equals(sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u0001\u0014\u0000\u0007\t\u0001\u001a\u001c\u001f"))) {
               sprqwq axx;
               sprwnaa.spr_u258F__u25CD_/* $VF was: spr▏◍ */(
                  axx = sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwq, TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\b\u0011\u0002\u0015")), ax
               );
               sprwnaa.spr_u251D__u25CD_/* $VF was: spr┝◍ */(axx, "→");
               ((sprqwq)axx.spr_u215D__u253A_/* $VF was: spr⅝┺ */())
                  .spr_uFE3C__u253B_/* $VF was: spr︼┻ */(sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u001c\u0001\r\u0007\u000b\u001b\u0011"), "false");
               return;
            }

            i = this.spr_u201D_.spr_u251B__u25CD_/* $VF was: spr┛◍ */(ax.charAt(0));
         }
      }

      if (i != 0) {
         sprwnaa.spr_u258F__u25CD_/* $VF was: spr▏◍ */(sprqwq, sprpkja.spr_u2339__u2444__uFEFF__u2014_/* $VF was: spr⌹⑄﻿— */(Character.valueOf((char)i)));
      } else {
         sprqwq sprqwqx = sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwq, this.spr_u2031_);
         Set set = new HashSet();
         this.spr_u2158__u25CF_/* $VF was: spr⅘● */(set);
         sprwnaa sprwnaax;
         if (this.spr_u2031_.equals(TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\b\u0011\u0002\u0015"))
            && !set.contains(sprnbaa.spr_u2247__u25D0_/* $VF was: spr≇◐ */().spr_u2440__u00A7_/* $VF was: spr⑀§ */())) {
            sprwnaax = sprwnaa;
            sprqwqx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("accent", "true");
         } else {
            if (this.spr_u2031_.equals(sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u001d\u001d\f\u0016\u001a")) && this.spr_u203C_ != '_') {
               sprqwqx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(
                  TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0004\u0004\u0002\t\u0013\u0012\t\u0003\u0002\u0015"), "true"
               );
            }

            sprwnaax = sprwnaa;
         }

         sprwnaax.spr_u2447__u25CD_/* $VF was: spr⑇◍ */(sprqwqx, a);
         if (sprnbaa.spr_u2538__u2022_/* $VF was: spr┸• */().length == 2) {
            sprwnaa.spr_u251D__u25CD_/* $VF was: spr┝◍ */(sprqwqx, sprwnaa.spr_u2155__u25CF_/* $VF was: spr⅕● */(sprnbaa.spr_u2538__u2022_/* $VF was: spr┸• */()[0]));
         } else {
            sprwnaa.spr_u251D__u25CD_/* $VF was: spr┝◍ */(sprqwqx, sprpkja.spr_u2339__u2444__uFEFF__u2014_/* $VF was: spr⌹⑄﻿— */(this.spr_u203C_));
         }
      }
   }

   public void spr_u2534__u25CD_/* $VF was: spr┴◍ */(sprwnaa sprwnaa, sprqwq sprqwq, sprnbaa sprnbaa) throws sprqrz {
      sprvrx a;
      if ((a = sprnbaa.spr_u2538__u2022_/* $VF was: spr┸• */()[0].spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */()).size() == 1 && ((sprmtz)a.get(0)).spr_u2583_/* $VF was: spr▃ */() != 7) {
         sprhiaa sprhiaax = sprhiaa.spr_u2020_;
         Object[] aobject1 = new Object[0];
         boolean flag1 = true;
         sprwnaa.spr_u25D1__u25CF_/* $VF was: spr◑● */(sprqwq, sprnbaa, sprhiaax, aobject1);
      } else {
         String s = a.size() == 0 ? null : ((sprmtz)a.get(0)).spr_u25D0__u25D0_/* $VF was: spr◐◐ */().spr_u2578__u2505_/* $VF was: spr╸┅ */();
         if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
            sprhiaa sprhiaaxx = sprhiaa.spr_u21AE_;
            Object[] aobject = new Object[0];
            boolean flag = true;
            sprwnaa.spr_u25D1__u25CF_/* $VF was: spr◑● */(sprqwq, sprnbaa, sprhiaaxx, aobject);
         } else {
            int i = s.charAt(0);
            char ax;
            if ((ax = this.spr_u201D_.spr_u2584__u25CF_/* $VF was: spr▄● */((char)i)) != 0) {
               String s1 = ax + s.substring(1, 1 + (s.length() - 1)).toString();
               sprwnaa.spr_u2122__u25CF_/* $VF was: spr™● */(sprqwq, s1, false);
            } else {
               sprhiaa sprhiaa = com.spire.presentation.packages.sprhiaa.spr_u00A7_;
               Object[] aobject2 = new Object[1];
               boolean flag2 = true;
               aobject2[0] = sprpkja.spr_u2339__u2444__uFEFF__u2014_/* $VF was: spr⌹⑄﻿— */(Character.valueOf((char)i));
               sprwnaa.spr_u25D1__u25CF_/* $VF was: spr◑● */(sprqwq, sprnbaa, sprhiaa, aobject2);
            }
         }
      }
   }

   private void spr_u2158__u25CF_(java.util.Set<java.lang.String> arg0) {
      java.lang.String recoveredValue0 = "\b\u0011\u0002\u0015\u0005\u0015\u0006\u0004\u0002";
      java.lang.String recoveredValue1 = com.spire.presentation.TextHighLightingOptions.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      boolean recoveredValue2 = ((java.util.Set)(arg0)).add((java.lang.Object)(recoveredValue1));
      java.lang.String recoveredValue3 = "\u0007\u0005\r\u0001\u001b\u0016\u001c";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprdiaa.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      boolean recoveredValue5 = ((java.util.Set)(arg0)).add((java.lang.Object)(recoveredValue4));
      return;
   }
}
