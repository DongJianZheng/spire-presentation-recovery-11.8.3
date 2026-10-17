package com.spire.presentation.packages;

import java.util.Iterator;

public class sprspha extends spramha {
   private sprwvn spr_u203B_;
   private sprtmga spr_u00A7_;
   private sprzjga spr_u2046_;
   private spralq spr_u2122_;
   private sprwvn spr_u2021_;
   private sprciga[] spr_u2022_;
   private sprpjga spr_u00AE_;
   private sprwvn spr_u00A9_;
   private Boolean spr_u2019_;
   private sprwvn spr_u00B6_;
   private boolean spr_u201C_;
   private sprpjga spr_u2018_;
   private sprdjga spr_u2020_;
   private sprwvn spr_u2026_;
   private boolean spr_u203C_;
   private spralq spr_u201D_ = new spralq();
   private sprtoga[] spr_u2031_;

   public sprww spr_u2594__u21AE__uFEFF__u2014_/* $VF was: spr▔↮﻿— */() {
      return this.spr_u201D_.spr_u2551__u00AC_/* $VF was: spr║¬ */();
   }

   public sprww spr_u257C__u21AE__uFEFF__u2014_/* $VF was: spr╼↮﻿— */() {
      if (this.spr_u2122_ == null) {
         return null;
      }

      if (this.spr_u2031_ != null) {
         return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
      }

      sprtoga[] asprtoga = new sprtoga[this.spr_u2122_.size()];
      boolean flag = true;
      this.spr_u2031_ = asprtoga;
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2122_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

      while (iterator1.hasNext()) {
         sprtoga sprtoga = (sprtoga)iterator.next();
         iterator1 = iterator;
         this.spr_u2031_[sprtoga.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()] = sprtoga;
      }

      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_);
   }

   public sprwvn spr_u215D__u21AE__uFEFF__u2014_/* $VF was: spr⅝↮﻿— */() {
      return this.spr_u2026_;
   }

   public sprpjga spr_u2020__u21AE__uFEFF__u2014_/* $VF was: spr†↮﻿— */(String s) {
      int i;
      for (int j = i = 0; j < this.spr_u00B6_.size(); j = ++i) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(((sprpjga)this.spr_u00B6_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s)) {
            return (sprpjga)this.spr_u00B6_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         }
      }

      return null;
   }

   public sprww spr_u2593__u21AE__uFEFF__u2014_/* $VF was: spr▓↮﻿— */() {
      return this.spr_u00A9_;
   }

   public sprwvn spr_u2447__u21AE__uFEFF__u2014_/* $VF was: spr⑇↮﻿— */() {
      return this.spr_u00B6_;
   }

   public sprzjga spr_u2102__u21A0__uFEFF__u2014_/* $VF was: sprℂ↠﻿— */() {
      return this.spr_u2046_;
   }

   public void spr_u322C__u20DD__u21AE__uFEFF__u2014_/* $VF was: spr㈬⃝↮﻿— */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public sprtmga spr_u215C__u21A0__uFEFF__u2014_/* $VF was: spr⅜↠﻿— */() {
      return this.spr_u00A7_;
   }

   public sprciga spr_u2542__u21AE__uFEFF__u2014_/* $VF was: spr╂↮﻿— */(int i) {
      if (this.spr_u201D_ == null) {
         return null;
      }

      if (this.spr_u2022_ == null) {
         sprciga[] asprciga = new sprciga[this.spr_u00A9_.size()];
         boolean flag = true;
         this.spr_u2022_ = asprciga;

         Iterator iterator;
         for (Iterator iterator1 = iterator = this.spr_u00A9_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            sprkpga sprkpga;
            if ((sprkpga = (sprkpga)iterator.next()).spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */().size() != 1) {
               throw new spreica(
                  sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("|POQ\u000eWW\u0015AGJP\\\u0015A[BL\u000eEAF]\\LYK\u0015HZ\\\u0015K[MZJPJ\u001aLT\\P\u000eSAGCTZ")
               );
            }

            this.spr_u2022_[sprkpga.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()] = (sprciga)sprkpga.spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
         }
      }

      return i >= this.spr_u00A9_.size() ? null : this.spr_u2022_[i];
   }

   public sprdtga spr_u2518__u21AE__uFEFF__u2014_/* $VF was: spr┘↮﻿— */() {
      if (!this.spr_u201C_ || this.spr_u00A9_ == null || this.spr_u00A9_.size() != 1) {
         return null;
      } else {
         sprkpga sprkpga;
         if ((sprkpga = (sprkpga)this.spr_u00A9_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */().size() != 1) {
            return null;
         } else {
            sprciga sprciga;
            if (!(sprciga = (sprciga)sprkpga.spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u2513__u2031__uFEFF__u2014_/* $VF was: spr┓‱﻿— */()) {
               return null;
            } else {
               return sprkpga.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2553__u2019_/* $VF was: spr╓’ */() != 1
                     && sprkpga.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2553__u2019_/* $VF was: spr╓’ */() != 2
                  ? null
                  : new sprdtga(sprciga.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u232E__u2023__uFEFF__u2014_/* $VF was: spr⌮‣﻿— */(), sprciga.spr_u3028__u2031__uFEFF__u2014_/* $VF was: spr〨‱﻿— */());
            }
         }
      }
   }

   public void spr_u2584__u21AE__uFEFF__u2014_/* $VF was: spr▄↮﻿— */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public boolean spr_u2153__u21A0__uFEFF__u2014_/* $VF was: spr⅓↠﻿— */() {
      return this.spr_u2518__u21AE__uFEFF__u2014_/* $VF was: spr┘↮﻿— */() != null;
   }

   public sprdjga spr_u2109__u21AE__uFEFF__u2014_/* $VF was: spr℉↮﻿— */() {
      return this.spr_u2020_;
   }

   public sprpjga spr_u25A6__u21AE__uFEFF__u2014_/* $VF was: spr▦↮﻿— */() {
      return this.spr_u2018_;
   }

   public sprpjga spr_u251C__u21AE__uFEFF__u2014_/* $VF was: spr├↮﻿— */() {
      return this.spr_u00AE_;
   }

   public sprwvn spr_u251D__u21AE__uFEFF__u2014_/* $VF was: spr┝↮﻿— */() {
      return this.spr_u203B_;
   }

   public void spr_u233E__u21AE__uFEFF__u2014_/* $VF was: spr⌾↮﻿— */(sprpjga sprpjga) {
      if (sprpjga.spr_u2013__u2022__uFEFF__u2014_/* $VF was: spr–•﻿— */() == -1) {
         sprpjga.spr_u2529__u2022__uFEFF__u2014_/* $VF was: spr┩•﻿— */(this.spr_u00B6_.size());
      }

      this.spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprpjga);
      if (!(sprpjga.spr_u258F__u232E_/* $VF was: spr▏⌮ */() instanceof sprvtja) && sprpjga.spr_u258F__u232E_/* $VF was: spr▏⌮ */() != null) {
         if (this.spr_u2026_ == null) {
            this.spr_u2026_ = new sprwvn();
         }

         this.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprpjga);
      }

      if (sprpjga.spr_u2444__u2031__uFEFF__u2014_/* $VF was: spr⑄‱﻿— */()) {
         this.spr_u00AE_ = sprpjga;
      }

      if (sprpjga instanceof sprtoga) {
         sprtoga sprtoga = (sprtoga)sprpjga;
         if (this.spr_u2122_ == null) {
            this.spr_u2122_ = new spralq();
         }

         String s1 = this.spr_u215E__u21A0__uFEFF__u2014_/* $VF was: spr⅞↠﻿— */(sprtoga.spr_u2553__u2031__uFEFF__u2014_/* $VF was: spr╓‱﻿— */(), sprtoga.spr_u257B__u2513_/* $VF was: spr╻┓ */(), -1);
         if (this.spr_u2122_.containsKey(s1)) {
            String[] astring = new String[5];
            boolean flag = true;
            astring[0] = sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("z]K\u0015vxb\u0015OAZGGW[AK\u0015@TCPJ\u0015\t");
            astring[1] = sprtoga.spr_u2553__u2031__uFEFF__u2014_/* $VF was: spr╓‱﻿— */();
            astring[2] = sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("9cx1q.>-\u007f.{0n\"}&>d");
            astring[3] = sprtoga.spr_u257B__u2513_/* $VF was: spr╻┓ */();
            astring[4] = sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\t\u0015GF\u000eTBGKTJL\u000eE\\P]P@A\u000e\\@\u0015Z]K\u0015M@\\GK[Z\u0015]VAEK\u001b\u000e`]P\u000emcy\u000eTZA\\\\L@ZP]\u0015ZZ\u000eF^PM\\HL\u000eT@ZZ]KG\u000emcy\u000e[OXK\u0015AG\u000e[OXKF^TMP\u000eSAG\u000eAFP\u000eTZA\\\\L@ZP\u0000"
            );
            throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
         }

         sprpjga.spr_u2512__u222F_/* $VF was: spr┒∯ */(this.spr_u2122_.size());
         this.spr_u2122_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s1, sprpjga);
      } else {
         sprpjga sprpjgax;
         if (sprpjga instanceof sprxmga) {
            this.spr_u2021__u21AE__uFEFF__u2014_/* $VF was: spr‡↮﻿— */((sprxmga)sprpjga);
            sprpjgax = sprpjga;
         } else {
            if (sprpjga instanceof sprtmga) {
               sprtmga sprtmga;
               if ((sprtmga = (sprtmga)sprpjga).spr_u2527__u2031__uFEFF__u2014_/* $VF was: spr┧‱﻿— */()) {
                  this.spr_u00A7_ = sprtmga;
               }

               if (sprtmga.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u250C__u21A1__uFEFF__u2014_/* $VF was: spr┌↡﻿— */()) {
                  this.spr_u2021__u21AE__uFEFF__u2014_/* $VF was: spr‡↮﻿— */(sprtmga);
               }
            } else {
               if (sprpjga instanceof sprdjga) {
                  this.spr_u2020_ = (sprdjga)sprpjga;
                  return;
               }

               if (sprpjga instanceof sprzjga) {
                  this.spr_u2046_ = (sprzjga)sprpjga;
                  return;
               }
            }

            sprpjgax = sprpjga;
         }

         if (sprpjgax instanceof sprkpga && ((sprkpga)sprpjga).spr_u2327__u2022__uFEFF__u2014_/* $VF was: spr⌧•﻿— */()) {
            if (this.spr_u2018_ != null) {
               throw new spreica(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("F.r\u0017{;j\u0002j7l*|6j&> \u007f->,p/gc|&>\"n3r*{'>,p {cw->\"> r\"m0"));
            }

            this.spr_u2018_ = sprpjga;
         }

         if (this.spr_u00A9_ == null) {
            this.spr_u00A9_ = new sprwvn();
            this.spr_u201D_ = new spralq();
         }

         sprpjga.spr_u2512__u222F_/* $VF was: spr┒∯ */(this.spr_u00A9_.size());
         this.spr_u00A9_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprpjga);

         Iterator iterator;
         for (Iterator iterator1 = iterator = ((sprkpga)sprpjga).spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            sprciga sprciga = (sprciga)iterator.next();
            String s = this.spr_u215E__u21A0__uFEFF__u2014_/* $VF was: spr⅞↠﻿— */(
               sprciga.spr_u2247__u2022__uFEFF__u2014_/* $VF was: spr≇•﻿— */(), sprciga.spr_u257B__u2513_/* $VF was: spr╻┓ */(), sprciga.spr_u2511__u2031__uFEFF__u2014_/* $VF was: spr┑‱﻿— */()
            );
            if (this.spr_u201D_.containsKey(s)) {
               String[] astring1 = new String[5];
               boolean flag1 = true;
               astring1[0] = sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("z]K\u0015vxb\u0015KYKXK[Z\u0015@TCPJ\u0015\t");
               astring1[1] = sprciga.spr_u2247__u2022__uFEFF__u2014_/* $VF was: spr≇•﻿— */();
               astring1[2] = sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("9cx1q.>-\u007f.{0n\"}&>d");
               astring1[3] = sprciga.spr_u257B__u2513_/* $VF was: spr╻┓ */();
               astring1[4] = sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\t\u0015GF\u000eTBGKTJL\u000eE\\P]P@A\u000e\\@\u0015Z]K\u0015M@\\GK[Z\u0015]VAEK\u001b\u000e`]P\u000emcy\u000eTZA\\\\L@ZP]\u0015ZZ\u000eF^PM\\HL\u000eT@ZZ]KG\u000emcy\u000e[OXK\u0015AG\u000e[OXKF^TMP\u000eSAG\u000eAFP\u000ePBPCP@A\u0000"
               );
               throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1));
            }

            this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, sprciga);
         }

         if (sprpjga.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u250C__u21A1__uFEFF__u2014_/* $VF was: spr┌↡﻿— */()
            && sprpjga.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2583_/* $VF was: spr▃ */() != null
            && !sprpjga.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2583_/* $VF was: spr▃ */().spr_u215D__u222F__uFEFF__u2014_/* $VF was: spr⅝∯﻿— */()) {
            if (this.spr_u2021_ == null) {
               this.spr_u2021_ = new sprwvn();
            }

            this.spr_u2021_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprpjga);
         }
      }
   }

   public sprciga spr_u2154__u21A0__uFEFF__u2014_/* $VF was: spr⅔↠﻿— */(String s, String s1, int i) {
      return this.spr_u201D_ == null ? null : (sprciga)this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u215E__u21A0__uFEFF__u2014_/* $VF was: spr⅞↠﻿— */(s, s1, i));
   }

   public sprtoga spr_u258B__u253B_/* $VF was: spr▋┻ */(String s, String s1) {
      return this.spr_u2122_ == null ? null : (sprtoga)this.spr_u2122_.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u215E__u21A0__uFEFF__u2014_/* $VF was: spr⅞↠﻿— */(s, s1, -1));
   }

   public sprspha() {
      this.spr_u00B6_ = new sprwvn();
      this.spr_u203C_ = true;
      this.spr_u201C_ = true;
   }

   public boolean spr_u25CD__u21AE__uFEFF__u2014_/* $VF was: spr◍↮﻿— */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2551__u21A0__uFEFF__u2014_/* $VF was: spr║↠﻿— */() {
      if (this.spr_u2019_ == null) {
         this.spr_u2019_ = false;
         Iterator iterator = this.spr_u201D_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

         while (iterator.hasNext()) {
            if (((sprciga)iterator.next()).spr_u2511__u2031__uFEFF__u2014_/* $VF was: spr┑‱﻿— */() >= 0) {
               this.spr_u2019_ = true;
               return this.spr_u2019_;
            }
         }
      }

      return this.spr_u2019_;
   }

   public sprwvn spr_u222C__u21AE__uFEFF__u2014_/* $VF was: spr∬↮﻿— */() {
      return this.spr_u2021_;
   }

   private String spr_u215E__u21A0__uFEFF__u2014_(String arg0, String arg1, int arg2) {
      if (this.spr_u203C_) {
         return arg0;
      } else {
         String[] var10000 = new String[4];
         boolean var10002 = true;
         var10000[0] = arg0;
         var10000[1] = sprogf.spr_u2156__u201C_("c1c");
         var10000[2] = arg1;
         String var10003;
         if (arg2 < 0) {
            var10003 = "";
         } else {
            Object[] var4 = new Object[2];
            boolean var10005 = true;
            var4[0] = "/";
            var4[1] = arg2;
            var10003 = sprraia.spr_u2531__u21C6__uFEFF__u2014_(var4);
         }

         var10000[3] = var10003;
         return sprraia.spr_u2553__u222B__uFEFF__u2014_(var10000);
      }
   }

   private void spr_u2021__u21AE__uFEFF__u2014_(sprupga arg0) {
      if (this.spr_u203B_ == null) {
         this.spr_u203B_ = new sprwvn();
      }

      arg0.spr_u2476__u2022__uFEFF__u2014_(this.spr_u203B_.size());
      this.spr_u203B_.spr_u3028__u00AC_(arg0);
   }
}
