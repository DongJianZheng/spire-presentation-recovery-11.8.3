package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;

public class sprawp extends sprynp implements sprvia {
   public final sprjka spr_u201D_;
   public final sprxvp spr_u2031_;

   @Override
   public void spr_u251B__u00AE_/* $VF was: spr┛® */(int i, int j, int k, boolean l) {
   }

   @Override
   public void spr_u2584__u00AE_/* $VF was: spr▄® */(boolean i, boolean j, int k, int l, List<sprstp> list, sprbpp sprbpp) {
      if (sprxvp.spr_u2502__u2535_/* $VF was: spr│┵ */(this.spr_u2031_, k)) {
         sprxvp.spr_u2031__u2535_/* $VF was: spr‱┵ */(this.spr_u2031_, k, list, (boolean)j);
      } else {
         sprqop sprqopx;
         synchronized (this.spr_u2031_) {
            if (sprxvp.spr_u2503__u2534_/* $VF was: spr┃┴ */(this.spr_u2031_)) {
               return;
            }

            if ((sprqopx = this.spr_u2031_.spr_u2595__u2535_/* $VF was: spr▕┵ */(k)) == null) {
               if (sprbpp.spr_u2527__u2535_/* $VF was: spr┧┵ */()) {
                  this.spr_u2031_.spr_u2157__u2535_/* $VF was: spr⅗┵ */(k, sprmrp.spr_u2122_);
                  return;
               }

               if (k <= sprxvp.spr_u2586__u2535_/* $VF was: spr▆┵ */(this.spr_u2031_)) {
                  return;
               }

               if (k % 2 == sprxvp.spr_u257F__u2535_/* $VF was: spr╿┵ */(this.spr_u2031_) % 2) {
                  return;
               }

               sprqop sprqopx__local40_23 = new sprqop(k, this.spr_u2031_, (boolean)i, (boolean)j, list);
               sprxvp.spr_u2551__u2535_/* $VF was: spr║┵ */(this.spr_u2031_, k);
               sprxvp.spr_u2507__u2535_/* $VF was: spr┇┵ */(this.spr_u2031_).put(k, sprqopx__local40_23);
               ExecutorService executorservice = sprxvp.spr_u222C__u2534_/* $VF was: spr∬┴ */();
               String s = sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("/i(v\u0014r@'\u0013\"\u0013v\u0012g\u0001o@'\u0004");
               Object[] aobject = new Object[2];
               boolean flag = true;
               aobject[0] = sprxvp.spr_u251A__u2534_/* $VF was: spr┚┴ */(this.spr_u2031_);
               aobject[1] = k;
               executorservice.execute(new sprxmp(this, s, aobject, sprqopx__local40_23));
               return;
            }
         }

         if (sprbpp.spr_u2447__u2534_/* $VF was: spr⑇┴ */()) {
            sprqopx.spr_u224C__u2535_/* $VF was: spr≌┵ */(sprmrp.spr_u2026_);
            this.spr_u2031_.spr_u2020__u2534_/* $VF was: spr†┴ */(k);
         } else {
            sprqopx.spr_u2520__u2534_/* $VF was: spr┠┴ */(list, sprbpp);
            if (j) {
               sprqopx.spr_u2514__u2534_/* $VF was: spr└┴ */();
            }
         }
      }
   }

   @Override
   public void spr_u2020__u00AE_/* $VF was: spr†® */(boolean i, int j, int k) {
      if (i) {
         spryqp spryqp;
         if ((spryqp = sprxvp.spr_u2546__u2535_/* $VF was: spr╆┵ */(this.spr_u2031_, j)) != null) {
            spryqp.spr_u2540__u2536_/* $VF was: spr╀┶ */();
            return;
         }
      } else {
         sprxvp.spr_u222E__u2535_/* $VF was: spr∮┵ */(this.spr_u2031_, true, j, k, null);
      }
   }

   @Override
   public void spr_u2013__u2122_/* $VF was: spr–™ */(boolean i, int j, sprsia sprsia, int k) throws IOException {
      if (sprxvp.spr_u2502__u2535_/* $VF was: spr│┵ */(this.spr_u2031_, j)) {
         sprxvp.spr_u25A6__u2535_/* $VF was: spr▦┵ */(this.spr_u2031_, j, sprsia, k, (boolean)i);
      } else {
         sprqop sprqop;
         if ((sprqop = this.spr_u2031_.spr_u2595__u2535_/* $VF was: spr▕┵ */(j)) == null) {
            this.spr_u2031_.spr_u2157__u2535_/* $VF was: spr⅗┵ */(j, sprmrp.spr_u2122_);
            sprsia.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(k);
         } else {
            sprqop.spr_u2589__u2535_/* $VF was: spr▉┵ */(sprsia, k);
            if (i) {
               sprqop.spr_u2514__u2534_/* $VF was: spr└┴ */();
            }
         }
      }
   }

   @Override
   public void spr_u2513__u2534_/* $VF was: spr┓┴ */() {
      sprmrp sprmrpx = sprmrp.spr_u2023_;
      sprmrp sprmrpx__local100_14 = sprmrp.spr_u2023_;

      try {
         if (!this.spr_u2031_.spr_u00AE_) {
            this.spr_u201D_.spr_u222C__u00AE_/* $VF was: spr∬® */();
         }

         sprawp sprawp = this;

         while (sprawp.spr_u201D_.spr_u215B__u00AE_/* $VF was: spr⅛® */(this)) {
            sprawp = this;
         }

         sprmrpx__local100_14 = sprmrp.spr_u203C_;
         sprmrpx__local100_14 = sprmrp.spr_uFEFF__u2014_;
         return;
      } catch (IOException ioexception1) {
         sprmrpx__local100_14 = sprmrp.spr_u2026_;
         sprmrpx__local100_14 = sprmrp.spr_u2026_;
      } finally {
         sprawp sprawpx;
         label74: {
            try {
               sprxvp.spr_u252D__u2535_/* $VF was: spr┭┵ */(this.spr_u2031_, sprmrpx__local100_14, sprmrpx__local100_14);
            } catch (IOException ioexception) {
               sprawpx = this;
               break label74;
            }

            sprawpx = this;
         }

         sprtpp.spr_u25A1__u2535_/* $VF was: spr□┵ */(sprawpx.spr_u201D_);
      }
   }

   @Override
   public void spr_u215E__u00AE_/* $VF was: spr⅞® */(int i, long j) {
      if (i == 0) {
         synchronized (this.spr_u2031_) {
            this.spr_u2031_.spr_uFEFF__u2014_ += j;
            this.spr_u2031_.notifyAll();
         }
      } else {
         sprqop sprqop;
         if ((sprqop = this.spr_u2031_.spr_u2595__u2535_/* $VF was: spr▕┵ */(i)) != null) {
            synchronized (sprqop) {
               sprqop.spr_u2508__u2535_/* $VF was: spr┈┵ */(j);
            }
         }
      }
   }

   @Override
   public void spr_u2590__u00A9_/* $VF was: spr▐© */(int i, sprmrp sprmrp, sprvrp sprvrp) {
      if (sprvrp.spr_u2339_/* $VF was: spr⌹ */() > 0) {
      }

      sprqop[] asprqop;
      synchronized (this.spr_u2031_) {
         Collection<sprqop> collection = sprxvp.spr_u2507__u2535_/* $VF was: spr┇┵ */(this.spr_u2031_).values();
         sprqop[] asprqop2 = new sprqop[sprxvp.spr_u2507__u2535_/* $VF was: spr┇┵ */(this.spr_u2031_).size()];
         boolean flag = true;
         asprqop = collection.toArray(asprqop2);
         sprxvp.spr_u2042__u2535_/* $VF was: spr⁂┵ */(this.spr_u2031_, true);
      }

      sprqop[] asprqop1 = asprqop;
      int j = asprqop1.length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         sprqop sprqop;
         if ((sprqop = asprqop1[k]).spr_u2539__u2018_/* $VF was: spr┹‘ */() > i && sprqop.spr_u222D__u2535_/* $VF was: spr∭┵ */()) {
            sprqop.spr_u2554__u2535_/* $VF was: spr╔┵ */(sprmrp.spr_u2020_);
            this.spr_u2031_.spr_u2020__u2534_/* $VF was: spr†┴ */(sprqop.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         }
      }
   }

   @Override
   public void spr_u232B__u00AE_/* $VF was: spr⌫® */() {
   }

   @Override
   public void spr_u2581__u00A9_/* $VF was: spr▁© */(int i, sprmrp sprmrp) {
      if (sprxvp.spr_u2502__u2535_/* $VF was: spr│┵ */(this.spr_u2031_, i)) {
         sprxvp.spr_u2122__u2535_/* $VF was: spr™┵ */(this.spr_u2031_, i, sprmrp);
      } else {
         sprqop sprqop;
         if ((sprqop = this.spr_u2031_.spr_u2020__u2534_/* $VF was: spr†┴ */(i)) != null) {
            sprqop.spr_u2554__u2535_/* $VF was: spr╔┵ */(sprmrp);
         }
      }
   }

   @Override
   public void spr_u2553__u00AE_/* $VF was: spr╓® */(int i, String s, sprvrp sprvrp, String s1, int j, long k) {
   }

   @Override
   public void spr_u258B__u00A9_/* $VF was: spr▋© */(boolean i, sprzqp sprzqp) {
      long j = 0L;
      sprqop[] asprqop = null;
      synchronized (this.spr_u2031_) {
         int k = this.spr_u2031_.spr_u2018_.spr_u2444__u2536_/* $VF was: spr⑄┶ */(65536);
         if (i) {
            this.spr_u2031_.spr_u2018_.spr_u222D_/* $VF was: spr∭ */();
         }

         this.spr_u2031_.spr_u2018_.spr_u232E__u2536_/* $VF was: spr⌮┶ */(sprzqp);
         if (this.spr_u2031_.spr_u3004__u00A9_/* $VF was: spr〄© */() == sprdaq.spr_u203C_) {
            this.spr_u2042__u2534_/* $VF was: spr⁂┴ */(sprzqp);
         }

         int l;
         if ((l = this.spr_u2031_.spr_u2018_.spr_u2444__u2536_/* $VF was: spr⑄┶ */(65536)) != -1 && l != k) {
            j = l - k;
            if (!sprxvp.spr_u2501__u2535_/* $VF was: spr━┵ */(this.spr_u2031_)) {
               this.spr_u2031_.spr_u2508__u2535_/* $VF was: spr┈┵ */(j);
               sprxvp.spr_u00A7__u2534_/* $VF was: spr§┴ */(this.spr_u2031_, true);
            }

            if (!sprxvp.spr_u2507__u2535_/* $VF was: spr┇┵ */(this.spr_u2031_).isEmpty()) {
               Collection<sprqop> collection = sprxvp.spr_u2507__u2535_/* $VF was: spr┇┵ */(this.spr_u2031_).values();
               sprqop[] asprqop2 = new sprqop[sprxvp.spr_u2507__u2535_/* $VF was: spr┇┵ */(this.spr_u2031_).size()];
               boolean flag = true;
               asprqop = collection.toArray(asprqop2);
            }
         }

         ExecutorService executorservice = sprxvp.spr_u222C__u2534_/* $VF was: spr∬┴ */();
         String s = sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000bJ\u0014v\u0010\"Eq@q\u0005v\u0014k\u000ee\u0013");
         Object[] aobject = new Object[1];
         boolean flag1 = true;
         aobject[0] = sprxvp.spr_u251A__u2534_/* $VF was: spr┚┴ */(this.spr_u2031_);
         executorservice.execute(new sprvxp(this, s, aobject));
      }

      if (asprqop != null && j != 0L) {
         sprqop[] asprqop1 = asprqop;
         int i1 = asprqop.length;

         int j1;
         for (int k1 = j1 = 0; k1 < i1; k1 = ++j1) {
            sprqop sprqop;
            synchronized (sprqop = asprqop1[j1]) {
               sprqop.spr_u2508__u2535_/* $VF was: spr┈┵ */(j);
            }
         }
      }
   }

   @Override
   public void spr_u2555__u00AE_/* $VF was: spr╕® */(int i, int j, List<sprstp> list) {
      sprxvp.spr_u2512__u2534_/* $VF was: spr┒┴ */(this.spr_u2031_, j, list);
   }
   private sprawp(sprxvp connection, sprjka writer) {
      super(sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("-2*-\u0016)B|\u0011"), new Object[] {sprxvp.spr_u251A__u2534_/* $VF was: spr┚┴ */(connection)});
      this.spr_u2031_ = connection;
      this.spr_u201D_ = writer;
   }

   public sprawp(sprxvp connection, sprjka writer, spryop syntheticMarker) {
      this(connection, writer);
   }

   private void spr_u2042__u2534_/* $VF was: spr⁂┴ */(sprzqp event) {
      Object[] args = new Object[1];
      args[0] = sprxvp.spr_u251A__u2534_/* $VF was: spr┚┴ */(this.spr_u2031_);
      sprxvp.spr_u222C__u2534_/* $VF was: spr∬┴ */().execute(new sprfqp(this, sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\t\u0011\u0016-\u0012yG*B\u0018!\u0012B\n\u0007-\u00160\f>\u0011"), args, event));
   }

}
