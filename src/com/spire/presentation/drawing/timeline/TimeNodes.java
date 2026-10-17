package com.spire.presentation.drawing.timeline;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprbar;
import com.spire.presentation.packages.sprbdr;
import com.spire.presentation.packages.sprbvq;
import com.spire.presentation.packages.sprcfr;
import com.spire.presentation.packages.sprdbr;
import com.spire.presentation.packages.sprdvq;
import com.spire.presentation.packages.sprefr;
import com.spire.presentation.packages.spreiia;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhdr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprigr;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprvfia;
import com.spire.presentation.packages.sprpar;
import com.spire.presentation.packages.sprqcr;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxfr;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class TimeNodes implements sproq {
   private static spralq spr_u2020_ = new spralq();
   private static Object[] spr_u2026_;
   public TimeNode spr_u203C_;
   private static spralq spr_u201D_ = new spralq();
   private sprwvn spr_u2031_ = new sprwvn();

   public void remove(TimeNode timenode) {
      this.spr_u2031_.remove(timenode);
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
      sprhfr sprhfrx;
      sprhfr sprhfrx__local43_14 = sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1);
      this.spr_u2031_.clear();
      if (sprhfrx__local43_14 != null) {
         Iterator iterator = sprhfrx__local43_14.iterator();

         while (iterator.hasNext()) {
            sprhfr sprhfrxxx;
            if ((sprhfrxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null) {
               this.spr_u2328__u253A_/* $VF was: spr⌨┺ */(sprhfrxxx);
            }
         }
      }
   }

   public TimeNodes(TimeNode timenode) {
      this.spr_u203C_ = null;
      this.spr_u203C_ = timenode;
   }

   public void spr_u2328__u253A_/* $VF was: spr⌨┺ */(sprhfr sprhfr) throws DocumentReadException, IllegalAccessException, InvocationTargetException, InstantiationException {
      spreiia a;
      if ((a = (spreiia)spr_u201D_.get(sprhfr.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) != null) {
         TimeNode ax;
         TimeNode timenode1 = ax = (TimeNode)a.spr_u222F__u2242__uFEFF__u2014_/* $VF was: spr∯≂﻿— */(spr_u2026_);
         ax.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
         timenode1.spr_uFE3C_ = this;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, ax);
      }
   }

   public TimeNode get(int i) {
      return (TimeNode)this.spr_u2031_.get(i);
   }

   static {
      Object[] aobject = new Object[0];
      boolean flag = true;
      spr_u2026_ = aobject;
      spr_u2521__u253A_/* $VF was: spr┡┺ */("par", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprdbr.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("seq", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprcfr.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("excl", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprbvq.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("anim", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprbdr.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("animClr", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprbar.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("animEffect", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprhdr.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("animMotion", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprefr.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("animRot", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprqcr.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("animScale", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprigr.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("cmd", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprdvq.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("set", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprxfr.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("audio", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(TimeNodeAudioEx.class));
      spr_u2521__u253A_/* $VF was: spr┡┺ */("video", spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprpar.class));
   }

   public void spr_u2042__u253A_/* $VF was: spr⁂┺ */(spralq spralq) {
      int a;
      int j = a = 0;

      while (j < this.getCount()) {
         if (!this.get(a).spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq)) {
            j = a;
            this.removeAt(a);
         } else {
            this.get(a).spr_u2042__u253A_/* $VF was: spr⁂┺ */(spralq);
            j = ++a;
         }
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.getCount() != 0) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
         Iterator a;
         Iterator iterator1 = a = this.spr_u2031_.iterator();

         while (iterator1.hasNext()) {
            TimeNode timenode = (TimeNode)a.next();
            String ax = (String)spr_u2020_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(timenode));
            iterator1 = a;
            timenode.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */(ax, s1));
         }
      }
   }

   public void clear() {
      this.spr_u2031_.clear();
   }

   public int spr_u2538__u253A_/* $VF was: spr┸┺ */(TimeNode timenode) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */((timenode.spr_uFE3C_ = this).spr_u2031_, timenode);
   }

   public void removeAt(int i) {
      this.spr_u2031_.remove(i);
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }
   private static void spr_u2521__u253A_(String name, sprvfia type) {
      spr_u201D_.put(name, type.spr_u2520__u2242__uFEFF__u2014_(52, null, sprvfia.spr_u203C_, null));
      spr_u2020_.put(type, name);
   }
}
