package com.spire.presentation.packages;

import java.util.Iterator;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class sprygq {
   private final Deque<sprjfq> spr_u2018_;
   private int spr_u2020_;
   private final Deque<sprmzp> spr_u2026_;
   private final Deque<sprjfq> spr_u203C_;
   private int spr_u201D_ = 64;
   private ExecutorService spr_u2031_;

   public synchronized void spr_u253E__u2533_/* $VF was: spr┾┳ */(int i) {
      if (i < 1) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015r\u00003D3I)X")).append(i).toString());
      }

      this.spr_u2020_ = i;
      this.spr_u25A6__u2534_/* $VF was: spr▦┴ */();
   }

   public synchronized void spr_u2516__u2533_/* $VF was: spr┖┳ */(sprjfq sprjfq) {
      if (this.spr_u2018_.size() < this.spr_u201D_ && this.spr_u25CF__u2534_/* $VF was: spr●┴ */(sprjfq) < this.spr_u2020_) {
         this.spr_u2018_.add(sprjfq);
         this.spr_u203C__u2533_/* $VF was: spr‼┳ */().execute(sprjfq);
      } else {
         this.spr_u203C_.add(sprjfq);
      }
   }

   public synchronized void spr_u2159__u2534_/* $VF was: spr⅙┴ */(int i) {
      if (i < 1) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprawha.spr_u2156__u201C_/* $VF was: spr⅖“ */("_bJ#\u000e#\u00039\u0012")).append(i).toString());
      }

      this.spr_u201D_ = i;
      this.spr_u25A6__u2534_/* $VF was: spr▦┴ */();
   }

   public synchronized int spr_u253F__u2533_/* $VF was: spr┿┳ */() {
      return this.spr_u2020_;
   }

   public synchronized int spr_u257D__u2533_/* $VF was: spr╽┳ */() {
      return this.spr_u2018_.size();
   }

   public synchronized ExecutorService spr_u203C__u2533_/* $VF was: spr‼┳ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new ThreadPoolExecutor(
            0,
            Integer.MAX_VALUE,
            60L,
            TimeUnit.SECONDS,
            new SynchronousQueue<>(),
            sprtpp.spr_u2501__u2534_/* $VF was: spr━┴ */(sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("7x0g\fcXW\u0011`\br\fp\u0010v\n"), false)
         );
      }

      return this.spr_u2031_;
   }

   public synchronized void spr_u2103__u2534_/* $VF was: spr℃┴ */(sprmzp sprmzp) {
      if (!this.spr_u2026_.remove(sprmzp)) {
         throw new AssertionError(sprawha.spr_u2156__u201C_/* $VF was: spr⅖“ */("@So^#EbAm\u0015w\u0012j\\.To[dZw\u0013"));
      }
   }

   public synchronized void spr_u2536__u2533_/* $VF was: spr┶┳ */(sprjfq sprjfq) {
      if (!this.spr_u2018_.remove(sprjfq)) {
         throw new AssertionError(sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("9`\u0001}\u001bP\u0019\u007f\u00143\u000fr\u000b}_gXa\r}\u0016z\u0016tY"));
      }

      this.spr_u25A6__u2534_/* $VF was: spr▦┴ */();
   }

   public synchronized int spr_u25A2__u2533_/* $VF was: spr▢┳ */() {
      return this.spr_u203C_.size();
   }

   public synchronized void spr_u252D__u2533_/* $VF was: spr┭┳ */(Object object) {
      for (sprjfq sprjfqx : this.spr_u203C_) {
         if (sprtpp.spr_u2524__u2534_/* $VF was: spr┤┴ */(object, sprjfqx.spr_u2581__u2533_/* $VF was: spr▁┳ */())) {
            sprjfqx.spr_u2543__u00AE_/* $VF was: spr╃® */();
         }
      }

      for (sprjfq sprjfq : this.spr_u2018_) {
         if (sprtpp.spr_u2524__u2534_/* $VF was: spr┤┴ */(object, sprjfq.spr_u2581__u2533_/* $VF was: spr▁┳ */())) {
            sprjfq.spr_u2500_/* $VF was: spr─ */().spr_u2031_ = true;
            sprvqp sprvqp;
            if ((sprvqp = sprjfq.spr_u2500_/* $VF was: spr─ */().spr_u2026_) != null) {
               sprvqp.spr_u2543__u00AE_/* $VF was: spr╃® */();
            }
         }
      }

      for (sprmzp sprmzp : this.spr_u2026_) {
         if (sprtpp.spr_u2524__u2534_/* $VF was: spr┤┴ */(object, sprmzp.spr_u2581__u2533_/* $VF was: spr▁┳ */())) {
            sprmzp.spr_u2543__u00AE_/* $VF was: spr╃® */();
         }
      }
   }

   public sprygq() {
      this.spr_u2020_ = 5;
      this.spr_u203C_ = new ArrayDeque<>();
      this.spr_u2018_ = new ArrayDeque<>();
      this.spr_u2026_ = new ArrayDeque<>();
   }

   public sprygq(ExecutorService executorservice) {
      this.spr_u2020_ = 5;
      this.spr_u203C_ = new ArrayDeque<>();
      this.spr_u2018_ = new ArrayDeque<>();
      this.spr_u2026_ = new ArrayDeque<>();
      this.spr_u2031_ = executorservice;
   }

   public synchronized void spr_u2156__u2534_/* $VF was: spr⅖┴ */(sprmzp sprmzp) {
      this.spr_u2026_.add(sprmzp);
   }

   public synchronized int spr_u2518__u2533_/* $VF was: spr┘┳ */() {
      return this.spr_u201D_;
   }

   private void spr_u25A6__u2534_() {
      if (this.spr_u2018_.size() < this.spr_u201D_) {
         if (!this.spr_u203C_.isEmpty()) {
            Iterator var1 = this.spr_u203C_.iterator();

            while(var1.hasNext()) {
               sprjfq var2 = (sprjfq)var1.next();
               if (this.spr_u25CF__u2534_(var2) < this.spr_u2020_) {
                  var1.remove();
                  this.spr_u2018_.add(var2);
                  this.spr_u203C__u2533_().execute(var2);
               }

               if (this.spr_u2018_.size() >= this.spr_u201D_) {
                  return;
               }
            }

         }
      }
   }

   private int spr_u25CF__u2534_(sprjfq arg0) {
      int var2 = 0;
      Iterator var3 = this.spr_u2018_.iterator();

      while(var3.hasNext()) {
         if (((sprjfq)var3.next()).spr_u00A7__u2533_().equals(arg0.spr_u00A7__u2533_())) {
            ++var2;
         }
      }

      return var2;
   }
}
