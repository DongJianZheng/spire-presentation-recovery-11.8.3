package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbxf;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprgzf;
import com.spire.presentation.packages.sprieg;
import com.spire.presentation.packages.sprjig;
import com.spire.presentation.packages.sprkqe;
import com.spire.presentation.packages.sprlk;
import com.spire.presentation.packages.sprngk;
import com.spire.presentation.packages.sprodg;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpag;
import com.spire.presentation.packages.sprqxf;
import com.spire.presentation.packages.sprrbfa;
import com.spire.presentation.packages.sprsuf;
import com.spire.presentation.packages.sprtzf;
import com.spire.presentation.packages.sprutf;
import com.spire.presentation.packages.spruzf;
import com.spire.presentation.packages.sprvcg;
import com.spire.presentation.packages.sprxag;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.WeakHashMap;

public class spriyf extends sprodg implements sprlk {
   private final int spr_u2022_;
   private final byte[] spr_u00AE_;
   private static sprtzf spr_u00A9_ = new sprtzf(1);
   private final sprsuf spr_u2019_;
   private final Map<sprtzf, byte[]> spr_u00B6_;
   private static sprtzf[] spr_u201C_;
   private int spr_u2018_;
   private final sprgzf spr_u2020_;
   private final sprgf spr_u2026_;
   private sprbxf spr_u203C_;
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   public byte[] spr_u2120__u2243_/* $VF was: spr℠≃ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public synchronized int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2018_;
   }

   public byte[] spr_u215E__u224B_/* $VF was: spr⅞≋ */(int i) {
      return i < this.spr_u2022_ ? this.spr_u2509__u224B_/* $VF was: spr┉≋ */(i < spr_u201C_.length ? spr_u201C_[i] : new sprtzf(i)) : this.spr_u3020__u2243_/* $VF was: spr〠≃ */(i);
   }

   public sprxag spr_u2595__u224B_/* $VF was: spr▕≋ */() {
      synchronized (this) {
         if (this.spr_u2018_ >= this.spr_u201D_) {
            throw new sprjig(
               sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eV\u0002\u0002\u0001P\u0018T\u0010V\u0014\u0002\u001aG\b\u0002\u0014Z\u0019C\u0004Q\u0005G\u0015")
            );
         }

         sprxag sprxag = new sprxag(this.spr_u2019_, this.spr_u2031_, this.spr_u2018_, this.spr_u00AE_);
         this.spr_u201D__u224B_/* $VF was: spr”≋ */();
         return sprxag;
      }
   }

   public sprbxf spr_u2157_/* $VF was: spr⅗ */() {
      synchronized (this) {
         if (this.spr_u203C_ == null) {
            this.spr_u203C_ = new sprbxf(this.spr_u2020_, this.spr_u2019_, this.spr_u2509__u224B_/* $VF was: spr┉≋ */(spr_u00A9_), this.spr_u2031_);
         }

         return this.spr_u203C_;
      }
   }

   public sprgzf spr_u25D1__u2243_/* $VF was: spr◑≃ */() {
      return this.spr_u2020_;
   }

   public synchronized void spr_u201D__u224B_/* $VF was: spr”≋ */() {
      this.spr_u2018_++;
   }

   public static spriyf spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) throws IOException {
      if (object instanceof spriyf) {
         return (spriyf)object;
      }

      if (object instanceof DataInputStream) {
         DataInputStream datainputstream1;
         if ((datainputstream1 = (DataInputStream)object).readInt() != 0) {
            throw new IllegalStateException(
               sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "P\nE\u0017V\u0006P\u0016\u0015\u0004P\u0000F\u001bZ\u001c\u0015B\u0015\u001eX\u0001\u0015\u0002G\u001bC\u0013A\u0017\u0015\u0019P\u000b"
               )
            );
         }

         sprgzf sprgzf = com.spire.presentation.packages.sprgzf.spr_u2578__u2243_/* $VF was: spr╸≃ */(datainputstream1.readInt());
         sprsuf sprsuf = com.spire.presentation.packages.sprsuf.spr_u2578__u2243_/* $VF was: spr╸≃ */(datainputstream1.readInt());
         byte[] abyte3 = new byte[16];
         boolean flag1 = true;
         byte[] abyte = abyte3;
         datainputstream1.readFully(abyte3);
         int i = datainputstream1.readInt();
         int j = datainputstream1.readInt();
         int k;
         if ((k = datainputstream1.readInt()) < 0) {
            throw new IllegalStateException(
               sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0014A\u0003G\u0005\u0002\u001dG\u001fE\u0005JQN\u0014Q\u0002\u0002\u0005J\u0010LQX\u0014P\u001e")
            );
         }

         if (k > datainputstream1.available()) {
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001P\u0011G\u0017ARY\u0017[\u0015A\u001a\u0015\u0017M\u0011P\u0017Q\u0017QR"))
                  .append(datainputstream1.available())
                  .toString()
            );
         }

         byte[] abyte2 = new byte[k];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         datainputstream1.readFully(abyte1);
         return new spriyf(sprgzf, sprsuf, i, abyte, j, abyte1);
      } else if (object instanceof byte[]) {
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
            new StringBuilder().insert(0, sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012C\u001fL\u001eVQR\u0010P\u0002GQ")).append(object).toString()
         );
      }
   }

   @Override
   public long spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() {
      return this.spr_u201D_ - this.spr_u2018_;
   }

   public sprsuf spr_u250F__u224B_/* $VF was: spr┏≋ */() {
      return this.spr_u2019_;
   }

   @Override
   public sprvcg spr_u06E9__u00AC_/* $VF was: spr۩¬ */() {
      int i = this.spr_u25D1__u2243_/* $VF was: spr◑≃ */().spr_u2507__u2046_/* $VF was: spr┇⁆ */();
      int j = this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      sprxag sprxag = this.spr_u2595__u224B_/* $VF was: spr▕≋ */();
      int k = 0;
      int l = (1 << i) + j;
      byte[][] abyte2 = new byte[i][];
      boolean flag = true;
      byte[][] abyte = abyte2;

      for (int j1 = k; j1 < i; j1 = k) {
         int i1 = l / (1 << k) ^ 1;
         int k1 = k;
         byte[] abyte1 = this.spr_u215E__u224B_/* $VF was: spr⅞≋ */(i1);
         k++;
         abyte[k1] = abyte1;
      }

      return sprxag.spr_u233A__u224B_/* $VF was: spr⌺≋ */(this.spr_u25D1__u2243_/* $VF was: spr◑≃ */(), abyte);
   }

   public spriyf spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(int i) {
      synchronized (this) {
         if (this.spr_u2018_ + i >= this.spr_u201D_) {
            throw new IllegalArgumentException(
               sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0007F\u0013R\u0017v\u001d@\u001cARP\nV\u0017P\u0016FR@\u0001T\u0015P\u0001\u0015\u0000P\u001fT\u001b[\u001b[\u0015"
               )
            );
         }

         spriyf spriyf = new spriyf(this, this.spr_u2018_, this.spr_u2018_ + i);
         this.spr_u2018_ += i;
         return spriyf;
      }
   }

   public sprxag spr_u2447__u224B_/* $VF was: spr⑇≋ */() {
      synchronized (this) {
         if (this.spr_u2018_ >= this.spr_u201D_) {
            throw new sprjig(sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0005QQR\u0003K\u0007C\u0005GQI\u0014[\u0002\u0002\u0014Z\u0001K\u0003G\u0015"));
         } else {
            return new sprxag(this.spr_u2019_, this.spr_u2031_, this.spr_u2018_, this.spr_u00AE_);
         }
      }
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         spriyf spriyf = (spriyf)object;
         if (this.spr_u2018_ != spriyf.spr_u2018_) {
            return false;
         }

         if (this.spr_u201D_ != spriyf.spr_u201D_) {
            return false;
         }

         if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, spriyf.spr_u2031_)) {
            return false;
         }

         if (this.spr_u2020_ != null ? this.spr_u2020_.equals(spriyf.spr_u2020_) : spriyf.spr_u2020_ == null) {
            if (this.spr_u2019_ != null ? this.spr_u2019_.equals(spriyf.spr_u2019_) : spriyf.spr_u2019_ == null) {
               if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u00AE_, spriyf.spr_u00AE_)) {
                  return false;
               } else {
                  return this.spr_u203C_ != null && spriyf.spr_u203C_ != null ? this.spr_u203C_.equals(spriyf.spr_u203C_) : true;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   

   public static spriyf spr_u257D__u224B_/* $VF was: spr╽≋ */(byte[] abyte, byte[] abyte1) throws IOException {
      spriyf spriyf = spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
      spriyf.spr_u203C_ = sprbxf.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte1);
      return spriyf;
   }

   static {
      sprtzf[] asprtzf = new sprtzf[129];
      boolean flag = true;
      spr_u201C_ = asprtzf;
      spr_u201C_[1] = spr_u00A9_;

      int i;
      for (int j = i = 2; j < spr_u201C_.length; j = i) {
         asprtzf = spr_u201C_;
         int k = i;
         sprtzf sprtzf = new sprtzf(i);
         i++;
         asprtzf[k] = sprtzf;
      }
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2018_;
      i = 31 * i + sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
      i = 31 * i + (this.spr_u2020_ != null ? this.spr_u2020_.hashCode() : 0);
      i = 31 * i + (this.spr_u2019_ != null ? this.spr_u2019_.hashCode() : 0);
      i = 31 * i + this.spr_u201D_;
      i = 31 * i + sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u00AE_);
      return 31 * i + (this.spr_u203C_ != null ? this.spr_u203C_.hashCode() : 0);
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(0)
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u2020_.spr_u2583_/* $VF was: spr▃ */())
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u2019_.spr_u2583_/* $VF was: spr▃ */())
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u2031_)
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u2018_)
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u201D_)
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u00AE_.length)
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u00AE_)
         .spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public byte[] spr_u215E__uFE34_/* $VF was: spr⅞︴ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u00AE_);
   }

   @Override
   public byte[] spr_u2046__u2013_/* $VF was: spr⁆– */(sprvcg sprvcg) {
      try {
         return spruzf.spr_u2019__u224B_/* $VF was: spr’≋ */(sprvcg).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(
                  0,
                  sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001cT\u0010Y\u0017\u0015\u0006ZRP\u001cV\u001dQ\u0017\u0015\u0001\\\u0015[\u0013A\u0007G\u0017\u000fR")
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   private /* synthetic */ byte[] spr_u2509__u224B_(sprtzf arg0) {
        Map<sprtzf, byte[]> map = this.spr_u00B6_;
        synchronized (map) {
            byte[] byArray = this.spr_u00B6_.get(arg0);
            if (byArray != null) {
                return byArray;
            }
            spriyf spriyf2 = this;
            byArray = spriyf2.spr_u3020__u2243_(sprtzf.spr_u3020__u224B_((sprtzf)arg0));
            spriyf2.spr_u00B6_.put(arg0, byArray);
            return byArray;
        }
    }

   private byte[] spr_u3020__u2243_(int arg0) {
      com.spire.presentation.packages.sprgzf recoveredValue0 = ((com.spire.presentation.packages.spriyf)(this)).spr_u25D1__u2243_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprgzf)(recoveredValue0)).spr_u2507__u2046_();
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (1 << recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      if (arg0 < recoveredValue4) {
         int recoveredValue5 = (2 * arg0);
         byte[] recoveredValue6 = ((com.spire.presentation.packages.spriyf)(this)).spr_u215E__u224B_((int)(recoveredValue5));
         byte[] recoveredValue7 = recoveredValue6;
         int recoveredValue8 = (2 * arg0);
         int recoveredValue9 = (recoveredValue8 + 1);
         byte[] recoveredValue10 = ((com.spire.presentation.packages.spriyf)(this)).spr_u215E__u224B_((int)(recoveredValue9));
         byte[] recoveredValue11 = recoveredValue10;
         byte[] recoveredValue12 = ((com.spire.presentation.packages.spriyf)(this)).spr_u2120__u2243_();
         com.spire.presentation.packages.sprgf recoveredValue13 = this.spr_u2026_;
         com.spire.presentation.packages.sprpag.spr_u2586__u224B_((byte[])(recoveredValue12), (com.spire.presentation.packages.sprgf)(recoveredValue13));
         com.spire.presentation.packages.sprgf recoveredValue14 = this.spr_u2026_;
         com.spire.presentation.packages.sprpag.spr_u2120__u224B_((int)(arg0), (com.spire.presentation.packages.sprgf)(recoveredValue14));
         com.spire.presentation.packages.sprgf recoveredValue15 = this.spr_u2026_;
         com.spire.presentation.packages.sprpag.spr_u2551__u224B_((short)((short)-31869), (com.spire.presentation.packages.sprgf)(recoveredValue15));
         com.spire.presentation.packages.sprgf recoveredValue16 = this.spr_u2026_;
         com.spire.presentation.packages.sprpag.spr_u2586__u224B_((byte[])(recoveredValue7), (com.spire.presentation.packages.sprgf)(recoveredValue16));
         com.spire.presentation.packages.sprgf recoveredValue17 = this.spr_u2026_;
         com.spire.presentation.packages.sprpag.spr_u2586__u224B_((byte[])(recoveredValue11), (com.spire.presentation.packages.sprgf)(recoveredValue17));
         com.spire.presentation.packages.sprgf recoveredValue18 = this.spr_u2026_;
         int recoveredValue19 = ((com.spire.presentation.packages.sprgf)(recoveredValue18)).spr_u2522__uFEFF__u2014_();
         byte[] recoveredValue20 = new byte[recoveredValue19];
         byte[] recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprgf recoveredValue22 = this.spr_u2026_;
         int recoveredValue23 = ((com.spire.presentation.packages.sprgf)(recoveredValue22)).spr_u257E_((byte[])(recoveredValue21), (int)(0));
         return (byte[])(recoveredValue21);
      } else {
         byte[] recoveredValue24 = ((com.spire.presentation.packages.spriyf)(this)).spr_u2120__u2243_();
         com.spire.presentation.packages.sprgf recoveredValue25 = this.spr_u2026_;
         com.spire.presentation.packages.sprpag.spr_u2586__u224B_((byte[])(recoveredValue24), (com.spire.presentation.packages.sprgf)(recoveredValue25));
         com.spire.presentation.packages.sprgf recoveredValue26 = this.spr_u2026_;
         com.spire.presentation.packages.sprpag.spr_u2120__u224B_((int)(arg0), (com.spire.presentation.packages.sprgf)(recoveredValue26));
         com.spire.presentation.packages.sprgf recoveredValue27 = this.spr_u2026_;
         com.spire.presentation.packages.sprpag.spr_u2551__u224B_((short)((short)-32126), (com.spire.presentation.packages.sprgf)(recoveredValue27));
         com.spire.presentation.packages.sprsuf recoveredValue28 = ((com.spire.presentation.packages.spriyf)(this)).spr_u250F__u224B_();
         byte[] recoveredValue29 = ((com.spire.presentation.packages.spriyf)(this)).spr_u2120__u2243_();
         int recoveredValue30 = (arg0 - recoveredValue4);
         byte[] recoveredValue31 = ((com.spire.presentation.packages.spriyf)(this)).spr_u215E__uFE34_();
         byte[] recoveredValue32 = com.spire.presentation.packages.sprqxf.spr_u232B__u224B_((com.spire.presentation.packages.sprsuf)(recoveredValue28), (byte[])(recoveredValue29), (int)(recoveredValue30), (byte[])(recoveredValue31));
         byte[] recoveredValue33 = recoveredValue32;
         com.spire.presentation.packages.sprgf recoveredValue34 = this.spr_u2026_;
         com.spire.presentation.packages.sprpag.spr_u2586__u224B_((byte[])(recoveredValue32), (com.spire.presentation.packages.sprgf)(recoveredValue34));
         com.spire.presentation.packages.sprgf recoveredValue35 = this.spr_u2026_;
         int recoveredValue36 = ((com.spire.presentation.packages.sprgf)(recoveredValue35)).spr_u2522__uFEFF__u2014_();
         byte[] recoveredValue37 = new byte[recoveredValue36];
         byte[] recoveredValue38 = recoveredValue37;
         com.spire.presentation.packages.sprgf recoveredValue39 = this.spr_u2026_;
         int recoveredValue40 = ((com.spire.presentation.packages.sprgf)(recoveredValue39)).spr_u257E_((byte[])(recoveredValue38), (int)(0));
         return (byte[])(recoveredValue38);
      }
   }


   private spriyf(com.spire.presentation.packages.spriyf arg0, int arg1, int arg2) {
      super((boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.sprgzf recoveredValue0 = ((com.spire.presentation.packages.spriyf)(arg0)).spr_u2020_;
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.sprsuf recoveredValue1 = ((com.spire.presentation.packages.spriyf)(arg0)).spr_u2019_;
      this.spr_u2019_ = recoveredValue1;
      this.spr_u2018_ = arg1;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.spriyf)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue2;
      this.spr_u201D_ = arg2;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.spriyf)(arg0)).spr_u00AE_;
      this.spr_u00AE_ = recoveredValue3;
      com.spire.presentation.packages.sprgzf recoveredValue4 = ((com.spire.presentation.packages.spriyf)(this)).spr_u2020_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprgzf)(recoveredValue4)).spr_u2507__u2046_();
      int recoveredValue6 = (1 << recoveredValue5);
      this.spr_u2022_ = recoveredValue6;
      java.util.Map recoveredValue7 = ((com.spire.presentation.packages.spriyf)(arg0)).spr_u00B6_;
      this.spr_u00B6_ = (java.util.Map<com.spire.presentation.packages.sprtzf, byte[]>)(recoveredValue7);
      com.spire.presentation.packages.sprgzf recoveredValue8 = ((com.spire.presentation.packages.spriyf)(this)).spr_u2020_;
      com.spire.presentation.packages.sprgf recoveredValue9 = com.spire.presentation.packages.sprieg.spr_u251E__u224B_((com.spire.presentation.packages.sprgzf)(recoveredValue8));
      this.spr_u2026_ = recoveredValue9;
      com.spire.presentation.packages.sprbxf recoveredValue10 = ((com.spire.presentation.packages.spriyf)(arg0)).spr_u203C_;
      this.spr_u203C_ = recoveredValue10;
      return;
   }

   public spriyf(com.spire.presentation.packages.sprgzf arg0, com.spire.presentation.packages.sprsuf arg1, int arg2, byte[] arg3, int arg4, byte[] arg5) {
      super((boolean)(((1 & 1) != 0)));
      this.spr_u2020_ = arg0;
      this.spr_u2019_ = arg1;
      this.spr_u2018_ = arg2;
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg3));
      this.spr_u2031_ = recoveredValue0;
      this.spr_u201D_ = arg4;
      byte[] recoveredValue1 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg5));
      this.spr_u00AE_ = recoveredValue1;
      com.spire.presentation.packages.sprgzf recoveredValue2 = ((com.spire.presentation.packages.spriyf)(this)).spr_u2020_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprgzf)(recoveredValue2)).spr_u2507__u2046_();
      int recoveredValue4 = (recoveredValue3 + 1);
      int recoveredValue5 = (1 << recoveredValue4);
      this.spr_u2022_ = recoveredValue5;
      java.util.WeakHashMap recoveredValue7 = new java.util.WeakHashMap();
      this.spr_u00B6_ = (java.util.Map<com.spire.presentation.packages.sprtzf, byte[]>)(recoveredValue7);
      com.spire.presentation.packages.sprgf recoveredValue8 = com.spire.presentation.packages.sprieg.spr_u251E__u224B_((com.spire.presentation.packages.sprgzf)(arg0));
      this.spr_u2026_ = recoveredValue8;
      return;
   }
}
