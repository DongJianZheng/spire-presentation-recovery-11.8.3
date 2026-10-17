package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;

public final class sprpnja implements Cloneable {
   private byte[][] spr_u00AE_;
   private byte[][] spr_u00A9_;
   private String spr_u2019_;
   private String spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private sprlzia spr_u2020_;
   private String spr_u2026_;
   private String spr_u203C_;
   private String spr_u201D_;
   private sprlzia spr_u2031_ = new sprlzia();

   public sprpnja() {
      this.spr_u2020_ = new sprlzia();
   }

   public static sprpnja[] spr_u232B__u233B__uFEFF__u2014_/* $VF was: spr⌫⌻﻿— */() {
      HashMap hashmap;
      sprpnja[] asprpnja1 = new sprpnja[(hashmap = spribga.spr_u258A__u2020__uFEFF__u2014_/* $VF was: spr▊†﻿— */()).size()];
      int j = 1;
      sprpnja[] asprpnja = asprpnja1;
      int i = 0;
      Iterator iterator;
      Iterator iterator1 = iterator = hashmap.values().iterator();

      while (iterator1.hasNext()) {
         sprpnja sprpnjax = (sprpnja)iterator.next();
         iterator1 = iterator;
         j = i;
         asprpnja[i] = new sprpnja();
         asprpnja[i].spr_u2031_ = sprpnjax.spr_u2031_;
         asprpnja[i].spr_u2020_ = sprpnjax.spr_u2020_;
         asprpnja[i].spr_u201D_ = sprpnjax.spr_u201D_;
         asprpnja[i].spr_u203C_ = sprpnjax.spr_u203C_;
         asprpnja[i].spr_u2018_ = sprpnjax.spr_u2018_;
         asprpnja[i].spr_u00B6_ = sprpnjax.spr_u00B6_;
         asprpnja[i].spr_u2019_ = sprpnjax.spr_u2019_;
         asprpnja[i].spr_u2026_ = sprpnjax.spr_u2026_;
         asprpnja[i].spr_u00A9_ = sprpnjax.spr_u00A9_;
         sprpnja sprpnjax__local46_18 = asprpnja[i];
         i++;
         sprpnjax__local46_18.spr_u00AE_ = sprpnjax__local46_18.spr_u00AE_;
         asprpnja[j].spr_u201C_ = sprpnjax__local46_18.spr_u201C_;
      }

      return asprpnja;
   }

   public sprlzia spr_u322F__u20E0__u233B__uFEFF__u2014_/* $VF was: spr㈯⃠⌻﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u2023__u233B__uFEFF__u2014_/* $VF was: spr‣⌻﻿— */(String s) {
      this.spr_u203C_ = s;
   }

   public void spr_u258E__u251F_/* $VF was: spr▎┟ */(sprlzia sprlzia) {
      sprlzia.spr_u2339__u232B__uFEFF__u2014_/* $VF was: spr⌹⌫﻿— */(this.spr_u2031_);
   }

   public String spr_u2449__u233B__uFEFF__u2014_/* $VF was: spr⑉⌻﻿— */() {
      return this.spr_u00B6_;
   }

   public void spr_uFE3C__u233C__uFEFF__u2014_/* $VF was: spr︼⌼﻿— */(sprlzia sprlzia) {
      sprlzia.spr_u2339__u232B__uFEFF__u2014_/* $VF was: spr⌹⌫﻿— */(this.spr_u2020_);
   }

   public int spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return this.spr_u2018_;
   }

   public byte[][] spr_u2020__u233B__uFEFF__u2014_/* $VF was: spr†⌻﻿— */() {
      return this.spr_u00A9_;
   }

   public sprlzia spr_u2022__u251F_/* $VF was: spr•┟ */() {
      return this.spr_u2031_;
   }

   public void spr_u2103__u233B__uFEFF__u2014_/* $VF was: spr℃⌻﻿— */(byte[][] abyte) {
      this.spr_u00AE_ = abyte;
   }

   public void spr_u2158__u233B__uFEFF__u2014_/* $VF was: spr⅘⌻﻿— */(String s) {
      this.spr_u00B6_ = s;
   }

   public void spr_u2554__u21C7_/* $VF was: spr╔⇇ */(int i) {
      this.spr_u201C_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 3 ^ 5;
      int k1 = 4 << 4 ^ 1 << 1;
      int l1 = (3 ^ 5) << 4 ^ 1 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u2502__u233B__uFEFF__u2014_/* $VF was: spr│⌻﻿— */(String s) {
      this.spr_u2019_ = s;
   }

   public byte[][] spr_u25A6__u2339__uFEFF__u2014_/* $VF was: spr▦⌹﻿— */() {
      return this.spr_u00AE_;
   }

   public void spr_u2534__u233A__uFEFF__u2014_/* $VF was: spr┴⌺﻿— */(String s) {
      this.spr_u2026_ = s;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201C_;
   }

   public void spr_u2247__u2507_/* $VF was: spr≇┇ */(int i) {
      this.spr_u2018_ = i;
   }

   public static sprpnja[] spr_u215C__u2339__uFEFF__u2014_/* $VF was: spr⅜⌹﻿— */() {
      HashMap hashmap;
      sprpnja[] asprpnja1 = new sprpnja[(hashmap = spribga.spr_u215B__u2020__uFEFF__u2014_/* $VF was: spr⅛†﻿— */()).size()];
      boolean flag = true;
      sprpnja[] asprpnja = asprpnja1;
      int i = 0;

      for (Object __recoveredObject157 : hashmap.values()) { sprpnja sprpnjax = (sprpnja)__recoveredObject157;
         try {
            int j = i;
            sprpnja sprpnjax__local160_21 = (sprpnja)sprpnjax.clone();
            i++;
            asprpnja[j] = sprpnjax__local160_21;
         } catch (CloneNotSupportedException clonenotsupportedexception) {
            throw new RuntimeException(clonenotsupportedexception);
         }
      }

      return asprpnja;
   }

   public void spr_u2554__u2339__uFEFF__u2014_/* $VF was: spr╔⌹﻿— */(String s) {
      this.spr_u201D_ = s;
   }

   public String spr_u2556__u2339__uFEFF__u2014_/* $VF was: spr╖⌹﻿— */() {
      return this.spr_u2019_;
   }

   public String spr_u2102__u2339__uFEFF__u2014_/* $VF was: sprℂ⌹﻿— */() {
      return this.spr_u203C_;
   }

   public String spr_u2578__u233A__uFEFF__u2014_/* $VF was: spr╸⌺﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u215A__u2339__uFEFF__u2014_/* $VF was: spr⅚⌹﻿— */(byte[][] abyte) {
      this.spr_u00A9_ = abyte;
   }

   public String spr_u2031__u2516_/* $VF was: spr‱┖ */() {
      return this.spr_u2026_;
   }
}
