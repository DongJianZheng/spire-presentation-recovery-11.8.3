package com.spire.presentation.packages;

import java.util.Iterator;

public class sprplha extends spramha {
   private sprbjga spr_u2026_;
   private boolean spr_u203C_;
   private String spr_u201D_;
   private sprppga spr_u2031_;

   public void spr_u2021__u21A0__uFEFF__u2014_/* $VF was: spr‡↠﻿— */(int i, String[] astring, String[] astring1) {
      String s;
      sprplha sprplha;
      if (i != -1) {
         Object[] aobject = new Object[3];
         boolean flag3 = true;
         aobject[0] = "[";
         aobject[1] = i;
         aobject[2] = "]";
         s = sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
         sprplha = this;
      } else {
         s = "[]";
         sprplha = this;
      }

      sprciga sprciga;
      if ((sprciga = (sprciga)sprplha.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2553__u2019_/* $VF was: spr╓’ */() == 3) {
         Object object = null;
         String[] astring3 = new String[1];
         boolean flag = true;
         astring3[0] = (String)object;
         String[] astring2 = astring3;
         ((sprplha)sprciga.spr_u2516__u2022__uFEFF__u2014_/* $VF was: spr┖•﻿— */().spr_u2578__u2023__uFEFF__u2014_/* $VF was: spr╸‣﻿— */()).spr_u2021__u21A0__uFEFF__u2014_/* $VF was: spr‡↠﻿— */(-1, astring2, astring1);
         object = astring2[0];
         String[] astring6 = new String[2];
         boolean flag2 = true;
         astring6[0] = (String)object;
         astring6[1] = s;
         astring[0] = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring6);
      } else if (sprciga.spr_u2516__u2022__uFEFF__u2014_/* $VF was: spr┖•﻿— */() != null) {
         String[] astring5 = new String[2];
         boolean flag1 = true;
         astring5[0] = sprciga.spr_u2516__u2022__uFEFF__u2014_/* $VF was: spr┖•﻿— */().spr_u232E__u2023__uFEFF__u2014_/* $VF was: spr⌮‣﻿— */();
         astring5[1] = s;
         astring[0] = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring5);
         astring1[0] = sprciga.spr_u2516__u2022__uFEFF__u2014_/* $VF was: spr┖•﻿— */().spr_u257B__u2513_/* $VF was: spr╻┓ */();
      } else {
         String[] astring4 = new String[2];
         boolean flag4 = true;
         astring4[0] = sprciga.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u232E__u2023__uFEFF__u2014_/* $VF was: spr⌮‣﻿— */();
         astring4[1] = s;
         astring[0] = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring4);
         astring1[0] = sprciga.spr_u3028__u2031__uFEFF__u2014_/* $VF was: spr〨‱﻿— */();
      }
   }

   public sprciga spr_u250E__u2030__uFEFF__u2014_/* $VF was: spr┎‰﻿— */(String s, String s1) {
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprciga sprciga;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprciga = (sprciga)iterator.next()).spr_u2247__u2022__uFEFF__u2014_/* $VF was: spr≇•﻿— */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprciga.spr_u257B__u2513_/* $VF was: spr╻┓ */(), s1)) {
            return sprciga;
         }
      }

      return null;
   }

   public sprciga spr_u2018__u21A0__uFEFF__u2014_/* $VF was: spr‘↠﻿— */() {
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprciga sprciga;
         if ((sprciga = (sprciga)iterator.next()).spr_u2513__u2031__uFEFF__u2014_/* $VF was: spr┓‱﻿— */()) {
            return sprciga;
         }
      }

      return null;
   }

   public boolean spr_u244A__u21A0__uFEFF__u2014_/* $VF was: spr⑊↠﻿— */() {
      return this.spr_u2506__u21A0__uFEFF__u2014_/* $VF was: spr┆↠﻿— */() != null;
   }

   public String spr_u232E__u21A0__uFEFF__u2014_/* $VF was: spr⌮↠﻿— */() {
      sprciga sprciga;
      return (sprciga = (sprciga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u2516__u2022__uFEFF__u2014_/* $VF was: spr┖•﻿— */() != null
         ? sprawga.spr_u251D__u21A1__uFEFF__u2014_/* $VF was: spr┝↡﻿— */(sprciga.spr_u2516__u2022__uFEFF__u2014_/* $VF was: spr┖•﻿— */().spr_u232E__u2023__uFEFF__u2014_/* $VF was: spr⌮‣﻿— */())
         : sprawga.spr_u251D__u21A1__uFEFF__u2014_/* $VF was: spr┝↡﻿— */(sprciga.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u232E__u2023__uFEFF__u2014_/* $VF was: spr⌮‣﻿— */());
   }

   public String spr_u232D__u2031__uFEFF__u2014_/* $VF was: spr⌭‱﻿— */() {
      return this.spr_u201D_;
   }

   public sprciga spr_u233C__u21A0__uFEFF__u2014_/* $VF was: spr⌼↠﻿— */(Object object, int i, Object object1) {
      if (this.spr_u2031_.size() == 1) {
         return (sprciga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
      }

      if (this.spr_u201D_ != null && i != -1) {
         Object[] aobject;
         if ((aobject = (Object[])sprpjga.spr_u2582__u2521_/* $VF was: spr▂┡ */(object, this.spr_u201D_)) == null || i >= aobject.length) {
            String[] astring = new String[3];
            boolean flag = true;
            astring[0] = sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0\u0013\u000f\u001c\u0015\u0014\u001d]\u0016\u000fY\u0010\u0010\u000e\n\u0014\u0017\u001aY\u001e\u0011\u0012\u0010\u001e\u001c]\u001c\u0013\f\u0010Y\u000b\u0018\u0011\f\u0018Y\u0014\u0017]\u0014\u0018\u0014\u001f\u001c\u000fYZ"
            );
            astring[1] = this.spr_u201D_;
            astring[2] = sprnoda.spr_u2156__u201C_/* $VF was: spr⅖“ */("5c");
            throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
         }

         Object object2;
         if (spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */((object2 = aobject[i]).getClass()).spr_u2042__u222F__uFEFF__u2014_/* $VF was: spr⁂∯﻿— */()) {
            object2 = ((sprjeq)object2).spr_u25A7__u2530_/* $VF was: spr▧┰ */();
         }

         Iterator iterator1 = this.spr_u2031_.iterator();

         while (iterator1.hasNext()) {
            sprciga sprciga;
            if ((sprciga = (sprciga)iterator1.next()).spr_u2538__u2022__uFEFF__u2014_/* $VF was: spr┸•﻿— */() != null && sprciga.spr_u2538__u2022__uFEFF__u2014_/* $VF was: spr┸•﻿— */().equals(object2)) {
               return sprciga;
            }
         }
      } else {
         if (object1 == null) {
            return null;
         }

         sprvfia sprvfia = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(object1);
         Iterator iterator = this.spr_u2031_.iterator();

         while (iterator.hasNext()) {
            sprciga sprcigax;
            if ((sprcigax = (sprciga)iterator.next()).spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2583_/* $VF was: spr▃ */() == sprvfia) {
               return sprcigax;
            }
         }
      }

      return null;
   }

   @Override
   public int hashCode() {
      return super.hashCode();
   }

   public void spr_u2504__u21A1__uFEFF__u2014_/* $VF was: spr┄↡﻿— */(sprppga sprppga) {
      this.spr_u2031_ = sprppga;
   }

   @Override
   public boolean equals(Object object) {
      sprplha sprplha = object instanceof sprplha ? (sprplha)object : null;
      if (sprplha == null) {
         return false;
      }

      if (this.spr_u2031_.size() != sprplha.spr_u2031_.size()) {
         return false;
      }

      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = ++i) {
         if (!this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).equals(sprplha.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i))) {
            return false;
         }
      }

      return true;
   }

   public sprppga spr_u2242__u21A0__uFEFF__u2014_/* $VF was: spr≂↠﻿— */() {
      return this.spr_u2031_;
   }

   public sprbjga spr_u2506__u21A0__uFEFF__u2014_/* $VF was: spr┆↠﻿— */() {
      if (this.spr_u203C_) {
         return this.spr_u2026_;
      }

      this.spr_u203C_ = true;
      this.spr_u2026_ = ((sprciga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u2516__u2022__uFEFF__u2014_/* $VF was: spr┖•﻿— */();
      if (this.spr_u2026_ == null) {
         return null;
      }

      if (this.spr_u2026_.spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2553__u2019_/* $VF was: spr╓’ */() != 3) {
         return this.spr_u2026_ = null;
      }

      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         if (((sprciga)iterator.next()).spr_u2516__u2022__uFEFF__u2014_/* $VF was: spr┖•﻿— */() != this.spr_u2026_) {
            return this.spr_u2026_ = null;
         }
      }

      return this.spr_u2026_;
   }

   public void spr_u222D__u2022__uFEFF__u2014_/* $VF was: spr∭•﻿— */(String s) {
      this.spr_u201D_ = s;
   }
}
