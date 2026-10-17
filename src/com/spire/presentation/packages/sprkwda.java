package com.spire.presentation.packages;

import java.util.Iterator;

public class sprkwda {
   private boolean spr_u00B6_;
   private sprpyda spr_u201C_;
   private byte spr_u2018_;
   private sprwvn spr_u2020_;
   private boolean spr_u2026_;
   private sprbrda spr_u203C_;
   private String spr_u201D_;
   private sprfaea spr_u2031_;

   public boolean spr_u2556__u215D_/* $VF was: spr╖⅝ */(sprcxda sprcxda) {
      if (sprcxda == null) {
         return false;
      }

      sprkbia sprkbia;
      (sprkbia = new sprkbia(sprcxda)).spr_u2500__u215F_/* $VF was: spr─⅟ */(this.spr_u201D_);
      spryhda spryhda = com.spire.presentation.packages.spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(this.spr_u201D_);
      byte[] abyte = this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */();
      byte[] abyte1 = null;
      byte[] abyte2;
      if (this.spr_u00B6_) {
         sprosda sprosdax = new sprosda((byte)49);
         Iterator iterator;
         Iterator iterator1 = iterator = this.spr_u2031_.spr_u252D__u21C6_/* $VF was: spr┭⇆ */().iterator();

         while (iterator1.hasNext()) {
            sprosda sprosdax__local32_21 = (sprosda)iterator.next();
            iterator1 = iterator;
            sprosdax__local32_21.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprosdax__local32_21);
         }

         abyte2 = abyte1 = spryhda.spr_u2518__u215C_/* $VF was: spr┘⅜ */(sprosdax.spr_u00A7__u00AC_/* $VF was: spr§¬ */());
      } else {
         abyte2 = abyte1 = spryhda.spr_u2518__u215C_/* $VF was: spr┘⅜ */(this.spr_u203C_.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u2540_/* $VF was: spr╀ */());
      }

      return abyte2 != null && abyte != null ? sprkbia.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte) : false;
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public sprkwda() {
      this.spr_u2018_ = 1;
      this.spr_u203C_ = new sprbrda();
      this.spr_u201C_ = new sprpyda();
      this.spr_u2020_ = new sprwvn();
      this.spr_u2031_ = new sprfaea();
      this.spr_u00B6_ = true;
      this.spr_u2026_ = false;
   }

   public sprfaea spr_u224B__u215E_/* $VF was: spr≋⅞ */() {
      return this.spr_u2031_;
   }

   public sprpyda spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      return this.spr_u201C_;
   }

   public String spr_u258A__u215C_/* $VF was: spr▊⅜ */() {
      return this.spr_u201D_;
   }

   public byte spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2018_;
   }

   public sprbrda spr_u2583__u21A0_/* $VF was: spr▃↠ */() {
      return this.spr_u203C_;
   }

   public void spr_u2524__u215F_/* $VF was: spr┤⅟ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public sprkwda(sprosda sprosda) {
      if (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 48 || sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u2593__u00AC_/* $VF was: spr▓¬ */() < 4) {
         throw new sprquha(sprylaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\\}Sg[o\u0012X[l\\nVOS\u007fS"));
      }

      if (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 2) {
         throw new sprquha(sprmzn.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0003z\f`\u0004hMz\b~\u001ee\u0002b"));
      }

      this.spr_u2018_ = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u2540_/* $VF was: spr╀ */()[0];
      this.spr_u203C_ = new sprbrda(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(2));
      int i = 3;
      this.spr_u201C_ = new sprpyda();
      if ((sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() & 255) == 160) {
         int j;
         for (int i1 = j = 0; i1 < sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = j) {
            sprpyda sprpyda = this.spr_u201C_;
            sprosda sprosdax = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u232C__u00A9_/* $VF was: spr⌬© */(j);
            j++;
            sprpyda.spr_u2594__u215C_/* $VF was: spr▔⅜ */(new spraxda(sprosdax.spr_u00A7__u00AC_/* $VF was: spr§¬ */()));
         }

         i++;
      }

      this.spr_u2020_ = new sprwvn();
      if ((sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() & 255) == 161) {
         int k;
         for (int l = k = 0; l < sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = k) {
            this.spr_u2020_
               .spr_u3028__u00AC_/* $VF was: spr〨¬ */(
                  sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u232C__u00A9_/* $VF was: spr⌬© */(k++).spr_u00A7__u00AC_/* $VF was: spr§¬ */()
               );
         }

         i++;
      }

      sprkwda sprkwda;
      if (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         this.spr_u2031_ = new sprfaea(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(i));
         sprkwda = this;
      } else {
         this.spr_u2031_ = new sprfaea();
         sprkwda = this;
      }

      if (sprkwda.spr_u2031_.spr_u258A__u215C_/* $VF was: spr▊⅜ */() != null) {
         this.spr_u2444__u215F_/* $VF was: spr⑄⅟ */(this.spr_u2515__u215F_/* $VF was: spr┕⅟ */(this.spr_u2031_.spr_u258A__u215C_/* $VF was: spr▊⅜ */()));
      }

      this.spr_u00B6_ = this.spr_u2031_.spr_u252D__u21C6_/* $VF was: spr┭⇆ */().size() > 0;
   }

   public void spr_u2444__u215F_/* $VF was: spr⑄⅟ */(String s) {
      this.spr_u201D_ = s;
      this.spr_u2031_.spr_u2444__u215F_/* $VF was: spr⑄⅟ */(s);
   }

   public boolean spr_u25A2__u215E_/* $VF was: spr▢⅞ */() {
      return this.spr_u00B6_;
   }

   public sprwvn spr_u2521__u21C7_/* $VF was: spr┡⇇ */() {
      return this.spr_u2020_;
   }

   public sprosda spr_u257A__u215D_/* $VF was: spr╺⅝ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */();
   }

   public sprosda spr_u2026__u215E_/* $VF was: spr…⅞ */() {
      sprosda sprosdaxxxx = new sprosda((byte)48);
      byte[] abyte4 = new byte[1];
      boolean flag = true;
      abyte4[0] = this.spr_u2018_;
      byte[] abyte = abyte4;
      sprosdaxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)2, abyte));
      sprosda sprosdax = sprosdaxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)49));
      if (this.spr_u201D_ != null) {
         String s = sprheia.spr_u2546__u222D__uFEFF__u2014_/* $VF was: spr╆∭﻿— */(this.spr_u201D_);
         sprosdax.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprrrda.spr_u257D__u215E_/* $VF was: spr╽⅞ */(s));
      }

      sprosda sprosdaxx = this.spr_u203C_.spr_u250F__u215E_/* $VF was: spr┏⅞ */();
      sprosdaxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprosdaxx);
      if (!this.spr_u2026_ && this.spr_u201D_ != null) {
         sprkwda sprkwda;
         if (this.spr_u00B6_) {
            sprosda sprosdaxxx = sprrrda.spr_u233B__u215F_/* $VF was: spr⌻⅟ */("1.2.840.113549.1.9.3", sprosdaxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
            this.spr_u2031_.spr_u252D__u21C6_/* $VF was: spr┭⇆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprosdaxxx);
            sprkwda = this;
            byte[] abyte1 = spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(this.spr_u201D_)
               .spr_u2518__u215C_/* $VF was: spr┘⅜ */(sprosdaxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(1).spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u2540_/* $VF was: spr╀ */());
            sprosda sprosdaxxxx__local177_21 = new sprosda((byte)48);
            sprosda sprosdaxxxxx = sprrrda.spr_u233B__u215F_/* $VF was: spr⌻⅟ */(
               "1.2.840.113549.1.9.4", sprosdaxxxx__local177_21.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)4, abyte1))
            );
            this.spr_u2031_.spr_u252D__u21C6_/* $VF was: spr┭⇆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprosdaxxxxx);
         } else {
            sprwrha sprwrha;
            sprwrha sprwrhax = sprwrha = new sprwrha(this.spr_u2031_.spr_u2447_/* $VF was: spr⑇ */());
            sprkwda = this;
            sprwrhax.spr_u2500__u215F_/* $VF was: spr─⅟ */(this.spr_u201D_);
            byte[] abyte2 = spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(this.spr_u201D_)
               .spr_u2518__u215C_/* $VF was: spr┘⅜ */(sprosdaxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(1).spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u2540_/* $VF was: spr╀ */());
            this.spr_u2031_.spr_u2588__u2511_/* $VF was: spr█┑ */(sprwrha.spr_uFE3B__u215E_/* $VF was: spr︻⅞ */(abyte2));
         }

         sprkwda.spr_u2026_ = true;
      }

      if (this.spr_u201C_.size() > 0) {
         sprosda sprosdaxxx = sprosdaxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)-96));
         Iterator iterator;
         Iterator iterator2 = iterator = this.spr_u201C_.iterator();

         while (iterator2.hasNext()) {
            spraxda spraxda = (spraxda)iterator.next();
            iterator2 = iterator;
            sprosdaxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda(spraxda.spr_u2556__u00A9_/* $VF was: spr╖© */()));
         }
      }

      if (this.spr_u2020_.size() > 0) {
         sprosda sprosdaxxx = sprosdaxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)-95));
         Iterator iterator1;
         Iterator iterator3 = iterator1 = this.spr_u2020_.iterator();

         while (iterator3.hasNext()) {
            byte[] abyte3 = (byte[])iterator1.next();
            iterator3 = iterator1;
            sprosdaxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda(abyte3));
         }
      }

      sprosda sprosdaxxx = sprosdaxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)49));
      if (this.spr_u2031_.spr_u2447_/* $VF was: spr⑇ */() != null) {
         sprosdaxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(this.spr_u2031_.spr_u257A__u215D_/* $VF was: spr╺⅝ */());
      }

      return sprosdaxxxx;
   }

   public String spr_u2515__u215F_/* $VF was: spr┕⅟ */(String s) {
      switch (sprrrda.spr_u2584__u2022_/* $VF was: spr▄• */().spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return "SHA1";
         case 1:
            return sprylaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fO\u0000");
         case 2:
            return "MD5";
         case 3:
            return "SHA256";
         case 4:
            return "SHA384";
         case 5:
            return "SHA512";
         default:
            return s;
      }
   }

   public void spr_u2042__u258F_/* $VF was: spr⁂▏ */(byte i) {
      this.spr_u2018_ = (byte)i;
   }

   public sprkwda(byte[] abyte) {
      this(new sprosda(abyte));
   }
}
