package com.spire.presentation.packages;


import com.spire.presentation.packages.sprar;
import com.spire.presentation.packages.sprdbm;
import com.spire.presentation.packages.sprde;
import com.spire.presentation.packages.sprehm;
import com.spire.presentation.packages.sprfjm;
import com.spire.presentation.packages.sprhrm;
import com.spire.presentation.packages.sprhzg;
import com.spire.presentation.packages.sprifm;
import com.spire.presentation.packages.sprjah;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmhm;
import com.spire.presentation.packages.sprnhm;
import com.spire.presentation.packages.sprnvg;
import com.spire.presentation.packages.sprnzl;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpam;
import com.spire.presentation.packages.sprqks;
import com.spire.presentation.packages.sprrk;
import com.spire.presentation.packages.sprsph;
import com.spire.presentation.packages.sprtem;
import com.spire.presentation.packages.sprtg;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprwcm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxu;
import com.spire.presentation.packages.sprzcm;
import com.spire.presentation.packages.sprzkl;
import com.spire.presentation.packages.sprzyg;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class sprvbh implements sprtg {
   public sprifm spr_u21A0_;
   public sprmhm spr_u233B_;
   public List<sprde> spr_u224C_;
   public List<sprzyg> spr_u232D_;
   public List<sprzyg> spr_u222E_ = new ArrayList<>();
   private int spr_u232C_;
   public List<List<sprzyg>> spr_u2020_;
   private static final int[] spr_u2026_;
   private long spr_u203C_;
   public List<sprmhm> spr_u201D_;
   private byte[] spr_u2031_;

   public static sprvbh spr_u2046__u232C_/* $VF was: spr⁆⌬ */(sprvbh sprvbh, byte[] abyte, sprzyg sprzyg) {
      return spr_u254B__u232B_/* $VF was: spr╋⌫ */(sprvbh, new sprdbm(abyte), sprzyg);
   }

   public sprvbh(sprifm sprifm, sprmhm sprmhm, List<sprzyg> list, sprrk sprrk) throws sprtqg {
      this.spr_u224C_ = new ArrayList<>();
      this.spr_u201D_ = new ArrayList<>();
      this.spr_u2020_ = new ArrayList<>();
      this.spr_u232D_ = null;
      this.spr_u21A0_ = sprifm;
      this.spr_u233B_ = sprmhm;
      this.spr_u232D_ = list;
      this.spr_u232E__u232C_/* $VF was: spr⌮⌬ */(sprrk);
   }

   public Iterator<sprzyg> spr_u2556__u232B_/* $VF was: spr╖⌫ */(String s) {
      return this.spr_u2021__u232C_/* $VF was: spr‡⌬ */(new sprdbm(s));
   }

   public byte[] spr_u2326__u222C_/* $VF was: spr⌦∬ */() {
      byte[] abyte1 = new byte[this.spr_u2031_.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2031_, 0, abyte, 0, abyte.length);
      return abyte;
   }

   public Iterator<sprzyg> spr_u2578__u232C_/* $VF was: spr╸⌬ */() {
      return this.spr_u232D_ == null ? new ArrayList<>(this.spr_u222E_).iterator() : this.spr_u232D_.iterator();
   }

   /** @deprecated */
   public boolean spr_u2120__u232B_/* $VF was: spr℠⌫ */() {
      return this.spr_u25A8__u232C_/* $VF was: spr▨⌬ */();
   }

   public byte[] spr_uFE34__u232C_/* $VF was: spr︴⌬ */() {
      return this.spr_u233B_ == null ? null : sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u233B_.spr_uFE3C__u2500_/* $VF was: spr︼─ */());
   }

   public Date spr_u232D__u232C_/* $VF was: spr⌭⌬ */() {
      return this.spr_u21A0_.spr_u215E__u21A0_/* $VF was: spr⅞↠ */();
   }

   public byte[] spr_u2593__u203B_/* $VF was: spr▓※ */(boolean i) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      this.spr_u2103__u2046_/* $VF was: spr℃⁆ */(bytearrayoutputstream, (boolean)i);
      return bytearrayoutputstream.toByteArray();
   }

   public sprifm spr_u2504__u2326_/* $VF was: spr┄⌦ */() {
      return this.spr_u21A0_;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      this.spr_u2103__u2046_/* $VF was: spr℃⁆ */(bytearrayoutputstream, false);
      return bytearrayoutputstream.toByteArray();
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u21A0_.spr_u201D_/* $VF was: spr” */();
   }

   public boolean spr_u3004__u232C_/* $VF was: spr〄⌬ */() {
      int i;
      return (i = this.spr_u21A0_.spr_u250F_/* $VF was: spr┏ */()) == 1 || i == 2 || i == 16 || i == 20 || i == 21 || i == 18;
   }

   public static sprvbh spr_u233C__u232C_/* $VF was: spr⌼⌬ */(sprvbh sprvbh, byte[] abyte, sprzyg sprzyg) {
      return spr_u25A6__u232B_/* $VF was: spr▦⌫ */(sprvbh, new sprdbm(abyte), sprzyg);
   }

   public long spr_u252E__u232C_/* $VF was: spr┮⌬ */() {
      if (this.spr_u21A0_.spr_u201D_/* $VF was: spr” */() <= 3) {
         return this.spr_u21A0_.spr_u2581__u232C_/* $VF was: spr▁⌬ */() * 24L * 60L * 60L;
      }

      int i;
      if (this.spr_u25D0__u232C_/* $VF was: spr◐⌬ */()) {
         for (int i1 = i = 0; i1 != spr_u2026_.length; i1 = ++i) {
            long j;
            if ((j = this.spr_u257E__u232B_/* $VF was: spr╾⌫ */(true, spr_u2026_[i])) >= 0L) {
               return j;
            }
         }
      } else {
         long k;
         if ((k = this.spr_u257E__u232B_/* $VF was: spr╾⌫ */(false, 24)) >= 0L) {
            return k;
         }

         long l;
         if ((l = this.spr_u257E__u232B_/* $VF was: spr╾⌫ */(false, 31)) >= 0L) {
            return l;
         }
      }

      return 0L;
   }

   public sprvbh(sprvbh sprvbh) {
      super();
      int j = 0;
      this.spr_u222E_ = new ArrayList<>();
      this.spr_u224C_ = new ArrayList<>();
      this.spr_u201D_ = new ArrayList<>();
      this.spr_u2020_ = new ArrayList<>();
      this.spr_u232D_ = null;
      this.spr_u21A0_ = sprvbh.spr_u21A0_;
      this.spr_u222E_ = new ArrayList<>(sprvbh.spr_u222E_);
      this.spr_u224C_ = new ArrayList<>(sprvbh.spr_u224C_);
      this.spr_u201D_ = new ArrayList<>(sprvbh.spr_u201D_);
      this.spr_u2020_ = new ArrayList<>(sprvbh.spr_u2020_.size());

      for (int i = 0; j != sprvbh.spr_u2020_.size(); j = i) {
         List list = this.spr_u2020_;
         Object object = sprvbh.spr_u2020_.get(i);
         i++;
         list.add(new ArrayList((List)object));
      }

      if (sprvbh.spr_u232D_ != null) {
         this.spr_u232D_ = new ArrayList<>(sprvbh.spr_u232D_.size());
         this.spr_u232D_.addAll(sprvbh.spr_u232D_);
      }

      this.spr_u2031_ = sprvbh.spr_u2031_;
      this.spr_u203C_ = sprvbh.spr_u203C_;
      this.spr_u232C_ = sprvbh.spr_u232C_;
   }

   public int spr_u2242__u232C_/* $VF was: spr≂⌬ */() {
      return this.spr_u232C_;
   }

   public Iterator<sprzyg> spr_u25A6__u232C_/* $VF was: spr▦⌬ */(long i) {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.spr_u25A1__u232C_/* $VF was: spr□⌬ */();

      while (iterator.hasNext()) {
         sprzyg sprzyg;
         if ((sprzyg = (sprzyg)iterator.next()).spr_u2595__u2013_/* $VF was: spr▕– */() == i) {
            arraylist.add(sprzyg);
         }
      }

      return arraylist.iterator();
   }

   static {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 19;
      aint[1] = 18;
      aint[2] = 17;
      aint[3] = 16;
      aint[4] = 31;
      spr_u2026_ = aint;
   }

   public static sprvbh spr_u258A__u232B_/* $VF was: spr▊⌫ */(sprvbh sprvbh, String s, sprzyg sprzyg) {
      return spr_u254B__u232B_/* $VF was: spr╋⌫ */(sprvbh, new sprdbm(s), sprzyg);
   }

   public Iterator<byte[]> spr_u2580__u232C_/* $VF was: spr▀⌬ */() {
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j != this.spr_u224C_.size(); j = ++i) {
         if (this.spr_u224C_.get(i) instanceof sprdbm) {
            arraylist.add(((sprdbm)this.spr_u224C_.get(i)).spr_u2532__u2476_/* $VF was: spr┲⑶ */());
         }
      }

      return arraylist.iterator();
   }

   public Iterator<String> spr_u2580__u232B_/* $VF was: spr▀⌫ */() {
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j != this.spr_u224C_.size(); j = ++i) {
         if (this.spr_u224C_.get(i) instanceof sprdbm) {
            arraylist.add(((sprdbm)this.spr_u224C_.get(i)).spr_u2544__u00B6_/* $VF was: spr╄¶ */());
         }
      }

      return arraylist.iterator();
   }

   /** @deprecated */
   public int spr_u2581__u232C_/* $VF was: spr▁⌬ */() {
      if (this.spr_u21A0_.spr_u201D_/* $VF was: spr” */() > 3) {
         long i = this.spr_u252E__u232C_/* $VF was: spr┮⌬ */() % 86400L;
         int j = (int)(this.spr_u252E__u232C_/* $VF was: spr┮⌬ */() / 86400L);
         return i > 0L && j == 0 ? 1 : j;
      } else {
         return this.spr_u21A0_.spr_u2581__u232C_/* $VF was: spr▁⌬ */();
      }
   }

   public static sprvbh spr_u2504__u232C_/* $VF was: spr┄⌬ */(sprvbh sprvbh, sprzyg sprzyg) {
      if (sprvbh.spr_u25D0__u232C_/* $VF was: spr◐⌬ */()) {
         if (sprzyg.spr_u2447__u2013_/* $VF was: spr⑇– */() == 40) {
            throw new IllegalArgumentException(
               sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u000f\u0004\u001b\u0003\u001d\u0019\t\u001f\u0019M\b\u0014\f\b\\\u0004\u0012\u000e\u0013\u001f\u000e\b\u001f\u0019\\\u000b\u0013\u001f\\\u0000\u001d\u001e\b\b\u000eM\u0017\b\u0005M\u000e\b\n\u0002\u001f\f\b\u0004\u0013\u0003R"
               )
            );
         }
      } else if (sprzyg.spr_u2447__u2013_/* $VF was: spr⑇– */() == 32) {
         throw new IllegalArgumentException(
            sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007!\u0013&\u0015<\u0001:\u0011h\u00001\u0004-T!\u001a+\u001b:\u0006-\u0017<T.\u001b:T;\u0001*Y#\u00111T:\u0011>\u001b+\u0015<\u001d'\u001af"
            )
         );
      }

      sprvbh sprvbhx;
      List list = (sprvbhx = new sprvbh(sprvbh)).spr_u232D_ != null ? sprvbhx.spr_u232D_ : sprvbhx.spr_u222E_;
      list.add(sprzyg);
      return sprvbhx;
   }

   public static sprvbh spr_u322C__u20DD__u232C_/* $VF was: spr㈬⃝⌬ */(sprvbh sprvbh, String s) {
      return spr_u258C__u232B_/* $VF was: spr▌⌫ */(sprvbh, new sprdbm(s));
   }

   public sprvbh(sprvbh sprvbh, sprmhm sprmhm, List<sprzyg> list) {
      this.spr_u224C_ = new ArrayList<>();
      this.spr_u201D_ = new ArrayList<>();
      this.spr_u2020_ = new ArrayList<>();
      this.spr_u232D_ = null;
      this.spr_u21A0_ = sprvbh.spr_u21A0_;
      this.spr_u233B_ = sprmhm;
      this.spr_u232D_ = list;
      this.spr_u2031_ = sprvbh.spr_u2031_;
      this.spr_u203C_ = sprvbh.spr_u203C_;
      this.spr_u232C_ = sprvbh.spr_u232C_;
   }

   public static sprvbh spr_u215E__u232C_/* $VF was: spr⅞⌬ */(sprvbh sprvbh, String s, sprzyg sprzyg) {
      return spr_u25A6__u232B_/* $VF was: spr▦⌫ */(sprvbh, new sprdbm(s), sprzyg);
   }

   public void spr_u2103__u2046_/* $VF was: spr℃⁆ */(OutputStream outputstream, boolean i) throws IOException {
      sprjah sprjah = com.spire.presentation.packages.sprjah.spr_u252B__u232C_/* $VF was: spr┫⌬ */(outputstream);
      sprjah.spr_u2595__u232B_/* $VF was: spr▕⌫ */(this.spr_u21A0_);
      if (!i && this.spr_u233B_ != null) {
         sprjah.spr_u2595__u232B_/* $VF was: spr▕⌫ */(this.spr_u233B_);
      }

      int k;
      if (this.spr_u232D_ == null) {
         for (int k1 = k = 0; k1 != this.spr_u222E_.size(); k1 = k) {
            Object object = this.spr_u222E_.get(k);
            k++;
            ((sprzyg)object).spr_u251C__u2023_/* $VF was: spr├‣ */(sprjah);
         }

         for (int l = k = 0; l != this.spr_u224C_.size(); l = ++k) {
            boolean flag;
            if (this.spr_u224C_.get(k) instanceof sprdbm) {
               sprdbm sprdbm = (sprdbm)this.spr_u224C_.get(k);
               flag = (boolean)i;
               sprjah.spr_u2595__u232B_/* $VF was: spr▕⌫ */(sprdbm);
            } else {
               sprnvg sprnvg = (sprnvg)this.spr_u224C_.get(k);
               flag = (boolean)i;
               sprjah.spr_u2595__u232B_/* $VF was: spr▕⌫ */(new sprnzl(sprnvg.spr_u2121__u232B_/* $VF was: spr℡⌫ */()));
            }

            if (!flag && this.spr_u201D_.get(k) != null) {
               sprjah.spr_u2595__u232B_/* $VF was: spr▕⌫ */(this.spr_u201D_.get(k));
            }

            List list = this.spr_u2020_.get(k);

            int j;
            for (int i1 = j = 0; i1 != list.size(); i1 = j) {
               sprzyg sprzygx = (sprzyg)list.get(j);
               j++;
               sprzygx.spr_u2103__u2046_/* $VF was: spr℃⁆ */(sprjah, (boolean)i);
            }
         }
      } else {
         for (int j1 = k = 0; j1 != this.spr_u232D_.size(); j1 = k) {
            sprzyg sprzyg = this.spr_u232D_.get(k);
            k++;
            sprzyg.spr_u2103__u2046_/* $VF was: spr℃⁆ */(sprjah, (boolean)i);
         }
      }
   }

   public long spr_u2595__u2013_/* $VF was: spr▕– */() {
      return this.spr_u203C_;
   }

   public sprvbh(sprifm sprifm, sprrk sprrk) throws sprtqg {
      this.spr_u224C_ = new ArrayList<>();
      this.spr_u201D_ = new ArrayList<>();
      this.spr_u2020_ = new ArrayList<>();
      this.spr_u232D_ = null;
      this.spr_u21A0_ = sprifm;
      this.spr_u224C_ = new ArrayList<>();
      this.spr_u2020_ = new ArrayList<>();
      this.spr_u232E__u232C_/* $VF was: spr⌮⌬ */(sprrk);
   }

   public static sprvbh spr_u257F__u232C_/* $VF was: spr╿⌬ */(sprvbh sprvbh, sprzyg sprzyg) {
      sprvbh sprvbhx;
      List list = (sprvbhx = new sprvbh(sprvbh)).spr_u232D_ != null ? sprvbhx.spr_u232D_ : sprvbhx.spr_u222E_;
      boolean flag = list.remove(sprzyg);

      Iterator iterator;
      for (Iterator iterator1 = iterator = sprvbhx.spr_u2020_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         List list1 = (List)iterator.next();
         flag |= list1.remove(sprzyg);
      }

      return flag ? sprvbhx : null;
   }

   public boolean spr_u25D0__u232C_/* $VF was: spr◐⌬ */() {
      return !(this.spr_u21A0_ instanceof sprpam) && (!this.spr_u3004__u232C_/* $VF was: spr〄⌬ */() || this.spr_u21A0_.spr_u250F_/* $VF was: spr┏ */() == 1);
   }

   public sprvbh(sprifm sprifm, sprmhm sprmhm, List<sprzyg> list, List<sprde> list1, List<sprmhm> list2, List<List<sprzyg>> list3, sprrk sprrk) throws sprtqg {
      this.spr_u224C_ = new ArrayList<>();
      this.spr_u201D_ = new ArrayList<>();
      this.spr_u2020_ = new ArrayList<>();
      this.spr_u232D_ = null;
      this.spr_u21A0_ = sprifm;
      this.spr_u233B_ = sprmhm;
      this.spr_u222E_ = list;
      this.spr_u224C_ = list1;
      this.spr_u201D_ = list2;
      this.spr_u2020_ = list3;
      this.spr_u232E__u232C_/* $VF was: spr⌮⌬ */(sprrk);
   }

   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u21A0_.spr_u250F_/* $VF was: spr┏ */();
   }

   public boolean spr_u25A8__u232C_/* $VF was: spr▨⌬ */() {
      int i = 0;
      boolean flag = false;
      if (this.spr_u25D0__u232C_/* $VF was: spr◐⌬ */()) {
         label31:
         while (true) {
            for (boolean j = flag; !j && i < this.spr_u222E_.size(); j = flag = true) {
               int jValue = this.spr_u222E_.get(i).spr_u2447__u2013_/* $VF was: spr⑇– */();
               i++;
               if (jValue != 32) {
                  continue label31;
               }
            }

            return flag;
         }
      } else {
         label39:
         while (true) {
            for (boolean k = flag; !k && i < this.spr_u232D_.size(); k = flag = true) {
               int kValue = this.spr_u232D_.get(i).spr_u2447__u2013_/* $VF was: spr⑇– */();
               i++;
               if (kValue != 40) {
                  continue label39;
               }
            }

            return flag;
         }
      }
   }

   public static sprvbh spr_u2153__u232C_/* $VF was: spr⅓⌬ */(sprvbh sprvbh, sprnvg sprnvg) {
      return spr_u258C__u232B_/* $VF was: spr▌⌫ */(sprvbh, sprnvg);
   }

   public static sprvbh spr_u2109__u232C_/* $VF was: spr℉⌬ */(sprvbh sprvbh, sprnvg sprnvg, sprzyg sprzyg) {
      return spr_u254B__u232B_/* $VF was: spr╋⌫ */(sprvbh, sprnvg, sprzyg);
   }

   public Iterator<sprnvg> spr_u250F__u232C_/* $VF was: spr┏⌬ */() {
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j != this.spr_u224C_.size(); j = ++i) {
         if (this.spr_u224C_.get(i) instanceof sprnvg) {
            arraylist.add((sprnvg)this.spr_u224C_.get(i));
         }
      }

      return arraylist.iterator();
   }

   public Iterator<sprzyg> spr_u25A1__u232C_/* $VF was: spr□⌬ */() {
      if (this.spr_u232D_ != null) {
         return this.spr_u232D_.iterator();
      }

      ArrayList arraylist = new ArrayList<>(this.spr_u222E_);

      int i;
      for (int j = i = 0; j != this.spr_u2020_.size(); j = i) {
         arraylist.addAll(this.spr_u2020_.get(i++));
      }

      return arraylist.iterator();
   }

   public sprvbh(sprvbh sprvbh, sprmhm sprmhm, List<sprzyg> list, List<sprde> list1, List<sprmhm> list2, List<List<sprzyg>> list3) throws sprtqg {
      this.spr_u224C_ = new ArrayList<>();
      this.spr_u201D_ = new ArrayList<>();
      this.spr_u2020_ = new ArrayList<>();
      this.spr_u232D_ = null;
      this.spr_u21A0_ = sprvbh.spr_u21A0_;
      this.spr_u2031_ = sprvbh.spr_u2031_;
      this.spr_u232C_ = sprvbh.spr_u232C_;
      this.spr_u203C_ = sprvbh.spr_u203C_;
      this.spr_u233B_ = sprmhm;
      this.spr_u222E_ = list;
      this.spr_u224C_ = list1;
      this.spr_u201D_ = list2;
      this.spr_u2020_ = list3;
   }

   public static sprvbh spr_u2588__u232C_/* $VF was: spr█⌬ */(sprvbh sprvbh, sprnvg sprnvg, sprzyg sprzyg) {
      return spr_u25A6__u232B_/* $VF was: spr▦⌫ */(sprvbh, sprnvg, sprzyg);
   }

   public static sprvbh spr_u2542__u232C_/* $VF was: spr╂⌬ */(sprvbh sprvbh, byte[] abyte) {
      return spr_u258C__u232B_/* $VF was: spr▌⌫ */(sprvbh, new sprdbm(abyte));
   }

   public static sprvbh spr_u2553__u232B_/* $VF was: spr╓⌫ */(sprvbh sprvbh, sprvbh sprvbh2, boolean i, boolean j) throws sprtqg {
      if (sprvbh.spr_u2595__u2013_/* $VF was: spr▕– */() != sprvbh.spr_u2595__u2013_/* $VF was: spr▕– */()) {
         throw new IllegalArgumentException(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u0019\u0014Q$8M\u0011\u0004\u000f\u0000\u001d\u0019\u001f\u0005R"));
      }

      sprmhm sprmhmxx = sprvbh.spr_u233B_;
      ArrayList arraylist = new ArrayList<>(sprvbh.spr_u222E_);
      ArrayList arraylist1 = new ArrayList<>(sprvbh.spr_u224C_);
      ArrayList arraylist2 = new ArrayList<>(sprvbh.spr_u201D_);
      ArrayList arraylist3 = new ArrayList<>(sprvbh.spr_u2020_);
      ArrayList arraylist4 = sprvbh.spr_u232D_ == null ? null : new ArrayList<>(sprvbh.spr_u232D_);
      if (i && sprvbh.spr_u233B_ != null) {
         sprmhmxx = sprvbh.spr_u233B_;
      }

      Iterator iterator;
      for (Iterator iterator1 = iterator = sprvbh.spr_u222E_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprzyg sprzygxx = (sprzyg)iterator.next();
         boolean flag = false;
         int k;
         int i2 = k = 0;

         while (true) {
            if (i2 >= arraylist.size()) {
               /* same verifier local as flag */
               break;
            }

            sprzyg sprzygx;
            if (sprzyg.spr_u252C__u232C_/* $VF was: spr┬⌬ */(sprzygx = (sprzyg)arraylist.get(k), sprzygxx)) {
               flag = true;
               sprzygx = sprzyg.spr_u253F__u232C_/* $VF was: spr┿⌬ */(sprzygx, sprzygxx);
               /* same verifier local as flag */
               arraylist.set(k, sprzygx);
               break;
            }

            i2 = ++k;
         }

         if (flag) {
            break;
         }

         arraylist.add(sprzygxx);
      }

int j1; // recovered missing int local from for initializer
      for (int j2 = j1 = 0; j2 < sprvbh.spr_u224C_.size(); j2 = ++j1) {
         sprde sprde = sprvbh.spr_u224C_.get(j1);
         ArrayList arraylist5 = new ArrayList<>(sprvbh.spr_u2020_.get(j1));
         sprmhm sprmhmx = sprvbh.spr_u201D_.get(j1);
         int l1 = -1;
         int l;
         j2 = l = 0;

         while (true) {
            if (j2 >= arraylist1.size()) {
               j2 = l1;
               break;
            }

            if (((sprde)arraylist1.get(l)).equals(sprde)) {
               j2 = l1 = l;
               break;
            }

            j2 = ++l;
         }

         if (j2 == -1) {
            arraylist1.add(sprde);
            arraylist3.add(arraylist5);
            arraylist2.add(i ? sprmhmx : null);
         } else {
            sprmhm sprmhmxx__local536_20;
            if (i
               && sprmhmx != null
               && (
                  (sprmhmxx__local536_20 = (sprmhm)arraylist2.get(l1)) == null
                     || sproze.spr_u2520__u201D_/* $VF was: spr┠” */(sprmhmx.spr_uFE3C__u2500_/* $VF was: spr︼─ */(), sprmhmxx__local536_20.spr_uFE3C__u2500_/* $VF was: spr︼─ */())
               )) {
               arraylist2.set(l1, sprmhmx);
            }

            List list = (List)arraylist3.get(l1);

            for (Object __recoveredObject577 : arraylist5) { sprzyg sprzyg = (sprzyg)__recoveredObject577;
               boolean flag1 = false;
      boolean flag4;
               int i1;
               j2 = i1 = 0;

               while (true) {
                  if (j2 >= list.size()) {
                     flag4 = flag1;
                     break;
                  }

                  sprzyg sprzygx = (sprzyg)list.get(i1);
                  if (sprzyg.spr_u252C__u232C_/* $VF was: spr┬⌬ */(sprzyg, sprzygx)) {
                     flag1 = true;
                     sprzygx = sprzyg.spr_u253F__u232C_/* $VF was: spr┿⌬ */(sprzygx, sprzyg);
                     flag4 = flag1;
                     list.set(i1, sprzygx);
                     break;
                  }

                  j2 = ++i1;
               }

               if (!flag4) {
                  list.add(sprzyg);
               }
            }
         }
      }

      if (sprvbh.spr_u232D_ != null) {
         if (arraylist4 == null && j) {
            arraylist4 = new ArrayList<>(sprvbh.spr_u232D_);
         } else {
            for (sprzyg sprzygxxx : sprvbh.spr_u232D_) {
               boolean flag2 = false;
               int k1 = 0;

               boolean flag5;
               label95: {
                  for (ArrayList arraylist6 = arraylist4; arraylist6 != null && k1 < arraylist4.size(); arraylist6 = arraylist4) {
                     sprzyg sprzygx;
                     if (sprzyg.spr_u252C__u232C_/* $VF was: spr┬⌬ */(sprzygx = (sprzyg)arraylist4.get(k1), sprzygxxx)) {
                        flag2 = true;
                        sprzygx = sprzyg.spr_u253F__u232C_/* $VF was: spr┿⌬ */(sprzygx, sprzygxxx);
                        flag5 = flag2;
                        arraylist4.set(k1, sprzygx);
                        break label95;
                     }

                     k1++;
                  }

                  flag5 = flag2;
               }

               if (!flag5 && arraylist4 != null) {
                  arraylist4.add(sprzygxxx);
               }
            }
         }
      }

      sprvbh sprvbhx = new sprvbh(sprvbh, sprmhmxx, arraylist, arraylist1, arraylist2, arraylist3);
      sprvbhx.spr_u232D_ = arraylist4;
      return sprvbhx;
   }

   public Iterator<sprzyg> spr_u2545__u232B_/* $VF was: spr╅⌫ */(int i) {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.spr_u25A1__u232C_/* $VF was: spr□⌬ */();

      while (iterator.hasNext()) {
         sprzyg sprzyg;
         if ((sprzyg = (sprzyg)iterator.next()).spr_u2447__u2013_/* $VF was: spr⑇– */() == i) {
            arraylist.add(sprzyg);
         }
      }

      return arraylist.iterator();
   }

   public Iterator<sprzyg> spr_u2026__u232C_/* $VF was: spr…⌬ */(byte[] abyte) {
      return this.spr_u2021__u232C_/* $VF was: spr‡⌬ */(new sprdbm(abyte));
   }

   public Iterator<sprzyg> spr_u2545__u232C_/* $VF was: spr╅⌬ */(sprnvg sprnvg) {
      ArrayList arraylist = new ArrayList();
      boolean flag = false;

      int i;
      for (int j = i = 0; j != this.spr_u224C_.size(); j = ++i) {
         if (sprnvg.equals(this.spr_u224C_.get(i))) {
            flag = true;
            arraylist.addAll(this.spr_u2020_.get(i));
         }
      }

      return flag ? arraylist.iterator() : null;
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      this.spr_u2103__u2046_/* $VF was: spr℃⁆ */(outputstream, false);
   }

   private static com.spire.presentation.packages.sprvbh spr_u254B__u232B_(com.spire.presentation.packages.sprvbh arg0, com.spire.presentation.packages.sprde arg1, com.spire.presentation.packages.sprzyg arg2) {
      com.spire.presentation.packages.sprvbh recoveredValue1 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprvbh)(arg0));
      com.spire.presentation.packages.sprvbh recoveredValue2 = recoveredValue1;
      java.lang.Object recoveredValue3 = null;
      int recoveredValue4 = 0;
      java.util.List recoveredValue5 = (java.util.List)((java.util.List)(recoveredValue3));
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         java.util.List recoveredValue9 = ((com.spire.presentation.packages.sprvbh)(recoveredValue2)).spr_u224C_;
         int recoveredValue10 = ((java.util.List)(recoveredValue9)).size();
         if (recoveredValue7 == recoveredValue10) {
            if (recoveredValue5 == null) {
               java.util.ArrayList recoveredValue12 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue13 = recoveredValue12;
               boolean recoveredValue14 = ((java.util.List)(recoveredValue12)).add((java.lang.Object)(arg2));
               java.util.List recoveredValue15 = ((com.spire.presentation.packages.sprvbh)(recoveredValue2)).spr_u224C_;
               boolean recoveredValue16 = ((java.util.List)(recoveredValue15)).add((java.lang.Object)(arg1));
               java.util.List recoveredValue17 = ((com.spire.presentation.packages.sprvbh)(recoveredValue2)).spr_u201D_;
               boolean recoveredValue18 = ((java.util.List)(recoveredValue17)).add((java.lang.Object)(null));
               java.util.List recoveredValue19 = ((com.spire.presentation.packages.sprvbh)(recoveredValue2)).spr_u2020_;
               boolean recoveredValue20 = ((java.util.List)(recoveredValue19)).add((java.lang.Object)(recoveredValue13));
               return (com.spire.presentation.packages.sprvbh)(recoveredValue2);
            } else {
               boolean recoveredValue21 = ((java.util.List)(recoveredValue5)).add((java.lang.Object)(arg2));
               return (com.spire.presentation.packages.sprvbh)(recoveredValue2);
            }
         } else {
            java.util.List recoveredValue22 = ((com.spire.presentation.packages.sprvbh)(recoveredValue2)).spr_u224C_;
            java.lang.Object recoveredValue23 = ((java.util.List)(recoveredValue22)).get((int)(recoveredValue6));
            boolean recoveredValue24 = ((java.lang.Object)(arg1)).equals((java.lang.Object)(recoveredValue23));
            if ((recoveredValue24 ? 1 : 0) == 0) {
               int recoveredValue25 = recoveredValue6 + (1);
               java.util.List recoveredValue26 = (java.util.List)(recoveredValue5);
               int recoveredValue27 = (int)(recoveredValue25);
               int recoveredValue28 = (int)(recoveredValue25);
               recoveredValue5 = recoveredValue26;
               recoveredValue6 = recoveredValue27;
               recoveredValue7 = recoveredValue28;
               continue looprecoveredValue8;
            } else {
               java.util.List recoveredValue29 = ((com.spire.presentation.packages.sprvbh)(recoveredValue2)).spr_u2020_;
               java.lang.Object recoveredValue30 = ((java.util.List)(recoveredValue29)).get((int)(recoveredValue6));
               java.util.List recoveredValue31 = (java.util.List)((java.lang.Object)(recoveredValue30));
               java.util.List recoveredValue32 = recoveredValue31;
               int recoveredValue33 = recoveredValue6 + (1);
               java.util.List recoveredValue34 = (java.util.List)(recoveredValue32);
               int recoveredValue35 = (int)(recoveredValue33);
               int recoveredValue36 = (int)(recoveredValue33);
               recoveredValue5 = recoveredValue34;
               recoveredValue6 = recoveredValue35;
               recoveredValue7 = recoveredValue36;
               continue looprecoveredValue8;
            }
         }
      }
   }

   private static sprvbh spr_u25A6__u232B_(sprvbh arg0, sprde arg1, sprzyg arg2) {
      sprvbh var3 = new sprvbh(arg0);
      boolean var4 = false;

      int var5;
      for(int var10000 = var5 = 0; var10000 < var3.spr_u224C_.size(); var10000 = var5) {
         if (arg1.equals(var3.spr_u224C_.get(var5))) {
            var4 |= ((List)var3.spr_u2020_.get(var5)).remove(arg2);
         }

         ++var5;
      }

      if (var4) {
         return var3;
      } else {
         return null;
      }
   }

   private static sprvbh spr_u258C__u232B_(sprvbh arg0, sprde arg1) {
      sprvbh var2 = new sprvbh(arg0);
      boolean var3 = false;

      int var4;
      for(int var10000 = var4 = var2.spr_u224C_.size() - 1; var10000 >= 0; var10000 = var4) {
         if (arg1.equals(var2.spr_u224C_.get(var4))) {
            var3 = true;
            var2.spr_u224C_.remove(var4);
            var2.spr_u201D_.remove(var4);
            var2.spr_u2020_.remove(var4);
         }

         --var4;
      }

      if (var3) {
         return var2;
      } else {
         return null;
      }
   }

   private void spr_u232E__u232C_(sprrk arg0) throws sprtqg {
      sprar var2 = this.spr_u21A0_.spr_u2447_();
      this.spr_u2031_ = arg0.spr_u257E__u2013_(this.spr_u21A0_);
      sprvbh var10000;
      if (this.spr_u21A0_.spr_u201D_() <= 3) {
         sprwcm var3;
         sprwcm var10001 = var3 = (sprwcm)var2;
         var10000 = this;
         this.spr_u203C_ = var3.spr_u2542__uFE3B_().longValue();
         this.spr_u232C_ = var10001.spr_u2542__uFE3B_().bitLength();
      } else if (this.spr_u21A0_.spr_u201D_() == 4) {
         this.spr_u203C_ = (long)(this.spr_u2031_[this.spr_u2031_.length - 8] & 255) << 56 | (long)(this.spr_u2031_[this.spr_u2031_.length - 7] & 255) << 48 | (long)(this.spr_u2031_[this.spr_u2031_.length - 6] & 255) << 40 | (long)(this.spr_u2031_[this.spr_u2031_.length - 5] & 255) << 32 | (long)(this.spr_u2031_[this.spr_u2031_.length - 4] & 255) << 24 | (long)(this.spr_u2031_[this.spr_u2031_.length - 3] & 255) << 16 | (long)(this.spr_u2031_[this.spr_u2031_.length - 2] & 255) << 8 | (long)(this.spr_u2031_[this.spr_u2031_.length - 1] & 255);
         var10000 = this;
      } else {
         if (this.spr_u21A0_.spr_u201D_() == 6) {
            this.spr_u203C_ = (long)(this.spr_u2031_[0] & 255) << 56 | (long)(this.spr_u2031_[1] & 255) << 48 | (long)(this.spr_u2031_[2] & 255) << 40 | (long)(this.spr_u2031_[3] & 255) << 32 | (long)(this.spr_u2031_[4] & 255) << 24 | (long)(this.spr_u2031_[5] & 255) << 16 | (long)(this.spr_u2031_[6] & 255) << 8 | (long)(this.spr_u2031_[7] & 255);
         }

         var10000 = this;
      }

      if (var10000.spr_u21A0_.spr_u201D_() >= 4) {
         if (var2 instanceof sprwcm) {
            this.spr_u232C_ = ((sprwcm)var2).spr_u2542__uFE3B_().bitLength();
            return;
         }

         if (var2 instanceof sprfjm) {
            this.spr_u232C_ = ((sprfjm)var2).spr_u2523__u2046_().bitLength();
            return;
         }

         if (var2 instanceof sprehm) {
            this.spr_u232C_ = ((sprehm)var2).spr_u2523__u2046_().bitLength();
            return;
         }

         if (var2 instanceof sprtem) {
            sprlem var5;
            if ((var5 = ((sprtem)var2).spr_u3027__u2476_()).spr_u2327__u222E_(sprxu.spr_uFE3C_) || var5.spr_u2327__u222E_(sprhrm.spr_u203C_)) {
               this.spr_u232C_ = 256;
               return;
            }

            sprzkl var4;
            if ((var4 = sprnhm.spr_u2539__u244A_(var5)) != null) {
               this.spr_u232C_ = var4.spr_u00AC__u203C_().spr_u2588_();
               return;
            }

            this.spr_u232C_ = -1;
         }
      }

   }

   private long spr_u257E__u232B_(boolean arg0, int arg1) {
      Iterator var3 = this.spr_u2545__u232B_(arg1);
      long var4 = -1L;
      long var6 = -1L;

      label42:
      while(true) {
         Iterator var10000 = var3;

         while(var10000.hasNext()) {
            sprzyg var8 = (sprzyg)var3.next();
            if (arg0 && var8.spr_u2595__u2013_() != this.spr_u2595__u2013_()) {
               continue label42;
            }

            sprhzg var9;
            if ((var9 = var8.spr_u2339__u232C_()) == null) {
               var10000 = var3;
            } else {
               if (var9.spr_u2444__u232C_(9)) {
                  long var10 = var9.spr_u2157__u232B_();
                  if (var8.spr_u2595__u2013_() == this.spr_u2595__u2013_()) {
                     if (var8.spr_u232D__u232C_().getTime() > var6) {
                        var6 = var8.spr_u232D__u232C_().getTime();
                        var4 = var10;
                     }
                  } else if (var10 == 0L || var10 > var4) {
                     var4 = var10;
                  }
                  continue label42;
               }

               var10000 = var3;
            }
         }

         return var4;
      }
   }

   private /* synthetic */ Iterator<sprzyg> spr_u2021__u232C_(sprdbm arg0) {
        int n;
        ArrayList<sprzyg> arrayList = new ArrayList<sprzyg>();
        boolean bl = false;
        int n2 = n = 0;
        while (n2 != this.spr_u224C_.size()) {
            if (arg0.equals((Object)this.spr_u224C_.get(n))) {
                bl = true;
                arrayList.addAll(this.spr_u2020_.get(n));
            }
            n2 = ++n;
        }
        if (bl) {
            return arrayList.iterator();
        }
        return null;
    }
}
