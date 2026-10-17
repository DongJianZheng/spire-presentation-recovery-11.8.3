package com.spire.presentation.packages;


import com.spire.presentation.packages.spraop;
import com.spire.presentation.packages.sprawp;
import com.spire.presentation.packages.sprcia;
import com.spire.presentation.packages.sprdaq;
import com.spire.presentation.packages.sprfrp;
import com.spire.presentation.packages.sprgqp;
import com.spire.presentation.packages.sprhrp;
import com.spire.presentation.packages.spriup;
import com.spire.presentation.packages.sprmrp;
import com.spire.presentation.packages.sprntp;
import com.spire.presentation.packages.sprnup;
import com.spire.presentation.packages.sprprn;
import com.spire.presentation.packages.sprpvp;
import com.spire.presentation.packages.sprqop;
import com.spire.presentation.packages.sprqxp;
import com.spire.presentation.packages.sprqxz;
import com.spire.presentation.packages.sprrha;
import com.spire.presentation.packages.sprrop;
import com.spire.presentation.packages.sprsia;
import com.spire.presentation.packages.sprstp;
import com.spire.presentation.packages.sprtja;
import com.spire.presentation.packages.sprtpp;
import com.spire.presentation.packages.sprwpp;
import com.spire.presentation.packages.spryop;
import com.spire.presentation.packages.spryqp;
import com.spire.presentation.packages.sprzqp;
import java.util.LinkedHashSet;
import java.util.concurrent.LinkedBlockingQueue;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class sprxvp implements Closeable {
   public static final boolean spr_u2026_ = !sprxvp.class.desiredAssertionStatus();

   private static final ExecutorService spr_uFE34_ = new ThreadPoolExecutor(
      0,
      Integer.MAX_VALUE,
      60L,
      TimeUnit.SECONDS,
      new SynchronousQueue<>(),
      sprtpp.spr_u2501__u2534_/* $VF was: spr━┴ */(sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("N|Icug!QsvlreTnyorbchxo"), true)
   );
   private final ExecutorService spr_u2042_;
   private final Map<Integer, sprqop> spr_u2030_ ;
   private int spr_uFE3C_;
   private final String spr_u2023_;
   public sprzqp spr_u2013_;
   public long spr_uFEFF__u2014_;
   public long spr_u00AC_;
   public final sprdaq spr_uFE3B_;
   private final sprrha spr_u203B_;
   private Map<Integer, spryqp> spr_u00A7_;
   public final sprcia spr_u2046_;
   private boolean spr_u2122_;
   private final Set<Integer> spr_u2021_;
   private boolean spr_u2022_;
   public final boolean spr_u00AE_;
   private int spr_u00A9_;
   private final sprnup spr_u2019_;
   private long spr_u00B6_ ;
   private static final int spr_u201C_ = 16777216;
   public final sprzqp spr_u2018_;
   private int spr_u2020_;
   public final sprawp spr_u203C_;
   public final sprtja spr_u201D_;
   public final Socket spr_u2031_;

   public sprdaq spr_u3004__u00A9_/* $VF was: spr〄© */() {
      return this.spr_uFE3B_;
   }

   public void spr_u250E__u2534_/* $VF was: spr┎┴ */(int i, boolean j, List<sprstp> list) throws IOException {
      this.spr_u201D_.spr_u00A7__u00AE_/* $VF was: spr§® */((boolean)j, i, list);
   }

   public synchronized int spr_u2541__u2535_/* $VF was: spr╁┵ */() {
      return this.spr_u2018_.spr_u2556__u2536_/* $VF was: spr╖┶ */(Integer.MAX_VALUE);
   }

   public synchronized int spr_u203C__u2535_/* $VF was: spr‼┵ */() {
      return this.spr_u2030_.size();
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() throws IOException {
      this.spr_u201D_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public synchronized sprqop spr_u2595__u2535_/* $VF was: spr▕┵ */(int i) {
      return this.spr_u2030_.get(i);
   }

   public void spr_u2508__u2535_/* $VF was: spr┈┵ */(long i) {
      this.spr_uFEFF__u2014_ += i;
      if (i > 0L) {
         this.notifyAll();
      }
   }

   public void spr_u224B__u2534_/* $VF was: spr≋┴ */(int i, sprmrp sprmrp) throws IOException {
      this.spr_u201D_.spr_u2581__u00A9_/* $VF was: spr▁© */(i, sprmrp);
   }

   public void spr_u257D__u2535_/* $VF was: spr╽┵ */(sprmrp sprmrp) throws IOException {
      synchronized (this.spr_u201D_) {
         int i;
         synchronized (this) {
            if (this.spr_u2022_) {
               return;
            }

            this.spr_u2022_ = true;
            i = this.spr_uFE3C_;
         }

         this.spr_u201D_.spr_u258B__u00AE_/* $VF was: spr▋® */(i, sprmrp, sprtpp.spr_u203C_);
      }
   }

   public void spr_u2504__u2535_/* $VF was: spr┄┵ */(int i, long j) {
      ExecutorService executorservice = spr_uFE34_;
      String s = sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("N|Icug!@hyexv7Tgevur!2r7rcsr`z!2e");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2023_;
      aobject[1] = i;
      executorservice.execute(new sprrop(this, s, aobject, i, j));
   }

   public void spr_u2446__u2534_/* $VF was: spr⑆┴ */(int i, boolean j, sprhrp sprhrp, long k) throws IOException {
      if (k == 0L) {
         this.spr_u201D_.spr_u25D0__u00A9_/* $VF was: spr◐© */((boolean)j, i, sprhrp, 0);
      } else {
         for (long i1 = k; i1 > 0L; i1 = k) {
            int l;
            synchronized (this) {
               try {
                  while (this.spr_uFEFF__u2014_ <= 0L) {
                     if (!this.spr_u2030_.containsKey(i)) {
                        throw new IOException(sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<>=/.'o)#%</+"));
                     }

                     this.wait();
                  }
               } catch (InterruptedException interruptedexception) {
                  throw new InterruptedIOException();
               }

               l = Math.min((int)Math.min(k, this.spr_uFEFF__u2014_), this.spr_u201D_.spr_u2021__u2122_/* $VF was: spr‡™ */());
               this.spr_uFEFF__u2014_ -= l;
            }

            k -= l;
            boolean flag;
            int j1;
            if (j && k == 0L) {
               flag = true;
               j1 = i;
            } else {
               flag = false;
               j1 = i;
            }

            this.spr_u201D_.spr_u25D0__u00A9_/* $VF was: spr◐© */(flag, j1, sprhrp, l);
         }
      }
   }

   public sprqop spr_u2327__u2534_/* $VF was: spr⌧┴ */(int i, List<sprstp> list, boolean j) throws IOException {
      if (this.spr_u00AE_) {
         throw new IllegalStateException(sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tm~dyu7bvoync!gtdi7srpbddud/"));
      } else if (this.spr_uFE3B_ != sprdaq.spr_u203C_) {
         throw new IllegalStateException(sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":=%;%,%#jnwo\u0002\u001b\u001e\u001f\u0015}"));
      } else {
         return this.spr_u25A7__u2535_/* $VF was: spr▧┵ */(i, list, (boolean)j, false);
      }
   }

   public synchronized long spr_u2510__u2535_/* $VF was: spr┐┵ */() {
      return this.spr_u00B6_;
   }

   public synchronized boolean spr_u2527__u2534_/* $VF was: spr┧┴ */() {
      return this.spr_u00B6_ != Long.MAX_VALUE;
   }

   public sprqop spr_u2242__u2534_/* $VF was: spr≂┴ */(List<sprstp> list, boolean i, boolean j) throws IOException {
      return this.spr_u25A7__u2535_/* $VF was: spr▧┵ */(0, list, (boolean)i, (boolean)j);
   }

   public void spr_u2588__u2535_/* $VF was: spr█┵ */() throws IOException {
      this.spr_u201D_.spr_u2586__u00A9_/* $VF was: spr▆© */();
      this.spr_u201D_.spr_u2590__u00AE_/* $VF was: spr▐® */(this.spr_u2013_);
      int i;
      if ((i = this.spr_u2013_.spr_u2444__u2536_/* $VF was: spr⑄┶ */(65536)) != 65536) {
         this.spr_u201D_.spr_u215E__u00AE_/* $VF was: spr⅞® */(0, i - 65536);
      }
   }

   @Override
   public void close() throws IOException {
      this.spr_u06E9__u2534_/* $VF was: spr۩┴ */(sprmrp.spr_u203C_, sprmrp.spr_uFEFF__u2014_);
   }

   public void spr_u2157__u2535_/* $VF was: spr⅗┵ */(int i, sprmrp sprmrp) {
      ExecutorService executorservice = spr_uFE34_;
      String s = sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("N|Icug!2r7rcsr`z!2e");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2023_;
      aobject[1] = i;
      executorservice.submit(new spryop(this, s, aobject, i, sprmrp));
   }

   public void spr_u3180__u2535_/* $VF was: sprㆀ┵ */(sprzqp sprzqp) throws IOException {
      synchronized (this.spr_u201D_) {
         synchronized (this) {
            if (this.spr_u2022_) {
               throw new IOException(sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9'?;. =!"));
            }

            this.spr_u2013_.spr_u232E__u2536_/* $VF was: spr⌮┶ */(sprzqp);
            this.spr_u201D_.spr_u2590__u00AE_/* $VF was: spr▐® */(sprzqp);
         }
      }
   }

   public synchronized sprqop spr_u2020__u2534_/* $VF was: spr†┴ */(int i) {
      sprqop sprqop;
      if ((sprqop = this.spr_u2030_.remove(i)) != null && this.spr_u2030_.isEmpty()) {
         this.spr_uFE34__u2534_/* $VF was: spr︴┴ */(true);
      }

      this.notifyAll();
      return sprqop;
   }

   public spryqp spr_u25A4__u2535_/* $VF was: spr▤┵ */() throws IOException {
      spryqp spryqp = new spryqp();
      int i;
      synchronized (this) {
         if (this.spr_u2022_) {
            throw new IOException(sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9'?;. =!"));
         }

         i = this.spr_u00A9_;
         this.spr_u00A9_ += 2;
         if (this.spr_u00A7_ == null) {
            this.spr_u00A7_ = new HashMap<>();
         }

         this.spr_u00A7_.put(i, spryqp);
      }

      this.spr_u2587__u2535_/* $VF was: spr▇┵ */(false, i, 1330343787, spryqp);
      return spryqp;
   }

   public static Map spr_u2507__u2535_(sprxvp arg0) {
      return arg0.spr_u2030_;
   }

   public static sprrha spr_u257B__u2535_(sprxvp arg0) {
      return arg0.spr_u203B_;
   }

   public static Set spr_u203B__u2534_(sprxvp arg0) {
      return arg0.spr_u2021_;
   }

   public static boolean spr_u2502__u2535_(sprxvp arg0, int arg1) {
      return arg0.spr_u2585__u2535_(arg1);
   }

   public static String spr_u251A__u2534_(sprxvp arg0) {
      return arg0.spr_u2023_;
   }

   public static ExecutorService spr_u222C__u2534_() {
      return spr_uFE34_;
   }

   private sprqop spr_u25A7__u2535_(int arg0, List<sprstp> arg1, boolean arg2, boolean arg3) throws IOException {
      boolean var5 = !arg2;
      boolean var6 = !arg3;
      sprqop var7;
      sprtja var9;
      synchronized(var9 = this.spr_u201D_) {
         int var8;
         synchronized(this) {
            if (this.spr_u2022_) {
               throw new IOException(sprprn.spr_u2156__u201C_("dibusn`o"));
            }

            var8 = this.spr_u2020_;
            this.spr_u2020_ += 2;
            if ((var7 = new sprqop(var8, this, var5, var6, arg1)).spr_u252E__u2509_()) {
               this.spr_u2030_.put(var8, var7);
               this.spr_uFE34__u2534_(false);
            }
         }

         sprtja var10000;
         if (arg0 == 0) {
            var10000 = var9;
            this.spr_u201D_.spr_u258F__u00A9_(var5, var6, var8, arg0, arg1);
         } else {
            if (this.spr_u00AE_) {
               throw new IllegalArgumentException(sprqxz.spr_u2156__u201C_(",&&/!>o9;8*+\"9o9'%:&+$h>o\".<*j.9<%,#.>*.o9;8*+\"j\u0006\u000e<"));
            }

            this.spr_u201D_.spr_u2555__u00AE_(arg0, var8, arg1);
            var10000 = var9;
         }

      }

      if (!arg2) {
         this.spr_u201D_.spr_u222D__u00AE_();
      }

      return var7;
   }

   private synchronized /* synthetic */ void spr_uFE34__u2534_(boolean arg0) {
        this.spr_u00B6_ = arg0 ? System.nanoTime() : Long.MAX_VALUE;
    }

   public static /* synthetic */ sprnup spr_u246B__u2535_(sprxvp arg0) {
        return arg0.spr_u2019_;
    }

   private boolean spr_u2585__u2535_(int id) {
      return this.spr_uFE3B_ == sprdaq.spr_u203C_ && id != 0 && (id & 1) == 0;
   }

   private void spr_u2587__u2535_(boolean flag, int id, int value, spryqp pending) throws IOException {
      synchronized (this.spr_u201D_) {
         if (pending != null) {
            pending.spr_u2543__u00AE_();
         }
         this.spr_u201D_.spr_u2020__u00AE_(flag, id, value);
      }
   }

   private void spr_u2030__u2534_(int id, List<sprstp> items, boolean flag) {
      Object[] args = new Object[2];
      args[0] = this.spr_u2023_;
      args[1] = id;
      this.spr_u2042_.execute(new sprntp(this, sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Xj_ucq7$d!Gtdi7Ir`sderL$d\\"), args, id, items, flag));
   }

   private void spr_u2022__u2534_(int id, List<sprstp> items) {
      synchronized (this) {
         if (this.spr_u2021_.contains(id)) {
            this.spr_u2157__u2535_(id, sprmrp.spr_u2026_);
            return;
         }
         this.spr_u2021_.add(id);
      }
      Object[] args = new Object[] {this.spr_u2023_, id};
      this.spr_u2042_.execute(new sprgqp(this, sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\u0005$\\u0002;>?jj9o\\u001a:9'j\\u001d/</;\\u0011j9\\u0012"), args, id, items));
   }

   private void spr_u25A0__u2535_(int id, sprsia input, int length, boolean flag) throws IOException {
      sprhrp result = new sprhrp();
      input.spr_u2590__u00AC_/* $VF was: spr▐¬ */((long)length);
      input.spr_u251F__u00A9_/* $VF was: spr┟© */(result, (long)length);
      if (result.spr_u2339_/* $VF was: spr⌹ */() != (long)length) {
         throw new IOException(result.spr_u2339_/* $VF was: spr⌹ */() + sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7 *!") + length);
      }
      Object[] args = new Object[] {this.spr_u2023_, id};
      this.spr_u2042_.execute(new sprqxp(this, sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\u0000!\\u0007>;:oo<j\\u001f?<\\\"o\\u000e.>.\\u0011j9\\u0012"), args, id, result, length, flag));
   }

   private void spr_u2514__u2535_(int id, sprmrp status) {
      Object[] args = new Object[] {this.spr_u2023_, id};
      this.spr_u2042_.execute(new sprpvp(this, sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\u0005$\\u0002;>?jj9o\\u001a:9'j\\u001d/</;\\u0011j9\\u0012"), args, id, status));
   }

   private void spr_u06E9__u2534_(sprmrp firstStatus, sprmrp closeStatus) throws IOException {
      if (!spr_u2026_ && Thread.holdsLock(this)) {
         throw new AssertionError();
      }
      IOException failure = null;
      try {
         this.spr_u257D__u2535_(firstStatus);
      } catch (IOException ex) {
         failure = ex;
      }
      sprqop[] requests = null;
      spryqp[] pending = null;
      synchronized (this) {
         if (!this.spr_u2030_.isEmpty()) {
            requests = this.spr_u2030_.values().toArray(new sprqop[this.spr_u2030_.size()]);
            this.spr_u2030_.clear();
            this.spr_uFE34__u2534_(false);
         }
         if (this.spr_u00A7_ != null) {
            pending = this.spr_u00A7_.values().toArray(new spryqp[this.spr_u00A7_.size()]);
            this.spr_u00A7_ = null;
         }
      }
      if (requests != null) {
         for (sprqop request : requests) {
            try {
               request.spr_u2511__u2534_/* $VF was: spr┑┴ */(closeStatus);
            } catch (IOException ex) {
               if (failure != null) {
                  failure = ex;
               }
            }
         }
      }
      if (pending != null) {
         for (spryqp item : pending) {
            item.spr_u2543__u00AE_/* $VF was: spr╃® */();
         }
      }
      try {
         this.spr_u201D_.close();
      } catch (IOException ex) {
         if (failure == null) {
            failure = ex;
         }
      }
      try {
         this.spr_u2031_.close();
      } catch (IOException ex) {
         failure = ex;
      }
      if (failure != null) {
         throw failure;
      }
   }

   public static void spr_u2031__u2535_(sprxvp owner, int id, List<sprstp> items, boolean flag) {
      owner.spr_u2030__u2534_(id, items, flag);
   }
   public static boolean spr_u2503__u2534_(sprxvp owner) { return owner.spr_u2022_; }
   public static int spr_u2586__u2535_(sprxvp owner) { return owner.spr_uFE3C_; }
   public static int spr_u257F__u2535_(sprxvp owner) { return owner.spr_u2020_; }
   public static int spr_u2551__u2535_(sprxvp owner, int value) { owner.spr_uFE3C_ = value; return value; }
   public static spryqp spr_u2546__u2535_(sprxvp owner, int id) { synchronized (owner) { return owner.spr_u00A7_ == null ? null : owner.spr_u00A7_.remove(id); } }
   public static void spr_u222E__u2535_(com.spire.presentation.packages.sprxvp arg0, boolean arg1, int arg2, int arg3, com.spire.presentation.packages.spryqp arg4) {
      arg0.spr_u2593__u2535_((boolean)(arg1), (int)(arg2), (int)(arg3), (com.spire.presentation.packages.spryqp)(arg4));
      return;
   }
   public static void spr_u25A6__u2535_(sprxvp owner, int id, sprsia input, int length, boolean flag) throws IOException { owner.spr_u25A0__u2535_(id, input, length, flag); }
   public static void spr_u252D__u2535_(sprxvp owner, sprmrp firstStatus, sprmrp closeStatus) throws IOException { owner.spr_u06E9__u2534_(firstStatus, closeStatus); }
   public static boolean spr_u2042__u2535_(sprxvp owner, boolean closed) { owner.spr_u2022_ = closed; return closed; }
   public static void spr_u2122__u2535_(sprxvp owner, int id, sprmrp status) { owner.spr_u2514__u2535_(id, status); }
   public static boolean spr_u2501__u2535_(sprxvp owner) { return owner.spr_u2122_; }
   public static boolean spr_u00A7__u2534_(sprxvp owner, boolean value) { owner.spr_u2122_ = value; return value; }
   public static void spr_u2512__u2534_(sprxvp owner, int id, List<sprstp> items) { owner.spr_u2022__u2534_(id, items); }

   public static void spr_u2580__u2535_(com.spire.presentation.packages.sprxvp arg0, boolean arg1, int arg2, int arg3, com.spire.presentation.packages.spryqp arg4) throws java.io.IOException {
      arg0.spr_u2587__u2535_((boolean)(arg1), (int)(arg2), (int)(arg3), (com.spire.presentation.packages.spryqp)(arg4));
      return;
   }

   private void spr_u2593__u2535_(boolean arg0, int arg1, int arg2, com.spire.presentation.packages.spryqp arg3) {
      java.util.concurrent.ExecutorService recoveredValue0 = com.spire.presentation.packages.sprxvp.spr_uFE34_;
      java.lang.String recoveredValue2;
      java.lang.String recoveredValue3;
      java.lang.Object[] recoveredValue4;
      java.lang.String recoveredValue5;
      java.lang.Integer recoveredValue6;
      java.lang.Integer recoveredValue7;
      com.spire.presentation.packages.sprwpp recoveredValue8 = new com.spire.presentation.packages.sprwpp((switch (0) { default -> {
         recoveredValue2 = "N|Icug!2r7q~op!21/y21/y";
         recoveredValue3 = com.spire.presentation.packages.sprprn.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         recoveredValue4 = new java.lang.Object[3];
         recoveredValue5 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u2023_;
         ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue5;
         recoveredValue6 = java.lang.Integer.valueOf((int)(arg1));
         ((java.lang.Object[])(recoveredValue4))[1] = recoveredValue6;
         recoveredValue7 = java.lang.Integer.valueOf((int)(arg2));
         ((java.lang.Object[])(recoveredValue4))[2] = recoveredValue7;
         yield (com.spire.presentation.packages.sprxvp)(this);
      } }), (java.lang.String)(recoveredValue3), (java.lang.Object[])(recoveredValue4), (boolean)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.spryqp)(arg3));
      ((java.util.concurrent.ExecutorService)(recoveredValue0)).execute((java.lang.Runnable)(recoveredValue8));
      return;
   }


   private sprxvp(com.spire.presentation.packages.spraop arg0) throws java.io.IOException {
      super();
      java.util.HashMap recoveredValue1 = new java.util.HashMap();
      this.spr_u2030_ = (java.util.Map<java.lang.Integer, com.spire.presentation.packages.sprqop>)(recoveredValue1);
      long recoveredValue2 = java.lang.System.nanoTime();
      this.spr_u00B6_ = recoveredValue2;
      this.spr_u00AC_ = 0L;
      com.spire.presentation.packages.sprzqp recoveredValue4 = new com.spire.presentation.packages.sprzqp();
      this.spr_u2013_ = recoveredValue4;
      com.spire.presentation.packages.sprzqp recoveredValue6 = new com.spire.presentation.packages.sprzqp();
      this.spr_u2018_ = recoveredValue6;
      this.spr_u2122_ = ((0 & 1) != 0);
      java.util.LinkedHashSet recoveredValue8 = new java.util.LinkedHashSet();
      this.spr_u2021_ = (java.util.Set<java.lang.Integer>)(recoveredValue8);
      com.spire.presentation.packages.sprdaq recoveredValue9 = com.spire.presentation.packages.spraop.spr_u21A0__u2535_((com.spire.presentation.packages.spraop)(arg0));
      this.spr_uFE3B_ = recoveredValue9;
      com.spire.presentation.packages.sprrha recoveredValue10 = com.spire.presentation.packages.spraop.spr_u251F__u2535_((com.spire.presentation.packages.spraop)(arg0));
      this.spr_u203B_ = recoveredValue10;
      boolean recoveredValue11 = com.spire.presentation.packages.spraop.spr_uFE34__u2535_((com.spire.presentation.packages.spraop)(arg0));
      this.spr_u00AE_ = recoveredValue11;
      com.spire.presentation.packages.sprnup recoveredValue12 = com.spire.presentation.packages.spraop.spr_u250D__u2535_((com.spire.presentation.packages.spraop)(arg0));
      this.spr_u2019_ = recoveredValue12;
      boolean recoveredValue13 = com.spire.presentation.packages.spraop.spr_uFE34__u2535_((com.spire.presentation.packages.spraop)(arg0));
      int recoveredValue17;
      joinrecoveredValue14: {
if ((recoveredValue13 ? 1 : 0) == 0) {
         recoveredValue17 = (int)(2);
         break joinrecoveredValue14;
      } else {
         recoveredValue17 = (int)(1);
         break joinrecoveredValue14;
      }
      }
      this.spr_u2020_ = recoveredValue17;
      boolean recoveredValue18 = com.spire.presentation.packages.spraop.spr_uFE34__u2535_((com.spire.presentation.packages.spraop)(arg0));
      joinrecoveredValue19: {
if ((recoveredValue18 ? 1 : 0) == 0) {
         
         break joinrecoveredValue19;
      } else {
         com.spire.presentation.packages.sprdaq recoveredValue21 = ((com.spire.presentation.packages.sprxvp)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprdaq recoveredValue22 = com.spire.presentation.packages.sprdaq.spr_u203C_;
         if (((java.lang.Object)(recoveredValue21)) != ((java.lang.Object)(recoveredValue22))) {
            
            break joinrecoveredValue19;
         } else {
            int recoveredValue24 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u2020_;
            int recoveredValue25 = (recoveredValue24 + 2);
            this.spr_u2020_ = recoveredValue25;
            
            break joinrecoveredValue19;
         }
      }
      }
      boolean recoveredValue27 = com.spire.presentation.packages.spraop.spr_uFE34__u2535_((com.spire.presentation.packages.spraop)(arg0));
      int recoveredValue31;
      joinrecoveredValue28: {
if ((recoveredValue27 ? 1 : 0) == 0) {
         recoveredValue31 = (int)(2);
         break joinrecoveredValue28;
      } else {
         recoveredValue31 = (int)(1);
         break joinrecoveredValue28;
      }
      }
      this.spr_u00A9_ = recoveredValue31;
      boolean recoveredValue32 = com.spire.presentation.packages.spraop.spr_uFE34__u2535_((com.spire.presentation.packages.spraop)(arg0));
      joinrecoveredValue33: {
if ((recoveredValue32 ? 1 : 0) == 0) {
         
         break joinrecoveredValue33;
      } else {
         com.spire.presentation.packages.sprzqp recoveredValue35 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u2013_;
         com.spire.presentation.packages.sprzqp recoveredValue36 = ((com.spire.presentation.packages.sprzqp)(recoveredValue35)).spr_u2122__u2536_((int)(7), (int)(0), (int)(16777216));
         
         break joinrecoveredValue33;
      }
      }
      java.lang.String recoveredValue38 = com.spire.presentation.packages.spraop.spr_u253A__u2535_((com.spire.presentation.packages.spraop)(arg0));
      this.spr_u2023_ = recoveredValue38;
      com.spire.presentation.packages.sprdaq recoveredValue39 = ((com.spire.presentation.packages.sprxvp)(this)).spr_uFE3B_;
      com.spire.presentation.packages.sprdaq recoveredValue40 = com.spire.presentation.packages.sprdaq.spr_u203C_;
      if (((java.lang.Object)(recoveredValue39)) != ((java.lang.Object)(recoveredValue40))) {
         com.spire.presentation.packages.sprdaq recoveredValue41 = ((com.spire.presentation.packages.sprxvp)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprdaq recoveredValue42 = com.spire.presentation.packages.sprdaq.spr_u2026_;
         if (((java.lang.Object)(recoveredValue41)) != ((java.lang.Object)(recoveredValue42))) {
            java.lang.AssertionError recoveredValue45 = new java.lang.AssertionError((java.lang.Object)((((com.spire.presentation.packages.sprxvp)(this)).spr_uFE3B_)));
            throw recoveredValue45;
         } else {
            com.spire.presentation.packages.sprfrp recoveredValue47 = new com.spire.presentation.packages.sprfrp();
            this.spr_u2046_ = recoveredValue47;
            this.spr_u2042_ = null;
            com.spire.presentation.packages.sprzqp recoveredValue48 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u2018_;
            int recoveredValue49 = ((com.spire.presentation.packages.sprzqp)(recoveredValue48)).spr_u2444__u2536_((int)(65536));
            long recoveredValue50 = (long)(recoveredValue49);
            this.spr_uFEFF__u2014_ = recoveredValue50;
            java.net.Socket recoveredValue51 = com.spire.presentation.packages.spraop.spr_u2581__u2535_((com.spire.presentation.packages.spraop)(arg0));
            this.spr_u2031_ = recoveredValue51;
            com.spire.presentation.packages.sprcia recoveredValue52 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u2046_;
            com.spire.presentation.packages.sprhla recoveredValue53 = com.spire.presentation.packages.spraop.spr_u2582__u2535_((com.spire.presentation.packages.spraop)(arg0));
            boolean recoveredValue54 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u00AE_;
            com.spire.presentation.packages.sprtja recoveredValue55 = ((com.spire.presentation.packages.sprcia)(recoveredValue52)).spr_u2120__u00A9_((com.spire.presentation.packages.sprhla)(recoveredValue53), (boolean)(recoveredValue54));
            this.spr_u201D_ = recoveredValue55;
            com.spire.presentation.packages.sprawp recoveredValue61 = new com.spire.presentation.packages.sprawp((com.spire.presentation.packages.sprxvp)(this), (com.spire.presentation.packages.sprjka)((((com.spire.presentation.packages.sprcia)((((com.spire.presentation.packages.sprxvp)(this)).spr_u2046_))).spr_u2584__u00A9_((com.spire.presentation.packages.sprsia)((com.spire.presentation.packages.spraop.spr_u250F__u2535_((com.spire.presentation.packages.spraop)(arg0)))), (boolean)((((com.spire.presentation.packages.sprxvp)(this)).spr_u00AE_))))), (com.spire.presentation.packages.spryop)(null));
            this.spr_u203C_ = recoveredValue61;
            java.lang.Thread recoveredValue64 = new java.lang.Thread((java.lang.Runnable)((((com.spire.presentation.packages.sprxvp)(this)).spr_u203C_)));
            ((java.lang.Thread)(recoveredValue64)).start();
            return;
         }
      } else {
         com.spire.presentation.packages.spriup recoveredValue66 = new com.spire.presentation.packages.spriup();
         this.spr_u2046_ = recoveredValue66;
         java.util.concurrent.TimeUnit recoveredValue68;
         java.util.concurrent.LinkedBlockingQueue recoveredValue70;
         java.lang.String recoveredValue71;
         java.lang.String recoveredValue72;
         java.lang.Object[] recoveredValue73;
         java.lang.String recoveredValue74;
         java.lang.String recoveredValue75;
         java.util.concurrent.ThreadFactory recoveredValue76;
         java.util.concurrent.ThreadPoolExecutor recoveredValue77 = new java.util.concurrent.ThreadPoolExecutor((switch (0) { default -> {
            recoveredValue68 = java.util.concurrent.TimeUnit.SECONDS;
            recoveredValue70 = new java.util.concurrent.LinkedBlockingQueue();
            recoveredValue71 = "\u0000!\u0007>;:oo<j\u001f?<\"o\u0005-9*89/=";
            recoveredValue72 = com.spire.presentation.packages.sprqxz.spr_u2156__u201C_((java.lang.String)(recoveredValue71));
            recoveredValue73 = new java.lang.Object[1];
            recoveredValue74 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u2023_;
            ((java.lang.Object[])(recoveredValue73))[0] = recoveredValue74;
            recoveredValue75 = java.lang.String.format((java.lang.String)(recoveredValue72), (java.lang.Object[])(recoveredValue73));
            recoveredValue76 = com.spire.presentation.packages.sprtpp.spr_u2501__u2534_((java.lang.String)(recoveredValue75), (boolean)(((1 & 1) != 0)));
            yield (int)(0);
         } }), (int)(1), (long)(60L), (java.util.concurrent.TimeUnit)(recoveredValue68), (java.util.concurrent.BlockingQueue)(recoveredValue70), (java.util.concurrent.ThreadFactory)(recoveredValue76));
         this.spr_u2042_ = recoveredValue77;
         com.spire.presentation.packages.sprzqp recoveredValue78 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u2018_;
         com.spire.presentation.packages.sprzqp recoveredValue79 = ((com.spire.presentation.packages.sprzqp)(recoveredValue78)).spr_u2122__u2536_((int)(7), (int)(0), (int)(65535));
         com.spire.presentation.packages.sprzqp recoveredValue80 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u2018_;
         com.spire.presentation.packages.sprzqp recoveredValue81 = ((com.spire.presentation.packages.sprzqp)(recoveredValue80)).spr_u2122__u2536_((int)(5), (int)(0), (int)(16384));
         com.spire.presentation.packages.sprzqp recoveredValue82 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u2018_;
         int recoveredValue83 = ((com.spire.presentation.packages.sprzqp)(recoveredValue82)).spr_u2444__u2536_((int)(65536));
         long recoveredValue84 = (long)(recoveredValue83);
         this.spr_uFEFF__u2014_ = recoveredValue84;
         java.net.Socket recoveredValue85 = com.spire.presentation.packages.spraop.spr_u2581__u2535_((com.spire.presentation.packages.spraop)(arg0));
         this.spr_u2031_ = recoveredValue85;
         com.spire.presentation.packages.sprcia recoveredValue86 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u2046_;
         com.spire.presentation.packages.sprhla recoveredValue87 = com.spire.presentation.packages.spraop.spr_u2582__u2535_((com.spire.presentation.packages.spraop)(arg0));
         boolean recoveredValue88 = ((com.spire.presentation.packages.sprxvp)(this)).spr_u00AE_;
         com.spire.presentation.packages.sprtja recoveredValue89 = ((com.spire.presentation.packages.sprcia)(recoveredValue86)).spr_u2120__u00A9_((com.spire.presentation.packages.sprhla)(recoveredValue87), (boolean)(recoveredValue88));
         this.spr_u201D_ = recoveredValue89;
         com.spire.presentation.packages.sprawp recoveredValue95 = new com.spire.presentation.packages.sprawp((com.spire.presentation.packages.sprxvp)(this), (com.spire.presentation.packages.sprjka)((((com.spire.presentation.packages.sprcia)((((com.spire.presentation.packages.sprxvp)(this)).spr_u2046_))).spr_u2584__u00A9_((com.spire.presentation.packages.sprsia)((com.spire.presentation.packages.spraop.spr_u250F__u2535_((com.spire.presentation.packages.spraop)(arg0)))), (boolean)((((com.spire.presentation.packages.sprxvp)(this)).spr_u00AE_))))), (com.spire.presentation.packages.spryop)(null));
         this.spr_u203C_ = recoveredValue95;
         java.lang.Thread recoveredValue98 = new java.lang.Thread((java.lang.Runnable)((((com.spire.presentation.packages.sprxvp)(this)).spr_u203C_)));
         ((java.lang.Thread)(recoveredValue98)).start();
         return;
      }
   }

   public sprxvp(com.spire.presentation.packages.spraop arg0, com.spire.presentation.packages.spryop arg1) throws java.io.IOException {
      this((com.spire.presentation.packages.spraop)(arg0));
      return;
   }
}
