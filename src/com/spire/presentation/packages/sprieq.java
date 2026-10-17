package com.spire.presentation.packages;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class sprieq implements spreca {
   private sprqgq spr_u2021_ = null;
   private Map<String, String> spr_u2022_;
   private String spr_u00AE_;
   public final String spr_u00A9_ = "1.0.0";
   private String spr_u2019_;
   private String spr_u00B6_;
   private static final Object spr_u201C_ = new Object();
   private String spr_u2018_;
   private String spr_u2020_;
   private static sprieq spr_u2026_;
   private String spr_u203C_;
   public static String spr_u201D_;
   public final String spr_u2031_ = "o";

   @Override
   public void spr_u2551__u00AE_/* $VF was: spr║® */(String s) {
      this.spr_u2528__u2530_/* $VF was: spr┨┰ */().spr_u2551__u00AE_/* $VF was: spr║® */(s);
   }

   @Override
   public String spr_u253F__u00AE_/* $VF was: spr┿® */() {
      return this.spr_u2019_;
   }

   public void spr_u250A__u2531_/* $VF was: spr┊┱ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         this.spr_u00AE_ = sprazia.spr_u2102__u2326__uFEFF__u2014_/* $VF was: sprℂ⌦﻿— */();
      } else {
         if (!sprsyia.spr_u2547__u2516_/* $VF was: spr╇┖ */(s)) {
            sprsyia.spr_u3181__u2326__uFEFF__u2014_/* $VF was: sprㆁ⌦﻿— */(s);
         }

         if (s.indexOf(s.length() - 1) == sprazia.spr_u201C_) {
            this.spr_u00AE_ = s;
         } else {
            this.spr_u00AE_ = new StringBuilder().insert(0, s).append(sprazia.spr_u201C_).toString();
         }
      }
   }

   public static sprieq spr_u2592__u2534_/* $VF was: spr▒┴ */() {
      return spr_u2026_;
   }

   @Override
   public String spr_u2589__u00AE_/* $VF was: spr▉® */() {
      return this.spr_u00AE_;
   }

   public void spr_u2157__u2531_/* $VF was: spr⅗┱ */(Map<String, String> map) {
      this.spr_u2022_ = map;
   }

   @Override
   public Map<String, String> spr_u2533__u00AE_/* $VF was: spr┳® */() {
      return this.spr_u2022_;
   }

   @Override
   public String spr_u2539__u00AE_/* $VF was: spr┹® */() {
      return this.spr_u2528__u2530_/* $VF was: spr┨┰ */().spr_u2539__u00AE_/* $VF was: spr┹® */();
   }

   public void spr_u257F__u2531_/* $VF was: spr╿┱ */(String s) {
      this.spr_u2019_ = s;
   }

   @Override
   public String spr_u2339__u00AE_/* $VF was: spr⌹® */() {
      return null;
   }

   @Override
   public String spr_u2589__u00A9_/* $VF was: spr▉© */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2587__u00A9_/* $VF was: spr▇© */(String s) {
      this.spr_u2020_ = s;
   }

   public String spr_u2513__u2531_/* $VF was: spr┓┱ */() {
      return this.spr_u203C_;
   }

   @Override
   public String spr_u232C__u00AE_/* $VF was: spr⌬® */() {
      return this.spr_u2528__u2530_/* $VF was: spr┨┰ */().spr_u232C__u00AE_/* $VF was: spr⌬® */();
   }

   public static void spr_u2517__u2530_/* $VF was: spr┗┰ */(sprieq sprieq) {
      synchronized (spr_u201C_) {
         spr_u2026_ = sprieq;
      }
   }

   @Override
   public int spr_u2530__u00AE_/* $VF was: spr┰® */() {
      return 0;
   }

   public void spr_u244A__u2531_/* $VF was: spr⑊┱ */(String s, String s1) {
      this.spr_u2022_.put(s, s1);
   }

   public sprieq(String s, String s1, String s2) {
      this.spr_u2020_ = null;
      this.spr_u2019_ = null;
      this.spr_u00B6_ = "o";
      this.spr_u00AE_ = sprazia.spr_u2102__u2326__uFEFF__u2014_/* $VF was: sprℂ⌦﻿— */();
      this.spr_u203C_ = "/v1/chatgpt";
      this.spr_u2022_ = new HashMap<>();
      if (null == s2 || "".equals(s2)) {
         s2 = "https://api.e-iceblue.cn";
      }

      this.spr_u251C__u2531_/* $VF was: spr├┱ */(s2);
      this.spr_u2551__u00AE_/* $VF was: spr║® */(s2);
      this.spr_u257F__u2531_/* $VF was: spr╿┱ */(s);
      this.spr_u2587__u00A9_/* $VF was: spr▇© */(s1);
   }

   public void spr_u25A4__u2531_/* $VF was: spr▤┱ */(String s) {
      this.spr_u2018_ = s;
   }

   public void spr_u2536__u2530_/* $VF was: spr┶┰ */(String s) {
      this.spr_u203C_ = s;
   }

   public static final Exception spr_u2447__u2530_/* $VF was: spr⑇┰ */(String s, sprkaq sprkaq) throws IOException {
      int i;
      if ((i = sprkaq.spr_u2591__u2534_/* $VF was: spr░┴ */()) >= 400) {
         return new sprseq(i, sprkaq.spr_u21C6__u00AE_/* $VF was: spr⇆® */().spr_u2529__u2536_/* $VF was: spr┩┶ */());
      } else {
         return i == 0 ? new sprseq(i, sprkaq.spr_u21A0__u2533_/* $VF was: spr↠┳ */()) : null;
      }
   }

   public sprqgq spr_u2528__u2530_/* $VF was: spr┨┰ */() {
      if (this.spr_u2021_ == null) {
         this.spr_u2021_ = new sprqgq(this);
      }

      return this.spr_u2021_;
   }

   public sprieq(String s, String s1) {
      this.spr_u2020_ = null;
      this.spr_u2019_ = null;
      this.spr_u00B6_ = "o";
      this.spr_u00AE_ = sprazia.spr_u2102__u2326__uFEFF__u2014_/* $VF was: sprℂ⌦﻿— */();
      this.spr_u203C_ = "/v1/chatgpt";
      this.spr_u2022_ = new HashMap<>();
      this.spr_u257F__u2531_/* $VF was: spr╿┱ */(s);
      this.spr_u2587__u00A9_/* $VF was: spr▇© */(s1);
   }

   @Override
   public String spr_u2531__u00AE_/* $VF was: spr┱® */() {
      return this.spr_u2018_;
   }

   public static String spr_u2556__u2531_/* $VF was: spr╖┱ */() {
      if (spr_u201D_ == null) {
         String s = System.getProperty("user.dir");
         spr_u201D_ = new sprzdja(s).spr_u251C__u2535_/* $VF was: spr├┵ */().spr_u222F__u2026_/* $VF was: spr∯… */().spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2551__u250C_/* $VF was: spr║┌ */();
      }

      return spr_u201D_;
   }

   public sprieq spr_u2557__u2531_/* $VF was: spr╗┱ */(sprqgq sprqgq) {
      this.spr_u2021_ = sprqgq;
      return this;
   }

   @Override
   public String spr_u253D__u00AE_/* $VF was: spr┽® */() {
      return null;
   }

   public sprieq spr_u251C__u2531_/* $VF was: spr├┱ */(String s) {
      this.spr_u2528__u2530_/* $VF was: spr┨┰ */().spr_u251C__u2531_/* $VF was: spr├┱ */(s);
      return this;
   }
}
