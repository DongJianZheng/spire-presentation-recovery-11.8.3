package com.spire.presentation.packages;

import java.util.Iterator;

public class sprbjga extends sprklga {
   private sprbjga spr_u00AE_;
   private boolean spr_u00A9_;
   private String spr_u2019_;
   private String spr_u00B6_;
   private boolean spr_u2018_;
   private sprryga spr_u2020_;
   private String spr_u2026_;
   private boolean spr_u203C_;
   private boolean spr_u201D_ = false;
   private sprwvn spr_u2031_;

   public sprbjga spr_u25A6__u2022__uFEFF__u2014_/* $VF was: spr▦•﻿— */() {
      return this.spr_u00AE_;
   }

   public void spr_u21AE__u2023__uFEFF__u2014_/* $VF was: spr↮‣﻿— */(String s) {
      this.spr_u2019_ = s;
   }

   public sprbjga spr_u2500__u2023__uFEFF__u2014_/* $VF was: spr─‣﻿— */(sprvfia sprvfia) {
      if (this.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2553__u2019_/* $VF was: spr╓’ */() == 2) {
         return this;
      }

      if (this.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2583_/* $VF was: spr▃ */() == sprvfia) {
         return this;
      }

      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = ++i) {
         sprbjga sprbjga;
         if ((sprbjga = (sprbjga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2583_/* $VF was: spr▃ */() == sprvfia) {
            return sprbjga;
         }
      }

      return null;
   }

   public void spr_u21A0__u2023__uFEFF__u2014_/* $VF was: spr↠‣﻿— */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public void spr_u215A__u2022__uFEFF__u2014_/* $VF was: spr⅚•﻿— */(String s) {
      this.spr_u2026_ = s;
   }

   public boolean spr_u00AE__u2023__uFEFF__u2014_/* $VF was: spr®‣﻿— */() {
      return this.spr_u00A9_;
   }

   public boolean spr_u2554__u2022__uFEFF__u2014_/* $VF was: spr╔•﻿— */() {
      return this.spr_u203C_;
   }

   public boolean spr_u203C__u2019_/* $VF was: spr‼’ */() {
      return this.spr_u2018_;
   }

   public void spr_u2505__u2023__uFEFF__u2014_/* $VF was: spr┅‣﻿— */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public void spr_u2521__u2022__uFEFF__u2014_/* $VF was: spr┡•﻿— */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public void spr_u201D__u2022__uFEFF__u2014_/* $VF was: spr”•﻿— */(String s) {
      this.spr_u00B6_ = s;
   }

   public String spr_u233A__u2031__uFEFF__u2014_/* $VF was: spr⌺‱﻿— */() {
      return this.spr_u00B6_;
   }

   public sprryga spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u257A__u2022__uFEFF__u2014_/* $VF was: spr╺•﻿— */(sprbjga sprbjga) {
      this.spr_u00AE_ = sprbjga;
   }

   public boolean spr_u00A9__u2022__uFEFF__u2014_/* $VF was: spr©•﻿— */() {
      return this.spr_u201D_;
   }

   public String spr_u322B__u20E1__u2022__uFEFF__u2014_/* $VF was: spr㈫⃡•﻿— */() {
      return this.spr_u2020_.spr_u2520__u21A1__uFEFF__u2014_/* $VF was: spr┠↡﻿— */();
   }

   public sprbjga spr_u3020__u2022__uFEFF__u2014_/* $VF was: spr〠•﻿— */(String s, String s1) {
      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2019_, s) && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2026_, s1)) {
         return this;
      }

      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprbjga sprbjga;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprbjga = (sprbjga)iterator.next()).spr_u2019_, s) && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprbjga.spr_u2026_, s1)) {
            return sprbjga;
         }
      }

      return null;
   }

   public void spr_u250F__u2023__uFEFF__u2014_/* $VF was: spr┏‣﻿— */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public sprbjga(String s, String s1, sprryga sprryga, String s2, String s3) {
      super(s, s1);
      this.spr_u2018_ = true;
      this.spr_u2031_ = new sprwvn();
      this.spr_u2020_ = sprryga;
      this.spr_u2019_ = s2;
      this.spr_u2026_ = s3;
   }

   public void spr_u201C__u2023__uFEFF__u2014_/* $VF was: spr“‣﻿— */(sprwvn sprwvn) {
      this.spr_u2031_ = sprwvn;
   }

   public String spr_u2586__u2023__uFEFF__u2014_/* $VF was: spr▆‣﻿— */() {
      return this.spr_u2449__u2023__uFEFF__u2014_/* $VF was: spr⑉‣﻿— */();
   }

   public sprwvn spr_uFEFF__u2014__u2023__uFEFF__u2014_/* $VF was: spr﻿—‣﻿— */() {
      return this.spr_u2031_;
   }

   public String spr_u2449__u2023__uFEFF__u2014_/* $VF was: spr⑉‣﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u25A6__u2023__uFEFF__u2014_(com.spire.presentation.packages.sprdtga arg0) {
      if (arg0 == null) {
         return;
      } else {
         java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprdtga)(arg0)).spr_u232D__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprklga)(this)).spr_u201C_ = recoveredValue0;
         java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprdtga)(arg0)).spr_u257B__u2513_();
         ((com.spire.presentation.packages.sprklga)(this)).spr_u2020_ = recoveredValue1;
         return;
      }
   }

   public String spr_u232E__u2023__uFEFF__u2014_/* $VF was: spr⌮‣﻿— */() {
      return this.spr_u2019_;
   }

   public String spr_u2156__u2022__uFEFF__u2014_/* $VF was: spr⅖•﻿— */() {
      return this.spr_u232E__u2023__uFEFF__u2014_/* $VF was: spr⌮‣﻿— */();
   }

   public String spr_u2528__u232E_/* $VF was: spr┨⌮ */() {
      return this.spr_u2020_.spr_u2528__u232E_/* $VF was: spr┨⌮ */();
   }
}
