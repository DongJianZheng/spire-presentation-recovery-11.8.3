package com.spire.presentation.packages;

import java.lang.reflect.Constructor;

public abstract class sprybja extends sprjeq {
   private String spr_u201D_;
   private long spr_u2031_;

   public static <T extends sprybja> T spr_u258F__u232D__uFEFF__u2014_/* $VF was: spr▏⌭﻿— */(Class<T> oclass, long i) {
      String s = spr_u253B__u252F_/* $VF was: spr┻┯ */(oclass, i);

      try {
         Class[] aclass = new Class[2];
         boolean flag = true;
         aclass[0] = long.class;
         aclass[1] = String.class;
         Constructor constructor = oclass.getConstructor(aclass);
         Object[] aobject = new Object[2];
         flag = true;
         aobject[0] = i;
         aobject[1] = s;
         return (T)constructor.newInstance(aobject);
      } catch (Exception exception) {
         throw new spreica();
      }
   }

   @Override
   public int hashCode() {
      return (int)this.spr_u2031_;
   }

   @Override
   public final long spr_u25A7__u2530_/* $VF was: spr▧┰ */() {
      return this.spr_u2031_;
   }

   public sprybja(long i, String s) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = s;
   }

   @Override
   public boolean equals(Object object) {
      sprybja sprybja;
      return object instanceof sprybja
         ? (sprybja = (sprybja)object).spr_u2031_ == this.spr_u2031_ && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprybja.spr_u201D_, this.spr_u201D_)
         : false;
   }

   public <T extends sprybja> T spr_u201D__u232D__uFEFF__u2014_/* $VF was: spr”⌭﻿— */(T sprybja) {
      return spr_u258F__u232D__uFEFF__u2014_/* $VF was: spr▏⌭﻿— */((Class<T>)this.getClass(), this.spr_u25A7__u2530_/* $VF was: spr▧┰ */() ^ sprybja.spr_u25A7__u2530_/* $VF was: spr▧┰ */());
   }

   public <T extends sprybja> T spr_u2153__u232C__uFEFF__u2014_/* $VF was: spr⅓⌬﻿— */(T sprybja) {
      return spr_u258F__u232D__uFEFF__u2014_/* $VF was: spr▏⌭﻿— */((Class<T>)this.getClass(), this.spr_u25A7__u2530_/* $VF was: spr▧┰ */() | sprybja.spr_u25A7__u2530_/* $VF was: spr▧┰ */());
   }

   public <T extends sprybja> T spr_u2157__u232D__uFEFF__u2014_/* $VF was: spr⅗⌭﻿— */(T sprybja) {
      return spr_u258F__u232D__uFEFF__u2014_/* $VF was: spr▏⌭﻿— */((Class<T>)this.getClass(), this.spr_u25A7__u2530_/* $VF was: spr▧┰ */() & sprybja.spr_u25A7__u2530_/* $VF was: spr▧┰ */());
   }

   @Override
   public final String spr_u322D__u20DF__u2530_/* $VF was: spr㈭⃟┰ */() {
      return this.spr_u201D_;
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprjeq recoveredValue0 = (com.spire.presentation.packages.sprjeq)((java.lang.Object)(arg0));
      super.spr_u25CD__u2530_((com.spire.presentation.packages.sprjeq)(recoveredValue0));
      return;
   }

   public java.lang.Object recoveryBridge$199f777b00f5() {
      com.spire.presentation.packages.sprjeq recoveredValue0 = super.spr_u215C__u2530_();
      return (java.lang.Object)(recoveredValue0);
   }

}
