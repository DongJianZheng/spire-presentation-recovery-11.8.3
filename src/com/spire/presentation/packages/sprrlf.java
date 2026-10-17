package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprrlf {
   public static final Map spr_u222C_ = new HashMap();
   public static final Map spr_u2326_ = new HashMap();
   public static final Map spr_u2243_ = new HashMap();
   public static final sprddm spr_u2327_ = new sprddm(sprwr.spr_uFE34_);
   public static final Map spr_u232B_ = new HashMap();
   public static final Map spr_u2339_ = new HashMap();
   public static final Map spr_u21A0_ = new HashMap();
   public static final sprddm spr_u233B_ = new sprddm(sprwr.spr_u233B_);
   public static final Map spr_u224C_ = new HashMap();
   public static final sprddm spr_u232D_ = new sprddm(sprbn.spr_u250D_);
   public static final Map spr_u222E_ = new HashMap();
   public static final Map spr_u232C_ = new HashMap();
   public static final Map spr_u224B_ = new HashMap();
   public static final Map spr_uFE34_ = new HashMap();
   public static final Map spr_u2042_ = new HashMap();
   public static final Map spr_u2030_ = new HashMap();
   public static final Map spr_uFE3C_ = new HashMap();
   public static final Map spr_u2023_ = new HashMap();
   public static final Map spr_u2013_ = new HashMap();
   public static final Map spr_uFEFF__u2014_ = new HashMap();
   public static final sprddm spr_u00AC_ = new sprddm(sprwr.spr_u2013_);
   public static final Map spr_uFE3B_ = new HashMap();
   public static final sprddm spr_u203B_ = new sprddm(sprwr.spr_u2026_);
   public static final sprddm spr_u00A7_ = new sprddm(sprbn.spr_u250C_);
   public static final Map spr_u2046_ = new HashMap();
   public static final Map spr_u2122_ = new HashMap();
   public static final Map spr_u2021_ = new HashMap();
   public static final Map spr_u2022_ = new HashMap();
   public static final Map spr_u00AE_ = new HashMap();
   public static final Map spr_u00A9_ = new HashMap();
   public static final sprddm spr_u2019_ = new sprddm(sprwr.spr_u2506_);
   public static final Map spr_u00B6_ = new HashMap();
   public static final Map spr_u201C_ = new HashMap();
   public static final Map spr_u2018_ = new HashMap();
   public static final Map spr_u2020_ = new HashMap();
   public static final Map spr_u2026_ = new HashMap();
   public static final sprddm spr_u203C_ = new sprddm(sprwr.spr_u222B_);
   public static final Map spr_u201D_ = new HashMap();
   public static final Map spr_u2031_ = new HashMap();

   public static sprlem spr_u215D__u222E_/* $VF was: spr⅝∮ */(sprhvf sprhvf) {
      return (sprlem)spr_u00B6_.get(sprhvf);
   }

   public static int spr_u2555__u222F_/* $VF was: spr╕∯ */(sprddm sprddm) {
      return (Integer)spr_u2339_.get(sprddm.spr_u250F_/* $VF was: spr┏ */());
   }

   public static sprddm spr_u252F__u222F_/* $VF was: spr┯∯ */(String s) {
      if (s.equals("SHA3-256")) {
         return spr_u2019_;
      } else if (s.equals("SHA-512/256")) {
         return spr_u203C_;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprqtp.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u00002\u00006\u00197N-\u001c<\u000by\n0\t<\u001d-Ty")).append(s).toString()
         );
      }
   }

   public static sprlem spr_u2508__u222F_/* $VF was: spr┈∯ */(sprvuf sprvuf) {
      return (sprlem)spr_u222C_.get(sprvuf);
   }

   public static sprbbg spr_u2518__u222F_/* $VF was: spr┘∯ */(sprlem sprlem) {
      return (sprbbg)spr_u232C_.get(sprlem);
   }

   public static sprlem spr_u253B__u222F_/* $VF was: spr┻∯ */(sprovf sprovf) {
      return (sprlem)spr_u2021_.get(sprovf);
   }

   public static sprvmg spr_u222C__u2242_/* $VF was: spr∬≂ */(sprlem sprlem) {
      return (sprvmg)spr_u224C_.get(sprlem);
   }

   public static spryyf spr_u06E9__u2242_/* $VF was: spr۩≂ */(sprlem sprlem) {
      return (spryyf)spr_u2018_.get(sprlem);
   }

   public static sprlem spr_u2530__u222F_/* $VF was: spr┰∯ */(spryeg spryeg) {
      return (sprlem)spr_u2023_.get(spryeg);
   }

   public static spryeg spr_u2444__u222F_/* $VF was: spr⑄∯ */(sprlem sprlem) {
      return (spryeg)spr_uFEFF__u2014_.get(sprlem);
   }

   public static sprwuf spr_u233A__u222F_/* $VF was: spr⌺∯ */(sprlem sprlem) {
      return (sprwuf)spr_u2042_.get(sprlem);
   }

   public static sprlem spr_u2156__u222F_/* $VF was: spr⅖∯ */(sprbbg sprbbg) {
      return (sprlem)spr_u201C_.get(sprbbg);
   }

   public static sprnxf spr_u2509__u222F_/* $VF was: spr┉∯ */(sprlem sprlem) {
      return (sprnxf)spr_u2326_.get(sprlem);
   }

   public static sprgf spr_u2121__u222F_/* $VF was: spr℡∯ */(sprlem sprlem) {
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u233B_)) {
         return new sprohl();
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2013_)) {
         return new sprocl();
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2026_)) {
         return new sprnil(128);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_uFE34_)) {
         return new sprnil(256);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("SRTYESAROFCX\u0006XO[COR\u001ciub\u0006\u0006")).append(sprlem).toString()
         );
      }
   }

   public static sprcqg spr_u2328__u222F_/* $VF was: spr⌨∯ */(sprlem sprlem) {
      return (sprcqg)spr_u00A9_.get(sprlem);
   }

   public static String spr_u232E__u222F_/* $VF was: spr⌮∯ */(sprghg sprghg) {
      sprddm sprddm;
      if ((sprddm = sprghg.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */()).spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(spr_u2019_.spr_u250F_/* $VF was: spr┏ */())) {
         return "SHA3-256";
      } else if (sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(spr_u203C_.spr_u250F_/* $VF was: spr┏ */())) {
         return "SHA-512/256";
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprqtp.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u00002\u00006\u00197N-\u001c<\u000by\n0\t<\u001d-Ty"))
               .append(sprddm.spr_u250F_/* $VF was: spr┏ */())
               .toString()
         );
      }
   }

   public static sprxuf spr_u251E__u222F_/* $VF was: spr┞∯ */(sprlem sprlem) {
      return (sprxuf)spr_u2046_.get(sprlem);
   }

   public static sprlem spr_u25A7__u222E_/* $VF was: spr▧∮ */(sprvmg sprvmg) {
      return (sprlem)spr_u2026_.get(sprvmg);
   }

   public static sprlem spr_u2595__u222F_/* $VF was: spr▕∯ */(sprgvf sprgvf) {
      return (sprlem)spr_u2020_.get(sprgvf);
   }

   public static sprlem spr_u2159__u222E_/* $VF was: spr⅙∮ */(sprwuf sprwuf) {
      return (sprlem)spr_uFE3B_.get(sprwuf);
   }

   public static sprddm spr_u253D__u222F_/* $VF was: spr┽∯ */(int i) {
      switch (i) {
         case 5:

            return spr_u232D_;
         case 6:
            return spr_u00A7_;
         default:
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("SRMRIKH\u001cUYEITURE\u0006_GHC[IN_\u0006\u0006")).append(i).toString()
            );
      }
   }

   public static sprhvf spr_u203C__u222F_/* $VF was: spr‼∯ */(sprlem sprlem) {
      return (sprhvf)spr_u224B_.get(sprlem);
   }

   public static sprivf spr_u2019__u2242_/* $VF was: spr’≂ */(sprlem sprlem) {
      return (sprivf)spr_uFE3C_.get(sprlem);
   }

   public static sprlem spr_u00B6__u2242_/* $VF was: spr¶≂ */(sprnxf sprnxf) {
      return (sprlem)spr_u222E_.get(sprnxf);
   }

   public static String spr_u2524__u222F_/* $VF was: spr┤∯ */(sprlem sprlem) {
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprgt.spr_u2020_)) {
         return "SHA-1";
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2243_)) {
         return "SHA-224";
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u233B_)) {
         return "SHA-256";
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u00B6_)) {
         return "SHA-384";
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2013_)) {
         return "SHA-512";
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprqtp.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0000+\u000b:\u0001>\u00000\u001d<\ny\n0\t<\u001d-N8\u0002>\u0001+\u0007-\u00064Ty"))
               .append(sprlem)
               .toString()
         );
      }
   }

   public static sprlem spr_u2520__u222F_/* $VF was: spr┠∯ */(sprivf sprivf) {
      return (sprlem)spr_u2013_.get(sprivf);
   }

   public static sprddm spr_u254B__u222F_/* $VF was: spr╋∯ */(String s) {
      if (s.equals("SHA-1")) {
         return new sprddm(sprgt.spr_u2020_, sprpen.spr_u2031_);
      } else if (s.equals("SHA-224")) {
         return new sprddm(sprwr.spr_u2243_);
      } else if (s.equals("SHA-256")) {
         return new sprddm(sprwr.spr_u233B_);
      } else if (s.equals("SHA-384")) {
         return new sprddm(sprwr.spr_u00B6_);
      } else if (s.equals("SHA-512")) {
         return new sprddm(sprwr.spr_u2013_);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("SRTYESAROOCX\u0006XO[COR\u001cGPASTURTK\u0006\u0006")).append(s).toString()
         );
      }
   }

   public static sprjgg spr_u2120__u222E_/* $VF was: spr℠∮ */(sprlem sprlem) {
      return (sprjgg)spr_u2022_.get(sprlem);
   }

   public static sprlem spr_u2018__u222F_/* $VF was: spr‘∯ */(spryyf spryyf) {
      return (sprlem)spr_u00AE_.get(spryyf);
   }

   public static sprovf spr_u224C__u2242_/* $VF was: spr≌≂ */(sprlem sprlem) {
      return (sprovf)spr_u232B_.get(sprlem);
   }

   static {
      spr_u2339_.put(sprbn.spr_u250D_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(5));
      spr_u2339_.put(sprbn.spr_u250C_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(6));
      spr_u201D_.put(sprcqg.spr_u2046_, sprjv.spr_u2506_);
      spr_u201D_.put(sprcqg.spr_u00AE_, sprjv.spr_u2557__uFEFF__u2014_);
      spr_u201D_.put(sprcqg.spr_u2031_, sprjv.spr_u250B_);
      spr_u201D_.put(sprcqg.spr_u203C_, sprjv.spr_u3027_);
      spr_u201D_.put(sprcqg.spr_u2013_, sprjv.spr_u2504_);
      spr_u201D_.put(sprcqg.spr_u2021_, sprjv.spr_u251F_);
      spr_u201D_.put(sprcqg.spr_u2020_, sprjv.spr_u25D0__uFEFF__u2014_);
      spr_u201D_.put(sprcqg.spr_u2022_, sprjv.spr_u2582__uFEFF__u2014_);
      spr_u201D_.put(sprcqg.spr_u2023_, sprjv.spr_u322D__u20DF__uFEFF__u2014_);
      spr_u201D_.put(sprcqg.spr_u00A9_, sprjv.spr_u233A_);
      spr_u00A9_.put(sprjv.spr_u2506_, sprcqg.spr_u2046_);
      spr_u00A9_.put(sprjv.spr_u2557__uFEFF__u2014_, sprcqg.spr_u00AE_);
      spr_u00A9_.put(sprjv.spr_u250B_, sprcqg.spr_u2031_);
      spr_u00A9_.put(sprjv.spr_u3027_, sprcqg.spr_u203C_);
      spr_u00A9_.put(sprjv.spr_u2504_, sprcqg.spr_u2013_);
      spr_u00A9_.put(sprjv.spr_u251F_, sprcqg.spr_u2021_);
      spr_u00A9_.put(sprjv.spr_u25D0__uFEFF__u2014_, sprcqg.spr_u2020_);
      spr_u00A9_.put(sprjv.spr_u2582__uFEFF__u2014_, sprcqg.spr_u2022_);
      spr_u00A9_.put(sprjv.spr_u322D__u20DF__uFEFF__u2014_, sprcqg.spr_u2023_);
      spr_u00A9_.put(sprjv.spr_u233A_, sprcqg.spr_u00A9_);
      spr_u2020_.put(sprgvf.spr_u203C_, sprjv.spr_u21A1_);
      spr_u2020_.put(sprgvf.spr_u2046_, sprjv.spr_u2440_);
      spr_u2020_.put(sprgvf.spr_u2122_, sprjv.spr_u2526__uFEFF__u2014_);
      spr_u2020_.put(sprgvf.spr_u2021_, sprjv.spr_u222D_);
      spr_u2020_.put(sprgvf.spr_u2018_, sprjv.spr_u251E_);
      spr_u2020_.put(sprgvf.spr_u2019_, sprjv.spr_u2551_);
      spr_u2122_.put(sprjv.spr_u21A1_, sprgvf.spr_u203C_);
      spr_u2122_.put(sprjv.spr_u2440_, sprgvf.spr_u2046_);
      spr_u2122_.put(sprjv.spr_u2526__uFEFF__u2014_, sprgvf.spr_u2122_);
      spr_u2122_.put(sprjv.spr_u222D_, sprgvf.spr_u2021_);
      spr_u2122_.put(sprjv.spr_u251E_, sprgvf.spr_u2018_);
      spr_u2122_.put(sprjv.spr_u2551_, sprgvf.spr_u2019_);
      spr_u2030_.put(sprxuf.spr_u00A7_, sprjv.spr_u258D__uFEFF__u2014_);
      spr_u2030_.put(sprxuf.spr_u2026_, sprjv.spr_u322B__u20E1_);
      spr_u2030_.put(sprxuf.spr_u203B_, sprjv.spr_u215F_);
      spr_u2030_.put(sprxuf.spr_u203C_, sprjv.spr_u2507__uFEFF__u2014_);
      spr_u2030_.put(sprxuf.spr_u00B6_, sprjv.spr_u251B_);
      spr_u2030_.put(sprxuf.spr_u2046_, sprjv.spr_u232D_);
      spr_u2030_.put(sprxuf.spr_u2022_, sprjv.spr_u2031_);
      spr_u2030_.put(sprxuf.spr_u2020_, sprjv.spr_u2595__uFEFF__u2014_);
      spr_u2030_.put(sprxuf.spr_uFEFF__u2014_, sprjv.spr_u2506__uFEFF__u2014_);
      spr_u2030_.put(sprxuf.spr_uFE3B_, sprjv.spr_u2031__uFEFF__u2014_);
      spr_u2030_.put(sprxuf.spr_u201C_, sprjv.spr_u25A9_);
      spr_u2030_.put(sprxuf.spr_u2122_, sprjv.spr_u2500_);
      spr_u2030_.put(sprxuf.spr_u2031_, sprjv.spr_u258A__uFEFF__u2014_);
      spr_u2030_.put(sprxuf.spr_u00AC_, sprjv.spr_u2157_);
      spr_u2030_.put(sprxuf.spr_u2018_, sprjv.spr_uFEFF__u2014_);
      spr_u2030_.put(sprxuf.spr_u2023_, sprjv.spr_u2544__uFEFF__u2014_);
      spr_u2030_.put(sprxuf.spr_u2019_, sprjv.spr_u2247_);
      spr_u2030_.put(sprxuf.spr_u00AE_, sprjv.spr_u257A_);
      spr_u2046_.put(sprjv.spr_u258D__uFEFF__u2014_, sprxuf.spr_u00A7_);
      spr_u2046_.put(sprjv.spr_u322B__u20E1_, sprxuf.spr_u2026_);
      spr_u2046_.put(sprjv.spr_u215F_, sprxuf.spr_u203B_);
      spr_u2046_.put(sprjv.spr_u2507__uFEFF__u2014_, sprxuf.spr_u203C_);
      spr_u2046_.put(sprjv.spr_u251B_, sprxuf.spr_u00B6_);
      spr_u2046_.put(sprjv.spr_u232D_, sprxuf.spr_u2046_);
      spr_u2046_.put(sprjv.spr_u2031_, sprxuf.spr_u2022_);
      spr_u2046_.put(sprjv.spr_u2595__uFEFF__u2014_, sprxuf.spr_u2020_);
      spr_u2046_.put(sprjv.spr_u2506__uFEFF__u2014_, sprxuf.spr_uFEFF__u2014_);
      spr_u2046_.put(sprjv.spr_u2031__uFEFF__u2014_, sprxuf.spr_uFE3B_);
      spr_u2046_.put(sprjv.spr_u25A9_, sprxuf.spr_u201C_);
      spr_u2046_.put(sprjv.spr_u2500_, sprxuf.spr_u2122_);
      spr_u2046_.put(sprjv.spr_u258A__uFEFF__u2014_, sprxuf.spr_u2031_);
      spr_u2046_.put(sprjv.spr_u2157_, sprxuf.spr_u00AC_);
      spr_u2046_.put(sprjv.spr_uFEFF__u2014_, sprxuf.spr_u2018_);
      spr_u2046_.put(sprjv.spr_u2544__uFEFF__u2014_, sprxuf.spr_u2023_);
      spr_u2046_.put(sprjv.spr_u2247_, sprxuf.spr_u2019_);
      spr_u2046_.put(sprjv.spr_u257A_, sprxuf.spr_u00AE_);
      spr_u222E_.put(sprnxf.spr_u2018_, sprjv.spr_u2476_);
      spr_u222E_.put(sprnxf.spr_u00AE_, sprjv.spr_u257D_);
      spr_u222E_.put(sprnxf.spr_u00B6_, sprjv.spr_u251D__uFEFF__u2014_);
      spr_u222E_.put(sprnxf.spr_u2021_, sprjv.spr_u2449__uFEFF__u2014_);
      spr_u222E_.put(sprnxf.spr_u00A9_, sprjv.spr_u250F_);
      spr_u222E_.put(sprnxf.spr_u2031_, sprjv.spr_u233C_);
      spr_u222E_.put(sprnxf.spr_u2020_, sprjv.spr_u253F__uFEFF__u2014_);
      spr_u222E_.put(sprnxf.spr_u2026_, sprjv.spr_u2547_);
      spr_u222E_.put(sprnxf.spr_u2122_, sprjv.spr_u2515_);
      spr_u222E_.put(sprnxf.spr_u2022_, sprjv.spr_u2579__uFEFF__u2014_);
      spr_u222E_.put(sprnxf.spr_u203C_, sprjv.spr_u253B_);
      spr_u222E_.put(sprnxf.spr_u201D_, sprjv.spr_u257E_);
      spr_u2326_.put(sprjv.spr_u2476_, sprnxf.spr_u2018_);
      spr_u2326_.put(sprjv.spr_u257D_, sprnxf.spr_u00AE_);
      spr_u2326_.put(sprjv.spr_u251D__uFEFF__u2014_, sprnxf.spr_u00B6_);
      spr_u2326_.put(sprjv.spr_u2449__uFEFF__u2014_, sprnxf.spr_u2021_);
      spr_u2326_.put(sprjv.spr_u250F_, sprnxf.spr_u00A9_);
      spr_u2326_.put(sprjv.spr_u233C_, sprnxf.spr_u2031_);
      spr_u2326_.put(sprjv.spr_u253F__uFEFF__u2014_, sprnxf.spr_u2020_);
      spr_u2326_.put(sprjv.spr_u2547_, sprnxf.spr_u2026_);
      spr_u2326_.put(sprjv.spr_u2515_, sprnxf.spr_u2122_);
      spr_u2326_.put(sprjv.spr_u2579__uFEFF__u2014_, sprnxf.spr_u2022_);
      spr_u2326_.put(sprjv.spr_u253B_, sprnxf.spr_u203C_);
      spr_u2326_.put(sprjv.spr_u257E_, sprnxf.spr_u201D_);
      spr_u222C_.put(sprvuf.spr_u2026_, sprjv.spr_u2444_);
      spr_u222C_.put(sprvuf.spr_u2020_, sprjv.spr_u2527_);
      spr_u222C_.put(sprvuf.spr_u2018_, sprjv.spr_u2538_);
      spr_u222C_.put(sprvuf.spr_u2031_, sprjv.spr_u2339_);
      spr_uFE34_.put(sprjv.spr_u2444_, sprvuf.spr_u2026_);
      spr_uFE34_.put(sprjv.spr_u2527_, sprvuf.spr_u2020_);
      spr_uFE34_.put(sprjv.spr_u2538_, sprvuf.spr_u2018_);
      spr_uFE34_.put(sprjv.spr_u2339_, sprvuf.spr_u2031_);
      spr_u201C_.put(sprbbg.spr_u2020_, sprjv.spr_u258F_);
      spr_u201C_.put(sprbbg.spr_u203C_, sprjv.spr_u21A0_);
      spr_u232C_.put(sprjv.spr_u258F_, sprbbg.spr_u2020_);
      spr_u232C_.put(sprjv.spr_u21A0_, sprbbg.spr_u203C_);
      spr_uFE3B_.put(sprwuf.spr_u203C_, sprjv.spr_u2525_);
      spr_uFE3B_.put(sprwuf.spr_u00A9_, sprjv.spr_u252B__uFEFF__u2014_);
      spr_uFE3B_.put(sprwuf.spr_u201C_, sprjv.spr_u2023__uFEFF__u2014_);
      spr_uFE3B_.put(sprwuf.spr_u201D_, sprjv.spr_u21AE_);
      spr_uFE3B_.put(sprwuf.spr_u2019_, sprjv.spr_u2502_);
      spr_uFE3B_.put(sprwuf.spr_u00B6_, sprjv.spr_u2578_);
      spr_u2042_.put(sprjv.spr_u2525_, sprwuf.spr_u203C_);
      spr_u2042_.put(sprjv.spr_u252B__uFEFF__u2014_, sprwuf.spr_u00A9_);
      spr_u2042_.put(sprjv.spr_u2023__uFEFF__u2014_, sprwuf.spr_u201C_);
      spr_u2042_.put(sprjv.spr_u21AE_, sprwuf.spr_u201D_);
      spr_u2042_.put(sprjv.spr_u2502_, sprwuf.spr_u2019_);
      spr_u2042_.put(sprjv.spr_u2578_, sprwuf.spr_u00B6_);
      spr_u00B6_.put(sprhvf.spr_u00AC_, sprjv.spr_u2591_);
      spr_u00B6_.put(sprhvf.spr_u203C_, sprjv.spr_u233E_);
      spr_u00B6_.put(sprhvf.spr_u00B6_, sprjv.spr_u21C7_);
      spr_u00B6_.put(sprhvf.spr_u2019_, sprjv.spr_u224B_);
      spr_u00B6_.put(sprhvf.spr_u00A9_, sprjv.spr_u257B__uFEFF__u2014_);
      spr_u00B6_.put(sprhvf.spr_uFE3B_, sprjv.spr_u3181_);
      spr_u224B_.put(sprjv.spr_u2591_, sprhvf.spr_u00AC_);
      spr_u224B_.put(sprjv.spr_u233E_, sprhvf.spr_u203C_);
      spr_u224B_.put(sprjv.spr_u21C7_, sprhvf.spr_u00B6_);
      spr_u224B_.put(sprjv.spr_u224B_, sprhvf.spr_u2019_);
      spr_u224B_.put(sprjv.spr_u257B__uFEFF__u2014_, sprhvf.spr_u00A9_);
      spr_u224B_.put(sprjv.spr_u3181_, sprhvf.spr_uFE3B_);
      spr_u2023_.put(spryeg.spr_u00A9_, sprjv.spr_u00A9_);
      spr_u2023_.put(spryeg.spr_u2019_, sprjv.spr_u2518_);
      spr_u2023_.put(spryeg.spr_u2031_, sprjv.spr_u2550_);
      spr_u2023_.put(spryeg.spr_u2122_, sprjv.spr_u2513_);
      spr_u2023_.put(spryeg.spr_u2020_, sprjv.spr_u322F__u20E0_);
      spr_u2023_.put(spryeg.spr_u2026_, sprjv.spr_u222F__uFEFF__u2014_);
      spr_uFEFF__u2014_.put(sprjv.spr_u00A9_, spryeg.spr_u00A9_);
      spr_uFEFF__u2014_.put(sprjv.spr_u2518_, spryeg.spr_u2019_);
      spr_uFEFF__u2014_.put(sprjv.spr_u2550_, spryeg.spr_u2031_);
      spr_uFEFF__u2014_.put(sprjv.spr_u2513_, spryeg.spr_u2122_);
      spr_uFEFF__u2014_.put(sprjv.spr_u322F__u20E0_, spryeg.spr_u2020_);
      spr_uFEFF__u2014_.put(sprjv.spr_u222F__uFEFF__u2014_, spryeg.spr_u2026_);
      spr_u2026_.put(sprvmg.spr_u201C_, sprjv.spr_u250C__uFEFF__u2014_);
      spr_u2026_.put(sprvmg.spr_u2018_, sprjv.spr_u2020__uFEFF__u2014_);
      spr_u2026_.put(sprvmg.spr_u2031_, sprjv.spr_u222B_);
      spr_u2026_.put(sprvmg.spr_u2020_, sprjv.spr_u224C_);
      spr_u2026_.put(sprvmg.spr_u203C_, sprjv.spr_uFE3C_);
      spr_u2026_.put(sprvmg.spr_u201D_, sprjv.spr_uFE3B_);
      spr_u224C_.put(sprjv.spr_u250C__uFEFF__u2014_, sprvmg.spr_u201C_);
      spr_u224C_.put(sprjv.spr_u2020__uFEFF__u2014_, sprvmg.spr_u2018_);
      spr_u224C_.put(sprjv.spr_u222B_, sprvmg.spr_u2031_);
      spr_u224C_.put(sprjv.spr_u224C_, sprvmg.spr_u2020_);
      spr_u224C_.put(sprjv.spr_uFE3C_, sprvmg.spr_u203C_);
      spr_u224C_.put(sprjv.spr_uFE3B_, sprvmg.spr_u201D_);
      spr_u2022_.put(sprjv.spr_u2525__uFEFF__u2014_, sprjgg.spr_u2031_);
      spr_u2022_.put(sprjv.spr_u2590_, sprjgg.spr_u2026_);
      spr_u2022_.put(sprjv.spr_u2021_, sprjgg.spr_u00B6_);
      spr_u2031_.put(sprjgg.spr_u2031_, sprjv.spr_u2525__uFEFF__u2014_);
      spr_u2031_.put(sprjgg.spr_u2026_, sprjv.spr_u2590_);
      spr_u2031_.put(sprjgg.spr_u00B6_, sprjv.spr_u2021_);
      spr_u2018_.put(sprjv.spr_u2503_, spryyf.spr_u2019_);
      spr_u2018_.put(sprjv.spr_u2592__uFEFF__u2014_, spryyf.spr_u2026_);
      spr_u2018_.put(sprjv.spr_u2545_, spryyf.spr_u2122_);
      spr_u00AE_.put(spryyf.spr_u2019_, sprjv.spr_u2503_);
      spr_u00AE_.put(spryyf.spr_u2026_, sprjv.spr_u2592__uFEFF__u2014_);
      spr_u00AE_.put(spryyf.spr_u2122_, sprjv.spr_u2545_);
      spr_uFE3C_.put(sprjv.spr_u232C_, sprivf.spr_u201C_);
      spr_uFE3C_.put(sprjv.spr_u232B_, sprivf.spr_u00AE_);
      spr_uFE3C_.put(sprjv.spr_u251C_, sprivf.spr_u00A9_);
      spr_uFE3C_.put(sprjv.spr_u222E__uFEFF__u2014_, sprivf.spr_uFE3B_);
      spr_uFE3C_.put(sprjv.spr_u233B__uFEFF__u2014_, sprivf.spr_u2018_);
      spr_uFE3C_.put(sprjv.spr_u201C_, sprivf.spr_u2020_);
      spr_u2013_.put(sprivf.spr_u201C_, sprjv.spr_u232C_);
      spr_u2013_.put(sprivf.spr_u00AE_, sprjv.spr_u232B_);
      spr_u2013_.put(sprivf.spr_u00A9_, sprjv.spr_u251C_);
      spr_u2013_.put(sprivf.spr_uFE3B_, sprjv.spr_u222E__uFEFF__u2014_);
      spr_u2013_.put(sprivf.spr_u2018_, sprjv.spr_u233B__uFEFF__u2014_);
      spr_u2013_.put(sprivf.spr_u2020_, sprjv.spr_u201C_);
      spr_u2021_.put(sprovf.spr_uFE3C_, sprjv.spr_u251A_);
      spr_u2021_.put(sprovf.spr_u00A9_, sprjv.spr_u2530__uFEFF__u2014_);
      spr_u2021_.put(sprovf.spr_u222E_, sprjv.spr_u2529_);
      spr_u2021_.put(sprovf.spr_u2030_, sprjv.spr_u2503__uFEFF__u2014_);
      spr_u2021_.put(sprovf.spr_u2026_, sprjv.spr_u2013_);
      spr_u2021_.put(sprovf.spr_u00AC_, sprjv.spr_u06E9__uFEFF__u2014_);
      spr_u2021_.put(sprovf.spr_u2046_, sprjv.spr_u203C_);
      spr_u2021_.put(sprovf.spr_u2023_, sprjv.spr_u2328_);
      spr_u2021_.put(sprovf.spr_uFE34_, sprjv.spr_u2581_);
      spr_u2021_.put(sprovf.spr_u222C_, sprjv.spr_u203B_);
      spr_u2021_.put(sprovf.spr_u232C_, sprjv.spr_u2018_);
      spr_u2021_.put(sprovf.spr_u00B6_, sprjv.spr_u2585_);
      spr_u2021_.put(sprovf.spr_u2021_, sprjv.spr_u25A5_);
      spr_u2021_.put(sprovf.spr_u201D_, sprjv.spr_u258A_);
      spr_u2021_.put(sprovf.spr_u00A7_, sprjv.spr_u2242__uFEFF__u2014_);
      spr_u2021_.put(sprovf.spr_u00AE_, sprjv.spr_u2510_);
      spr_u2021_.put(sprovf.spr_u224C_, sprjv.spr_u06E9_);
      spr_u2021_.put(sprovf.spr_u2122_, sprjv.spr_u2512_);
      spr_u232B_.put(sprjv.spr_u251A_, sprovf.spr_uFE3C_);
      spr_u232B_.put(sprjv.spr_u2530__uFEFF__u2014_, sprovf.spr_u00A9_);
      spr_u232B_.put(sprjv.spr_u2529_, sprovf.spr_u222E_);
      spr_u232B_.put(sprjv.spr_u2503__uFEFF__u2014_, sprovf.spr_u2030_);
      spr_u232B_.put(sprjv.spr_u2013_, sprovf.spr_u2026_);
      spr_u232B_.put(sprjv.spr_u06E9__uFEFF__u2014_, sprovf.spr_u00AC_);
      spr_u232B_.put(sprjv.spr_u203C_, sprovf.spr_u2046_);
      spr_u232B_.put(sprjv.spr_u2328_, sprovf.spr_u2023_);
      spr_u232B_.put(sprjv.spr_u2581_, sprovf.spr_uFE34_);
      spr_u232B_.put(sprjv.spr_u203B_, sprovf.spr_u222C_);
      spr_u232B_.put(sprjv.spr_u2018_, sprovf.spr_u232C_);
      spr_u232B_.put(sprjv.spr_u2585_, sprovf.spr_u00B6_);
      spr_u232B_.put(sprjv.spr_u25A5_, sprovf.spr_u2021_);
      spr_u232B_.put(sprjv.spr_u258A_, sprovf.spr_u201D_);
      spr_u232B_.put(sprjv.spr_u2242__uFEFF__u2014_, sprovf.spr_u00A7_);
      spr_u232B_.put(sprjv.spr_u2510_, sprovf.spr_u00AE_);
      spr_u232B_.put(sprjv.spr_u06E9_, sprovf.spr_u224C_);
      spr_u232B_.put(sprjv.spr_u2512_, sprovf.spr_u2122_);
   }

   public static sprlem spr_u2525__u222F_/* $VF was: spr┥∯ */(sprjgg sprjgg) {
      return (sprlem)spr_u2031_.get(sprjgg);
   }

   public static sprlem spr_u201D__u2242_/* $VF was: spr”≂ */(sprcqg sprcqg) {
      return (sprlem)spr_u201D_.get(sprcqg);
   }

   public static sprvuf spr_u215A__u222E_/* $VF was: spr⅚∮ */(sprlem sprlem) {
      return (sprvuf)spr_uFE34_.get(sprlem);
   }

   public static sprgvf spr_u3020__u222F_/* $VF was: spr〠∯ */(sprlem sprlem) {
      return (sprgvf)spr_u2122_.get(sprlem);
   }

   public static sprlem spr_u2328__u2242_/* $VF was: spr⌨≂ */(sprxuf sprxuf) {
      return (sprlem)spr_u2030_.get(sprxuf);
   }

   public static sprddm spr_u224B__u2242_/* $VF was: spr≋≂ */(String s) {
      if (s.equals("SHA-256")) {
         return spr_u233B_;
      } else if (s.equals("SHA-512")) {
         return spr_u00AC_;
      } else if (s.equals("SHAKE128")) {
         return spr_u203B_;
      } else if (s.equals("SHAKE256")) {
         return spr_u2327_;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprqtp.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u00002\u00006\u00197N-\u001c<\u000by\n0\t<\u001d-Ty")).append(s).toString()
         );
      }
   }
}
