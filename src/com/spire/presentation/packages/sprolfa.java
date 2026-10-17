package com.spire.presentation.packages;

import java.util.Vector;
import javax.print.PrintService;
import javax.print.attribute.HashPrintServiceAttributeSet;
import javax.print.attribute.PrintServiceAttributeSet;
import javax.print.event.PrintServiceAttributeEvent;
import javax.print.event.PrintServiceAttributeListener;

public class sprolfa extends Thread {
   private PrintService spr_u2026_;
   private PrintServiceAttributeSet spr_u203C_;
   private boolean spr_u201D_ = false;
   private Vector spr_u2031_;

   public Vector spr_u2339__u201D__uFEFF__u2014_/* $VF was: spr⌹”﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u21C6__u201D__uFEFF__u2014_/* $VF was: spr⇆”﻿— */(PrintServiceAttributeListener printserviceattributelistener) {
      synchronized (this) {
         if (printserviceattributelistener != null && this.spr_u2031_ != null) {
            this.spr_u2031_.add(printserviceattributelistener);
         }
      }
   }

   public void spr_u2513__u201D__uFEFF__u2014_/* $VF was: spr┓”﻿— */() {
      try {
         this.interrupt();
      } catch (SecurityException securityexception) {
      }
   }

   public void spr_u2584__u201D__uFEFF__u2014_/* $VF was: spr▄”﻿— */(PrintServiceAttributeListener printserviceattributelistener) {
      synchronized (this) {
         if (printserviceattributelistener != null && this.spr_u2031_ != null) {
            this.spr_u2031_.remove(printserviceattributelistener);
         }
      }
   }

   public void spr_u2501__u201D__uFEFF__u2014_/* $VF was: spr━”﻿— */() {
      this.spr_u201D_ = true;
   }

   @Override
   public void run() {
      long i = 15000L;
      long j = 2000L;

      label63:
      while (true) {
         for (sprolfa sprolfa = this; !sprolfa.spr_u201D_; sprolfa = this) {
            label49: {
               try {
                  Thread.sleep(j);
               } catch (InterruptedException interruptedexception) {
                  sprolfa = this;
                  break label49;
               }

               sprolfa = this;
            }

            synchronized (sprolfa) {
               if (this.spr_u2031_ != null) {
                  long k = System.currentTimeMillis();
                  PrintServiceAttributeSet printserviceattributeset;
                  int l;
                  if (this.spr_u2031_ != null && (printserviceattributeset = this.spr_u2026_.getAttributes()) != null && !printserviceattributeset.isEmpty()) {
                     for (int i1 = l = 0; i1 < this.spr_u2031_.size(); i1 = l) {
                        PrintServiceAttributeListener printserviceattributelistener = (PrintServiceAttributeListener)this.spr_u2031_.elementAt(l);
                        HashPrintServiceAttributeSet hashprintserviceattributeset = new HashPrintServiceAttributeSet(printserviceattributeset);
                        PrintServiceAttributeEvent printserviceattributeevent = new PrintServiceAttributeEvent(this.spr_u2026_, hashprintserviceattributeset);
                        l++;
                        printserviceattributelistener.attributeUpdate(printserviceattributeevent);
                     }
                  }

                  if ((j = (System.currentTimeMillis() - k) * 10L) < i) {
                     j = i;
                  }
                  continue label63;
               }
            }
         }

         return;
      }
   }

   public sprolfa(PrintService printservice) {
      super(printservice.getName() + sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u000f\f\u0015\n\u0007\n\u0004\u0011"));
      this.spr_u2026_ = printservice;
      this.spr_u2031_ = new Vector();

      try {
         this.setPriority(4);
         this.setDaemon(true);
         this.start();
      } catch (SecurityException securityexception) {
      }
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2031_ == null || this.spr_u2031_.isEmpty();
   }
}
