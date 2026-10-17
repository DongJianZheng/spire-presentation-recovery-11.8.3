package com.spire.presentation.packages;


import com.spire.presentation.packages.spratp;
import com.spire.presentation.packages.sprbpp;
import com.spire.presentation.packages.sprfiz;
import com.spire.presentation.packages.sprksp;
import com.spire.presentation.packages.sprmrp;
import com.spire.presentation.packages.sprppp;
import com.spire.presentation.packages.sprrca;
import com.spire.presentation.packages.sprrxp;
import com.spire.presentation.packages.sprsia;
import com.spire.presentation.packages.sprstp;
import com.spire.presentation.packages.sprtci;
import com.spire.presentation.packages.sprwda;
import com.spire.presentation.packages.sprxvp;
import java.io.InterruptedIOException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class sprqop {
   public static final boolean spr_u2026_ = !sprqop.class.desiredAssertionStatus();

   private final int spr_u2022_;
   private List<sprstp> spr_u00AE_;
   private final sprppp spr_u00A9_;
   private final sprppp spr_u2019_;
   public long spr_u00B6_;
   private final sprksp spr_u201C_;
   public final sprrxp spr_u2018_;
   private final List<sprstp> spr_u2020_;
   private sprmrp spr_u203C_;
   public long spr_u201D_ = 0L;
   private final sprxvp spr_u2031_;

   public synchronized boolean spr_u252E__u2509_/* $VF was: spr┮┉ */() {
      return this.spr_u203C_ != null
         ? false
         : !sprksp.spr_u2021__u2534_/* $VF was: spr‡┴ */(this.spr_u201C_) && !sprksp.spr_u00A9__u2534_/* $VF was: spr©┴ */(this.spr_u201C_)
            || !sprrxp.spr_uFE3B__u2534_/* $VF was: spr︻┴ */(this.spr_u2018_) && !sprrxp.spr_u2026__u2534_/* $VF was: spr…┴ */(this.spr_u2018_)
            || this.spr_u00AE_ == null;
   }

   public void spr_u2589__u2535_/* $VF was: spr▉┵ */(sprsia sprsia, int i) throws IOException {
      if (!spr_u2026_ && Thread.holdsLock(this)) {
         throw new AssertionError();
      }

      this.spr_u201C_.spr_uFE3C__u2535_/* $VF was: spr︼┵ */(sprsia, i);
   }

   public sprqop(int i, sprxvp sprxvp, boolean j, boolean k, List<sprstp> list) {
      this.spr_u2019_ = new sprppp(this);
      this.spr_u00A9_ = new sprppp(this);
      this.spr_u203C_ = null;
      if (sprxvp == null) {
         throw new NullPointerException(sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0001\u000b\u0000\u0000\r\u0011\u0007\n\u0000ESXN\u000b\u001b\t\u0002"));
      }

      if (list == null) {
         throw new NullPointerException(sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */(",_/O;I*r;[:_,I~\u0007c\u001a0O2V"));
      }

      this.spr_u2022_ = i;
      this.spr_u2031_ = sprxvp;
      this.spr_u00B6_ = sprxvp.spr_u2018_.spr_u2444__u2536_/* $VF was: spr⑄┶ */(65536);
      this.spr_u201C_ = new sprksp(this, sprxvp.spr_u2013_.spr_u2444__u2536_/* $VF was: spr⑄┶ */(65536), null);
      this.spr_u2018_ = new sprrxp(this);
      sprksp.spr_u254B__u2535_/* $VF was: spr╋┵ */(this.spr_u201C_, (boolean)k);
      sprrxp.spr_u21A0__u2534_/* $VF was: spr↠┴ */(this.spr_u2018_, (boolean)j);
      this.spr_u2020_ = list;
   }

   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2022_;
   }

   public synchronized sprmrp spr_u224C__u222B_/* $VF was: spr≌∫ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u222D__u2535_/* $VF was: spr∭┵ */() {
      boolean flag = (this.spr_u2022_ & 1) == 1;
      return this.spr_u2031_.spr_u00AE_ == flag;
   }

   public spratp spr_u2339__u2535_/* $VF was: spr⌹┵ */() {
      return this.spr_u00A9_;
   }

   public sprxvp spr_u2159__u2536_/* $VF was: spr⅙┶ */() {
      return this.spr_u2031_;
   }

   public sprwda spr_u2326__u2534_/* $VF was: spr⌦┴ */() {
      synchronized (this) {
         if (this.spr_u00AE_ == null && !this.spr_u222D__u2535_/* $VF was: spr∭┵ */()) {
            throw new IllegalStateException(
               sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0017\u000b\u0015\u0002\u001cN\u0007\u000b\u0003\u0001\u0017\u000bE\u001c\u0000\u001f\u0010\u000b\u0016\u001a\f\u0000\u0002N\u0011\u0006\u0000N\u0016\u0007\u000b\u0005"
               )
            );
         }
      }

      return this.spr_u2018_;
   }

   public void spr_u2511__u2534_/* $VF was: spr┑┴ */(sprmrp sprmrp) throws IOException {
      if (this.spr_u25A9__u2535_/* $VF was: spr▩┵ */(sprmrp)) {
         this.spr_u2031_.spr_u224B__u2534_/* $VF was: spr≋┴ */(this.spr_u2022_, sprmrp);
      }
   }

   public List<sprstp> spr_u232C__u2535_/* $VF was: spr⌬┵ */() {
      return this.spr_u2020_;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2520__u2534_/* $VF was: spr┠┴ */(List<sprstp> list, sprbpp sprbpp) {
      if (!spr_u2026_ && Thread.holdsLock(this)) {
         throw new AssertionError();
      }

      sprmrp sprmrp = null;
      boolean flag = true;
      sprqop sprqopx = this;
      synchronized (this) {
         if (this.spr_u00AE_ == null) {
            if (sprbpp.spr_u251D__u2534_/* $VF was: spr┝┴ */()) {
               sprmrp = sprmrp.spr_u2026_;
               sprqopx = sprqopx;
            } else {
               this.spr_u00AE_ = list;
               flag = this.spr_u252E__u2509_/* $VF was: spr┮┉ */();
               this.notifyAll();
               sprqopx = sprqopx;
            }
         } else if (sprbpp.spr_u2519__u2535_/* $VF was: spr┙┵ */()) {
            sprmrp = sprmrp.spr_u2019_;
            sprqopx = sprqopx;
         } else {
            ArrayList arraylist = new ArrayList();
            sprqopx = sprqopx;
            arraylist.addAll(this.spr_u00AE_);
            arraylist.addAll(list);
            this.spr_u00AE_ = arraylist;
         }

         // $VF: monitorexit
      }

      if (sprmrp != null) {
         this.spr_u224C__u2535_/* $VF was: spr≌┵ */(sprmrp);
      } else {
         if (!flag) {
            this.spr_u2031_.spr_u2020__u2534_/* $VF was: spr†┴ */(this.spr_u2022_);
         }
      }
   }

   public void spr_u2514__u2534_/* $VF was: spr└┴ */() {
      if (!spr_u2026_ && Thread.holdsLock(this)) {
         throw new AssertionError();
      }

      boolean flag;
      synchronized (this) {
         sprksp.spr_u254B__u2535_/* $VF was: spr╋┵ */(this.spr_u201C_, true);
         flag = this.spr_u252E__u2509_/* $VF was: spr┮┉ */();
         this.notifyAll();
      }

      if (!flag) {
         this.spr_u2031_.spr_u2020__u2534_/* $VF was: spr†┴ */(this.spr_u2022_);
      }
   }

   public void spr_u2583__u2535_/* $VF was: spr▃┵ */(List<sprstp> list, boolean i) throws IOException {
      if (!spr_u2026_ && Thread.holdsLock(this)) {
         throw new AssertionError();
      }

      boolean flag = false;
      synchronized (this) {
         if (list == null) {
            throw new NullPointerException(sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("H;I.U0I;r;[:_,I~\u0007c\u001a0O2V"));
         }

         if (this.spr_u00AE_ != null) {
            throw new IllegalStateException(
               sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u000b\u0015\u0002\u001cN\u0004\u0002\u0017\u000b\u0004\n\u001cN\u0016\u000b\u000b\u001a")
            );
         }

         this.spr_u00AE_ = list;
         if (!i) {
            sprrxp.spr_u21A0__u2534_/* $VF was: spr↠┴ */(this.spr_u2018_, true);
            flag = true;
         }
      }

      this.spr_u2031_.spr_u250E__u2534_/* $VF was: spr┎┴ */(this.spr_u2022_, flag, list);
      if (flag) {
         this.spr_u2031_.spr_u222D__u00AE_/* $VF was: spr∭® */();
      }
   }

   public spratp spr_u251F__u2534_/* $VF was: spr┟┴ */() {
      return this.spr_u2019_;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public synchronized List<sprstp> spr_u251B__u2534_/* $VF was: spr┛┴ */() throws IOException {
      this.spr_u2019_.spr_u2587__u252B_/* $VF was: spr▇┫ */();

      try {
         while (this.spr_u00AE_ == null && this.spr_u203C_ == null) {
            this.spr_u2529__u2535_/* $VF was: spr┩┵ */();
         }
      } catch (Throwable throwable) {
         this.spr_u2019_.spr_u215E__u2535_/* $VF was: spr⅞┵ */();
         throw throwable;
      }

      this.spr_u2019_.spr_u215E__u2535_/* $VF was: spr⅞┵ */();
      if (this.spr_u00AE_ != null) {
         return this.spr_u00AE_;
      } else {
         throw new IOException(new StringBuilder().insert(0, sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("-N,_?W~M?I~H;I;Nd\u001a")).append(this.spr_u203C_).toString());
      }
   }

   public void spr_u224C__u2535_/* $VF was: spr≌┵ */(sprmrp sprmrp) {
      if (this.spr_u25A9__u2535_/* $VF was: spr▩┵ */(sprmrp)) {
         this.spr_u2031_.spr_u2157__u2535_/* $VF was: spr⅗┵ */(this.spr_u2022_, sprmrp);
      }
   }

   public sprrca spr_u257A__u2444_/* $VF was: spr╺⑄ */() {
      return this.spr_u201C_;
   }

   public void spr_u2508__u2535_/* $VF was: spr┈┵ */(long i) {
      this.spr_u00B6_ += i;
      if (i > 0L) {
         this.notifyAll();
      }
   }

   public synchronized void spr_u2554__u2535_/* $VF was: spr╔┵ */(sprmrp sprmrp) {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprmrp;
         this.notifyAll();
      }
   }

   public static sprxvp spr_u21A1__u2535_(sprqop arg0) {
      return arg0.spr_u2031_;
   }

   private boolean spr_u25A9__u2535_(sprmrp arg0) {
      assert !Thread.holdsLock(this);

      synchronized(this) {
         if (this.spr_u203C_ != null) {
            return false;
         }

         if (sprksp.spr_u2021__u2534_(this.spr_u201C_) && sprrxp.spr_uFE3B__u2534_(this.spr_u2018_)) {
            return false;
         }

         this.spr_u203C_ = arg0;
         this.notifyAll();
      }

      this.spr_u2031_.spr_u2020__u2534_(this.spr_u2022_);
      return true;
   }

   public static /* synthetic */ sprppp spr_u233A__u2535_(sprqop arg0) {
        return arg0.spr_u00A9_;
    }

   public static /* synthetic */ void spr_u2156__u2535_(sprqop arg0) throws IOException {
        arg0.spr_u250E__u2535_();
    }

   public static /* synthetic */ int spr_u2590__u2535_(sprqop arg0) {
        return arg0.spr_u2022_;
    }

   public static sprmrp spr_u232E__u2534_(sprqop owner) { return owner.spr_u203C_; }
   public static sprppp spr_u2476__u2534_(sprqop owner) { return owner.spr_u2019_; }
   public static void spr_u2046__u2534_(sprqop owner) throws java.io.InterruptedIOException { owner.spr_u2529__u2535_(); }

   private void spr_u2529__u2535_() throws java.io.InterruptedIOException {
      try { this.wait(); } catch (InterruptedException exception) { throw new java.io.InterruptedIOException(); }
   }

   private void spr_u250E__u2535_() throws IOException {
      if (sprrxp.spr_u2026__u2534_(this.spr_u2018_)) {
         throw new IOException(sprfiz.spr_u2156__u201C_("\u001d\u0011\u001c\u0000\u000f\\bN\u0006\u0002\\n\u001d\u0000\\n"));
      }
      if (sprrxp.spr_uFE3B__u2534_(this.spr_u2018_)) {
         throw new IOException(sprtci.spr_u2156__u201C_("I*H;[3\u001a8S0S-R;^"));
      }
      if (this.spr_u203C_ != null) {
         throw new IOException(new StringBuilder().insert(0, sprfiz.spr_u2156__u201C_("\u0016\u001a\u0017\u000b\u0004\u0003E\u0019\u0004\u001dE\u001c\u0000\u001d\u0000\u001a_N")).append(this.spr_u203C_).toString());
      }
   }

   public static void spr_u2535__u2535_(sprqop owner) throws IOException { owner.spr_u2528__u2534_(); }

   private void spr_u2528__u2534_() throws IOException {
      if (!spr_u2026_ && Thread.holdsLock(this)) throw new AssertionError();
      boolean shouldSignal;
      boolean active;
      synchronized (this) {
         shouldSignal = !sprksp.spr_u2021__u2534_(this.spr_u201C_)
            && sprksp.spr_u00A9__u2534_(this.spr_u201C_)
            && (sprrxp.spr_uFE3B__u2534_(this.spr_u2018_) || sprrxp.spr_u2026__u2534_(this.spr_u2018_));
         active = this.spr_u252E__u2509_();
      }
      if (shouldSignal) {
         this.spr_u2511__u2534_(sprmrp.spr_uFEFF__u2014_);
         return;
      }
      if (!active) this.spr_u2031_.spr_u2020__u2534_(this.spr_u2022_);
   }
}
