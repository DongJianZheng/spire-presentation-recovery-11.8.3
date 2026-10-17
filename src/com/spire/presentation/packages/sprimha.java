package com.spire.presentation.packages;

import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.LinkedBlockingQueue;

public class sprimha {
   private static int spr_u2019_ = 2;
   private static int spr_u00B6_ = 1000;
   private static AtomicBoolean spr_u201C_ = new AtomicBoolean(false);
   private static int spr_u2018_ = 500;
   private static final Object spr_u2020_ = new Object();
   private static sprqkha spr_u2026_ = new sprqkha(sprimha.spr_u2031_);
   private static sprvrx<Future<?>> spr_u203C_ = new sprvrx<>();
   private static ThreadPoolExecutor spr_u201D_;
   private static int spr_u2031_ = 2;

   public static void spr_u2502__u21C6__uFEFF__u2014_/* $VF was: spr│⇆﻿— */(int[] aint, int[] aint1) {
      aint[0] = spr_u232C__u21C6__uFEFF__u2014_/* $VF was: spr⌬⇆﻿— */().getActiveCount();
   }

   public static boolean spr_u2031__u21C6__uFEFF__u2014_/* $VF was: spr‱⇆﻿— */(sprauda sprauda, Object object) {
      spr_u251B__u21C7__uFEFF__u2014_/* $VF was: spr┛⇇﻿— */(sprauda, object);
      return true;
   }

   public static sprseha spr_u21C6__u21C7__uFEFF__u2014_/* $VF was: spr⇆⇇﻿— */(sprojha sprojha, spriiha spriiha, Object object, sprfoha sprfoha, boolean i) {
      return spr_u2026_.spr_u21C6__u21C7__uFEFF__u2014_/* $VF was: spr⇆⇇﻿— */(sprojha, spriiha, object, sprfoha, (boolean)i);
   }

   public static boolean spr_uFE3C__u21C7__uFEFF__u2014_/* $VF was: spr︼⇇﻿— */(sprauda sprauda) {
      return spr_u251B__u21C7__uFEFF__u2014_/* $VF was: spr┛⇇﻿— */(sprauda, null);
   }

   public static sprseha spr_u2516__u21C7__uFEFF__u2014_/* $VF was: spr┖⇇﻿— */(sprojha sprojha, spriiha spriiha, Object object, long i, boolean j) {
      return spr_u2026_.spr_u2516__u21C7__uFEFF__u2014_/* $VF was: spr┖⇇﻿— */(sprojha, spriiha, object, i, (boolean)j);
   }

   public static boolean spr_u222B__u21C6__uFEFF__u2014_/* $VF was: spr∫⇆﻿— */(int i, int j) {
      spr_u232C__u21C6__uFEFF__u2014_/* $VF was: spr⌬⇆﻿— */().setCorePoolSize(i);
      spr_u2026_.setMaximumPoolSize(i);
      return true;
   }

   public static boolean spr_u251B__u21C7__uFEFF__u2014_/* $VF was: spr┛⇇﻿— */(sprauda sprauda, Object object) {
      synchronized (spr_u2020_) {
         Future future = spr_u232C__u21C6__uFEFF__u2014_/* $VF was: spr⌬⇆﻿— */().submit(new sprtpha(sprauda, object));
         spr_u203C_.add(future);
      }

      spr_u2103__u21C7__uFEFF__u2014_/* $VF was: spr℃⇇﻿— */();
      return true;
   }

   public static sprseha spr_u2339__u21C6__uFEFF__u2014_/* $VF was: spr⌹⇆﻿— */(sprojha sprojha, spriiha spriiha, Object object, int i, boolean j) {
      return spr_u2026_.spr_u2339__u21C6__uFEFF__u2014_/* $VF was: spr⌹⇆﻿— */(sprojha, spriiha, object, i, (boolean)j);
   }

   public static void spr_u252A__u21C7__uFEFF__u2014_/* $VF was: spr┪⇇﻿— */(int[] aint, int[] aint1) {
      aint[0] = spr_u2031_;
   }

   public static boolean spr_u2506__u21C6__uFEFF__u2014_/* $VF was: spr┆⇆﻿— */(int i, int j) {
      spr_u2031_ = i;
      spr_u2026_.setCorePoolSize(i);
      return true;
   }

   public static void spr_u246B__u21C7__uFEFF__u2014_/* $VF was: spr⑫⇇﻿— */(int[] aint, int[] aint1) {
      aint[0] = spr_u232C__u21C6__uFEFF__u2014_/* $VF was: spr⌬⇆﻿— */().getMaximumPoolSize() - spr_u232C__u21C6__uFEFF__u2014_/* $VF was: spr⌬⇆﻿— */().getActiveCount();
   }

   
       public static /* synthetic */ Object spr_u2584__u2022_() {
           return spr_u2020_;
       }

   public static sprvrx spr_u2587__uFE3B_() {
      return spr_u203C_;
   }

   private static java.util.concurrent.ThreadPoolExecutor spr_u232C__u21C6__uFEFF__u2014_() {
      java.util.concurrent.ThreadPoolExecutor recoveredValue0 = com.spire.presentation.packages.sprimha.spr_u201D_;
      if (recoveredValue0 != null) {
         java.util.concurrent.ThreadPoolExecutor recoveredValue1 = com.spire.presentation.packages.sprimha.spr_u201D_;
         return (java.util.concurrent.ThreadPoolExecutor)(recoveredValue1);
      } else {
         java.util.concurrent.ThreadPoolExecutor recoveredValue8 = new java.util.concurrent.ThreadPoolExecutor((int)((com.spire.presentation.packages.sprimha.spr_u2018_)), (int)((com.spire.presentation.packages.sprimha.spr_u2018_)), (long)(0L), (java.util.concurrent.TimeUnit)((java.util.concurrent.TimeUnit.MILLISECONDS)), (java.util.concurrent.BlockingQueue)((new java.util.concurrent.LinkedBlockingQueue())));
         com.spire.presentation.packages.sprimha.spr_u201D_ = recoveredValue8;
         java.util.concurrent.ThreadPoolExecutor recoveredValue9 = com.spire.presentation.packages.sprimha.spr_u201D_;
         return (java.util.concurrent.ThreadPoolExecutor)(recoveredValue9);
      }
   }

   private static void spr_u2103__u21C7__uFEFF__u2014_() {
      java.util.concurrent.atomic.AtomicBoolean recoveredValue0 = com.spire.presentation.packages.sprimha.spr_u201C_;
      boolean recoveredValue1 = ((java.util.concurrent.atomic.AtomicBoolean)(recoveredValue0)).compareAndSet((boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         return;
      } else {
         com.spire.presentation.packages.sprziha recoveredValue5 = new com.spire.presentation.packages.sprziha((com.spire.presentation.packages.spryup)((new com.spire.presentation.packages.sprqeha())));
         ((com.spire.presentation.packages.sprziha)(recoveredValue5)).spr_u25D1__u2018_();
         return;
      }
   }

   public static java.util.concurrent.atomic.AtomicBoolean spr_u2519__uFE3C_() {
      java.util.concurrent.atomic.AtomicBoolean recoveredValue0 = com.spire.presentation.packages.sprimha.spr_u201C_;
      return (java.util.concurrent.atomic.AtomicBoolean)(recoveredValue0);
   }

   public static java.util.concurrent.ThreadPoolExecutor spr_u250A__u21C6__uFEFF__u2014_(java.util.concurrent.ThreadPoolExecutor arg0) {
      com.spire.presentation.packages.sprimha.spr_u201D_ = arg0;
      return (java.util.concurrent.ThreadPoolExecutor)(arg0);
   }

   public static java.util.concurrent.ThreadPoolExecutor spr_u258A__u2031_() {
      java.util.concurrent.ThreadPoolExecutor recoveredValue0 = com.spire.presentation.packages.sprimha.spr_u201D_;
      return (java.util.concurrent.ThreadPoolExecutor)(recoveredValue0);
   }
}
