package com.spire.presentation.packages;

import java.util.Hashtable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class spregha {
   private static final Hashtable<Object, sprzoha> spr_u2031_ = new Hashtable<>(20);

   public static void spr_u2535__u21C7__uFEFF__u2014_/* $VF was: spr┵⇇﻿— */(Object object) {
      if (object == null) {
         throw new sprkyja("obj");
      }

      try {
         synchronized (spr_u2031_) {
            if (spr_u2031_.containsKey(object)) {
               sprzoha sprzoha;
               if ((sprzoha = spr_u2031_.get(object)).spr_u215A__u25A5_/* $VF was: spr⅚▥ */().isHeldByCurrentThread()) {
                  sprzoha.spr_u258E__u21C7__uFEFF__u2014_/* $VF was: spr▎⇇﻿— */().spr_u253A__u21C7__uFEFF__u2014_/* $VF was: spr┺⇇﻿— */();
               } else {
                  spr_u00B6__u2503_/* $VF was: spr¶┃ */();
               }
            } else {
               spr_u00B6__u2503_/* $VF was: spr¶┃ */();
            }
         }
      } catch (IllegalMonitorStateException illegalmonitorstateexception) {
         throw new sprwkha(illegalmonitorstateexception.getMessage());
      }
   }

   public static boolean spr_u21A0__u21C6__uFEFF__u2014_/* $VF was: spr↠⇆﻿— */(Object object) {
      return spr_u2585__u21C7__uFEFF__u2014_/* $VF was: spr▅⇇﻿— */(object, -1, false);
   }

   public static boolean spr_u25A9__u21C7__uFEFF__u2014_/* $VF was: spr▩⇇﻿— */(Object object, int i) {
      return spr_u2585__u21C7__uFEFF__u2014_/* $VF was: spr▅⇇﻿— */(object, i, false);
   }

   public static boolean spr_u2585__u21C7__uFEFF__u2014_/* $VF was: spr▅⇇﻿— */(Object object, int i, boolean j) {
      if (object == null) {
         throw new sprkyja("obj");
      }

      if (i < -1) {
         throw new sprawja(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("UzLvNfU"));
      }

      boolean flag = true;

      try {
         synchronized (spr_u2031_) {
            if (spr_u2031_.containsKey(object)) {
               sprzoha sprzoha;
               ReentrantLock reentrantlock;
               if ((reentrantlock = (sprzoha = spr_u2031_.get(object)).spr_u215A__u25A5_/* $VF was: spr⅚▥ */()).isHeldByCurrentThread()) {
                  reentrantlock.unlock();
                  flag = sprzoha.spr_u258E__u21C7__uFEFF__u2014_/* $VF was: spr▎⇇﻿— */().spr_u251D__u21C7__uFEFF__u2014_/* $VF was: spr┝⇇﻿— */(i);
                  reentrantlock.lock();
               } else {
                  spr_u00B6__u2503_/* $VF was: spr¶┃ */();
               }
            } else {
               ReentrantLock reentrantlock1;
               (reentrantlock1 = new ReentrantLock()).lock();
               spr_u2031_.put(object, new sprzoha(reentrantlock1, null));
            }

            return flag;
         }
      } catch (IllegalMonitorStateException illegalmonitorstateexception) {
         throw new sprwkha(illegalmonitorstateexception.getMessage());
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2528__u21C7__uFEFF__u2014_/* $VF was: spr┨⇇﻿— */(Object object) {
      if (object == null) {
         throw new sprkyja("obj");
      }

      try {
         Hashtable hashtable = spr_u2031_;
         synchronized (spr_u2031_) {
            Hashtable hashtable1;
            if (spr_u2031_.containsKey(object)) {
               ReentrantLock reentrantlock = spr_u2031_.get(object).spr_u215A__u25A5_/* $VF was: spr⅚▥ */();
               hashtable1 = hashtable;
               reentrantlock.lock();
            } else {
               ReentrantLock reentrantlock1 = new ReentrantLock();
               hashtable1 = hashtable;
               reentrantlock1.lock();
               spr_u2031_.put(object, new sprzoha(reentrantlock1, null));
            }

            // $VF: monitorexit
         }
      } catch (IllegalMonitorStateException illegalmonitorstateexception) {
         spr_u00B6__u2503_/* $VF was: spr¶┃ */();
      }
   }

   public static boolean spr_uFEFF__u2014__u21C7__uFEFF__u2014_/* $VF was: spr﻿—⇇﻿— */(Object object, sprfoha sprfoha, boolean i) {
      long j;
      if ((j = (long)sprfoha.spr_uFE3C__u21C6__uFEFF__u2014_/* $VF was: spr︼⇆﻿— */()) >= -1L && j <= 2147483647L) {
         return spr_u2585__u21C7__uFEFF__u2014_/* $VF was: spr▅⇇﻿— */(object, (int)j, (boolean)i);
      } else {
         throw new sprawja(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("?Q&]$M?"));
      }
   }

   public static void spr_u2521__u21C7__uFEFF__u2014_/* $VF was: spr┡⇇﻿— */(Object object) {
      if (object == null) {
         throw new sprkyja("obj");
      }

      try {
         synchronized (spr_u2031_) {
            if (spr_u2031_.containsKey(object)) {
               sprzoha sprzoha;
               if ((sprzoha = spr_u2031_.get(object)).spr_u215A__u25A5_/* $VF was: spr⅚▥ */().isHeldByCurrentThread()) {
                  sprzoha.spr_u258E__u21C7__uFEFF__u2014_/* $VF was: spr▎⇇﻿— */().spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
               } else {
                  spr_u00B6__u2503_/* $VF was: spr¶┃ */();
               }
            } else {
               spr_u00B6__u2503_/* $VF was: spr¶┃ */();
            }
         }
      } catch (IllegalMonitorStateException illegalmonitorstateexception) {
         throw new sprwkha(illegalmonitorstateexception.getMessage());
      }
   }

   public static boolean spr_u244A__u21C7__uFEFF__u2014_/* $VF was: spr⑊⇇﻿— */(Object object) {
      return spr_u233A__u21C6__uFEFF__u2014_/* $VF was: spr⌺⇆﻿— */(object, 0);
   }

   public static boolean spr_u00A9__u21C6__uFEFF__u2014_/* $VF was: spr©⇆﻿— */(Object object, sprfoha sprfoha) {
      long i;
      if ((i = (long)sprfoha.spr_uFE3C__u21C6__uFEFF__u2014_/* $VF was: spr︼⇆﻿— */()) >= -1L && i <= 2147483647L) {
         return spr_u2585__u21C7__uFEFF__u2014_/* $VF was: spr▅⇇﻿— */(object, (int)i, false);
      } else {
         throw new sprawja(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("UzLvNfU"));
      }
   }

   public static void spr_u2509__u21C6__uFEFF__u2014_/* $VF was: spr┉⇆﻿— */(Object object) {
      if (object == null) {
         throw new sprkyja("obj");
      }

      try {
         synchronized (spr_u2031_) {
            if (spr_u2031_.containsKey(object)) {
               ReentrantLock reentrantlock;
               if ((reentrantlock = spr_u2031_.get(object).spr_u215A__u25A5_/* $VF was: spr⅚▥ */()).isHeldByCurrentThread()) {
                  reentrantlock.unlock();
                  if (!reentrantlock.hasQueuedThreads() && !reentrantlock.isLocked()) {
                     spr_u2031_.remove(object);
                  }
               } else {
                  spr_u00B6__u2503_/* $VF was: spr¶┃ */();
               }
            } else {
               spr_u00B6__u2503_/* $VF was: spr¶┃ */();
            }
         }
      } catch (IllegalMonitorStateException illegalmonitorstateexception) {
         spr_u00B6__u2503_/* $VF was: spr¶┃ */();
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean spr_u233A__u21C6__uFEFF__u2014_/* $VF was: spr⌺⇆﻿— */(Object object, int i) {
      if (object == null) {
         throw new sprkyja("obj");
      }

      if (i < -1) {
         throw new sprawja(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("UzLvNfU"));
      }

      boolean flag = true;

      try {
         Hashtable hashtable = spr_u2031_;
         synchronized (spr_u2031_) {
            Hashtable hashtable1;
            if (spr_u2031_.containsKey(object)) {
               sprzoha sprzoha = spr_u2031_.get(object);
               hashtable1 = hashtable;
               flag = sprzoha.spr_u215A__u25A5_/* $VF was: spr⅚▥ */().tryLock(i, TimeUnit.MILLISECONDS);
            } else {
               ReentrantLock reentrantlock = new ReentrantLock();
               hashtable1 = hashtable;
               flag = reentrantlock.tryLock(i, TimeUnit.MILLISECONDS);
               spr_u2031_.put(object, new sprzoha(reentrantlock, null));
            }

            // $VF: monitorexit
            return flag;
         }
      } catch (IllegalMonitorStateException illegalmonitorstateexception) {
         throw new sprwkha(illegalmonitorstateexception.getMessage());
      } catch (InterruptedException interruptedexception) {
         throw new sprsoha(interruptedexception.getMessage());
      }
   }

   public static boolean spr_u232D__u21C6__uFEFF__u2014_/* $VF was: spr⌭⇆﻿— */(Object object, sprfoha sprfoha) {
      long i;
      if ((i = (long)sprfoha.spr_uFE3C__u21C6__uFEFF__u2014_/* $VF was: spr︼⇆﻿— */()) >= -1L && i <= 2147483647L) {
         return spr_u233A__u21C6__uFEFF__u2014_/* $VF was: spr⌺⇆﻿— */(object, (int)i);
      } else {
         throw new sprawja(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("?Q&]$M?"));
      }
   }

   private static void spr_u00B6__u2503_() {
      throw new sprwkha(spripe.spr_u2156__u201C_("w)R.[?\u00188A%[#J$V\"B*L\"W%\u0018&]?P$\\kO*Kk[*T']/\u0018-J$UkY%\u0018>V8A%[#J$V\"B.\\kZ'W(SkW-\u0018(W/]e"));
   }
}
