package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class sprceg extends sprodg implements sprlk {
   private final int spr_u201C_;
   private List<sprlyf> spr_u2018_;
   private List<spriyf> spr_u2020_;
   private final long spr_u2026_;
   private final boolean spr_u203C_;
   private sprldg spr_u201D_;
   private long spr_u2031_ ;

   @Override
   public byte[] spr_u2046__u2013_/* $VF was: spr⁆– */(sprvcg sprvcg) {
      try {
         return sprytf.spr_u2545__u224B_/* $VF was: spr╅≋ */(this.spr_u2535__uFE3C_/* $VF was: spr┵︼ */(), sprvcg).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sproah.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u000b=\u00070\u0000|\u00113E9\u000b?\n8\u0000|\u00165\u00022\u0004(\u0010.\u0000fE"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public synchronized sprldg spr_u2157_/* $VF was: spr⅗ */() {
      return new sprldg(this.spr_u201C_, this.spr_u2550__u224B_/* $VF was: spr═≋ */().spr_u2157_/* $VF was: spr⅗ */());
   }

   public int spr_u2535__uFE3C_/* $VF was: spr┵︼ */() {
      return this.spr_u201C_;
   }

   public void spr_u322B__u20E1__u2243_/* $VF was: spr㈫⃡≃ */() {
      List list;
      long[] along1 = new long[(list = this.spr_u257C__u00AC_/* $VF was: spr╼¬ */()).size()];
      boolean flag4 = true;
      long[] along = along1;
      long i = this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();

      int j;
      for (int k1 = j = list.size() - 1; k1 >= 0; k1 = j) {
         sprgzf sprgzf = ((spriyf)list.get(j)).spr_u25D1__u2243_/* $VF was: spr◑≃ */();
         int k = (1 << sprgzf.spr_u2507__u2046_/* $VF was: spr┇⁆ */()) - 1;
         along[j] = i & k;
         j--;
         i >>>= sprgzf.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
      }

      boolean flag2 = false;
      spriyf[] aspriyf1 = new spriyf[list.size()];
      flag4 = true;
      spriyf[] aspriyf = (com.spire.presentation.packages.spriyf[]) list.toArray(aspriyf1);
      List list1 = this.spr_u2018_;
      sprlyf[] asprlyf1 = new sprlyf[this.spr_u2018_.size()];
      flag4 = true;
      sprlyf[] asprlyf = (com.spire.presentation.packages.sprlyf[]) list1.toArray(asprlyf1);
      spriyf spriyfx = this.spr_u2550__u224B_/* $VF was: spr═≋ */();
      if (aspriyf[0].spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() - 1 != along[0]) {
         aspriyf[0] = spruzf.spr_u2533__u224B_/* $VF was: spr┳≋ */(
            spriyfx.spr_u25D1__u2243_/* $VF was: spr◑≃ */(),
            spriyfx.spr_u250F__u224B_/* $VF was: spr┏≋ */(),
            (int)along[0],
            spriyfx.spr_u2120__u2243_/* $VF was: spr℠≃ */(),
            spriyfx.spr_u215E__uFE34_/* $VF was: spr⅞︴ */()
         );
         flag2 = true;
      }

      int l;
      for (int j1 = l = 1; j1 < along.length; j1 = ++l) {
         spriyf spriyfx__local83_17;
         int i1 = (spriyfx__local83_17 = aspriyf[l - 1]).spr_u250F__u224B_/* $VF was: spr┏≋ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
         byte[] abyte3 = new byte[16];
         boolean flag3 = true;
         byte[] abyte = abyte3;
         byte[] abyte4 = new byte[i1];
         flag3 = true;
         byte[] abyte1 = abyte4;
         sprnuf sprnuf = new sprnuf(
            spriyfx__local83_17.spr_u2120__u2243_/* $VF was: spr℠≃ */(), spriyfx__local83_17.spr_u215E__uFE34_/* $VF was: spr⅞︴ */(), sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(spriyfx__local83_17.spr_u250F__u224B_/* $VF was: spr┏≋ */())
         );
         sprnuf.spr_u2247__u224B_/* $VF was: spr≇≋ */((int)along[l - 1]);
         sprnuf.spr_u2582__u224B_/* $VF was: spr▂≋ */(-2);
         sprnuf.spr_u2539__u224B_/* $VF was: spr┹≋ */(abyte1, true);
         byte[] abyte5 = new byte[i1];
         flag4 = true;
         byte[] abyte2 = abyte5;
         sprnuf.spr_u2539__u224B_/* $VF was: spr┹≋ */(abyte5, false);
         System.arraycopy(abyte2, 0, abyte, 0, abyte.length);
         boolean flag = l < along.length - 1 ? along[l] == aspriyf[l].spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() - 1 : along[l] == aspriyf[l].spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
         boolean flag1 = sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, aspriyf[l].spr_u2120__u2243_/* $VF was: spr℠≃ */())
            && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte1, aspriyf[l].spr_u215E__uFE34_/* $VF was: spr⅞︴ */());
         if (!flag1) {
            aspriyf[l] = spruzf.spr_u2533__u224B_/* $VF was: spr┳≋ */(
               ((spriyf)list.get(l)).spr_u25D1__u2243_/* $VF was: spr◑≃ */(), ((spriyf)list.get(l)).spr_u250F__u224B_/* $VF was: spr┏≋ */(), (int)along[l], abyte, abyte1
            );
            asprlyf[l - 1] = spruzf.spr_u257B__u2243_/* $VF was: spr╻≃ */(aspriyf[l - 1], aspriyf[l].spr_u2157_/* $VF was: spr⅗ */().spr_u21C7_/* $VF was: spr⇇ */());
            flag2 = true;
         } else if (!flag) {
            aspriyf[l] = spruzf.spr_u2533__u224B_/* $VF was: spr┳≋ */(
               ((spriyf)list.get(l)).spr_u25D1__u2243_/* $VF was: spr◑≃ */(), ((spriyf)list.get(l)).spr_u250F__u224B_/* $VF was: spr┏≋ */(), (int)along[l], abyte, abyte1
            );
            flag2 = true;
         }
      }

      if (flag2) {
         this.spr_u2500__u224B_/* $VF was: spr─≋ */(aspriyf, asprlyf);
      }
   }

   public spriyf spr_u2550__u224B_/* $VF was: spr═≋ */() {
      return this.spr_u2020_.get(0);
   }

   @Override
   public int hashCode() {
      int i = this.spr_u201C_;
      i = 31 * i + (this.spr_u203C_ ? 1 : 0);
      i = 31 * i + this.spr_u2020_.hashCode();
      i = 31 * i + this.spr_u2018_.hashCode();
      i = 31 * i + (int)(this.spr_u2026_ ^ this.spr_u2026_ >>> 32);
      return 31 * i + (int)(this.spr_u2031_ ^ this.spr_u2031_ >>> 32);
   }

   public void spr_u2500__u224B_/* $VF was: spr─≋ */(spriyf[] aspriyf, sprlyf[] asprlyf) {
      synchronized (this) {
         this.spr_u2020_ = Collections.unmodifiableList(Arrays.asList(aspriyf));
         this.spr_u2018_ = Collections.unmodifiableList(Arrays.asList(asprlyf));
      }
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      return spr_u2511__u224B_/* $VF was: spr┑≋ */(this);
   }

   public void spr_u2446__u224B_/* $VF was: spr⑆≋ */(int i) {
      sprxag sprxag = this.spr_u2020_.get(i - 1).spr_u2447__u224B_/* $VF was: spr⑇≋ */();
      int j = sprxag.spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      sprnuf sprnuf = sprxag.spr_u2581__u2243_/* $VF was: spr▁≃ */();
      sprnuf.spr_u2582__u224B_/* $VF was: spr▂≋ */(-2);
      byte[] abyte5 = new byte[j];
      boolean flag2 = true;
      byte[] abyte = abyte5;
      sprnuf.spr_u2539__u224B_/* $VF was: spr┹≋ */(abyte5, true);
      byte[] abyte4 = new byte[j];
      boolean flag1 = true;
      byte[] abyte1 = abyte4;
      sprnuf.spr_u2539__u224B_/* $VF was: spr┹≋ */(abyte4, false);
      byte[] abyte3 = new byte[16];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte1, 0, abyte2, 0, abyte2.length);
      ArrayList arraylist = new ArrayList<>(this.spr_u2020_);
      spriyf spriyf = this.spr_u2020_.get(i);
      arraylist.set(i, spruzf.spr_u2533__u224B_/* $VF was: spr┳≋ */(spriyf.spr_u25D1__u2243_/* $VF was: spr◑≃ */(), spriyf.spr_u250F__u224B_/* $VF was: spr┏≋ */(), 0, abyte2, abyte));
      ArrayList arraylist1 = new ArrayList<>(this.spr_u2018_);
      arraylist1.set(
         i - 1, spruzf.spr_u257B__u2243_/* $VF was: spr╻≃ */((spriyf)arraylist.get(i - 1), ((spriyf)arraylist.get(i)).spr_u2157_/* $VF was: spr⅗ */().spr_u21C7_/* $VF was: spr⇇ */())
      );
      this.spr_u2020_ = Collections.unmodifiableList(arraylist);
      this.spr_u2018_ = Collections.unmodifiableList(arraylist1);
   }

   

   public long spr_u2476__u224B_/* $VF was: spr⑶≋ */() {
      return this.spr_u2026_;
   }

   public synchronized void spr_u201D__u224B_/* $VF was: spr”≋ */() {
      this.spr_u2031_++;
   }

   public synchronized List<sprlyf> spr_u257E__u2042_/* $VF was: spr╾⁂ */() {
      return this.spr_u2018_;
   }

   @Override
   public long spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() {
      return this.spr_u2026_ - this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         sprceg sprceg = (sprceg)object;
         if (this.spr_u201C_ != sprceg.spr_u201C_) {
            return false;
         } else if (this.spr_u203C_ != sprceg.spr_u203C_) {
            return false;
         } else if (this.spr_u2026_ != sprceg.spr_u2026_) {
            return false;
         } else if (this.spr_u2031_ != sprceg.spr_u2031_) {
            return false;
         } else {
            return !this.spr_u2020_.equals(sprceg.spr_u2020_) ? false : this.spr_u2018_.equals(sprceg.spr_u2018_);
         }
      } else {
         return false;
      }
   }

   public sprceg spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(int i) {
      synchronized (this) {
         if (this.spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() < i) {
            throw new IllegalArgumentException(
               sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\f\u000f\u0018\u001b\u001c?\u0016\t\u0017\bY\u0019\u0001\u001f\u001c\u0019\u001d\u000fY\t\n\u001d\u001e\u0019\n\\\u000b\u0019\u0014\u001d\u0010\u0012\u0010\u0012\u001e\\\u0010\u0012Y\u001f\f\u000e\u000b\u0019\u0017\bY\u0010\u001c\u001d\u001f"
               )
            );
         }

         long j = this.spr_u2031_ + i;
         long k = this.spr_u2031_;
         this.spr_u2031_ += i;
         ArrayList arraylist = new ArrayList<>(this.spr_u257C__u00AC_/* $VF was: spr╼¬ */());
         ArrayList arraylist1 = new ArrayList<>(this.spr_u257E__u2042_/* $VF was: spr╾⁂ */());
         sprceg sprceg = spr_u2511__u224B_/* $VF was: spr┑≋ */(new sprceg(this.spr_u201C_, arraylist, arraylist1, k, j, true));
         this.spr_u322B__u20E1__u2243_/* $VF was: spr㈫⃡≃ */();
         return sprceg;
      }
   }

   public boolean spr_u222F__u224B_/* $VF was: spr∯≋ */() {
      return this.spr_u203C_;
   }

   @Override
   public synchronized byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      sprutf sprutf = com.spire.presentation.packages.sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(0)
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u201C_)
         .spr_u224B__u224B_/* $VF was: spr≋≋ */(this.spr_u2031_)
         .spr_u224B__u224B_/* $VF was: spr≋≋ */(this.spr_u2026_)
         .spr_u250E__u224B_/* $VF was: spr┎≋ */(this.spr_u203C_);
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2020_.iterator();

      while (iterator1.hasNext()) {
         spriyf spriyf = (spriyf)iterator.next();
         iterator1 = iterator;
         sprutf.spr_u251A__u224B_/* $VF was: spr┚≋ */(spriyf);
      }

      iterator1 = iterator = this.spr_u2018_.iterator();

      while (iterator1.hasNext()) {
         sprlyf sprlyf = (sprlyf)iterator.next();
         iterator1 = iterator;
         sprutf.spr_u251A__u224B_/* $VF was: spr┚≋ */(sprlyf);
      }

      return sprutf.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public static sprceg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) throws IOException {
      if (object instanceof sprceg) {
         return (sprceg)object;
      }

      if (!(object instanceof DataInputStream)) {
         if (object instanceof byte[]) {
            DataInputStream datainputstream = null;

            try {
               return spr_u2531__u201C_/* $VF was: spr┱“ */(datainputstream = new DataInputStream(new ByteArrayInputStream((byte[])object)));
            } finally {
               if (datainputstream != null) {
                  datainputstream.close();
               }
            }
         } else if (object instanceof InputStream) {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */((InputStream)object));
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001d\u0017\u0012\u0016\bY\f\u0018\u000e\n\u0019Y"))
                  .append(object)
                  .toString()
            );
         }
      } else {
         if (((DataInputStream)object).readInt() != 0) {
            throw new IllegalStateException(
               sproah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00102\u000e2\n+\u000b|\u00139\u0017/\f3\u000b|\u00033\u0017|\r/\u0016|\u0015.\f*\u0004(\u0000|\u000e9\u001c")
            );
         }

         int i = ((DataInputStream)object).readInt();
         long j = ((DataInputStream)object).readLong();
         long k = ((DataInputStream)object).readLong();
         boolean flag = ((DataInputStream)object).readBoolean();
         ArrayList arraylist = new ArrayList();
         ArrayList arraylist1 = new ArrayList();

         int l;
         for (int j1 = l = 0; j1 < i; j1 = l) {
            l++;
            arraylist.add(spriyf.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
         }

         for (int i1 = l = 0; i1 < i - 1; i1 = l) {
            l++;
            arraylist1.add(sprlyf.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
         }

         return new sprceg(i, arraylist, arraylist1, j, k, flag);
      }
   }

   public synchronized sprztf[] spr_u00A9__u224B_/* $VF was: spr©≋ */() {
      int i;
      sprztf[] asprztf1 = new sprztf[i = this.spr_u2020_.size()];
      boolean flag = true;
      sprztf[] asprztf = asprztf1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         spriyf spriyf = this.spr_u2020_.get(j);
         int l = j;
         sprztf sprztf = new sprztf(spriyf.spr_u25D1__u2243_/* $VF was: spr◑≃ */(), spriyf.spr_u250F__u224B_/* $VF was: spr┏≋ */());
         j++;
         asprztf[l] = sprztf;
      }

      return asprztf;
   }

   public synchronized long spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2031_;
   }

   public static sprceg spr_u257D__u224B_/* $VF was: spr╽≋ */(byte[] abyte, byte[] abyte1) throws IOException {
      sprceg sprceg = spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
      sprceg.spr_u201D_ = sprldg.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte1);
      return sprceg;
   }

   @Override
   public sprvcg spr_u06E9__u00AC_/* $VF was: spr۩¬ */() {
      int i = this.spr_u2535__uFE3C_/* $VF was: spr┵︼ */();
      spruag[] aspruag;
      spriyf spriyf;
      synchronized (this) {
         sprytf.spr_u25D0__u2243_/* $VF was: spr◐≃ */(this);
         List list = this.spr_u257C__u00AC_/* $VF was: spr╼¬ */();
         List list1 = this.spr_u257E__u2042_/* $VF was: spr╾⁂ */();
         spriyf = this.spr_u257C__u00AC_/* $VF was: spr╼¬ */().get(i - 1);
         int j = 0;
         spruag[] aspruag1 = new spruag[i - 1];
         boolean flag = true;
         aspruag = aspruag1;

         for (int k = j; k < i - 1; k = ++j) {
            aspruag[j] = new spruag((sprlyf)list1.get(j), ((spriyf)list.get(j + 1)).spr_u2157_/* $VF was: spr⅗ */());
         }

         this.spr_u201D__u224B_/* $VF was: spr”≋ */();
      }

      return spriyf.spr_u06E9__u00AC_/* $VF was: spr۩¬ */().spr_u2523__u224B_/* $VF was: spr┣≋ */(aspruag);
   }

   public synchronized List<spriyf> spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      return this.spr_u2020_;
   }


    private static  sprceg spr_u2511__u224B_(sprceg arg0) {
        try {
            return sprceg.spr_u2531__u201C_(arg0.spr_u2018_());
        }
        catch (Exception exception) {
            throw new RuntimeException(exception.getMessage(), exception);
        }
    }


   public sprceg(int arg0, java.util.List<com.spire.presentation.packages.spriyf> arg1, java.util.List<com.spire.presentation.packages.sprlyf> arg2, long arg3, long arg4) {
      super((boolean)(((1 & 1) != 0)));
      this.spr_u2031_ = 0L;
      this.spr_u201C_ = arg0;
      java.util.List recoveredValue0 = java.util.Collections.unmodifiableList((java.util.List)(arg1));
      this.spr_u2020_ = (java.util.List<com.spire.presentation.packages.spriyf>)(recoveredValue0);
      java.util.List recoveredValue1 = java.util.Collections.unmodifiableList((java.util.List)(arg2));
      this.spr_u2018_ = (java.util.List<com.spire.presentation.packages.sprlyf>)(recoveredValue1);
      this.spr_u2031_ = arg3;
      this.spr_u2026_ = arg4;
      this.spr_u203C_ = ((0 & 1) != 0);
      ((com.spire.presentation.packages.sprceg)(this)).spr_u322B__u20E1__u2243_();
      return;
   }

   private sprceg(int arg0, java.util.List<com.spire.presentation.packages.spriyf> arg1, java.util.List<com.spire.presentation.packages.sprlyf> arg2, long arg3, long arg4, boolean arg5) {
      super((boolean)(((1 & 1) != 0)));
      this.spr_u2031_ = 0L;
      this.spr_u201C_ = arg0;
      java.util.List recoveredValue0 = java.util.Collections.unmodifiableList((java.util.List)(arg1));
      this.spr_u2020_ = (java.util.List<com.spire.presentation.packages.spriyf>)(recoveredValue0);
      java.util.List recoveredValue1 = java.util.Collections.unmodifiableList((java.util.List)(arg2));
      this.spr_u2018_ = (java.util.List<com.spire.presentation.packages.sprlyf>)(recoveredValue1);
      this.spr_u2031_ = arg3;
      this.spr_u2026_ = arg4;
      this.spr_u203C_ = arg5;
      return;
   }
}
