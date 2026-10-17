package com.spire.presentation;

import com.spire.presentation.packages.sprfib;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.spruvy;
import com.spire.presentation.packages.sprvfia;
import com.spire.presentation.packages.sprxt;
import java.util.concurrent.atomic.AtomicIntegerArray;

public class PptObject implements sprxt {
   private int spr_u2026_;
   public boolean spr_u203C_;
   private Object spr_u201D_;
   private Presentation spr_u2031_;

   public int spr_u224C__u2539_/* $VF was: spr≌┹ */() {
      int[] aint = null;
      return new AtomicIntegerArray(aint).incrementAndGet(this.spr_u2026_);
   }

   public void spr_u222D__u2538_/* $VF was: spr∭┸ */(Object object) {
      if (object == null) {
         throw new NullPointerException("parent");
      }

      this.spr_u201D_ = object;
   }

   public Presentation spr_u222C__u2539_/* $VF was: spr∬┹ */() {
      return this.spr_u2031_;
   }

   public Object[] spr_u254B__u2538_/* $VF was: spr╋┸ */(Class[] aclass) {
      int i = 0;
      Presentation presentation = (Presentation)this.spr_u201D_;
      Object[] aobject1 = new Object[aclass.length];
      boolean flag = true;
      Object[] aobject = aobject1;

      while (i <= 100) {
         if (presentation == null) {
            return aobject;
         }

         int a;
         if ((a = sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(aclass, presentation.getClass(), 0, aclass.length)) != -1) {
            aobject[a] = presentation;
         }

         i++;
         presentation = (Presentation)presentation.getParent();
         if (presentation == null) {
            return aobject;
         }
      }

      throw new IllegalArgumentException(spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("KNILT\u0007D^DKB\u0007CBSBDSBC\t"));
   }

   public void spr_u203B__u2539_/* $VF was: spr※┹ */() {
      Presentation a;
      if (this instanceof Presentation && (a = (Presentation)this).spr_u2547__u2154_/* $VF was: spr╇⅔ */() != null && a.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u257D_ != null) {
         a.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u257D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public PptObject() {
   }

   public Object spr_u233C__u2538_/* $VF was: spr⌼┸ */(Class oclass, boolean i) {
      return spr_u222C__u2538_/* $VF was: spr∬┸ */(this.spr_u201D_, oclass, (boolean)i);
   }

   public static Object spr_u222C__u2538_/* $VF was: spr∬┸ */(Object object, Class oclass, boolean i) {
      if (oclass == null) {
         throw new NullPointerException(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("< >$\"5\u00188<$"));
      }

      int j = 0;
      Presentation presentation = (Presentation)object;
      boolean k = oclass.isInterface();

      while (j <= 100) {
         if (presentation == null) {
            return presentation;
         }

         sprvfia sprvfia = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(presentation);
         if (!k) {
            if (sprvfia.equals(oclass)) {
               return presentation;
            }

            if (i && sprvfia.spr_u2579__u222E__uFEFF__u2014_/* $VF was: spr╹∮﻿— */(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(oclass))) {
               return presentation;
            }
         } else if (sprvfia.spr_u25D1__u2242__uFEFF__u2014_/* $VF was: spr◑≂﻿— */(oclass.getName(), false) != null) {
            return presentation;
         }

         j++;
         presentation = (Presentation)presentation.getParent();
         if (presentation == null) {
            return presentation;
         }
      }

      throw new IllegalArgumentException(spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("KNILT\u0007D^DKB\u0007CBSBDSBC\t"));
   }

   public int spr_u00A7__u2538_/* $VF was: spr§┸ */() {
      int[] aint = null;
      return new AtomicIntegerArray(aint).incrementAndGet(this.spr_u2026_);
   }

   public Object spr_u2500__u2538_/* $VF was: spr─┸ */(Class[] aclass) {
      int i = 0;
      Presentation presentation = (Presentation)this.getParent();

      while (i <= 100) {
         if (presentation == null) {
            return presentation;
         }

         if (sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(aclass, presentation.getClass(), 0, aclass.length) != -1) {
            return presentation;
         }

         i++;
         presentation = (Presentation)presentation.getParent();
         if (presentation == null) {
            return presentation;
         }
      }

      throw new IllegalArgumentException(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("-%/'2l\"5\" $l%)5)\"8$(o"));
   }

   public Object getParent() {
      return this.spr_u201D_;
   }

   public int spr_u215F__u252C_/* $VF was: spr⅟┬ */() {
      return this.spr_u2026_;
   }

   public Presentation spr_u2155__u252C_/* $VF was: spr⅕┬ */() {
      return this.spr_u2031_;
   }

   public PptObject(Presentation presentation, Object object) {
      this();
      if (presentation == null) {
         throw new NullPointerException(spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("FWWKNDFSNHI"));
      }

      if (object == null) {
         throw new NullPointerException("parent");
      }

      this.spr_u2031_ = presentation;
      this.spr_u201D_ = object;
   }

   @Override
   public void dispose() {
      if (!this.spr_u203C_) {
         this.spr_u203B__u2539_/* $VF was: spr※┹ */();
         this.spr_u203C_ = true;
      }
   }

   public void checkDisposed() {
      if (this.spr_u203C_) {
         throw new IllegalStateException(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f.!1#/)/8a$ ?a.$)/l%%2<.?$(o"));
      }
   }

   public static Object spr_u2020__u2539_/* $VF was: spr†┹ */(Object object, Class oclass) {
      return spr_u222C__u2538_/* $VF was: spr∬┸ */(object, oclass, true);
   }

   public Object spr_u25A4__u2538_/* $VF was: spr▤┸ */(Class oclass) {
      return spr_u2020__u2539_/* $VF was: spr†┹ */(this.spr_u201D_, oclass);
   }
}
