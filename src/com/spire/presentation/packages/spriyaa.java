package com.spire.presentation.packages;

public class spriyaa {
   private static Object spr_u2018_ = new Object();
   private String spr_u2020_;
   private static spriyaa spr_u2026_ = null;
   private boolean spr_u203C_;
   private long spr_u201D_ = 0L;
   private long spr_u2031_ = 100L;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u251D__u250B_/* $VF was: spr┝┋ */(String s) throws Exception {
      try {
         Object a = spr_u2018_;
         synchronized (spr_u2018_) {
            Object object1;
            label66: {
               if (this.spr_u203C_ && this.spr_u2020_ != null && this.spr_u2020_.length() > 0 && this.spr_u201D_ < this.spr_u2031_) {
                  sprmcja sprmcja = sprbhja.spr_u2022__u00A7_/* $VF was: spr•§ */(this.spr_u2020_);
                  boolean flag = false /* VF: Semaphore variable */;

                  try {
                     flag = true;
                     this.spr_u201D_++;
                     sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(s);
                     flag = false;
                  } finally {
                     if (flag) {
                        if (sprmcja != null) {
                           sprmcja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                        }
                     }
                  }

                  if (sprmcja != null) {
                     object1 = a;
                     sprmcja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                     break label66;
                  }
               }

               object1 = a;
            }

            // $VF: monitorexit
         }
      } catch (Exception exception) {
         spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
      }
   }

   public void spr_u2504__u25A5_/* $VF was: spr┄▥ */(long i) {
      synchronized (spr_u2018_) {
         this.spr_u2031_ = i;
      }
   }

   public static spriyaa spr_u232C__u2527_/* $VF was: spr⌬┧ */() {
      synchronized (spr_u2018_) {
         if (spr_u2026_ == null) {
            spr_u2026_ = new spriyaa();
         }

         return spr_u2026_;
      }
   }

   public void spr_u2444__u2504_/* $VF was: spr⑄┄ */(String s) {
      synchronized (spr_u2018_) {
         this.spr_u2020_ = s;
         this.spr_u203C_ = true;
      }
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      synchronized (spr_u2018_) {
         this.spr_u203C_ = false;
      }
   }
}
