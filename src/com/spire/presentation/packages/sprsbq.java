package com.spire.presentation.packages;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class sprsbq {
   public static final boolean spr_u2018_ = !sprsbq.class.desiredAssertionStatus();
   public final sprjxp spr_u2019_;
   private final Executor spr_u00B6_ ;
   private Runnable spr_u201C_ ;
   private final Deque<sprutp> spr_u2020_ ;
   private static final long spr_u2026_ = 300000L;
   private final long spr_u203C_;
   private final int spr_u201D_;
   private static final sprsbq spr_u2031_;

   public synchronized int spr_u00A9__u2533_/* $VF was: spr©┳ */() {
      int i = 0;
      Iterator iterator = this.spr_u2020_.iterator();

      while (iterator.hasNext()) {
         if (((sprutp)iterator.next()).spr_u233A__u2536_/* $VF was: spr⌺┶ */()) {
            i++;
         }
      }

      return i;
   }

   public synchronized int spr_u2506__u2533_/* $VF was: spr┆┳ */() {
      return this.spr_u2020_.size();
   }

   public static sprsbq spr_u2592__u2534_/* $VF was: spr▒┴ */() {
      return spr_u2031_;
   }

   public boolean spr_u25A4__u2533_/* $VF was: spr▤┳ */(sprutp sprutp) {
      if (!spr_u2018_ && !Thread.holdsLock(this)) {
         throw new AssertionError();
      } else if (!sprutp.spr_u2018_ && this.spr_u201D_ != 0) {
         this.notifyAll();
         return false;
      } else {
         this.spr_u2020_.remove(sprutp);
         return true;
      }
   }

   static {
      String s = System.getProperty(spridb.spr_u2156__u201C_/* $VF was: spr⅖“ */("vSjW0L{BnfrNhB"));
      String s1 = System.getProperty(
         spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0006\t\u0002S\u0019\u0018\u0017\r3\u0011\u001b\u000b\u00179\u0007\u000f\u0013\t\u001b\u0012\u001c")
      );
      String s2 = System.getProperty(spridb.spr_u2156__u201C_/* $VF was: spr⅖“ */("OjSn\tsFfdqIpB}SwHpT"));
      long i = s1 != null ? Long.parseLong(s1) : 300000L;
      if (s != null && !Boolean.parseBoolean(s)) {
         spr_u2031_ = new sprsbq(0, i);
      } else {
         spr_u2031_ = new sprsbq(s2 != null ? Integer.parseInt(s2) : 5, i);
      }
   }

   public synchronized int spr_u2447__u2533_/* $VF was: spr⑇┳ */() {
      int i = 0;
      Iterator iterator = this.spr_u2020_.iterator();

      while (iterator.hasNext()) {
         if (((sprutp)iterator.next()).spr_u00B6_.isEmpty()) {
            i++;
         }
      }

      return i;
   }

   public void spr_u2545__u2533_/* $VF was: spr╅┳ */(sprutp sprutp) {
      if (!spr_u2018_ && !Thread.holdsLock(this)) {
         throw new AssertionError();
      }

      if (this.spr_u2020_.isEmpty()) {
         this.spr_u00B6_.execute(this.spr_u201C_);
      }

      this.spr_u2020_.add(sprutp);
   }

   public long spr_uFE3B__u2533_/* $VF was: spr︻┳ */(long i) {
      int j = 0;
      int k = 0;
      sprutp sprutpx = null;
      long l = Long.MIN_VALUE;
      synchronized (this) {
         Iterator iterator = this.spr_u2020_.iterator();

         label55:
         while (true) {
            for (Iterator iterator1 = iterator; iterator1.hasNext(); j++) {
               sprutp sprutpx__local121_23 = (sprutp)iterator.next();
               if (this.spr_u2243__u2533_/* $VF was: spr≃┳ */(sprutpx__local121_23, i) <= 0) {
                  k++;
                  long i1;
                  if ((i1 = i - sprutpx__local121_23.spr_u2021_) > l) {
                     l = i1;
                     sprutpx__local121_23 = sprutpx__local121_23;
                  }
                  continue label55;
               }

               iterator1 = iterator;
            }

            if (l < this.spr_u203C_ && k <= this.spr_u201D_) {
               if (k > 0) {
                  return this.spr_u203C_ - l;
               }

               if (j > 0) {
                  return this.spr_u203C_;
               }

               return -1L;
            }

            this.spr_u2020_.remove(sprutpx);
            break;
         }
      }

      sprtpp.spr_u253B__u2535_/* $VF was: spr┻┵ */(sprutpx.spr_u2508__u00AE_/* $VF was: spr┈® */());
      return 0L;
   }

   

   public sprutp spr_u2030__u2533_/* $VF was: spr‰┳ */(sprbfq sprbfq, spraqp spraqp) {
      if (!spr_u2018_ && !Thread.holdsLock(this)) {
         throw new AssertionError();
      }

      Iterator iterator = this.spr_u2020_.iterator();

      while (iterator.hasNext()) {
         sprutp sprutp;
         if ((sprutp = (sprutp)iterator.next()).spr_u00B6_.size() < sprutp.spr_u201D__u2536_/* $VF was: spr”┶ */()
            && sprbfq.equals(sprutp.spr_u2595__u00AE_/* $VF was: spr▕® */().spr_u203C_)
            && !sprutp.spr_u2018_) {
            spraqp.spr_u3004__u2536_/* $VF was: spr〄┶ */(sprutp);
            return sprutp;
         }
      }

      return null;
   }

   public synchronized int spr_u2553__u2533_/* $VF was: spr╓┳ */() {
      return this.spr_u2020_.size() - this.spr_u00A9__u2533_/* $VF was: spr©┳ */();
   }

   

   public void spr_u2578__u2534_/* $VF was: spr╸┴ */(Runnable runnable) {
      this.spr_u201C_ = runnable;
   }

   @Deprecated
   public synchronized int spr_u2534__u2534_/* $VF was: spr┴┴ */() {
      return this.spr_u00A9__u2533_/* $VF was: spr©┳ */();
   }

   public void spr_u2019__u2534_/* $VF was: spr’┴ */() {
      ArrayList arraylist = new ArrayList();
      synchronized (this) {
         Iterator iterator1 = this.spr_u2020_.iterator();

         while (iterator1.hasNext()) {
            sprutp sprutpx;
            if ((sprutpx = (sprutp)iterator1.next()).spr_u00B6_.isEmpty()) {
               sprutpx.spr_u2018_ = true;
               arraylist.add(sprutpx);
               iterator1.remove();
            }
         }
      }

      Iterator iterator;
      Iterator iterator2 = iterator = arraylist.iterator();

      while (iterator2.hasNext()) {
         sprutp sprutp = (sprutp)iterator.next();
         iterator2 = iterator;
         sprtpp.spr_u253B__u2535_/* $VF was: spr┻┵ */(sprutp.spr_u2508__u00AE_/* $VF was: spr┈® */());
      }
   }

   private int spr_u2243__u2533_(com.spire.presentation.packages.sprutp arg0, long arg1) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprutp)(arg0)).spr_u00B6_;
      java.util.List recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = (int)(recoveredValue3);
         int recoveredValue6 = (int)(recoveredValue3);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = ((java.util.List)(recoveredValue1)).size();
            if (recoveredValue6 >= recoveredValue8) {
               int recoveredValue9 = ((java.util.List)(recoveredValue1)).size();
               return (int)(recoveredValue9);
            } else {
               java.lang.Object recoveredValue10 = ((java.util.List)(recoveredValue1)).get((int)(recoveredValue5));
               java.lang.ref.Reference recoveredValue11 = (java.lang.ref.Reference)((java.lang.Object)(recoveredValue10));
               java.lang.Object recoveredValue12 = ((java.lang.ref.Reference)(recoveredValue11)).get();
               if (recoveredValue12 == null) {
                  java.util.logging.Logger recoveredValue13 = com.spire.presentation.packages.sprlyp.spr_u2031_;
                  java.lang.StringBuilder recoveredValue15 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue16 = "_\u0007}HpI{DjNqI>Sq\u0007";
                  java.lang.String recoveredValue17 = com.spire.presentation.packages.spridb.spr_u2156__u201C_((java.lang.String)(recoveredValue16));
                  java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue15)).insert((int)(0), (java.lang.String)(recoveredValue17));
                  com.spire.presentation.packages.sprrgq recoveredValue19 = ((com.spire.presentation.packages.sprutp)(arg0)).spr_u2595__u00AE_();
                  com.spire.presentation.packages.sprbfq recoveredValue20 = ((com.spire.presentation.packages.sprrgq)(recoveredValue19)).spr_u233E__u2534_();
                  com.spire.presentation.packages.sprehq recoveredValue21 = ((com.spire.presentation.packages.sprbfq)(recoveredValue20)).spr_u2589__u2533_();
                  java.lang.StringBuilder recoveredValue22 = ((java.lang.StringBuilder)(recoveredValue18)).append((java.lang.Object)(recoveredValue21));
                  java.lang.String recoveredValue23 = "R\n\u0013\u000eR\u0011\u0017\u001c\u0019\u0018\u0016SR9\u001b\u0019R\u0004\u001d\bR\u001b\u001d\u000f\u0015\u0018\u0006]\u0006\u0012R\u001e\u001e\u0012\u0001\u0018R\u001cR\u000f\u0017\u000e\u0002\u0012\u001c\u000e\u0017]\u0010\u0012\u0016\u0004M";
                  java.lang.String recoveredValue24 = com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
                  java.lang.StringBuilder recoveredValue25 = ((java.lang.StringBuilder)(recoveredValue22)).append((java.lang.String)(recoveredValue24));
                  java.lang.String recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue25)).toString();
                  ((java.util.logging.Logger)(recoveredValue13)).warning((java.lang.String)(recoveredValue26));
                  java.lang.Object recoveredValue27 = ((java.util.List)(recoveredValue1)).remove((int)(recoveredValue5));
                  ((com.spire.presentation.packages.sprutp)(arg0)).spr_u2018_ = ((1 & 1) != 0);
                  boolean recoveredValue28 = ((java.util.List)(recoveredValue1)).isEmpty();
                  if ((recoveredValue28 ? 1 : 0) == 0) {
                     int recoveredValue29 = (int)(recoveredValue5);
                     recoveredValue3 = recoveredValue29;
                     continue looprecoveredValue4;
                  } else {
                     long recoveredValue30 = ((com.spire.presentation.packages.sprsbq)(this)).spr_u203C_;
                     long recoveredValue31 = (arg1 - recoveredValue30);
                     ((com.spire.presentation.packages.sprutp)(arg0)).spr_u2021_ = recoveredValue31;
                     return (int)(0);
                  }
               } else {
                  int recoveredValue32 = recoveredValue5 + (1);
                  int recoveredValue33 = (int)(recoveredValue32);
                  int recoveredValue34 = (int)(recoveredValue32);
                  recoveredValue5 = recoveredValue33;
                  recoveredValue6 = recoveredValue34;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }


   public sprsbq(int arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
      super();
      java.util.concurrent.ThreadPoolExecutor recoveredValue7 = new java.util.concurrent.ThreadPoolExecutor((int)(0), (int)(1), (long)(60L), (java.util.concurrent.TimeUnit)((java.util.concurrent.TimeUnit.SECONDS)), (java.util.concurrent.BlockingQueue)((new java.util.concurrent.LinkedBlockingQueue())), (java.util.concurrent.ThreadFactory)((com.spire.presentation.packages.sprtpp.spr_u2501__u2534_((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("=\u0016:\t\u0006\rR>\u001d\u0013\u001c\u0018\u0011\t\u001b\u0012\u001c-\u001d\u0012\u001e"))))), (boolean)(((1 & 1) != 0))))));
      this.spr_u00B6_ = recoveredValue7;
      com.spire.presentation.packages.sprhiq recoveredValue9 = new com.spire.presentation.packages.sprhiq((com.spire.presentation.packages.sprsbq)(this));
      this.spr_u201C_ = recoveredValue9;
      java.util.ArrayDeque recoveredValue11 = new java.util.ArrayDeque();
      this.spr_u2020_ = (java.util.Deque<com.spire.presentation.packages.sprutp>)(recoveredValue11);
      com.spire.presentation.packages.sprjxp recoveredValue13 = new com.spire.presentation.packages.sprjxp();
      this.spr_u2019_ = recoveredValue13;
      this.spr_u201D_ = arg0;
      long recoveredValue14 = ((java.util.concurrent.TimeUnit)(arg2)).toNanos((long)(arg1));
      this.spr_u203C_ = recoveredValue14;
      int recoveredValue15 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue15 > 0)) {
         java.lang.IllegalArgumentException recoveredValue24 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spridb.spr_u2156__u201C_((java.lang.String)(("uB{W_KwQ{ckU\u007fSwHp\u0007\"\u001a>\u0017$\u0007"))))))))).append((long)(arg1))))).toString())));
         throw recoveredValue24;
      }
      return;
   }

   public sprsbq(int arg0, long arg1) {
      java.util.concurrent.TimeUnit recoveredValue0 = java.util.concurrent.TimeUnit.MILLISECONDS;
      this((int)(arg0), (long)(arg1), (java.util.concurrent.TimeUnit)(recoveredValue0));
      return;
   }
}
