package com.spire.presentation.packages;


import com.spire.presentation.packages.spravz;
import com.spire.presentation.packages.sprkoq;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprojha;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprsoha;
import com.spire.presentation.packages.sprxiha;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class sprhfha extends sprojha {
   private boolean spr_u2018_ = false;
   private String spr_u2020_ = null;
   private static HashMap<String, sprhfha> spr_u2026_ = new HashMap<>();
   private Thread spr_u203C_;
   private Object spr_u00B6_;
   private boolean spr_u201D_ = false;
   private HashMap<Thread, AtomicInteger> spr_u2031_;

   public sprhfha(boolean i) {
      this.spr_u00B6_ = new Object();
      this.spr_u2031_ = new HashMap<>();
      this.spr_u2018_ = (boolean)i;
      this.spr_u203C_ = Thread.currentThread();
   }

   public sprhfha() {
      this(false);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean spr_u2446__u21C7__uFEFF__u2014_/* $VF was: spr⑆⇇﻿— */() {
      Object object = this.spr_u00B6_;
      synchronized (this.spr_u00B6_) {
         Object object1;
         label39: {
            Thread thread = Thread.currentThread();
            if (this.spr_u2031_.containsKey(thread)) {
               AtomicInteger atomicinteger = this.spr_u2031_.get(thread);
               atomicinteger.incrementAndGet();
               if (this.spr_u201D_) {
                  if (this.spr_u203C_ != thread) {
                     try {
                        this.spr_u00B6_.wait();
                        this.spr_u201D_ = true;
                        this.spr_u203C_ = thread;
                     } catch (InterruptedException interruptedexception) {
                        throw new sprsoha(interruptedexception.getMessage());
                     }
                  }
               } else {
                  this.spr_u201D_ = true;
                  this.spr_u203C_ = thread;
               }
            } else {
               this.spr_u2031_.put(thread, new AtomicInteger(1));
               if (this.spr_u201D_) {
                  try {
                     this.spr_u00B6_.wait();
                     this.spr_u201D_ = true;
                     this.spr_u203C_ = thread;
                  } catch (InterruptedException interruptedexception1) {
                     throw new sprsoha(interruptedexception1.getMessage());
                  }

                  object1 = object;
                  break label39;
               }

               this.spr_u201D_ = true;
               this.spr_u203C_ = thread;
            }

            object1 = object;
         }

         // $VF: monitorexit
         return true;
      }
   }

   public static sprhfha spr_u233E__u21C6__uFEFF__u2014_/* $VF was: spr⌾⇆﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("name");
      } else if (s.length() == 0 || s.length() > 260) {
         throw new sprquha("name");
      } else {
         sprhfha sprhfha;
         if ((sprhfha = spr_u251A_/* $VF was: spr┚ */(s)) == null) {
            throw new sprxiha();
         } else {
            return sprhfha;
         }
      }
   }

   public static sprhfha spr_u25A5__u21C7__uFEFF__u2014_/* $VF was: spr▥⇇﻿— */(boolean i, String s) {
      boolean[] aboolean = new boolean[1];
      boolean flag = true;
      return spr_u2155__u21C7__uFEFF__u2014_/* $VF was: spr⅕⇇﻿— */((boolean)i, s, aboolean);
   }

   public boolean spr_u2524__u25D1_/* $VF was: spr┤◑ */() {
      synchronized (this.spr_u00B6_) {
         return this.spr_u201D_;
      }
   }

   public static sprhfha spr_u2155__u21C7__uFEFF__u2014_/* $VF was: spr⅕⇇﻿— */(boolean i, String s, boolean[] aboolean) {
      sprhfha sprhfhax = null;
      if (s != null && s.length() > 260) {
         throw new sprquha(
            spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u00143\u0010~\u001c-U2\u001a0\u0012;\u0007~\u00016\u00140UlCnU=\u001d?\u0007?\u0016*\u0010,\u0006p")
         );
      }

      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         if ((sprhfhax = spr_u251A_/* $VF was: spr┚ */(s)) != null) {
            aboolean[0] = false;
            return sprhfhax;
         } else {
            sprhfhax = new sprhfha((boolean)i);
            sprhfhax.spr_u2020_ = s;
            spr_u2031__u21C7__uFEFF__u2014_/* $VF was: spr‱⇇﻿— */(sprhfhax);
            aboolean[0] = true;
            return sprhfhax;
         }
      } else {
         sprhfha sprhfhax__local126_18 = new sprhfha((boolean)i);
         aboolean[0] = true;
         return sprhfhax__local126_18;
      }
   }

   public void spr_u2531__u21C7__uFEFF__u2014_/* $VF was: spr┱⇇﻿— */() {
      synchronized (this.spr_u00B6_) {
         Thread thread = Thread.currentThread();
         if (this.spr_u2031_.containsKey(thread)) {
            AtomicInteger atomicinteger = this.spr_u2031_.get(thread);
            if (this.spr_u201D_) {
               if (atomicinteger.get() > 0) {
                  atomicinteger.decrementAndGet();
                  if (atomicinteger.get() == 0) {
                     this.spr_u2031_.remove(thread);
                  }

                  this.spr_u201D_ = atomicinteger.get() > 0;
                  if (!this.spr_u201D_) {
                     this.spr_u00B6_.notify();
                  }
               } else {
                  throw new sprkoq();
               }
            } else {
               throw new sprkoq();
            }
         } else {
            throw new sprkoq();
         }
      }
   }

   private static synchronized /* synthetic */ sprhfha spr_u251A_(String arg0) {
        if (!sprraia.spr_u2551__u2540_((String)arg0)) {
            return spr_u2026_.get(arg0);
        }
        return null;
    }

   private static synchronized void spr_u2031__u21C7__uFEFF__u2014_(com.spire.presentation.packages.sprhfha arg0) {
      if (arg0 == null) {
         return;
      } else {
         java.lang.String recoveredValue0 = arg0.spr_u2020_;
         boolean recoveredValue1 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue0));
         if ((recoveredValue1 ? 1 : 0) != 0) {
            return;
         } else {
            java.util.HashMap recoveredValue2 = com.spire.presentation.packages.sprhfha.spr_u2026_;
            java.lang.String recoveredValue3 = arg0.spr_u2020_;
            boolean recoveredValue4 = ((java.util.HashMap)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue3));
            if ((recoveredValue4 ? 1 : 0) != 0) {
               return;
            } else {
               java.util.HashMap recoveredValue5 = com.spire.presentation.packages.sprhfha.spr_u2026_;
               java.lang.String recoveredValue6 = arg0.spr_u2020_;
               java.lang.Object recoveredValue7 = ((java.util.HashMap)(recoveredValue5)).put((java.lang.Object)(recoveredValue6), (java.lang.Object)(arg0));
               return;
            }
         }
      }
   }
}
